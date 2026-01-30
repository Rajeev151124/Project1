package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;


public class UploadCalibrationReportTbl extends ActionForm implements java.io.Serializable {

	private Integer calibrationReportId;
	private String generatedBy;
	private Date generatedTime;
	private Date generatedDate;
	private byte[] calibrationReportImage;
	public Integer getCalibrationReportId() {
		return calibrationReportId;
	}
	public void setCalibrationReportId(Integer calibrationReportId) {
		this.calibrationReportId = calibrationReportId;
	}
	private String imageName;
	/*// for Image Uploading
			private FormFile file;
	public FormFile getFile() {
				return file;
			}
			public void setFile(FormFile file) {
				this.file = file;
			}
	*/
	private List formFiles = new ArrayList();

	public List getUploads() {
		return this.formFiles; 
	}

	public void setUploads(int iIndex, FormFile formFile){
	   this.formFiles.add(formFile);
	} 
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public Date getGeneratedDate() {
		return generatedDate;
	}
	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}
	
	public byte[] getCalibrationReportImage() {
		return calibrationReportImage;
	}
	public void setCalibrationReportImage(byte[] calibrationReportImage) {
		this.calibrationReportImage = calibrationReportImage;
	}
	public String getImageName() {
		return imageName;
	}
	public void setImageName(String imageName) {
		this.imageName = imageName;
	}
	
	
	
	
}