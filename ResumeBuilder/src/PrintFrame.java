// import java.awt.*;
// import java.awt.image.BufferedImage;
// import java.awt.print.PageFormat;
// import java.awt.print.Printable;
// import java.awt.print.PrinterException;
// import java.awt.print.PrinterJob;
// import java.io.File;
// import java.io.IOException;
// import javax.imageio.ImageIO;
// import javax.print.PrintService;
// import javax.print.attribute.HashPrintRequestAttributeSet;
// import javax.print.attribute.PrintRequestAttributeSet;
// import javax.print.attribute.standard.MediaSizeName;
// import javax.print.attribute.standard.OrientationRequested;
// import javax.print.attribute.standard.PrintQuality;
// import javax.print.attribute.standard.PrinterResolution;
// import javax.print.attribute.standard.Sides;
// import javax.swing.*;

// public class PrintFrame extends javax.swing.JFrame {

//     public PrintFrame() {
//         initComponents();
//         setLocationRelativeTo(null);
//     }

//     @SuppressWarnings("unchecked")
//     private void initComponents() {
//         setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
//         setTitle("Resume Preview");
        
//         Container contentPane = getContentPane();
//         contentPane.setLayout(new BorderLayout());
        
//         // Header Panel
//         JPanel headerPanel = new JPanel(new BorderLayout());
//         headerPanel.setBackground(new Color(255, 204, 204));
//         headerPanel.setPreferredSize(new Dimension(800, 60));
        
//         JLabel headerLabel = new JLabel("Resume Builder");
//         headerLabel.setFont(new Font("Segoe UI Black", Font.PLAIN, 28));
//         headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
//         jButton1 = new JButton("Print / Save as PDF");
//         jButton1.setBackground(new Color(255, 153, 153));
//         jButton1.setFont(new Font("Times New Roman", Font.PLAIN, 16));
//         jButton1.addActionListener(evt -> jButton1ActionPerformed(evt));
        
//         headerPanel.add(headerLabel, BorderLayout.CENTER);
//         headerPanel.add(jButton1, BorderLayout.EAST);
//         contentPane.add(headerPanel, BorderLayout.NORTH);
        
//         // Main Resume Panel - This is what gets printed
//         jPanel1 = new JPanel();
//         jPanel1.setBackground(Color.WHITE);
//         jPanel1.setPreferredSize(new Dimension(794, 1123)); // A4 size in pixels at 96 DPI
//         jPanel1.setLayout(null); // Using absolute positioning for print layout
        
//         // Initialize all components
//         initializeResumeComponents();
        
//         // Wrap in scroll pane
//         JScrollPane scrollPane = new JScrollPane(jPanel1);
//         scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
//         scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
//         scrollPane.getVerticalScrollBar().setUnitIncrement(16);
//         contentPane.add(scrollPane, BorderLayout.CENTER);
        
//         pack();
//         setSize(850, 900);
//     }
    
//     private void initializeResumeComponents() {
//         // Color accent panel at top
//         ColorPanel = new JPanel();
//         ColorPanel.setBackground(new Color(204, 204, 255));
//         ColorPanel.setBounds(0, 0, 794, 15);
//         jPanel1.add(ColorPanel);
        
//         // NAME - Large, centered at top
//         name = new JLabel("NAME", SwingConstants.CENTER);
//         name.setFont(new Font("Arial", Font.BOLD, 32));
//         name.setForeground(new Color(51, 51, 51));
//         name.setBounds(50, 25, 694, 45);
//         jPanel1.add(name);
        
//         // Divider line
//         JSeparator separator1 = new JSeparator();
//         separator1.setBounds(50, 75, 694, 2);
//         separator1.setForeground(new Color(200, 200, 200));
//         jPanel1.add(separator1);
        
//         // ============ LEFT COLUMN (320px wide) ============
//         int leftX = 50;
//         int leftWidth = 240;
//         int currentY = 90;
        
//         // CONTACT Section
//         JLabel contactHeader = createSectionHeader("CONTACT");
//         contactHeader.setBounds(leftX, currentY, leftWidth, 30);
//         jPanel1.add(contactHeader);
//         currentY += 35;
        
