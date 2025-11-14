import java.util.Scanner;


class VowelRemover {
    String input;

    
    VowelRemover(String str) {
        input = str;
    }

 
    String removeVowels() {
        return input.replaceAll("[AEIOUaeiou]", "");
    }
}


public class Vowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        
        VowelRemover remover = new VowelRemover(str);

        
        System.out.println("String after removing vowels: " + remover.removeVowels());

        sc.close();
    }
}
