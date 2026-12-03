import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    void czyDoskonalaJezeliLiczba1() {
        Assertions.assertFalse(Kalkulator.czyDoskonala(1));
    }
    @Test
    void czyDoskonalaJezeliLiczba5() {
        Assertions.assertFalse(Kalkulator.czyDoskonala(5));
    }
    @Test
    void czyDoskonalaJezeliMalaLiczbaDoskonala() {
        Assertions.assertFalse(Kalkulator.czyDoskonala(6));
    }
    @Test
    void czyDoskonalaJezeliDuzaLiczbaDoskonala() {
        Assertions.assertFalse(Kalkulator.czyDoskonala(8128));
    }
}