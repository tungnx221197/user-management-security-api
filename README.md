# 🛡️ Secure User Management REST API (Spring Boot 3.x & Spring Security 6)

Dự án xây dựng hệ thống RESTful API quản lý người dùng tập trung, tích hợp cơ chế xác thực vô trạng thái (**Stateless Authentication**) bằng **JWT (JSON Web Token)** và phân quyền nghiêm ngặt (**Role-based Access Control**). Dự án sử dụng cấu trúc phân lớp chuẩn công nghiệp (Production-ready), tối ưu hóa hiệu năng chuyển đổi dữ liệu và xử lý lỗi tập trung.

## 🚀 Tính Năng Cốt Lõi
* **Authentication & Authorization**: Đăng ký, đăng nhập hệ thống cấp phát chuỗi mã hóa JWT (sử dụng thư viện `jjwt 0.12+` mới nhất).
* **Role-based Access Control (RBAC)**: Phân quyền endpoints linh hoạt dựa trên vai trò của người dùng (`ROLE_USER`, `ROLE_ADMIN`).
* **User Management (CRUD)**: Quản lý thông tin người dùng an toàn, không lộ thông tin nhạy cảm nhờ việc tách biệt dữ liệu qua tầng DTO (`UserDto`, `UserPublicDto`).
* **Data Validation**: Xác thực dữ liệu đầu vào nghiêm ngặt tại tầng Controller bằng Jakarta Validation (`@Email`, `@NotBlank`, `@Size`).
* **Global Exception Handling**: Hệ thống phản hồi lỗi đồng nhất cho toàn bộ ứng dụng, xử lý triệt để các lỗi Validation (400), lỗi xác thực (401 Unauthorized), lỗi phân quyền (403 Forbidden) và lỗi logic nghiệp vụ (404 Not Found).
* **Auditing**: Tự động ghi nhận thời gian tạo (`created_at`) và cập nhật (`updated_at`) dữ liệu thông qua JPA Lifecycle Callbacks (`@PrePersist`, `@PreUpdate`).

---

## 🏗️ Kiến Trúc Hệ Thống & Cấu Trúc Mã Nguồn

Dự án được tổ chức theo mô hình **Package-by-Layer** giúp tách biệt rõ ràng trách nhiệm của từng thành phần:

```text
com.example.api04
├── config                    # Cấu hình hệ thống (Spring Security 6, Password Encoder)
├── controller                # Tầng tiếp nhận Request và phản hồi HTTP Response (Auth, User)
├── dto                       # Data Transfer Object (Record types và Class mã hóa/lọc dữ liệu)
├── entity                    # Thực thể JPA đại diện cho cấu trúc bảng dưới cơ sở dữ liệu
├── exception                 # Xử lý lỗi tập trung (@RestControllerAdvice, Custom Exceptions)
├── jwt                       # Thành phần xử lý JWT (Filter lọc request, Token Provider)
├── mapper                    # Tự động map dữ liệu giữa Entity và DTO (sử dụng MapStruct)
├── repository                # Tầng giao tiếp với Cơ sở dữ liệu (Spring Data JPA)
├── security                  # Tầng bảo mật cốt lõi (CustomUserDetailsService nạp quyền từ DB)
└── service                   # Tầng chứa Logic nghiệp vụ (UserService và UserServiceImpl)