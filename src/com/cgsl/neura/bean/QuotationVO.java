/*
 * Created on Oct 4, 2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
public class QuotationVO extends ActionForm {
	
	private String prid="";
	private String vendorid="";
	private String materialid="";
	private String price="";
	private String lineItem="";
	private String fromprid="";
	private String toprid="";
	private String fromrfqid = "";
	private String torfqid = "";
	private String DeliveryDate = "";
	private String collectiveNo = "";

	/**
	 * @return
	 */
	public String getMaterialid() {
		return materialid;
	}

	/**
	 * @return
	 */
	public String getPrice() {
		return price;
	}

	/**
	 * @return
	 */
	public String getPrid() {
		return prid;
	}

	/**
	 * @return
	 */
	public String getVendorid() {
		return vendorid;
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
	public void setPrice(String string) {
		price = string;
	}

	/**
	 * @param string
	 */
	public void setPrid(String string) {
		prid = string;
	}

	/**
	 * @param string
	 */
	public void setVendorid(String string) {
		vendorid = string;
	}

	/**
	 * @return
	 */
	public String getLineItem() {
		return lineItem;
	}

	/**
	 * @param string
	 */
	public void setLineItem(String string) {
		lineItem = string;
	}

	/**
	 * @return
	 */
	public String getFromprid() {
		return fromprid;
	}

	/**
	 * @return
	 */
	public String getToprid() {
		return toprid;
	}

	/**
	 * @param string
	 */
	public void setFromprid(String string) {
		fromprid = string;
	}

	/**
	 * @param string
	 */
	public void setToprid(String string) {
		toprid = string;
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
	public String getFromrfqid() {
		return fromrfqid;
	}

	/**
	 * @return
	 */
	public String getTorfqid() {
		return torfqid;
	}

	/**
	 * @param string
	 */
	public void setFromrfqid(String string) {
		fromrfqid = string;
	}

	/**
	 * @param string
	 */
	public void setTorfqid(String string) {
		torfqid = string;
	}

	/**
	 * @return
	 */
	public String getCollectiveNo() {
		return collectiveNo;
	}

	/**
	 * @param string
	 */
	public void setCollectiveNo(String string) {
		collectiveNo = string;
	}

}
