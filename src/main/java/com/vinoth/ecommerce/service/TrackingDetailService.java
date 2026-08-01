package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.TrackingDetail;

public interface TrackingDetailService {

    TrackingDetail addTrackingDetail(Long userId, Long orderId, TrackingDetail trackingDetail);

    TrackingDetail addTrackingDetail(Long orderId, TrackingDetail trackingDetail);

    TrackingDetail getTrackingDetail(Long userId, Long orderId);

    TrackingDetail updateTrackingDetail(Long userId, Long orderId, TrackingDetail updatedTrackingDetail);

    TrackingDetail updateTrackingDetail(Long orderId, TrackingDetail updatedTrackingDetail);

    void deleteTrackingDetail(Long userId, Long orderId);

    void deleteTrackingDetail(Long orderId);
}