//         // Phone
//         JPanel phonePanel = new JPanel(new BorderLayout(5, 0));
//         phonePanel.setBackground(Color.WHITE);
//         phonePanel.setBounds(leftX, currentY, leftWidth, 20);
//         JLabel phoneIcon = new JLabel("📞");
//         numb = new JLabel("Contact Number");
//         numb.setFont(new Font("Arial", Font.PLAIN, 10));
//         phonePanel.add(phoneIcon, BorderLayout.WEST);
//         phonePanel.add(numb, BorderLayout.CENTER);
//         jPanel1.add(phonePanel);
//         currentY += 25;
        
//         // Email
//         JPanel emailPanel = new JPanel(new BorderLayout(5, 0));
//         emailPanel.setBackground(Color.WHITE);
//         emailPanel.setBounds(leftX, currentY, leftWidth, 20);
//         JLabel emailIcon = new JLabel("✉");
//         email = new JLabel("email@example.com");
//         email.setFont(new Font("Arial", Font.PLAIN, 10));
//         emailPanel.add(emailIcon, BorderLayout.WEST);
//         emailPanel.add(email, BorderLayout.CENTER);
//         jPanel1.add(emailPanel);
//         currentY += 25;
        
//         // Git
//         JPanel gitPanel = new JPanel(new BorderLayout(5, 0));
//         gitPanel.setBackground(Color.WHITE);
//         gitPanel.setBounds(leftX, currentY, leftWidth, 20);
//         JLabel gitIcon = new JLabel("🔗");
//         giturl = new JLabel("github.com/username");
//         giturl.setFont(new Font("Arial", Font.PLAIN, 10));
//         gitPanel.add(gitIcon, BorderLayout.WEST);
//         gitPanel.add(giturl, BorderLayout.CENTER);
//         jPanel1.add(gitPanel);
//         currentY += 40;
        
//         // SKILLS Section
//         JLabel skillsHeader = createSectionHeader("SKILLS");
//         skillsHeader.setBounds(leftX, currentY, leftWidth, 30);
//         jPanel1.add(skillsHeader);
//         currentY += 35;
        
//         skill = new JLabel("<html><body style='width: 220px'>• Java<br>• MySQL<br>• HTML<br>• CSS</body></html>");
//         skill.setFont(new Font("Arial", Font.PLAIN, 11));
//         skill.setVerticalAlignment(SwingConstants.TOP);
//         skill.setBounds(leftX, currentY, leftWidth, 100);
//         jPanel1.add(skill);
//         currentY += 120;
        
//         // EDUCATION Section
//         JLabel educationHeader = createSectionHeader("EDUCATION");
//         educationHeader.setBounds(leftX, currentY, leftWidth, 30);
//         jPanel1.add(educationHeader);
//         currentY += 35;
        
//         // School 1
//         schoolyear = new JLabel("2018-19");
//         schoolyear.setFont(new Font("Arial", Font.BOLD, 10));
//         schoolyear.setForeground(new Color(100, 100, 100));
//         schoolyear.setBounds(leftX, currentY, leftWidth, 15);
//         jPanel1.add(schoolyear);
//         currentY += 18;
        
//         schoolinfo = new JLabel("<html><body style='width: 220px'>School Name<br>Degree/Program<br>GPA: 9.0</body></html>");
//         schoolinfo.setFont(new Font("Arial", Font.PLAIN, 10));
//         schoolinfo.setVerticalAlignment(SwingConstants.TOP);
//         schoolinfo.setBounds(leftX, currentY, leftWidth, 60);
//         jPanel1.add(schoolinfo);
//         currentY += 70;
        
//         // School 2
//         degreeyear = new JLabel("2019-22");
//         degreeyear.setFont(new Font("Arial", Font.BOLD, 10));
//         degreeyear.setForeground(new Color(100, 100, 100));
//         degreeyear.setBounds(leftX, currentY, leftWidth, 15);
//         jPanel1.add(degreeyear);
//         currentY += 18;
        
