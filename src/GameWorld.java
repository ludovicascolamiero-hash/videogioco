import javafx.animation.AnimationTimer;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;

public class GameWorld {

    private GraphicsContext gc;
    private int width;
    private int height;

    private AnimationTimer timer;

    private Serpente serpente;

    private CiboBuono ciboBuono;

    private CiboCattivo ciboCattivo;

    private boolean gameOver;

    private long ultimoAggiornamento = 0;

    public GameWorld(GraphicsContext gc, int width, int height) {

        this.gc = gc;
        this.width = width;
        this.height = height;

        serpente = new Serpente();

        generaCiboBuono();

        generaCiboCattivo();

        gameOver = false;

        createTimer();
    }

    private void createTimer() {

        timer = new AnimationTimer() {

            @Override
            public void handle(long now) {

                if (now - ultimoAggiornamento > 150000000) {

                    update();

                    draw();

                    ultimoAggiornamento = now;
                }
            }
        };
    }

    public void start() {

        timer.start();
    }

    private void update() {

        if (gameOver) {
            return;
        }

        serpente.muovi();

        // collisione cibo buono
        if (Math.abs(serpente.getTestaX() - ciboBuono.getX()) < 20 &&
                Math.abs(serpente.getTestaY() - ciboBuono.getY()) < 20) {

            serpente.cresce(ciboBuono.getValore());

            generaCiboBuono();
        }

        // collisione cibo cattivo
        if (Math.abs(serpente.getTestaX() - ciboCattivo.getX()) < 20 &&
                Math.abs(serpente.getTestaY() - ciboCattivo.getY()) < 20) {

            gameOver = true;
        }

        // collisione con muri
        if (serpente.getTestaX() < 0 ||
                serpente.getTestaX() > width ||
                serpente.getTestaY() < 0 ||
                serpente.getTestaY() > height) {

            gameOver = true;
        }
    }

    private void draw() {

        gc.setFill(Color.BLACK);

        gc.fillRect(0, 0, width, height);

        serpente.disegna(gc);

        ciboBuono.disegna(gc);

        ciboCattivo.disegna(gc);

        if (gameOver) {

            gc.setFill(Color.WHITE);

            gc.fillText("GAME OVER", 350, 300);
        }
    }

    private void generaCiboBuono() {

        int x = (int)(Math.random() * 760);

        int y = (int)(Math.random() * 560);

        int valore = 1 + (int)(Math.random() * 3);

        ciboBuono = new CiboBuono(x, y, valore);
    }

    private void generaCiboCattivo() {

        int x = (int)(Math.random() * 760);

        int y = (int)(Math.random() * 560);

        ciboCattivo = new CiboCattivo(x, y);
    }

    public void onKeyPressed(KeyCode code) {

        switch (code) {

            case UP:
                serpente.setDirezione(0, -20);
                break;

            case DOWN:
                serpente.setDirezione(0, 20);
                break;

            case LEFT:
                serpente.setDirezione(-20, 0);
                break;

            case RIGHT:
                serpente.setDirezione(20, 0);
                break;
        }
    }

    public void onKeyReleased(KeyCode code) {

    }
}