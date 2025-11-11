package com.digiskill.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.digiskill.entity.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, String> {}
