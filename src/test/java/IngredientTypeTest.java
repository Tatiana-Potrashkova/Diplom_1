import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import praktikum.IngredientType;

import static org.junit.jupiter.api.Assertions.*;

public class IngredientTypeTest {

    @ParameterizedTest
    @EnumSource(IngredientType.class)
    @DisplayName("Проверка значений IngredientType")
    public void testIngredientTypeValues(IngredientType ingredientType) {
        assertNotNull(ingredientType);
        assertTrue(ingredientType == IngredientType.SAUCE || ingredientType == IngredientType.FILLING);
    }

    @Test
    @DisplayName("Проверка количества значений IngredientType")
    public void testIngredientTypeCountOfValues() {
        IngredientType[] values = IngredientType.values();
        assertEquals(2, values.length);
    }
}
