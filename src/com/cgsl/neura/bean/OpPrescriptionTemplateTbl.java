
package com.cgsl.neura.bean;

import org.apache.struts.action.ActionForm;

public class OpPrescriptionTemplateTbl extends ActionForm{
	private Integer Id;
	private String Header;
	private String TextArea;
	private String DeptDesc;
	private String templeteName;
	

	public Integer getId() {
		return Id;
	}
	public void setId(Integer id) {
		Id = id;
	}
	
	public String getHeader() {
		return Header;
	}
	public void setHeader(String header) {
		Header = header;
	}
	public String getTextArea() {
		return TextArea;
	}
	public void setTextArea(String textArea) {
		TextArea = textArea;
	}
	public String getDeptDesc() {
		return DeptDesc;
	}
	public void setDeptDesc(String deptDesc) {
		DeptDesc = deptDesc;
	}

	public String getTempleteName() {
		return templeteName;
	}
	public void setTempleteName(String templeteName) {
		this.templeteName = templeteName;
	}
	
}
