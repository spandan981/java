class BreakLoopDemo 
{
    public static void main(String args[])
    {
        
        for (int i = 0; i < 10; i++) 
        {
                      
                if (i == 5)// terminate loop when i is 5.
                break; 
               System.out.println(i);
        }
        System.out.println("Loop complete.");
    }
}