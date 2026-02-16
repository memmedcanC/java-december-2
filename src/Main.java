import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User("Samir","Eliyev","Host",12345L,18));
        users.add(new User("Chingiz1","Huseynov2","rhtr",545321L,185));
        users.add(new User("Chingiz2","Huseynov3","tyjty",546321L,184));
        users.add(new User("Chingiz3","Huseynov4","Chtrytyina",543821L,183));
        users.add(new User("Chingiz4","ghhjf","ryjy",543421L,182));
        users.add(new User("Chingiz","Huseynov","China",54321L,18));

        Scanner sc = new Scanner(System.in);
        System.out.print("Username: ");
        String usernameTest = sc.nextLine();//China
        boolean isTrue = true;

        for (int i = 0; i < users.size(); i++) {
            if(usernameTest.equals(users.get(i).username)){
                System.out.println(users.get(i).toString());
                isTrue = true;
                break;
            }else{
                isTrue = false;
            }
        }

        if (!isTrue){
            System.out.print(usernameTest);
            System.err.println(" adli istifadeci tapilmadi");
        }


    }
}