//         degreeinfo = new JLabel("<html><body style='width: 220px'>University Name<br>Bachelor's Degree<br>CGPA: 9.86</body></html>");
//         degreeinfo.setFont(new Font("Arial", Font.PLAIN, 10));
//         degreeinfo.setVerticalAlignment(SwingConstants.TOP);
//         degreeinfo.setBounds(leftX, currentY, leftWidth, 60);
//         jPanel1.add(degreeinfo);
        
//         // ============ RIGHT COLUMN (404px wide) ============
//         int rightX = 320;
//         int rightWidth = 424;
//         currentY = 90;
        
//         // PROFILE Section
//         JLabel profileHeader = createSectionHeader("PROFILE");
//         profileHeader.setBounds(rightX, currentY, rightWidth, 30);
//         jPanel1.add(profileHeader);
//         currentY += 35;
        
//         profile = new JLabel("<html><body style='width: 400px'>Professional summary goes here. This section should contain a brief overview of your skills, experience, and career objectives.</body></html>");
//         profile.setFont(new Font("Arial", Font.PLAIN, 11));
//         profile.setVerticalAlignment(SwingConstants.TOP);
//         profile.setBounds(rightX, currentY, rightWidth, 70);
//         jPanel1.add(profile);
//         currentY += 85;
        
//         // EXPERIENCE Section
//         JLabel experienceHeader = createSectionHeader("EXPERIENCE");
//         experienceHeader.setBounds(rightX, currentY, rightWidth, 30);
//         jPanel1.add(experienceHeader);
//         currentY += 35;
        
//         experience = new JLabel("<html><body style='width: 400px'>" +
//             "• Java Intern - CodeClause (1 month)<br>" +
//             "• Java Intern - LetsGrowMore (1 month)<br>" +
//             "• Full Stack Web Intern - Bharat Intern (1 month)<br>" +
//             "• Java Intern - TechnoHacks (1 month)" +
//             "</body></html>");
//         experience.setFont(new Font("Arial", Font.PLAIN, 11));
//         experience.setVerticalAlignment(SwingConstants.TOP);
//         experience.setBounds(rightX, currentY, rightWidth, 100);
//         jPanel1.add(experience);
//         currentY += 120;
        
//         // CERTIFICATES Section
//         JLabel certificatesHeader = createSectionHeader("CERTIFICATES");
//         certificatesHeader.setBounds(rightX, currentY, rightWidth, 30);
//         jPanel1.add(certificatesHeader);
//         currentY += 35;
        
//         certificates = new JLabel("<html><body style='width: 400px'>" +
//             "• JAVA PROGRAMMING - GreatLearning<br>" +
//             "• PRINCIPLES OF SECURE CODING - Coursera<br>" +
//             "• MySQL BASICS - GreatLearning<br>" +
//             "• INTRODUCTION TO HTML - Coursera" +
//             "</body></html>");
//         certificates.setFont(new Font("Arial", Font.PLAIN, 11));
//         certificates.setVerticalAlignment(SwingConstants.TOP);
//         certificates.setBounds(rightX, currentY, rightWidth, 100);
//         jPanel1.add(certificates);
        
//         // Vertical separator line between columns
//         JSeparator verticalSep = new JSeparator(SwingConstants.VERTICAL);
//         verticalSep.setBounds(305, 90, 2, 1000);
//         verticalSep.setForeground(new Color(230, 230, 230));
//         jPanel1.add(verticalSep);
//     }
    
//     private JLabel createSectionHeader(String text) {
//         JLabel header = new JLabel(text);
//         header.setFont(new Font("Arial", Font.BOLD, 14));
//         header.setForeground(new Color(51, 51, 51));
//         header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(204, 204, 255)));
//         return header;
//     }

//     private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
//         PrinterJob job = PrinterJob.getPrinterJob();

//         if (job.printDialog()) {
//             try {
//                 int dpi = 300; // Good quality for printing
//                 double scaleFactor = dpi / 96.0; // 96 DPI is standard screen resolution

//                 int width = (int) (jPanel1.getWidth() * scaleFactor);
//                 int height = (int) (jPanel1.getHeight() * scaleFactor);

//                 BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
//                 Graphics2D graphics2D = image.createGraphics();
                
