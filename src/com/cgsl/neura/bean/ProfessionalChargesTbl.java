package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class ProfessionalChargesTbl extends ActionForm {


	//private static final long serialVersionUID = 1L;
	//private static final long serialVersionUID = 6463812487215164952L;
	private int profchargeid;
	private PatientDetailsTbl patientDetailsTbl;
	private EmpDetailsTbl empDetailsTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EpisodeServiceRenderedTbl episodeServiceRenderedTbl;
	
	
	
	public int getProfchargeid() {
		return profchargeid;
	}
	public void setProfchargeid(int profchargeid) {
		this.profchargeid = profchargeid;
	}
	public PatientDetailsTbl getPatientDetailsTbl() {
		return this.patientDetailsTbl;
	}
	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}
	public EmpDetailsTbl getEmpDetailsTbl() {
		return this.empDetailsTbl;
	}
	public void setEmpDetailsTbl(EmpDetailsTbl empDetailsTbl) {
		this.empDetailsTbl = empDetailsTbl;
	}
	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return this.episodeDetailsTbl;
	}
	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}
	public EpisodeServiceRenderedTbl getEpisodeServiceRenderedTbl() {
		return this.episodeServiceRenderedTbl;
	}
	public void setEpisodeServiceRenderedTbl(
			EpisodeServiceRenderedTbl episodeServiceRenderedTbl) {
		this.episodeServiceRenderedTbl = episodeServiceRenderedTbl;
	}

}
