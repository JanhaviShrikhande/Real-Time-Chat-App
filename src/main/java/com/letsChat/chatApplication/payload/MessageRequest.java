package com.letsChat.chatApplication.payload;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class MessageRequest {

    private String content;
    private String sender;
    private String roomId;

    private LocalDateTime msgTime;

}