//                 // Better rendering quality
//                 graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
//                 graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
//                 graphics2D.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
//                 graphics2D.scale(scaleFactor, scaleFactor);
//                 jPanel1.paint(graphics2D);
//                 graphics2D.dispose();

//                 // Save as PNG (PDF writing requires additional libraries)
//                 File outputFile = new File("resume_output.png");
//                 ImageIO.write(image, "png", outputFile);
                
//                 PrintRequestAttributeSet attr = new HashPrintRequestAttributeSet();
//                 attr.add(MediaSizeName.ISO_A4);
//                 attr.add(OrientationRequested.PORTRAIT);
//                 attr.add(PrintQuality.HIGH);
//                 attr.add(new PrinterResolution(dpi, dpi, PrinterResolution.DPI));
//                 attr.add(Sides.ONE_SIDED);

//                 job.setPrintable(new ImagePrintable(image, job.getPrintService()));
//                 job.print(attr);
                
//                 JOptionPane.showMessageDialog(this, 
//                     "Resume saved as resume_output.png and sent to printer!", 
//                     "Success", 
//                     JOptionPane.INFORMATION_MESSAGE);
                    
//             } catch (PrinterException | IOException ex) {
//                 ex.printStackTrace();
//                 JOptionPane.showMessageDialog(this, 
//                     "Error: " + ex.getMessage(), 
//                     "Print Error", 
//                     JOptionPane.ERROR_MESSAGE);
//             }
//         }
//     }

//     private static class ImagePrintable implements Printable {
//         private final BufferedImage image;
//         private final PrintService printService;

//         public ImagePrintable(BufferedImage image, PrintService printService) {
//             this.image = image;
//             this.printService = printService;
//         }

//         @Override
//         public int print(Graphics g, PageFormat pageFormat, int pageIndex) {
//             if (pageIndex > 0) {
//                 return Printable.NO_SUCH_PAGE;
//             }

//             Graphics2D g2d = (Graphics2D) g;
//             g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
//             g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());

//             // Scale to fit page while maintaining aspect ratio
//             double scaleX = pageFormat.getImageableWidth() / image.getWidth();
//             double scaleY = pageFormat.getImageableHeight() / image.getHeight();
//             double scale = Math.min(scaleX, scaleY);
            
//             int scaledWidth = (int) (image.getWidth() * scale);
//             int scaledHeight = (int) (image.getHeight() * scale);
            
//             g2d.drawImage(image, 0, 0, scaledWidth, scaledHeight, null);

//             return Printable.PAGE_EXISTS;
//         }
//     }

//     public static void main(String args[]) {
//         try {
//             UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
//         } catch (Exception ex) {
//             ex.printStackTrace();
//         }

//         java.awt.EventQueue.invokeLater(() -> new PrintFrame().setVisible(true));
//     }

//     // Public variables for Frame1 to set
//     public JPanel ColorPanel;
//     public JLabel certificates;
//     public JLabel degreeinfo;
//     public JLabel degreeyear;
//     public JLabel email;
//     public JLabel experience;
//     public JLabel giturl;
//     public JButton jButton1;
//     public JPanel jPanel1;
//     public JLabel name;
//     public JLabel numb;
//     public JLabel profile;
//     public JLabel schoolinfo;
//     public JLabel schoolyear;
//     public JLabel skill;
// }
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.print.*;
import java.io.File;
import javax.imageio.ImageIO;
import javax.print.attribute.*;
import javax.print.attribute.standard.*;
import javax.swing.*;

public class PrintFrame extends JFrame {
    private BufferedImage profileImage;
    private Color themeColor = new Color(70, 130, 180); // Steel Blue default
    
    // Data fields
    private String fullName = "JOHN DOE";
    private String jobTitle = "Software Developer";
    private String phone = "+1 234 567 8900";
    private String email = "john.doe@example.com";
    private String address = "123 Main St, City, State 12345";
    private String linkedin = "linkedin.com/in/johndoe";
    private String github = "github.com/johndoe";
    private String website = "www.johndoe.com";
    private String profileSummary = "";
    private String skills = "";
    private String languages = "";
    private String certifications = "";
    private String interests = "";
    private String experience = "";
    private String education = "";
    private String projects = "";
    
