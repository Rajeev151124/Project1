package com.cgsl.neura.bean;

import java.util.Date;
	





import org.apache.struts.action.ActionForm;

	public class AncNoteHeaderTbl extends ActionForm {

		// Fields
		private Integer ancNoteHeadId;
		private PatientDetailsTbl patientDetailsTbl;
		private EpisodeDetailsTbl episodeDetailsTbl;
		private MasterLocationTbl masterLocationTbl;
		private Date lmpDate;
		private Date edDate;
		private String obstHistory;
		private String signOff;
		private String pregnancy;
		private Date tt1;
		private Date tt2;
		
		public String getSignOff() {
			return signOff;
		}
		public void setSignOff(String signOff) {
			this.signOff = signOff;
		}
		private String generatedBy;
		private Date generatedDate;
		public Integer getAncNoteHeadId() {
			return ancNoteHeadId;
		}
		public void setAncNoteHeadId(Integer ancNoteHeadId) {
			this.ancNoteHeadId = ancNoteHeadId;
		}
		public PatientDetailsTbl getPatientDetailsTbl() {
			return patientDetailsTbl;
		}
		public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
			this.patientDetailsTbl = patientDetailsTbl;
		}
		public EpisodeDetailsTbl getEpisodeDetailsTbl() {
			return episodeDetailsTbl;
		}
		public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
			this.episodeDetailsTbl = episodeDetailsTbl;
		}
		public Date getLmpDate() {
			return lmpDate;
		}
		public void setLmpDate(Date lmpDate) {
			this.lmpDate = lmpDate;
		}
		public Date getEdDate() {
			return edDate;
		}
		public void setEdDate(Date edDate) {
			this.edDate = edDate;
		}
		public String getObstHistory() {
			return obstHistory;
		}
		public void setObstHistory(String obstHistory) {
			this.obstHistory = obstHistory;
		}
		public String getGeneratedBy() {
			return generatedBy;
		}
		public void setGeneratedBy(String generatedBy) {
			this.generatedBy = generatedBy;
		}
		public Date getGeneratedDate() {
			return generatedDate;
		}
		public void setGeneratedDate(Date generatedDate) {
			this.generatedDate = generatedDate;
		}
		public Date getGeneratedTime() {
			return generatedTime;
		}
		public void setGeneratedTime(Date generatedTime) {
			this.generatedTime = generatedTime;
		}
		private Date generatedTime;

		public String getPregnancy() {
			return pregnancy;
		}
		public void setPregnancy(String pregnancy) {
			this.pregnancy = pregnancy;
		}
		public Date getTt1() {
			return tt1;
		}
		public void setTt1(Date tt1) {
			this.tt1 = tt1;
		}
		public Date getTt2() {
			return tt2;
		}
		public void setTt2(Date tt2) {
			this.tt2 = tt2;
		}
		public MasterLocationTbl getMasterLocationTbl() {
			return masterLocationTbl;
		}
		public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
			this.masterLocationTbl = masterLocationTbl;
		}
		
	}
	