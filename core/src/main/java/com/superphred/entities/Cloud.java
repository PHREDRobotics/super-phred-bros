package com.superphred.entities;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.superphred.Constants;

public class Cloud extends Entity {
    public Cloud(Vector2 startPos) {
        super(startPos.x, startPos.y, Constants.TILE_SIZE, Constants.TILE_SIZE, new Texture("textures/entities/cloud.png"), false);
    } 
    public void landed_on(){
        
    }
    
}

