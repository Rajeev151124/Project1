
package com.cgsl.neura.bean;

import java.io.Serializable;

import org.apache.struts.action.ActionForm;

public class DsRefundScrollVO implements Serializable,Cloneable{
	
	private String userName;
	private Double totAmt;
	private Double cash;
	private Double debitCard;
	private Double creditCard;
	private Double cheque;
	private Double dpst;
	private Double neft;
	private Double grosstotAmt;
	private Double grandCash;
	private Double grossDebit;
	private Double grossCredit;
	private Double grossCheque;
	private Double grossNeft;
	private Double grossDpst;
	private Double grandCard;
	private Double grandChque;
	private String dspt;
	
	
	
	
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public Double getTotAmt() {
		return totAmt;
	}
	public void setTotAmt(Double totAmt) {
		this.totAmt = totAmt;
	}
	public Double getCash() {
		return cash;
	}
	public void setCash(Double cash) {
		this.cash = cash;
	}
	public Double getDebitCard() {
		return debitCard;
	}
	public void setDebitCard(Double debitCard) {
		this.debitCard = debitCard;
	}
	public Double getCreditCard() {
		return creditCard;
	}
	public void setCreditCard(Double creditCard) {
		this.creditCard = creditCard;
	}
	public Double getCheque() {
		return cheque;
	}
	public void setCheque(Double cheque) {
		this.cheque = cheque;
	}
	public Double getDpst() {
		return dpst;
	}
	public void setDpst(Double dpst) {
		this.dpst = dpst;
	}
	public Double getNeft() {
		return neft;
	}
	public void setNeft(Double neft) {
		this.neft = neft;
	}
	public Double getGrosstotAmt() {
		return grosstotAmt;
	}
	public void setGrosstotAmt(Double grosstotAmt) {
		this.grosstotAmt = grosstotAmt;
	}
	public Double getGrandCash() {
		return grandCash;
	}
	public void setGrandCash(Double grandCash) {
		this.grandCash = grandCash;
	}
	public Double getGrossDebit() {
		return grossDebit;
	}
	public void setGrossDebit(Double grossDebit) {
		this.grossDebit = grossDebit;
	}
	public Double getGrossCredit() {
		return grossCredit;
	}
	public void setGrossCredit(Double grossCredit) {
		this.grossCredit = grossCredit;
	}
	public Double getGrossCheque() {
		return grossCheque;
	}
	public void setGrossCheque(Double grossCheque) {
		this.grossCheque = grossCheque;
	}
	public Double getGrossNeft() {
		return grossNeft;
	}
	public void setGrossNeft(Double grossNeft) {
		this.grossNeft = grossNeft;
	}
	public Double getGrossDpst() {
		return grossDpst;
	}
	public void setGrossDpst(Double grossDpst) {
		this.grossDpst = grossDpst;
	}
	public Double getGrandCard() {
		return grandCard;
	}
	public void setGrandCard(Double grandCard) {
		this.grandCard = grandCard;
	}
	public Double getGrandChque() {
		return grandChque;
	}
	public void setGrandChque(Double grandChque) {
		this.grandChque = grandChque;
	}
	public String getDspt() {
		return dspt;
	}
	public void setDspt(String dspt) {
		this.dspt = dspt;
	}
	
	
	
}
