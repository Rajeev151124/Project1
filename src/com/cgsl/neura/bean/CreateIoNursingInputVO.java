/*
 * Created on Oct 3, 2008
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
/**
 * @author hemanth.ct
 *
 * To change the template for this generated type comment go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class CreateIoNursingInputVO extends ActionForm {

private String recDate=""; 

private String recInterval="";
private String ioId="";
private String timepicker1="";
private String timepicker2="";
private String timeTo="";

public String admissionId="";
private String ProcessName="";

	private String patientId="";
	private String episodeId="";
	
	private String doctor="";
	private String dept="";
	private String ward="";
	private String bed="";
	private String	nurseId="";
	
	private String doctorId="";
	private String deptId="";
	private String wardId="";
	private String bedNumber="";
	
private String comments="";
private String count="";
private String infusion="";
private int infVol=0;

private String feed="";
private int feedVol=0;

private String maintain="";
private int mantVol=0;

private String oralIntake="";
private int orlVol=0;

private String bloodProd="";
private int bldVol=0;

private String othersInput="";
private int inptVol=0;

private String drain="";
private int drnVol=0;

private String urineOutput="";
private int urnVol=0;

private String rtAspirate="";
private int rtaspVol=0;

private String vomits="";
private int vomtVol=0;

private String looseTools="";
private int ltolVol=0;

private String othersOutput="";
private int outVol=0;

private int totInputVol=0;
private int totOutputVol=0;
private String generatedBy="";
private String generatedDate="";













	/**
	 * @return
	 */
	public String getBedNumber() {
		return bedNumber;
	}

/**
 * @return
 */
public int getBldVol() {
	return bldVol;
}

/**
 * @return
 */
public String getBloodProd() {
	return bloodProd;
}

/**
 * @return
 */
public String getCount() {
	return count;
}

	/**
	 * @return
	 */


	/**
	 * @return
	 */
	public String getDeptId() {
		return deptId;
	}

	/**
	 * @return
	 */


	/**
	 * @return
	 */
	public String getDoctorId() {
		return doctorId;
	}

/**
 * @return
 */
public String getDrain() {
	return drain;
}

/**
 * @return
 */
public int getDrnVol() {
	return drnVol;
}



/**
 * @return
 */
public String getFeed() {
	return feed;
}

/**
 * @return
 */
public int getFeedVol() {
	return feedVol;
}

/**
 * @return
 */
public String getInfusion() {
	return infusion;
}

/**
 * @return
 */
public int getInfVol() {
	return infVol;
}

/**
 * @return
 */
public int getInptVol() {
	return inptVol;
}

/**
 * @return
 */

/**
 * @return
 */
public String getLooseTools() {
	return looseTools;
}

/**
 * @return
 */
public int getLtolVol() {
	return ltolVol;
}

/**
 * @return
 */
public String getMaintain() {
	return maintain;
}

/**
 * @return
 */
public int getMantVol() {
	return mantVol;
}

	/**
	 * @return
	 */
	public String getNurseId() {
		return nurseId;
	}

/**
 * @return
 */
public String getOralIntake() {
	return oralIntake;
}

/**
 * @return
 */
public int getOrlVol() {
	return orlVol;
}

/**
 * @return
 */
public String getOthersInput() {
	return othersInput;
}

/**
 * @return
 */
public String getOthersOutput() {
	return othersOutput;
}

/**
 * @return
 */
public int getOutVol() {
	return outVol;
}



/**
 * @return
 */
public String getProcessName() {
	return ProcessName;
}

/**
 * @return
 */
public String getRecDate() {
	return recDate;
}

/**
 * @return
 */
public String getRecInterval() {
	return recInterval;
}

/**
 * @return
 */
public String getRtAspirate() {
	return rtAspirate;
}

/**
 * @return
 */
public int getRtaspVol() {
	return rtaspVol;
}

/**
 * @return
 */
public String getTimepicker1() {
	return timepicker1;
}

/**
 * @return
 */
public String getTimepicker2() {
	return timepicker2;
}

/**
 * @return
 */
public String getTimeTo() {
	return timeTo;
}

/**
 * @return
 */
public int getTotInputVol() {
	return totInputVol;
}

/**
 * @return
 */
public int getTotOutputVol() {
	return totOutputVol;
}

/**
 * @return
 */
public String getUrineOutput() {
	return urineOutput;
}

/**
 * @return
 */
public int getUrnVol() {
	return urnVol;
}

/**
 * @return
 */
public String getVomits() {
	return vomits;
}

/**
 * @return
 */
public int getVomtVol() {
	return vomtVol;
}



	/**
	 * @return
	 */
	public String getWardId() {
		return wardId;
	}




	/**
	 * @param string
	 */
	public void setBedNumber(String string) {
		bedNumber = string;
	}

/**
 * @param i
 */
public void setBldVol(int i) {
	bldVol = i;
}

/**
 * @param string
 */
public void setBloodProd(String string) {
	bloodProd = string;
}

/**
 * @param string
 */
