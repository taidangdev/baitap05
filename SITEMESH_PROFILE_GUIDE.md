# 🎨 SiteMesh + Profile Feature Guide

## 📋 Tổng quan

Dự án đã được cập nhật với:
- **SiteMesh 3** cho template layout
- **Bootstrap 5** cho UI/UX
- **Profile management** với upload ảnh
- **JPA** cho database operations

## 🚀 Tính năng mới

### 1. SiteMesh Layout
- **Template Bootstrap** với navbar responsive
- **Navigation menu** với dropdown user
- **Footer** chung cho tất cả trang
- **Auto-decoration** cho các trang

### 2. Profile Management
- **Cập nhật thông tin**: Full name, Phone
- **Upload avatar**: Hỗ trợ JPG, PNG, GIF
- **Validation**: File size, file type
- **Real-time update**: Session được cập nhật ngay

### 3. Database Schema
```sql
-- Các cột mới trong bảng User
ALTER TABLE [User] ADD fullName NVARCHAR(100);
ALTER TABLE [User] ADD phone NVARCHAR(20);
ALTER TABLE [User] ADD avatar NVARCHAR(255);
```

## 🛠️ Cấu hình

### SiteMesh Configuration
- **sitemesh3.xml**: Cấu hình decorator mapping
- **default.jsp**: Template layout với Bootstrap
- **web.xml**: SiteMesh filter configuration

### File Upload
- **Upload directory**: `src/main/webapp/images/avatars/`
- **Max file size**: 10MB
- **Supported formats**: JPG, PNG, GIF
- **Unique naming**: UUID để tránh conflict

## 📁 Cấu trúc file mới

```
src/main/webapp/
├── WEB-INF/
│   ├── decorators/
│   │   └── default.jsp          # SiteMesh template
│   └── sitemesh3.xml            # SiteMesh config
├── images/
│   └── avatars/                 # Avatar uploads
└── Views/
    ├── profile.jsp              # Profile page
    └── home.jsp                 # Updated home page
```

## 🎯 Cách sử dụng

### 1. Deploy ứng dụng
```bash
mvn clean package
# Deploy target/trangdangnhap-1.0-SNAPSHOT.war lên Tomcat
```

### 2. Truy cập ứng dụng
- **URL**: `http://localhost:8080/trangdangnhap`
- **Login**: Sử dụng tài khoản hiện có
- **Profile**: Click vào avatar/username trên navbar

### 3. Cập nhật Profile
1. Click vào **Profile** trong dropdown menu
2. Điền thông tin: **Họ tên**, **Số điện thoại**
3. Chọn **ảnh đại diện** (tùy chọn)
4. Click **Cập nhật Profile**

## 🔧 API Endpoints

| Method | Endpoint | Mô tả |
|--------|----------|-------|
| `GET` | `/profile` | Hiển thị trang profile |
| `POST` | `/profile` | Cập nhật thông tin profile |
| `GET` | `/home` | Trang chủ với SiteMesh |
| `GET` | `/admin/category/list` | Quản lý category |

## 🎨 UI/UX Features

### Bootstrap Components
- **Navbar**: Responsive với dropdown
- **Cards**: Modern card design
- **Forms**: Bootstrap form styling
- **Alerts**: Success/error messages
- **Buttons**: Gradient styling

### Responsive Design
- **Mobile-first**: Tối ưu cho mobile
- **Tablet**: Layout thích ứng
- **Desktop**: Full features

## 🔒 Security Features

### File Upload Security
- **File type validation**: Chỉ cho phép ảnh
- **File size limit**: Tối đa 10MB
- **Unique naming**: UUID để tránh conflict
- **Path traversal protection**: Secure file paths

### Session Management
- **Auto-update session**: Sau khi cập nhật profile
- **Login required**: Tất cả profile operations
- **CSRF protection**: Form validation

## 🐛 Troubleshooting

### Common Issues

1. **SiteMesh không hoạt động**
   - Kiểm tra `web.xml` có SiteMesh filter
   - Kiểm tra `sitemesh3.xml` có đúng path
   - Kiểm tra decorator file tồn tại

2. **Upload ảnh thất bại**
   - Kiểm tra thư mục `images/avatars/` có quyền write
   - Kiểm tra file size < 10MB
   - Kiểm tra file format (JPG, PNG, GIF)

3. **Database errors**
   - Kiểm tra các cột mới đã được tạo
   - Kiểm tra JPA configuration
   - Kiểm tra database connection

### Debug Mode
```properties
# Trong persistence.xml
<property name="hibernate.show_sql" value="true"/>
<property name="hibernate.format_sql" value="true"/>
```

## 📈 Performance Tips

1. **Image Optimization**
   - Resize ảnh trước khi upload
   - Sử dụng WebP format nếu có thể
   - Implement image caching

2. **Database Optimization**
   - Index trên các cột thường query
   - Connection pooling
   - Lazy loading cho relationships

3. **Frontend Optimization**
   - Minify CSS/JS
   - CDN cho Bootstrap
   - Image lazy loading

## 🔄 Next Steps

### Potential Enhancements
1. **Image cropping**: Cho phép crop ảnh trước upload
2. **Multiple avatars**: Hỗ trợ nhiều ảnh đại diện
3. **Profile validation**: Email verification
4. **Social login**: Google, Facebook integration
5. **Dark mode**: Theme switching

### Code Improvements
1. **Service layer**: Tách business logic
2. **Exception handling**: Global exception handler
3. **Logging**: Structured logging
4. **Testing**: Unit tests cho services
5. **Documentation**: API documentation

---

## 🎉 Kết luận

Dự án đã được nâng cấp thành công với:
- ✅ SiteMesh 3 + Bootstrap 5
- ✅ Profile management với upload ảnh
- ✅ JPA integration
- ✅ Responsive design
- ✅ Security features

Hệ thống giờ đây có giao diện hiện đại, dễ sử dụng và bảo mật cao! 🚀
