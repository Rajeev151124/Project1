package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

/**
 * MasterEpisodeTimingsTbl entity. @author MyEclipse Persistence Tools
 */

public class MasterEpisodeTimingsTbl extends ActionForm implements java.io.Serializable {

    // Fields    

     private Integer episodeTypeId;
     private String episodeType;
     private Integer episodeHours;

    // Constructors

    /** default constructor */
    public MasterEpisodeTimingsTbl() {
    }
    
    /** full constructor */
    public MasterEpisodeTimingsTbl(String episodeType, Integer episodeHours) {
        this.episodeType = episodeType;
        this.episodeHours = episodeHours;
    }

    // Property accessors

    public Integer getEpisodeTypeId() {
        return this.episodeTypeId;
    }
    
    public void setEpisodeTypeId(Integer episodeTypeId) {
        this.episodeTypeId = episodeTypeId;
    }

    public String getEpisodeType() {
        return this.episodeType;
    }
    
    public void setEpisodeType(String episodeType) {
        this.episodeType = episodeType;
    }

    public Integer getEpisodeHours() {
        return this.episodeHours;
    }
    
    public void setEpisodeHours(Integer episodeHours) {
        this.episodeHours = episodeHours;
    }

}