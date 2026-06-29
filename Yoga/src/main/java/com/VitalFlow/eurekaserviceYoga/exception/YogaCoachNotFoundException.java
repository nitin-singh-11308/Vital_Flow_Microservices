package com.VitalFlow.eurekaserviceYoga.exception;

public class YogaCoachNotFoundException extends RuntimeException {
    public YogaCoachNotFoundException() {
        super("Coach Not Found");
    }

    public YogaCoachNotFoundException(String message) {
        super(message);
    }
}
