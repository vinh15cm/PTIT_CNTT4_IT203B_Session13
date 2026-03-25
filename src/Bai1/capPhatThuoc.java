//package Bai1;
//
//import java.sql.PreparedStatement;
//
//public void capPhatThuoc(int medicineId , int patientId){
//Connection conn = null;
//
//try{
//    conn = DatabaseManager.getConnection();
//
//    // tat auto commit
//    conn.setAutoCommit(false);
//
//    //-----1. tru kho ------
//    String sqlUpdateInventory =
//            "UPDATE Medicine_Inventory SET quantity = quantity -1 WHERE medicine_id = ?";
//    PreparedStatement ps1 = conn.prepareStatement(sqlUpdateInventory);
//    ps1.setInt(1,medicineId);
//    ps1.executeUpdate();
//
//    // gia lap loi
//
//    int x = 10/0;
//
//    // 2, ghi lich su
//    String sqlInsertHistory =
//            "INSERT INTO Prescription_History (patient_id,medicine_id,date) VALUES (?,?,GETDATE())";
//    PreparedStatement ps2 = conn.prepareStatement(sqlInsertHistory);
//    ps2.setInt(1,patientId);
//    ps2.setInt(2,medicineId);
//    ps2.executeUpdate();
//
//    //commit khi moi thu ok
//    conn.commit();
//
//    System.out.println("Cap phat thuoc thanh cong!");
//    }catch (Exception e){
//    try{
//        if (conn != null) {
//            conn.rollback();
//        }
//        catch(Exception ex){
//            ex.printStackTrace();
//        }
//        System.out.println("Loi:" + e.getMessage());
//    }finally {
//        try {
//            if (conn != null) {
//                conn.setAutoCommit(true);
//                conn.close();
//            }
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//    }
//}

