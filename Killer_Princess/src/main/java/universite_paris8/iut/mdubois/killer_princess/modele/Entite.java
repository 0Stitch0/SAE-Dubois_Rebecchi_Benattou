package universite_paris8.iut.mdubois.killer_princess.modele;

public abstract class Entite {
    private int id;
    private double x;
    private double y;
    private String IdType;

    public static int i;

    public Entite(double x, double y, String libelle){
        this.id = (i+1);
        this.x = x;
        this.y = y;

        i++;
    }

    public double getX(){
        return this.x;
    }

    public double getY(){
        return this.y;
    }

    public void setX(double nvX){
        this.x = nvX;
    }

    public void setY(double nvY){
        this.y = nvY;
    }

    public String getIdType(){
        return this.IdType;
    }

}
