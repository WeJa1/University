package h2;


public class H2_main {
    public static void main(String[] args) {
    	int i = 68, j = 7, k = 12, min, max; 
    	
    	
    	if(i < j && i < k ) {
    	min = i ; 
    	System.out.println(min);
    	}
    		else if(j < i && j < k ) {
    			min = j ;
    			System.out.println(min);
    		}
    	
    			else {
    					min = k ;
    					System.out.println(min);
    				}
    	
    	
    	
    	
    	
    	if(i > j && i > k ) {
    		max = i ;
    		System.out.println(max);
        	}
        	else if(j > i && j > k ) {
        		max = j ;
        		System.out.println(max);
            	}
        	
        		else {
        			max = k ;
        			System.out.println(max);
        			}
    	
    	
    	
    	
    }
    }