package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MsPriceControlTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class MsPriceControlTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private Double movingPrice;
	private Double standardPrice;
	private String priceUnit;
	private String priceControl;
	private MsValuationClassSpTbl msValuationClassSpTbl;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	public Double getMovingPrice() {
		return movingPrice;
	}
	public void setMovingPrice(Double movingPrice) {
		this.movingPrice = movingPrice;
	}
	public Double getStandardPrice() {
		return standardPrice;
	}
	public void setStandardPrice(Double standardPrice) {
		this.standardPrice = standardPrice;
	}
	public String getPriceUnit() {
		return priceUnit;
	}
	public void setPriceUnit(String priceUnit) {
		this.priceUnit = priceUnit;
	}
	public String getPriceControl() {
		return priceControl;
	}
	public void setPriceControl(String priceControl) {
		this.priceControl = priceControl;
	}
	public MsValuationClassSpTbl getMsValuationClassSpTbl() {
		return msValuationClassSpTbl;
	}
	public void setMsValuationClassSpTbl(MsValuationClassSpTbl msValuationClassSpTbl) {
		this.msValuationClassSpTbl = msValuationClassSpTbl;
	}
	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}
	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	
}