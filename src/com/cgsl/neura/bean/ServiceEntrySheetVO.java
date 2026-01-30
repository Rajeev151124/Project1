package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
public class ServiceEntrySheetVO extends ActionForm{
	private String entrysheetno="";
	private String po_id="";
	private boolean approval;
	private String generatedBy="";
	private String generatedDate="";
	private String generatedTime="";
	private int lineItemNo=0;
	private String glAccountId="";
	private String costcenterId="";
	private String glAccountDesc="";
	private String costcenterDesc="";
	private String materialid="";
	private String matdesc="";
	private int quantity=0;
	private String uomid="";
	private String uomdesc="";
	private double grossprice=0;
	
	
	
	
	

	/**
	 * @return
	 */
	public boolean isApproval() {
		return approval;
	}

	/**
	 * @return
	 */
	public String getCostcenterDesc() {
		return costcenterDesc;
	}

	/**
	 * @return
	 */
	public String getCostcenterId() {
		return costcenterId;
	}

	/**
	 * @return
	 */
	public String getEntrysheetno() {
		return entrysheetno;
	}

	/**
	 * @return
	 */
	public String getGeneratedBy() {
		return generatedBy;
	}

	/**
	 * @return
	 */
	public String getGeneratedDate() {
		return generatedDate;
	}

	/**
	 * @return
	 */
	public String getGeneratedTime() {
		return generatedTime;
	}

	/**
	 * @return
	 */
	public String getGlAccountDesc() {
		return glAccountDesc;
	}

	/**
	 * @return
	 */
	public String getGlAccountId() {
		return glAccountId;
	}

	/**
	 * @return
	 */
	public double getGrossprice() {
		return grossprice;
	}

	/**
	 * @return
	 */
	public int getLineItemNo() {
		return lineItemNo;
	}

	/**
	 * @return
	 */
	public String getMatdesc() {
		return matdesc;
	}

	/**
	 * @return
	 */
	public String getMaterialid() {
		return materialid;
	}

	/**
	 * @return
	 */
	public String getPo_id(){
		return po_id;
	}

	/**
	 * @return
	 */
	public int getQuantity() {
		return quantity;
	}

	/**
	 * @return
	 */
	public String getUomdesc() {
		return uomdesc;
	}

	/**
	 * @return
	 */
	public String getUomid() {
		return uomid;
	}

	/**
	 * @param b
	 */
	public void setApproval(boolean b) {
		approval = b;
	}

	/**
	 * @param string
	 */
	public void setCostcenterDesc(String string) {
		costcenterDesc = string;
	}

	/**
	 * @param string
	 */
	public void setCostcenterId(String string) {
		costcenterId = string;
	}

	/**
	 * @param string
	 */
	public void setEntrysheetno(String string) {
		entrysheetno = string;
	}

	/**
	 * @param string
	 */
	public void setGeneratedBy(String string) {
		generatedBy = string;
	}

	/**
	 * @param string
	 */
	public void setGeneratedDate(String string) {
		generatedDate = string;
	}

	/**
	 * @param string
	 */
	public void setGeneratedTime(String string) {
		generatedTime = string;
	}

	/**
	 * @param string
	 */
	public void setGlAccountDesc(String string) {
		glAccountDesc = string;
	}

	/**
	 * @param string
	 */
	public void setGlAccountId(String string) {
		glAccountId = string;
	}

	/**
	 * @param l
	 */
	public void setGrossprice(double l) {
		grossprice = l;
	}

	/**
	 * @param l
	 */
	public void setLineItemNo(int l) {
		lineItemNo = l;
	}

	/**
	 * @param string
	 */
	public void setMatdesc(String string) {
		matdesc = string;
	}

	/**
	 * @param string
	 */
	public void setMaterialid(String string) {
		materialid = string;
	}

	/**
	 * @param string
	 */
	public void setPo_id(String string) {
		po_id = string;
	}

	/**
	 * @param i
	 */
	public void setQuantity(int i) {
		quantity = i;
	}

	/**
	 * @param string
	 */
	public void setUomdesc(String string) {
		uomdesc = string;
	}

	/**
	 * @param string
	 */
	public void setUomid(String string) {
		uomid = string;
	}

}
