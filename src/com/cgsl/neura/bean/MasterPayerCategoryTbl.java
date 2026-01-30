package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class MasterPayerCategoryTbl extends ActionForm implements java.io.Serializable  {
	   // Fields

		private Integer payerCategoryId;
		private String payerCategoryDesc;
		private String payerCategoryCode;

		// Constructors
		
		/** default constructor */
		public MasterPayerCategoryTbl() {
		}

		/** minimal constructor */
		public MasterPayerCategoryTbl(int payerCategoryId) {
			this.payerCategoryId = payerCategoryId;
		}

		/** full constructor */
		public MasterPayerCategoryTbl(int payerCategoryId, String payerCategoryDesc) {
			this.payerCategoryId = payerCategoryId;
			this.payerCategoryDesc = payerCategoryDesc;
		}

		// Property accessors
		
		public Integer getPayerCategoryId() {
			return payerCategoryId;
		}

		public void setPayerCategoryId(Integer payerCategoryId) {
			this.payerCategoryId = payerCategoryId;
		}
		
		public String getPayerCategoryDesc() {
			return payerCategoryDesc;
		}

		public void setPayerCategoryDesc(String payerCategoryDesc) {
			this.payerCategoryDesc = payerCategoryDesc;
		}

		public String getPayerCategoryCode() {
			return payerCategoryCode;
		}

		public void setPayerCategoryCode(String payerCategoryCode) {
			this.payerCategoryCode = payerCategoryCode;
		}

		
		
}
