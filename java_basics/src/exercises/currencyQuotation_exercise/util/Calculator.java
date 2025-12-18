package exercises.currencyQuotation_exercise.util;

public class Calculator {
	public static final double IOF = 0.06;

	public static double dollarPrice;
	public static double dollarQuantity;

	public static double currentConverter() {
		return dollarPrice * dollarQuantity + (dollarQuantity * IOF) * dollarPrice;
	}
}
