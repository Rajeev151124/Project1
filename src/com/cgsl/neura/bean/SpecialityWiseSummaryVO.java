
package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.ArrayList;

public class SpecialityWiseSummaryVO implements Serializable {
	
	private String serviceGroupName="";
	private String serviceGroupCode="";
	private ArrayList opBillCountList;
	private double opBillAmt=0.00;
	private double opDiscountAmount=0.00;
	private double opCancelledAmount=0.00;
	private ArrayList ipBillCountList;
	private double ipBillAmt=0.00;
	private double ipDiscountAmount=0.00;
	private double ipCancelledAmount=0.00;
	public String getServiceGroupName() {
		return serviceGroupName;
	}
	public void setServiceGroupName(String serviceGroupName) {
		this.serviceGroupName = serviceGroupName;
	}
	public String getServiceGroupCode() {
		return serviceGroupCode;
	}
	public void setServiceGroupCode(String serviceGroupCode) {
		this.serviceGroupCode = serviceGroupCode;
	}
	public ArrayList getOpBillCountList() {
		return opBillCountList;
	}
	public void setOpBillCountList(ArrayList opBillCountList) {
		this.opBillCountList = opBillCountList;
	}
	public double getOpBillAmt() {
		return opBillAmt;
	}
	public void setOpBillAmt(double opBillAmt) {
		this.opBillAmt = opBillAmt;
	}
	public double getOpDiscountAmount() {
		return opDiscountAmount;
	}
	public void setOpDiscountAmount(double opDiscountAmount) {
		this.opDiscountAmount = opDiscountAmount;
	}
	public double getOpCancelledAmount() {
		return opCancelledAmount;
	}
	public void setOpCancelledAmount(double opCancelledAmount) {
		this.opCancelledAmount = opCancelledAmount;
	}
	public ArrayList getIpBillCountList() {
		return ipBillCountList;
	}
	public void setIpBillCountList(ArrayList ipBillCountList) {
		this.ipBillCountList = ipBillCountList;
	}
	public double getIpBillAmt() {
		return ipBillAmt;
	}
	public void setIpBillAmt(double ipBillAmt) {
		this.ipBillAmt = ipBillAmt;
	}
	public double getIpDiscountAmount() {
		return ipDiscountAmount;
	}
	public void setIpDiscountAmount(double ipDiscountAmount) {
		this.ipDiscountAmount = ipDiscountAmount;
	}
	public double getIpCancelledAmount() {
		return ipCancelledAmount;
	}
	public void setIpCancelledAmount(double ipCancelledAmount) {
		this.ipCancelledAmount = ipCancelledAmount;
	}
}
