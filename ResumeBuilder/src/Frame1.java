// import java.awt.*;
// import javax.swing.*;

// public class Frame1 extends javax.swing.JFrame {

//     public Frame1() {
//         initComponents();
//         setLocationRelativeTo(null); // Center on screen
//         // Make frame responsive to screen size
//         setExtendedState(JFrame.MAXIMIZED_BOTH);
//     }

//     @SuppressWarnings("unchecked")
//     private void initComponents() {

//         jDialog1 = new javax.swing.JDialog();
//         jColorChooser = new javax.swing.JColorChooser();
        
//         setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
//         setTitle("Resume Builder");
        
//         // Main container with BorderLayout
//         Container contentPane = getContentPane();
//         contentPane.setLayout(new BorderLayout());
        
//         // Header Panel
//         JPanel headerPanel = new JPanel();
//         headerPanel.setBackground(new Color(255, 204, 204));
//         headerPanel.setPreferredSize(new Dimension(800, 60));
//         JLabel headerLabel = new JLabel("Resume Builder");
//         headerLabel.setFont(new Font("Segoe UI Black", Font.PLAIN, 36));
//         headerPanel.add(headerLabel);
//         contentPane.add(headerPanel, BorderLayout.NORTH);
        
//         // Button Panel
//         jPanel1 = new JPanel(new FlowLayout(FlowLayout.RIGHT));
//         jPanel1.setBackground(new Color(204, 204, 255));
//         jPanel1.setPreferredSize(new Dimension(800, 60));
        
//         jButton2 = new JButton("Choose Color");
//         jButton2.setBackground(new Color(153, 153, 255));
//         jButton2.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 18));
//         jButton2.addActionListener(evt -> jButton2ActionPerformed(evt));
        
//         jButton1 = new JButton("Create");
//         jButton1.setBackground(new Color(153, 153, 255));
//         jButton1.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 18));
//         jButton1.addActionListener(evt -> jButton1ActionPerformed(evt));
        
//         jPanel1.add(jButton2);
//         jPanel1.add(jButton1);
//         contentPane.add(jPanel1, BorderLayout.SOUTH);
        
//         // Main content panel with scroll pane
//         jPanel2 = new JPanel();
//         jPanel2.setBackground(Color.WHITE);
//         jPanel2.setLayout(new GridBagLayout());
        
//         GridBagConstraints gbc = new GridBagConstraints();
//         gbc.insets = new Insets(10, 10, 10, 10);
//         gbc.fill = GridBagConstraints.BOTH;
//         gbc.weightx = 1.0;
        
//         // Name field - spans full width
//         gbc.gridx = 0;
//         gbc.gridy = 0;
//         gbc.gridwidth = 2;
//         jTextField1 = new JTextField("NAME");
//         jTextField1.setFont(new Font("Times New Roman", Font.BOLD, 36));
//         jTextField1.setHorizontalAlignment(JTextField.CENTER);
//         jTextField1.setPreferredSize(new Dimension(600, 70));
//         jTextField1.addMouseListener(new java.awt.event.MouseAdapter() {
//             public void mouseClicked(java.awt.event.MouseEvent evt) {
//                 jTextField1.setText("");
//             }
//         });
//         jPanel2.add(jTextField1, gbc);
        
//         // Left Column
//         gbc.gridwidth = 1;
//         gbc.gridy = 1;
//         gbc.weighty = 0.3;
//         jPanel2.add(createContactPanel(), gbc);
        
//         gbc.gridy = 2;
//         gbc.weighty = 0.7;
//         jPanel2.add(createEducationPanel(), gbc);
        
//         // Right Column
//         gbc.gridx = 1;
//         gbc.gridy = 1;
//         gbc.weighty = 0.3;
//         jPanel2.add(createProfilePanel(), gbc);
        
//         gbc.gridy = 2;
//         gbc.weighty = 0.3;
//         jPanel2.add(createCertificatesPanel(), gbc);
        
//         // Bottom Row - Skills and Experience
//         gbc.gridx = 0;
//         gbc.gridy = 3;
//         gbc.weighty = 0.5;
//         jPanel2.add(createSkillsPanel(), gbc);
        
//         gbc.gridx = 1;
//         jPanel2.add(createExperiencePanel(), gbc);
        
