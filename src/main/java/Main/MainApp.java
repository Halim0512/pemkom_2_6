package Main;

import com.mycompany.absensi.User;
import com.mycompany.absensi.LogAbsensi;
import com.mycompany.absensi.dao.DataAccessObject;
import java.time.LocalDateTime;

public class MainApp {

    public static void main(String[] args) {

        // DAO USER
        DataAccessObject<User> userDAO = new DataAccessObject<>();

        User u1 = new User();
        u1.setUidRfid("111");
        u1.setIdKaryawan("K001");
        u1.setNamaLengkap("Halim");
        u1.setNim("22001");
        u1.setProgramStudi("Informatika");

        userDAO.add(u1);

        // DAO LOG
        DataAccessObject<LogAbsensi> logDAO = new DataAccessObject<>();

        LogAbsensi log1 = new LogAbsensi(
                "L001",
                "111",
                LocalDateTime.now(),
                "HADIR"
        );

        logDAO.add(log1);

        // OUTPUT USER
        System.out.println("=== DATA USER ===");
        for (User u : userDAO.getAll()) {
            System.out.println(u);
        }

        // OUTPUT LOG
        System.out.println("=== DATA LOG ===");
        for (LogAbsensi l : logDAO.getAll()) {
            System.out.println(l);
        }
    }
}