import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentGui {
    public static final String url = "jdbc:mysql://localhost:3306/gui_db";
    public static final String user= "root";
    public static final String password = "Frankie@3153";

    public static  JTextField nameField;
    public static  JTextField regField ;
    public static  JTextField courseField;
    public static  JTextField pointsField;
    public static JTextArea displayField;

    public static void main(String[]args) {

        JFrame frame = new JFrame();
        frame.setSize(800,800);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        frame.setBackground(Color.LIGHT_GRAY);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(20,20,80,25);
        frame.add(nameLabel);
        nameField = new JTextField();
        nameField.setBounds(120,20,200,25);
        frame.add(nameField);

        JLabel regLabel = new JLabel("regNo");
        regLabel.setBounds(20,60,80,25);
        frame.add(regLabel);
        regField = new JTextField();
        regField.setBounds(120,60,200,25);
        frame.add(regField);

        JLabel courseLabel = new JLabel("Course");
        courseLabel.setBounds(20,100,80,25);
        frame.add(courseLabel);
        courseField = new JTextField();
        courseField.setBounds(120,100,200,25);
        frame.add(courseField);

        JLabel pointsLabel = new JLabel("Points");
        pointsLabel.setBounds(20,140,80,25);
        frame.add(pointsLabel);
         pointsField = new JTextField();
        pointsField.setBounds(120,140,200,25);
        frame.add(pointsField);

        JButton addButton = new JButton("Add Student");
        addButton.setBounds(20, 180, 120, 30);
        frame.add(addButton);
        
        JButton viewButton = new JButton("View All");
        viewButton.setBounds(150, 180, 100, 30);
        frame.add(viewButton);
        
        JButton updateButton = new JButton("Update");
        updateButton.setBounds(260, 180, 80, 30);
        frame.add(updateButton);

        JButton searchButton = new JButton("Search");
        searchButton.setBounds(360,180,80,30);
        frame.add(searchButton);

        displayField = new JTextArea();
        displayField.setBounds(20,230,750,500);
        displayField.setBorder(BorderFactory.createLineBorder(Color.black));
        displayField.setEditable(false);
        frame.add(displayField);

        addButton.addActionListener(e -> {
            addStudent();
           

        });
        searchButton.addActionListener(e -> {
            searchStudent();
           

        });
        viewButton.addActionListener(e -> {
            viewStudent();
            
        });
        updateButton.addActionListener(e -> {
            
            updateStudent();


        });

       
        frame.setVisible(true);

       System.out.println("GUI with gray panel should appear!");


    }
    public static void addStudent() {
         displayField.setText("");

            String name  =nameField.getText();
            String regText  =regField.getText();
            String course  =courseField.getText();
            String Text  =pointsField.getText();
            
             if (name.isEmpty() || regText.isEmpty() || course.isEmpty() || Text.isEmpty()) {
                displayField.setText("Please fill all fields!");
                return;
            }
            
             try{
                 int reg = Integer.parseInt(regText);
                 double points = Double.parseDouble(Text);

                  displayField.append("🔍 DEBUG INFO:\n");
                  displayField.append("Name: " + name + "\n");
                  displayField.append("Reg: " + reg + " (as int)\n");
                  displayField.append("Course: " + course + "\n");
                  displayField.append("Points: " + points + " (as double)\n");
                  displayField.append("Attempting database insert...\n");

            
             String sql ="INSERT INTO student (name, reg, course, points) VALUES(?,?,?,?)";
               displayField.append("SQL: " + sql + "\n");
               displayField.append("Parameters: 4 (name, reg, course, points)\n");

             try(Connection conn = DriverManager.getConnection(url,user,password);
                 PreparedStatement pmt = conn.prepareStatement(sql)) {

                    pmt.setString(1,name);
                    pmt.setInt(2,reg);
                    pmt.setString(3,course);
                    pmt.setDouble(4,points);

                    int affectedRow =pmt.executeUpdate();
                   
                    System.out.println("============student details========\n");
                    displayField.append("Name: " + name + " \n");
                    displayField.append("RegNo: " + reg + " \n");
                    displayField.append("Course: " + course + " \n");
                    displayField.append("Total Points: " + points + " \n");
                    displayField.append("===================================\n");

                      nameField.setText("");
                      regField.setText("");
                       courseField.setText("");
                       pointsField.setText("");

                       displayField.append("parameters set succefully\n ");

                    if(affectedRow > 0 ) {
                        displayField.append("added student to database succefully\n");

                    }else{
                        displayField.append("Couldn't add student\n");

                    }
                 }catch(NumberFormatException ex) {
                displayField.append("Error: Reg must be a number and Points must be a decimal!\n");
             }


                 }catch(SQLException ex) {
                     displayField.append(" Database Error: " + ex.getMessage());
                     System.out.append("SQL Error: " + ex.getMessage());
                 }
            




    }
    public static void viewStudent() {
        displayField.setText("");

            displayField.append("====ALL STUDENT DETAILS=====\n");

            String sql = "SELECT * FROM student";
            try(Connection conn = DriverManager.getConnection(url,user,password);
                Statement stm =conn.createStatement();
                ResultSet rs = stm.executeQuery(sql)) {

                    while(rs.next()) {
                         displayField.append("==================\n");
                        displayField.append("Name: " + rs.getString("name") + "\n");
                        displayField.append("Reg No: " + rs.getInt("reg") + "\n");
                        displayField.append("Course: " + rs.getString("course") + "\n");
                        displayField.append("Points: " + rs.getDouble("points") + "\n");
                        displayField.append("==================\n");

                    }
                }catch(SQLException ex) {
                 displayField.append("Database error\n" + ex.getMessage());
                 

                }

    }
    public static void updateStudent() {
       

         displayField.setText(" Please enter Reg No and click Search first!");
          String regText = regField.getText().trim();
    
    // Check if reg is empty
         if (regText.isEmpty()) {
        displayField.setText(" Please enter Reg No and click Search first!");
        return;
         }
        

        


        

        try{
                int reg = Integer.parseInt(regText);
                String name = nameField.getText().trim();
                String course = courseField.getText().trim();
                String pointsText = pointsField.getText().trim();
        
        
                 if (name.isEmpty() || course.isEmpty() || pointsText.isEmpty()) {
                  displayField.setText(" Please fill all fields to update!");
                 return;
                   }
                    double points = Double.parseDouble(pointsText);
        
        
                   int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Are you sure you want to update this student?\n\n" +
                    "Reg No: " + reg + "\n" +
                    "New Name: " + name + "\n" +
                    "New Course: " + course + "\n" +
                    "New Points: " + points,
                    "Confirm Update",
                    JOptionPane.YES_NO_OPTION
                         );
                          if (confirm != JOptionPane.YES_OPTION) {
                            displayField.setText(" Update cancelled.");
                            return;
                        }
            

            String  sql = "UPDATE student set name = ?,course = ?,points = ? WHERE reg = ?";
            try(Connection conn = DriverManager.getConnection(url,user,password);
                PreparedStatement pmt =conn.prepareStatement(sql)){
                    pmt.setString(1,name);
                    pmt.setString(2,course);
                    pmt.setDouble(3,points);
                    pmt.setInt(4,reg);
                    
                     int affectedRow = pmt.executeUpdate();
                     if(affectedRow > 0) {
                         displayField.append("Student updated succefully\n");
                          displayField.append("Updated: " + name + ", " + course + ", " + points + "\n");
                          nameField.setText("");
                          regField.setText("");
                          courseField.setText("");
                           pointsField.setText("");

                    }else {
                         displayField.append(" error in Student updated succefully");
                    }
                     

            }catch(SQLException ex) {
            displayField.append("Database error" + ex.getMessage());
           }
            

        }catch(NumberFormatException ex) {
                 displayField.append("Number format error" + ex.getMessage());

            }
            
        


    }
    public static void searchStudent() {
         displayField.setText("");
            String text =regField.getText();
            if(regField.getText().isEmpty()) {
                displayField.append("Please enter a registration number to search!");
               return;

              }
            
             try{
                int reg = Integer.parseInt(text);
               displayField.append("You entered " + reg + "\n" );

                 String sql = "SELECT * FROM student WHERE reg = ?";
                
            

              try(Connection conn = DriverManager.getConnection(url,user,password);
               PreparedStatement pmt = conn.prepareStatement(sql);
                ) {
                displayField.append("Student with " +  reg  + " here is the full details\n");
                pmt.setInt(1,reg);

                boolean found = false;
                ResultSet rs = pmt.executeQuery();
                while(rs.next()) {
                    found = true;
                   displayField.append("📋 Student Details:\n");
                  displayField.append("==================\n");
                  displayField.append("Name: " + rs.getString("name") + "\n");
                  displayField.append("Reg No: " + rs.getInt("reg") + "\n");
                   displayField.append("Course: " + rs.getString("course") + "\n");
                   displayField.append("Points: " + rs.getDouble("points") + "\n");
                   displayField.append("==================\n");
                }
                if(!found) {
                    displayField.append("Student with the id not found");
                }
            }catch(NumberFormatException ex)  {
                displayField.append("Error: Reg must be a number and Points must be a decimal!");

            }

               }catch(SQLException ex) {
                displayField.append("Database error" + ex.getMessage());
                 displayField.append("Database error" + ex.getMessage());
               }
                

    }
}
