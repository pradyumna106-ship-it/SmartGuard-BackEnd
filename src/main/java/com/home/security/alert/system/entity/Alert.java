package com.home.security.alert.system.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="alerts")
public class Alert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String severity;
    private String message;
    @JsonManagedReference
    @ManyToOne
    @JoinColumn(name = "device_id")
    private Device device;
    private String location;
    private int rssi;
    private String timestamp;
    private boolean acknowledged;
    @JsonManagedReference
    @ManyToOne
    @JoinColumn(name="acc_id")
    private Account account;
	public Alert() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Alert(Long id, String severity, String message, Device device, String location, int rssi, String timestamp,
			boolean acknowledged, Account account) {
		super();
		this.id = id;
		this.severity = severity;
		this.message = message;
		this.device = device;
		this.location = location;
		this.rssi = rssi;
		this.timestamp = timestamp;
		this.acknowledged = acknowledged;
		this.account = account;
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
	public Device getDevice() {
		return device;
	}
	public void setDevice(Device device) {
		this.device = device;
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
	public Account getAccount() {
		return account;
	}
	public void setAccount(Account account) {
		this.account = account;
	}
	public Long getId() {
		return id;
	}
	
    
}
