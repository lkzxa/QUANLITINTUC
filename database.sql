-- =============================================
-- DATABASE: QLTinTuc - TRUYỀN THÔNG XYZ News
-- =============================================

CREATE DATABASE IF NOT EXISTS QLTinTuc CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE QLTinTuc;

-- Bảng loại tin
CREATE TABLE Categories (
    Id INT PRIMARY KEY AUTO_INCREMENT,
    Name VARCHAR(100) NOT NULL
);

-- Bảng người dùng (phóng viên & quản trị)
CREATE TABLE Users (
    Id INT PRIMARY KEY AUTO_INCREMENT,
    Password VARCHAR(255) NOT NULL,
    Fullname VARCHAR(100) NOT NULL,
    Birthday DATE,
    Gender BIT DEFAULT 1,        -- 1: Nam, 0: Nữ
    Mobile VARCHAR(20),
    Email VARCHAR(100) UNIQUE NOT NULL,
    Role BIT DEFAULT 0           -- 0: phóng viên, 1: quản trị
);

-- Bảng tin tức
CREATE TABLE News (
    Id INT PRIMARY KEY AUTO_INCREMENT,
    Title VARCHAR(500) NOT NULL,
    Content LONGTEXT,
    Image VARCHAR(500),
    PostedDate DATETIME DEFAULT CURRENT_TIMESTAMP,
    Author INT,
    ViewCount INT DEFAULT 0,
    CategoryId INT,
    Home BIT DEFAULT 0,          -- 1: hiển thị trang nhất
    FOREIGN KEY (Author) REFERENCES Users(Id) ON DELETE SET NULL,
    FOREIGN KEY (CategoryId) REFERENCES Categories(Id) ON DELETE SET NULL
);

-- Bảng nhận tin (Newsletter)
CREATE TABLE Newsletters (
    Email VARCHAR(100) PRIMARY KEY,
    Enabled BIT DEFAULT 1        -- 1: đang hoạt động, 0: đã hủy
);

-- =============================================
-- DỮ LIỆU MẪU
-- =============================================

INSERT INTO Categories (Name) VALUES
('Văn hóa'),
('Pháp luật'),
('Thể thao'),
('Kinh tế'),
('Công nghệ'),
('Giáo dục');

-- Mật khẩu: admin123 (MD5: 0192023a7bbd73250516f069df18b500)
-- Mật khẩu: reporter123 (MD5: 3fc0a7acf087f549ac2b266baf94b8b1)
INSERT INTO Users (Password, Fullname, Birthday, Gender, Mobile, Email, Role) VALUES
('0192023a7bbd73250516f069df18b500', 'Nguyễn Quản Trị', '1985-03-15', 1, '0901234567', 'admin@xyz.com', 1),
('3fc0a7acf087f549ac2b266baf94b8b1', 'Trần Văn Phóng', '1990-07-22', 1, '0912345678', 'phong@xyz.com', 0),
('3fc0a7acf087f549ac2b266baf94b8b1', 'Lê Thị Lan', '1992-11-08', 0, '0923456789', 'lan@xyz.com', 0);

INSERT INTO News (Title, Content, Image, PostedDate, Author, ViewCount, CategoryId, Home) VALUES
('Giải bóng đá vô địch quốc gia 2024 khai mạc', 'Hôm nay, giải bóng đá vô địch quốc gia 2024 chính thức khai mạc với sự tham gia của 14 câu lạc bộ hàng đầu Việt Nam. Đây là mùa giải hứa hẹn nhiều màn tranh tài hấp dẫn...', 'bongda.jpg', '2024-01-15 08:00:00', 2, 1250, 3, 1),
('Luật Đất đai 2024 có hiệu lực từ tháng 8', 'Luật Đất đai 2024 sẽ chính thức có hiệu lực từ ngày 1/8/2024, mang lại nhiều thay đổi quan trọng trong lĩnh vực quản lý và sử dụng đất đai tại Việt Nam...', 'luatdat.jpg', '2024-01-14 09:30:00', 2, 980, 2, 1),
('Lễ hội Tết Nguyên Đán 2024 tại Hà Nội', 'Thành phố Hà Nội tổ chức nhiều hoạt động văn hóa đặc sắc chào đón Tết Nguyên Đán Giáp Thìn 2024, với các triển lãm, biểu diễn nghệ thuật truyền thống...', 'tet2024.jpg', '2024-01-13 10:00:00', 3, 750, 1, 1),
('Kinh tế Việt Nam tăng trưởng 6.72% năm 2023', 'Tổng cục Thống kê vừa công bố GDP Việt Nam năm 2023 tăng trưởng 5.05%, thấp hơn mục tiêu đề ra nhưng vẫn là một trong những nền kinh tế tăng trưởng cao nhất khu vực...', 'kinhtevn.jpg', '2024-01-12 11:00:00', 2, 630, 4, 0),
('VinFast ra mắt mẫu xe điện mới tại CES 2024', 'VinFast tiếp tục gây ấn tượng tại triển lãm CES 2024 với việc ra mắt hai mẫu xe điện hoàn toàn mới, đánh dấu bước tiến quan trọng trong chiến lược toàn cầu hóa...', 'vinfast.jpg', '2024-01-11 14:00:00', 3, 890, 5, 1),
('Đại học Bách Khoa mở thêm ngành AI và Data Science', 'Năm học 2024-2025, Đại học Bách Khoa Hà Nội chính thức tuyển sinh các ngành mới về Trí tuệ nhân tạo và Khoa học dữ liệu, đáp ứng nhu cầu nguồn nhân lực công nghệ cao...', 'bachchoa.jpg', '2024-01-10 08:30:00', 3, 420, 6, 0),
('SEA Games 33: Việt Nam giành 5 HCV ngày đầu', 'Đoàn thể thao Việt Nam có khởi đầu ấn tượng tại SEA Games 33 với 5 huy chương vàng trong ngày thi đấu đầu tiên, đứng vị trí thứ 3 trên bảng tổng sắp...', 'seagames.jpg', '2024-01-09 16:00:00', 2, 1100, 3, 1),
('Nghị định mới về xử phạt vi phạm giao thông', 'Chính phủ vừa ban hành nghị định mới về xử phạt vi phạm hành chính trong lĩnh vực giao thông đường bộ, với nhiều mức phạt được điều chỉnh tăng so với trước...', 'giaothong.jpg', '2024-01-08 09:00:00', 2, 560, 2, 0);

INSERT INTO Newsletters (Email, Enabled) VALUES
('docgia1@gmail.com', 1),
('docgia2@gmail.com', 1),
('docgia3@gmail.com', 0),
('docgia4@gmail.com', 1);

-- =============================================
-- CÁC CÂU TRUY VẤN YÊU CẦU
-- =============================================

-- 1. Truy vấn lấy 5 bản tin có số lượt xem cao nhất
-- SELECT * FROM News ORDER BY ViewCount DESC LIMIT 5;

-- 2. Truy vấn lấy danh sách bản tin theo một loại tin cụ thể (truyền CategoryId)
-- SELECT n.*, c.Name as CategoryName FROM News n
-- JOIN Categories c ON n.CategoryId = c.Id
-- WHERE n.CategoryId = ? ORDER BY n.PostedDate DESC;

-- 3. Truy vấn danh sách người dùng có Role = false (phóng viên), sắp xếp theo Fullname
-- SELECT * FROM Users WHERE Role = 0 ORDER BY Fullname;
