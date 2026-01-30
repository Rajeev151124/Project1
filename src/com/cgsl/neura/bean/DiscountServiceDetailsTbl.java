package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * DiscountServiceDetailsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class DiscountServiceDetailsTbl extends ActionForm implements java.io.Serializable {

	private static final long serialVersionUID = -3257521906794447597L;
	private Long id;
	private MasterDepartmentTbl masterDepartmentTbl;
	private MasterDiscountTypeTbl masterDiscountTypeTbl;
	//private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	//private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private DiscountHeaderTbl discountHeaderTbl;
	private Double discountAmount;
	private Double discountPercentage;
	private String discountOn;
	private Double DietBillAmount;  
	private Double BillAmount;
	private String age;
	//newly added properties
	
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private String remarks;
	private double servicePrice;
	//added for billHeadWise discount
	private String materialServiceSpId;
	private String materialGroupSpId;
	private String renderedId;
	private String subHead;
	private String serviceGroup;
	private String serName;
	private Double prevDiscAmount;
	private Integer Quantity;
	private Integer ConfirmQuantity;
	
	//Extra Variables
	private String billNo="";	
	
	public String getMaterialGroupSpId() {
		return materialGroupSpId;
	}

	public void setMaterialGroupSpId(String materialGroupSpId) {
		this.materialGroupSpId = materialGroupSpId;
	}

	public String getRenderedId() {
		return renderedId;
	}

	public void setRenderedId(String renderedId) {
		this.renderedId = renderedId;
	}

	public String getSubHead() {
		return subHead;
	}

	public void setSubHead(String subHead) {
		this.subHead = subHead;
	}

	public String getServiceGroup() {
		return serviceGroup;
	}

	public void setServiceGroup(String serviceGroup) {
		this.serviceGroup = serviceGroup;
	}

	public String getSerName() {
		return serName;
	}

	public void setSerName(String serName) {
		this.serName = serName;
	}
	
	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}

	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}
	// Property accessors
	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public MasterDepartmentTbl getMasterDepartmentTbl() {
		return this.masterDepartmentTbl;
	}

	public void setMasterDepartmentTbl(MasterDepartmentTbl masterDepartmentTbl) {
		this.masterDepartmentTbl = masterDepartmentTbl;
	}

	public MasterDiscountTypeTbl getMasterDiscountTypeTbl() {
		return this.masterDiscountTypeTbl;
	}

	public void setMasterDiscountTypeTbl(
			MasterDiscountTypeTbl masterDiscountTypeTbl) {
		this.masterDiscountTypeTbl = masterDiscountTypeTbl;
	}

/*	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return this.masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}*/

	public DiscountHeaderTbl getDiscountHeaderTbl() {
		return this.discountHeaderTbl;
	}

	public void setDiscountHeaderTbl(DiscountHeaderTbl discountHeaderTbl) {
		this.discountHeaderTbl = discountHeaderTbl;
	}

	public Double getDiscountAmount() {
		return this.discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public Double getDiscountPercentage() {
		return this.discountPercentage;
	}

	public void setDiscountPercentage(Double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}

	public String getDiscountOn() {
		return this.discountOn;
	}

	public void setDiscountOn(String discountOn) {
		this.discountOn = discountOn;
	}

	public Double getDietBillAmount() {
		return DietBillAmount;
	}

	public void setDietBillAmount(Double dietBillAmount) {
		DietBillAmount = dietBillAmount;
	}

	public Double getBillAmount() {
		return BillAmount;
	}

	public void setBillAmount(Double billAmount) {
		BillAmount = billAmount;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}
	
	public String getMaterialServiceSpId() {
		return materialServiceSpId;
	}

	public void setMaterialServiceSpId(String materialServiceSpId) {
		this.materialServiceSpId = materialServiceSpId;
	}

	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return masterMaterialGroupSpTbl;
	}

	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public double getServicePrice() {
		return servicePrice;
	}

	public void setServicePrice(double servicePrice) {
		this.servicePrice = servicePrice;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public Double getPrevDiscAmount() {
		return prevDiscAmount;
	}

	public void setPrevDiscAmount(Double prevDiscAmount) {
		this.prevDiscAmount = prevDiscAmount;
	}

	public Integer getQuantity() {
		return Quantity;
	}

	public void setQuantity(Integer quantity) {
		Quantity = quantity;
	}

	public Integer getConfirmQuantity() {
		return ConfirmQuantity;
	}

	public void setConfirmQuantity(Integer confirmQuantity) {
		ConfirmQuantity = confirmQuantity;
	}

}