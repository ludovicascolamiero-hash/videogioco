

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class CiboBuono extends Cibo {

    private int valore;

    private int dimensione;

    public CiboBuono(int x, int y, int valore) {

        super(x, y);

        this.valore = valore;

        if (valore == 1) {

            dimensione = 15;
        }
        else if (valore == 2) {

            dimensione = 25;
        }
        else {

            dimensione = 35;
        }
    }

    @Override
    public void disegna(GraphicsContext gc) {

        gc.setFill(Color.YELLOW);

        gc.fillOval(x, y, dimensione, dimensione);
    }

    public int getValore() {

        return valore;
    }
}