package com.cgsl.neura.hrBean;

import org.apache.struts.action.ActionForm;

	public class MasterHrEducationTypeTbl extends ActionForm {

		// Fields

		private Long eduId;
		private String eduCode;
		private String eduDesc;

		// Property accessors

		public Long getEduId() {
			return this.eduId;
		}

		public void setEduId(Long eduId) {
			this.eduId = eduId;
		}

		public String getEduCode() {
			return this.eduCode;
		}

		public void setEduCode(String eduCode) {
			this.eduCode = eduCode;
		}

		public String getEduDesc() {
			return this.eduDesc;
		}

		public void setEduDesc(String eduDesc) {
			this.eduDesc = eduDesc;
		}

	

}
