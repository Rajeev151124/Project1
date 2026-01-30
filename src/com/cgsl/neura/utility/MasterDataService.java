package com.cgsl.neura.utility;

import java.util.ArrayList;
import java.util.Hashtable;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import org.apache.log4j.Logger;

public class MasterDataService extends HttpServlet{
	org.apache.log4j.Logger log 	=	Logger.getLogger(MasterDataService.class); 
	ServletConfig config ;
	Utility util					=	 Utility.getInstance();
	Hashtable genderHT              =	 null;
	Hashtable countryHT             =	 null;
	Hashtable languageHT            = 	 null;
	Hashtable patientTypeHT      	= 	 null;
	Hashtable titleHT        		= 	 null;
	Hashtable patientCategoryHT		=	 null;
	Hashtable bloodGroupHT			=	 null;
	Hashtable religionHT			=	 null;
	Hashtable nationalityHT			=	 null;
	Hashtable relationHT			=	 null;
	Hashtable donorTypeHT			=	 null;
	Hashtable organTypeHT			=	 null;
	Hashtable episodeTypeHT			=	 null;
	Hashtable periphralPulsesHT		=	 null;
	Hashtable oralCavityHT			=	 null;
	Hashtable neckExamHT			=	 null;
	Hashtable anesthesiaPlanHT		=	 null;
	Hashtable aSAClassificationHT	=	 null;
	Hashtable paymentModeHT			=	 null;
	Hashtable countryWithFlagHT		=	 null;
	Hashtable assetListHT		=	 null;
	Hashtable subAssetListHT		=	 null;
	ArrayList<String> userList		=	 null;
	
	
	public void init(ServletConfig config)throws ServletException {
		
		this.config 		  =	 config;
		super.init(config);
		try{
			
			genderHT      		   =	 util.getGenderList();
			languageHT             = 	 util.getLanguageList();
			countryHT      		   =	 util.getCountriesList();
			patientTypeHT      	   =	 util.getPatientTypeList();
			titleHT      	   	   =	 util.getTitleList();
			patientCategoryHT      =	 util.getPatientCategoryList();
			//EmpCategoryHT      	   =	 util.getEmpCategoryList();
			bloodGroupHT 		   =	 util.getBloodGroupList();
			religionHT 		 	   =	 util.getReligionList();
			nationalityHT 		   =	 util.getNationalityList();
			relationHT 			   =	 util.getRelationList();
			donorTypeHT 		   =	 util.getDonorTypeList();
			organTypeHT 		   =	 util.getOrganTypeList();
			episodeTypeHT 		   =	 util.getEpisodeType();
			periphralPulsesHT 	   =	 util.getPeriphralPulsesList();
			oralCavityHT 		   =	 util.getOralCavityList();
			neckExamHT 			   =	 util.getNeckExamList();
			anesthesiaPlanHT 	   =	 util.getAnesthesiaPlanList();
			aSAClassificationHT    =	 util.getASAClassificationList();
			paymentModeHT		   =	 util.getPaymentModeList();	
			countryWithFlagHT	   =	 util.getCountriesListForPatReg();
			userList			   =	 util.getUsersListWhileLogin();
			assetListHT      	   =	 util.getAssetList();
			subAssetListHT         =     util.getSubAssetList();
			
			getServletContext().setAttribute("genderList", genderHT);
			getServletContext().setAttribute("languageList", languageHT);
			getServletContext().setAttribute("countryList", countryHT);
			getServletContext().setAttribute("patientTypeList", patientTypeHT);
			getServletContext().setAttribute("titleList", titleHT);
			getServletContext().setAttribute("patientCategoryList", patientCategoryHT);
			getServletContext().setAttribute("bloodGroupList", bloodGroupHT);
			getServletContext().setAttribute("religionList", religionHT);
			getServletContext().setAttribute("nationalityList", nationalityHT);
			getServletContext().setAttribute("relationList", relationHT);
			getServletContext().setAttribute("donorTypeList", donorTypeHT);
			getServletContext().setAttribute("organTypeList", organTypeHT);
			getServletContext().setAttribute("episodeTypeList", episodeTypeHT);
			getServletContext().setAttribute("periphralPulsesList", periphralPulsesHT);
			getServletContext().setAttribute("oralCavityList", oralCavityHT);
			getServletContext().setAttribute("neckExamList", neckExamHT);
			getServletContext().setAttribute("anesthesiaPlanList", anesthesiaPlanHT);
			getServletContext().setAttribute("aSAClassificationList", aSAClassificationHT);
			getServletContext().setAttribute("paymentModeList", paymentModeHT);
			getServletContext().setAttribute("countryWithFlagList",countryWithFlagHT);
			getServletContext().setAttribute("assetList", assetListHT);
			getServletContext().setAttribute("subAssetList", subAssetListHT);
			
			if(userList!=null && userList.size()>0){
				String userName	=	null;
				for (int i = 0; i < userList.size(); i++) {
					userName	=	(String)userList.get(i);
					getServletContext().setAttribute(userName,1);
				}
				userList.clear();
			}
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	}

}
