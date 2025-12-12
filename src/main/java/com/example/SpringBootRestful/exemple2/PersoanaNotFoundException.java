package com.example.SpringBootRestful.exemple2;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code= HttpStatus.NOT_FOUND)
public class PersoanaNotFoundException extends RuntimeException
{
    public PersoanaNotFoundException(String mesaj)
    {
        super(mesaj);
    }

}
