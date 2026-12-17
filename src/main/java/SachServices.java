import java.util.ArrayList;
import java.util.List;

public class SachServices {
    private List<Sach> listSach = new ArrayList<>();

    private void validate(Sach sach){
        if(sach == null){
            throw new IllegalArgumentException("Khong duoc bo trong sach");
        }
        if(sach.getMaSach() == null || sach.getMaSach().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong ma sach");
        }
        if(sach.getTenSach() == null || sach.getTenSach().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong ten sach");
        }
        if(sach.getTacGia() == null || sach.getTacGia().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc bo trong tac gia sach");
        }
        if(sach.getNamXuatBan() < 1990 || sach.getNamXuatBan() > 2025){
            throw new IllegalArgumentException("Khong duoc bo trong nam xuat ban");
        }
        if(sach.getGia() <= 0){
            throw new IllegalArgumentException("Khong duoc bo trong gia");
        }
    }
    public boolean addSach(Sach sach){
        validate(sach);
        listSach.add(sach);
        return true;
    }
    public boolean updateSach(Sach sach){
        validate(sach);
        for(Sach sach1 : listSach){
            if(sach1.getMaSach().equals(sach.getMaSach())){
                sach1.setTenSach(sach.getTenSach());
                sach1.setTacGia(sach.getTacGia());
                sach1.setNamXuatBan(sach.getNamXuatBan());
                sach1.setGia(sach.getGia());
                return true;
            }
        }
        throw  new IllegalArgumentException("Khong tim thay ma sach de sua");
    }
}
