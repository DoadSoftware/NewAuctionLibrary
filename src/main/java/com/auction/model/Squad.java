package com.auction.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "Squads")
public class Squad
{
  @Id
  @Column(name = "SquadId")
  private int squadId;
  
  @Column(name="PlayerID")
  private Integer player_id;

  @Column(name = "FIRSTNAME")
  private String firstname;

  @Column(name = "SURNAME")
  private String surname;
  
  @Column(name = "AbbrvName")
  private String abbrv_Name;
  
  @Column(name = "Age")
  private Integer age;
  
  @Column(name = "BOWLINGSTYLE")
  private String bowlingStyle;
  
  @Column(name = "BATTINGSTYLE")
  private String battingStyle;
  
  @Column(name = "TEAMID")
  private Integer teamId;
  
  @Column(name = "ROLE")
  private String role;
  
  @Column(name = "Trade")
  private Integer trade;

  @Column(name = "OverseasPlayer")
  private Integer overseasPlayer;

  @Column(name = "Price")
  private String price;

  @Column(name = "Cap_Uncap")
  private String capUncap;

  @Column(name = "Nationality")
  private String nationality;
  
  @Column(name = "PhotoName")
  private String photoName;

public Squad() {
	super();
	// TODO Auto-generated constructor stub
}

public int getSquadId() {
	return squadId;
}

public void setSquadId(int squadId) {
	this.squadId = squadId;
}

public Integer getPlayer_id() {
	return player_id;
}

public void setPlayer_id(Integer player_id) {
	this.player_id = player_id;
}

public String getFirstname() {
	return firstname;
}

public void setFirstname(String firstname) {
	this.firstname = firstname;
}

public String getSurname() {
	return surname;
}

public void setSurname(String surname) {
	this.surname = surname;
}

public String getAbbrv_Name() {
	return abbrv_Name;
}

public void setAbbrv_Name(String abbrv_Name) {
	this.abbrv_Name = abbrv_Name;
}

public Integer getAge() {
	return age;
}

public void setAge(Integer age) {
	this.age = age;
}

public String getBowlingStyle() {
	return bowlingStyle;
}

public void setBowlingStyle(String bowlingStyle) {
	this.bowlingStyle = bowlingStyle;
}

public String getBattingStyle() {
	return battingStyle;
}

public void setBattingStyle(String battingStyle) {
	this.battingStyle = battingStyle;
}

public Integer getTeamId() {
	return teamId;
}

public void setTeamId(Integer teamId) {
	this.teamId = teamId;
}

public String getRole() {
	return role;
}

public void setRole(String role) {
	this.role = role;
}

public Integer getTrade() {
	return trade;
}

public void setTrade(Integer trade) {
	this.trade = trade;
}

public Integer getOverseasPlayer() {
	return overseasPlayer;
}

public void setOverseasPlayer(Integer overseasPlayer) {
	this.overseasPlayer = overseasPlayer;
}

public String getPrice() {
	return price;
}

public void setPrice(String price) {
	this.price = price;
}

public String getCapUncap() {
	return capUncap;
}

public void setCapUncap(String capUncap) {
	this.capUncap = capUncap;
}

public String getNationality() {
	return nationality;
}

public void setNationality(String nationality) {
	this.nationality = nationality;
}

public String getName() {
	return ((firstname == null ? "" : firstname) + " " + (surname == null ? "" : surname)).trim();
}

public boolean isOverseas() {
	return overseasPlayer != null && overseasPlayer != 0;
}

public String getPhotoName() {
	return photoName;
}

public void setPhotoName(String photoName) {
	this.photoName = photoName;
}

@Override
public String toString() {
	return "Squad [squadId=" + squadId + ", player_id=" + player_id + ", firstname=" + firstname + ", surname="
			+ surname + ", age=" + age + ", bowlingStyle=" + bowlingStyle + ", battingStyle=" + battingStyle
			+ ", teamId=" + teamId + ", role=" + role + ", trade=" + trade + ", overseasPlayer=" + overseasPlayer
			+ ", price=" + price + ", capUncap=" + capUncap + ", nationality=" + nationality + ", photoName="
			+ photoName + "]";
}
 
}