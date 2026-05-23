package com.example.musictiles_projectv2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;



public class TileMovingDemoApplication extends Application {
    public static Stage s = new Stage();
    public static TileModel testModel = new TileModel(200, 0, 25, 50);
    public static Parent root;
    public static TileMovingDemoController t;
    public static FXMLLoader fxmlLoader;

    //list of models

    //set info
    //pass info to controller using getters
    //update fxml using root








    @Override
    public void start(Stage primaryStage)throws Exception{
        fxmlLoader = new FXMLLoader(TileMovingDemoApplication.class.getResource("TileMovingDemo.fxml"));
        root = fxmlLoader.load();//controller
        Scene scene = new Scene(root);
        s.setScene(scene);
        s.show();
    }





    public void updateScene(int value)throws Exception{
        fxmlLoader = new FXMLLoader(TileMovingDemoApplication.class.getResource("TileMovingDemo.fxml"));
        root = fxmlLoader.load();
        t = fxmlLoader.getController();
        t.musicTileRect.setLayoutY(value);
        Scene scene = new Scene(root);
        s.setScene(scene);
        s.show();
    }





}
