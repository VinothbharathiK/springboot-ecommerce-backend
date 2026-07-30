

package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.entity.TrackingDetail;
import com.vinoth.ecommerce.service.TrackingDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/{userId}/orders/{orderId}/tracking")
@RequiredArgsConstructor
public class TrackingDetailsController {

    private final TrackingDetailService trackingDetailService;

    @PostMapping
    public TrackingDetail addTrackingDetail(@PathVariable Long userId,
                                            @PathVariable Long orderId,
                                            @RequestBody TrackingDetail trackingDetail) {
        return trackingDetailService.addTrackingDetail(userId, orderId, trackingDetail);
    }

    @GetMapping
    public TrackingDetail getTrackingDetail(@PathVariable Long userId,
                                            @PathVariable Long orderId) {
        return trackingDetailService.getTrackingDetail(userId, orderId);
    }

    @PutMapping
    public TrackingDetail updateTrackingDetail(@PathVariable Long userId,
                                               @PathVariable Long orderId,
                                               @RequestBody TrackingDetail trackingDetail) {
        return trackingDetailService.updateTrackingDetail(userId, orderId, trackingDetail);
    }

    @DeleteMapping
    public String deleteTrackingDetail(@PathVariable Long userId,
                                     @PathVariable Long orderId) {
        trackingDetailService.deleteTrackingDetail(userId, orderId);

        return "No tracking details found for this order";
    }
}