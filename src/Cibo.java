import javafx.scene.canvas.GraphicsContext;

public abstract class Cibo {

    protected int x;

    protected int y;

    public Cibo(int x, int y) {

        this.x = x;

        this.y = y;
    }

    public abstract void disegna(GraphicsContext gc);

    public int getX() {

        return x;
    }

    public int getY() {

        return y;
    }
}