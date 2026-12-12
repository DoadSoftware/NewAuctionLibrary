package com.auction.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "Teams")
public class Team {

  @Id
  @Column(name = "TeamId")
  private int teamId;
	
  @Column(name = "TeamName1")
  private String teamName1;

  @Column(name = "TeamName2")
  private String teamName2;
  
  @Column(name = "TeamName3")
  private String teamName3;
  
  @Column(name = "TeamName4")
  private String teamName4;
  
  @Column(name = "TeamTotalPurse")
  private String teamTotalPurse;
  
  @Column(name = "TeamTotalRTM")
  private String teamTotalRTM;
  
  @Column(name = "TeamBadge")
  private String teamBadge;
  
  @Column(name = "ClientID")
  private String clientID;
  
  @Column(name = "TeamApiId")
  private int teamApiId;
  
  @Column(name = "TeamPickOrder")
  private int teamPickOrder;

public String getTeamBadge() {
	return teamBadge;
}

public void setTeamBadge(String teamBadge) {
	this.teamBadge = teamBadge;
}

public int getTeamId() {
	return teamId;
}

public void setTeamId(int teamId) {
	this.teamId = teamId;
}

public String getTeamName1() {
	return teamName1;
}

public void setTeamName1(String teamName1) {
	this.teamName1 = teamName1;
}

public String getTeamName2() {
	return teamName2;
}

public void setTeamName2(String teamName2) {
	this.teamName2 = teamName2;
}

public String getTeamName3() {
	return teamName3;
}

public void setTeamName3(String teamName3) {
	this.teamName3 = teamName3;
}

public String getTeamName4() {
	return teamName4;
}

public void setTeamName4(String teamName4) {
	this.teamName4 = teamName4;
}

public String getTeamTotalPurse() {
	return teamTotalPurse;
}

public void setTeamTotalPurse(String teamTotalPurse) {
	this.teamTotalPurse = teamTotalPurse;
}

public String getTeamTotalRTM() {
	return teamTotalRTM;
}

public void setTeamTotalRTM(String teamTotalRTM) {
	this.teamTotalRTM = teamTotalRTM;
}

public int getTeamApiId() {
	return teamApiId;
}

public void setTeamApiId(int teamApiId) {
	this.teamApiId = teamApiId;
}

public int getTeamPickOrder() {
	return teamPickOrder;
}

public void setTeamPickOrder(int teamPickOrder) {
	this.teamPickOrder = teamPickOrder;
}

public String getClientID() {
	return clientID;
}

public void setClientID(String clientID) {
	this.clientID = clientID;
}

@Override
public String toString() {
	return "Team [teamId=" + teamId + ", teamName1=" + teamName1 + ", teamName2=" + teamName2 + ", teamName3="
			+ teamName3 + ", teamName4=" + teamName4 + ", teamTotalPurse=" + teamTotalPurse + ", teamTotalRTM="
			+ teamTotalRTM + ", teamBadge=" + teamBadge + ", teamApiId=" + teamApiId + ", teamPickOrder="
			+ teamPickOrder + "]";
}

}