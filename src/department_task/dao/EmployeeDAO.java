package department_task.dao;

import department_task.db.DbConnection;
import department_task.entity.Employees;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeDAO {
    public Map<String,String> getEmployeesWithDepartment() {
      Map<String, String> employeeMap = new HashMap();

        String sql = """
            SELECT e.full_name, d.department_name
            FROM employees e
            JOIN departments d
                ON e.department_id = d.department_id
        """;

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                employeeMap.put(rs.getString("full_name") + " | "
                        , rs.getString("department_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return employeeMap;
    }

    public List<Employees> getEmployeesWithOrWithoutDepartment() {
        List<Employees> list = new ArrayList<>();

        String sql = """
            SELECT e.*
            FROM employees e 
            LEFT JOIN departments d
                ON e.department_id = d.department_id
                WHERE e.department_id IS NULL 
        """;

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Employees employees = new Employees(rs.getLong(1),rs.getString(2)
                        ,rs.getString(3),
                        rs.getString(4),rs.getDate(5)
                        ,rs.getDouble(6), rs.getObject(7, Long.class));
                list.add(employees);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}
