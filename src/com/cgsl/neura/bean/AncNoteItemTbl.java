package com.cgsl.neura.bean;

import java.util.Date;
	







import org.apache.struts.action.ActionForm;

	public class AncNoteItemTbl extends ActionForm {

		// Fields
		private Integer ancNoteItemId;
		private AncNoteHeaderTbl ancNoteHeaderTbl;
		private EpisodeDetailsTbl episodeDetailsTbl;
		private MasterLocationTbl masterLocationTbl;
		private Date ancDate;
		private String ancWt;
		private String ancBp;
		private String ancPallor;
		private String gestationalAge;
		private String usg;
		private String clinically;
		private String fhs;
		private String pp;
		private String fm;
		private String adv;
		private String generatedBy;
		private Date generatedDate;
		private Date generatedTime;
		private String pregnancy;
		
		public Integer getAncNoteItemId() {
			return ancNoteItemId;
		}
		public void setAncNoteItemId(Integer ancNoteItemId) {
			this.ancNoteItemId = ancNoteItemId;
		}
		public AncNoteHeaderTbl getAncNoteHeaderTbl() {
			return ancNoteHeaderTbl;
		}
		public void setAncNoteHeaderTbl(AncNoteHeaderTbl ancNoteHeaderTbl) {
			this.ancNoteHeaderTbl = ancNoteHeaderTbl;
		}
		public Date getAncDate() {
			return ancDate;
		}
		public void setAncDate(Date ancDate) {
			this.ancDate = ancDate;
		}
		public String getAncWt() {
			return ancWt;
		}
		public void setAncWt(String ancWt) {
			this.ancWt = ancWt;
		}
		public String getAncBp() {
			return ancBp;
		}
		public void setAncBp(String ancBp) {
			this.ancBp = ancBp;
		}
		public String getAncPallor() {
			return ancPallor;
		}
		public void setAncPallor(String ancPallor) {
			this.ancPallor = ancPallor;
		}
		public String getGestationalAge() {
			return gestationalAge;
		}
		public void setGestationalAge(String gestationalAge) {
			this.gestationalAge = gestationalAge;
		}
		public String getUsg() {
			return usg;
		}
		public void setUsg(String usg) {
			this.usg = usg;
		}
		public String getClinically() {
			return clinically;
		}
		public void setClinically(String clinically) {
			this.clinically = clinically;
		}
		public String getFhs() {
			return fhs;
		}
		public void setFhs(String fhs) {
			this.fhs = fhs;
		}
		public String getPp() {
			return pp;
		}
		public void setPp(String pp) {
			this.pp = pp;
		}
		public String getFm() {
			return fm;
		}
		public void setFm(String fm) {
			this.fm = fm;
		}
		public String getAdv() {
			return adv;
		}
		public void setAdv(String adv) {
			this.adv = adv;
		}
		public EpisodeDetailsTbl getEpisodeDetailsTbl() {
			return episodeDetailsTbl;
		}
		public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
			this.episodeDetailsTbl = episodeDetailsTbl;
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
		public String getPregnancy() {
			return pregnancy;
		}
		public void setPregnancy(String pregnancy) {
			this.pregnancy = pregnancy;
		}
		public MasterLocationTbl getMasterLocationTbl() {
			return masterLocationTbl;
		}
		public void setMasterLocationTbl(MasterLocationTbl masterLocationTbl) {
			this.masterLocationTbl = masterLocationTbl;
		}
		
	}