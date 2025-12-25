package com.example.common.services.impl;

import com.example.common.services.MessageService;
import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl implements MessageService {
    @Override
    public String send(String receiptian) {
        return "Hello " + receiptian;
    }
}