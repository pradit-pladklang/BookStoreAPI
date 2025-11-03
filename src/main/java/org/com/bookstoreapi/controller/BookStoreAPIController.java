package org.com.bookstoreapi.controller;

import org.com.bookstoreapi.model.dto.BookDataDTO;
import org.com.bookstoreapi.model.dto.BookDataResponseDTO;
import org.com.bookstoreapi.model.dto.ResponseDTO;
import org.com.bookstoreapi.model.enums.ResponseCode;
import org.com.bookstoreapi.services.BookDataService;
import org.com.bookstoreapi.validation.BookStoreAPIValidation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookStoreAPIController {

    private static final Logger log = LoggerFactory.getLogger(BookStoreAPIController.class);

    @Autowired
    private BookDataService bookDataService;
    @Autowired
    private BookStoreAPIValidation bookStoreAPIValidation;

    @GetMapping
    public Object getBooks(@RequestParam String author,
                           @RequestParam(defaultValue = "10") int maxResult) {
        log.debug("getBooks Author: {}", author);

        BookDataResponseDTO responseDTO = new BookDataResponseDTO();
        try {
            // Call Service to get books by author and limit result
            List<BookDataDTO> bookDataDTOList = bookDataService.getBooksByAuthor(author, maxResult);
            if (bookDataDTOList != null && !bookDataDTOList.isEmpty()) {
                // Set Response body
                responseDTO.setBookDataDTOList(bookDataDTOList);
                responseDTO.setCode(ResponseCode.SUCCESS.getCode());
                responseDTO.setMessage("Search Successful");
                log.debug("Found {} books for author: {}", bookDataDTOList.size(), author);
            } else {
                // Set Response Code and Message if no books found
                responseDTO.setCode(ResponseCode.NOT_FOUND.getCode());
                responseDTO.setMessage("No Books Found");
                log.debug("No books found for author: {}", author);
            }
        } catch (Exception e) {
            // Set Response Code and Message if any exception occurs
            log.error("Exception search books: {}", e.getMessage());
            responseDTO.setCode(ResponseCode.FAILURE.getCode());
            responseDTO.setMessage("An error occurred while searching for books");
        }

        log.debug("getBooks responseDTO: {}", responseDTO);
        return responseDTO;
    }

    @PostMapping
    public Object saveBooks(@RequestBody BookDataDTO bookDataDTO) {
        log.debug("saveBooks called with bookDataDTO: {}", bookDataDTO);
        ResponseDTO responseDTO = new ResponseDTO();
        try {
            // Call Validate Book Data
            if (bookStoreAPIValidation.validateBookData(bookDataDTO)) {
                // Call Service to save book data
                bookDataService.saveBookData(bookDataDTO);
                // Set Response Code and Message
                responseDTO.setCode(ResponseCode.SUCCESS.getCode());
                responseDTO.setMessage("Book Data Saved Successfully");
                log.debug("Book Data Saved Successfully");
            } else {
                // Set Response Code and Message if invalid book data
                responseDTO.setCode(ResponseCode.VALIDATION_FAILED.getCode());
                responseDTO.setMessage("Invalid Book Data");
                log.warn("Validation failed for book data: {}", bookDataDTO);
            }
        } catch (Exception e) {
            // Set Response Code and Message if any exception occurs
            responseDTO.setCode(ResponseCode.FAILURE.getCode());
            responseDTO.setMessage("Failed to save book data. Please check your input");
            log.error("Exception saving book data: {}", e.getMessage());

        }
        log.debug("saveBooks responseDTO: {}", responseDTO);
        return responseDTO;
    }
}
