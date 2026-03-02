package com.tesfai.rabbitmq.springbootrabbitmq.message;

import lombok.Data;

@Data
public class EncodePayload {
    private String value;

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
