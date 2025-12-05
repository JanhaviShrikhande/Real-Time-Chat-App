package com.letsChat.chatApplication.repositories;

import com.letsChat.chatApplication.enitites.Room;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RoomRepository extends MongoRepository<Room, String> {
    //get room using room id
    Room findByRoomId(String roomId);
}
