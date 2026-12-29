package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.StandardParcel;

public class StandardParcelTest {

    private final StandardParcel standardParcel1 = new StandardParcel(5, "Coffee", "Moscow", 3);
    private final StandardParcel standardParcel2 = new StandardParcel(1, "Coffee", "Moscow", 3);
    private final StandardParcel standardParcel3 = new StandardParcel(10, "Coffee", "Moscow", 3);



    @Test
    public void shouldBe10WhenStandardParcelWeight5() {
        Assertions.assertEquals(10, standardParcel1.calculateDeliveryCost());
    }

    @Test
    public void shouldBe2WhenStandardParcelWeight1() {
        Assertions.assertEquals(2, standardParcel2.calculateDeliveryCost());
    }

    @Test
    public void shouldBe20WhenStandardParcelWeight10() {
        Assertions.assertEquals(20, standardParcel3.calculateDeliveryCost());
    }




}
