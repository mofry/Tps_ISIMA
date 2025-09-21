class Joueur {
  private int score;
  private String nom;
  private boolean actif;
  private static int compteur;



  public static int getCompteur(){
    return compteur;
  }

  


  public Joueur(String nom, int score,boolean actif) {

    this.nom=nom;
    this.score=score;
    this.actif=true;
    compteur++;

  }

  
  public Joueur() {

    this("noname", 0,true);
  }

  public int getScore(){
    return this.score;
  }
  public String getNom(){
    return this.nom;
  }

  public boolean setActif(){
    return this.actif;
  }

  public void isActif(boolean actif){
    this.actif=actif;
  }

  public void afficher() {
    System.out.println(getNom()+"["+getScore()+"]"+" "+setActif()+ " " +compteur);


    //System.out.println(getScore());
  }

  public void setScore(int new_score){
    this.score=new_score;
  }

  public void setNom(String new_nom){
    this.nom=new_nom;
  }
}



public class tp1 {
    public static void main(String[] argv) {
      // instanciation d'un joueur
      Joueur joueur1= new Joueur("momo",5,true);
      joueur1.afficher();
      Joueur joueur2=new Joueur("yaa",5,true);
      joueur2.afficher();
      Joueur joueur3=new Joueur();
       joueur3.afficher();

     
      //System.out.println(joueur1.nom); //qund les attributs de joueur sont en private ça ne marche pas vu qu'on ne peut pas directement avoir acces. On passe par afficher
      
     
    }
}
//pour la 1e question onn doit normalement avoir le ficier.class ?

