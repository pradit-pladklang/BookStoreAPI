package org.com.bookstoreapi.model.dto;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE)
                .append("code", code)
                .append("message", message)
                .append("bookDataDTOList", bookDataDTOList)
                .toString();
    }
}
