import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraSoNguyenHopLeTest {
    private KiemTraSoNguyenHopLe kiemTraSoNguyenHopLe;
    @BeforeEach
    void setUp(){
        kiemTraSoNguyenHopLe = new KiemTraSoNguyenHopLe();
    }
    @Test
    void HL_bien1(){
        assertTrue(kiemTraSoNguyenHopLe.KiemTraSoNguyen(1));
    }
    @Test
    void HL_bien2(){
        assertTrue(kiemTraSoNguyenHopLe.KiemTraSoNguyen(2));
    }
    @Test
    void HL_bien499(){
        assertTrue(kiemTraSoNguyenHopLe.KiemTraSoNguyen(499));
    }
    @Test
    void HL_bien500(){
        assertTrue(kiemTraSoNguyenHopLe.KiemTraSoNguyen(500));
    }
    @Test
    void HL_bientuongduong(){
        assertTrue(kiemTraSoNguyenHopLe.KiemTraSoNguyen(300));
    }
    @Test
    void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, () -> {kiemTraSoNguyenHopLe.KiemTraSoNguyen(0);});
    }
    @Test
    void KHL_bien501(){
        assertThrows(IllegalArgumentException.class, () -> {kiemTraSoNguyenHopLe.KiemTraSoNguyen(501);});
    }



}