
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.application.*;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.*;

public class TwoImagesHorizontal extends Application {
	
	private static int SCREEN_WIDTH = 1500;
	private static int SCREEN_HEIGHT = 600;
	
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage mainStage) throws FileNotFoundException {
		mainStage.setTitle("Two images.");
		
		HBox root = new HBox();
		root.setAlignment(Pos.CENTER);
		
		//both files are in a resource folder in my project called 'res'
		Image imgOne = new Image(new FileInputStream(".\\res\\HappyHalloween1.jpg"));
        ImageView imgViewOne = new ImageView(imgOne);
        
        Image imgTwo = new Image(new FileInputStream(".\\res\\HappyHalloween2.png"));
        ImageView imgViewTwo = new ImageView(imgTwo);
        
        root.getChildren().add(imgViewOne);
        root.getChildren().add(imgViewTwo);
        root.setMargin(imgViewOne, new Insets(0,10,0,0));
        
        mainStage.setScene(new Scene(root, SCREEN_WIDTH, SCREEN_HEIGHT));
        mainStage.show();
	}
}
