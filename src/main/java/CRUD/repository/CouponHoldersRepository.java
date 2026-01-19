package CRUD.repository;

import CRUD.entity.CouponHolders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CouponHoldersRepository extends JpaRepository<CouponHolders, Long> {
}