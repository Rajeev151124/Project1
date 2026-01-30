package com.cgsl.neura.configuration;

import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.utility.Utility;
public class ServiceEntityGLAssignmentDBAction extends DispatchAction {
	ServiceEntityGLAssignmentDAO dao 			=	new ServiceEntityGLAssignmentDAO();
	Utility util	 							= 	Utility.getInstance();
	/*public ActionForward save(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		    
			MasterGeneralledgerSeAssignmentTbl seavo 	  =   (MasterGeneralledgerSeAssignmentTbl)form;
			MasterGeneralLedgerTbl gl					  =    new MasterGeneralLedgerTbl();
			MasterServiceEntityTbl mse                    =    new MasterServiceEntityTbl();
			try {
					if(request.getParameter("glID")!=null && !request.getParameter("glID").equals("")){
						gl.setGlId(Integer.parseInt(request.getParameter("glID")));
						seavo.setMasterGeneralLedgerTbl(gl);
					}
					String desc 						   = 	util.getGeneralLedgerNameFromId(seavo.getMasterGeneralLedgerTbl().getGlId());
					boolean isAvail 					   = 	dao.checkRecordAvailability(seavo.getMasterGeneralLedgerTbl().getGlId());
					boolean isServiceAvail =false;
					if(!isAvail) {
			       		String values[] 			       =	request.getParameterValues("ServiceEntityId");
			       		if(values.length>0) {
			       			for(int i=0;i<values.length;i++) {
			       				int ser_id=Integer.parseInt(values[i]);
			       				isServiceAvail= dao.checkRecordAvailabilityForSerEnt(ser_id) ;
			       				if(isServiceAvail) {
									request.setAttribute("status","Service Entity Already Assigned To Another another General Ledger ");							
									request.setAttribute("SetoGLAssignBean",seavo);	
									return mapping.findForward("success");
								}
			       			}
			       		}
			       		if(values.length > 0 && isServiceAvail == false) {
						   	for(int i=0;i<values.length;i++) {
						   		mse.setServiceEntityId(Integer.parseInt(values[i]));
			       				seavo.setMasterServiceEntityTbl(mse);
			       				util.save(seavo);
							}
							request.setAttribute("status","Successfully Assigned Service Entities to General Ledger :"+desc);	
						}
			       	}else {
			       		request.setAttribute("status","Service Entities Exist for this General Ledger : "+desc);
			       		request.setAttribute("SetoGLAssignBean",seavo);	 
			       	}
				
	    	  }catch(Exception e) {
	    		  e.printStackTrace();
	           }
	   	return mapping.findForward("success");
	}
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		request.setAttribute("SetoGLAssignBean",null);
	   	return mapping.findForward("success");
	}
	public ActionForward search(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		
		try { 
			MasterGeneralledgerSeAssignmentTbl seavo				= 	(MasterGeneralledgerSeAssignmentTbl)form;
			MasterGeneralLedgerTbl gl								= 	 new MasterGeneralLedgerTbl();
			if(request.getParameter("glID")!=null && !request.getParameter("glID").equals("")){
				gl.setGlId(Integer.parseInt(request.getParameter("glID")));
				seavo.setMasterGeneralLedgerTbl(gl);
			}
			String desc 						= 	util.getGeneralLedgerNameFromId(seavo.getMasterGeneralLedgerTbl().getGlId());
			String listOfParameters 			= 	dao.search(seavo);
			if(!listOfParameters.equals("")) {
				request.setAttribute("listOfParameters",listOfParameters);
				request.setAttribute("buttonText","update");
			}else {
				request.setAttribute("status","Service Entities not Assigned for General Ledger : "+desc);
			}
			request.setAttribute("SetoGLAssignBean",seavo);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return mapping.findForward("success");
	}
	public ActionForward update(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
	    
		MasterGeneralledgerSeAssignmentTbl seavo 	  =   (MasterGeneralledgerSeAssignmentTbl)form;
		MasterGeneralLedgerTbl gl					  =    new MasterGeneralLedgerTbl();
		MasterServiceEntityTbl mse                    =    new MasterServiceEntityTbl();
		try {
				if(request.getParameter("glID")!=null && !request.getParameter("glID").equals("")){
					gl.setGlId(Integer.parseInt(request.getParameter("glID")));
					seavo.setMasterGeneralLedgerTbl(gl);
				}
				String desc 						   = 	util.getGeneralLedgerNameFromId(seavo.getMasterGeneralLedgerTbl().getGlId());
				boolean isServiceAvail =false;
		       		String values[] 			       =	request.getParameterValues("ServiceEntityId");
		       		if(values.length>0) {
		       			Integer gl_id = Integer.parseInt(request.getParameter("glID"));
		       			for(int i=0;i<values.length;i++) {
		       				int ser_id=Integer.parseInt(values[i]);
		       				isServiceAvail= dao.checkRecordAvailabilityForSerEntUpdate(ser_id,gl_id) ;
		       				if(isServiceAvail) {
								request.setAttribute("status","Service Entity Already Assigned To Another another General Ledger ");							
								request.setAttribute("SetoGLAssignBean",seavo);	
								return mapping.findForward("success");
							}
		       			}
		       		}
		       		dao.deleteMastrToSeAssign(seavo);
		       		if(values.length > 0 && isServiceAvail == false) {
					   	for(int i=0;i<values.length;i++) {
					   		mse.setServiceEntityId(Integer.parseInt(values[i]));
		       				seavo.setMasterServiceEntityTbl(mse);
		       				util.save(seavo);
						}
						request.setAttribute("status","Successfully updated Service Entities to General Ledger :"+desc);	
					}
			
    	  }catch(Exception e) {
    		   e.printStackTrace();
           }
       	return mapping.findForward("success");
		
	}*/
}