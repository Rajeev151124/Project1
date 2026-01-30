package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;



public class UploadVO extends ActionForm{

	private FormFile myRequestFile = null;
	
	/**
	 * @return
	 */
	public FormFile getMyRequestFile() {
		return myRequestFile;
	}

	/**
	 * @param file
	 */
	public void setMyRequestFile(FormFile file) {
		myRequestFile = file;
	}

}