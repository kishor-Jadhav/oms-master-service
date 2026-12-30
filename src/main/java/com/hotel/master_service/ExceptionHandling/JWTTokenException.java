package com.hotel.master_service.ExceptionHandling;

public class JWTTokenException extends RuntimeException{
     public JWTTokenException(String message){
          super(message);
     }
}
