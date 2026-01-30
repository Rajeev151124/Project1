package com.cgsl.neura.bean;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;


@SuppressWarnings({"rawtypes","unchecked", "serial"})
public class BagCategoryMappingItemTbl extends ActionForm implements java.io.Serializable {

	// Fields

	private Integer bcmItemId;
	private BagCategoryMappingTbl bagCategoryMappingTbl;
	private String bagColorCode;
	public Integer getBcmItemId() {
		return bcmItemId;
	}
	public void setBcmItemId(Integer bcmItemId) {
		this.bcmItemId = bcmItemId;
	}
	public BagCategoryMappingTbl getBagCategoryMappingTbl() {
		return bagCategoryMappingTbl;
	}
	public void setBagCategoryMappingTbl(BagCategoryMappingTbl bagCategoryMappingTbl) {
		this.bagCategoryMappingTbl = bagCategoryMappingTbl;
	}
	public String getBagColorCode() {
		return bagColorCode;
	}
	public void setBagColorCode(String bagColorCode) {
		this.bagColorCode = bagColorCode;
	}
	public String getWasteQty() {
		return wasteQty;
	}
	public void setWasteQty(String wasteQty) {
		this.wasteQty = wasteQty;
	}
	private String wasteQty;
	
}