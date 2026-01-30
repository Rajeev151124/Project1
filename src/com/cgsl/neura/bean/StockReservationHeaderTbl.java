package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * StockReservationHeaderTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class StockReservationHeaderTbl extends ActionForm  implements java.io.Serializable {

	// Fields

	private String reservationId;
	private EpisodeDetailsTbl episodeDetailsTbl;
	/*private MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl;*/
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	private MasterMaterialGroupSpTbl masterMaterialGroupSpTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private Date generatedDate;
	private String generatedBy;
	private Date generatedTime;
	private Set stockReservationItemTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public StockReservationHeaderTbl() {
	}

	/** full constructor */
	public StockReservationHeaderTbl(EpisodeDetailsTbl episodeDetailsTbl,
			/*MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl,*/
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl,
			PatientDetailsTbl patientDetailsTbl, Date generatedDate,
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl,
			String generatedBy, Date generatedTime, Set stockReservationItemTbls) {
		this.episodeDetailsTbl = episodeDetailsTbl;
		/*this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;*/
		this.masterMaterialGroupSpTbl=masterMaterialGroupSpTbl;
		this.msMatServiceHeaderSpTbl=msMatServiceHeaderSpTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.generatedDate = generatedDate;
		this.generatedBy = generatedBy;
		this.generatedTime = generatedTime;
		this.stockReservationItemTbls = stockReservationItemTbls;
	}

	// Property accessors

	public MasterMaterialGroupSpTbl getMasterMaterialGroupSpTbl() {
		return masterMaterialGroupSpTbl;
	}

	public void setMasterMaterialGroupSpTbl(
			MasterMaterialGroupSpTbl masterMaterialGroupSpTbl) {
		this.masterMaterialGroupSpTbl = masterMaterialGroupSpTbl;
	}

	public String getReservationId() {
		return this.reservationId;
	}

	public void setReservationId(String reservationId) {
		this.reservationId = reservationId;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	/*public MasterServiceMaterialGroupTbl getMasterServiceMaterialGroupTbl() {
		return this.masterServiceMaterialGroupTbl;
	}

	public void setMasterServiceMaterialGroupTbl(
			MasterServiceMaterialGroupTbl masterServiceMaterialGroupTbl) {
		this.masterServiceMaterialGroupTbl = masterServiceMaterialGroupTbl;
	}*/

	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public String getGeneratedBy() {
		return this.generatedBy;
	}

	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}

	public Date getGeneratedTime() {
		return this.generatedTime;
	}

	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}

	public Set getStockReservationItemTbls() {
		return this.stockReservationItemTbls;
	}

	public void setStockReservationItemTbls(Set stockReservationItemTbls) {
		this.stockReservationItemTbls = stockReservationItemTbls;
	}

}