package com.home.security.alert.system.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "wifi_config")
@JsonIgnoreProperties({
    "hibernateLazyInitializer",
    "handler"
})
public class WifiConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ssid;

    private String password;
    
    @OneToMany(mappedBy = "wifiConfig",cascade = CascadeType.ALL)
    @JsonBackReference
    private List<Device> devices = new ArrayList<>();

	public WifiConfig() {
		super();
		// TODO Auto-generated constructor stub
	}

	public WifiConfig(Long id, String ssid, String password, List<Device> devices) {
		super();
		this.id = id;
		this.ssid = ssid;
		this.password = password;
		this.devices = devices;
	}

	public String getSsid() {
		return ssid;
	}

	public void setSsid(String ssid) {
		this.ssid = ssid;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public List<Device> getDevices() {
		return devices;
	}

	public void setDevices(List<Device> devices) {
		this.devices = devices;
	}

	public Long getId() {
		return id;
	}

	@Override
	public String toString() {
		return "WifiConfig [id=" + id + ", ssid=" + ssid + ", password=" + password + ", device=" + devices + "]";
	}
    
    
}