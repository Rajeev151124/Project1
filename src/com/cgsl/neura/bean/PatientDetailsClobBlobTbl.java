package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

/**
 * PatientDetailsClobBlobTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings({"rawtypes","unchecked"})
public class PatientDetailsClobBlobTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String patientId;
	private byte[] barcode;
	private byte[] qrcode;
	private byte[] photoIdCard;
	
	// Constructors

	public String getPatientId() {
		return this.patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	
	public byte[] getBarcode() {
		return barcode;
	}

	public void setBarcode(byte[] barcode) {
		this.barcode = barcode;
	}
	public byte[] getQrcode() {
		return qrcode;
	}

	public void setQrcode(byte[] qrcode) {
		this.qrcode = qrcode;
	}
	public byte[] getPhotoIdCard() {
		return photoIdCard;
	}

	public void setPhotoIdCard(byte[] photoIdCard) {
		this.photoIdCard = photoIdCard;
	}
}