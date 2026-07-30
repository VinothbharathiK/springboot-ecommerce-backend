package com.vinoth.ecommerce.service;


import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.entity.TrackingDetail;
import com.vinoth.ecommerce.exception.OrderNotFoundException;
import com.vinoth.ecommerce.exception.TrackingNotFoundException;
import com.vinoth.ecommerce.repository.OrderRepository;
import com.vinoth.ecommerce.repository.TrackingDetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrackingDetailService {

    private final TrackingDetailRepository trackingDetailRepository;
    private final OrderRepository orderRepository;

    public TrackingDetail addTrackingDetail(Long userId, Long orderId, TrackingDetail trackingDetail) {

        OrderDetails order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (!order.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Order does not belong to this user");
        }

        trackingDetail.setOrderDetails(order);

        return trackingDetailRepository.save(trackingDetail);
    }

    public TrackingDetail getTrackingDetail(Long userId, Long orderId) {

        OrderDetails order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (!order.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Order does not belong to this user");
        }

        return trackingDetailRepository.findByOrderDetailsOrderNo(orderId)
              .orElseThrow(() -> new TrackingNotFoundException(orderId));
    }

    public TrackingDetail updateTrackingDetail(Long userId, Long orderId, TrackingDetail updatedTrackingDetail) {

        TrackingDetail trackingDetail = getTrackingDetail(userId, orderId);

        trackingDetail.setStatus(updatedTrackingDetail.getStatus());

        return trackingDetailRepository.save(trackingDetail);
    }

    public void deleteTrackingDetail(Long userId, Long orderId) {

        TrackingDetail trackingDetail = getTrackingDetail(userId, orderId);

        OrderDetails order = trackingDetail.getOrderDetails();

        order.setTrackingDetail(null);
        orderRepository.save(order);

        trackingDetailRepository.delete(trackingDetail);
    }
}