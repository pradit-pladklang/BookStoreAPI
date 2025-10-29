package org.com.bookstoreapi.validation;

import org.com.bookstoreapi.model.dto.BookDataDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Service
public class BookStoreAPIValidation {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public boolean validateBookData(BookDataDTO bookDataDTO) {
        // Validate Body
        if (bookDataDTO == null
                || bookDataDTO.getTitle() == null || bookDataDTO.getTitle().isEmpty()
                || bookDataDTO.getAuthor() == null || bookDataDTO.getAuthor().isEmpty()
                || bookDataDTO.getPublishedDate() == null || bookDataDTO.getPublishedDate().isEmpty()
        ) {
            return false;
        } else {
            try {
                // Validate Date Format
                String publishDate = bookDataDTO.getPublishedDate().trim();
                LocalDate publishLocalDate = LocalDate.parse(publishDate, DATE_FORMAT);
                // Validate valid date
                publishLocalDate = publishLocalDate.minusYears(543);
                int publishYear = publishLocalDate.getYear();
                int currentYear = LocalDate.now().getYear();
                return publishYear > 1000 && publishYear <= currentYear;// valid format
            } catch (DateTimeParseException e) {
                System.out.println("Invalid Date Format: " + bookDataDTO.getPublishedDate());
                return false; // invalid format
            }
        }
    }
}
