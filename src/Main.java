import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner input = new Scanner(System.in);
        int math, chemistry, physics;

        System.out.print("Matematik Notu: ");
        math = input.nextInt();
        System.out.print("Kimya Notu: ");
        chemistry = input.nextInt();
        System.out.print("Fizik Notu: ");
        physics = input.nextInt();

        float average = (math + chemistry + physics) / 3f;
        System.out.printf("Not ortalaması -> " + average + "\nBaşarı durumu -> " + (average > 70 ? "Geçti" : "Kaldı"));
    }
}