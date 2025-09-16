package dao;

import db.MyConnection;
import model.Data;

import javax.swing.*;
import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static db.MyConnection.connection;

public class DataDAO {
    public static List<Data> getAllFiles(String email)throws SQLException {
        Connection collection = MyConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement("select * from data where email = ?");
        ps.setString(1,email);
        ResultSet rs = ps.executeQuery();
        List<Data> files = new ArrayList<>();
        while (rs.next()){
            int id = rs.getInt(1);
            String name = rs.getNString(2);
            String path = rs.getNString(3);
            files.add(new Data(id , name , path));
        }
        return files;
    }
    public static int hideFile(Data files) throws SQLException, IOException {
        Connection connection = MyConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(
                "insert into data(name, path, email, bin_data) values (?, ?, ?, ?)"
        );

        ps.setString(1, files.getFilename());
        ps.setString(2, files.getPath());
        ps.setString(3, files.getEmail());

        File f = new File(files.getPath());
        if (!f.exists()) {
            throw new IOException("File not found: " + f.getAbsolutePath());
        }

        // ✅ Binary stream for any type of file
        FileInputStream fis = new FileInputStream(f);
        ps.setBinaryStream(4, fis, (int) f.length());

        int ans = ps.executeUpdate();

        fis.close();

        // ✅ Delete only if DB insert successful
        if (ans > 0) {
            f.delete();
        }

        return ans;
    }

    //    public static int hideFile(Data files)throws SQLException, IOException {
//        Connection connection = MyConnection.getConnection();
//        PreparedStatement ps = connection.prepareStatement("insert into data(name,path,email,bin_data) values(?,?,?,?)");
//        ps.setString(1, files.getFilename());
//        ps.setString(2, files.getPath());
//        ps.setString(3, files.getEmail());
//        File f = new File(files.getPath());
//        FileReader fr = new FileReader(f);
//        ps.setCharacterStream(4,fr,f.length());
//        int ans = ps.executeUpdate();
//        fr.close();
//        if (ans>0) f.delete();
//        return ans;
//    }
    public static void unhide(int id) throws SQLException,IOException{
        Connection connection1 = MyConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement("select path , bin_data from data where id = ?");
        ps.setInt(1,id);
        ResultSet rs = ps.executeQuery();
        rs.next();
        String path = rs.getNString("path");
        Clob c = rs.getClob("bin_data");

        Reader r = c.getCharacterStream();
        FileWriter fw = new FileWriter(path);
        int i;
        while ((i = r.read()) != -1){
            fw.write((char) i );
        }
        fw.close();
        ps= connection.prepareStatement("delete from data where id = ?");
        ps.setInt(1,id);
        ps.executeUpdate();
        System.out.println("Succesfully Unhidden");
    }
}
