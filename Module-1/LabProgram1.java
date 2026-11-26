public class LabProgram1
{
    // 'static' 'int' are KEYWORDS; 'totalBillsGenerated' is an IDENTIFIER
    static int totalBillsGenerated = 1; 
    public static void main(String[] args) 
    {
        // ---------- Primitive types & literals ----------
        int    itemCount   = 4;            // int literal
        double pricePerItem = 250.50;       // double literal
        float  taxRate      = 0.05f;        // float literal ('f' suffix)
        long   billId       = 1009823456L;  // long literal ('L' suffix)
        char   currencySymbol = '$';        // char literal
        boolean isMember    = true;         // boolean literal

        System.out.println("---- Primitive Types & Literals ----");
        System.out.println("Item Count: " + itemCount);
        System.out.println("Price Per Item: " + currencySymbol + pricePerItem);
        System.out.println("Tax Rate: " + taxRate);
        System.out.println("Bill ID: " + billId);
        System.out.println("Currency Symbol: " + currencySymbol);
        System.out.println("Is Member: " + isMember);
        // ---------- Variable scope demonstration ----------
        {
            int discountFlag = 1;          // local to this block only
            System.out.println("Inside block -> discountFlag = " + discountFlag);
        }
     System.out.println("Total Bills Generated: " + LabProgram1.totalBillsGenerated);
    }
}

