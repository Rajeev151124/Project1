package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * MasterStockTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterOrganTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer organId;
	private String organDesc;
	
	public Integer getOrganId() {
		return organId;
	}
	public void setOrganId(Integer organId) {
		this.organId = organId;
	}
	public String getOrganDesc() {
		return organDesc;
	}
	public void setOrganDesc(String organDesc) {
		this.organDesc = organDesc;
	}
	

	

}