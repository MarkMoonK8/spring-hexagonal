package com.example.spring.hexagonal.application.exception;

import com.example.spring.hexagonal.application.constant.ServiceErrorCode;

public class ServiceException extends RuntimeException {

    private final ServiceErrorCode errorCode;
    private final String detail;

    public ServiceException(ServiceErrorCode errorCode) {
        super(errorCode.text());
        this.errorCode = errorCode;
        this.detail = errorCode.text();
    }

    public ServiceException(ServiceErrorCode errorCode, String detail) {
        super(errorCode.text());
        this.errorCode = errorCode;
        this.detail = detail;
    }

    public ServiceException(ServiceErrorCode errorCode, String detail, Throwable cause) {
        super(errorCode.text(), cause);
        this.errorCode = errorCode;
        this.detail = detail;
    }

    public ServiceErrorCode getErrorCode() { return errorCode; }
    public String getDetail() { return detail; }
}
