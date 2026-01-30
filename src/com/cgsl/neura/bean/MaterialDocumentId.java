package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.Date;

public class MaterialDocumentId  implements Serializable{

	private String materialDocumentId;
	private String documentId;
	private Date generatedDate;
	private String challanNo;
	public String getMaterialDocumentId() {
		return materialDocumentId;
	}
	public void setMaterialDocumentId(String materialDocumentId) {
		this.materialDocumentId = materialDocumentId;
	}
	public String getDocumentId() {
		return documentId;
	}
	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	public String getChallanNo() {
		return challanNo;
	}
	public void setChallanNo(String challanNo) {
		this.challanNo = challanNo;
	}
	
	
}
