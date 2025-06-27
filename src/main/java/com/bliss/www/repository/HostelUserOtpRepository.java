package com.bliss.www.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bliss.www.model.HostelUserOtp;

public interface HostelUserOtpRepository extends JpaRepository<HostelUserOtp, Long> {

    Optional<HostelUserOtp> findByEmail(String email);

    Optional<HostelUserOtp> findByEmailAndCode(String email, String code);
}
