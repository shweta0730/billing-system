package in.bhushansirgur.billingsoftware.controller;

import com.razorpay.RazorpayException;
import in.bhushansirgur.billingsoftware.io.PaymentRequest;
import in.bhushansirgur.billingsoftware.io.RazorpayOrderResponse;
import in.bhushansirgur.billingsoftware.service.OrderService;
import in.bhushansirgur.billingsoftware.service.RazorpayService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final RazorpayService razorpayService;
    private final OrderService orderService;

    @PostMapping("/create-order")
    @ResponseStatus(HttpStatus.CREATED)
    public RazorpayOrderResponse createRazorpayOrder(@RequestBody PaymentRequest request) throws RazorpayException {
        return razorpayService.createdOrder(request.getAmount(), request.getCurrency());
    }
//    9:08:29 - 9:20
}
