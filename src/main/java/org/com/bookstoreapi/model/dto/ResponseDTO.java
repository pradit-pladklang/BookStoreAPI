package org.com.bookstoreapi.model.dto;

import java.io.Serial;
import java.io.Serializable;

public class ResponseDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = -4214245437976343355L;

    protected String message;
    protected int code;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
}
