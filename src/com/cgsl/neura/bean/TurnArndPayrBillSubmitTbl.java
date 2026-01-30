package com.cgsl.neura.bean;

import java.util.Date;

public class TurnArndPayrBillSubmitTbl  implements java.io.Serializable {

    // Fields    

     private Long turnArndPayrBillSubmitId;
     private MsCustomerSpTbl msCustomerSpTbl;
     private EpisodeDetailsTbl episodeDetailsTbl;
     private FinancialDischargeTbl financialDischargeTbl;
     private PatientDetailsTbl patientDetailsTbl;
     private String billSubmittedBy;
     private Date billSubmitedTime;
     private String claimedBy;
     private Date claimedTime;
     private String status;
     private Boolean cancelFlag;
     private Double amount;


    // Constructors

    /** default constructor */
    public TurnArndPayrBillSubmitTbl() {
    }
    // Property accessors

    public Long getTurnArndPayrBillSubmitId() {
        return this.turnArndPayrBillSubmitId;
    }
    
    public void setTurnArndPayrBillSubmitId(Long turnArndPayrBillSubmitId) {
        this.turnArndPayrBillSubmitId = turnArndPayrBillSubmitId;
    }

    public MsCustomerSpTbl getMsCustomerSpTbl() {
        return this.msCustomerSpTbl;
    }
    
    public void setMsCustomerSpTbl(MsCustomerSpTbl msCustomerSpTbl) {
        this.msCustomerSpTbl = msCustomerSpTbl;
    }

    public EpisodeDetailsTbl getEpisodeDetailsTbl() {
        return this.episodeDetailsTbl;
    }
    
    public void setEpisodeDetailsTbl(EpisodeDetailsTbl episodeDetailsTbl) {
        this.episodeDetailsTbl = episodeDetailsTbl;
    }

    public FinancialDischargeTbl getFinancialDischargeTbl() {
        return this.financialDischargeTbl;
    }
    
    public void setFinancialDischargeTbl(FinancialDischargeTbl financialDischargeTbl) {
        this.financialDischargeTbl = financialDischargeTbl;
    }

    public PatientDetailsTbl getPatientDetailsTbl() {
        return this.patientDetailsTbl;
    }
    
    public void setPatientDetailsTbl(PatientDetailsTbl patientDetailsTbl) {
        this.patientDetailsTbl = patientDetailsTbl;
    }

    public String getBillSubmittedBy() {
        return this.billSubmittedBy;
    }
    
    public void setBillSubmittedBy(String billSubmittedBy) {
        this.billSubmittedBy = billSubmittedBy;
    }

    public Date getBillSubmitedTime() {
        return this.billSubmitedTime;
    }
    
    public void setBillSubmitedTime(Date billSubmitedTime) {
        this.billSubmitedTime = billSubmitedTime;
    }

    public String getClaimedBy() {
        return this.claimedBy;
    }
    
    public void setClaimedBy(String claimedBy) {
        this.claimedBy = claimedBy;
    }

    public Date getClaimedTime() {
        return this.claimedTime;
    }
    
    public void setClaimedTime(Date claimedTime) {
        this.claimedTime = claimedTime;
    }

    public String getStatus() {
        return this.status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }


	public Boolean getCancelFlag() {
		return cancelFlag;
	}


	public void setCancelFlag(Boolean cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	
}