package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * @author rajani.ct
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class TransferBedOutputVO extends ActionForm{
	
	private String bookingID;	
	private String patientID;
	private int lineID;
	private String bedID;	
	private Date fromDate;
	private Date toDate;	
	private String departmentID;
	private long doctorID;
	private String wardID;
	private String patientName;
	private String deptName="";
	private String docName="";
	private String wardName="";
	private String bedName="";
	private String patName="";
	private String gender="";
	private String age="";
	
	private String rateTypeId;
	private String rateTypeName;
	
	
	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getDocName() {
		return docName;
	}

	public void setDocName(String docName) {
		this.docName = docName;
	}

	public String getWardName() {
		return wardName;
	}

	public void setWardName(String wardName) {
		this.wardName = wardName;
	}

	public String getBedName() {
		return bedName;
	}

	public void setBedName(String bedName) {
		this.bedName = bedName;
	}

	public String getPatName() {
		return patName;
	}

	public void setPatName(String patName) {
		this.patName = patName;
	}



	/**
	 * @return
	 */
	public String getBedID() {
		return bedID;
	}

	/**
	 * @return
	 */
	public String getBookingID() {
		return bookingID;
	}

	/**
	 * @return
	 */
	public String getDepartmentID() {
		return departmentID;
	}

	/**
	 * @return
	 */
	public long getDoctorID() {
		return doctorID;
	}

	/**
	 * @return
	 */
	public Date getFromDate() {
		return fromDate;
	}

	/**
	 * @return
	 */
	public String getGender() {
		return gender;
	}

	/**
	 * @return
	 */
	public int getLineID() {
		return lineID;
	}

	/**
	 * @return
	 */
	public String getPatientID() {
		return patientID;
	}

	/**
	 * @return
	 */
	public String getPatientName() {
		return patientName;
	}

	/**
	 * @return
	 */
	public Date getToDate() {
		return toDate;
	}

	/**
	 * @return
	 */
	public String getWardID() {
		return wardID;
	}

	/**
	 * @param string
	 */
	public void setBedID(String string) {
		bedID = string;
	}

	/**
	 * @param string
	 */
	public void setBookingID(String string) {
		bookingID = string;
	}

	/**
	 * @param string
	 */
	public void setDepartmentID(String string) {
		departmentID = string;
	}

	/**
	 * @param l
	 */
	public void setDoctorID(long l) {
		doctorID = l;
	}

	/**
	 * @param date
	 */
	public void setFromDate(Date date) {
		fromDate = date;
	}

	/**
	 * @param string
	 */
	public void setGender(String string) {
		gender = string;
	}

	/**
	 * @param i
	 */
	public void setLineID(int i) {
		lineID = i;
	}

	/**
	 * @param string
	 */
	public void setPatientID(String string) {
		patientID = string;
	}

	/**
	 * @param string
	 */
	public void setPatientName(String string) {
		patientName = string;
	}

	/**
	 * @param date
	 */
	public void setToDate(Date date) {
		toDate = date;
	}

	/**
	 * @param string
	 */
	public void setWardID(String string) {
		wardID = string;
	}

	public String getRateTypeId() {
		return rateTypeId;
	}

	public void setRateTypeId(String rateTypeId) {
		this.rateTypeId = rateTypeId;
	}

	public String getRateTypeName() {
		return rateTypeName;
	}

	public void setRateTypeName(String rateTypeName) {
		this.rateTypeName = rateTypeName;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}
	
	

}
