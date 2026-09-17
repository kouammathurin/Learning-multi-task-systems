/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author kouam
 */
public class Compteur1 extends Thread {
    private String nom;
    public Compteur1(String name){
        nom=name;// this permet davoir acess a un attribute prive:non erreu de ma part:""this sert a designer linstance courant pour eviter confusion si javis this.nom=nom
       
    }
    @Override
    public void run(){
        for(int i=1; i<=10; i++){
            System.out.println(nom + " : " + i);
        }
    }
    public static void main(String[] args){
        Compteur1 t1= new Compteur1("t1");
        Compteur1 t2= new Compteur1("t2");
         t1.start();
         t2.start();
    }
}
