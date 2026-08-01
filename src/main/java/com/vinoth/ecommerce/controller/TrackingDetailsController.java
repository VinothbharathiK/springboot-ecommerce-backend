

package com.vinoth.ecommerce.controller;

import com.vinoth.ecommerce.dto.DtoMapper;
import com.vinoth.ecommerce.dto.TrackingDetailDto;
import com.vinoth.ecommerce.service.TrackingDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/{userId}/orders/{orderId}/tracking")
@RequiredArgsConstructor
public class TrackingDetailsController {

    private final TrackingDetailService trackingDetailService;

    @GetMapping
    public TrackingDetailDto getTrackingDetail(@PathVariable Long userId,
                                               @PathVariable Long orderId) {
        return DtoMapper.toTrackingDetailDto(trackingDetailService.getTrackingDetail(userId, orderId));
    }
}
