package Bai1;

public class Phan1 {
    /*
    * vì sao lỗi "trừ kho nhưng không lưu trong lịch sử"
    * nguyên nhân chính : JDBC mặc định Auto_commit = True
    *
    * có 3 lỗi chính
    * lỗi 1 :
    * ps1.executeUpdate()
    * trừ thuốc trong kho
    * tự động COMMIT ngay
    *
    * lỗi 2:
    * int x= 10/0
    * lỗi runtime (chia cho 0)
    *
    * lỗi 3:
    * ps2.executeUpdate();
    * không bao giờ chạy
    *
    *
    * vì sao không ROLLBACK
    * vì auto-Commit = true
    *
    * mỗi câu SQL = 1 transaction riêng biệt
    * không có điểm giao dịch chung
    * */
}
