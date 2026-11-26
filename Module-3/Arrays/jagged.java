class jagged
{    
	public static void main(String args[])   
	 {       
		 int x[][]=new int[2][];   	//jagged array contain two 1D array       
		// create 2 more 1D array as part of x        
		x[0]=new int[2];        
		x[1]=new int[3];       
		// store 2 elements into first array       
		x[0][0]=10;        
		x[0][1]=11;      		
		//store 3 elements into second array       
		 x[1][0]=12;       
		 x[1][1]=13;        
		 x[1][2]=14;
		//display first array        
		for (int i=0;i<2;i++)         
 		System.out.print(x[0][i] +",");        
		System.out.println();        
		//display second array       
 		for (int i=0;i<3;i++)            
		System.out.print(x[1][i] +",");            
    }
}
