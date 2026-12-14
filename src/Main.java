import java.util.Scanner;

// Bank krediti hisoblagichi
// Talaba: Amonov Asilbek, DI-123 guruh
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(java.util.Locale.US);   // kasr son nuqta bilan: 24.5

        System.out.println("=== BANK KREDITI HISOBLAGICHI ===");
        System.out.println("Kredit miqdori (so'm):");
        double amount = sc.nextDouble();
        System.out.println("Yillik foiz (%):");
        double rate = sc.nextDouble();
        System.out.println("Muddat (oy):");
        int months = sc.nextInt();

        System.out.println();
        System.out.printf("Kiritildi: %.0f so'm, %.1f%% yillik, %d oy%n", amount, rate, months);

        Credit credit = new Credit(amount, rate, months);

        System.out.printf("Oylik to'lov:      %.0f so'm%n", credit.monthlyPayment());
        System.out.printf("Umumiy to'lov:     %.0f so'm%n", credit.totalPayment());
        System.out.printf("Foiz uchun to'lov: %.0f so'm%n", credit.totalInterest());

        credit.printSchedule();
        sc.close();
    }
}
