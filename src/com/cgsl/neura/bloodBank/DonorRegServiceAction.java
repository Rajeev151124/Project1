package com.cgsl.neura.bloodBank;

import org.apache.log4j.Logger;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.utility.Utility;

/**
 * Jan, 2015
 * @author Govindaraju V
 * @version
 */
public class DonorRegServiceAction extends DispatchAction {
	org.apache.log4j.Logger log			=	Logger.getLogger(DonorRegServiceAction.class);
	Utility util=Utility.getInstance();
	DonorRegDAO dao						=	new DonorRegDAO();
	/**
	 * @param transactionId
	 * @param year
	 * @param serviceEntity
	 * @return document wise id
	 */
	public String getCurrentRunningNumberDonorReg(int transactionId, int year, int serviceEntity){
		String nextNumber=null;
		try{
			nextNumber = dao.getCurrentRunningNumberDonorReg(transactionId, year, serviceEntity);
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
	public boolean updateCurrentRunningNumberDonorReg(int transactionId, int year, int serviceEntity,String currentNumber){
		boolean isUpdate=true;
		try{
			isUpdate = dao.updateCurrentRunningNumberDonorReg(transactionId, year, serviceEntity, currentNumber);
		}catch(Exception e){ log.error(e);
		}
		return isUpdate;
	 }
}