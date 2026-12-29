# DevMate Sample Task API

Repository mẫu Java Spring Boot dùng để kiểm thử chức năng import GitHub và phân tích source code của DevMate AI.

## Công nghệ
- Java 21
- Spring Boot 3.5.8
- Spring Web
- Spring Data JPA
- Bean Validation
- MySQL
- Gradle

## Chức năng
- Tạo công việc
- Xem danh sách công việc
- Xem chi tiết công việc
- Cập nhật công việc
- Xóa công việc
- Tìm kiếm theo từ khóa
- Lọc theo trạng thái

## Chạy dự án

1. Tạo database MySQL:

```sql
CREATE DATABASE sample_task_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. Thiết lập biến môi trường (hoặc sửa `application.properties`):

```text
DB_URL=jdbc:mysql://localhost:3306/sample_task_db
DB_USERNAME=root
DB_PASSWORD=your_password
```

3. Chạy ứng dụng:

```bash
./gradlew bootRun
```

Windows:

```powershell
.\gradlew.bat bootRun
```

Ứng dụng chạy tại `http://localhost:8080`.

## API

| Method | Endpoint | Mô tả |
|---|---|---|
| POST | `/api/tasks` | Tạo công việc |
| GET | `/api/tasks` | Danh sách công việc |
| GET | `/api/tasks/{id}` | Chi tiết công việc |
| PUT | `/api/tasks/{id}` | Cập nhật công việc |
| DELETE | `/api/tasks/{id}` | Xóa công việc |
| GET | `/api/tasks/search?keyword=...` | Tìm theo tiêu đề/mô tả |
| GET | `/api/tasks/status/{status}` | Lọc theo trạng thái |

### JSON tạo công việc

```json
{
  "title": "Review pull request",
  "description": "Review API changes",
  "status": "TODO",
  "priority": "HIGH"
}
```

Trạng thái hợp lệ: `TODO`, `IN_PROGRESS`, `DONE`.
Mức ưu tiên: `LOW`, `MEDIUM`, `HIGH`.

## Ghi chú cho bài kiểm thử DevMate
Repo có một số điểm chưa tốt được cố ý giữ lại để kiểm tra khả năng phát hiện bug, validation và security. Đây là mã nguồn demo, không dùng làm backend production.
"# test11111" 
