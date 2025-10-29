package org.com.bookstoreapi.services;

import org.com.bookstoreapi.mapper.BookStoreAPIMapper;
import org.com.bookstoreapi.model.db.BookData;
import org.com.bookstoreapi.model.dto.BookDataDTO;
import org.com.bookstoreapi.repository.BookDataRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class BookDataService {

    @Autowired
    private BookDataRepo bookDataRepo;
    @Autowired
    private BookStoreAPIMapper bookMapper;

    public void saveBookData(BookDataDTO bookDataDTO) {
        // Call Mapper to convert DTO to Entity
        BookData bookData = bookMapper.toBookData(bookDataDTO);
        // Set Create Date
        Date now = Calendar.getInstance().getTime();
        bookData.setCreateDate(now);
        bookDataRepo.save(bookData);
    }

    public List<BookDataDTO> getBooksByAuthor(String author, int maxResult) {
        // Set Pageable and limit result
        Pageable pageable = PageRequest.of(0, maxResult);
        // Call Mapper to convert Entity to DTO
        return bookMapper.toBookDataDTOList(bookDataRepo.findByAuthor(author, pageable));
    }
}
