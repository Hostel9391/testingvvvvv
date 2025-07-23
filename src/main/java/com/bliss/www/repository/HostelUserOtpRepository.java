package com.bliss.www.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bliss.www.model.HostelUserOtp;

@Repository
public interface HostelUserOtpRepository extends JpaRepository<HostelUserOtp, Long> {
    Optional<HostelUserOtp> findByEmail(String email);
    Optional<HostelUserOtp> findByEmailAndCode(String email, String code);
}
