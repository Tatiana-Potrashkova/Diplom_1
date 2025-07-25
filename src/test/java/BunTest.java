import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import praktikum.Bun;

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
    public void getNameReturnNameBun() {
        assertEquals(TEST_NAME, bun.getName(),"Название булки должно быть 'black bun'");
    }

    @Test
    @DisplayName("Метод getPrice() возвращает цену булки")
    public void getPriceReturnPriceBun() {
        assertEquals(TEST_PRICE, bun.getPrice(),0.001f,"Цена булки должна быть 100");
    }
}
