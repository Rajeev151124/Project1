package com.cgsl.neura.bean;

import java.util.Date;

import org.apache.struts.action.ActionForm;


/**
 * MealPlanTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class RylesTubeTbl extends ActionForm {

		// Fields
		private int rylesTubeId;
		private EpisodeDetailsTbl episodeDetailsTbl;
		private PatientDetailsTbl patientDetailsTbl;
		private String sixAmFeeds="";
		private String sixAmEnergy="";
		private String sixAmProtein="";
		private String eightAmFeeds="";
		private String eightAmEnergy="";
		private String eightAmProtein="";
		private String tenAmFeeds="";
		private String tenAmEnergy="";
		private String tenAmProtein="";
		private String twelvePmFeeds="";
		private String twelvePmEnergy="";
		private String twelvePmProtein="";
		private String twoPmFeeds="";
		private String twoPmEnergy="";
		private String twoPmProtein="";
		private String fourPmFeeds="";
		private String fourPmEnergy="";
		private String fourPmProtein="";
		private String sixPmFeeds="";
		private String sixPmEnergy="";
		private String sixPmProtein="";
		private String eightPmFeeds="";
		private String eightPmEnergy="";
		private String eightPmProtein="";
		private String tenPmFeeds="";
		private String tenPmEnergy="";
		private String tenPmProtein="";
		private String supplement=""; 
		private String totalEnergy="";
		private String totalProtein=""; 
		
		private Date generatedDate;
		private String generatedBy;
		private String signOff;
			
		public int getRylesTubeId() {
			return rylesTubeId;
		}
		public void setRylesTubeId(int rylesTubeId) {
			this.rylesTubeId = rylesTubeId;
		}
		public EpisodeDetailsTbl getEpisodeDetailsTbl() {
			return episodeDetailsTbl;
		}
		public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
			this.episodeDetailsTbl = episodeDetailsTbl;
		}
		public PatientDetailsTbl getPatientDetailsTbl() {
			return patientDetailsTbl;
		}
		public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
			this.patientDetailsTbl = patientDetailsTbl;
		}
		public String getSixAmFeeds() {
			return sixAmFeeds;
		}
		public void setSixAmFeeds(String sixAmFeeds) {
			this.sixAmFeeds = sixAmFeeds;
		}
		public String getSixAmEnergy() {
			return sixAmEnergy;
		}
		public void setSixAmEnergy(String sixAmEnergy) {
			this.sixAmEnergy = sixAmEnergy;
		}
		public String getSixAmProtein() {
			return sixAmProtein;
		}
		public void setSixAmProtein(String sixAmProtein) {
			this.sixAmProtein = sixAmProtein;
		}
		public String getEightAmFeeds() {
			return eightAmFeeds;
		}
		public void setEightAmFeeds(String eightAmFeeds) {
			this.eightAmFeeds = eightAmFeeds;
		}
		public String getEightAmEnergy() {
			return eightAmEnergy;
		}
		public void setEightAmEnergy(String eightAmEnergy) {
			this.eightAmEnergy = eightAmEnergy;
		}
		public String getEightAmProtein() {
			return eightAmProtein;
		}
		public void setEightAmProtein(String eightAmProtein) {
			this.eightAmProtein = eightAmProtein;
		}
		public String getTenAmFeeds() {
			return tenAmFeeds;
		}
		public void setTenAmFeeds(String tenAmFeeds) {
			this.tenAmFeeds = tenAmFeeds;
		}
		public String getTenAmEnergy() {
			return tenAmEnergy;
		}
		public void setTenAmEnergy(String tenAmEnergy) {
			this.tenAmEnergy = tenAmEnergy;
		}
		public String getTenAmProtein() {
			return tenAmProtein;
		}
		public void setTenAmProtein(String tenAmProtein) {
			this.tenAmProtein = tenAmProtein;
		}
		public String getTwelvePmFeeds() {
			return twelvePmFeeds;
		}
		public void setTwelvePmFeeds(String twelvePmFeeds) {
			this.twelvePmFeeds = twelvePmFeeds;
		}
		public String getTwelvePmEnergy() {
			return twelvePmEnergy;
		}
		public void setTwelvePmEnergy(String twelvePmEnergy) {
			this.twelvePmEnergy = twelvePmEnergy;
		}
		public String getTwelvePmProtein() {
			return twelvePmProtein;
		}
		public void setTwelvePmProtein(String twelvePmProtein) {
			this.twelvePmProtein = twelvePmProtein;
		}
		public String getTwoPmFeeds() {
			return twoPmFeeds;
		}
		public void setTwoPmFeeds(String twoPmFeeds) {
			this.twoPmFeeds = twoPmFeeds;
		}
		public String getTwoPmEnergy() {
			return twoPmEnergy;
		}
		public void setTwoPmEnergy(String twoPmEnergy) {
			this.twoPmEnergy = twoPmEnergy;
		}
		public String getTwoPmProtein() {
			return twoPmProtein;
		}
		public void setTwoPmProtein(String twoPmProtein) {
			this.twoPmProtein = twoPmProtein;
		}
		public String getFourPmFeeds() {
			return fourPmFeeds;
		}
		public void setFourPmFeeds(String fourPmFeeds) {
			this.fourPmFeeds = fourPmFeeds;
		}
		public String getFourPmEnergy() {
			return fourPmEnergy;
		}
		public void setFourPmEnergy(String fourPmEnergy) {
			this.fourPmEnergy = fourPmEnergy;
		}
		public String getFourPmProtein() {
			return fourPmProtein;
		}
		public void setFourPmProtein(String fourPmProtein) {
			this.fourPmProtein = fourPmProtein;
		}
		public String getSixPmFeeds() {
			return sixPmFeeds;
		}
		public void setSixPmFeeds(String sixPmFeeds) {
			this.sixPmFeeds = sixPmFeeds;
		}
		public String getSixPmEnergy() {
			return sixPmEnergy;
		}
		public void setSixPmEnergy(String sixPmEnergy) {
			this.sixPmEnergy = sixPmEnergy;
		}
		public String getSixPmProtein() {
			return sixPmProtein;
		}
		public void setSixPmProtein(String sixPmProtein) {
			this.sixPmProtein = sixPmProtein;
		}
		public String getEightPmFeeds() {
			return eightPmFeeds;
		}
		public void setEightPmFeeds(String eightPmFeeds) {
			this.eightPmFeeds = eightPmFeeds;
		}
		public String getEightPmEnergy() {
			return eightPmEnergy;
		}
		public void setEightPmEnergy(String eightPmEnergy) {
			this.eightPmEnergy = eightPmEnergy;
		}
		public String getEightPmProtein() {
			return eightPmProtein;
		}
		public void setEightPmProtein(String eightPmProtein) {
			this.eightPmProtein = eightPmProtein;
		}
		public String getTenPmFeeds() {
			return tenPmFeeds;
		}
		public void setTenPmFeeds(String tenPmFeeds) {
			this.tenPmFeeds = tenPmFeeds;
		}
		public String getTenPmEnergy() {
			return tenPmEnergy;
		}
		public void setTenPmEnergy(String tenPmEnergy) {
			this.tenPmEnergy = tenPmEnergy;
		}
		public String getTenPmProtein() {
			return tenPmProtein;
		}
		public void setTenPmProtein(String tenPmProtein) {
			this.tenPmProtein = tenPmProtein;
		}
		public String getSupplement() {
			return supplement;
		}
		public void setSupplement(String supplement) {
			this.supplement = supplement;
		}
		public String getTotalEnergy() {
			return totalEnergy;
		}
		public void setTotalEnergy(String totalEnergy) {
			this.totalEnergy = totalEnergy;
		}
		public String getTotalProtein() {
			return totalProtein;
		}
		public void setTotalProtein(String totalProtein) {
			this.totalProtein = totalProtein;
		}
		public Date getGeneratedDate() {
			return generatedDate;
		}
		public void setGeneratedDate(Date generatedDate) {
			this.generatedDate = generatedDate;
		}
		public String getGeneratedBy() {
			return generatedBy;
		}
		public void setGeneratedBy(String generatedBy) {
			this.generatedBy = generatedBy;
		}
		public String getSignOff() {
			return signOff;
		}
		public void setSignOff(String signOff) {
			this.signOff = signOff;
		}
			
}