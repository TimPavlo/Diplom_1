package praktikum;

public class TestConstants {
    // цены
    public static final float BUN_PRICE = 100.0f;
    public static final float BUN_PRICE_2 = 200.0f;
    public static final float SAUCE_PRICE = 50.0f;
    public static final float FILLING_PRICE = 80.0f;

    // названия
    public static final String BLACK_BUN = "black bun";
    public static final String WHITE_BUN = "white bun";
    public static final String HOT_SAUCE = "hot sauce";

    // ожидаемые чеки
    public static final String RECEIPT_WITH_INGREDIENT =
            "(==== black bun ====)\r\n" +
                    "= sauce hot sauce =\r\n" +
                    "(==== black bun ====)\r\n" +
                    "\r\n" +
                    "Price: 250,000000\r\n";

    public static final String RECEIPT_WITHOUT_INGREDIENTS =
            "(==== white bun ====)\r\n" +
                    "(==== white bun ====)\r\n" +
                    "\r\n" +
                    "Price: 400,000000\r\n";
}