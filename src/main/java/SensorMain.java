
import java.io.File;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



/**
 *
 * @author mrifa
 */
public class SensorMain extends Application {

   public void start(Stage stage) throws Exception {
        URL url = new File("src/main/java/view/Test.fxml").toURI().toURL();
        Scene s = new Scene(FXMLLoader.load(url));
        stage.setScene(s);
        stage.show();
        
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
