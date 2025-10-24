public interface Billable {
    float monthlyCharge(float forMonth); // расчёт списания за месяц (с учётом статуса/скидок)
}