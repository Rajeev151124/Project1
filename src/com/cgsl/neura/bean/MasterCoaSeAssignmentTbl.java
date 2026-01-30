package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
import java.util.Date;


/**
 * MasterCoaSeAssignmentTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCoaSeAssignmentTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer coaSeAssignmentId;
	private ChartOfAccountsTbl chartOfAccountsTbl;
	private MasterServiceEntityTbl masterServiceEntityTbl;
	
	private String updatedBy;
    private Date updatedTime;
    private String generatedBy;
    private Date generatedTime;
	

	// Constructors

	/** default constructor */
	public MasterCoaSeAssignmentTbl() {
	}

	/** full constructor */
	public MasterCoaSeAssignmentTbl(ChartOfAccountsTbl chartOfAccountsTbl,
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}

	// Property accessors

	public Integer getCoaSeAssignmentId() {
		return this.coaSeAssignmentId;
	}

	public void setCoaSeAssignmentId(Integer coaSeAssignmentId) {
		this.coaSeAssignmentId = coaSeAssignmentId;
	}

	public ChartOfAccountsTbl getChartOfAccountsTbl() {
		return this.chartOfAccountsTbl;
	}

	public void setChartOfAccountsTbl(ChartOfAccountsTbl chartOfAccountsTbl) {
		this.chartOfAccountsTbl = chartOfAccountsTbl;
	}

	public MasterServiceEntityTbl getMasterServiceEntityTbl() {
		return this.masterServiceEntityTbl;
	}

	public void setMasterServiceEntityTbl(
			MasterServiceEntityTbl masterServiceEntityTbl) {
		this.masterServiceEntityTbl = masterServiceEntityTbl;
	}
	 public String getUpdatedBy() {
	        return this.updatedBy;
	    }

	    public void setUpdatedBy(String updatedBy) {
	        this.updatedBy = updatedBy;
	    }

	    public Date getUpdatedTime() {
	        return this.updatedTime;
	    }

	    public void setUpdatedTime(Date updatedTime) {
	        this.updatedTime = updatedTime;
	    }

	    public String getGeneratedBy() {
	        return this.generatedBy;
	    }

	    public void setGeneratedBy(String generatedBy) {
	        this.generatedBy = generatedBy;
	    }

	    public Date getGeneratedTime() {
	        return this.generatedTime;
	    }

	    public void setGeneratedTime(Date generatedTime) {
	        this.generatedTime = generatedTime;
	    }

}