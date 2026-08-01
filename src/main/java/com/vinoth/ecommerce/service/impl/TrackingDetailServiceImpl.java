package com.vinoth.ecommerce.service.impl;

import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.entity.TrackingDetail;
import com.vinoth.ecommerce.exception.OrderNotFoundException;
import com.vinoth.ecommerce.exception.TrackingNotFoundException;
import com.vinoth.ecommerce.repository.OrderRepository;
import com.vinoth.ecommerce.repository.TrackingDetailRepository;
import com.vinoth.ecommerce.service.TrackingDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TrackingDetailServiceImpl implements TrackingDetailService {

    private final TrackingDetailRepository trackingDetailRepository;
    private final OrderRepository orderRepository;

    @Override
    public TrackingDetail addTrackingDetail(Long userId, Long orderId, TrackingDetail trackingDetail) {

        OrderDetails order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (!order.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Order does not belong to this user");
        }

        trackingDetail.setOrderDetails(order);

        return trackingDetailRepository.save(trackingDetail);
    }

    @Override
    public TrackingDetail addTrackingDetail(Long orderId, TrackingDetail trackingDetail) {

        OrderDetails order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        trackingDetail.setOrderDetails(order);

        return trackingDetailRepository.save(trackingDetail);
    }

    @Override
    public TrackingDetail getTrackingDetail(Long userId, Long orderId) {

        OrderDetails order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        if (!order.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Order does not belong to this user");
        }

        return trackingDetailRepository.findByOrderDetailsOrderNo(orderId)
              .orElseThrow(() -> new TrackingNotFoundException(orderId));
    }

    @Override
    public TrackingDetail updateTrackingDetail(Long userId, Long orderId, TrackingDetail updatedTrackingDetail) {

        TrackingDetail trackingDetail = getTrackingDetail(userId, orderId);

        trackingDetail.setStatus(updatedTrackingDetail.getStatus());

        return trackingDetailRepository.save(trackingDetail);
    }

    @Override
    public TrackingDetail updateTrackingDetail(Long orderId, TrackingDetail updatedTrackingDetail) {

        TrackingDetail trackingDetail = trackingDetailRepository.findByOrderDetailsOrderNo(orderId)
                .orElseThrow(() -> new TrackingNotFoundException(orderId));

        trackingDetail.setStatus(updatedTrackingDetail.getStatus());

        return trackingDetailRepository.save(trackingDetail);
    }

    @Override
    public void deleteTrackingDetail(Long userId, Long orderId) {

        TrackingDetail trackingDetail = getTrackingDetail(userId, orderId);

        OrderDetails order = trackingDetail.getOrderDetails();

        order.setTrackingDetail(null);
        orderRepository.save(order);

        trackingDetailRepository.delete(trackingDetail);
    }

    @Override
    public void deleteTrackingDetail(Long orderId) {

        TrackingDetail trackingDetail = trackingDetailRepository.findByOrderDetailsOrderNo(orderId)
                .orElseThrow(() -> new TrackingNotFoundException(orderId));

        OrderDetails order = trackingDetail.getOrderDetails();

        order.setTrackingDetail(null);
        orderRepository.save(order);

        trackingDetailRepository.delete(trackingDetail);
    }
}
