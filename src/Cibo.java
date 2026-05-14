import java.util.*;// va messo un import giusto

public abstract class Cibo {

    protected int posizioneX;
    protected int posizioneY;
    protected int dimensione;

    public Cibo(int X, int eY, int d){}
        this.posizioneX = X
        this.posizioneY = Y;
        this.dimensione = d;
    }

    public int getPosizioneX() {
        return posizioneX;
    }

    public int getPosizioneY() {
        return posizioneY;
    }

    public int getDimensione() {
        return dimensione;
    }

  //  public abstract void disegna(GraphicsContext gc); 
}