//         // Wrap main panel in scroll pane
//         JScrollPane scrollPane = new JScrollPane(jPanel2);
//         scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
//         scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
//         scrollPane.getVerticalScrollBar().setUnitIncrement(16);
//         contentPane.add(scrollPane, BorderLayout.CENTER);
        
//         // Color chooser dialog setup
//         jColorChooser.setBackground(new Color(204, 204, 255));
//         jDialog1.getContentPane().add(jColorChooser);
//         jDialog1.pack();
        
//         pack();
//         setMinimumSize(new Dimension(900, 700));
//     }
    
//     private JPanel createContactPanel() {
//         jPanel8 = new JPanel();
//         jPanel8.setLayout(new GridBagLayout());
//         jPanel8.setBorder(BorderFactory.createTitledBorder(null, "CONTACT", 
//             javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
//             javax.swing.border.TitledBorder.DEFAULT_POSITION, 
//             new Font("Segoe UI Semibold", Font.PLAIN, 18)));
        
//         GridBagConstraints gbc = new GridBagConstraints();
//         gbc.insets = new Insets(5, 5, 5, 5);
//         gbc.fill = GridBagConstraints.HORIZONTAL;
//         gbc.weightx = 1.0;
        
//         contact = new JTextField("Enter Number");
//         contact.setFont(new Font("Times New Roman", Font.PLAIN, 14));
//         contact.setForeground(new Color(204, 204, 204));
//         contact.addMouseListener(new java.awt.event.MouseAdapter() {
//             public void mouseClicked(java.awt.event.MouseEvent evt) {
//                 contact.setText("");
//                 contact.setForeground(Color.BLACK);
//             }
//         });
        
//         mail = new JTextField("Enter E-Mail");
//         mail.setFont(new Font("Times New Roman", Font.PLAIN, 14));
//         mail.setForeground(new Color(204, 204, 204));
//         mail.addMouseListener(new java.awt.event.MouseAdapter() {
//             public void mouseClicked(java.awt.event.MouseEvent evt) {
//                 mail.setText("");
//                 mail.setForeground(Color.BLACK);
//             }
//         });
        
//         git = new JTextField("Enter url");
//         git.setFont(new Font("Times New Roman", Font.PLAIN, 14));
//         git.setForeground(new Color(204, 204, 204));
//         git.addMouseListener(new java.awt.event.MouseAdapter() {
//             public void mouseClicked(java.awt.event.MouseEvent evt) {
//                 git.setText("");
//                 git.setForeground(Color.BLACK);
//             }
//         });
        
//         gbc.gridx = 0; gbc.gridy = 0;
//         jPanel8.add(contact, gbc);
        
//         gbc.gridy = 1;
//         jPanel8.add(mail, gbc);
        
//         gbc.gridy = 2;
//         jPanel8.add(git, gbc);
        
//         return jPanel8;
//     }
    
//     private JPanel createProfilePanel() {
//         jPanel6 = new JPanel(new BorderLayout());
//         jPanel6.setBorder(BorderFactory.createTitledBorder(null, "PROFILE", 
//             javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
//             javax.swing.border.TitledBorder.DEFAULT_POSITION, 
//             new Font("Segoe UI Semibold", Font.PLAIN, 18)));
        
//         profiletarea = new JTextArea("Enter Description");
//         profiletarea.setFont(new Font("Times New Roman", Font.PLAIN, 18));
//         profiletarea.setForeground(new Color(204, 204, 204));
//         profiletarea.setLineWrap(true);
//         profiletarea.setWrapStyleWord(true);
//         profiletarea.setRows(5);
//         profiletarea.addMouseListener(new java.awt.event.MouseAdapter() {
//             public void mouseClicked(java.awt.event.MouseEvent evt) {
//                 profiletarea.setText("");
//                 profiletarea.setForeground(Color.BLACK);
//             }
//         });
        
//         JScrollPane scrollPane = new JScrollPane(profiletarea);
//         jPanel6.add(scrollPane, BorderLayout.CENTER);
        
//         return jPanel6;
//     }
    
//     private JPanel createEducationPanel() {
//         jPanel4 = new JPanel();
//         jPanel4.setLayout(new BoxLayout(jPanel4, BoxLayout.Y_AXIS));
//         jPanel4.setBorder(BorderFactory.createTitledBorder(null, "EDUCATION", 
//             javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
//             javax.swing.border.TitledBorder.DEFAULT_POSITION, 
//             new Font("Segoe UI Semibold", Font.PLAIN, 18)));
        
