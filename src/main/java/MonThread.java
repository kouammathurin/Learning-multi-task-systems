/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author kouam
 */
public class MonThread extends Thread {
     
    @Override
    public void run(){
        System.out.println("I am Mathurin");
    }
        public static void main(String[] args){
            MonThread t = new MonThread();
            t.start(); // start cest une method  de Thread, MonThread herite de cest methode. la method Start met en marche run mais celui ci a ete override 
        }
       } 
    /*start() est une méthode de la classe Thread. 
        Comme MonThread hérite de Thread, MonThread peut utiliser start(). 
                Quand on appelle start(), Java démarre un nouveau thread qui exécute la méthode run(). 
Comme run() a été redéfinie (@Override) dans MonThread, c'est notre version de run() qui est exécutée.
    

*/