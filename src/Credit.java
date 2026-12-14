// Kredit va uning hisob-kitobi (annuitet usuli)
public class Credit {
    double amount;   // kredit miqdori
    double rate;     // yillik foiz
    int months;      // muddat (oy)

    Credit(double amount, double rate, int months) {
        this.amount = amount;
        this.rate = rate;
        this.months = months;
    }

    // Oylik to'lov: A = S * i / (1 - (1 + i)^(-n))
    double monthlyPayment() {
        double i = rate / 12 / 100;   // oylik foiz stavkasi
        return amount * i / (1 - Math.pow(1 + i, -months));
    }

    // Umumiy to'lov
    double totalPayment() {
        return monthlyPayment() * months;
    }

    // Foiz sifatida to'lanadigan summa
    double totalInterest() {
        return totalPayment() - amount;
    }

    // To'lov jadvali
    void printSchedule() {
        double i = rate / 12 / 100;
        double balance = amount;
        double payment = monthlyPayment();

        System.out.println("\nOy |   Oylik to'lov |  Asosiy qarz |        Foiz |    Qoldiq qarz");
        System.out.println("---+----------------+--------------+-------------+---------------");
        for (int m = 1; m <= months; m++) {
            double interest = balance * i;
            double principal = payment - interest;
            balance = balance - principal;
            if (balance < 0.5) balance = 0;
            System.out.printf("%2d | %14.0f | %12.0f | %11.0f | %14.0f%n",
                    m, payment, principal, interest, balance);
        }
    }
}
