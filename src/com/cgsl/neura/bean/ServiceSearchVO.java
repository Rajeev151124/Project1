package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
public class ServiceSearchVO extends ActionForm{
	
	private String po_id="";
	
	private int lineItemNo=0;
	
	private String materialid="";
	private String matdesc="";
	private int quantity=0;
	private String uomid="";
	private String uomdesc="";
	private double grossprice=0;
	
	
	
	
	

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
	public String getPo_id() {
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
