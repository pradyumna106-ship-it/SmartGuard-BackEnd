package com.home.security.alert.system.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String title;
    private String message;
    private boolean readStatus;
    private String time;
    @JsonManagedReference
    @ManyToOne
    private Account account;

	public Notification() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Notification(Long id, String type, String title, String message, boolean readStatus, String time,
			Account account) {
		super();
		this.id = id;
		this.type = type;
		this.title = title;
		this.message = message;
		this.readStatus = readStatus;
		this.time = time;
		this.account = account;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isReadStatus() {
		return readStatus;
	}

	public void setReadStatus(boolean readStatus) {
		this.readStatus = readStatus;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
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

	@Override
	public String toString() {
		return "Notification [id=" + id + ", type=" + type + ", title=" + title + ", message=" + message
				+ ", readStatus=" + readStatus + ", time=" + time + ", account=" + account + "]";
	}
    
    
}