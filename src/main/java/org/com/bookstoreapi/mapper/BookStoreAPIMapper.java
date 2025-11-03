package org.com.bookstoreapi.mapper;

import org.com.bookstoreapi.model.db.BookData;
import org.com.bookstoreapi.model.dto.BookDataDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookStoreAPIMapper {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public List<BookDataDTO> toBookDataDTOList(List<BookData> bookDataList) {
        // If bookDataList is null or empty return empty list
        if (bookDataList == null || bookDataList.isEmpty()) {
            return new ArrayList<>();
        }
        // Convert EntityList to DTOList
        return bookDataList.stream().map(this::toBookDataDTO).toList();
    }

    public BookDataDTO toBookDataDTO(BookData bookData) {
        BookDataDTO bookDataDTO = new BookDataDTO();
        bookDataDTO.setTitle(bookData.getTitle());
        bookDataDTO.setAuthor(bookData.getAuthor());
        // Convert Gregorian year (ค.ศ.) to Thai Buddhist year (พ.ศ.)
        String dateStr = bookData.getPublishedDate().plusYears(543).format(DATE_FORMAT);
        bookDataDTO.setPublishedDate(dateStr);

        return bookDataDTO;
    }

    public BookData toBookData(BookDataDTO bookDataDTO) {
        BookData bookData = new BookData();
        bookData.setAuthor(bookDataDTO.getAuthor());
        bookData.setTitle(bookDataDTO.getTitle());
        // Convert Thai Buddhist year (พ.ศ.) to Gregorian year (ค.ศ.)
        LocalDate publishDate =  LocalDate.parse(bookDataDTO.getPublishedDate(), DATE_FORMAT).minusYears(543);
        bookData.setPublishedDate(publishDate);

        return bookData;
    }

}
