package com.payment_service.controller;


import com.payment_service.client.BookingClient;
import com.payment_service.dto.BookingConfirmation;
import com.payment_service.dto.ProductRequest;
import com.payment_service.dto.StripeResponse;
import com.payment_service.service.StripeService;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("product/v1")
public class ProductCheckoutController {
    @Autowired private StripeService stripeService;
    @Autowired private BookingClient bookingClient;

    @PostMapping("/checkout")
    public ResponseEntity<StripeResponse> checkOut(//@RequestBody ProductRequest productRequest
                                                  @RequestParam("bookingId") long bookingId
    )
    {
        BookingConfirmation bookingConfirmation = bookingClient.getBookiById( bookingId);
        ProductRequest productRequest=new ProductRequest();
       productRequest.setName(bookingConfirmation.getClinicName());
       productRequest.setAmount(bookingConfirmation.getAmount());
       productRequest.setQuantity(1L);
       productRequest.setCurrency("USD");
       productRequest.setBookingID(bookingId);
       StripeResponse stripeResponse=stripeService.checkoutProducts(productRequest);
       return new ResponseEntity<>(stripeResponse, HttpStatusCode.valueOf(200));
    }

    @Value("${stripe.secretKey}")
    private String secretKey;
    @GetMapping("/succes")
    public ResponseEntity<String> handleSuccess(@RequestParam("session_id") String session_id,
                                                    @RequestParam("bookingID") long bookingID)
    {
        https://github.com/sth04/DoctorAppointment.git
        Stripe.apiKey = secretKey;
        try {
            Session session=Session.retrieve(session_id);
            String paymentStatus = session.getPaymentStatus();
            if ("paid".equalsIgnoreCase(paymentStatus))
            {
                //Update Booking Details
                System.out.println("✅ Payment successful: true");
                String paymentUpdate = bookingClient.getPaymentUpdate(bookingID);
                return ResponseEntity.ok(paymentUpdate);
            }
            else
            {
                System.out.println("❌ Payment not completed: false");
                return ResponseEntity.status(400).body("Payment not completed");
            }
        } catch (StripeException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Stripe error occurred");
        }
    }

    @GetMapping("/cancel")
    public ResponseEntity<String> handleCancel() {
        System.out.println("❌ Payment cancelled: false");
        return ResponseEntity.ok("Payment cancelled");
    }
}
