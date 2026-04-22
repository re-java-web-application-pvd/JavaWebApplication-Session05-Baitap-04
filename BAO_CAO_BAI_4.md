# Bài 4: Tối ưu cấu trúc giao diện với Layout Dialect

## So sánh hai cách tiếp cận

| Tiêu chí | Copy-paste Header/Footer | Dùng `layout:decorate` |
| --- | --- | --- |
| Tốc độ ban đầu | Nhanh với ít trang | Cần tạo layout và cấu hình |
| Trùng lặp code | Cao | Thấp |
| Bảo trì | Sửa nhiều file khi đổi header/footer | Sửa một file layout |
| Tính nhất quán UI | Dễ lệch giữa các trang | Đồng nhất hơn |
| Phù hợp dự án lớn | Kém | Tốt |
| Độ phức tạp | Dễ hiểu lúc đầu | Cần hiểu Layout Dialect |

## Triển khai

Layout chính:

```text
src/main/webapp/WEB-INF/templates/layout/main-layout.html
```

Trang con dùng:

```html
layout:decorate="~{layout/main-layout}"
```

Nội dung thay đổi đặt trong:

```html
<main layout:fragment="content">
```

Các đường dẫn minh họa:

```text
/bai4/dishes
/bai4/dishes/1
```

## Vì sao phải đăng ký LayoutDialect

`layout:decorate` và `layout:fragment` không thuộc Thymeleaf Standard Dialect mặc định. Chúng đến từ thư viện `thymeleaf-layout-dialect`, nên `SpringTemplateEngine` phải đăng ký:

```java
engine.addDialect(new LayoutDialect());
```

Nếu không đăng ký, template vẫn có thể được đọc nhưng các thuộc tính `layout:*` sẽ không được xử lý đúng.
