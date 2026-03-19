package utils;

public class PriceUtils {

    public static int convertPrice(String priceText)
    {
        priceText = priceText.replaceAll("[^0-9]", "");
        return Integer.parseInt(priceText);
    }

    public static int calculateTotal(int unitPrice, int quantity)
    {
        return unitPrice * quantity;
    }
}
