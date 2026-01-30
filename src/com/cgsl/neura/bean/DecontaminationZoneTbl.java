package com.cgsl.neura.bean;
import org.apache.struts.action.ActionForm;
import java.util.Date;


/**
 * DecontaminationZoneTbl entity. @author MyEclipse Persistence Tools
 */

public class DecontaminationZoneTbl extends ActionForm {


    // Fields    

     private Long decontId;
     private MasterSetTbl masterSetTbl;
     private MasterCleaningTbl masterCleaningTbl;
     private CssdSendSetDetailsTbl cssdSendSetDetailsTbl;
     private CssdRequestDetailsTbl cssdRequestDetailsTbl;
     private Long qty;
     private String comments;
     private String sentBy;
     private String note;
     private String operatedBy;
     private Date operatedDate;
     private String startTime;
     private String endTime;
     private String status;
     private Date generatedDate;
     private String generatedBy;
     private String batchNo;
     private Byte isExpired;
     private String machineType;
 	 private String solutionType;



   
    // Property accessors

    public Long getDecontId() {
        return this.decontId;
    }
    
    public void setDecontId(Long decontId) {
        this.decontId = decontId;
    }

    public MasterSetTbl getMasterSetTbl() {
        return this.masterSetTbl;
    }
    
    public void setMasterSetTbl(MasterSetTbl masterSetTbl) {
        this.masterSetTbl = masterSetTbl;
    }

    public MasterCleaningTbl getMasterCleaningTbl() {
        return this.masterCleaningTbl;
    }
    
    public void setMasterCleaningTbl(MasterCleaningTbl masterCleaningTbl) {
        this.masterCleaningTbl = masterCleaningTbl;
    }

    public CssdSendSetDetailsTbl getCssdSendSetDetailsTbl() {
        return this.cssdSendSetDetailsTbl;
    }
    
    public void setCssdSendSetDetailsTbl(CssdSendSetDetailsTbl cssdSendSetDetailsTbl) {
        this.cssdSendSetDetailsTbl = cssdSendSetDetailsTbl;
    }

    public CssdRequestDetailsTbl getCssdRequestDetailsTbl() {
        return this.cssdRequestDetailsTbl;
    }
    
    public void setCssdRequestDetailsTbl(CssdRequestDetailsTbl cssdRequestDetailsTbl) {
        this.cssdRequestDetailsTbl = cssdRequestDetailsTbl;
    }

    public Long getQty() {
        return this.qty;
    }
    
    public void setQty(Long qty) {
        this.qty = qty;
    }

    public String getComments() {
        return this.comments;
    }
    
    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getSentBy() {
        return this.sentBy;
    }
    
    public void setSentBy(String sentBy) {
        this.sentBy = sentBy;
    }

    public String getNote() {
        return this.note;
    }
    
    public void setNote(String note) {
        this.note = note;
    }

    public String getOperatedBy() {
        return this.operatedBy;
    }
    
    public void setOperatedBy(String operatedBy) {
        this.operatedBy = operatedBy;
    }

    public Date getOperatedDate() {
        return this.operatedDate;
    }
    
    public void setOperatedDate(Date operatedDate) {
        this.operatedDate = operatedDate;
    }

    public String getStartTime() {
        return this.startTime;
    }
    
    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return this.endTime;
    }
    
    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getStatus() {
        return this.status;
    }
    
    public void setStatus(String status) {
        this.status = status;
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


	public String getBatchNo() {
		return batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public Byte getIsExpired() {
		return isExpired;
	}

	public void setIsExpired(Byte isExpired) {
		this.isExpired = isExpired;
	}

	public String getMachineType() {
		return machineType;
	}

	public void setMachineType(String machineType) {
		this.machineType = machineType;
	}

	public String getSolutionType() {
		return solutionType;
	}

	public void setSolutionType(String solutionType) {
		this.solutionType = solutionType;
	}
   








}