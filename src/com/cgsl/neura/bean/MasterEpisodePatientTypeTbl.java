package com.cgsl.neura.bean;

import org.hibernate.type.IntegerType;

public class MasterEpisodePatientTypeTbl {
	
	
	private Integer episodeTypeId;
	private String episodeTypeDesc;
	private String encounterType;
	private int activeflag;
	
	
	
	
	
	public Integer getEpisodeTypeId() {
		return episodeTypeId;
	}
	public void setEpisodeTypeId(Integer episodeTypeId) {
		this.episodeTypeId = episodeTypeId;
	}
	public String getEpisodeTypeDesc() {
		return episodeTypeDesc;
	}
	public void setEpisodeTypeDesc(String episodeTypeDesc) {
		this.episodeTypeDesc = episodeTypeDesc;
	}
	public String getEncounterType() {
		return encounterType;
	}
	public void setEncounterType(String encounterType) {
		this.encounterType = encounterType;
	}
	public int getActiveflag() {
		return activeflag;
	}
	public void setActiveflag(int activeflag) {
		this.activeflag = activeflag;
	}
	
	
	

}
