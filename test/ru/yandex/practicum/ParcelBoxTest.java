import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ParcelBoxTest {
    private final ParcelBox<Parcel> parcelBox = new ParcelBox<>(25);

    private final StandardParcel standardParcel1 = new StandardParcel(5, "Toys", "New York", 1);
    private final StandardParcel standardParcel2 = new StandardParcel(10, "Apple", "New York", 1);
    private final StandardParcel standardParcel3 = new StandardParcel(10, "Orange", "New York", 1);
    private final StandardParcel standardParcel4 = new StandardParcel(10, "Carrot", "New York", 1);

    @Test
    public void shouldAddParcelWhenWeightIs10AndLimitIs25() {
        parcelBox.addParcels(standardParcel2);
        Assertions.assertEquals(10, parcelBox.getCurrentBoxWeight());
    }

    @Test
    public void shouldNotAddLastParcelWhenWeightIs30AndLimitIs25() {
        parcelBox.addParcels(standardParcel2);
        parcelBox.addParcels(standardParcel3);
        parcelBox.addParcels(standardParcel4);
        Assertions.assertEquals(20, parcelBox.getCurrentBoxWeight());
    }
    @Test
    public void shouldAddParcelWhenTotalWeightIsExactly25() {
        parcelBox.addParcels(standardParcel2);
        parcelBox.addParcels(standardParcel3);
        parcelBox.addParcels(standardParcel1);
        Assertions.assertEquals(25, parcelBox.getCurrentBoxWeight());
    }
}
