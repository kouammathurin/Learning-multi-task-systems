

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author kouam
 */
public class Compteur extends Thread{
    @Override
    public void run(){
        for(int i=1;i<=10; i++){
            System.out.println(i);
           try {
               Thread.sleep(500);
           }
           catch (InterruptedException e){
               throw new Error("error",e);
           }
        }
    }
        public static void main(String[] args){
          Compteur t= new Compteur();
          t.start();//Le livreur essaye de dormir tranquillement pendant 500 ms.Si quelqu'un le réveille en sursaut pendant sa sieste (par exemple si le téléphone sonne), il attrape ce réveil brutal (InterruptedException) et exécute ce qui est dans le bloc catch
            
        }
        
    }
   
