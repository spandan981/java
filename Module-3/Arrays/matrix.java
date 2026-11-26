class matrix
{    
	public static void main(String args[])    
	{        
		float[][] x={{1.1f, 1.2f, 1.3f},{2.1f,2.2f,2.3f},{3.1f,3.2f,3.3f}};       
		 System.out.println("Matrix is");       
		 for(int i=0;i<3;i++)       
		 {            
			for (int j=0;j<3;j++)           
			 {                
				System.out.print(x[i][j]+"\t\t");           
			 }            
			 System.out.println();        
		 }   
	 }
}