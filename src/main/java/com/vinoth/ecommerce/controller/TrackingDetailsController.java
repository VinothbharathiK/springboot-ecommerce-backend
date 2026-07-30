package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.entity.TrackingDetail;
import com.vinoth.ecommerce.service.TrackingDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tracking")
@RequiredArgsConstructor
public class TrackingDetailsController {

    private final TrackingDetailService trackingDetailService;

    @PostMapping
    public TrackingDetail addTrackingDetail(@RequestBody TrackingDetail trackingDetail) {
        return trackingDetailService.addTrackingDetail(trackingDetail);
    }

    @GetMapping("/{trackingId}")
    public TrackingDetail getTrackingDetailById(@PathVariable Long trackingId) {
        return trackingDetailService.getTrackingDetailById(trackingId);
    }

    @PutMapping("/{trackingId}")
    public TrackingDetail updateTrackingDetail(@PathVariable Long trackingId,
                                               @RequestBody TrackingDetail trackingDetail) {
        return trackingDetailService.updateTrackingDetail(trackingId, trackingDetail);
    }

    @DeleteMapping("/{trackingId}")
    public void deleteTrackingDetail(@PathVariable Long trackingId) {
        trackingDetailService.deleteTrackingDetail(trackingId);
    }
}