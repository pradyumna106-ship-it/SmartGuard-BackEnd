package com.home.security.alert.system.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.home.security.alert.system.enums.DeviceStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="devices")
public class Device {

	@Id
    @Column(name = "id", length = 50, nullable = false)
    private String id;
    
    @Column(name = "name", length = 100)
    private String name;
    
    @Column(name = "location", length = 100)
    private String location;
    
    @Column(name = "ip", length = 50)
    private String ip;
    
    @Enumerated(EnumType.STRING)
    private DeviceStatus status; // online/offline
    @ManyToOne
    private Account account;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wifi_id")
    @JsonIgnore
    @JsonManagedReference
    private WifiConfig wifiConfig;
	public Device() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Device(String id, String name, String location, String ip, DeviceStatus status, Account account) {
		super();
		this.id = id;
		this.name = name;
		this.location = location;
		this.ip = ip;
		this.status = status;
		this.account = account;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getIp() {
		return ip;
	}
	public void setIp(String ip) {
		this.ip = ip;
	}
	public DeviceStatus getStatus() {
		return status;
	}
	public void setStatus(DeviceStatus status) {
		this.status = status;
	}
	public Account getAccount() {
		return account;
	}
	public void setAccount(Account account) {
		this.account = account;
	}
	
	public WifiConfig getWifConfig() {
		return wifiConfig;
	}
	public void setWifConfig(WifiConfig wifConfig) {
		this.wifiConfig = wifConfig;
	}
	@Override
	public String toString() {
		return "Device [id=" + id + ", name=" + name + ", location=" + location + ", ip=" + ip + ", status=" + status
				+ ", account=" + account + "]";
	}
    
    
    
    
}
