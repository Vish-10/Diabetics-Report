package com.logan.diabetics.model;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class ResponseMessage {
    private String message;
    private boolean status;
}
