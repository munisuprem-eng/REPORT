import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {

    // ================= DATABASE =================

    static final String URL =
            "jdbc:postgresql://172.16.115.171:6432/ttdehrps";

    static final String USER = "postgres"; // change
    static final String PASSWORD = "password"; // change

    public static void main(String[] args) {

        try {

            // Load PostgreSQL Driver
            Class.forName("org.postgresql.Driver");

            // Connect Database
            Connection conn = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("Database Connected Successfully");

            Statement stmt = conn.createStatement();

            String query =
                    "SELECT DISTINCT " +
                    "FS.employee_id, " +
                    "htv.employee_name, " +
                    "ho.office_code, " +
                    "ho.office_name, " +
                    "v.employee_name AS pay_and_account_sup, " +
                    "vc.employee_name AS case_worker, " +
                    "co.personal_mobile AS case_woker_phone_number, " +
                    "fs.roc_no, " +
                    "fs.roc_date, " +
                    "gfs.death_date AS lastworking_date, " +
                    "fs.pa_status, " +
                    "fs.status " +

                    "FROM payroll_contingent_bills_fs FS " +

                    "INNER JOIN hrpr_office_mst ho " +
                    "ON ho.office_id = fs.office_id " +

                    "INNER JOIN pay_account_users pa " +
                    "ON ho.office_code = pa.office_code " +

                    "INNER JOIN hrpr_total_employee_view htv " +
                    "ON htv.employee_id = fs.employee_id " +

                    "INNER JOIN hrpr_employee_view v " +
                    "ON pa.sup_worker = v.employee_id::varchar(100) " +

                    "LEFT JOIN hrpr_employee_view vc " +
                    "ON pa.case_worker = vc.employee_code::varchar(100) " +

                    "LEFT JOIN hrpr_employee_contact_info co " +
                    "ON vc.employee_id = co.employee_id " +

                    "INNER JOIN gpf_final_settlement gfs " +
                    "ON gfs.employee_id = fs.employee_id " +

                    "WHERE gfs.death_date >= " +
                    "TO_DATE('31/01/2024','DD/MM/YYYY') " +

                    "AND co.is_latest = 'Y'";

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {

                System.out.println("================================");

                System.out.println(
                        "Employee ID : " +
                        rs.getString("employee_id")
                );

                System.out.println(
                        "Employee Name : " +
                        rs.getString("employee_name")
                );

                System.out.println(
                        "Office : " +
                        rs.getString("office_name")
                );

                System.out.println(
                        "ROC No : " +
                        rs.getString("roc_no")
                );

                System.out.println(
                        "Phone : " +
                        rs.getString("case_woker_phone_number")
                );
            }

            rs.close();
            stmt.close();
            conn.close();

            System.out.println("Connection Closed");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}