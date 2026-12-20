package com.dukaaniq.backend.controller;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestControllerAdvice public class ApiExceptionHandler {
 @ExceptionHandler(Exception.class) public ResponseEntity<Map<String,String>> handle(Exception ex){
  String message=ex.getMessage()==null?"Unexpected server error":ex.getMessage();
  HttpStatus status=message.toLowerCase().contains("not found")?HttpStatus.NOT_FOUND:HttpStatus.BAD_REQUEST;
  return ResponseEntity.status(status).body(Map.of("error",message));
 }
}