//         syear = new JTextField("2018-19");
//         syear.setFont(new Font("Times New Roman", Font.PLAIN, 18));
//         syear.setForeground(new Color(255, 102, 102));
//         syear.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        
//         education1 = new JTextArea("St. Mary's Higher Secondary School | Mhow, Madhya Pradesh\nHigher Secondary (10+2)\nResult - 90.6%");
//         education1.setFont(new Font("Times New Roman", Font.PLAIN, 14));
//         education1.setLineWrap(true);
//         education1.setWrapStyleWord(true);
//         education1.setRows(3);
//         JScrollPane scroll1 = new JScrollPane(education1);
//         scroll1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        
//         dyear = new JTextField("2019-22");
//         dyear.setFont(new Font("Times New Roman", Font.PLAIN, 18));
//         dyear.setForeground(new Color(255, 102, 102));
//         dyear.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        
//         education2 = new JTextArea("Medicaps University | Indore, Madhya Pradesh\nBachelor of Computer Applications\nCGPA - 9.86");
//         education2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
//         education2.setLineWrap(true);
//         education2.setWrapStyleWord(true);
//         education2.setRows(3);
//         JScrollPane scroll2 = new JScrollPane(education2);
//         scroll2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        
//         jPanel4.add(Box.createVerticalStrut(10));
//         jPanel4.add(syear);
//         jPanel4.add(Box.createVerticalStrut(5));
//         jPanel4.add(scroll1);
//         jPanel4.add(Box.createVerticalStrut(15));
//         jPanel4.add(dyear);
//         jPanel4.add(Box.createVerticalStrut(5));
//         jPanel4.add(scroll2);
//         jPanel4.add(Box.createVerticalStrut(10));
        
//         return jPanel4;
//     }
    
//     private JPanel createCertificatesPanel() {
//         jPanel5 = new JPanel();
//         jPanel5.setLayout(new BoxLayout(jPanel5, BoxLayout.Y_AXIS));
//         jPanel5.setBorder(BorderFactory.createTitledBorder(null, "CERTIFICATES", 
//             javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
//             javax.swing.border.TitledBorder.DEFAULT_POSITION, 
//             new Font("Segoe UI Semibold", Font.PLAIN, 18)));
        
//         cer1 = createTextField("JAVA PROGRAMMING certificate from GreatLearning");
//         cer2 = createTextField("PRINCIPLES OF SECURE CODING certificate from Coursera");
//         cer3 = createTextField("MySQL BASICS certificate from GreatLearning");
//         cer4 = createTextField("INTRODUCTION TO HTML certificate from Coursera");
        
//         jPanel5.add(cer1);
//         jPanel5.add(Box.createVerticalStrut(5));
//         jPanel5.add(cer2);
//         jPanel5.add(Box.createVerticalStrut(5));
//         jPanel5.add(cer3);
//         jPanel5.add(Box.createVerticalStrut(5));
//         jPanel5.add(cer4);
        
//         return jPanel5;
//     }
    
//     private JPanel createSkillsPanel() {
//         jPanel3 = new JPanel();
//         jPanel3.setLayout(new BoxLayout(jPanel3, BoxLayout.Y_AXIS));
//         jPanel3.setBorder(BorderFactory.createTitledBorder(null, "SKILLS", 
//             javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
//             javax.swing.border.TitledBorder.DEFAULT_POSITION, 
//             new Font("Segoe UI Semibold", Font.PLAIN, 18)));
        
//         skill1 = createTextField("Java");
//         skill2 = createTextField("MySQL");
//         skill3 = createTextField("HTML");
//         skill4 = createTextField("CSS");
        
//         jPanel3.add(skill1);
//         jPanel3.add(Box.createVerticalStrut(5));
//         jPanel3.add(skill2);
//         jPanel3.add(Box.createVerticalStrut(5));
//         jPanel3.add(skill3);
//         jPanel3.add(Box.createVerticalStrut(5));
//         jPanel3.add(skill4);
        
//         return jPanel3;
//     }
    
//     private JPanel createExperiencePanel() {
//         jPanel9 = new JPanel();
//         jPanel9.setLayout(new BoxLayout(jPanel9, BoxLayout.Y_AXIS));
//         jPanel9.setBorder(BorderFactory.createTitledBorder(null, "EXPERIENCE/PROJECTS", 
//             javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, 
//             javax.swing.border.TitledBorder.DEFAULT_POSITION, 
//             new Font("Segoe UI Semibold", Font.PLAIN, 18)));
        
