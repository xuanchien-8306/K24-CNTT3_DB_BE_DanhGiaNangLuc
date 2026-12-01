package vn.rikkei.cinemabox.booking;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.constraints.NotNull;

public class BookingRequest {
    private Long id;
    private String customerName;
    private String movieTitle;
    private String startTime;
    private Integer quantity;
    private Long totalAmount;
    private String status;
}
