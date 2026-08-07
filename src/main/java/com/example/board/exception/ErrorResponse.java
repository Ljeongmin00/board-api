package com.example.board.exception;

public class ErrorResponse {
    private boolean success;
    private int status;
    private String message;

    public ErrorResponse(boolean success, int status, String message){
        this.success = success;
        this.status = status;
        this.message = message;
    }

    public int getStatus(){
        return status;
    }

    public String getMessage(){
        return message;
    }

    public boolean isSuccess(){
        return success;
    }
}
