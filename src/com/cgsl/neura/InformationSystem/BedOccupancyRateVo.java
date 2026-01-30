
package com.cgsl.neura.InformationSystem;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class BedOccupancyRateVo extends ActionForm{
	private String wardID;
	private String wardName;
	private Integer occupiedbeds;
	private Integer availabeds;
	private Integer totalbeds;
	
	public String getWardID() {
		return wardID;
	}
	public void setWardID(String wardID) {
		this.wardID = wardID;
	}
	public String getWardName() {
		return wardName;
	}
	public void setWardName(String wardName) {
		this.wardName = wardName;
	}
	public Integer getOccupiedbeds() {
		return occupiedbeds;
	}
	public void setOccupiedbeds(Integer occupiedbeds) {
		this.occupiedbeds = occupiedbeds;
	}
	public Integer getAvailabeds() {
		return availabeds;
	}
	public void setAvailabeds(Integer availabeds) {
		this.availabeds = availabeds;
	}
	public Integer getTotalbeds() {
		return totalbeds;
	}
	public void setTotalbeds(Integer totalbeds) {
		this.totalbeds = totalbeds;
	}
	
}
