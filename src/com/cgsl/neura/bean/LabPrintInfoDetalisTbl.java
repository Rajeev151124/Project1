package com.cgsl.neura.bean;

import java.sql.Timestamp;
import java.util.Date;

import org.apache.struts.action.ActionForm;

/**
 * RtFractionIssueDetalisTbl entity. @author MyEclipse Persistence Tools
 */

public class LabPrintInfoDetalisTbl extends ActionForm {

	// Fields

	private Integer labprintid;
	private PatientDetailsTbl patientDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	private Date printtime;
	private String printby;
	public Integer getLabprintid() {
		return labprintid;
	}
	public void setLabprintid(Integer labprintid) {
		this.labprintid = labprintid;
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
	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return episodeServiceRenderedTbl;
	}
	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}
	public Date getPrinttime() {
		return printtime;
	}
	public void setPrinttime(Date printtime) {
		this.printtime = printtime;
	}
	public String getPrintby() {
		return printby;
	}
	public void setPrintby(String printby) {
		this.printby = printby;
	}
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}