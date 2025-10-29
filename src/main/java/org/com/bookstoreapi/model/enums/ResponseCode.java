package org.com.bookstoreapi.model.enums;

public enum ResponseCode {
    SUCCESS(200),
    FAILURE(500),
    NOT_FOUND(404),
    VALIDATION_FAILED(400);

    int code;
    ResponseCode(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
