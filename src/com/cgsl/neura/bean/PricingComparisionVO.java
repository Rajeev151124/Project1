/*
 * Created on Feb 9, 2009
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
public class PricingComparisionVO extends ActionForm {
	
	private String materialID="";
	private String vendorID="";
	private double price = 0.0;
	private int rank=0;
	private String deliveryDate="";
	private boolean flag=false;
	
	

	/**
	 * @return
	 */
	public String getDeliveryDate() {
		return deliveryDate;
	}

	/**
	 * @return
	 */
	public String getMaterialID() {
		return materialID;
	}

	/**
	 * @return
	 */
	public double getPrice() {
		return price;
	}

	/**
	 * @return
	 */
	public int getRank() {
		return rank;
	}

	/**
	 * @return
	 */
	public String getVendorID() {
		return vendorID;
	}

	/**
	 * @param string
	 */
	public void setDeliveryDate(String string) {
		deliveryDate = string;
	}

	/**
	 * @param string
	 */
	public void setMaterialID(String string) {
		materialID = string;
	}

	/**
	 * @param d
	 */
	public void setPrice(double d) {
		price = d;
	}

	/**
	 * @param i
	 */
	public void setRank(int i) {
		rank = i;
	}

	/**
	 * @param string
	 */
	public void setVendorID(String string) {
		vendorID = string;
	}
	public String toString(){
		return "[("+this.materialID+")-("+this.vendorID+")-"+this.rank+"]";
	}

	/**
	 * @return
	 */
	public boolean isFlag() {
		return flag;
	}

	/**
	 * @param b
	 */
	public void setFlag(boolean b) {
		flag = b;
	}

}
