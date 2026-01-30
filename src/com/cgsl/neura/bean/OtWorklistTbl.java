package com.cgsl.neura.bean;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import org.apache.struts.action.ActionForm;

/**
 * OtWorklistTbl entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class OtWorklistTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer otWorklistId;
	private OtShedulingTbl otShedulingTbl;
	private String action;
	private String status;
	private String isPreOpNurNote;
	private String isIntraOpNurNote;
	private String isPostOpNurNote;
	private String isPreOpNote;
	private String isSurgeonNote;
	private String isSurgeonNoteRecorded;
	private String isPostOpNote;
	private String isPreAnesNotes;
	private String isPreOpChecklist;
	private String isPostOpChecklist;
	private String isSurgSafChecklist;
	private String isBloodTransfusion;
	private String isPostAnesNotes;
	private String isOtDone;
	private String isIntraOpAnesNotes;
	private String isAldreteScore;
	private Integer isSwabCount;
	
	//For Banner Print only
	Date financeDischargeDate;
	
	private Set preOpNurNotesOtTbls = new HashSet(0);
	private Set postOpChecklistTbls = new HashSet(0);
	private Set surgerySafetyChecklistTbls = new HashSet(0);
	private Set preOpChecklistTbls = new HashSet(0);
	private Set preOpNotesOtTbls = new HashSet(0);
	private Set postOpOtTbls = new HashSet(0);
	private Set postOpNurNotesOtTbls = new HashSet(0);
	private Set postAnesNotesOtTbls = new HashSet(0);
	private Set intraOpAnesNotesOtTbls = new HashSet(0);
	private Set intraOpNurNotesOtTbls = new HashSet(0);
	private Set turnAroundOtTbls = new HashSet(0);
	private Set surgeonNotesOtTbls = new HashSet(0);
	private Set preAnesthesiaNotesTbls = new HashSet(0);
	private Set aldreteScoreOtTbls = new HashSet(0);
	private Set bldTransRecFrmOtTbls = new HashSet(0);

	// Constructors

	/** default constructor */
	public OtWorklistTbl() {
	}

	// Property accessors

	public Integer getOtWorklistId() {
		return this.otWorklistId;
	}

	public void setOtWorklistId(Integer otWorklistId) {
		this.otWorklistId = otWorklistId;
	}

	public OtShedulingTbl getOtShedulingTbl() {
		return this.otShedulingTbl;
	}

	public void setOtShedulingTbl(OtShedulingTbl otShedulingTbl) {
		this.otShedulingTbl = otShedulingTbl;
	}

	public String getAction() {
		return this.action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getIsPreOpNurNote() {
		return this.isPreOpNurNote;
	}

	public void setIsPreOpNurNote(String isPreOpNurNote) {
		this.isPreOpNurNote = isPreOpNurNote;
	}

	public String getIsIntraOpNurNote() {
		return this.isIntraOpNurNote;
	}

	public void setIsIntraOpNurNote(String isIntraOpNurNote) {
		this.isIntraOpNurNote = isIntraOpNurNote;
	}

	public String getIsPostOpNurNote() {
		return this.isPostOpNurNote;
	}

	public void setIsPostOpNurNote(String isPostOpNurNote) {
		this.isPostOpNurNote = isPostOpNurNote;
	}

	public String getIsPreOpNote() {
		return this.isPreOpNote;
	}

	public void setIsPreOpNote(String isPreOpNote) {
		this.isPreOpNote = isPreOpNote;
	}

	public String getIsSurgeonNote() {
		return this.isSurgeonNote;
	}

	public void setIsSurgeonNote(String isSurgeonNote) {
		this.isSurgeonNote = isSurgeonNote;
	}

	public String getIsSurgeonNoteRecorded() {
		return isSurgeonNoteRecorded;
	}

	public void setIsSurgeonNoteRecorded(String isSurgeonNoteRecorded) {
		this.isSurgeonNoteRecorded = isSurgeonNoteRecorded;
	}

	public String getIsPostOpNote() {
		return this.isPostOpNote;
	}

	public void setIsPostOpNote(String isPostOpNote) {
		this.isPostOpNote = isPostOpNote;
	}

	public String getIsPreAnesNotes() {
		return this.isPreAnesNotes;
	}

	public void setIsPreAnesNotes(String isPreAnesNotes) {
		this.isPreAnesNotes = isPreAnesNotes;
	}

	public String getIsPreOpChecklist() {
		return this.isPreOpChecklist;
	}

	public void setIsPreOpChecklist(String isPreOpChecklist) {
		this.isPreOpChecklist = isPreOpChecklist;
	}

	public String getIsPostOpChecklist() {
		return this.isPostOpChecklist;
	}

	public void setIsPostOpChecklist(String isPostOpChecklist) {
		this.isPostOpChecklist = isPostOpChecklist;
	}

	public String getIsSurgSafChecklist() {
		return this.isSurgSafChecklist;
	}

	public void setIsSurgSafChecklist(String isSurgSafChecklist) {
		this.isSurgSafChecklist = isSurgSafChecklist;
	}

	public String getIsBloodTransfusion() {
		return this.isBloodTransfusion;
	}

	public void setIsBloodTransfusion(String isBloodTransfusion) {
		this.isBloodTransfusion = isBloodTransfusion;
	}
	
	public String getIsPostAnesNotes() {
		return isPostAnesNotes;
	}

	public void setIsPostAnesNotes(String isPostAnesNotes) {
		this.isPostAnesNotes = isPostAnesNotes;
	}
	
	public String getIsOtDone() {
		return isOtDone;
	}
	
	public String getIsIntraOpAnesNotes() {
		return isIntraOpAnesNotes;
	}

	public void setIsIntraOpAnesNotes(String isIntraOpAnesNotes) {
		this.isIntraOpAnesNotes = isIntraOpAnesNotes;
	}

	public void setIsOtDone(String isOtDone) {
		this.isOtDone = isOtDone;
	}
	
	public String getIsAldreteScore() {
		return isAldreteScore;
	}

	public void setIsAldreteScore(String isAldreteScore) {
		this.isAldreteScore = isAldreteScore;
	}
	
	public Integer getIsSwabCount() {
		return isSwabCount;
	}

	public void setIsSwabCount(Integer isSwabCount) {
		this.isSwabCount = isSwabCount;
	}

	public Set getPreOpNurNotesOtTbls() {
		return this.preOpNurNotesOtTbls;
	}

	public void setPreOpNurNotesOtTbls(Set preOpNurNotesOtTbls) {
		this.preOpNurNotesOtTbls = preOpNurNotesOtTbls;
	}

	public Set getPostOpChecklistTbls() {
		return this.postOpChecklistTbls;
	}

	public void setPostOpChecklistTbls(Set postOpChecklistTbls) {
		this.postOpChecklistTbls = postOpChecklistTbls;
	}

	public Set getSurgerySafetyChecklistTbls() {
		return this.surgerySafetyChecklistTbls;
	}

	public void setSurgerySafetyChecklistTbls(Set surgerySafetyChecklistTbls) {
		this.surgerySafetyChecklistTbls = surgerySafetyChecklistTbls;
	}

	public Set getPreOpChecklistTbls() {
		return this.preOpChecklistTbls;
	}

	public void setPreOpChecklistTbls(Set preOpChecklistTbls) {
		this.preOpChecklistTbls = preOpChecklistTbls;
	}

	public Set getPreOpNotesOtTbls() {
		return this.preOpNotesOtTbls;
	}

	public void setPreOpNotesOtTbls(Set preOpNotesOtTbls) {
		this.preOpNotesOtTbls = preOpNotesOtTbls;
	}

	public Set getPostOpOtTbls() {
		return this.postOpOtTbls;
	}

	public void setPostOpOtTbls(Set postOpOtTbls) {
		this.postOpOtTbls = postOpOtTbls;
	}

	public Set getPostOpNurNotesOtTbls() {
		return this.postOpNurNotesOtTbls;
	}

	public void setPostOpNurNotesOtTbls(Set postOpNurNotesOtTbls) {
		this.postOpNurNotesOtTbls = postOpNurNotesOtTbls;
	}

	public Set getPostAnesNotesOtTbls() {
		return this.postAnesNotesOtTbls;
	}

	public void setPostAnesNotesOtTbls(Set postAnesNotesOtTbls) {
		this.postAnesNotesOtTbls = postAnesNotesOtTbls;
	}

	public Set getIntraOpAnesNotesOtTbls() {
		return this.intraOpAnesNotesOtTbls;
	}

	public void setIntraOpAnesNotesOtTbls(Set intraOpAnesNotesOtTbls) {
		this.intraOpAnesNotesOtTbls = intraOpAnesNotesOtTbls;
	}

	public Set getIntraOpNurNotesOtTbls() {
		return this.intraOpNurNotesOtTbls;
	}
	
	public void setIntraOpNurNotesOtTbls(Set intraOpNurNotesOtTbls) {
		this.intraOpNurNotesOtTbls = intraOpNurNotesOtTbls;
	}

	public Set getSurgeonNotesOtTbls() {
		return this.surgeonNotesOtTbls;
	}

	public void setSurgeonNotesOtTbls(Set surgeonNotesOtTbls) {
		this.surgeonNotesOtTbls = surgeonNotesOtTbls;
	}

	public Set getPreAnesthesiaNotesTbls() {
		return this.preAnesthesiaNotesTbls;
	}

	public void setPreAnesthesiaNotesTbls(Set preAnesthesiaNotesTbls) {
		this.preAnesthesiaNotesTbls = preAnesthesiaNotesTbls;
	}

	public Set getTurnAroundOtTbls() {
		return turnAroundOtTbls;
	}

	public void setTurnAroundOtTbls(Set turnAroundOtTbls) {
		this.turnAroundOtTbls = turnAroundOtTbls;
	}

	public Set getAldreteScoreOtTbls() {
		return aldreteScoreOtTbls;
	}

	public void setAldreteScoreOtTbls(Set aldreteScoreOtTbls) {
		this.aldreteScoreOtTbls = aldreteScoreOtTbls;
	}

	public Set getBldTransRecFrmOtTbls() {
		return bldTransRecFrmOtTbls;
	}

	public void setBldTransRecFrmOtTbls(Set bldTransRecFrmOtTbls) {
		this.bldTransRecFrmOtTbls = bldTransRecFrmOtTbls;
	}

	public Date getFinanceDischargeDate() {
		return financeDischargeDate;
	}

	public void setFinanceDischargeDate(Date financeDischargeDate) {
		this.financeDischargeDate = financeDischargeDate;
	}
	

	
}