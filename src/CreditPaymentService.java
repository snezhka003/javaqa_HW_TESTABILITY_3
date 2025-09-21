public class CreditPaymentService {

    public int calculate(int creditSum, double rateMonth, int period) {

        //int annulatoryContr = (int) (creditSum * (rateMonth * (Math.pow(1 + rateMonth, period))) / (Math.pow(1 + rateMonth, period)) - 1); с такой формулой почему-то считает неверно, пришлось разбить на отдельные переменные.

        double rate = 1 + rateMonth;
        double rateMonthPow = Math.pow(rate, period);
        double x = rateMonth * rateMonthPow;
        double y = rateMonthPow - 1;
        double z = x / y;

        int annulatoryContr =  (int) (creditSum * z);


        // S × [i × (1 + i)^n] / [(1 + i)^n — 1] - формула расчета аннуитетного платежа

        return annulatoryContr;
    }
}
