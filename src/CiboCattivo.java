import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class CiboCattivo extends Cibo {

    public CiboCattivo(int x, int y) {

        super(x, y);
    }

    @Override
    public void disegna(GraphicsContext gc) {

        gc.setFill(Color.RED);

        gc.fillRect(x, y, 20, 20);
    }
}