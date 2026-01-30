package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class ApiLogsTbl  extends ActionForm implements java.io.Serializable{
	
	
	private Integer id;
	private String request;
	private String response;
	private String datetime;
	private String onfetchmoderequest;
	private String oninitrequest;
	private String onconfirmrequest;
	private String healthid;
	private String profilesharerequestbody;
	private String usersauthconfirmreqbody;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getRequest() {
		return request;
	}
	public void setRequest(String request) {
		this.request = request;
	}
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
	}
	public String getDatetime() {
		return datetime;
	}
	public void setDatetime(String datetime) {
		this.datetime = datetime;
	}
	public String getOnfetchmoderequest() {
		return onfetchmoderequest;
	}
	public void setOnfetchmoderequest(String onfetchmoderequest) {
		this.onfetchmoderequest = onfetchmoderequest;
	}
	public String getOninitrequest() {
		return oninitrequest;
	}
	public void setOninitrequest(String oninitrequest) {
		this.oninitrequest = oninitrequest;
	}
	public String getOnconfirmrequest() {
		return onconfirmrequest;
	}
	public void setOnconfirmrequest(String onconfirmrequest) {
		this.onconfirmrequest = onconfirmrequest;
	}
	public String getHealthid() {
		return healthid;
	}
	public void setHealthid(String healthid) {
		this.healthid = healthid;
	}
	public String getProfilesharerequestbody() {
		return profilesharerequestbody;
	}
	public void setProfilesharerequestbody(String profilesharerequestbody) {
		this.profilesharerequestbody = profilesharerequestbody;
	}
	public String getUsersauthconfirmreqbody() {
		return usersauthconfirmreqbody;
	}
	public void setUsersauthconfirmreqbody(String usersauthconfirmreqbody) {
		this.usersauthconfirmreqbody = usersauthconfirmreqbody;
	}
	
	
	

}
