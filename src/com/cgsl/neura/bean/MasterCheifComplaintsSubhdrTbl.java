package com.cgsl.neura.bean;


import org.apache.struts.action.ActionForm;

/**
 * MasterCheifComplaintsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MasterCheifComplaintsSubhdrTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer subcomplaintsid ;
	private String subcomplaintsdesc ;
	
	public Integer getSubcomplaintsid() {
		return subcomplaintsid;
	}
	public void setSubcomplaintsid(Integer subcomplaintsid) {
		this.subcomplaintsid = subcomplaintsid;
	}
	public String getSubcomplaintsdesc() {
		return subcomplaintsdesc;
	}
	public void setSubcomplaintsdesc(String subcomplaintsdesc) {
		this.subcomplaintsdesc = subcomplaintsdesc;
	}
	

}