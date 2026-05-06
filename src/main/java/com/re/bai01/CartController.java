package com.re.bai01;

@Controller
public class CartController {

    // API 1: Khách hàng bấm nút Thêm vào giỏ
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId,
                            HttpSession session) {

        // Lấy giỏ hàng từ session
        List<String> cart = (List<String>) session.getAttribute("myCart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        cart.add(productId);

        // Lưu giỏ hàng lại vào session
        session.setAttribute("myCart", cart);

        // Chuyển hướng sang trang thanh toán
        return "redirect:/checkout";
    }

    // API 2: Hiển thị trang thanh toán
    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {

        List<String> cart = (List<String>) session.getAttribute("myCart");

        if (cart == null || cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm.");
        }

        return "checkout-page";
    }

    // API 3: Thanh toán xong thì xóa giỏ hàng
    @PostMapping("/checkout")
    public String checkout(HttpSession session) {

        session.removeAttribute("myCart");

        return "redirect:/checkout";
    }
}