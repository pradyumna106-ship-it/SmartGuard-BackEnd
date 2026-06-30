package com.home.security.alert.system.dto;

import java.util.ArrayList;
import java.util.List;

public class DeviceSettingsDTO {

    private String wifiSSID;
    private String wifiPassword;
    private List<String> deviceIds = new ArrayList<>();
    // getters and setters
	public DeviceSettingsDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DeviceSettingsDTO(String wifiSSID, String wifiPassword, List<String> deviceIds) {
		super();
		this.wifiSSID = wifiSSID;
		this.wifiPassword = wifiPassword;
		this.deviceIds = deviceIds;
	}
	public String getWifiSSID() {
		return wifiSSID;
	}
	public void setWifiSSID(String wifiSSID) {
		this.wifiSSID = wifiSSID;
	}
	public String getWifiPassword() {
		return wifiPassword;
	}
	public void setWifiPassword(String wifiPassword) {
		this.wifiPassword = wifiPassword;
	}
	public List<String> getDeviceIds() {
		return deviceIds;
	}
	public void setDeviceId(List<String> deviceIds) {
		this.deviceIds = deviceIds;
	}
	@Override
	public String toString() {
		return "DeviceSettingsDTO [wifiSSID=" + wifiSSID + ", wifiPassword=" + wifiPassword + ", deviceId=" + deviceIds
				+ "]";
	}
    
}
