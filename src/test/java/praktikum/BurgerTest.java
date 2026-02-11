package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import org.junit.Before;
import static praktikum.TestConstants.*;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun bun;

    @Mock
    private Ingredient firstIngredient;

    @Mock
    private Ingredient secondIngredient;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void setBunsShouldSetBunWhenBunIsProvided() {
        burger.setBuns(bun);
        assertSame("Булочка должна быть установлена", bun, burger.bun);
    }

    @Test
    public void addIngredientShouldIncreaseIngredientsSizeWhenIngredientAdded() {
        int initialSize = burger.ingredients.size();
        burger.addIngredient(firstIngredient);
        assertEquals("Размер списка должен увеличиться на 1",
                initialSize + 1, burger.ingredients.size());
    }

    @Test
    public void addIngredientShouldContainAddedIngredientWhenIngredientAdded() {
        burger.addIngredient(firstIngredient);
        assertTrue("Список должен содержать добавленный ингредиент",
                burger.ingredients.contains(firstIngredient));
    }

    @Test
    public void addIngredientShouldAddToEndOfListWhenMultipleIngredientsAdded() {
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        assertSame("Второй ингредиент должен быть на позиции 1",
                secondIngredient, burger.ingredients.get(1));
    }

    @Test
    public void removeIngredientShouldDecreaseSizeWhenIngredientRemoved() {
        burger.addIngredient(firstIngredient);
        int initialSize = burger.ingredients.size();
        burger.removeIngredient(0);
        assertEquals("Размер должен уменьшиться на 1",
                initialSize - 1, burger.ingredients.size());
    }

    @Test
    public void removeIngredientShouldMakeListEmptyWhenOnlyIngredientRemoved() {
        burger.addIngredient(firstIngredient);
        burger.removeIngredient(0);
        assertTrue("Список должен быть пуст",
                burger.ingredients.isEmpty());
    }

    @Test
    public void moveIngredientShouldChangeOrderWhenIngredientsMoved() {
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        burger.moveIngredient(0, 1);
        assertSame("Первый ингредиент должен переместиться на позицию 1",
                firstIngredient, burger.ingredients.get(1));
    }

    @Test
    public void moveIngredientShouldKeepSizeWhenIngredientsMoved() {
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);
        int initialSize = burger.ingredients.size();
        burger.moveIngredient(0, 1);
        assertEquals("Размер не должен измениться",
                initialSize, burger.ingredients.size());
    }

    @Test
    public void getPriceShouldReturnCorrectPriceWhenBunAndIngredientsAdded() {
        when(bun.getPrice()).thenReturn(BUN_PRICE);
        when(firstIngredient.getPrice()).thenReturn(SAUCE_PRICE);
        when(secondIngredient.getPrice()).thenReturn(FILLING_PRICE);

        burger.setBuns(bun);
        burger.addIngredient(firstIngredient);
        burger.addIngredient(secondIngredient);

        float expectedPrice = BUN_PRICE * 2 + SAUCE_PRICE + FILLING_PRICE;
        assertEquals("Цена должна правильно рассчитываться",
                expectedPrice, burger.getPrice(), 0.001);
    }

    @Test
    public void getPriceShouldReturnOnlyBunPriceWhenNoIngredients() {
        when(bun.getPrice()).thenReturn(BUN_PRICE);
        burger.setBuns(bun);

        float expectedPrice = BUN_PRICE * 2;
        assertEquals("Цена далжна быть только за булочку",
                expectedPrice, burger.getPrice(), 0.001);
    }

    @Test
    public void getReceiptShouldReturnCorrectReceiptWhenBunAndIngredientAdded() {
        when(bun.getName()).thenReturn(BLACK_BUN);
        when(bun.getPrice()).thenReturn(BUN_PRICE);
        when(firstIngredient.getType()).thenReturn(IngredientType.SAUCE);
        when(firstIngredient.getName()).thenReturn(HOT_SAUCE);
        when(firstIngredient.getPrice()).thenReturn(SAUCE_PRICE);

        burger.setBuns(bun);
        burger.addIngredient(firstIngredient);

        assertEquals("Чек должен быть корректным",
                RECEIPT_WITH_INGREDIENT, burger.getReceipt());
    }

    @Test
    public void getReceiptShouldReturnReceiptWithoutIngredientsWhenOnlyBunAdded() {
        when(bun.getName()).thenReturn(WHITE_BUN);
        when(bun.getPrice()).thenReturn(BUN_PRICE_2);

        burger.setBuns(bun);

        assertEquals("Чек должен содержать только булочку",
                RECEIPT_WITHOUT_INGREDIENTS, burger.getReceipt());
    }
}
