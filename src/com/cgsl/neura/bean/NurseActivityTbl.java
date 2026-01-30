package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * NurseActivityTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class NurseActivityTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer nurseActivityId;
	private String processId;
	private EmpDetailsTbl empDetailsTbl;
	private String nurseAtivityName;

	// Constructors

	/** default constructor */
	public NurseActivityTbl() {
	}


	// Property accessors

	public Integer getNurseActivityId() {
		return this.nurseActivityId;
	}

	public void setNurseActivityId(Integer nurseActivityId) {
		this.nurseActivityId = nurseActivityId;
	}


	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}

	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}

	public String getNurseAtivityName() {
		return this.nurseAtivityName;
	}

	public void setNurseAtivityName(String nurseAtivityName) {
		this.nurseAtivityName = nurseAtivityName;
	}

	public String getProcessId() {
		return processId;
	}
	
	public void setProcessId(String processId) {
		this.processId = processId;
	}
}