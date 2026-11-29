package com.campushire.exception;

public class ResourceNotFoundException extends RuntimeException {
    
  public ResourceNotFoundException( String resource,Long id){
      super(resource+" "+ id +" does not exist");
  }
}
