package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

/**
 * MasterPriorityTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterPriorityTbl implements java.io.Serializable {

	// Fields

	private Integer priorityId;
	private String priorityDesc;
	private Set waitBedTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public MasterPriorityTbl() {
	}

	/** full constructor */
	public MasterPriorityTbl(String priorityDesc, Set waitBedTbls) {
		this.priorityDesc = priorityDesc;
		this.waitBedTbls = waitBedTbls;
	}

	// Property accessors

	public Integer getPriorityId() {
		return this.priorityId;
	}

	public void setPriorityId(Integer priorityId) {
		this.priorityId = priorityId;
	}

	public String getPriorityDesc() {
		return this.priorityDesc;
	}

	public void setPriorityDesc(String priorityDesc) {
		this.priorityDesc = priorityDesc;
	}

	public Set getWaitBedTbls() {
		return this.waitBedTbls;
	}

	public void setWaitBedTbls(Set waitBedTbls) {
		this.waitBedTbls = waitBedTbls;
	}

}