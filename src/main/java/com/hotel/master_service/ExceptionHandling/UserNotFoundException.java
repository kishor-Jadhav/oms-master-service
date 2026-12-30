package com.hotel.master_service.ExceptionHandling;

public class UserNotFoundException extends RuntimeException{
     public UserNotFoundException(String message){
          super(message);
     }
}