public void setCount(String string) {
	count = string;
}


	/**
	 * @param string
	 */
	public void setDeptId(String string) {
		deptId = string;
	}


	/**
	 * @param string
	 */
	public void setDoctorId(String string) {
		doctorId = string;
	}

/**
 * @param string
 */
public void setDrain(String string) {
	drain = string;
}

/**
 * @param i
 */
public void setDrnVol(int i) {
	drnVol = i;
}


/**
 * @param string
 */
public void setFeed(String string) {
	feed = string;
}

/**
 * @param i
 */
public void setFeedVol(int i) {
	feedVol = i;
}

/**
 * @param string
 */
public void setInfusion(String string) {
	infusion = string;
}

/**
 * @param i
 */
public void setInfVol(int i) {
	infVol = i;
}

/**
 * @param i
 */
public void setInptVol(int i) {
	inptVol = i;
}

/**
 * @param i
 */

/**
 * @param string
 */
public void setLooseTools(String string) {
	looseTools = string;
}

/**
 * @param i
 */
public void setLtolVol(int i) {
	ltolVol = i;
}

/**
 * @param string
 */
public void setMaintain(String string) {
	maintain = string;
}

/**
 * @param i
 */
public void setMantVol(int i) {
	mantVol = i;
}

	/**
	 * @param string
	 */
	public void setNurseId(String string) {
		nurseId = string;
	}

/**
 * @param string
 */
public void setOralIntake(String string) {
	oralIntake = string;
}

/**
 * @param i
 */
public void setOrlVol(int i) {
	orlVol = i;
}

/**
 * @param string
 */
public void setOthersInput(String string) {
	othersInput = string;
}

/**
 * @param string
 */
public void setOthersOutput(String string) {
	othersOutput = string;
}

/**
 * @param i
 */
public void setOutVol(int i) {
	outVol = i;
}


/**
 * @param string
 */
public void setProcessName(String string) {
	ProcessName = string;
}

/**
 * @param string
 */
public void setRecDate(String string) {
	recDate = string;
}

/**
 * @param string
 */
public void setRecInterval(String string) {
	recInterval = string;
}

/**
 * @param string
 */
public void setRtAspirate(String string) {
	rtAspirate = string;
}

/**
 * @param i
 */
public void setRtaspVol(int i) {
	rtaspVol = i;
}

/**
 * @param string
 */
public void setTimepicker1(String string) {
	timepicker1 = string;
}

/**
 * @param string
 */
public void setTimepicker2(String string) {
	timepicker2 = string;
}

/**
 * @param string
 */
public void setTimeTo(String string) {
	timeTo = string;
}

/**
 * @param i
 */
public void setTotInputVol(int i) {
	totInputVol = i;
}

/**
 * @param i
 */
public void setTotOutputVol(int i) {
	totOutputVol = i;
}

/**
 * @param string
 */
public void setUrineOutput(String string) {
	urineOutput = string;
}

/**
 * @param i
 */
public void setUrnVol(int i) {
	urnVol = i;
}

/**
 * @param string
 */
public void setVomits(String string) {
	vomits = string;
}

/**
 * @param i
 */
public void setVomtVol(int i) {
	vomtVol = i;
}



	/**
	 * @param string
	 */
	public void setWardId(String string) {
		wardId = string;
	}

/**
 * @return
 */
public String getAdmissionId() {
	return admissionId;
}

	/**
	 * @return
	 */
	public String getBed() {
		return bed;
	}

	/**
	 * @return
	 */
	public String getDept() {
		return dept;
	}

	/**
	 * @return
	 */
	public String getDoctor() {
		return doctor;
	}

	/**
	 * @return
	 */
	public String getEpisodeId() {
		return episodeId;
	}

	/**
	 * @return
	 */
	public String getPatientId() {
		return patientId;
	}

	/**
	 * @return
	 */
	public String getWard() {
		return ward;
	}

/**
 * @param string
 */
public void setAdmissionId(String string) {
	admissionId = string;
}

	/**
	 * @param string
	 */
	public void setBed(String string) {
		bed = string;
	}

	/**
	 * @param string
	 */
	public void setDept(String string) {
		dept = string;
	}

	/**
	 * @param string
	 */
	public void setDoctor(String string) {
		doctor = string;
	}

	/**
	 * @param string
	 */
	public void setEpisodeId(String string) {
		episodeId = string;
	}

	/**
	 * @param string
	 */
	public void setPatientId(String string) {
		patientId = string;
	}

	/**
	 * @param string
	 */
	public void setWard(String string) {
		ward = string;
	}

/**
 * @return
 */
public String getIoId() {
	return ioId;
}

/**
 * @param string
 */
public void setIoId(String string) {
	ioId = string;
}

/**
 * @return
 */
public String getGeneratedBy() {
	return generatedBy;
}

/**
 * @return
 */
public String getGeneratedDate() {
	return generatedDate;
}

/**
 * @param string
 */
public void setGeneratedBy(String string) {
	generatedBy = string;
}

/**
 * @param string
 */
public void setGeneratedDate(String string) {
	generatedDate = string;
}

/**
 * @return
 */
public String getComments() {
	return comments;
}

/**
 * @param string
 */
public void setComments(String string) {
	comments = string;
}

}