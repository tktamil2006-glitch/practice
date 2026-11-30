
public class Task10 {
    public static void main(String[] args) {
        TextEditor te =new TextEditor();
        System.out.println(te.sentence);
        System.out.println(te.sentence.replace("python", "java"));
        
        System.out.println(te.sentence.replaceAll("o", "O"));


    }
}
class TextEditor{
    String sentence="i love python programing";

}