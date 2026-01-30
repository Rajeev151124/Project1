package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * BarcodeTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class BarcodeTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer barcodeId;
	private MasterTestTbl masterTestTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private String patientName;
	private String testName;
	private String barcodeNum;
	private String age;
	private String text;
	private Integer num1;
	private Integer flg;

	// Constructors

	/** default constructor */
	public BarcodeTbl() {
	}

	// Property accessors
	
	public Integer getBarcodeId() {
		return barcodeId;
	}

	public void setBarcodeId(Integer barcodeId) {
		this.barcodeId = barcodeId;
	}

	public MasterTestTbl getMasterTestTbl() {
		return masterTestTbl;
	}

	public void setMasterTestTbl(MasterTestTbl masterTestTbl) {
		this.masterTestTbl = masterTestTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public String getBarcodeNum() {
		return barcodeNum;
	}

	public void setBarcodeNum(String barcodeNum) {
		this.barcodeNum = barcodeNum;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public Integer getNum1() {
		return num1;
	}

	public void setNum1(Integer num1) {
		this.num1 = num1;
	}

	public Integer getFlg() {
		return flg;
	}

	public void setFlg(Integer flg) {
		this.flg = flg;
	}

}