    private JPanel resumePanel;

    public PrintFrame() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Resume Preview");
        
        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());
        
        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(255, 204, 204));
        headerPanel.setPreferredSize(new Dimension(800, 60));
        
        JLabel headerLabel = new JLabel("Resume Preview");
        headerLabel.setFont(new Font("Segoe UI Black", Font.PLAIN, 24));
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JButton printBtn = new JButton("Print / Save");
        printBtn.setFont(new Font("Arial", Font.PLAIN, 14));
        printBtn.setBackground(new Color(102, 204, 102));
        printBtn.addActionListener(evt -> printResume());
        
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        headerPanel.add(printBtn, BorderLayout.EAST);
        contentPane.add(headerPanel, BorderLayout.NORTH);
        
        // Resume Panel
        resumePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawResume((Graphics2D) g);
            }
        };
        resumePanel.setBackground(Color.WHITE);
        resumePanel.setPreferredSize(new Dimension(794, 1123)); // A4 at 96 DPI
        
        JScrollPane scrollPane = new JScrollPane(resumePanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        contentPane.add(scrollPane, BorderLayout.CENTER);
        
        pack();
        setSize(850, 950);
    }
    
    private void drawResume(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        
        int width = 794;
        int leftColumnWidth = 250;
        int rightColumnWidth = 544;
        int margin = 30;
        
        // LEFT COLUMN BACKGROUND
        g.setColor(new Color(240, 240, 245));
        g.fillRect(0, 0, leftColumnWidth, 1123);
        
        // THEME COLOR ACCENT BAR
        g.setColor(themeColor);
        g.fillRect(0, 0, leftColumnWidth, 8);
        
        int leftX = 20;
        int rightX = leftColumnWidth + 30;
        int currentY = 30;
        
        // === PROFILE PHOTO ===
        if (profileImage != null) {
            int photoSize = 120;
            int photoX = leftX + (leftColumnWidth - photoSize - 40) / 2;
            
            // Draw circular mask
            g.setClip(new java.awt.geom.Ellipse2D.Float(photoX, currentY, photoSize, photoSize));
            g.drawImage(profileImage, photoX, currentY, photoSize, photoSize, null);
            g.setClip(null);
            
            // Draw border
            g.setColor(themeColor);
            g.setStroke(new BasicStroke(3));
            g.drawOval(photoX, currentY, photoSize, photoSize);
            
            currentY += photoSize + 20;
        } else {
            currentY += 10;
        }
        
        // === NAME & TITLE (Left Column) ===
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.setColor(themeColor);
        drawCenteredText(g, fullName, leftColumnWidth / 2, currentY, leftColumnWidth - 40);
        currentY += 25;
        
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.setColor(new Color(80, 80, 80));
        drawCenteredText(g, jobTitle, leftColumnWidth / 2, currentY, leftColumnWidth - 40);
        currentY += 35;
        
        // === CONTACT INFO ===
        currentY = drawSection(g, "CONTACT", leftX, currentY, leftColumnWidth - 40, new String[]{
            "📞 " + phone,
            "✉ " + email,
            "📍 " + address
        }, 10);
        currentY += 15;
        
        // === LINKS ===
        if (!linkedin.trim().isEmpty() || !github.trim().isEmpty() || !website.trim().isEmpty()) {
            currentY = drawSection(g, "LINKS", leftX, currentY, leftColumnWidth - 40, new String[]{
                linkedin.trim().isEmpty() ? null : "🔗 " + linkedin,
                github.trim().isEmpty() ? null : "💻 " + github,
                website.trim().isEmpty() ? null : "🌐 " + website
            }, 10);
            currentY += 15;
        }
        
        // === SKILLS ===
        if (!skills.trim().isEmpty()) {
            currentY = drawSectionWithText(g, "SKILLS", leftX, currentY, leftColumnWidth - 40, skills, 10);
            currentY += 15;
        }
        
        // === LANGUAGES ===
        if (!languages.trim().isEmpty()) {
            currentY = drawSectionWithText(g, "LANGUAGES", leftX, currentY, leftColumnWidth - 40, languages, 10);
            currentY += 15;
        }
        
        // === CERTIFICATIONS ===
        if (!certifications.trim().isEmpty()) {
            currentY = drawSectionWithText(g, "CERTIFICATIONS", leftX, currentY, leftColumnWidth - 40, certifications, 9);
            currentY += 15;
        }
        
        // === INTERESTS ===
        if (!interests.trim().isEmpty()) {
            currentY = drawSectionWithText(g, "INTERESTS", leftX, currentY, leftColumnWidth - 40, interests, 10);
        }
        
        // === RIGHT COLUMN ===
        currentY = 30;
        
        // === LARGE NAME & TITLE (Right Column Header) ===
        g.setFont(new Font("Arial", Font.BOLD, 32));
        g.setColor(new Color(40, 40, 40));
        currentY = drawWrappedText(g, fullName, rightX, currentY, rightColumnWidth - 60);
        currentY += 5;
        
        g.setFont(new Font("Arial", Font.ITALIC, 16));
        g.setColor(themeColor);
        currentY = drawWrappedText(g, jobTitle, rightX, currentY, rightColumnWidth - 60);
        currentY += 15;
        
        // Divider line
        g.setColor(themeColor);
        g.setStroke(new BasicStroke(2));
        g.drawLine(rightX, currentY, rightX + rightColumnWidth - 60, currentY);
        currentY += 25;
        
        // === PROFESSIONAL SUMMARY ===
        if (!profileSummary.trim().isEmpty()) {
            currentY = drawSectionWithText(g, "PROFESSIONAL SUMMARY", rightX, currentY, rightColumnWidth - 60, profileSummary, 11);
            currentY += 20;
        }
        
        // === WORK EXPERIENCE ===
        if (!experience.trim().isEmpty()) {
            currentY = drawSectionWithText(g, "WORK EXPERIENCE", rightX, currentY, rightColumnWidth - 60, experience, 10);
            currentY += 20;
        }
        
        // === EDUCATION ===
        if (!education.trim().isEmpty()) {
            currentY = drawSectionWithText(g, "EDUCATION", rightX, currentY, rightColumnWidth - 60, education, 10);
            currentY += 20;
        }
        
        // === PROJECTS ===
        if (!projects.trim().isEmpty()) {
            currentY = drawSectionWithText(g, "KEY PROJECTS", rightX, currentY, rightColumnWidth - 60, projects, 10);
        }
    }
    
    private void drawCenteredText(Graphics2D g, String text, int centerX, int y, int maxWidth) {
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int x = centerX - textWidth / 2;
        g.drawString(text, x, y);
    }
    
    private int drawSection(Graphics2D g, String title, int x, int y, int width, String[] items, int fontSize) {
        // Section Title
        g.setFont(new Font("Arial", Font.BOLD, 11));
        g.setColor(themeColor);
        g.drawString(title, x, y);
        y += 15;
        
        // Underline
        g.setStroke(new BasicStroke(2));
        g.drawLine(x, y, x + 40, y);
        y += 15;
        
        // Items
        g.setFont(new Font("Arial", Font.PLAIN, fontSize));
        g.setColor(new Color(60, 60, 60));
        
        for (String item : items) {
            if (item != null && !item.trim().isEmpty()) {
                y = drawWrappedText(g, item, x, y, width);
                y += 8;
            }
        }
        
        return y;
    }
    
    private int drawSectionWithText(Graphics2D g, String title, int x, int y, int width, String text, int fontSize) {
        // Section Title
        g.setFont(new Font("Arial", Font.BOLD, 12));
        g.setColor(themeColor);
        g.drawString(title, x, y);
        y += 15;
        
        // Underline
        g.setStroke(new BasicStroke(2));
        g.drawLine(x, y, x + 50, y);
        y += 18;
        
        // Content
        g.setFont(new Font("Arial", Font.PLAIN, fontSize));
        g.setColor(new Color(50, 50, 50));
        
        String[] paragraphs = text.split("\n\n");
        for (String para : paragraphs) {
            y = drawWrappedText(g, para.trim(), x, y, width);
            y += 10;
        }
        
        return y;
    }
    
    private int drawWrappedText(Graphics2D g, String text, int x, int y, int maxWidth) {
        FontMetrics fm = g.getFontMetrics();
        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();
        
        for (String word : words) {
            String testLine = line.length() == 0 ? word : line + " " + word;
            int testWidth = fm.stringWidth(testLine);
            
            if (testWidth > maxWidth && line.length() > 0) {
                g.drawString(line.toString(), x, y);
                y += fm.getHeight();
                line = new StringBuilder(word);
            } else {
                line = new StringBuilder(testLine);
            }
        }
        
        if (line.length() > 0) {
            g.drawString(line.toString(), x, y);
            y += fm.getHeight();
        }
        
        return y;
    }
    
    private void printResume() {
        PrinterJob job = PrinterJob.getPrinterJob();
        
        if (job.printDialog()) {
            try {
                int dpi = 300;
                double scaleFactor = dpi / 96.0;
                
                int width = (int) (794 * scaleFactor);
                int height = (int) (1123 * scaleFactor);
                
                BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
                Graphics2D g2d = image.createGraphics();
                
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                
                g2d.setColor(Color.WHITE);
                g2d.fillRect(0, 0, width, height);
                
                g2d.scale(scaleFactor, scaleFactor);
                drawResume(g2d);
                g2d.dispose();
                
                // Save as PNG
                File outputFile = new File("professional_resume.png");
                ImageIO.write(image, "png", outputFile);
                
                // Print
                PrintRequestAttributeSet attr = new HashPrintRequestAttributeSet();
                attr.add(MediaSizeName.ISO_A4);
                attr.add(OrientationRequested.PORTRAIT);
                attr.add(PrintQuality.HIGH);
                
                job.setPrintable(new Printable() {
                    @Override
                    public int print(Graphics g, PageFormat pf, int page) {
                        if (page > 0) return NO_SUCH_PAGE;
                        
                        Graphics2D g2d = (Graphics2D) g;
                        g2d.translate(pf.getImageableX(), pf.getImageableY());
                        
                        double scale = Math.min(
                            pf.getImageableWidth() / image.getWidth(),
                            pf.getImageableHeight() / image.getHeight()
                        );
                        
                        g2d.scale(scale, scale);
                        g2d.drawImage(image, 0, 0, null);
                        
                        return PAGE_EXISTS;
                    }
                });
                
                job.print(attr);
                
                JOptionPane.showMessageDialog(this,
                    "Resume saved as professional_resume.png and sent to printer!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                    
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
                    "Print Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // Setters for data
    public void setProfileImage(BufferedImage img) { this.profileImage = img; resumePanel.repaint(); }
    public void setFullName(String s) { this.fullName = s.toUpperCase(); resumePanel.repaint(); }
    public void setJobTitle(String s) { this.jobTitle = s; resumePanel.repaint(); }
    public void setPhone(String s) { this.phone = s; resumePanel.repaint(); }
    public void setEmail(String s) { this.email = s; resumePanel.repaint(); }
    public void setAddress(String s) { this.address = s; resumePanel.repaint(); }
    public void setLinkedIn(String s) { this.linkedin = s; resumePanel.repaint(); }
    public void setGitHub(String s) { this.github = s; resumePanel.repaint(); }
    public void setWebsite(String s) { this.website = s; resumePanel.repaint(); }
    public void setProfileSummary(String s) { this.profileSummary = s; resumePanel.repaint(); }
    public void setSkills(String s) { this.skills = s; resumePanel.repaint(); }
    public void setLanguages(String s) { this.languages = s; resumePanel.repaint(); }
    public void setCertifications(String s) { this.certifications = s; resumePanel.repaint(); }
    public void setInterests(String s) { this.interests = s; resumePanel.repaint(); }
    public void setExperience(String s) { this.experience = s; resumePanel.repaint(); }
    public void setEducation(String s) { this.education = s; resumePanel.repaint(); }
    public void setProjects(String s) { this.projects = s; resumePanel.repaint(); }
    public void setThemeColor(Color c) { this.themeColor = c; resumePanel.repaint(); }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PrintFrame().setVisible(true));
    }
}