package com.cgsl.neura.bean;

import java.util.Date;
	



import org.apache.struts.action.ActionForm;

	public class BMWFloorwiseHeaderTbl extends ActionForm {

		// Fields
		private Integer bmwId;
		private MasterFloorTbl masterFloorTbl;
		//private MasterRateTypeTbl masterRateTypeTbl;
		private MasterNursingStationTbl masterNursingStationTbl;
		private MasterRateTypeTbl masterRateTypeTbl;
		private Byte cancelFlag;
		public MasterNursingStationTbl getMasterNursingStationTbl() {
			return masterNursingStationTbl;
		}
		public void setMasterNursingStationTbl(
				MasterNursingStationTbl masterNursingStationTbl) {
			this.masterNursingStationTbl = masterNursingStationTbl;
		}
		private String generatedBy;
		private Date generatedDateTime;
		private String cancelBy;
		private Date cancelDateTime;
		private String remarks;
		private Byte acknowledgedFlag;
		private String acknowledgedBy;
		private Date acknowledgedDateTime;
		
		
		public Integer getBmwId() {
			return bmwId;
		}
		public void setBmwId(Integer bmwId) {
			this.bmwId = bmwId;
		}
		public MasterFloorTbl getMasterFloorTbl() {
			return masterFloorTbl;
		}
		public void setMasterFloorTbl(MasterFloorTbl masterFloorTbl) {
			this.masterFloorTbl = masterFloorTbl;
		}
		/*public MasterRateTypeTbl getMasterRateTypeTbl() {
			return masterRateTypeTbl;
		}
		public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
			this.masterRateTypeTbl = masterRateTypeTbl;
		}*/
		public Byte getCancelFlag() {
			return cancelFlag;
		}
		public void setCancelFlag(Byte cancelFlag) {
			this.cancelFlag = cancelFlag;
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
		public String getCancelBy() {
			return cancelBy;
		}
		public void setCancelBy(String cancelBy) {
			this.cancelBy = cancelBy;
		}
		public Date getCancelDateTime() {
			return cancelDateTime;
		}
		public void setCancelDateTime(Date cancelDateTime) {
			this.cancelDateTime = cancelDateTime;
		}
		public String getRemarks() {
			return remarks;
		}
		public void setRemarks(String remarks) {
			this.remarks = remarks;
		}
		public Byte getAcknowledgedFlag() {
			return acknowledgedFlag;
		}
		public void setAcknowledgedFlag(Byte acknowledgedFlag) {
			this.acknowledgedFlag = acknowledgedFlag;
		}
		public String getAcknowledgedBy() {
			return acknowledgedBy;
		}
		public void setAcknowledgedBy(String acknowledgedBy) {
			this.acknowledgedBy = acknowledgedBy;
		}
		public Date getAcknowledgedDateTime() {
			return acknowledgedDateTime;
		}
		public void setAcknowledgedDateTime(Date acknowledgedDateTime) {
			this.acknowledgedDateTime = acknowledgedDateTime;
		}
		public MasterRateTypeTbl getMasterRateTypeTbl() {
			return masterRateTypeTbl;
		}
		public void setMasterRateTypeTbl(MasterRateTypeTbl masterRateTypeTbl) {
			this.masterRateTypeTbl = masterRateTypeTbl;
		}
		
	}
	
