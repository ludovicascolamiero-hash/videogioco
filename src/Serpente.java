import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class Serpente {

    private ArrayList<int[]> corpo;

    private int direzioneX = 20;

    private int direzioneY = 0;

    public Serpente() {

        corpo = new ArrayList<>();

        corpo.add(new int[]{100, 100});

        corpo.add(new int[]{80, 100});

        corpo.add(new int[]{60, 100});
    }

    public void muovi() {

        int[] testa = corpo.get(0);

        int nuovaX = testa[0] + direzioneX;

        int nuovaY = testa[1] + direzioneY;

        corpo.add(0, new int[]{nuovaX, nuovaY});

        corpo.remove(corpo.size() - 1);
    }

    public void cresce(int pezzi) {

        for (int i = 0; i < pezzi; i++) {

            int[] coda = corpo.get(corpo.size() - 1);

            corpo.add(new int[]{coda[0], coda[1]});
        }
    }

    public void disegna(GraphicsContext gc) {

        gc.setFill(Color.LIMEGREEN);

        for (int[] parte : corpo) {

            gc.fillOval(parte[0], parte[1], 20, 20);
        }
    }

    public int getTestaX() {

        return corpo.get(0)[0];
    }

    public int getTestaY() {

        return corpo.get(0)[1];
    }

    public void setDirezione(int x, int y) {

        direzioneX = x;

        direzioneY = y;
    }
}