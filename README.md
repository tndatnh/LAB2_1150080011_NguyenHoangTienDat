LAB 2 - MÃ HÓA ĐỐI XỨNG HIỆN ĐẠI
1. Thông tin sinh viên
Họ và tên: Nguyễn Hoàng Tiến Đạt
MSSV: 1150080011
Lớp: 11_ĐH_CNPM1
Video demo: https://www.youtube.com/@tienatnguyenhoang7765
2. Môi trường
Host: Windows 11 64-bit
Java Platform: OpenJDK 23 (hỗ trợ source/target 17), Apache NetBeans / IntelliJ IDEA, Maven 3.9+
Cơ sở dữ liệu: Microsoft SQL Server Express (Port 14333, chế độ SQL Server Authentication, tài khoản lab2_user)
Python: Python 3.11+, thư viện cryptography
Quản lý mã nguồn: Git & GitHub
3. Nội dung thực hành
Khởi tạo dự án Maven: Xây dựng dự án LAB2_MaHoaHienDai với các phụ thuộc mssql-jdbc và BouncyCastle bcprov-jdk18on.
Xây dựng lớp dùng chung: CipherUtil (chuyển đổi UTF-8, Base64, Hex, PBKDF2-HMAC-SHA256, sinh ngẫu nhiên an toàn) và FileTextIO (đọc/ghi file văn bản .txt).
Cấu hình CSDL SQL Server: Chạy script tạo CSDL LAB2_MaHoaHienDai, bảng dbo.app_users, dbo.crypto_history và cấp quyền cho user lab2_user.
Triển khai các thuật toán mã hóa (Java Swing):
Bài 2.1 DES: Chế độ CBC, đệm PKCS5Padding, IV 8 byte ngẫu nhiên gắn kèm đầu bản mã Base64.
Bài 2.2 TripleDES (3DES): Chế độ CBC, khóa 24 byte kiểm tra tính toàn vẹn độ dài khóa.
Bài 2.3 AES-GCM & Quản lý người dùng: Đăng ký / đăng nhập tài khoản bằng PBKDF2 (120.000 vòng) kết hợp salt ngẫu nhiên, cấp Ticket phiên, mã hóa AES-256 xác thực toàn vẹn bằng GCM Tag, ghi log thao tác vào SQL Server.
Bài 2.4 RC4: Mật mã dòng với thuật toán trộn KSA và sinh dòng khóa PRGA, xuất bản mã dạng HEX.
Bài 2.5 Twofish: Sử dụng BouncyCastle chế độ CBC, khóa tạo từ SHA-256(Key), quản lý và lưu trữ tệp kèm định dạng IV=....
Bài 2.6 (Nâng cao 01) AES-CTR: Biến AES thành mã dòng với Nonce 12 byte và bộ đếm 4 byte, mã hóa không cần đệm (độ dài bản mã = độ dài bản rõ).
frm_Menu: Xây dựng bảng điều khiển trung tâm liên kết mở tất cả các form thực hành.
Triển khai bài tập nâng cao 02 (Python): Viết chương trình aes_cbc_gui.py giao diện Tkinter thực hiện mã hóa AES-256-CBC với đệm PKCS7 và kiểm thử tự động --self-test.
4. Kiểm tra kết quả
2.1 DES: Mã hóa Xin chào Lab 2 - Mã hóa hiện đại! giải mã đúng nguyên bản; mỗi lần mã hóa sinh bản mã khác nhau nhờ IV ngẫu nhiên.
2.2 TripleDES: Hoạt động chính xác với khóa 24 ký tự; nhập sai 23 ký tự lập tức cảnh báo lỗi.
2.3 AES + SQL Server: Đăng ký tài khoản thành công lưu vào dbo.app_users (mật khẩu băm an toàn); đăng nhập thành công nhận Ticket 128-bit; ghi nhận lịch sử các thao tác ENCRYPT/DECRYPT vào bảng dbo.crypto_history.
2.4 RC4: Chuỗi Plaintext với khóa Key tạo ra bản mã HEX chuẩn BBF316E8D940AF0AD3.
2.5 Twofish: Mã hóa và giải mã chính xác; lưu file và mở lại khôi phục thành công giá trị IV.
2.6 AES-CTR: Giải mã chuẩn xác, kiểm tra độ dài bản mã khớp hoàn toàn với độ dài bản rõ (không qua padding).
Python AES-CBC: Tự kiểm thử py aes_cbc_gui.py --self-test đạt SELF-TEST OK trên cả 4 ca thử nghiệm văn bản dài và rỗng.
5. Cấu trúc bài nộp
text
LAB2_1150080011_NguyenHoangTienDat/
├── LAB2_MaHoaHienDai/        # Toàn bộ mã nguồn Java NetBeans/Maven
│   ├── pom.xml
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
│       ├── frm_Menu.java
│       ├── frm_KetNoiSQL.java
│       ├── frm_LichSu.java
│       ├── frm_DES.java
│       ├── frm_TripleDES.java
│       ├── frm_AES.java
│       ├── frm_RC4.java
│       ├── frm_Twofish.java
│       └── frm_AES_CTR.java
├── LAB2_Python/
│   └── aes_cbc_gui.py        # Chương trình giao diện Tkinter AES-CBC
├── 01_Tao_CSDL.sql
├── 02_Tao_Tai_Khoan_SQL.sql
├── 03_Kiem_Tra_Du_Lieu.sql
├── screenshots/              # Thư mục ảnh chụp kết quả kiểm thử các form
├── .gitignore
└── README.md
