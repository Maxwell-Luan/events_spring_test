package com.maxwellluan.events.models;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_session")
public class Session {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "session_id")
	private Integer id;
	
	@Column(length = 255, nullable = false)
	private String title;
	
	@Column(name = "startDate", nullable = false)
	private LocalDate startDate;
	
	@Column(name = "startTime", nullable = false)
	private LocalTime startTime;
	
	@ManyToOne
	@JoinColumn(name = "tbl_conference_id_conference")
	private Conference conference;

	public Session(){
	}
	
	public Session(Integer id, String title, LocalDate startDate, LocalTime startTime, Conference conference) {
		this.id = id;
		this.title = title;
		this.startDate = startDate;
		this.startTime = startTime;
		this.conference = conference;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public LocalDate getstartDate() {
		return startDate;
	}

	public void setstartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalTime getstartTime() {
		return startTime;
	}

	public void setstartTime(LocalTime startTime) {
		this.startTime = startTime;
	}

	public Conference getConference() {
		return conference;
	}

	public void setConference(Conference conference) {
		this.conference = conference;
	}

}
