package com.cgsl.neura.bean;

import java.util.Date;
import org.apache.struts.action.ActionForm;
/**
 * AccoutPaybleTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DiagnosisIcdCodesTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer icdcodeid;
	private String majorcode;
	private String majordescription;
	private String minorcode;
	private String minordescription;
	
	
	
	public Integer getIcdcodeid() {
		return icdcodeid;
	}
	public void setIcdcodeid(Integer icdcodeid) {
		this.icdcodeid = icdcodeid;
	}
	public String getMajorcode() {
		return majorcode;
	}
	public void setMajorcode(String majorcode) {
		this.majorcode = majorcode;
	}
	public String getMajordescription() {
		return majordescription;
	}
	public void setMajordescription(String majordescription) {
		this.majordescription = majordescription;
	}
	public String getMinorcode() {
		return minorcode;
	}
	public void setMinorcode(String minorcode) {
		this.minorcode = minorcode;
	}
	public String getMinordescription() {
		return minordescription;
	}
	public void setMinordescription(String minordescription) {
		this.minordescription = minordescription;
	}


	

}