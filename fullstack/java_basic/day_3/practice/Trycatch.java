public class Trycatch {
    public static void main(String[] args) {
        /* null pointer exception 
        String str=null;

        try{
            System.out.println(str.length());
        }
        catch{
            System.out.println("string null ");
        }*/
       /* array out of bound 
       int arr[]={1,2,3,4,5,6,7,};
        try{
            System.out.println(arr[10]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index out of bound");
        }*/
       /*
       String str="dinesh";
       try {
        System.out.println(str.charAt(11));
       }
       catch(StringIndexOutOfBoundsException e){
        System.out.println("String is out of bound........?");
        
       }
        */
    /* NumberFormatException
       String str="abc";
       
       try {
            int number=Integer.parseInt(str);
            System.out.println(number);

        }
       catch(NumberFormatException e){
        System.out.println("number is out ...?");
        
       }
        */
        String str="dinesh";
       try {
        System.out.println(str.charAt(11));
       }
       catch(StringIndexOutOfBoundsException e){
        System.out.println("String is out of bound........?");
        
       }


    }
}
