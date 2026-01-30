package com.cgsl.neura.bean;
import java.util.Date;

import org.apache.struts.action.ActionForm;
/**
 * BookBedMultiLocationTbl  entity.
 * 
 * @author MyEclipse Persistence Tools
 */
public class BookBedMultiLocationTbl   extends ActionForm implements java.io.Serializable {

	// Fields
	private Long bookBedMultiId;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private MasterBedTbl	masterBedTbl;
	private MasterFloorTbl	masterFloorTbl;
	private String generatedBy;
	private Date generatedTime;
	public Long getBookBedMultiId() {
		return bookBedMultiId;
	}
	public void setBookBedMultiId(Long bookBedMultiId) {
		this.bookBedMultiId = bookBedMultiId;
	}
	public String getGeneratedBy() {
		return generatedBy;
	}
	public void setGeneratedBy(String generatedBy) {
		this.generatedBy = generatedBy;
	}
	public Date getGeneratedTime() {
		return generatedTime;
	}
	public void setGeneratedTime(Date generatedTime) {
		this.generatedTime = generatedTime;
	}
	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}
	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}
	public MasterBedTbl getMasterBedTbl() {
		return masterBedTbl;
	}
	public void setMasterBedTbl(MasterBedTbl masterBedTbl) {
		this.masterBedTbl = masterBedTbl;
	}
	public MasterFloorTbl getMasterFloorTbl() {
		return masterFloorTbl;
	}
	public void setMasterFloorTbl(MasterFloorTbl masterFloorTbl) {
		this.masterFloorTbl = masterFloorTbl;
	}
}