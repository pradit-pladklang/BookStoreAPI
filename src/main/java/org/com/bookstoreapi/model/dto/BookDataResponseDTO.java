package org.com.bookstoreapi.model.dto;

import org.com.bookstoreapi.model.enums.ResponseCode;
import java.util.ArrayList;
import java.util.List;

public class BookDataResponseDTO extends ResponseDTO{
    private List<BookDataDTO> bookDataDTOList;

    public BookDataResponseDTO() {
        code = ResponseCode.FAILURE.getCode();
        bookDataDTOList = new ArrayList<>();
    }

    public List<BookDataDTO> getBookDataDTOList() {
        return bookDataDTOList;
    }

    public void setBookDataDTOList(List<BookDataDTO> bookDataDTOList) {
        this.bookDataDTOList = bookDataDTOList;
    }
}
