package com.example.musictiles_projectv2;

public class TileModel {
    private int positionX;
    private int positionY;
    private int radiusX;
    private int radiusY;

    public TileModel(int positionX, int positionY, int radiusX, int radiusY){
        this.positionX = positionX;
        this.positionY = positionY;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
    }
    public TileModel(){};

    public void setPositionX(int positionX){
        this.positionX = positionX;
    }

    public void setPositionY(int positionY){
        this.positionY = positionY;
    }

    public void setRadiusX(int radiusX){
        this.radiusX = radiusX;
    }
    public void setRadiusY(int radiusY){
        this.radiusY = radiusY;
    }

    public int getPositionX(){
        return positionX;
    }

    public int getPositionY(){
        return positionY;
    }

    public int getRadiusX(){
        return radiusX;
    }

    public int getRadiusY(){
        return radiusY;
    }
}
