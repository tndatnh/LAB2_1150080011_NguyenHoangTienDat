package week_02;

import javax.swing.*;
import java.awt.*;

public class frm_AES_CTR extends JFrame {
    private JTextArea txt_plaintext;
    private JTextField txt_key;
    private JButton btn_genkey;
    private JTextField txt_nonce;
    private JButton btn_gennonce;
    private JTextArea txt_ciphertext;
    private JButton btn_encrypt;
    private JButton btn_decrypt;
    private JButton btn_save;
    private JButton btn_open;
    private JLabel lbl_status;

    public frm_AES_CTR() {
        setTitle("AES-CTR Cipher");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(700, 520);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel lblTitle = new JLabel("BÀI NÂNG CAO 01 - AES-256 CHẾ ĐỘ CTR", JLabel.LEFT);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 5, 4, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Plaintext
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.15;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        formPanel.add(new JLabel("Plaintext:"), gbc);
        txt_plaintext = new JTextArea(3, 30);
        txt_plaintext.setLineWrap(true);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.85;
        formPanel.add(new JScrollPane(txt_plaintext), gbc);

        // Key
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.15;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Key (Base64):"), gbc);
        JPanel pnlKey = new JPanel(new BorderLayout(5, 0));
        txt_key = new JTextField("");
        btn_genkey = new JButton("Generate Key");
        pnlKey.add(txt_key, BorderLayout.CENTER);
        pnlKey.add(btn_genkey, BorderLayout.EAST);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.85;
        formPanel.add(pnlKey, gbc);

        // Nonce
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.15;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Nonce (Base64):"), gbc);
        JPanel pnlNonce = new JPanel(new BorderLayout(5, 0));
        txt_nonce = new JTextField("");
        btn_gennonce = new JButton("Generate Nonce");
        pnlNonce.add(txt_nonce, BorderLayout.CENTER);
        pnlNonce.add(btn_gennonce, BorderLayout.EAST);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.85;
        formPanel.add(pnlNonce, gbc);

        // Ciphertext
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.15;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        formPanel.add(new JLabel("Ciphertext:"), gbc);
        txt_ciphertext = new JTextArea(3, 30);
        txt_ciphertext.setLineWrap(true);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 0.85;
        formPanel.add(new JScrollPane(txt_ciphertext), gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btn_encrypt = new JButton("Encrypt");
        btn_decrypt = new JButton("Decrypt");
        btn_save = new JButton("Save File");
        btn_open = new JButton("Open File");
        buttonPanel.add(btn_encrypt);
        buttonPanel.add(btn_decrypt);
        buttonPanel.add(btn_save);
        buttonPanel.add(btn_open);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 5, 5, 5);
        formPanel.add(buttonPanel, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        lbl_status = new JLabel("Sẵn sàng.");
        mainPanel.add(lbl_status, BorderLayout.SOUTH);

        add(mainPanel);

        btn_genkey.addActionListener(e -> btn_genkeyActionPerformed());
        btn_gennonce.addActionListener(e -> btn_gennonceActionPerformed());
        btn_encrypt.addActionListener(e -> btn_encryptActionPerformed());
        btn_decrypt.addActionListener(e -> btn_decryptActionPerformed());
        btn_save.addActionListener(e -> btn_saveActionPerformed());
        btn_open.addActionListener(e -> btn_openActionPerformed());
    }

    private void btn_genkeyActionPerformed() {
        txt_key.setText(AESCTRCipher.newKey());
        lbl_status.setText("Đã tạo khóa ngẫu nhiên 256 bit.");
    }

    private void btn_gennonceActionPerformed() {
        txt_nonce.setText(AESCTRCipher.newNonce());
        lbl_status.setText("Đã tạo nonce ngẫu nhiên 96 bit. Mỗi lần mã hóa nên tạo nonce mới.");
    }

    private void btn_encryptActionPerformed() {
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String ciphertext = AESCTRCipher.encrypt(plaintext, txt_key.getText(), txt_nonce.getText());
            txt_ciphertext.setText(ciphertext);
            lbl_status.setText("<html>Đã mã hóa AES-CTR. " + HistoryDao.tryInsert("AES-CTR", "ENCRYPT", null,
                    plaintext.length(), ciphertext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Mã hóa thất bại:\n" + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_decryptActionPerformed() {
        String ciphertext = txt_ciphertext.getText();
        if (ciphertext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }
        try {
            String plaintext = AESCTRCipher.decrypt(ciphertext, txt_key.getText(), txt_nonce.getText());
            txt_plaintext.setText(plaintext);
            lbl_status.setText("<html>Đã giải mã AES-CTR. " + HistoryDao.tryInsert("AES-CTR", "DECRYPT", null,
                    ciphertext.length(), plaintext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai Key hoặc bản mã bị sửa.\n" +
                    ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed() {
        if (txt_ciphertext.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Chưa có bản mã để lưu.");
            return;
        }
        String content = AESCTRCipher.toFile(txt_nonce.getText(), txt_ciphertext.getText());
        String path = FileTextIO.saveString(this, content, "aes_ctr_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu nonce + bản mã (không lưu Key) vào: " + path);
        }
    }

    private void btn_openActionPerformed() {
        String content = FileTextIO.openString(this);
        if (content == null) {
            return;
        }
        try {
            String[] parts = AESCTRCipher.fromFile(content);
            txt_nonce.setText(parts[0]);
            txt_ciphertext.setText(parts[1]);
            lbl_status.setText("Đã mở tệp. Nhập đúng Key rồi bấm Decrypt.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Tệp không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }
}
