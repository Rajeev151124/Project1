package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
import java.util.Date;
/**
 * LocationSeAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LocationSeAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer locationSeAssignmentId;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	private MasterLocationTbl masterLocationTbl;
	private String generatedBy;
	private String updatedBy;
    private Date updatedTime;
	// Constructors

	/** default constructor */
	public LocationSeAssignmentTbl() {
	}

	/** full constructor */
	public LocationSeAssignmentTbl(
			MasterServiceEntityTbl masterServiceEntityTbl,
			MasterLocationTbl masterLocationTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
		this.masterLocationTbl = masterLocationTbl;
	}

	// Property accessors

	public Integer getLocationSeAssignmentId() {
		return this.locationSeAssignmentId;
	}

	public void setLocationSeAssignmentId(Integer locationSeAssignmentId) {
		this.locationSeAssignmentId = locationSeAssignmentId;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	public MasterLocationTbl getMasterLocationTbl() {
		return this.masterLocationTbl;
	}

	public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
		this.masterLocationTbl = masterLocationTbl;
	}

	public String getGeneratedBy() {
		return generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	
	public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Date getUpdatedTime() {
        return updatedTime;
    }

    public void setUpdatedTime(Date updatedTime) {
        this.updatedTime = updatedTime;
    }

}