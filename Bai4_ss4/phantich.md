# Phân tích lỗi trong khai báo API của Junior dev

Khai báo của Junior dev:

```java
@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... }
```

## Lỗi 1: Dùng sai HTTP method

Theo quy tắc nghiệp vụ, API cập nhật toàn bộ thông tin sản phẩm theo ID phải là:

```http
PUT /api/v1/products/{productId}
```

Nhưng Junior dev lại dùng:

```java
@PostMapping(...)
```

`POST` thường dùng để tạo mới tài nguyên, còn `PUT` dùng để cập nhật toàn bộ tài nguyên đã tồn tại theo ID. Vì đây là chức năng `updateProduct`, khai báo đúng nên là:

```java
@PutMapping("/api/v1/products/{productId}")
```

hoặc nếu controller đã có `@RequestMapping("/api/v1")` ở cấp class thì dùng:

```java
@PutMapping("/products/{productId}")
```

## Lỗi 2: Thiếu prefix `/api/v1` trong endpoint

Quy tắc nghiệp vụ yêu cầu endpoint là:

```http
/api/v1/products/{productId}
```

Nhưng Junior dev khai báo:

```java
@PostMapping("/products/{productId}")
```

Nếu class controller không có sẵn:

```java
@RequestMapping("/api/v1")
```

thì endpoint này bị thiếu phần version API `/api/v1`, dẫn đến không đúng đặc tả bài toán.

## Lỗi 3: Chưa thể hiện xử lý trường hợp `productId` không tồn tại

Quy tắc nghiệp vụ yêu cầu: nếu `productId` không tồn tại khi `PUT` hoặc `DELETE` thì phải trả về thông báo lỗi phù hợp.

Khai báo hiện tại trả thẳng về:

```java
public Product updateProduct(...)
```

Cách khai báo này không thể hiện rõ việc trả lỗi khi không tìm thấy sản phẩm. Trong thực tế nên dùng `ResponseEntity` để trả status code và message phù hợp, ví dụ:

```java
public ResponseEntity<?> updateProduct(...)
```

Khi không tìm thấy sản phẩm, có thể trả về `404 Not Found` kèm thông báo như:

```json
{
  "message": "Product not found"
}
```

## Kết luận

Có ít nhất 2 lỗi chính trong khai báo của Junior dev:

1. Dùng `@PostMapping` thay vì `@PutMapping` cho chức năng cập nhật toàn bộ sản phẩm.
2. Endpoint có thể bị thiếu prefix `/api/v1`, không đúng với đặc tả `/api/v1/products/{productId}`.

Ngoài ra, method cũng nên được thiết kế để xử lý trường hợp `productId` không tồn tại và trả về thông báo lỗi phù hợp thay vì chỉ trả về `Product`.
