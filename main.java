/******************************************************************************


import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    Scanner s= new Scanner(System.in);
	    int r=s.nextInt();
	    int c=s.nextInt();
	    int n=s.nextInt();
	    if(n>r*c)
	    	    {
	     	System.out.println("invalid");   
	    }
	    else if(n>=1 && n<=c)
	    {
	    	System.out.println("yes");    
	    }
	    else if(n%c==1 ||n%c==0){
	        	System.out.println("yes");
	    }
	    else{
	        	System.out.println("no");
	    }
	}
    
}
	     
