import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import praktikum.Bun;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    private Bun bun;

    @BeforeEach
    public void beforeEach() {
        bun = new Bun("black bun", 100);
    }

    @Test
    @DisplayName("Метод getName() возвращает имя булки")
    public void getNameReturnNameBun() {
        String expectedName = "black bun";
        String actualName = bun.getName();
        assertEquals(expectedName, actualName,"Название булки должно быть 'black bun'");
    }

    @Test
    @DisplayName("Метод getPrice() возвращает цену булки")
    public void getPriceReturnPriceBun() {
        float expectedPrice = 100;
        float actualPrice = bun.getPrice();
        assertEquals(expectedPrice, actualPrice,0.001f,"Цена булки должна быть 100");
    }
}
