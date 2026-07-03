package com.example.musictiles_projectv2;

import javafx.fxml.FXML;
import javafx.scene.shape.Shape;



public class TileMovingDemoController {
    @FXML
    public Shape Tile_1;
    @FXML
    public Shape Tile_2;
    @FXML
    public Shape Tile_3;
    @FXML
    public Shape Tile_4;
    public Shape[] tiles = new Shape[4];




    public TileMovingDemoApplication B = new TileMovingDemoApplication();




    @FXML
    public void goStartProgram() throws Exception{

        int currentTime = (int)(System.nanoTime());
        int changingTime = (int)(System.nanoTime());
        int []count = new int[4];
        count[0] = 0;
        count[1] = 100;
        count[2] = 200;
        count[3] = 300;
        while(count[0] < 400){//
            if(changingTime > (currentTime+3333333)){
                count[0] = count[0] + 3;
                count[1] = count[1] + 3;
                count[2] = count[2] + 3;
                count[3] = count[3] + 3;
                B.moveTile(count, 0, Tile_1);
                B.updateScene();

                currentTime = changingTime;
            }
            changingTime = (int)(System.nanoTime());
        }
    }

    public void setTiles(){
        tiles[0] = Tile_1;
        tiles[1] = Tile_2;
        tiles[2] = Tile_3;
        tiles[3] = Tile_4;
    }
}
