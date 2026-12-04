package com.superphred.types;

public enum Tile {
    AIR(false),
    BORDER(true),
    STONE(true),
    DIRT(true),
    GRASS(true),
    PLAYER_SPAWN(false),
    GEAR_SPAWN(false),
    DOUGHNUT_SPAWN(false),
    CLOUD_SPAWN(false),
    DONUT_SPAWN(false),
    FIRE_SPAWN(false);
    

    public final boolean isSolid;

    Tile(boolean isSolid) {
        this.isSolid = isSolid;
    }
}
