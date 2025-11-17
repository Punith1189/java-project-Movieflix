package com.movieflix.Controller;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.movieflix.Entity.User;
import com.movieflix.Service.UserService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;

import jakarta.servlet.http.HttpSession;

@Controller
public class PaymentController {

    @Autowired
    UserService service;

    private static final String RAZORPAY_KEY_ID = "rzp_test_A9p6rhUUEHx94W";
    private static final String RAZORPAY_SECRET = "ujE59291HJ9ZYb0RjeONCJoD";

    @PostMapping("/createOrder")
    @ResponseBody
    public String createOrder() {
        try {
            RazorpayClient razorpay = new RazorpayClient(RAZORPAY_KEY_ID, RAZORPAY_SECRET);

            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", 10000); // 100 INR
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", "receipt#1");

            Order order = razorpay.orders.create(orderRequest);
            return order.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\":\"" + e.getMessage() + "\"}";
        }
    }

    @PostMapping("/verify")
    @ResponseBody
    public boolean verifyPayment(@RequestParam String orderId,
                                 @RequestParam String paymentId,
                                 @RequestParam String signature) {
        try {
            String data = orderId + "|" + paymentId;
            return Utils.verifySignature(data, signature, RAZORPAY_SECRET);
        } catch (RazorpayException e) {
            e.printStackTrace();
            return false;
        }
    }

    @GetMapping("/payment-success")
    public String paymentSuccess(HttpSession session) {
        String email = (String) session.getAttribute("email");
        if (email != null) {
            User user = service.getUser(email);
            if (user != null) {
                user.setPremium(true);
                service.updateUser(user);
            }
        }
        return "login"; // or redirect to dashboard
    }

    @GetMapping("/payment-failure")
    public String paymentFailure() {
        return "login";
    }
}
