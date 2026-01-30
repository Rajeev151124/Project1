package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterEmpTypeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterEmpTypeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer empTypeId;
	private String empDesc;
	private String empFlag;
	private Integer isOt;
	private Set empDetailsTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterEmpTypeTbl() {
	}

	/** full constructor */
	public MasterEmpTypeTbl(String empDesc, String empFlag, Integer isOt,
			Set empDetailsTbls) {
		this.empDesc = empDesc;
		this.empFlag = empFlag;
		this.isOt = isOt;
		this.empDetailsTbls = empDetailsTbls;
	}

	// Property accessors

	public Integer getEmpTypeId() {
		return this.empTypeId;
	}

	public void setEmpTypeId(Integer empTypeId) {
		this.empTypeId = empTypeId;
	}

	public String getEmpDesc() {
		return this.empDesc;
	}

	public void setEmpDesc(String empDesc) {
		this.empDesc = empDesc;
	}

	public String getEmpFlag() {
		return this.empFlag;
	}

	public void setEmpFlag(String empFlag) {
		this.empFlag = empFlag;
	}

	public Integer getIsOt() {
		return this.isOt;
	}

	public void setIsOt(Integer isOt) {
		this.isOt = isOt;
	}

	public Set getEmpDetailsTbls() {
		return this.empDetailsTbls;
	}

	public void setEmpDetailsTbls(Set empDetailsTbls) {
		this.empDetailsTbls = empDetailsTbls;
	}

}