package com.cgsl.neura.bean;

import java.util.Comparator;

public class HmsPriceComparator implements Comparator {
	
	  public boolean equals(Object obj){
	  	   return true;
	  }

       public int compare(Object o1, Object o2){
       	  PricingComparisionVO pcvo1 =null;
       	  PricingComparisionVO pcvo2 =null;
       	   if(o1 instanceof PricingComparisionVO && o2 instanceof PricingComparisionVO ){
       	   	  pcvo1 = (PricingComparisionVO)o1;
       	   	  pcvo2 = (PricingComparisionVO)o2;
       	   	  if(pcvo1.getMaterialID().equals(pcvo2.getMaterialID())){
       	   	  	if(pcvo1.getPrice() == pcvo2.getPrice())
       	   	  		 return 0;
       	   	    else if(pcvo1.getPrice()>pcvo2.getPrice())
       	   	  	     return 1;
       	   	  	else 
       	   	  	     return -1;
       	   	  }else{
       	   	  	 return 0;
       	   	   }
       	      }
       	   	  return 0;
       	    }
       	   
   }
       	    
       

