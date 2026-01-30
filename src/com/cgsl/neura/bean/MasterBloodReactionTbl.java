package com.cgsl.neura.bean;

import java.util.HashSet;
import java.util.Set;
import org.apache.struts.action.ActionForm;


/**
 * MasterBloodReactionTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterBloodReactionTbl  extends ActionForm {


    // Fields    

     private Long reactionId;
     private String reactionCode;
     private String reactionDesc;
     private Set donationDetailsTbls = new HashSet(0);

    // Property accessors

    public Long getReactionId() {
        return this.reactionId;
    }
    
    public void setReactionId(Long reactionId) {
        this.reactionId = reactionId;
    }

    public String getReactionCode() {
        return this.reactionCode;
    }
    
    public void setReactionCode(String reactionCode) {
        this.reactionCode = reactionCode;
    }

    public String getReactionDesc() {
        return this.reactionDesc;
    }
    
    public void setReactionDesc(String reactionDesc) {
        this.reactionDesc = reactionDesc;
    }

    public Set getDonationDetailsTbls() {
        return this.donationDetailsTbls;
    }
    
    public void setDonationDetailsTbls(Set donationDetailsTbls) {
        this.donationDetailsTbls = donationDetailsTbls;
    }
   








}