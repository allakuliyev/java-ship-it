package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.PerishableParcel;

public class PerishableParcelTest {
    private final PerishableParcel perishableParcel = new PerishableParcel(5, "Ice cream", "Moscow", 3, 15);
    private final PerishableParcel perishableParcel1 = new PerishableParcel(1, "Milk","Moscow", 1, 7);

    @Test
    public void shouldBe15WhenPerishableParcelWeight5() {
        Assertions.assertEquals(15, perishableParcel.calculateDeliveryCost());
    }

    @Test
    public void shouldBe3WhenPerishableParcelWeight1() {
        Assertions.assertEquals(3, perishableParcel1.calculateDeliveryCost());
    }

    @Test
    public void shouldReturnTrueWhenParcelIsExpired() {
        Assertions.assertTrue(perishableParcel.isExpired(30));
    }

    @Test
    public void shouldReturnFalseWhenParcelIsNotExpired() {
        Assertions.assertFalse(perishableParcel.isExpired(13));
    }

    @Test
    public void shouldReturnFalseWhenCurrentDayIsLastDayOfShelfLife() {
        Assertions.assertFalse(perishableParcel.isExpired(18));
    }
}
