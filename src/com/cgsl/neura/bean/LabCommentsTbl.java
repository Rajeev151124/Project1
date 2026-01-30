package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * PatientVitalsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class LabCommentsTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer labCommentsId;
	private String materialId; 
	private String comments;
	
	
	public Integer getLabCommentsId() {
		return labCommentsId;
	}
	public void setLabCommentsId(Integer labCommentsId) {
		this.labCommentsId = labCommentsId;
	}
	public String getMaterialId() {
		return materialId;
	}
	public void setMaterialId(String materialId) {
		this.materialId = materialId;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	
	
	
	
	
	
	
	
	
}