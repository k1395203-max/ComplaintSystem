package com.project.dao;

import java.sql.*;
import org.mindrot.jbcrypt.BCrypt;

public class UserDAO {

    public ResultSet login(
            String username,
            String password
    ) throws Exception {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(

        "SELECT * FROM users WHERE username=?"

        );

        ps.setString(1, username);

        ResultSet rs =
                ps.executeQuery();

        if(rs.next()){

            if(
            BCrypt.checkpw(
            password,
            rs.getString("password")
            )
            ){

                return rs;

            }
        }

        return null;
    }
}