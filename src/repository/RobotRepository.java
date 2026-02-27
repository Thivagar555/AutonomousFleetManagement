package repository;

import model.Robot;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RobotRepository {

        public void saveRobot(Robot robot) throws Exception {
            String sql = "INSERT INTO robots(id, battery, status) VALUES (?, ?, ?)";
            try (Connection con = DatabaseConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, robot.getId());
                ps.setDouble(2, robot.getBatteryLevel());
                ps.setString(3, robot.getStatus().name());
                ps.executeUpdate();
            }
        }
    }

