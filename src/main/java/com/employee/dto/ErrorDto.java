package com.employee.dto;

import lombok.Getter;

import java.util.Date;

@Getter
public class ErrorDto {

    private Date date;

    private String msg;

    private String url;

    public ErrorDto(String msg,Date date,String url){

        this.msg=msg;
        this.date=date;
        this.url=url;

    }
}
