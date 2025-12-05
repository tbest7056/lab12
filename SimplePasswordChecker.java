import java.util.Scanner;
public class SimplePasswordChecker { public static String checkStrength(String password) {
        boolean hasUpper = false;
        boolean hasDigit = false;
        for (char c : password.toCharArray()) { if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isDigit(c)) hasDigit = true;
        } if (password.length() >= 8 && hasUpper && hasDigit) { return "good";
        } else if ((hasUpper || hasDigit) && password.length() >= 8) { return "ok";
        } else { return "weak";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Make a Password: ");
        String pwd = sc.nextLine();
        System.out.println("Strength: " + checkStrength(pwd));
        sc.close();
    }
}
