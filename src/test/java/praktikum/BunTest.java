package praktikum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    private static final String TEST_NAME = "black bun";
    private static final float TEST_PRICE = 100;

    private Bun bun;

    @BeforeEach
    public void beforeEach() {
        bun = new Bun(TEST_NAME, TEST_PRICE);
    }

    @Test
    @DisplayName("Метод getName() возвращает название булки")
    public void getNameReturnBunName() {
        assertEquals(TEST_NAME, bun.getName(),("Название булки должно быть '" + TEST_NAME + "'"));
    }

    @Test
    @DisplayName("Метод getPrice() возвращает цену булки")
    public void getPriceReturnBunPrice() {
        assertEquals(TEST_PRICE, bun.getPrice(),0.001f,("Цена булки должна быть " + TEST_PRICE));
    }
}
