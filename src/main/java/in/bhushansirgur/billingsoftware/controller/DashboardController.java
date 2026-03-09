package in.bhushansirgur.billingsoftware.controller;

import in.bhushansirgur.billingsoftware.io.DashboardResponse;
import in.bhushansirgur.billingsoftware.io.OrderResponse;
import in.bhushansirgur.billingsoftware.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final OrderService orderService;

    //--  /dashboard?pageNUmber=0&pageSize=10
    @GetMapping
    public DashboardResponse getDashboardData(@RequestParam(value = "pageNumber") int pageNumber,
                                              @RequestParam(value = "pageSize") int pageSize){
        LocalDate today = LocalDate.now();
        Double todaySale = orderService.sumSalesByDate(today);
        Long todayOrderCount = orderService.countByOrderDate(today);
        Pageable pageable = PageRequest.of(pageNumber,pageSize);
        List<OrderResponse> recentOrders = orderService.findRecentOrders(pageable);
        return new DashboardResponse(
                todaySale != null ? todaySale : 0.0,
                todayOrderCount != null ? todayOrderCount : 0,
                recentOrders
        );
    }


}
