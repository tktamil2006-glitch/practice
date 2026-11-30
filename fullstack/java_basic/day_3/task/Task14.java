public class Task14 {
    public static void main(String[] args) {
        String url = "https://www.google.com";
        if(url.startsWith("https://")){
            System.out.println("sequred web search");
        }
        else {
            System.out.println("invalid portal");
        }
    }
}
