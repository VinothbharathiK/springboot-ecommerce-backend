

package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.dto.DtoMapper;
import com.vinoth.ecommerce.dto.TrackingDetailDto;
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
    public TrackingDetailDto addTrackingDetail(@PathVariable Long userId,
                                               @PathVariable Long orderId,
                                               @RequestBody TrackingDetail trackingDetail) {
        return DtoMapper.toTrackingDetailDto(trackingDetailService.addTrackingDetail(userId, orderId, trackingDetail));
    }

    @GetMapping
    public TrackingDetailDto getTrackingDetail(@PathVariable Long userId,
                                               @PathVariable Long orderId) {
        return DtoMapper.toTrackingDetailDto(trackingDetailService.getTrackingDetail(userId, orderId));
    }

    @PutMapping
    public TrackingDetailDto updateTrackingDetail(@PathVariable Long userId,
                                                  @PathVariable Long orderId,
                                                  @RequestBody TrackingDetail trackingDetail) {
        return DtoMapper.toTrackingDetailDto(trackingDetailService.updateTrackingDetail(userId, orderId, trackingDetail));
    }

    @DeleteMapping
    public String deleteTrackingDetail(@PathVariable Long userId,
                                     @PathVariable Long orderId) {
        trackingDetailService.deleteTrackingDetail(userId, orderId);

        return "No tracking details found for this order";
    }
}
