# BÁO CÁO BÀI TẬP THỰC HÀNH - LAB 2
## HỌC PHẦN: AN TOÀN VÀ BẢO MẬT THÔNG TIN
### CHỦ ĐỀ: MÃ HÓA ĐỐI XỨNG HIỆN ĐẠI

---

### THÔNG TIN SINH VIÊN
- **Họ và tên:** [Điền Họ và Tên của bạn]
- **MSSV:** [Điền MSSV của bạn]
- **Lớp:** [Điền Lớp của bạn]
- **Nhóm thực hành:** [Điền Nhóm]
- **Ngày thực hiện:** [Điền Ngày]

---

### 1. TỔNG QUAN NỘI DUNG THỰC HIỆN
Bài thực hành triển khai các thuật toán mã hóa đối xứng hiện đại gồm:
1. **Bài 2.1: Mật mã khối DES** (Chế độ CBC, đệm PKCS5Padding, sinh IV ngẫu nhiên).
2. **Bài 2.2: Mật mã TripleDES (3DES)** (Chế độ CBC, khóa 24 byte).
3. **Bài 2.3: Mật mã AES-256 (GCM)** (Kết hợp đăng ký / đăng nhập tài khoản băm mật khẩu PBKDF2-HMAC-SHA256, xác thực phiên bằng Ticket, kết nối và lưu lịch sử vào Microsoft SQL Server).
4. **Bài 2.4: Mật mã dòng RC4** (Thuật toán KSA & PRGA, bản mã xuất dạng HEX).
5. **Bài 2.5: Mật mã Twofish** (Sử dụng thư viện BouncyCastle, chế độ CBC, lưu và khôi phục file kèm IV).
6. **Bài 2.6 (Nâng cao 01): AES-256 chế độ CTR** (Biến AES thành mã dòng, không đệm, quản lý Nonce).
7. **Bài 2.6 (Nâng cao 02 - Python): AES-256-CBC bằng Python** (Giao diện Tkinter, sử dụng thư viện `cryptography`, có hàm tự kiểm thử `--self-test`).

---

### 2. CẤU TRÚC THƯ MỤC
```text
LAB2_MSSV_HoTen/
├── LAB2_MaHoaHienDai/        # Mã nguồn Java (Maven Project)
│   ├── pom.xml               # Khai báo mssql-jdbc & BouncyCastle
│   └── src/main/java/week_02/
│       ├── CipherUtil.java
│       ├── FileTextIO.java
│       ├── DbConfig.java
│       ├── HistoryDao.java
│       ├── UserDao.java
│       ├── DESCipher.java
│       ├── TripleDESCipher.java
│       ├── AESCipher.java
│       ├── RC4Cipher.java
│       ├── TwofishCipher.java
│       ├── AESCTRCipher.java
│       ├── frm_Menu.java      # Cửa sổ chính
│       ├── frm_KetNoiSQL.java
│       ├── frm_LichSu.java
│       ├── frm_DES.java
│       ├── frm_TripleDES.java
│       ├── frm_AES.java
│       ├── frm_RC4.java
│       ├── frm_Twofish.java
│       └── frm_AES_CTR.java
├── LAB2_Python/              # Bài tập nâng cao Python
│   └── aes_cbc_gui.py        # Ứng dụng Tkinter AES-CBC
├── 01_Tao_CSDL.sql           # Script khởi tạo Database SQL Server
├── 02_Tao_Tai_Khoan_SQL.sql  # Script tạo tài khoản và phân quyền SQL
├── 03_Kiem_Tra_Du_Lieu.sql   # Script kiểm tra lịch sử bảng crypto_history
├── screenshots/              # Thư mục chứa ảnh chụp kết quả kiểm thử
├── .gitignore
└── README.md
```

---

### 3. HƯỚNG DẪN CÀI ĐẶT VÀ CHẠY CHƯƠNG TRÌNH

#### 3.1. Thiết lập Cơ sở dữ liệu SQL Server
1. Mở SQL Server Management Studio (SSMS).
2. Chạy lần lượt 2 script:
   - `01_Tao_CSDL.sql` (Tạo Database `LAB2_MaHoaHienDai` và các bảng).
   - `02_Tao_Tai_Khoan_SQL.sql` (Tạo tài khoản `lab2_user`, phân quyền).

#### 3.2. Chạy ứng dụng Java
- **Cách 1: Chạy bằng NetBeans**
  1. Mở NetBeans -> **File** -> **Open Project...** -> chọn thư mục `LAB2_MaHoaHienDai`.
  2. Bấm phím **F6** (hoặc Run Project) để khởi chạy form menu chính `frm_Menu`.
- **Cách 2: Chạy bằng dòng lệnh (Maven)**
  ```bash
  cd LAB2_MaHoaHienDai
  mvn clean compile exec:java
  ```

#### 3.3. Chạy ứng dụng Python
1. Cài đặt thư viện yêu cầu:
   ```bash
   py -m pip install cryptography
   ```
2. Chạy kiểm thử tự động:
   ```bash
   py LAB2_Python/aes_cbc_gui.py --self-test
   ```
3. Mở giao diện:
   ```bash
   py LAB2_Python/aes_cbc_gui.py
   ```

---

### 4. HÌNH ẢNH MINH CHỨNG KẾT QUẢ KIỂM THỬ
*(Chèn các ảnh chụp màn hình chạy từng bài vào thư mục `screenshots/`)*
- `screenshots/menu_chinh.png`: Màn hình Menu chính frm_Menu.
- `screenshots/des_test.png`: Kiểm thử mã hóa / giải mã DES.
- `screenshots/tripledes_test.png`: Kiểm thử TripleDES.
- `screenshots/aes_login_test.png`: Đăng ký, đăng nhập và mã hóa AES-GCM.
- `screenshots/rc4_test.png`: Bản mã HEX của RC4.
- `screenshots/twofish_test.png`: Sinh IV, mã hóa và lưu/mở file Twofish.
- `screenshots/aes_ctr_test.png`: AES chế độ CTR.
- `screenshots/python_aes_cbc.png`: Chạy giao diện Python và kết quả `--self-test`.
- `screenshots/sql_history.png`: Xem bảng lịch sử trên form frm_LichSu và truy vấn SSMS.
