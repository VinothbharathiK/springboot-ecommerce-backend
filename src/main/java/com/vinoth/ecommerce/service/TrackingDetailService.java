package com.vinoth.ecommerce.service;

import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.entity.TrackingDetail;
import com.vinoth.ecommerce.repository.OrderRepository;
import com.vinoth.ecommerce.repository.TrackingDetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrackingDetailService {

    private final TrackingDetailRepository trackingDetailRepository;
    private final OrderRepository orderRepository;

    public TrackingDetail addTrackingDetail(TrackingDetail trackingDetail) {

        Long orderNo = trackingDetail.getOrderDetails().getOrderNo();

        OrderDetails order = orderRepository.findById(orderNo)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        trackingDetail.setOrderDetails(order);

        return trackingDetailRepository.save(trackingDetail);
    }

    public TrackingDetail getTrackingDetailById(Long trackingId) {
        return trackingDetailRepository.findById(trackingId)
                .orElseThrow(() -> new RuntimeException("Tracking detail not found"));
    }

    public TrackingDetail updateTrackingDetail(Long trackingId, TrackingDetail updatedTrackingDetail) {

        TrackingDetail trackingDetail = getTrackingDetailById(trackingId);

        trackingDetail.setStatus(updatedTrackingDetail.getStatus());

        return trackingDetailRepository.save(trackingDetail);
    }

    public void deleteTrackingDetail(Long trackingId) {

        if (!trackingDetailRepository.existsById(trackingId)) {
            throw new RuntimeException("Tracking detail not found");
        }

        trackingDetailRepository.deleteById(trackingId);
    }
}