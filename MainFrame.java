package oop_p;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;

public class MainFrame extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JTextField majorField;
    private JTextField courseField;
    private JTextField hoursField;
    private JTextArea displayArea;

    private static final String PH_ID = "e.g.  20230001";
    private static final String PH_NAME = "e.g.  Ahmed Al-Hassan";
    private static final String PH_MAJOR = "e.g.  Computer Science";
    private static final String PH_COURSE = "e.g.  Data Structures";
    private static final String PH_HOURS = "e.g.  3";

    private static final Color C_PRIMARY = new Color(30, 100, 180);
    private static final Color C_SUCCESS = new Color(34, 153, 84);
    private static final Color C_NEUTRAL = new Color(58, 78, 99);
    private static final Color C_DANGER = new Color(185, 50, 40);
    private static final Color C_ORANGE = new Color(210, 110, 20);
    private static final Color C_BG = new Color(240, 242, 246);
    private static final Color C_CARD = new Color(255, 255, 255);
    private static final Color C_TEXT = new Color(30, 39, 46);
    private static final Color C_MUTED = new Color(127, 140, 141);
    private static final Color C_BORDER = new Color(200, 207, 215);
    private static final Color C_AREA_BG = new Color(248, 249, 250);

    private static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_SUB = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_CARD = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_FIELD = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_BTN = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_MONO = new Font("Monospaced", Font.PLAIN, 12);

    private final StudentFileManager fileManager = new StudentFileManager();

    public MainFrame() {
        buildWindow();
    }

    private void buildWindow() {
        setTitle("Student Course Registration System");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(980, 680);
        setMinimumSize(new Dimension(960, 640));
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(C_BG);
        setLayout(new BorderLayout(0, 0));

        add(buildHeader(), BorderLayout.NORTH);
        add(buildCenter(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                actionExit();
            }
        });
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(C_PRIMARY);
        header.setBorder(new EmptyBorder(18, 28, 18, 28));

        JLabel title = label("  Student Course Registration System", FONT_TITLE, Color.WHITE);
        JLabel sub = label("  Manage student records and course registrations", FONT_SUB, new Color(180, 210, 245));

        JPanel stack = new JPanel(new GridLayout(2, 1, 0, 4));
        stack.setOpaque(false);
        stack.add(title);
        stack.add(sub);

        JLabel badge = new JLabel("SmartStudy", SwingConstants.RIGHT);
        badge.setFont(new Font("Segoe UI", Font.BOLD | Font.ITALIC, 14));
        badge.setForeground(new Color(160, 200, 240));
        badge.setBorder(new EmptyBorder(0, 0, 0, 4));

        header.add(stack, BorderLayout.CENTER);
        header.add(badge, BorderLayout.EAST);
        return header;
    }

    private JPanel buildCenter() {
        JPanel center = new JPanel(new GridLayout(1, 2, 14, 0));
        center.setBackground(C_BG);
        center.setBorder(new EmptyBorder(16, 16, 8, 16));
        center.add(buildFormCard());
        center.add(buildDisplayCard());
        return center;
    }

    private JPanel buildFormCard() {
        JPanel card = card();

        JLabel heading = label("Student Information", FONT_CARD, C_PRIMARY);
        heading.setBorder(new EmptyBorder(0, 0, 14, 0));

        idField = placeholder(PH_ID);
        nameField = placeholder(PH_NAME);
        majorField = placeholder(PH_MAJOR);
        courseField = placeholder(PH_COURSE);
        hoursField = placeholder(PH_HOURS);

        String[] lbls = {"Student ID *", "Student Name *", "Major *", "Course Name *", "Credit Hours *"};
        JTextField[] fds = {idField, nameField, majorField, courseField, hoursField};

        JPanel fields = new JPanel();
        fields.setLayout(new BoxLayout(fields, BoxLayout.Y_AXIS));
        fields.setBackground(C_CARD);

        for (int i = 0; i < lbls.length; i++) {
            JLabel lbl = label(lbls[i], FONT_LABEL, C_TEXT);
            lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

            fds[i].setAlignmentX(Component.LEFT_ALIGNMENT);
            fds[i].setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

            fields.add(lbl);
            fields.add(Box.createVerticalStrut(4));
            fields.add(fds[i]);
            if (i < lbls.length - 1) {
                fields.add(Box.createVerticalStrut(11));
            }
        }

        JLabel hint = label("* To delete: enter the Student ID only, then click Delete",
                new Font("Segoe UI", Font.ITALIC, 11), C_ORANGE);
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel note = label("* All fields are required to save", FONT_SUB, C_MUTED);
        note.setAlignmentX(Component.LEFT_ALIGNMENT);

        fields.add(Box.createVerticalStrut(10));
        fields.add(hint);
        fields.add(Box.createVerticalStrut(4));
        fields.add(note);

        card.add(heading, BorderLayout.NORTH);
        card.add(fields, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildDisplayCard() {
        JPanel card = card();

        JLabel heading = label("Registered Students", FONT_CARD, C_PRIMARY);
        heading.setBorder(new EmptyBorder(0, 0, 14, 0));

        displayArea = new JTextArea();
        displayArea.setFont(FONT_MONO);
        displayArea.setEditable(false);
        displayArea.setBackground(C_AREA_BG);
        displayArea.setForeground(C_TEXT);
        displayArea.setBorder(new EmptyBorder(10, 12, 10, 12));
        displayArea.setLineWrap(true);
        displayArea.setWrapStyleWord(true);
        displayArea.setText("\n  Click \"Show Students\" to load saved records.\n");

        JScrollPane scroll = new JScrollPane(displayArea);
        scroll.setBorder(new LineBorder(C_BORDER, 1));
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scroll.getVerticalScrollBar().setUnitIncrement(14);

        card.add(heading, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildFooter() {
        JPanel wrap = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        wrap.setBackground(C_BG);
        wrap.setBorder(new EmptyBorder(8, 16, 16, 16));

        JButton btnSave = btn("Save Student", C_PRIMARY, Color.WHITE);
        JButton btnShow = btn("Show Students", C_SUCCESS, Color.WHITE);
        JButton btnDelete = btn("Delete Student", C_ORANGE, Color.WHITE);
        JButton btnClear = btn("Clear Fields", C_NEUTRAL, Color.WHITE);
        JButton btnExit = btn("Delete All & Exit", C_DANGER, Color.WHITE);

        btnSave.addActionListener(e -> actionSave());
        btnShow.addActionListener(e -> actionShow());
        btnDelete.addActionListener(e -> actionDelete());
        btnClear.addActionListener(e -> actionClear());
        btnExit.addActionListener(e -> actionExit());

        wrap.add(btnSave);
        wrap.add(btnShow);
        wrap.add(btnDelete);
        wrap.add(btnClear);
        wrap.add(btnExit);
        return wrap;
    }

    private void actionSave() {
        String id = fieldVal(idField, PH_ID);
        String name = fieldVal(nameField, PH_NAME);
        String major = fieldVal(majorField, PH_MAJOR);
        String courseName = fieldVal(courseField, PH_COURSE);
        String hoursStr = fieldVal(hoursField, PH_HOURS);

        if (id.isEmpty() || name.isEmpty() || major.isEmpty() || courseName.isEmpty() || hoursStr.isEmpty()) {
            warn("Please fill in all required fields before saving.");
            return;
        }

        if (!id.matches("\\d+")) {
            err("Student ID must contain digits only (no spaces or letters).");
            idField.requestFocus();
            return;
        }

        if (name.matches(".*\\d.*")) {
            err("Student Name must not contain numbers.");
            nameField.requestFocus();
            return;
        }

        int hours;
        try {
            hours = Integer.parseInt(hoursStr);
        } catch (NumberFormatException ex) {
            err("Credit Hours must be a whole number (e.g. 3).");
            hoursField.requestFocus();
            return;
        }

        if (hours < 1 || hours > 6) {
            err("Credit Hours must be between 1 and 6.");
            hoursField.requestFocus();
            return;
        }

        try {
            if (fileManager.isIdExists(id)) {
                err("Student ID \"" + id + "\" is already registered.\nPlease use a different ID.");
                idField.requestFocus();
                return;
            }
        } catch (IOException ex) {
            err("Could not verify Student ID uniqueness:\n" + ex.getMessage());
            return;
        }

        Course course = new Course(courseName, hours);
        Student student = new Student(id, name, major, course);

        try {
            fileManager.saveStudent(student);
            JOptionPane.showMessageDialog(
                    this,
                    "Student record saved successfully!\n\n"
                            + "  ID     : " + id + "\n"
                            + "  Name   : " + name + "\n"
                            + "  Course : " + courseName + " (" + hours + " credits)",
                    "Record Saved",
                    JOptionPane.INFORMATION_MESSAGE
            );
            actionClear();
        } catch (IOException ex) {
            err("Failed to save the record:\n" + ex.getMessage());
        }
    }

    private void actionShow() {
        try {
            String data = fileManager.readStudents();
            displayArea.setText(data);
            displayArea.setCaretPosition(0);
        } catch (IOException ex) {
            err("Failed to load records:\n" + ex.getMessage());
        }
    }

    private void actionDelete() {
        String id = fieldVal(idField, PH_ID);

        if (id.isEmpty()) {
            warn("Please enter the Student ID you want to delete.");
            idField.requestFocus();
            return;
        }

        if (!id.matches("\\d+")) {
            err("Student ID must contain digits only.");
            idField.requestFocus();
            return;
        }

        try {
            if (!fileManager.isIdExists(id)) {
                err("Student ID \"" + id + "\" was not found in the records.\nNothing was deleted.");
                idField.requestFocus();
                return;
            }
        } catch (IOException ex) {
            err("Could not search for Student ID:\n" + ex.getMessage());
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to permanently delete student ID:\n\n"
                        + "  " + id + "\n\n"
                        + "This action cannot be undone.",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            boolean deleted = fileManager.deleteStudent(id);
            if (deleted) {
                JOptionPane.showMessageDialog(
                        this,
                        "Student ID \"" + id + "\" has been deleted successfully.",
                        "Deleted",
                        JOptionPane.INFORMATION_MESSAGE
                );
                actionClear();
                actionShow();
            } else {
                err("Could not delete Student ID \"" + id + "\".");
            }
        } catch (IOException ex) {
            err("Failed to delete the record:\n" + ex.getMessage());
        }
    }

    private void actionClear() {
        resetField(idField, PH_ID);
        resetField(nameField, PH_NAME);
        resetField(majorField, PH_MAJOR);
        resetField(courseField, PH_COURSE);
        resetField(hoursField, PH_HOURS);
        idField.requestFocus();
    }

    private void actionExit() {
        int r = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit the application?\n\nAll saved student records will be deleted.",
                "Confirm Exit",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (r == JOptionPane.YES_OPTION) {
            try {
                fileManager.clearAllStudents();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Failed to clear student records:\n" + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
            System.exit(0);
        }
    }

    private JPanel card() {
        JPanel p = new JPanel(new BorderLayout(0, 6));
        p.setBackground(C_CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(C_BORDER, 1, true),
                new EmptyBorder(18, 20, 18, 20)
        ));
        return p;
    }

    private JLabel label(String text, Font font, Color fg) {
        JLabel l = new JLabel(text);
        l.setFont(font);
        l.setForeground(fg);
        return l;
    }

    private JTextField placeholder(String ph) {
        JTextField f = new JTextField(ph);
        f.setFont(FONT_FIELD);
        f.setForeground(C_MUTED);
        f.setBackground(C_CARD);
        f.setCaretColor(C_TEXT);
        f.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(C_BORDER, 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));

        f.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (f.getText().equals(ph)) {
                    f.setText("");
                    f.setForeground(C_TEXT);
                    f.setBorder(BorderFactory.createCompoundBorder(
                            new LineBorder(C_PRIMARY, 1, true),
                            new EmptyBorder(5, 10, 5, 10)
                    ));
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (f.getText().trim().isEmpty()) {
                    f.setText(ph);
                    f.setForeground(C_MUTED);
                }
                f.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(C_BORDER, 1, true),
                        new EmptyBorder(5, 10, 5, 10)
                ));
            }
        });

        return f;
    }

    private JButton btn(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setFont(FONT_BTN);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(148, 42));

        b.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                b.setBackground(bg.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                b.setBackground(bg);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                b.setBackground(bg.darker().darker());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                b.setBackground(bg.darker());
            }
        });

        return b;
    }

    private String fieldVal(JTextField f, String ph) {
        String t = f.getText().trim();
        return t.equals(ph.trim()) ? "" : t;
    }

    private void resetField(JTextField f, String ph) {
        f.setText(ph);
        f.setForeground(C_MUTED);
        f.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(C_BORDER, 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));
    }

    private void warn(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Warning", JOptionPane.WARNING_MESSAGE);
    }

    private void err(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Input Error", JOptionPane.ERROR_MESSAGE);
    }
}