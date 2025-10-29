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
    public Object getBooks(@RequestParam String author,
                           @RequestParam(defaultValue = "10") int maxResult) {
        System.out.println("Author: " + author);

        BookDataResponseDTO responseDTO = new BookDataResponseDTO();
        try {
            // Call Service to get books by author and limit result
            List<BookDataDTO> bookDataDTOList = bookDataService.getBooksByAuthor(author, maxResult);
            if (bookDataDTOList != null && !bookDataDTOList.isEmpty()) {
                // Set Response body
                responseDTO.setBookDataDTOList(bookDataDTOList);
                responseDTO.setCode(ResponseCode.SUCCESS.getCode());
                responseDTO.setMessage("Search Successful");
            } else {
                // Set Response Code and Message if no books found
                responseDTO.setCode(ResponseCode.NOT_FOUND.getCode());
                responseDTO.setMessage("No Books Found");
            }
            assert bookDataDTOList != null;
            System.out.println("Book Data List: " + bookDataDTOList.size());
        } catch (Exception e) {
            // Set Response Code and Message if any exception occurs
            responseDTO.setCode(ResponseCode.FAILURE.getCode());
            responseDTO.setMessage(e.getMessage());
        }

        System.out.println("getBooks responseDTO: " + responseDTO.getMessage());
        return responseDTO;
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
        System.out.println("saveBooks responseDTO: " + responseDTO.getMessage());
        return responseDTO;
    }
}
