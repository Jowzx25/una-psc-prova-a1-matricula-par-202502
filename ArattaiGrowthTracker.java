// Mateus Célio Mafra RA: 42521334

import java.util.Scanner;
public class ArattaiGrowthTracker
{
	public static void main(String[] args) {
	  
	   int downloadsDiarios[] = {850000, 1050000, 1100000, 950000, 1200000, 1000000, 850000};
	   String diasDaSemana[]= {"Dom", "Seg", "Ter", "Qua", "Qui", "Sex", "Sáb"};
	   int soma=0,maior=0,menor=0,diasAcimaDaMeta=0,download=0;
	   String dia="";
	   
	   
	   for(int i=0; i<7;i++){
	       
	       soma+=downloadsDiarios[i];
	       
	   }
	   
	   System.out.println("Total de downloads da semana: "+soma);
	   
	   for(int i=0;i<7;i++){
	       
	       if(downloadsDiarios[i]>maior){
	           
	           maior=downloadsDiarios[i];
	           dia=diasDaSemana[i];
	           }
	       }
	   System.out.println("Dia de Pico de Downloads: "+dia+" com "+maior+" downloads");
	    menor=maior;
	    for(int i=0;i<7;i++){
	        
	        if(downloadsDiarios[i]<menor){
	            
	            menor=downloadsDiarios[i];
	            dia=diasDaSemana[i];
	            
	        } }
	        System.out.println("Dia de minimo de Downloads: "+dia+" com "+menor+" downloads");
	        
	        for(int i=0;i<7;i++){
	            
	            if(downloadsDiarios[i]>1000000){
	                diasAcimaDaMeta++;
  	                System.out.println(diasDaSemana[i]+" SUCESSO ("+downloadsDiarios[i]+" downloads)");}
  	            else{ 
	                System.out.println(diasDaSemana[i]+" NÃO ATINGIU ("+downloadsDiarios[i]+" downloads)");
	            }
	        }
	        System.out.println("O Arattai superou a meta diária em "+diasAcimaDaMeta+ " dias esta semana.");
	       
	    
	}
}
