public class KiemTraSoNguyenHopLe {
    public boolean KiemTraSoNguyen(int so){
        if(so < 1 || so > 500){
            throw new IllegalArgumentException("So nguyen duong hop le tu 1 -> 500");
        }
        return  true;
    }
}
