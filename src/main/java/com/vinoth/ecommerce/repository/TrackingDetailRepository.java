package com.vinoth.ecommerce.repository;

import com.vinoth.ecommerce.entity.OrderDetails;
import com.vinoth.ecommerce.entity.TrackingDetail;
import org.hibernate.internal.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrackingDetailRepository extends JpaRepository<TrackingDetail, Long> {

    Optional<TrackingDetail> findByOrderDetails(OrderDetails orderDetails);

    List<TrackingDetail> findByStatus(String status);
}
