package org.example.session15_bai2.repo;

import jakarta.persistence.criteria.Order;
import org.springframework.data.repository.config.*
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    /*
        Hủy đơn hàng khẩn cấp:
        - Chuyển status thành CANCELLED
        - Không cho hủy đơn đã DELIVERED
        - Trả về số dòng bị ảnh hưởng
    */
    @Transactional
    @Modifying
    @Modifying
    @Query("UPDATE Order o SET o.status = 'CANCELLED' WHERE o.id = :orderId AND o.status <> 'DELIVERED'")
    int cancelFraudulentOrder(@Param("orderId") Long orderId);
}