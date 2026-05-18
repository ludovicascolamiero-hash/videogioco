import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class GameApp extends Application {

    @Override
    public void start(Stage stage) {

	   // dimensioni in pixel del canva (popup)
        Canvas canvas = new Canvas(800, 600);

        // Crea il contesto dove verranno salvati tutti i dati del gioco 
   GraphicsContext gc = canvas.getGraphicsContext2D();

   // dimensioni in pixel della finestra del gioco dentro al canva
        GameWorld world = new GameWorld(gc, 800, 600);

        Scene scene = new Scene(new StackPane(canvas));

	    // trasmetti i tasti premuti sul gioco alla scena
        scene.setOnKeyPressed(e -> world.onKeyPressed(e.getCode()));
        scene.setOnKeyReleased(e -> world.onKeyReleased(e.getCode()));

  	   // Nome del gioco
        stage.setTitle("Mini Space Game");

        stage.setScene(scene);
        stage.show();
        world.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
4. Creare la classe GameWorld.java con il seguente contenuto:

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class GameWorld {

    private GraphicsContext gc;
    private int width;
    private int height;
    private AnimationTimer timer;
  
    // oggetti e altri attributi del gioco

    private boolean gameOver; // se true il gioco è finito

    public GameWorld(GraphicsContext gc, int width, int height) {
        this.gc = gc;
        this.width = width;
        this.height = height;
	   // Costruisci il setting iniziale del gioco 
        
   gameOver = false;
        createTimer();
    }

    // Il loop infinito che genera i frame del gioco
    // Update: aggiorna i dati
    // Draw: disegna il nuovo frame
    private void createTimer() {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                update(now);
                draw();
            }
        };
    }
  
    public void start() {
        timer.start();
    }

    // Aggiorna i dati del videogioco
    private void update(long now) {
        if (gameOver) {
            return;
        }
        // TODO 
	   // Check delle conseguenze dell'update  
   // Es.: collisioni, oggetti da rimuovere, gameover  
    }

    // Disegna il nuovo frame del videogioco
    private void draw() {
        gc.setFill(Color.BLACK); // Colora la finestra         
   gc.fillRect(0, 0, width, height); 

       // Disegna dentro alla finestra gli oggetti del gioco         
       
       if (gameOver) {
            // Cosa disegnare se il gioco è finito
        }
    }

    // Cosa succede se premo i vari tasti
    public void onKeyPressed(KeyCode code) {
    	  // TODO
    }
    // Cosa succede se rilascio i vari tasti
    public void onKeyReleased(KeyCode code) {
        // TODO
    }
}
