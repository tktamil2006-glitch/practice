
public class Task7 {
    public static void main(String[] args) {
        CharacterFinder cf=new CharacterFinder();
        System.out.println(cf.word.indexOf('g'));
        System.out.println(cf.word.indexOf('m')+1);
        System.out.println(cf.word.contains("z"));

    }
}
class CharacterFinder {
    String word="Programming";

}
