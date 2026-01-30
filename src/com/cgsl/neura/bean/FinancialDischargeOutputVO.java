/*
 * Created on Nov 6, 2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class FinancialDischargeOutputVO extends ActionForm{

	private String patientID;
	private String episodeID;
	private int sNo;
	private int serviceID;
	private String payerPlanID;
	private double unitPrice;
	private double minPrice;
	private double netPrice;
	private double tpaShare;
	private double patientContribution;
	private double discount;	
	private double returnsAmt;
	private double tax;
	private double luxuryTax;
	private double vat;
	private double patPaidAmt;
	private double totalDueAmt;
	private int serviceAvail;
	private String spatPaidAmt;
	private double tpaShare2;
	private double tpaShare3;
	private double creditNote;
	

	public double getCreditNote() {
		return creditNote;
	}

	public void setCreditNote(double creditNote) {
		this.creditNote = creditNote;
	}

	public double getTpaShare2() {
		return tpaShare2;
	}

	public void setTpaShare2(double tpaShare2) {
		this.tpaShare2 = tpaShare2;
	}

	public double getTpaShare3() {
		return tpaShare3;
	}

	public void setTpaShare3(double tpaShare3) {
		this.tpaShare3 = tpaShare3;
	}

	/**
	 * @return
	 */
	public double getDiscount() {
		return discount;
	}

	/**
	 * @return
	 */
	public String getEpisodeID() {
		return episodeID;
	}

	/**
	 * @return
	 */
	public double getMinPrice() {
		return minPrice;
	}

	/**
	 * @return
	 */
	public double getNetPrice() {
		return netPrice;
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
	public double getPatPaidAmt() {
		return patPaidAmt;
	}

	/**
	 * @return
	 */
	public String getPayerPlanID() {
		return payerPlanID;
	}

	/**
	 * @return
	 */
	public double getReturnsAmt() {
		return returnsAmt;
	}

	/**
	 * @return
	 */
	public int getServiceID() {
		return serviceID;
	}

	/**
	 * @return
	 */
	public int getSNo() {
		return sNo;
	}

	/**
	 * @return
	 */
	public double getTax() {
		return tax;
	}

	/**
	 * @return
	 */
	public double getTotalDueAmt() {
		return totalDueAmt;
	}

	/**
	 * @return
	 */
	public double getTpaShare() {
		return tpaShare;
	}

	/**
	 * @return
	 */
	public double getUnitPrice() {
		return unitPrice;
	}

	/**
	 * @return
	 */
	public double getVat() {
		return vat;
	}

	/**
	 * @param d
	 */
	public void setDiscount(double d) {
		discount = d;
	}

	/**
	 * @param string
	 */
	public void setEpisodeID(String string) {
		episodeID = string;
	}

	/**
	 * @param d
	 */
	public void setMinPrice(double d) {
		minPrice = d;
	}

	/**
	 * @param d
	 */
	public void setNetPrice(double d) {
		netPrice = d;
	}

	/**
	 * @param string
	 */
	public void setPatientID(String string) {
		patientID = string;
	}

	/**
	 * @param d
	 */
	public void setPatPaidAmt(double d) {
		patPaidAmt = d;
	}

	/**
	 * @param i
	 */
	public void setPayerPlanID(String i) {
		payerPlanID = i;
	}

	/**
	 * @param d
	 */
	public void setReturnsAmt(double d) {
		returnsAmt = d;
	}

	/**
	 * @param i
	 */
	public void setServiceID(int i) {
		serviceID = i;
	}

	/**
	 * @param i
	 */
	public void setSNo(int i) {
		sNo = i;
	}

	/**
	 * @param d
	 */
	public void setTax(double d) {
		tax = d;
	}

	/**
	 * @param d
	 */
	public void setTotalDueAmt(double d) {
		totalDueAmt = d;
	}

	/**
	 * @param d
	 */
	public void setTpaShare(double d) {
		tpaShare = d;
	}

	/**
	 * @param d
	 */
	public void setUnitPrice(double d) {
		unitPrice = d;
	}

	/**
	 * @param d
	 */
	public void setVat(double d) {
		vat = d;
	}

	/**
	 * @return
	 */
	public double getLuxuryTax() {
		return luxuryTax;
	}

	/**
	 * @param d
	 */
	public void setLuxuryTax(double d) {
		luxuryTax = d;
	}

	/**
	 * @return
	 */
	public int getServiceAvail() {
		return serviceAvail;
	}

	/**
	 * @param i
	 */
	public void setServiceAvail(int i) {
		serviceAvail = i;
	}

	/**
	 * @return
	 */
	public double getPatientContribution() {
		return patientContribution;
	}

	/**
	 * @param d
	 */
	public void setPatientContribution(double d) {
		patientContribution = d;
	}

	/**
	 * @return
	 */
	public String getSpatPaidAmt() {
		return spatPaidAmt;
	}

	/**
	 * @param string
	 */
	public void setSpatPaidAmt(String string) {
		spatPaidAmt = string;
	}

}
