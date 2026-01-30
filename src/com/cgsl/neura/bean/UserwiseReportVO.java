package com.cgsl.neura.bean;

import java.io.Serializable;

public class UserwiseReportVO implements Serializable,Cloneable {
	private String userName;
	private int  countInvoice;
	private double totalCollection;
	private double cash;
	private double creditCard;
	private double debitCard;
	private double cheque;
	private double neft;
	private double deposit;
	private double cashRefund;	
	private double chequeRefund;
	private double QRCODE;
	private double BharatPe;
	private double onlineRefund;
	
	
	
	
	public double getOnlineRefund() {
		return onlineRefund;
	}
	public void setOnlineRefund(double onlineRefund) {
		this.onlineRefund = onlineRefund;
	}
	public double getQRCODE() {
		return QRCODE;
	}
	public void setQRCODE(double qRCODE) {
		QRCODE = qRCODE;
	}
	public double getBharatPe() {
		return BharatPe;
	}
	public void setBharatPe(double bharatPe) {
		BharatPe = bharatPe;
	}
	public double getChequeRefund() {
		return chequeRefund;
	}
	public void setChequeRefund(double chequeRefund) {
		this.chequeRefund = chequeRefund;
	}
	private double netCollection;
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public int getCountInvoice() {
		return countInvoice;
	}
	public void setCountInvoice(int countInvoice) {
		this.countInvoice = countInvoice;
	}
	public double getTotalCollection() {
		return totalCollection;
	}
	public void setTotalCollection(double totalCollection) {
		this.totalCollection = totalCollection;
	}
	public double getCash() {
		return cash;
	}
	public void setCash(double cash) {
		this.cash = cash;
	}
	public double getCreditCard() {
		return creditCard;
	}
	public void setCreditCard(double creditCard) {
		this.creditCard = creditCard;
	}
	public double getDebitCard() {
		return debitCard;
	}
	public void setDebitCard(double debitCard) {
		this.debitCard = debitCard;
	}
	public double getCheque() {
		return cheque;
	}
	public void setCheque(double cheque) {
		this.cheque = cheque;
	}
	public double getNeft() {
		return neft;
	}
	public void setNeft(double neft) {
		this.neft = neft;
	}
	public double getDeposit() {
		return deposit;
	}
	public void setDeposit(double deposit) {
		this.deposit = deposit;
	}
	public double getCashRefund() {
		return cashRefund;
	}
	public void setCashRefund(double cashRefund) {
		this.cashRefund = cashRefund;
	}
	public double getNetCollection() {
		return netCollection;
	}
	public void setNetCollection(double netCollection) {
		this.netCollection = netCollection;
	}	
}
