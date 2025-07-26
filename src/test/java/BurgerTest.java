import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun bun;
    @Mock
    private Ingredient ingredientSauce;
    @Mock
    private Ingredient ingredientFilling;

    @BeforeEach
    public void beforeEach() {
        burger = new Burger();
    }

    @Test
    @DisplayName("Метод setBuns(Bun bun) устанавливает булку")
    public void setBunsShouldSetBun() {
        burger.setBuns(bun);
        assertSame(bun, burger.bun);
    }

    @Test
    @DisplayName("Метод addIngredient(Ingredient ingredient) добавляет ингредиент")
    public void addIngredientShouldAddToIngredientsList() {
        burger.addIngredient(ingredientFilling);
        assertEquals(1, burger.ingredients.size());
        assertSame(ingredientFilling, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("Метод removeIngredient(int index) удаляет ингредиент")
    public void removeIngredientShouldRemoveFromIngredientsList() {
        burger.addIngredient(ingredientFilling);
        burger.addIngredient(ingredientSauce);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
        assertSame(ingredientSauce, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("Метод moveIngredient(int index, int newIndex) меняет ингредиенты местами")
    public void moveIngredientShouldChangeIngredientIndex() {
        burger.addIngredient(ingredientFilling);
        burger.addIngredient(ingredientSauce);
        burger.moveIngredient(1, 0);
        assertSame(ingredientFilling, burger.ingredients.get(1));
        assertSame(ingredientSauce, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("Метод getPrice() возвращает цену бургера")
    public void getPriceReturnBurgerPrice() {
        burger.setBuns(bun);
        Mockito.when(bun.getPrice()).thenReturn(200f);
        burger.addIngredient(ingredientFilling);
        Mockito.when(ingredientFilling.getPrice()).thenReturn(200f);
        burger.addIngredient(ingredientSauce);
        Mockito.when(ingredientSauce.getPrice()).thenReturn(300f);

        float expectedBurgerPrice = 200f * 2 + 200f + 300f;
        assertEquals(expectedBurgerPrice, burger.getPrice());
    }

    @Test
    @DisplayName("Метод getReceipt() возвращает чек бургера")
    public void getReceiptReturnReceipt() {
        Mockito.when(bun.getName()).thenReturn("white bun");
        Mockito.when(bun.getPrice()).thenReturn(200f);

        Mockito.when(ingredientSauce.getType()).thenReturn(IngredientType.SAUCE);
        Mockito.when(ingredientSauce.getName()).thenReturn("chili sauce");
        Mockito.when(ingredientSauce.getPrice()).thenReturn(300f);

        Mockito.when(ingredientFilling.getType()).thenReturn(IngredientType.FILLING);
        Mockito.when(ingredientFilling.getName()).thenReturn("dinosaur");
        Mockito.when(ingredientFilling.getPrice()).thenReturn(200f);

        burger.setBuns(bun);
        burger.addIngredient(ingredientFilling);
        burger.addIngredient(ingredientSauce);

        String receipt = burger.getReceipt();

        assertAll(
                () -> assertTrue(receipt.contains("(==== white bun ====)")),
                () -> assertTrue(receipt.contains("= filling dinosaur =")),
                () -> assertTrue(receipt.contains("= sauce chili sauce =")),
                () -> assertTrue(receipt.contains(String.format("Price: %.6f", 900f)))
        );
    }
}
