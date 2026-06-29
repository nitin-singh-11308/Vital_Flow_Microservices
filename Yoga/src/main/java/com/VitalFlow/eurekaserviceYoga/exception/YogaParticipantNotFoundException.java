package com.VitalFlow.eurekaserviceYoga.exception;

public class YogaParticipantNotFoundException extends RuntimeException {
    public YogaParticipantNotFoundException(String message) {
        super(message);
    }
    public YogaParticipantNotFoundException() {
        super("Yoga participant not found");
    }
}
