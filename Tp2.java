public class Tp2 {


    public static void main(String[] argv){
        for (String s : argv)
            System.out.println(s);

     
    } //en C arg[0] est le nom du programme
}

/*class Joueur {

    private static int taille_limite=3;
    private static Joueur[] liste=new Joueur[taille_limite];

    private static int compteur;
    private String nom;

    public Joueur(String nom){

        if (compteur==taille_limite){
            System.out.println("nombre limite de joueurs atteint");
        }

        this.nom=nom;
        liste[compteur]=this;
        compteur++; 

    }

    public String getNom(){

        return this.nom;

    }

    public static void main(String[] argv){

        Joueur joueur1=new Joueur("marc");
        {

            System.out.println(Joueur.liste[i].getNom());


        }

        return;
        



    }


   


}*/



class Liste {

    private static int compteur;
    private static String[] tableau = new String[24];

    public Liste(char c) {
        tableau[compteur]+=c;
        compteur++;
    }

    /*public String getString(){
        return 
    }*/

    public static void main(String [] argv){

        
        Liste chaine1=new Liste('a');
        Liste chaine2=new Liste('b');
        for(int i=0;i<compteur;i++){

            System.out.println(chaine2.tableau[i]);

        }
        



    }



}