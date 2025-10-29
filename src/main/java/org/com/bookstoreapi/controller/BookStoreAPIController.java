package org.com.bookstoreapi.controller;

import org.com.bookstoreapi.model.dto.BookDataDTO;
import org.com.bookstoreapi.model.dto.BookDataResponseDTO;
import org.com.bookstoreapi.model.dto.ResponseDTO;
import org.com.bookstoreapi.model.enums.ResponseCode;
import org.com.bookstoreapi.services.BookDataService;
import org.com.bookstoreapi.validation.BookStoreAPIValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookStoreAPIController {

    @Autowired
    private BookDataService bookDataService;
    @Autowired
    private BookStoreAPIValidation bookStoreAPIValidation;

    @GetMapping
    public Object getBooks(@RequestParam String author) {
        System.out.println("Author: " + author);

        BookDataResponseDTO bookDataResponseDTO = new BookDataResponseDTO();
        try {
            // Call Service to get books by author
            List<BookDataDTO> bookDataDTOList = bookDataService.getBooksByAuthor(author);
            if (bookDataDTOList != null && !bookDataDTOList.isEmpty()) {
                // Set Response body
                bookDataResponseDTO.setBookDataDTOList(bookDataDTOList);
                bookDataResponseDTO.setCode(ResponseCode.SUCCESS.getCode());
                bookDataResponseDTO.setMessage("Search Successful");
            } else {
                // Set Response Code and Message if no books found
                bookDataResponseDTO.setCode(ResponseCode.NOT_FOUND.getCode());
                bookDataResponseDTO.setMessage("No Books Found");
            }
            assert bookDataDTOList != null;
            System.out.println("Book Data List: " + bookDataDTOList.size());
        } catch (Exception e) {
            // Set Response Code and Message if any exception occurs
            bookDataResponseDTO.setCode(ResponseCode.FAILURE.getCode());
            bookDataResponseDTO.setMessage(e.getMessage());
        }

        return bookDataResponseDTO;
    }

    @PostMapping
    public Object saveBooks(@RequestBody BookDataDTO bookDataDTO) {
        System.out.println("saveBooks called");
        ResponseDTO responseDTO = new ResponseDTO();
        try {
            // Call Validate Book Data
            boolean isValid = bookStoreAPIValidation.validateBookData(bookDataDTO);
            if (isValid) {
                // Call Service to save book data
                bookDataService.saveBookData(bookDataDTO);
                // Set Response Code and Message
                responseDTO.setCode(ResponseCode.SUCCESS.getCode());
                responseDTO.setMessage("Book Data Saved Successfully");
            } else {
                // Set Response Code and Message if invalid book data
                responseDTO.setCode(ResponseCode.VALIDATION_FAILED.getCode());
                responseDTO.setMessage("Invalid Book Data");
            }
        } catch (Exception e) {
            // Set Response Code and Message if any exception occurs
            responseDTO.setCode(ResponseCode.FAILURE.getCode());
            responseDTO.setMessage("Please check the input");
        }
        return responseDTO;
    }
}
