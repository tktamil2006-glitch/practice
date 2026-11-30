public class Task18 {
    public static void main(String[] args) {
        String email="student@gmail.com";
        if(email.isEmpty()){
            System.out.println("email is empty ");

        }
        else{
            if (email.contains("@")){
                if(email.endsWith(".com")){
                    if(email.startsWith("student")){
                        System.out.println("its a proper student mail");
                    }else{
                        System.out.println("it dosent contain not so its not valid ");
                    }
                    
                }
                else{
                    System.out.println("it dosent contain '.com' so its not valid ");
                }
            }
            else{
                System.out.println("it dosent contain '@' so its not valid ");
            }
        }

    }
}

