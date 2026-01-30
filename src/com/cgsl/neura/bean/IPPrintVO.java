
package com.cgsl.neura.bean;

import java.util.ArrayList;


public class IPPrintVO{
	private String materialGroupName="";
	private double subTotAmount=0.00;
	private ArrayList<EpisodeServiceRenderedTbl> itemList;
	public String getMaterialGroupName() {
		return materialGroupName;
	}
	public void setMaterialGroupName(String materialGroupName) {
		this.materialGroupName = materialGroupName;
	}
	public double getSubTotAmount() {
		return subTotAmount;
	}
	public void setSubTotAmount(double subTotAmount) {
		this.subTotAmount = subTotAmount;
	}
	public ArrayList<EpisodeServiceRenderedTbl> getItemList() {
		return itemList;
	}
	public void setItemList(ArrayList<EpisodeServiceRenderedTbl> itemList) {
		this.itemList = itemList;
	}
}