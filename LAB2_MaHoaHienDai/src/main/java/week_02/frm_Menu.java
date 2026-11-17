package week_02;

import javax.swing.*;
import java.awt.*;

public class frm_Menu extends JFrame {
    private JButton btn_des;
    private JButton btn_tripledes;
    private JButton btn_aes;
    private JButton btn_rc4;
    private JButton btn_twofish;
    private JButton btn_aesctr;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        setTitle("LAB 2 - Mã hóa đối xứng hiện đại");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 360);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Top Header
        JPanel headerPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        JLabel lblTitle = new JLabel("LAB 2 - MÃ HÓA ĐỐI XỨNG HIỆN ĐẠI", JLabel.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JLabel lblSub = new JLabel("Chọn một bài để mở form tương ứng:", JLabel.LEFT);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        headerPanel.add(lblTitle);
        headerPanel.add(lblSub);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Center 8 Buttons in Grid 3 rows x 3 cols (or 3x3 with one blank, or 4 rows x 2 cols)
        // In the lab image: 3 columns:
        // Col 1: 2.1 DES, 2.4 RC4, Kết nối SQL Server
        // Col 2: 2.2 TripleDES, 2.5 Twofish, Xem lịch sử
        // Col 3: 2.3 AES + Login, 2.6 Nâng cao - AES-CTR, (empty)
        JPanel gridPanel = new JPanel(new GridLayout(3, 3, 15, 12));

        btn_des = new JButton("2.1 DES");
        btn_tripledes = new JButton("2.2 TripleDES");
        btn_aes = new JButton("2.3 AES + Login");
        btn_rc4 = new JButton("2.4 RC4");
        btn_twofish = new JButton("2.5 Twofish");
        btn_aesctr = new JButton("2.6 Nâng cao - AES-CTR");
        btn_sql = new JButton("Kết nối SQL Server");
        btn_history = new JButton("Xem lịch sử");

        gridPanel.add(btn_des);
        gridPanel.add(btn_tripledes);
        gridPanel.add(btn_aes);

        gridPanel.add(btn_rc4);
        gridPanel.add(btn_twofish);
        gridPanel.add(btn_aesctr);

        gridPanel.add(btn_sql);
        gridPanel.add(btn_history);
        gridPanel.add(new JLabel("")); // empty cell

        mainPanel.add(gridPanel, BorderLayout.CENTER);

        // Footer Note
        JLabel lblNote = new JLabel("Bài nâng cao 02 (AES-CBC) viết bằng Python: chạy tệp aes_cbc_gui.py.");
        lblNote.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        mainPanel.add(lblNote, BorderLayout.SOUTH);

        add(mainPanel);

        // Event Listeners
        btn_des.addActionListener(e -> new frm_DES().setVisible(true));
        btn_tripledes.addActionListener(e -> new frm_TripleDES().setVisible(true));
        btn_aes.addActionListener(e -> new frm_AES().setVisible(true));
        btn_rc4.addActionListener(e -> new frm_RC4().setVisible(true));
        btn_twofish.addActionListener(e -> new frm_Twofish().setVisible(true));
        btn_aesctr.addActionListener(e -> new frm_AES_CTR().setVisible(true));
        btn_sql.addActionListener(e -> new frm_KetNoiSQL().setVisible(true));
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));
    }

    public static void main(String[] args) {
        // Áp dụng LookAndFeel hệ thống Windows
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
