package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
public class MRPReportVO extends ActionForm {
	
	private String materialid="";
	private String reorderpint="";
	private String totalstock="";
	private String location="";
	private String domrp="";
	private String storeid="";
	private String mattypeid="";
	private String reqqty="";
	private String plandeltime="";
	private String purprocetime="";
    private String minlot="";
    private String maxlot="";
    private String reqty="";
    private String storedesc="";
    private String centralstore="";
    private String qty="";
    private String replinishqty="";
    private String lotsizeID="";
    private String prid="";
    private String matdesc="";
    private String grProcessTime="";
    private String DeliveryDate="";
    private String mainStore = "";
    private String baseUnit = "";
    private String matGrpId="";
	public String getMatGrpId() {
		return matGrpId;
	}

	public void setMatGrpId(String matGrpId) {
		this.matGrpId = matGrpId;
	}

	/**
	 * @return
	 */
	public String getDomrp() {
		return domrp;
	}

	/**
	 * @return
	 */
	public String getLocation() {
		return location;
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
	public String getReorderpint() {
		return reorderpint;
	}

	/**
	 * @return
	 */
	public String getStoreid() {
		return storeid;
	}

	/**
	 * @return
	 */
	public String getTotalstock() {
		return totalstock;
	}

	/**
	 * @param string
	 */
	public void setDomrp(String string) {
		domrp = string;
	}

	/**
	 * @param string
	 */
	public void setLocation(String string) {
		location = string;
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
	public void setReorderpint(String string) {
		reorderpint = string;
	}

	/**
	 * @param string
	 */
	public void setStoreid(String string) {
		storeid = string;
	}

	/**
	 * @param string
	 */
	public void setTotalstock(String string) {
		totalstock = string;
	}

	/**
	 * @return
	 */
	public String getMattypeid() {
		return mattypeid;
	}

	/**
	 * @param string
	 */
	public void setMattypeid(String string) {
		mattypeid = string;
	}

	/**
	 * @return
	 */
	public String getReqqty() {
		return reqqty;
	}

	/**
	 * @param string
	 */
	public void setReqqty(String string) {
		reqqty = string;
	}

	/**
	 * @return
	 */
	public String getPlandeltime() {
		return plandeltime;
	}

	/**
	 * @return
	 */
	public String getPurprocetime() {
		return purprocetime;
	}

	/**
	 * @param string
	 */
	public void setPlandeltime(String string) {
		plandeltime = string;
	}

	/**
	 * @param string
	 */
	public void setPurprocetime(String string) {
		purprocetime = string;
	}

	/**
	 * @return
	 */
	public String getMaxlot() {
		return maxlot;
	}

	/**
	 * @return
	 */
	public String getMinlot() {
		return minlot;
	}

	/**
	 * @param string
	 */
	public void setMaxlot(String string) {
		maxlot = string;
	}

	/**
	 * @param string
	 */
	public void setMinlot(String string) {
		minlot = string;
	}

	/**
	 * @return
	 */
	public String getReqty() {
		return reqty;
	}

	/**
	 * @param string
	 */
	public void setReqty(String string) {
		reqty = string;
	}

	/**
	 * @return
	 */
	public String getCentralstore() {
		return centralstore;
	}

	/**
	 * @return
	 */
	public String getStoredesc() {
		return storedesc;
	}

	/**
	 * @param string
	 */
	public void setCentralstore(String string) {
		centralstore = string;
	}

	/**
	 * @param string
	 */
	public void setStoredesc(String string) {
		storedesc = string;
	}

	/**
	 * @return
	 */
	public String getQty() {
		return qty;
	}

	/**
	 * @param string
	 */
	public void setQty(String string) {
		qty = string;
	}

	/**
	 * @return
	 */
	public String getReplinishqty() {
		return replinishqty;
	}

	/**
	 * @param string
	 */
	public void setReplinishqty(String string) {
		replinishqty = string;
	}

	/**
	 * @return
	 */
	public String getLotsizeID() {
		return lotsizeID;
	}

	/**
	 * @param string
	 */
	public void setLotsizeID(String string) {
		lotsizeID = string;
	}

	/**
	 * @return
	 */
	public String getPrid() {
		return prid;
	}

	/**
	 * @param string
	 */
	public void setPrid(String string) {
		prid = string;
	}

	/**
	 * @return
	 */
	public String getMatdesc() {
		return matdesc;
	}

	/**
	 * @param string
	 */
	public void setMatdesc(String string) {
		matdesc = string;
	}


	/**
	 * @return
	 */
	public String getGrProcessTime() {
		return grProcessTime;
	}

	/**
	 * @param string
	 */
	public void setGrProcessTime(String string) {
		grProcessTime = string;
	}

	/**
	 * @return
	 */
	public String getDeliveryDate() {
		return DeliveryDate;
	}

	/**
	 * @param string
	 */
	public void setDeliveryDate(String string) {
		DeliveryDate = string;
	}

	/**
	 * @return
	 */
	public String getMainStore() {
		return mainStore;
	}

	/**
	 * @param string
	 */
	public void setMainStore(String string) {
		mainStore = string;
	}

	/**
	 * @return
	 */
	public String getBaseUnit() {
		return baseUnit;
	}

	/**
	 * @param string
	 */
	public void setBaseUnit(String string) {
		baseUnit = string;
	}

}
