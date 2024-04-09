package com.tanktoys.app.models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RoomData {
    
    @JsonProperty("roomId")
    private int roomId;

    @JsonProperty("playerPositions")
    private List<PlayerPositions> PlayerPositions;

    public RoomData(){
            this.roomId = -1;
            this.PlayerPositions = new ArrayList<PlayerPositions>();
            this.PlayerPositions.add(new PlayerPositions());
        }

    public RoomData(int roomid, List<PlayerPositions> playerPositions){
        this.roomId = roomid;
        this.PlayerPositions = playerPositions;
    }

    public PlayerPositions GetPlayerPosition(String playerId){
        for (PlayerPositions playerPosition : PlayerPositions) {
            if (playerPosition.GetPlayerId().equals(playerId)) {
                return playerPosition;
            }
        }
        return null;
    }
    
    public int GetRoomId(){
        return this.roomId;
    }
    
    public void SetRoomId(int roomId){
        this.roomId = roomId;
    }
}
