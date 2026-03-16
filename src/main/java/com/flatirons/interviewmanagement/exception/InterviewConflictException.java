package com.flatirons.interviewmanagement.exception;

public class InterviewConflictException
        extends RuntimeException {

    public InterviewConflictException(String msg){
        super(msg);
    }
}