package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * NursingPreOpTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class NursingPreOpTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private String preOpId;
	private PreAnesthesiaCheckupTbl preAnesthesiaCheckupTbl;
	private EpisodeDetailsTbl episodeDetailsTbl;
	private EmpDetailsTbl empDetailsTblByAnesthetistId;
	private EmpDetailsTbl empDetailsTblBySurgeonId;
	private MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl;
	private PatientDetailsTbl patientDetailsTbl;
	private EmpDetailsTbl empDetailsTblByNurseId;
	private String partPreparation;
	private boolean isNpo;
	private Date startDate;
	private Date startTime;
	private boolean isAllowedSipsOfWater;
	private String bowelWash;
	private boolean isValuableRemoved;
	private boolean isPatientOnLifeSupportMachine;
	private boolean isTracheostomy;
	private boolean isTractionsPo;
	private boolean isDrains;
	private boolean isUrinaryCatheter;
	private boolean isPacemaker;
	private boolean isOthers;
	private String comments;
	private String generatedBy;
	private Date generatedDate;
	private Date generatedTime;
	private Date operationDate;
	private boolean isVentilator;
	private boolean isIabp;
	private boolean isBipap;
	//private Set preOpCheckListTbls = new HashSet(0);
	private Set otPoaTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public NursingPreOpTbl() {
	}

	/** full constructor */
	public NursingPreOpTbl(PreAnesthesiaCheckupTbl preAnesthesiaCheckupTbl,
			EpisodeDetailsTbl episodeDetailsTbl,
			EmpDetailsTbl empDetailsTblByAnesthetistId,
			EmpDetailsTbl empDetailsTblBySurgeonId,
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl,
			PatientDetailsTbl patientDetailsTbl,
			EmpDetailsTbl empDetailsTblByNurseId, String partPreparation,
			boolean isNpo, Date startDate, Date startTime,
			boolean isAllowedSipsOfWater, String bowelWash,
			boolean isValuableRemoved, boolean isPatientOnLifeSupportMachine,
			boolean isTracheostomy, boolean isTractionsPo, boolean isDrains,
			boolean isUrinaryCatheter, boolean isPacemaker, boolean isOthers,
			String comments, String generatedBy, Date generatedDate,
			Date generatedTime, Date operationDate, boolean isVentilator,
			boolean isIabp, boolean isBipap, Set preOpCheckListTbls, Set otPoaTbls) {
		this.preAnesthesiaCheckupTbl = preAnesthesiaCheckupTbl;
		this.episodeDetailsTbl = episodeDetailsTbl;
		this.empDetailsTblByAnesthetistId = empDetailsTblByAnesthetistId;
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
		this.patientDetailsTbl = patientDetailsTbl;
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
		this.partPreparation = partPreparation;
		this.isNpo = isNpo;
		this.startDate = startDate;
		this.startTime = startTime;
		this.isAllowedSipsOfWater = isAllowedSipsOfWater;
		this.bowelWash = bowelWash;
		this.isValuableRemoved = isValuableRemoved;
		this.isPatientOnLifeSupportMachine = isPatientOnLifeSupportMachine;
		this.isTracheostomy = isTracheostomy;
		this.isTractionsPo = isTractionsPo;
		this.isDrains = isDrains;
		this.isUrinaryCatheter = isUrinaryCatheter;
		this.isPacemaker = isPacemaker;
		this.isOthers = isOthers;
		this.comments = comments;
		this.generatedBy = generatedBy;
		this.generatedDate = generatedDate;
		this.generatedTime = generatedTime;
		this.operationDate = operationDate;
		this.isVentilator = isVentilator;
		this.isIabp = isIabp;
		this.isBipap = isBipap;
		//this.preOpCheckListTbls = preOpCheckListTbls;
		this.otPoaTbls = otPoaTbls;
	}

	// Property accessors

	public String getPreOpId() {
		return preOpId;
	}

	public void setPreOpId(String preOpId) {
		this.preOpId = preOpId;
	}

	public PreAnesthesiaCheckupTbl getPreAnesthesiaCheckupTbl() {
		return preAnesthesiaCheckupTbl;
	}

	public void setPreAnesthesiaCheckupTbl(
			PreAnesthesiaCheckupTbl preAnesthesiaCheckupTbl) {
		this.preAnesthesiaCheckupTbl = preAnesthesiaCheckupTbl;
	}

	public EpisodeDetailsTbl getEpisodeDetailsTbl() {
		return episodeDetailsTbl;
	}

	public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
		this.episodeDetailsTbl = episodeDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByAnesthetistId() {
		return empDetailsTblByAnesthetistId;
	}

	public void setEmpDetailsTblByAnesthetistId(
			EmpDetailsTbl empDetailsTblByAnesthetistId) {
		this.empDetailsTblByAnesthetistId = empDetailsTblByAnesthetistId;
	}

	public EmpDetailsTbl getEmpDetailsTblBySurgeonId() {
		return empDetailsTblBySurgeonId;
	}

	public void setEmpDetailsTblBySurgeonId(EmpDetailsTbl empDetailsTblBySurgeonId) {
		this.empDetailsTblBySurgeonId = empDetailsTblBySurgeonId;
	}

	public MasterMaterialServiceHeaderTbl getMasterMaterialServiceHeaderTbl() {
		return masterMaterialServiceHeaderTbl;
	}

	public void setMasterMaterialServiceHeaderTbl(
			MasterMaterialServiceHeaderTbl masterMaterialServiceHeaderTbl) {
		this.masterMaterialServiceHeaderTbl = masterMaterialServiceHeaderTbl;
	}

	public PatientDetailsTbl getPatientDetailsTbl() {
		return patientDetailsTbl;
	}

	public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
		this.patientDetailsTbl = patientDetailsTbl;
	}

	public EmpDetailsTbl getEmpDetailsTblByNurseId() {
		return empDetailsTblByNurseId;
	}

	public void setEmpDetailsTblByNurseId(EmpDetailsTbl empDetailsTblByNurseId) {
		this.empDetailsTblByNurseId = empDetailsTblByNurseId;
	}

	public String getPartPreparation() {
		return partPreparation;
	}

	public void setPartPreparation(String partPreparation) {
		this.partPreparation = partPreparation;
	}

	public boolean isIsNpo() {
		return isNpo;
	}

	public void setIsNpo(boolean isNpo) {
		this.isNpo = isNpo;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public boolean isIsAllowedSipsOfWater() {
		return isAllowedSipsOfWater;
	}

	public void setIsAllowedSipsOfWater(boolean isAllowedSipsOfWater) {
		this.isAllowedSipsOfWater = isAllowedSipsOfWater;
	}

	public String getBowelWash() {
		return bowelWash;
	}

	public void setBowelWash(String bowelWash) {
		this.bowelWash = bowelWash;
	}

	public boolean isIsValuableRemoved() {
		return isValuableRemoved;
	}

	public void setIsValuableRemoved(boolean isValuableRemoved) {
		this.isValuableRemoved = isValuableRemoved;
	}

	public boolean isIsPatientOnLifeSupportMachine() {
		return isPatientOnLifeSupportMachine;
	}

	public void setIsPatientOnLifeSupportMachine(boolean isPatientOnLifeSupportMachine) {
		this.isPatientOnLifeSupportMachine = isPatientOnLifeSupportMachine;
	}

	public boolean isIsTracheostomy() {
		return isTracheostomy;
	}

	public void setIsTracheostomy(boolean isTracheostomy) {
		this.isTracheostomy = isTracheostomy;
	}

	public boolean isIsTractionsPo() {
		return isTractionsPo;
	}

	public void setIsTractionsPo(boolean isTractionsPo) {
		this.isTractionsPo = isTractionsPo;
	}

	public boolean isIsDrains() {
		return isDrains;
	}

	public void setIsDrains(boolean isDrains) {
		this.isDrains = isDrains;
	}

	public boolean isIsUrinaryCatheter() {
		return isUrinaryCatheter;
	}

	public void setIsUrinaryCatheter(boolean isUrinaryCatheter) {
		this.isUrinaryCatheter = isUrinaryCatheter;
	}

	public boolean isIsPacemaker() {
		return isPacemaker;
	}

	public void setIsPacemaker(boolean isPacemaker) {
		this.isPacemaker = isPacemaker;
	}

	public boolean isIsOthers() {
		return isOthers;
	}

	public void setIsOthers(boolean isOthers) {
		this.isOthers = isOthers;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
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

	public Date getOperationDate() {
		return operationDate;
	}

	public void setOperationDate(Date operationDate) {
		this.operationDate = operationDate;
	}

	public boolean isIsVentilator() {
		return isVentilator;
	}

	public void setIsVentilator(boolean isVentilator) {
		this.isVentilator = isVentilator;
	}

	public boolean isIsIabp() {
		return isIabp;
	}

	public void setIsIabp(boolean isIabp) {
		this.isIabp = isIabp;
	}

	public boolean isIsBipap() {
		return isBipap;
	}

	public void setIsBipap(boolean isBipap) {
		this.isBipap = isBipap;
	}

	/*public Set getPreOpCheckListTbls() {
		return preOpCheckListTbls;
	}

	public void setPreOpCheckListTbls(Set preOpCheckListTbls) {
		this.preOpCheckListTbls = preOpCheckListTbls;
	}*/
	
	public Set getOtPoaTbls() {
		return this.otPoaTbls;
	}

	public void setOtPoaTbls(Set otPoaTbls) {
		this.otPoaTbls = otPoaTbls;
	}

}