package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class HsnGstMappingTbl extends ActionForm {

	
	private Integer hsnGstId;		
	private MasterHsnGroupTbl masterHsnGroupTbl;
	private MasterGstTaxTbl MasterSgstTaxTbl;
	private MasterGstTaxTbl MasterCgstTaxTbl;
	private MasterGstTaxTbl MasterIgstTaxTbl;
	
	public Integer getHsnGstId() {
		return hsnGstId;
	}
	public void setHsnGstId(Integer hsnGstId) {
		this.hsnGstId = hsnGstId;
	}
	public MasterHsnGroupTbl getMasterHsnGroupTbl() {
		return masterHsnGroupTbl;
	}
	public void setMasterHsnGroupTbl(MasterHsnGroupTbl masterHsnGroupTbl) {
		this.masterHsnGroupTbl = masterHsnGroupTbl;
	}
	/*public Integer getSgst() {
		return sgst;
	}
	public void setSgst(Integer sgst) {
		this.sgst = sgst;
	}
	public Integer getCgst() {
		return cgst;
	}
	public void setCgst(Integer cgst) {
		this.cgst = cgst;
	}
	public Integer getIgst() {
		return igst;
	}
	public void setIgst(Integer igst) {
		this.igst = igst;
	}*/
	
	public MasterGstTaxTbl getMasterSgstTaxTbl() {
		return MasterSgstTaxTbl;
	}
	public void setMasterSgstTaxTbl(MasterGstTaxTbl masterSgstTaxTbl) {
		MasterSgstTaxTbl = masterSgstTaxTbl;
	}
	public MasterGstTaxTbl getMasterCgstTaxTbl() {
		return MasterCgstTaxTbl;
	}
	public void setMasterCgstTaxTbl(MasterGstTaxTbl masterCgstTaxTbl) {
		MasterCgstTaxTbl = masterCgstTaxTbl;
	}
	public MasterGstTaxTbl getMasterIgstTaxTbl() {
		return MasterIgstTaxTbl;
	}
	public void setMasterIgstTaxTbl(MasterGstTaxTbl masterIgstTaxTbl) {
		MasterIgstTaxTbl = masterIgstTaxTbl;
	}
	
	
	

}
