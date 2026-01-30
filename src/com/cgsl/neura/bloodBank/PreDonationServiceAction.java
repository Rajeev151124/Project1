package com.cgsl.neura.bloodBank;

import org.apache.log4j.Logger;

import com.cgsl.neura.utility.Utility;

public class PreDonationServiceAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(PreDonationServiceAction.class);
	Utility util						=	Utility.getInstance();
	PreDonationDAO dao						=	new PreDonationDAO();
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningNumberPreDonorReg(int transactionId, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberPreDonorReg(transactionId, year, serviceEntity);
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return
	 */
	public String getCurrentRunningNumberPreDonorRegistration(int transactionId, int year,int month, int serviceEntity,String currentNumber){
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberPreDonorRegistration(transactionId, year,month, serviceEntity,currentNumber);
 		}catch(Exception e){ log.error(e);
		}
		return nextNumber;
	}
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @param currentNumber
	 * @return update flag
	 */
	public boolean updateCurrentRunningNumberPreDonorReg(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberPreDonorReg(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }

}
