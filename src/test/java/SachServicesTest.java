import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SachServicesTest {
    private SachServices sachServices;

    @BeforeEach
    void setUp() {
        sachServices = new SachServices();
    }

    @Test
    void updateSach_NXH_1990() {
        sachServices.addSach(new Sach("Sach 1", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        Sach sach = new Sach("Sach 1", "Nghi lon lam lon", "Hoang Anh", 1990, 20000);
        assertTrue(sachServices.updateSach(sach));
    }

    @Test
    void updateSach_NXH_1991() {
        sachServices.addSach(new Sach("Sach 2", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        Sach sach = new Sach("Sach 2", "Nghi lon lam lon", "Hoang Anh", 1991, 20000);
        assertTrue(sachServices.updateSach(sach));
    }

    @Test
    void updateSach_NXH_2024() {
        sachServices.addSach(new Sach("Sach 3", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        Sach sach = new Sach("Sach 3", "Nghi lon lam lon", "Hoang Anh", 2024, 20000);
        assertTrue(sachServices.updateSach(sach));
    }

    @Test
    void updateSach_NXH_2025() {
        sachServices.addSach(new Sach("Sach 4", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        Sach sach = new Sach("Sach 4", "Nghi lon lam lon", "Hoang Anh", 2025, 20000);
        assertTrue(sachServices.updateSach(sach));
    }

    @Test
    void updateSach_NXH_1989(){
        sachServices.addSach(new Sach("Sach 5", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        assertThrows(IllegalArgumentException.class, () -> sachServices.updateSach(new Sach("Sach 5", "Nghi lon lam lon", "Hoang Anh", 1989, 20000)));
    }
    @Test
    void updateSach_NXH_2026(){
        sachServices.addSach(new Sach("Sach 6", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        assertThrows(IllegalArgumentException.class, () -> sachServices.updateSach(new Sach("Sach 6", "Nghi lon lam lon", "Hoang Anh", 2026, 20000)));
    }
    @Test
    void updateSach_trong_ma(){
        sachServices.addSach(new Sach("Sach 7", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        assertThrows(IllegalArgumentException.class, () -> sachServices.updateSach(new Sach("", "Nghi lon lam lon", "Hoang Anh", 2025, 20000)));
    }
    @Test
    void updateSach_trong_ten(){
        sachServices.addSach(new Sach("Sach 8", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        assertThrows(IllegalArgumentException.class, () -> sachServices.updateSach(new Sach("Sach 8", "", "Hoang Anh", 2025, 20000)));
    }
    @Test
    void updateSach_trong_tac_gia(){
        sachServices.addSach(new Sach("Sach 9", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        assertThrows(IllegalArgumentException.class, () -> sachServices.updateSach(new Sach("Sach 9", "Nghi lon lam lon", "", 2025, 20000)));
    }
    @Test
    void updateSach_giakhonghople(){
        sachServices.addSach(new Sach("Sach 10", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        assertThrows(IllegalArgumentException.class, () -> sachServices.updateSach(new Sach("Sach 10", "Nghi lon lam lon", "Hoang Anh", 2025, 0)));
    }
    @Test
    void updateSach_makhongtontai(){
        sachServices.addSach(new Sach("Sach 11", "Nghi lon lam lon", "Hoang Anh", 2000, 20000));
        assertThrows(IllegalArgumentException.class, () -> sachServices.updateSach(new Sach("Sach 111112", "Nghi lon lam lon", "Hoang Anh", 2025, 20000)));
    }
}
