package com.home.security.alert.system.dto;


public class DeviceDTO {
	private String id;
	private String name;
	private String location;
	private String ip;
	private String status;
	private String userId;
	private Long wifiConfigId;
	public DeviceDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DeviceDTO(String id, String name, String location, String ip, String status, String userId, Long wifiConfigId) {
		super();
		this.id = id;
		this.name = name;
		this.location = location;
		this.ip = ip;
		this.status = status;
		this.userId = userId;
		this.wifiConfigId = wifiConfigId;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	
	public Long getWifiConfigId() {
		return wifiConfigId;
	}
	public void setWifiConfigId(Long wifiConfigId) {
		this.wifiConfigId = wifiConfigId;
	}
	@Override
	public String toString() {
		return "DeviceDTO [id=" + id + ", name=" + name + ", location=" + location + ", ip=" + ip + ", status=" + status
				+ ", userId=" + userId + "]";
	}

	
	
}
