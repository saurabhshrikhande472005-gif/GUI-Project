package StudentInformation;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentForm extends Frame implements ActionListener {

    TextField fname, mname, lname, enroll, gmail;
    Scrollbar age;
    Label ageValueLabel;
    Choice BChoice;
    CheckboxGroup gender;
    Checkbox male, female;
    Checkbox java, python, c, javaScript;
    Button Submit, Clear;

    public StudentForm() {

        // FRAME
        setLayout(null);
        setTitle("Student Information");
        setSize(650, 550);
        setBackground(Color.LIGHT_GRAY);

        // LABELS 
        Label fnameLabel = new Label("First Name:");
        fnameLabel.setBounds(30, 50, 120, 25);
        fnameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(fnameLabel);

        Label mnameLabel = new Label("Middle Name:");
        mnameLabel.setBounds(30, 100, 120, 25);
        mnameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(mnameLabel);

        Label lnameLabel = new Label("Last Name:");
        lnameLabel.setBounds(30, 150, 120, 25);
        lnameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(lnameLabel);

        Label enrollLabel = new Label("Enrollment No:");
        enrollLabel.setBounds(30, 200, 120, 25);
        enrollLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(enrollLabel);

        Label ageLabel = new Label("Age:");
        ageLabel.setBounds(30, 250, 120, 25);
        ageLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(ageLabel);

        Label gmailLabel = new Label("Gmail:");
        gmailLabel.setBounds(30, 300, 120, 25);
        gmailLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(gmailLabel);

        Label branchLabel = new Label("Branch:");
        branchLabel.setBounds(30, 350, 120, 25);
        branchLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(branchLabel);

        Label genderLabel = new Label("Gender:");
        genderLabel.setBounds(30, 400, 120, 25);
        genderLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(genderLabel);

        Label languageLabel = new Label("P Language:");
        languageLabel.setBounds(30, 450, 120, 25);
        languageLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(languageLabel);

        // TEXT FIELDS
        fname = new TextField();
        fname.setBounds(160, 50, 180, 25);
        add(fname);

        mname = new TextField();
        mname.setBounds(160, 100, 180, 25);
        add(mname);

        lname = new TextField();
        lname.setBounds(160, 150, 180, 25);
        add(lname);

        enroll = new TextField();
        enroll.setBounds(160, 200, 180, 25);
        add(enroll);

        // SCROLLBAR (AGE)
        age = new Scrollbar(Scrollbar.HORIZONTAL, 18, 1, 10, 31);
        age.setBounds(160, 250, 180, 25);
        add(age);

        ageValueLabel = new Label("Age: 18");
        ageValueLabel.setBounds(360, 250, 80, 25);
        add(ageValueLabel);

        // Update age value 
        age.addAdjustmentListener(e -> {
            ageValueLabel.setText("Age: " + age.getValue());
        });

        gmail = new TextField();
        gmail.setBounds(160, 300, 180, 25);
        add(gmail);

        // CHOICE (BRANCH)
        BChoice = new Choice();
        BChoice.add("ECE");
        BChoice.add("CSE");
        BChoice.add("IT");
        BChoice.add("AI/DS");
        BChoice.add("CIVIL");
        BChoice.add("MECHANICAL");
        BChoice.setBounds(160, 350, 160, 25);
        add(BChoice);

        // GENDER RADIO BUTTON 
        gender = new CheckboxGroup();
        male = new Checkbox("MALE", gender, false);
        male.setBounds(160, 400, 70, 25);
        add(male);

        female = new Checkbox("FEMALE", gender, false);
        female.setBounds(240, 400, 90, 25);
        add(female);

        // PROGRAMMING LANGUAGE CHECKBOX 
        java = new Checkbox("Java");
        java.setBounds(160, 450, 60, 25);
        add(java);

        python = new Checkbox("Python");
        python.setBounds(230, 450, 70, 25);
        add(python);

        c = new Checkbox("C");
        c.setBounds(310, 450, 30, 25);
        add(c);

        javaScript = new Checkbox("JavaScript");
        javaScript.setBounds(350, 450, 100, 25);
        add(javaScript);

        // BUTTONS
        Submit = new Button("Submit");
        Submit.setBounds(150, 500, 80, 30);
        Submit.addActionListener(this);
        add(Submit);

        Clear = new Button("Clear");
        Clear.setBounds(250, 500, 80, 30);
        Clear.addActionListener(this);
        add(Clear);

        // CLOSE WINDOW
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // CLEAR BUTTON
        if (e.getActionCommand().equals("Clear")) {
            fname.setText("");
            mname.setText("");
            lname.setText("");
            enroll.setText("");
            gmail.setText("");
            java.setState(false);
            python.setState(false);
            c.setState(false);
            javaScript.setState(false);
            age.setValue(18);
            ageValueLabel.setText("Age: 18");
            return;
        }


        String Fname = fname.getText();
        String Mname = mname.getText();
        String Lname = lname.getText();
        String Enroll = enroll.getText();
        String Gmail = gmail.getText();
        int Age = age.getValue();
        String Branch = BChoice.getSelectedItem();
        String Gender = gender.getSelectedCheckbox() != null ? gender.getSelectedCheckbox().getLabel() : "";

        String PLanguage = "";
        if (java.getState()) PLanguage += "Java ";
        if (python.getState()) PLanguage += "Python ";
        if (c.getState()) PLanguage += "C ";
        if (javaScript.getState()) PLanguage += "JavaScript ";

        // CHECK NULL VALUES
        if (Fname.equals("") || Mname.equals("") || Lname.equals("") ||
            Enroll.equals("") || Gmail.equals("") || Gender.equals("") ||
            PLanguage.equals("")) {

            System.out.println("All fields are required. Please fill all details!");
            return;
        }

        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdata", "root", "root");

            String query = "INSERT INTO students(Fname,Mname,Lname,Enroll,Age,Gmail,Branch,Gender,PLanguage) VALUES(?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, Fname);
            ps.setString(2, Mname);
            ps.setString(3, Lname);
            ps.setString(4, Enroll);
            ps.setInt(5, Age);
            ps.setString(6, Gmail);
            ps.setString(7, Branch);
            ps.setString(8, Gender);
            ps.setString(9, PLanguage);

            ps.executeUpdate();

            System.out.println("Data Inserted Successfully!");

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new StudentForm();
    }
}
