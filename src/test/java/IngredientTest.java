import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IngredientTest {

    private static final IngredientType TEST_TYPE = IngredientType.SAUCE;
    private static final String TEST_NAME = "hot sauce";
    private static final float TEST_PRICE = 100;

    private Ingredient ingredient;

    @BeforeEach
    public void beforeEach() {
        ingredient = new Ingredient(TEST_TYPE, TEST_NAME, TEST_PRICE);
    }

    @Test
    @DisplayName("Метод getType() возвращает тип ингредиента")
    public void getTypeReturnIngredientType() {
        assertEquals(TEST_TYPE, ingredient.getType(), "Тип ингредиента должен быть 'SAUCE'");
    }

    @Test
    @DisplayName("Метод getName() возвращает название ингредиента")
    public void getNameIngredient() {
        assertEquals(TEST_NAME, ingredient.getName(), "Название ингредиента должно быть 'hot sauce'");
    }

    @Test
    @DisplayName("Метод getPrice() возвращает цену ингредиента")
    public void getPriceIngredient() {
        assertEquals(TEST_PRICE, ingredient.getPrice(), 0.001f, "Цена ингредиента должна быть 100");
    }
}