//         pro1 = createTextField("Java Intern - CodeClause (1 month)");
//         pro2 = createTextField("Java Intern - LetsGrowMore (1 month)");
//         pro3 = createTextField("Full Stack Web Intern - Bharat Intern (1 month)");
//         pro4 = createTextField("Java Intern - TechnoHacks (1 month)");
        
//         jPanel9.add(pro1);
//         jPanel9.add(Box.createVerticalStrut(5));
//         jPanel9.add(pro2);
//         jPanel9.add(Box.createVerticalStrut(5));
//         jPanel9.add(pro3);
//         jPanel9.add(Box.createVerticalStrut(5));
//         jPanel9.add(pro4);
        
//         return jPanel9;
//     }
    
//     private JTextField createTextField(String text) {
//         JTextField field = new JTextField(text);
//         field.setFont(new Font("Times New Roman", Font.PLAIN, 18));
//         field.setForeground(new Color(204, 204, 204));
//         field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
//         field.addMouseListener(new java.awt.event.MouseAdapter() {
//             public void mouseClicked(java.awt.event.MouseEvent evt) {
//                 field.setForeground(Color.BLACK);
//             }
//         });
//         return field;
//     }

//     private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
//         String text = profiletarea.getText();
//         text = "<html>" + text.replaceAll("\n", "<br>") + "</html>";
//         String n = jTextField1.getText();
//         String year1 = syear.getText();
//         String year2 = dyear.getText();
//         String contact1 = contact.getText();
//         String mail1 = mail.getText();
//         String git1 = git.getText();
//         String ed1 = education1.getText();
//         String ed2 = education2.getText();
//         String c1 = cer1.getText();
//         String c2 = cer2.getText();
//         String c3 = cer3.getText();
//         String c4 = cer4.getText();
//         String s1 = skill1.getText();
//         String s2 = skill2.getText();
//         String s3 = skill3.getText();
//         String s4 = skill4.getText();
//         String p1 = pro1.getText();
//         String p2 = pro2.getText();
//         String p3 = pro3.getText();
//         String p4 = pro4.getText();

//         ed1 = "<html>" + ed1.replaceAll("\n", "<br>") + "</html>";
//         ed2 = "<html>" + ed2.replaceAll("\n", "<br>") + "</html>";
//         String t1 = "<html><ul><li>" + c1 + "</li><li>" + c2 + "</li><li>" + c3 + "</li><li>" + c4 + "</li></ul></html>";
//         String t2 = "<html><ul><li>" + s1 + "</li><li>" + s2 + "</li><li>" + s3 + "</li><li>" + s4 + "</li></ul></html>";
//         String t3 = "<html><ul><li>" + p1 + "</li><li>" + p2 + "</li><li>" + p3 + "</li><li>" + p4 + "</li></ul></html>";

//         PrintFrame obj = new PrintFrame();
//         obj.profile.setText(text);
//         obj.name.setText(n);
//         obj.schoolinfo.setText(ed1);
//         obj.degreeinfo.setText(ed2);
//         obj.numb.setText(contact1);
//         obj.giturl.setText(git1);
//         obj.email.setText(mail1);
//         obj.schoolyear.setText(year1);
//         obj.degreeyear.setText(year2);
//         obj.certificates.setText(t1);
//         obj.skill.setText(t2);
//         obj.experience.setText(t3);
//         obj.ColorPanel.setBackground(jPanel1.getBackground());
//         obj.setVisible(true);
//         dispose();
//     }

//     private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
//         Color initialColor = jPanel1.getBackground();
//         Color selectedColor = JColorChooser.showDialog(this, "Choose Color", initialColor);

//         if (selectedColor != null) {
//             jPanel1.setBackground(selectedColor);
//             jButton1.setBackground(selectedColor);
//             jButton2.setBackground(selectedColor);
//         }
//     }

//     public static void main(String args[]) {
//         try {
//             for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                 if ("Nimbus".equals(info.getName())) {
//                     javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                     break;
//                 }
//             }
//         } catch (Exception ex) {
//             java.util.logging.Logger.getLogger(Frame1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//         }

//         java.awt.EventQueue.invokeLater(() -> new Frame1().setVisible(true));
//     }

