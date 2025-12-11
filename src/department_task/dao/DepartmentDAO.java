package department_task.dao;

import department_task.db.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {
    public List<String> getDepartmentsWithoutEmployees() {
        List<String> list = new ArrayList<>();

        String sql = """
            SELECT d.department_name
            FROM departments d
            LEFT JOIN employees e
                ON d.department_id = e.department_id
            WHERE e.employee_id IS NULL
        """;

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(rs.getString("department_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
