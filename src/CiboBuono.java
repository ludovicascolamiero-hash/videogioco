

import java.util.Random; // va messo l'import giusto

public class CiboBuono extends Cibo {

    private int crescita;

    public CiboBuono(int X, int Y,int d ) {

        super(X, Y, d);

        Random random = new Random();

        crescita = random.nextInt(3) + 1;

        if (crescita == 1) {
            dimensione = 15;
        }

        else if (crescita == 2) {
            dimensione = 20;
        }

        else {
            dimensione = 30;
        }
    }

    public int getCrescita() {
        return crescita;
    }
/* 
    @Override
    public void disegna(GraphicsContext gc) {

        if (crescita == 1) {
            gc.setFill(Color.GREEN);
        }

        else if (crescita == 2) {
            gc.setFill(Color.YELLOW);
        }

        else {
            gc.setFill(Color.BLUE);
        }

        gc.fillOval(x, y, dimensione, dimensione);
    } */

}