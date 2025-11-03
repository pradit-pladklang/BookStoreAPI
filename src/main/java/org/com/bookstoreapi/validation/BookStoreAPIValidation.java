package org.com.bookstoreapi.validation;

import org.com.bookstoreapi.model.dto.BookDataDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Service
public class BookStoreAPIValidation {

    private static final Logger log = LoggerFactory.getLogger(BookStoreAPIValidation.class);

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

                // Validate leap year
                if (!isValidThaiDate(publishDate)) {
                    return false;
                }

                // valid format
                return publishYear > 1000 && publishYear <= currentYear;
            } catch (DateTimeParseException e) {
                log.error("Invalid Date Format: {}", bookDataDTO.getPublishedDate());
                return false; // invalid format
            }
        }
    }

    private boolean isValidThaiDate(String dateStr) {
        try {
            String[] parts = dateStr.split("-");
            if (parts.length != 3) {
                log.warn("Invalid date format: {}. Expected format: DD-MM-YYYY", dateStr);
                return false;
            }

            int day = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int buddhistYear = Integer.parseInt(parts[2]);

            // แปลงเป็น ค.ศ.
            int christianYear = buddhistYear - 543;

            // ตรวจสอบด้วย LocalDate
            LocalDate.of(christianYear, month, day);
            return true;

        } catch (Exception e) {
            log.error("Error validating leap year: {}, Error: {}", dateStr, e.getMessage());
            return false;
        }
    }
}
