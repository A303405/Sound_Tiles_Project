package com.example.musictiles_projectv2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.shape.Shape;
import javafx.stage.Stage;



public class TileMovingDemoApplication extends Application {
    public static Stage s = new Stage();
    public static TileModel testModel = new TileModel(200, 0, 25, 50);
    public static Parent root;
    public static TileMovingDemoController t;//has the visual tile
    public static FXMLLoader fxmlLoader;



    @Override
    public void start(Stage primaryStage)throws Exception{
        fxmlLoader = new FXMLLoader(TileMovingDemoApplication.class.getResource("TileMovingDemo.fxml"));
        root = fxmlLoader.load();//controller
        t = fxmlLoader.getController();
        Scene scene = new Scene(root);
        s.setScene(scene);
        s.show();
    }



    public void moveTile(int[] value, int index, Shape Tile)throws Exception{
        fxmlLoader = new FXMLLoader(TileMovingDemoApplication.class.getResource("TileMovingDemo.fxml"));
        root = fxmlLoader.load();
        t = fxmlLoader.getController();
        t.setTiles();


        for(int i = 0; i < 4; i++){

            t.tiles[i].setLayoutY(value[i]);
        }
    }



    public void updateScene()throws Exception{//moves tile and updates scene
        Scene scene = new Scene(root);
        s.setScene(scene);
        s.show();
    }

}
