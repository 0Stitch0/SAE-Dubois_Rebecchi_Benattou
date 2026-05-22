package universite_paris8.iut.mdubois.killer_princess.modele;

public class Entite {

    private int x; //x =  droite gauche en deplacement
    private int y; //uy = haut bas en deplacement
    private Carte carte;
    //private int ptVie;
    int vitesse; // a voir si certain vont plus vite ex rat plus rapide que soldat ??
    private int hautEntit = 40;
    private int largEntit = 30;
    private final int minCarteX=0;
    private final int maxCarteX=200;
    private final int minCarteY=0;
    private final int maxCarteY=200;

    public Entite(int x, int y, Carte carte, int vitesse){
       this.x=x;
       this.y=y;
       this.carte=carte;
       this.vitesse=vitesse;
    }

    // mouvement hitboxObst

    public void deplacment(int deplaX, int deplaY){
        int nextPosiX=getX()+vitesse*deplaX;
        int nextPosiY=getY()+vitesse*deplaY;

        if(nextPosiX < minCarteX && nextPosiY < minCarteY){
            nextPosiX=minCarteX;
            nextPosiY=minCarteY;
        }
        else if(nextPosiX + largEntit >maxCarteX && nextPosiY+largEntit>maxCarteY){
            nextPosiX=maxCarteX-largEntit;
            nextPosiY=maxCarteY+largEntit;
        }

    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }
}
