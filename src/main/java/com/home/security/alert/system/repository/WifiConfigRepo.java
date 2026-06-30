package com.home.security.alert.system.repository;



import org.springframework.data.jpa.repository.JpaRepository;


import com.home.security.alert.system.entity.WifiConfig;

public interface WifiConfigRepo extends JpaRepository<WifiConfig, Long> {

}
