package lambdaExpression.predicate.util;

import java.util.function.Predicate;

import lambdaExpression.predicate.entities.Product;

public class ProductPredicate implements Predicate<Product> {

	@Override
	public boolean test(Product p) {
		return p.getPrice() >= 100;
	}

}
