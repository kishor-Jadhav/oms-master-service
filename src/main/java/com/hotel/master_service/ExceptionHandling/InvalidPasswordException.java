package com.hotel.master_service.ExceptionHandling;

public class InvalidPasswordException extends RuntimeException{
     public InvalidPasswordException(String message){
          super(message);
     }
}