//     // Variables declaration
//     private javax.swing.JTextField cer1, cer2, cer3, cer4;
//     private javax.swing.JTextField contact;
//     private javax.swing.JTextField dyear;
//     private javax.swing.JTextArea education1, education2;
//     private javax.swing.JTextField git;
//     private javax.swing.JButton jButton1, jButton2;
//     private javax.swing.JColorChooser jColorChooser;
//     private javax.swing.JDialog jDialog1;
//     private javax.swing.JPanel jPanel1, jPanel2, jPanel3, jPanel4, jPanel5, jPanel6, jPanel8, jPanel9;
//     private javax.swing.JTextField jTextField1;
//     private javax.swing.JTextField mail;
//     private javax.swing.JTextField pro1, pro2, pro3, pro4;
//     private javax.swing.JTextArea profiletarea;
//     private javax.swing.JTextField skill1, skill2, skill3, skill4;
//     private javax.swing.JTextField syear;
// }
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class Frame1 extends javax.swing.JFrame {
    private BufferedImage profileImage;

    public Frame1() {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Professional Resume Builder");
        
        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(255, 204, 204));
        headerPanel.setPreferredSize(new Dimension(800, 60));
        JLabel headerLabel = new JLabel("Professional Resume Builder");
        headerLabel.setFont(new Font("Segoe UI Black", Font.PLAIN, 32));
        headerPanel.add(headerLabel);
        contentPane.add(headerPanel, BorderLayout.NORTH);
        
        // Button Panel
        jPanel1 = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        jPanel1.setBackground(new Color(204, 204, 255));
        jPanel1.setPreferredSize(new Dimension(800, 60));
        
        jButton2 = new JButton("Choose Theme Color");
        jButton2.setBackground(new Color(153, 153, 255));
        jButton2.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
        jButton2.addActionListener(evt -> jButton2ActionPerformed(evt));
        
        jButton1 = new JButton("Generate Resume");
        jButton1.setBackground(new Color(102, 204, 102));
        jButton1.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
        jButton1.addActionListener(evt -> jButton1ActionPerformed(evt));
        
        jPanel1.add(jButton2);
        jPanel1.add(jButton1);
        contentPane.add(jPanel1, BorderLayout.SOUTH);
        
        // Main content panel with scroll pane
        jPanel2 = new JPanel();
        jPanel2.setBackground(Color.WHITE);
        jPanel2.setLayout(new GridBagLayout());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        
        // Photo Upload Section
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        jPanel2.add(createPhotoPanel(), gbc);
        
        // Personal Information - Full width
        gbc.gridy = 1;
        jPanel2.add(createPersonalInfoPanel(), gbc);
        
        // Left Column - Contact, Skills, Languages, Certifications
        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.weighty = 1.0;
        jPanel2.add(createLeftColumnPanel(), gbc);
        
        // Right Column - Profile, Experience, Education, Projects
        gbc.gridx = 1;
        jPanel2.add(createRightColumnPanel(), gbc);
        
        // Wrap main panel in scroll pane
        JScrollPane scrollPane = new JScrollPane(jPanel2);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        contentPane.add(scrollPane, BorderLayout.CENTER);
        
        jColorChooser = new JColorChooser();
        
        pack();
        setMinimumSize(new Dimension(1000, 800));
    }
    
    private JPanel createPhotoPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBorder(BorderFactory.createTitledBorder("Profile Photo"));
        
        photoLabel = new JLabel();
        photoLabel.setPreferredSize(new Dimension(150, 150));
        photoLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        photoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        photoLabel.setText("No Photo");
        
        JButton uploadButton = new JButton("Upload Photo");
        uploadButton.addActionListener(evt -> uploadPhoto());
        
        panel.add(photoLabel);
        panel.add(uploadButton);
        
        return panel;
    }
    
    private void uploadPhoto() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "png", "jpeg"));
        
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                profileImage = ImageIO.read(file);
                
                // Scale image to fit label
                Image scaledImage = profileImage.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                photoLabel.setIcon(new ImageIcon(scaledImage));
                photoLabel.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error loading image: " + ex.getMessage());
            }
        }
    }
    
    private JPanel createPersonalInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Personal Information"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Full Name
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        fullName = createTextField("John Doe");
        panel.add(fullName, gbc);
        
        // Job Title
        gbc.gridx = 2;
        panel.add(new JLabel("Job Title:"), gbc);
        gbc.gridx = 3;
        jobTitle = createTextField("Software Developer");
        panel.add(jobTitle, gbc);
        
        // Phone
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        phone = createTextField("+1 234 567 8900");
        panel.add(phone, gbc);
        
        // Email
        gbc.gridx = 2;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 3;
        email = createTextField("john.doe@example.com");
        panel.add(email, gbc);
        
        // Address
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        address = createTextField("123 Main St, City, State 12345");
        panel.add(address, gbc);
        
        // LinkedIn
        gbc.gridx = 2;
        panel.add(new JLabel("LinkedIn:"), gbc);
        gbc.gridx = 3;
        linkedin = createTextField("linkedin.com/in/johndoe");
        panel.add(linkedin, gbc);
        
        // GitHub
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("GitHub:"), gbc);
        gbc.gridx = 1;
        github = createTextField("github.com/johndoe");
        panel.add(github, gbc);
        
        // Website/Portfolio
        gbc.gridx = 2;
        panel.add(new JLabel("Website:"), gbc);
        gbc.gridx = 3;
        website = createTextField("www.johndoe.com");
        panel.add(website, gbc);
        
        return panel;
    }
    
    private JPanel createLeftColumnPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        panel.add(createSkillsPanel());
        panel.add(Box.createVerticalStrut(10));
        panel.add(createLanguagesPanel());
        panel.add(Box.createVerticalStrut(10));
        panel.add(createCertificationsPanel());
        panel.add(Box.createVerticalStrut(10));
        panel.add(createInterestsPanel());
        
        return panel;
    }
    
    private JPanel createRightColumnPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        panel.add(createProfilePanel());
        panel.add(Box.createVerticalStrut(10));
        panel.add(createExperiencePanel());
        panel.add(Box.createVerticalStrut(10));
        panel.add(createEducationPanel());
        panel.add(Box.createVerticalStrut(10));
        panel.add(createProjectsPanel());
        
        return panel;
    }
    
    private JPanel createProfilePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Professional Summary"));
        
        profileSummary = new JTextArea(5, 40);
        profileSummary.setText("Dynamic and results-oriented professional with expertise in software development. Proven track record of delivering high-quality solutions and exceeding expectations.");
        profileSummary.setLineWrap(true);
        profileSummary.setWrapStyleWord(true);
        profileSummary.setFont(new Font("Arial", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(profileSummary);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createSkillsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Technical Skills"));
        
        skillsArea = new JTextArea(8, 30);
        skillsArea.setText("• Java, Python, JavaScript\n• Spring Boot, React, Node.js\n• MySQL, MongoDB, PostgreSQL\n• Git, Docker, Kubernetes\n• AWS, Azure Cloud Services\n• Agile/Scrum Methodologies\n• REST APIs, Microservices\n• Test-Driven Development");
        skillsArea.setLineWrap(true);
        skillsArea.setWrapStyleWord(true);
        skillsArea.setFont(new Font("Arial", Font.PLAIN, 11));
        
        JScrollPane scrollPane = new JScrollPane(skillsArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createLanguagesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Languages"));
        
        languagesArea = new JTextArea(4, 30);
        languagesArea.setText("• English - Native\n• Spanish - Fluent\n• French - Intermediate\n• German - Basic");
        languagesArea.setLineWrap(true);
        languagesArea.setWrapStyleWord(true);
        languagesArea.setFont(new Font("Arial", Font.PLAIN, 11));
        
        JScrollPane scrollPane = new JScrollPane(languagesArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createCertificationsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Certifications"));
        
        certificationsArea = new JTextArea(6, 30);
        certificationsArea.setText("• AWS Certified Solutions Architect\n• Oracle Certified Java Professional\n• Google Cloud Professional Developer\n• Certified Scrum Master (CSM)\n• Microsoft Azure Administrator");
        certificationsArea.setLineWrap(true);
        certificationsArea.setWrapStyleWord(true);
        certificationsArea.setFont(new Font("Arial", Font.PLAIN, 11));
        
        JScrollPane scrollPane = new JScrollPane(certificationsArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createInterestsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Interests & Hobbies"));
        
        interestsArea = new JTextArea(4, 30);
        interestsArea.setText("• Open Source Contribution\n• Tech Blogging\n• Machine Learning Research\n• Photography");
        interestsArea.setLineWrap(true);
        interestsArea.setWrapStyleWord(true);
        interestsArea.setFont(new Font("Arial", Font.PLAIN, 11));
        
        JScrollPane scrollPane = new JScrollPane(interestsArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createExperiencePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Work Experience"));
        
        experienceArea = new JTextArea(12, 40);
        experienceArea.setText("Senior Software Engineer | Tech Corp | 2020 - Present\n• Led development of microservices architecture serving 1M+ users\n• Improved system performance by 40% through optimization\n• Mentored team of 5 junior developers\n\nSoftware Developer | StartupXYZ | 2018 - 2020\n• Built scalable web applications using React and Node.js\n• Implemented CI/CD pipeline reducing deployment time by 60%\n• Collaborated with cross-functional teams on product features");
        experienceArea.setLineWrap(true);
        experienceArea.setWrapStyleWord(true);
        experienceArea.setFont(new Font("Arial", Font.PLAIN, 11));
        
        JScrollPane scrollPane = new JScrollPane(experienceArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createEducationPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Education"));
        
        educationArea = new JTextArea(8, 40);
        educationArea.setText("Master of Science in Computer Science\nStanford University | 2016 - 2018\nGPA: 3.9/4.0\nThesis: Machine Learning for Predictive Analytics\n\nBachelor of Technology in Computer Engineering\nMassachusetts Institute of Technology | 2012 - 2016\nGPA: 3.8/4.0\nHonors: Dean's List, Summa Cum Laude");
        educationArea.setLineWrap(true);
        educationArea.setWrapStyleWord(true);
        educationArea.setFont(new Font("Arial", Font.PLAIN, 11));
        
        JScrollPane scrollPane = new JScrollPane(educationArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createProjectsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Key Projects"));
        
        projectsArea = new JTextArea(10, 40);
        projectsArea.setText("E-Commerce Platform\n• Developed full-stack e-commerce solution with 50K+ active users\n• Technologies: React, Spring Boot, PostgreSQL, AWS\n• Implemented payment gateway integration and inventory management\n\nAI Chatbot System\n• Created intelligent chatbot using NLP and machine learning\n• Reduced customer support tickets by 35%\n• Tech Stack: Python, TensorFlow, Flask, MongoDB");
        projectsArea.setLineWrap(true);
        projectsArea.setWrapStyleWord(true);
        projectsArea.setFont(new Font("Arial", Font.PLAIN, 11));
        
        JScrollPane scrollPane = new JScrollPane(projectsArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JTextField createTextField(String text) {
        JTextField field = new JTextField(text);
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setPreferredSize(new Dimension(200, 30));
        return field;
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        PrintFrame printFrame = new PrintFrame();
        
        // Set all data
        printFrame.setProfileImage(profileImage);
        printFrame.setFullName(fullName.getText());
        printFrame.setJobTitle(jobTitle.getText());
        printFrame.setPhone(phone.getText());
        printFrame.setEmail(email.getText());
        printFrame.setAddress(address.getText());
        printFrame.setLinkedIn(linkedin.getText());
        printFrame.setGitHub(github.getText());
        printFrame.setWebsite(website.getText());
        printFrame.setProfileSummary(profileSummary.getText());
        printFrame.setSkills(skillsArea.getText());
        printFrame.setLanguages(languagesArea.getText());
        printFrame.setCertifications(certificationsArea.getText());
        printFrame.setInterests(interestsArea.getText());
        printFrame.setExperience(experienceArea.getText());
        printFrame.setEducation(educationArea.getText());
        printFrame.setProjects(projectsArea.getText());
        printFrame.setThemeColor(jPanel1.getBackground());
        
        printFrame.setVisible(true);
        dispose();
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        Color initialColor = jPanel1.getBackground();
        Color selectedColor = JColorChooser.showDialog(this, "Choose Theme Color", initialColor);

        if (selectedColor != null) {
            jPanel1.setBackground(selectedColor);
            jButton1.setBackground(selectedColor.brighter());
            jButton2.setBackground(selectedColor);
        }
    }

    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        java.awt.EventQueue.invokeLater(() -> new Frame1().setVisible(true));
    }

    // Variables declaration
    private JLabel photoLabel;
    private JTextField fullName, jobTitle, phone, email, address, linkedin, github, website;
    private JTextArea profileSummary, skillsArea, languagesArea, certificationsArea;
    private JTextArea interestsArea, experienceArea, educationArea, projectsArea;
    private JButton jButton1, jButton2;
    private JColorChooser jColorChooser;
    private JPanel jPanel1, jPanel2;
}