
package com.cgsl.neura.bean;

import java.io.Serializable;

import org.apache.struts.action.ActionForm;

public class LoginRevenueDashBoardVo implements Serializable,Cloneable{

	private String doctorName="";
	private String department="";

	private Integer gross;

	private Double revenue;
	
	/*private Double opGross;
	private Double ipGross;
	private Double opPharmacyGross;
	private Double opInvestigateGross;
	
	private Double opRevenue;
	private Double ipRevenue;
	private Double opPharmacyRevenue;
	private Double opInvestigateRevenue;*/
	
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	/*public Double getOpGross() {
		return opGross;
	}
	public void setOpGross(Double opGross) {
		this.opGross = opGross;
	}
	public Double getIpGross() {
		return ipGross;
	}
	public void setIpGross(Double ipGross) {
		this.ipGross = ipGross;
	}
	public Double getOpPharmacyGross() {
		return opPharmacyGross;
	}
	public void setOpPharmacyGross(Double opPharmacyGross) {
		this.opPharmacyGross = opPharmacyGross;
	}
	public Double getOpInvestigateGross() {
		return opInvestigateGross;
	}
	public void setOpInvestigateGross(Double opInvestigateGross) {
		this.opInvestigateGross = opInvestigateGross;
	}
	public Double getOpRevenue() {
		return opRevenue;
	}
	public void setOpRevenue(Double opRevenue) {
		this.opRevenue = opRevenue;
	}
	public Double getIpRevenue() {
		return ipRevenue;
	}
	public void setIpRevenue(Double ipRevenue) {
		this.ipRevenue = ipRevenue;
	}
	public Double getOpPharmacyRevenue() {
		return opPharmacyRevenue;
	}
	public void setOpPharmacyRevenue(Double opPharmacyRevenue) {
		this.opPharmacyRevenue = opPharmacyRevenue;
	}
	public Double getOpInvestigateRevenue() {
		return opInvestigateRevenue;
	}
	public void setOpInvestigateRevenue(Double opInvestigateRevenue) {
		this.opInvestigateRevenue = opInvestigateRevenue;
	}*/
	public Integer getGross() {
		return gross;
	}
	public void setGross(Integer gross) {
		this.gross = gross;
	}
	public Double getRevenue() {
		return revenue;
	}
	public void setRevenue(Double revenue) {
		this.revenue = revenue;
	}

	
	
}
