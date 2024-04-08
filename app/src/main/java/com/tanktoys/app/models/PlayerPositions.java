package com.tanktoys.app.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PlayerPositions {

    @JsonProperty("playerId")
    private String playerId;

    @JsonProperty("xcoord")
    private int xCoord;

    @JsonProperty("ycoord")
    private int yCoord;

    
    public PlayerPositions(){
        this.playerId = "testPlayer";
        this.xCoord = 45;
        this.yCoord = 34;
    }

    public PlayerPositions(String playerId, int xCoord, int yCoord){
        this.playerId = playerId;
        this.xCoord = xCoord;
        this.yCoord = yCoord;
    }


    public int GetYcoord(){
        return this.yCoord;
    }
    
    public void SetYcoord(int ycoord){
        this.yCoord = ycoord;
    }
    public int Getxcoord(){
        return this.xCoord;
    }
    
    public void Setxcoord(int xcoord){
        this.xCoord = xcoord;
    }
    public String GetPlayerId(){
        return this.playerId;
    }
    
    public void SetPlayerId(String playerId){
        this.playerId = playerId;
    }
}
