import java.util.Scanner;
public class kullanıcı_girişi {
    public static void main(String[] args) {
        String username, password;
        Scanner input = new Scanner(System.in);

        System.out.print("kullancıı adınız");
        username = input.nextLine();

        System.out.println("şifreniz");
        password = input.nextLine();

        if(username.equals("aras") && password.equals("1234")){
            System.out.println("giriş yaptınız");
            System.exit(0);

        }else{
            System.out.println("hatalı giriş yaptınız!");
            System.exit(0);
        }


    }
}
