class charextract3 
 {
    public static void main(String[] args) 
    { 
        String str = "JavaGuides";
        char[] charArray = str.toCharArray();
        System.out.println(charArray);
        char[] dst = new char[5];
        str.getChars(4, 9, dst, 0);
        System.out.println(dst);
    }    
 }
