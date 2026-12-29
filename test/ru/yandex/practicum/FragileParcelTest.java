package ru.yandex.practicum;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.FragileParcel;

public class FragileParcelTest {
    private final FragileParcel fragileParcel = new FragileParcel(3, "Glass", "Moscow", 4);
    private final FragileParcel fragileParcel1 = new FragileParcel(1, "Glass", "Moscow", 4);
    private final FragileParcel fragileParcel2 = new FragileParcel(6, "Glass", "Moscow", 4);

    @Test
    public void shouldBe12WhenFragileParcelWeight3() {
        Assertions.assertEquals(12, fragileParcel.calculateDeliveryCost());
    }

    @Test
    public void shouldBe4WhenFragileParcelWeight1() {
        Assertions.assertEquals(4, fragileParcel1.calculateDeliveryCost());
    }

    @Test
    public void shouldBe24WhenFragileParcelWeight6() {
        Assertions.assertEquals(24, fragileParcel2.calculateDeliveryCost());
    }
}
