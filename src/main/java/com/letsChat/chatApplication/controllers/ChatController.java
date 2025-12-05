package com.letsChat.chatApplication.controllers;

import com.letsChat.chatApplication.enitites.Message;
import com.letsChat.chatApplication.enitites.Room;
import com.letsChat.chatApplication.payload.MessageRequest;
import com.letsChat.chatApplication.repositories.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@CrossOrigin("http://localhost:5173")
public class ChatController {

    @Autowired
    private RoomRepository roomRepository;

    @MessageMapping("/sendMessage/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public Message sendMessage(
            @DestinationVariable String roomId,
            @RequestBody MessageRequest request
    ){
        Room room = roomRepository.findByRoomId(request.getRoomId());

        Message msg = new Message();

        msg.setContent(request.getContent());
        msg.setSender(request.getSender());
        msg.setTimeStamp(LocalDateTime.now());

        if(room!=null){
            room.getMessages().add(msg);
            roomRepository.save(room);
        }else{
            throw new RuntimeException("room not found!!");
        }
        return msg;
    }


}
