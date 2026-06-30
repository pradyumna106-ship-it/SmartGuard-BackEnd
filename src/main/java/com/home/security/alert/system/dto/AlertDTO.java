package com.home.security.alert.system.dto;

public class AlertDTO {

    private String severity;
    private String message;
    private String deviceId;
    private String location;
    private int rssi;
    private String timestamp;
    private boolean acknowledged;
    private String userId;

    public AlertDTO() {
    }

	public AlertDTO(String severity, String message, String deviceId, String location, int rssi, String timestamp,
			boolean acknowledged, String userId) {
		super();
		this.severity = severity;
		this.message = message;
		this.deviceId = deviceId;
		this.location = location;
		this.rssi = rssi;
		this.timestamp = timestamp;
		this.acknowledged = acknowledged;
		this.userId = userId;
	}

	public String getSeverity() {
		return severity;
	}

	public void setSeverity(String severity) {
		this.severity = severity;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getDeviceId() {
		return deviceId;
	}

	public void setDeviceId(String deviceId) {
		this.deviceId = deviceId;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getRssi() {
		return rssi;
	}

	public void setRssi(int rssi) {
		this.rssi = rssi;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	public boolean isAcknowledged() {
		return acknowledged;
	}

	public void setAcknowledged(boolean acknowledged) {
		this.acknowledged = acknowledged;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	@Override
	public String toString() {
		return "AlertDTO [severity=" + severity + ", message=" + message + ", deviceId=" + deviceId + ", location="
				+ location + ", rssi=" + rssi + ", timestamp=" + timestamp + ", acknowledged=" + acknowledged
				+ ", userId=" + userId + "]";
	}

    
}