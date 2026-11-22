package com.saveup.api.wallet.repository;

import com.saveup.api.wallet.entity.Wallet;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {


    Optional<Wallet> findByIdAndUser_Email(Long id, String email);

    List<Wallet> findAllByUser_Email(String email);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
    SELECT w FROM Wallet w
    WHERE w.id = :walletId
      AND w.user.email = :email
""")
    Optional<Wallet> findByIdForUpdate(
            Long walletId,
            String email
    );
}
