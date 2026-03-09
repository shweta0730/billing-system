package in.bhushansirgur.billingsoftware.service;

import com.razorpay.RazorpayException;
import in.bhushansirgur.billingsoftware.io.RazorpayOrderResponse;

public interface RazorpayService {

    RazorpayOrderResponse createdOrder(Double amount, String currency) throws RazorpayException;
}
