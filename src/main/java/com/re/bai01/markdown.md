# Phần 1 — Phân tích logic

Code hiện tại lưu giỏ hàng bằng:

```java
request.setAttribute("myCart", cart);
```

`HttpServletRequest` chỉ tồn tại trong **một request duy nhất**.

---

## Luồng chạy của chương trình

### Bước 1: Người dùng thêm sản phẩm vào giỏ hàng

```text
POST /add-to-cart
```

Hệ thống thực hiện:

```java
List<String> cart = (List<String>) request.getAttribute("myCart");

if (cart == null) {
    cart = new ArrayList<>();
}

cart.add(productId);

request.setAttribute("myCart", cart);
```

Lúc này dữ liệu giỏ hàng chỉ được lưu tạm trong `request`.

---

### Bước 2: Chuyển hướng sang trang thanh toán

```java
return "redirect:/checkout";
```

Lệnh `redirect` khiến trình duyệt gửi một HTTP Request mới:

```text
GET /checkout
```

---

### Bước 3: Request mới không còn dữ liệu cũ

Trong API `/checkout`:

```java
List<String> cart = (List<String>) request.getAttribute("myCart");
```

Do đây là request mới nên:

```java
cart == null
```

Kết quả:

```text
Giỏ hàng trống
size = 0
```

---

## Nguyên nhân lỗi

Nguyên nhân chính là do sử dụng sai nơi lưu dữ liệu.

### `HttpServletRequest`

- Chỉ tồn tại trong **1 request**
- Khi request kết thúc thì dữ liệu bị xóa
- Không phù hợp để lưu giỏ hàng

### `redirect`

- Không phải lỗi
- Nhưng `redirect` tạo ra request mới
- Khiến dữ liệu trong request cũ biến mất

---

## Kết luận

Giỏ hàng bị “mất trí nhớ” vì dữ liệu được lưu trong `HttpServletRequest`, trong khi request chỉ sống trong một lần gọi API.

Để giỏ hàng tồn tại qua nhiều request, cần lưu dữ liệu bằng:

```java
HttpSession
```

vì `Session` có thể lưu dữ liệu xuyên suốt quá trình người dùng sử dụng website.