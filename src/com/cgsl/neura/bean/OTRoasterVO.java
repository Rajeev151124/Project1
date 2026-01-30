package com.cgsl.neura.bean;

import java.io.Serializable;
import java.util.ArrayList;

public class OTRoasterVO implements Serializable {
	private ArrayList surgeonList;
	private ArrayList nurseList;
	private ArrayList otTechnicanList;
	private ArrayList anesthetistList;
	
	/**
	 * @return
	 */
	public ArrayList getAnesthetistList() {
		return anesthetistList;
	}

	/**
	 * @return
	 */
	public ArrayList getNurseList() {
		return nurseList;
	}

	/**
	 * @return
	 */
	public ArrayList getOtTechnicanList() {
		return otTechnicanList;
	}

	/**
	 * @return
	 */
	public ArrayList getSurgeonList() {
		return surgeonList;
	}

	/**
	 * @param list
	 */
	public void setAnesthetistList(ArrayList list) {
		anesthetistList = list;
	}

	/**
	 * @param list
	 */
	public void setNurseList(ArrayList list) {
		nurseList = list;
	}

	/**
	 * @param list
	 */
	public void setOtTechnicanList(ArrayList list) {
		otTechnicanList = list;
	}

	/**
	 * @param list
	 */
	public void setSurgeonList(ArrayList list) {
		surgeonList = list;
	}

}
