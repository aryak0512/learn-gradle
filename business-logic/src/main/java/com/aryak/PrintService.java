package com.aryak;

import com.aryak.data.MessageModel;

public class PrintService {

    void print(MessageModel model) {
        System.out.println(model.message());
    }
}