package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;

public class ReOrderLevelTbl extends ActionForm  {
	
		// Fields
		private Integer reOrderLevelId;
		private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
		private MasterStoreTbl masterStoreTbl;
		private Integer minQty;
		private Integer maxQty;
		private Date fromDate;
		private Date toDate;
		private String generatedBy;
		private Date generatedDateTime;
		private String updatedBy;
		private Date updatedDateTime;
		private String deleteFlag;
		
		public String getDeleteFlag() {
			return deleteFlag;
		}
		public void setDeleteFlag(String deleteFlag) {
			this.deleteFlag = deleteFlag;
		}
		public Integer getReOrderLevelId() {
			return reOrderLevelId;
		}
		public void setReOrderLevelId(Integer reOrderLevelId) {
			this.reOrderLevelId = reOrderLevelId;
		}
		public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
			return msMatServiceHeaderSpTbl;
		}
		public void setMsMatServiceHeaderSpTbl(
				MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
			this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
		}
		public MasterStoreTbl getMasterStoreTbl() {
			return masterStoreTbl;
		}
		public void setMasterStoreTbl(MasterStoreTbl masterStoreTbl) {
			this.masterStoreTbl = masterStoreTbl;
		}
		public Integer getMinQty() {
			return minQty;
		}
		public void setMinQty(Integer minQty) {
			this.minQty = minQty;
		}
		public Integer getMaxQty() {
			return maxQty;
		}
		public void setMaxQty(Integer maxQty) {
			this.maxQty = maxQty;
		}
		public Date getFromDate() {
			return fromDate;
		}
		public void setFromDate(Date fromDate) {
			this.fromDate = fromDate;
		}
		public Date getToDate() {
			return toDate;
		}
		public void setToDate(Date toDate) {
			this.toDate = toDate;
		}
		public String getGeneratedBy() {
			return generatedBy;
		}
		public void setGeneratedBy(String generatedBy) {
			this.generatedBy = generatedBy;
		}
		public Date getGeneratedDateTime() {
			return generatedDateTime;
		}
		public void setGeneratedDateTime(Date generatedDateTime) {
			this.generatedDateTime = generatedDateTime;
		}
		public String getUpdatedBy() {
			return updatedBy;
		}
		public void setUpdatedBy(String updatedBy) {
			this.updatedBy = updatedBy;
		}
		public Date getUpdatedDateTime() {
			return updatedDateTime;
		}
		public void setUpdatedDateTime(Date updatedDateTime) {
			this.updatedDateTime = updatedDateTime;
		}
}
