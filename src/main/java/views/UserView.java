package views;

import dao.DataDAO;
import model.Data;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class UserView {
    private String email;
    UserView(String email){
        this.email=email;
    }
    public void home(){
        do {
            System.out.println("Welcome" + this.email );
            System.out.println("Press 1 to show hidden file");
            System.out.println("Press 2 to hide a new file");
            System.out.println("Press 3 to unhide a file");
            System.out.println("Press 0 to exit");
            Scanner sc = new Scanner(System.in);
            int ch = Integer.parseInt(sc.nextLine());
            switch (ch){
                case 1 -> {
                    try {
                        List<Data> files = DataDAO.getAllFiles(this.email);
                        System.out.println("ID - File Name");
                        for (Data file : files){
                            System.out.println(file.getId() + " - " + file.getFilename());
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                }

                case 2 -> {
                    System.out.println("Enter the file path");
                    String path = sc.nextLine().trim();
                    File f = new File(path);

                    // ✅ file existence check
                    if (!f.exists()) {
                        System.out.println("❌ File does not exist at: " + f.getAbsolutePath());
                        break; // DAO ko call mat karo
                    }

                    Data file = new Data(0, f.getName(), path, this.email);
                    try {
                        DataDAO.hideFile(file);
                        System.out.println("✅ File hidden successfully: " + f.getName());
                    } catch (SQLException | IOException e) {
                        throw new RuntimeException(e);
                    }
                }

//                case 2 -> {
//                    System.out.println("Enter the file path");
//                    String path = sc.nextLine();
//                    File f = new File(path);
//                    Data file = new Data(0,f.getName(),path,this.email);
//                    try {
//                        DataDAO.hideFile(file);
//                    } catch (SQLException e) {
//                        throw new RuntimeException(e);
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//                }

                case 3 ->{
                    List<Data> files = null;
                    try {
                        files = DataDAO.getAllFiles(this.email);
                    }  catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("ID - File Name");
                    for (Data file : files){
                        System.out.println(file.getId() + " - " + file.getFilename());
                    }
                    System.out.println("Enter the id of File tp unhide");
                    int id = Integer.parseInt(sc.nextLine());
                    boolean isValidID = false;
                    for (Data flow : files){
                        if (flow.getId() == id){
                            isValidID = true;
                            break;
                        }
                    }
                    if (isValidID){
                        try {
                            DataDAO.unhide(id);
                        } catch (SQLException e) {
                            throw new RuntimeException(e);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }else {
                        System.out.println("wrong ID");
                    }

                }
                case 0 -> {
                    System.out.println();
                }
            }


        }while (true);
    }
}
