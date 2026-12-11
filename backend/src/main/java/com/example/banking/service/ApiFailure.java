package com.example.banking.service;
public final class ApiFailure extends RuntimeException {
    public final int status; public final String code;
    public ApiFailure(int status,String code){ super(code); this.status=status; this.code=code; }
}
