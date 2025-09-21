public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();

        double rateMonth = (9.99 / 12) / 100;
        int creditSum = 1_000_000;

        System.out.println();
        System.out.println("Ежемесячный платеж по кредиту на срок 12 месяцев:");
        System.out.println(service.calculate(creditSum, rateMonth, 12));

        System.out.println();
        System.out.println("Ежемесячный платеж по кредиту на срок 24 месяца:");
        System.out.println(service.calculate(creditSum, rateMonth, 24));

        System.out.println();
        System.out.println("Ежемесячный платеж по кредиту на срок 36 месяцев:");
        System.out.println(service.calculate(creditSum, rateMonth, 36));
    }
}