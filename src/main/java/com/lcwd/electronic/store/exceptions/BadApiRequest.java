package com.lcwd.electronic.store.exceptions;

public class BadApiRequest extends RuntimeException{
    
    public BadApiRequest()
    {
        super("Bad Api Request");
    }

    public BadApiRequest(String message)
    {
        super(message);
    }
    
}
