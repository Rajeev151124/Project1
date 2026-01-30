package com.cgsl.neura.bean;

import java.util.Date;

/**
 * SapLogsTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SapLogsTbl implements java.io.Serializable {

	// Fields

	private Long sapLogsId;
	private String uniqueId;
	private String episodeId;
	private String message;
	private String flag;
	private Date generatedDate;
	private MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl;
	

	// Property accessors

	public Long getSapLogsId() {
		return this.sapLogsId;
	}

	public void setSapLogsId(Long sapLogsId) {
		this.sapLogsId = sapLogsId;
	}

	public String getUniqueId() {
		return this.uniqueId;
	}

	public void setUniqueId(String uniqueId) {
		this.uniqueId = uniqueId;
	}

	public String getEpisodeId() {
		return this.episodeId;
	}

	public void setEpisodeId(String episodeId) {
		this.episodeId = episodeId;
	}

	public String getMessage() {
		return this.message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getFlag() {
		return this.flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public Date getGeneratedDate() {
		return this.generatedDate;
	}

	public void setGeneratedDate(Date generatedDate) {
		this.generatedDate = generatedDate;
	}

	public MsMatServiceHeaderSpTbl getMsMatServiceHeaderSpTbl() {
		return msMatServiceHeaderSpTbl;
	}

	public void setMsMatServiceHeaderSpTbl(
			MsMatServiceHeaderSpTbl msMatServiceHeaderSpTbl) {
		this.msMatServiceHeaderSpTbl = msMatServiceHeaderSpTbl;
	}

	
	
	
}