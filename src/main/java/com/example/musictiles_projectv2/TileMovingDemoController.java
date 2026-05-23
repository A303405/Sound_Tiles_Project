package com.example.musictiles_projectv2;

import javafx.fxml.FXML;
import javafx.scene.shape.Shape;



public class TileMovingDemoController {
    @FXML
    public Shape musicTileRect;

    public TileMovingDemoApplication B = new TileMovingDemoApplication();



    @FXML
    public void goStartProgram() throws Exception{
        int currentTime = (int)(System.nanoTime());
        int changingTime = (int)(System.nanoTime());
        int count = 0;
        while(count < 400){//
            if(changingTime > (currentTime+3333333)){
                count = count + 3;
                B.updateScene(count);
                currentTime = changingTime;
            }
            changingTime = (int)(System.nanoTime());
        }
    }
}
