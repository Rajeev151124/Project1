<%@page import="com.cgsl.neura.bean.LabSampleMcTbl"%>
<%@page import="com.cgsl.neura.bean.LabSampleRejReasonTbl"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.LaboratoryVO"%>
<%@page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.clinical.LabInterFaceDAO"%>
<head>
		<style>
			tr.withPriorityCss{
				background-color:#FFA500;
			}
		</style>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
			</style>
		<script>
		<%	
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			Utility util = Utility.getInstance();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
			String onload = "Y";
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			function enableRej(){
				if(document.getElementById("rejAck")!=null){
					document.getElementById("rejAck").disabled=false;
				}
				var a	=	document.getElementById('containerDetailsTblLength').value;
				var b;
				 var flag = false;
				for(b=1; b<=a; b++){
					if(document.getElementById('labcheckID'+b).checked && document.getElementById("statusFromEpsiodeTbl"+b).value == "close"){
						document.getElementById("rejAck").disabled = true;
						break;
					}else{
						document.getElementById("rejAck").disabled = false;
					}
				}
			}
			
			
			function checkRejectReson(){
				var a	=	document.getElementById('containerDetailsTblLength').value;
				var b;
				 var flag = false;
				for(b=1;b<=a;b++){
					if(document.getElementById('labcheckID'+b).checked ) {
						    flag = true;
							if(document.getElementById("rejectionID"+b).value==""){
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Lab Sample Acknowledgement', 
									message:  'Please select Rejected Reason', 
									timeout:   2000 
								});
								return false;
							}	
					}
				}
				if(!flag){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Lab Sample Acknowledgement', 
						message:  'Please Check At Least One Check Box', 
						timeout:   3000 
					});
					return false;
				}
				return flag;
			}
			
            function checkPrintCheckBox(){
				var a	=	document.getElementById('containerDetailsTblLength').value;
				var b;
				for(b=1;b<=a;b++){
					if(document.getElementById('labcheckID'+b).checked) {
						return true;
					}
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Lab', 
					message:  'Please Check At Least One Check Box', 
					timeout:   3000 
				});
				return false;
			}
			
			function loadValues() {
		<%		ArrayList<LabSampleMcTbl> samplelabList	=	new ArrayList<LabSampleMcTbl>();
				String dateInString =new SimpleDateFormat("dd/MM/yyyy").format(new Date());
				Date fDate = util.convertStringToDateFormat(dateInString);
				Date tDate = util.convertStringToDateFormat(dateInString);
				if(request.getAttribute("labfromDate") != null){
					fDate = (Date)request.getAttribute("labfromDate");
				}
				if(request.getAttribute("labtoDate") != null){
					tDate = (Date)request.getAttribute("labtoDate");
				}
				LabInterFaceDAO dao 	= 	 new LabInterFaceDAO();
				String statusType 		= 	 "";
				if(request.getAttribute("statusType") != null)
					statusType 	= 	request.getAttribute("statusType").toString();
				if(statusType != null && !statusType.equals("")){
					samplelabList		=	dao.searchAcknowkedge("", fDate, tDate, "","",statusType);
				}else{
					onload = "Y";
					samplelabList		=	dao.searchAcknowkedge("", fDate, tDate, "","","Collected");
				}
				if(request.getAttribute("labSampList") != null && !request.getAttribute("labSampList").equals("")) {
					onload = "N";
					ArrayList	labList	=	(ArrayList)request.getAttribute("labSampList");
					Iterator serListIt	=	labList.iterator();	
					int ep	=	1;
					String sample = "";
					while(serListIt.hasNext()){
						LabSampleMcTbl labVo		=	(LabSampleMcTbl)serListIt.next(); 

						%>
						addRowOfContainers('<%=labVo.getEpisodeServiceRenderedTbl().getPriority()%>','<%=request.getAttribute("statusType").toString()%>');
				<%		if(labVo.getPatientDetailsTbl()!= null) { 	%>
							document.getElementById("patientId<%=ep%>").value    = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patientIdh<%=ep%>").innerHTML    = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
				<%			String patName=	"";
							String ageG	  = "";
							//System.out.println(labVo.getLabSampleRejReasonTbl.getRejectionId());
							if(labVo.getPatientDetailsTbl().getFirstName()!= null){ 
							if(labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc().equalsIgnoreCase("Baby Of")){
							    patName =labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ labVo.getPatientDetailsTbl().getFirstName();
							}else{
								 patName =labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+". "+ labVo.getPatientDetailsTbl().getFirstName();
							}
							}if(labVo.getPatientDetailsTbl().getMiddleName()!= null){ 
							    patName = patName +" " +labVo.getPatientDetailsTbl().getMiddleName();
							}if(labVo.getPatientDetailsTbl().getLastName()!= null){ 
							    patName = patName +" " +labVo.getPatientDetailsTbl().getLastName();
							} %>
							document.getElementById("patNameh<%=ep%>").innerHTML    = 	'<%=patName%>';
							
				<%    	if(labVo.getPatientDetailsTbl().getDob() != null) {
							ageG	=	util.convertDatetoAge(sdf.format(labVo.getPatientDetailsTbl().getDob()));
						}if(labVo.getSampleCollectRemarks() != null) {
							 sample	=	labVo.getSampleCollectRemarks();
						}
						
						if(labVo.getPatientDetailsTbl().getMasterGenderTbl() != null) {
							if(labVo.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("Male")){
								ageG	=	ageG +"/"+"M";
							}else{
								ageG	=	ageG +"/"+"F";
							}
						}	 %>
						document.getElementById("ageh<%=ep%>").innerHTML    = 	'<%=ageG%>';						
				<%		}if(labVo.getEpisodeDetailsTbl() != null) { 	%>
							document.getElementById("episodeId<%=ep%>").value  	 = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
							document.getElementById("episodeIdh<%=ep%>").innerHTML  	 = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%		if(request.getAttribute("statusType") != null && request.getAttribute("statusType").equals("Acknowledge")){%>
							document.getElementById("statusFromEpsiodeTbl<%=ep%>").value = '<%=labVo.getEpisodeDetailsTbl().getStatus()%>';
				<%		}%>
				<%			if(labVo.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {  %>	
								document.getElementById("refdoc<%=ep%>").innerHTML  	 = 	'<%=labVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc() +" "+ labVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()
								+" "+ labVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()+" "+labVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()%>';
				<%			}
						}if(labVo.getEpisodeServiceRenderedTbl()!= null) { 	%>
							document.getElementById("serviceName<%=ep%>").value	 = 	'<%=labVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
							document.getElementById("serviceNameh<%=ep%>").innerHTML	 = 	'<%=labVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
							document.getElementById("serviceRenderedID<%=ep%>").value	 = '<%=labVo.getEpisodeServiceRenderedTbl().getServiceRenderedId()%>';
							document.getElementById("orderedDate<%=ep%>").innerHTML  	 = 	'<%=sdfT.format(labVo.getEpisodeServiceRenderedTbl().getGeneratedTime())%>';
				<%		}if(labVo.getIsOutsource()==true) { 	%>
							document.getElementById("outSouuce<%=ep%>").checked=true;
							vendorEnable('<%=ep%>');
				<%		}if(labVo.getIsAcknowledged()==true) { 	%>
							document.getElementById("acknowledgementID<%=ep%>").value='Acknowledge';
				<%		}if(labVo.getSampleCollectRemarks() != null) { 
							sample	=	sample.toString().replaceAll("\"", "").replaceAll("\'", "");%>
							document.getElementById("sampleCollectRemarks<%=ep%>").innerHTML	= 	'<%=sample%>';	
							document.getElementById("sampleCollectRemarksh<%=ep%>").innerHTML    = 	'<%=sample%>';
				<%		}if(labVo.getLabSampleRejReasonTbl()!=null){ %>
							if(document.getElementById("rejectionID<%=ep%>")!=null){
								document.getElementById("rejectionID<%=ep%>").value		=	'<%=labVo.getLabSampleRejReasonTbl().getRejectionId()%>';
							}
							
				<%	    }if(labVo.getOrderID() != null) { 	%>
							document.getElementById("orderId<%=ep%>").value		    = 	'<%=labVo.getOrderID()%>';
							document.getElementById("orderIdh<%=ep%>").innerHTML	= 	'<%=labVo.getOrderID()%>';
				<%		}if(labVo.getBarcodeID() != null) { 	%>
							document.getElementById("barcodeId<%=ep%>").value		= 	'<%=labVo.getBarcodeID()%>';
							document.getElementById("barcodeIdh<%=ep%>").innerHTML	= 	'<%=labVo.getBarcodeID()%>';
				<%		}if(labVo.getMasterVendorTbl()!= null) { 	%>
							document.getElementById("vendorID<%=ep%>").value        = 	'<%=labVo.getMasterVendorTbl().getVendorId()%>';
				<%		}if(labVo.getSampleCollectedBy() != null) { 	%>
							document.getElementById("sampClct<%=ep%>").innerHTML	= 	'<%=labVo.getSampleCollectedBy()%>';
				<%		}if(labVo.getAcknowledgedBy() != null && labVo.getRejectedBy() == null) { 	%>
							document.getElementById("ackClct<%=ep%>").innerHTML		= 	'<%=labVo.getAcknowledgedBy()%>';
				<%		}else if(labVo.getRejectedBy()!=null && !request.getAttribute("statusType").toString().equalsIgnoreCase("All")){  %>
					        document.getElementById("ackClct<%=ep%>").innerHTML		= 	'<%=labVo.getRejectedBy()%>';
				<%      }if(labVo.getLabUniqueVal() != null) { 	%>
//alert(<%=labVo.getLabUniqueVal() != null%>);
//alert(<%=labVo.getLabUniqueVal()%>);
							document.getElementById("UniqueNumber<%=ep%>").value		= 	'<%=labVo.getLabUniqueVal()%>';
							document.getElementById("UniqueNumberh<%=ep%>").value	= 	'<%=labVo.getLabUniqueVal()%>';
				<%		}

							ep++;
					}
				}else if(samplelabList!=null && samplelabList.size()>0){
					ArrayList	labList	=	(ArrayList)samplelabList;
					Iterator serListIt	=	labList.iterator();	
					int ep	=	1;
					String sample = "";
					while(serListIt.hasNext()){
						LabSampleMcTbl labVo		=	(LabSampleMcTbl)serListIt.next(); 

						if(statusType != null && !statusType.equals("")){
							if(statusType.equals("Collected")){onload = "Y";}else{onload = "N";}%>
							addRowOfContainers('<%=labVo.getEpisodeServiceRenderedTbl().getPriority()%>','<%=statusType%>');
				<%		}else{%>
							addRowOfContainers('<%=labVo.getEpisodeServiceRenderedTbl().getPriority()%>','Collected');
				<%			onload = "Y";
				  	}
						if(labVo.getPatientDetailsTbl()!= null) { 	%>
							document.getElementById("patientId<%=ep%>").value    = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patientIdh<%=ep%>").innerHTML    = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
				<%			String patName=	"";
							String ageG	  = "";
							if(labVo.getPatientDetailsTbl().getFirstName()!= null){ 
							if(labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc().equalsIgnoreCase("Baby Of")){
							    patName =labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+ labVo.getPatientDetailsTbl().getFirstName();
							}else{
								 patName =labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+". "+ labVo.getPatientDetailsTbl().getFirstName();
							}
							}if(labVo.getPatientDetailsTbl().getMiddleName()!= null){ 
							    patName = patName +" " +labVo.getPatientDetailsTbl().getMiddleName();
							}if(labVo.getPatientDetailsTbl().getLastName()!= null){ 
							    patName = patName +" " +labVo.getPatientDetailsTbl().getLastName();
							} %>
							document.getElementById("patNameh<%=ep%>").innerHTML    = 	'<%=patName%>';
							
				<%    	if(labVo.getPatientDetailsTbl().getDob() != null) {
							ageG	=	util.convertDatetoAge(sdf.format(labVo.getPatientDetailsTbl().getDob()));
						}if(labVo.getSampleCollectRemarks() != null) {
							 sample	=	labVo.getSampleCollectRemarks();
						}
						
						if(labVo.getPatientDetailsTbl().getMasterGenderTbl() != null) {
							if(labVo.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("Male")){
								ageG	=	ageG +"/"+"M";
							}else{
								ageG	=	ageG +"/"+"F";
							}
						}	 %>
						document.getElementById("ageh<%=ep%>").innerHTML    = 	'<%=ageG%>';						
				<%		}if(labVo.getEpisodeDetailsTbl() != null) { 	%>
							document.getElementById("episodeId<%=ep%>").value  	 = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
							document.getElementById("episodeIdh<%=ep%>").innerHTML  	 = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%		if(request.getAttribute("statusType") != null && request.getAttribute("statusType").equals("Acknowledge")){%>
							document.getElementById("statusFromEpsiodeTbl<%=ep%>").value = '<%=labVo.getEpisodeDetailsTbl().getStatus()%>';
				<%		}%>
				<%			if(labVo.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {  %>	
								document.getElementById("refdoc<%=ep%>").innerHTML  	 = 	'<%=labVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()%>';
				<%			}
						}if(labVo.getEpisodeServiceRenderedTbl()!= null) { 	%>
							document.getElementById("serviceName<%=ep%>").value	 = 	'<%=labVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
							document.getElementById("serviceNameh<%=ep%>").innerHTML	 = 	'<%=labVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
							document.getElementById("serviceRenderedID<%=ep%>").value	 = '<%=labVo.getEpisodeServiceRenderedTbl().getServiceRenderedId()%>';
							document.getElementById("orderedDate<%=ep%>").innerHTML  	 = 	'<%=sdfT.format(labVo.getEpisodeServiceRenderedTbl().getGeneratedTime())%>';
				<%		}if(labVo.getIsOutsource()==true) { 	%>
							document.getElementById("outSouuce<%=ep%>").checked=true;
							vendorEnable('<%=ep%>');
				<%		}if(labVo.getIsAcknowledged()==true) { 	%>
							document.getElementById("acknowledgementID<%=ep%>").value='Acknowledge';
				<%		}if(labVo.getSampleCollectRemarks() != null) { 	 
							sample	=	sample.toString().replaceAll("\"", "").replaceAll("\'", "");%>
							document.getElementById("sampleCollectRemarks<%=ep%>").innerHTML	= 	'<%=sample%>';	
							document.getElementById("sampleCollectRemarksh<%=ep%>").innerHTML    = 	'<%=sample%>';
				<%		}if(labVo.getLabSampleRejReasonTbl()!=null){ %>
							if(document.getElementById("rejectionID<%=ep%>")!=null){
								document.getElementById("rejectionID<%=ep%>").value		=	'<%=labVo.getLabSampleRejReasonTbl().getRejectionId()%>';
							}
							
				<%	    }if(labVo.getOrderID() != null) { 	%>
							document.getElementById("orderId<%=ep%>").value		    = 	'<%=labVo.getOrderID()%>';
							document.getElementById("orderIdh<%=ep%>").innerHTML	= 	'<%=labVo.getOrderID()%>';
				<%		}if(labVo.getBarcodeID() != null) { 	%>
							document.getElementById("barcodeId<%=ep%>").value		= 	'<%=labVo.getBarcodeID()%>';
							document.getElementById("barcodeIdh<%=ep%>").innerHTML	= 	'<%=labVo.getBarcodeID()%>';
				<%		}if(labVo.getMasterVendorTbl()!= null) { 	%>
							document.getElementById("vendorID<%=ep%>").value        = 	'<%=labVo.getMasterVendorTbl().getVendorId()%>';
				<%		}if(labVo.getSampleCollectedBy() != null) { 	%>
							document.getElementById("sampClct<%=ep%>").innerHTML	= 	'<%=labVo.getSampleCollectedBy()%>';
				<%		}if(labVo.getAcknowledgedBy() != null && labVo.getRejectedBy() == null) { 	%>
							document.getElementById("ackClct<%=ep%>").innerHTML		= 	'<%=labVo.getAcknowledgedBy()%>';
				<%		}else if(labVo.getRejectedBy()!=null && !request.getAttribute("statusType").toString().equalsIgnoreCase("All")){  %>
					        document.getElementById("ackClct<%=ep%>").innerHTML		= 	'<%=labVo.getRejectedBy()%>';
				<%      }if(labVo.getLabUniqueVal() != null) { 	%>
							document.getElementById("UniqueNumber<%=ep%>").value		= 	'<%=labVo.getLabUniqueVal()%>';
							document.getElementById("UniqueNumberh<%=ep%>").innerHTML	= 	'<%=labVo.getLabUniqueVal()%>';
				<%		}

							ep++;
					}
				}else{
					onload = "N";
					if(request.getAttribute("status") == null) {%>
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Rate', 
				            message:  'No Records Found', 
				            timeout:   2000 
				        });
				<%	}
				}
				   %>
			}
			
			$(function(){
				$('#dateFrom').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			   $('#dateTo').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true,
					changeMonth: true,
					changeYear: true
			   });
			});
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab Sample Acknowledgement', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
		<%		if(request.getAttribute("PatId") != null ) {%>
					document.getElementById("patientID").value    = 	'<%=request.getAttribute("PatId").toString()%>';
		<%		}if(request.getAttribute("labfromDate") != null ) {%>
					document.getElementById("dateFrom").value    = 	'<%=sdf1.format((Date)request.getAttribute("labfromDate"))%>';
		<%		}if(request.getAttribute("labtoDate") != null ) {%>
					document.getElementById("dateTo").value    = 	'<%=sdf1.format((Date)request.getAttribute("labtoDate"))%>';
		<%		}if(request.getAttribute("labdeptID") != null) {%>
					document.getElementById("deptId").value    = 	'<%=request.getAttribute("labdeptID").toString()%>';
		<%		}if(request.getAttribute("labserviceName")!= null){ %>
			       document.getElementById("serviceName").value    = 	'<%=request.getAttribute("labserviceName").toString()%>';
				   document.getElementById("serviceId").value    = 	'<%=request.getAttribute("labserviceID").toString()%>';
		<%      }if(request.getAttribute("statusType") != null ) {
					String sType	=	 request.getAttribute("statusType").toString();
					if(sType.equalsIgnoreCase("Collected")){ %>
						document.getElementById("status1").checked=true;
		<%			}else if(sType.equalsIgnoreCase("Acknowledge")){ %>
						document.getElementById("status2").checked=true;
		<%			}else if(sType.equalsIgnoreCase("Outsourced")){ %>
						document.getElementById("status3").checked=true;
		<%			}else if(sType.equalsIgnoreCase("Rejected")){ %>
		                document.getElementById("status5").checked=true;
		<%			}else if(sType.equalsIgnoreCase("All")){ %>
						document.getElementById("status4").checked=true;
		<%			}  
				}    %>
			});

			
			//Auto Complete Manager
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientStatusOpenPrint",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600,
							"max-height":'200px',
							"overflow-y": 'auto',
							"overflow-x": 'hidden'
						});					
						},
					select: function( event, ui ) {
						$( "#patientID" ).val( ui.item.id );
							document.getElementById("patientID").readOnly=true;
							return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientID").value='';
							return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					 .append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchServicesForClinicalRecord",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#serviceId" ).val( ui.item.matId);
					document.getElementById("serviceName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';
						document.getElementById("serviceId").value='';
						return false;
					}else{
						document.getElementById("serviceName").readOnly=true;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true;
					}
				}
				if (isValid) {
					this.value = previousValue
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.matName +"=>"+item.matGrpName+"=>"+item.matDeptName+"</a>" )
				.appendTo( ul );
				
			};	
		});
			
			function resetPatientValue(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
			}
		    
			function resetServiceValue(){
				document.getElementById('serviceId').value="";
				document.getElementById('serviceName').value="";
				document.getElementById('serviceName').readOnly=false;
		    }
			
			function addRowOfContainers(val,res) {
				var mlastRow=document.getElementById('containerDetailsTbl').rows.length-1;
				var tbl = document.getElementById('containerDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell1 = row.insertCell(0);
					cell1.width="2%";
					var textNode1 = document.createTextNode('Check');
					cell1.appendChild(textNode1);
					
					var cell2 = row.insertCell(1);
					cell2.width="7%";
					var textNode2 = document.createTextNode('Patient ID');
					cell2.appendChild(textNode2);
					
					var cell22 = row.insertCell(2);
					cell22.width="9%";
					var textNode22 = document.createTextNode('Patient Name');
					cell22.appendChild(textNode22);
					
					var cell222 = row.insertCell(3);
					cell222.width="10%";
					var textNode222 = document.createTextNode('Age/Sex   ');
					cell222.appendChild(textNode222);
					
					var cell233 = row.insertCell(4);
					cell233.width="9%";
					var textNode233 = document.createTextNode('Ref.Doctor');
					cell233.appendChild(textNode233);
					
					var cell3 = row.insertCell(5);
					cell3.width="9%";
					var textNode3 = document.createTextNode('Encounter ID');
					cell3.appendChild(textNode3);  
					
					var cell4 = row.insertCell(6);
					cell4.width="7%";
					var textNode4 = document.createTextNode('Order ID');
					cell4.appendChild(textNode4);
					
					var cell41 = row.insertCell(7);
					cell41.width="7%";
					var textNode41 = document.createTextNode('Barcode ID');
					cell41.appendChild(textNode41);
					
					var cell5 = row.insertCell(8);
					cell5.width="11%";
					var textNode5 = document.createTextNode('Service Name');
					cell5.appendChild(textNode5);
					
					var cell6 = row.insertCell(9);
					cell6.width="2%";
					var textNode6 = document.createTextNode('Out Source');
					cell6.appendChild(textNode6);
					
					var cell7 = row.insertCell(10);
					cell7.width="5%";
					var textNode7 = document.createTextNode('Acknowledge');
					cell7.appendChild(textNode7);
					
					var cell8 = row.insertCell(11);
					cell8.width="5%";
					var textNode8 = document.createTextNode('Vendor List');
					cell8.appendChild(textNode8);
					
					var cell8 = row.insertCell(12);
					cell8.width="5%";
					var textNode8 = document.createTextNode('Ordered Date');
					cell8.appendChild(textNode8);
					var cell81 = row.insertCell(13);
					cell81.width="5%";
					var textNode81 = document.createTextNode('Collected Person');
					cell81.appendChild(textNode81);
                    if(res=="Rejected"){
						var cell82 = row.insertCell(14);
						cell82.width="5%";
						var textNode82 = document.createTextNode('Rejected Person');
						cell82.appendChild(textNode82);
					}else{
						var cell82 = row.insertCell(14);
						cell82.width="5%";
						var textNode82 = document.createTextNode('Acknowledge Person');
						cell82.appendChild(textNode82);
					}
					
					var cell222 = row.insertCell(15);
					cell222.width="5%";
					var textNode222 = document.createTextNode('Sample Collect Remarks');
					cell222.appendChild(textNode222); 
					
					var cell223 = row.insertCell(16);
					cell223.width="7%";
					var textNode223 = document.createTextNode('Unique Number');
					cell223.appendChild(textNode223); 
					
					if(res=="Acknowledge" || res=="Rejected"){
						var cell231 = row.insertCell(17);
						cell231.width="9%";
						var textNode88 = document.createTextNode('Rejection Reason');
						cell231.appendChild(textNode88);
					}
					
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('containerDetailsTblLength').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					if(val == '1'){
						$(row).addClass('withPriorityCss');
					}
					var cell11 		= 	row.insertCell(0);
					var el111 		= 	document.createElement('input');
					el111.type 		= 	'checkbox';
					el111.name 		= 	'labcheckID' + iteration;
					el111.id 		= 	'labcheckID' + iteration;
					el111.onclick	    =	function(){enableRej()}
					cell11.appendChild(el111);
					
					var cell1 		= 	row.insertCell(1);
					var el11 		= 	document.createElement('input');
					el11.type 		= 	'hidden';
					el11.name 		= 	'patientId' + iteration;
					el11.id 		= 	'patientId' + iteration;
					el11.size		=	13;
					el11.readOnly	=	true;
					cell1.appendChild(el11);
					
					var el11h 		= 	document.createElement('label');
					el11h.name 		= 	'patientIdh' + iteration;
					el11h.id 		= 	'patientIdh' + iteration;
					cell1.appendChild(el11h);
					
					var cell111 		= 	row.insertCell(2);
					var el1111 		= 	document.createElement('input');
					el1111.type 	= 	'hidden';
					el1111.name 	= 	'patName' + iteration;
					el1111.id 		= 	'patName' + iteration;
					//el1111.size		=	13;
					el1111.readOnly	=	true;
					cell111.appendChild(el1111);
					
					var el1111h     = 	document.createElement('label');
					el1111h.name 	= 	'patNameh' + iteration;
					el1111h.id 		= 	'patNameh' + iteration;
					cell111.appendChild(el1111h);
					
					var cell111a 	= 	row.insertCell(3);
					var el1111ha    = 	document.createElement('label');
					el1111ha.name 	= 	'ageh' + iteration;
					el1111ha.id 	= 	'ageh' + iteration;
					el1111ha.size	=	15;
					cell111a.appendChild(el1111ha);
					
					var cell111d 	= 	row.insertCell(4);
					var el1111hd    = 	document.createElement('label');
					el1111hd.name 	= 	'refdoc' + iteration;
					el1111hd.id 	= 	'refdoc' + iteration;
					cell111d.appendChild(el1111hd);
					
					var cell3 		= 	row.insertCell(5);
					var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'episodeId' + iteration;
					el13.id 		= 	'episodeId' + iteration;
					el13.size		=	13;
					el13.readOnly	=	true;
					cell3.appendChild(el13);
					
					var el13h    	= 	document.createElement('label');
					el13h.name 		= 	'episodeIdh' + iteration;
					el13h.id 		= 	'episodeIdh' + iteration;
					cell3.appendChild(el13h);
					
					var cell31 		= 	row.insertCell(6);
					var el131 		= 	document.createElement('input');
					el131.type 		= 	'hidden';
					el131.name 		= 	'orderId' + iteration;
					el131.id 		= 	'orderId' + iteration;
					el131.size		=	13;
					el131.readOnly	=	true;
					cell31.appendChild(el131);
					
					var el131h    	= 	document.createElement('label');
					el131h.name 	= 	'orderIdh' + iteration;
					el131h.id 		= 	'orderIdh' + iteration;
					cell31.appendChild(el131h);
					
					var cell312 	= 	row.insertCell(7);
					var el1312 		= 	document.createElement('input');
					el1312.type 	= 	'hidden';
					el1312.name 	= 	'barcodeId' + iteration;
					el1312.id 		= 	'barcodeId' + iteration;
					el1312.size		=	13;
					el1312.readOnly	=	true;
					cell312.appendChild(el1312);
					
					var el1312h    	= 	document.createElement('label');
					el1312h.name 	= 	'barcodeIdh' + iteration;
					el1312h.id 		= 	'barcodeIdh' + iteration;
					cell312.appendChild(el1312h);
					
					var cell4 		= 	row.insertCell(8);
					var el14 		= 	document.createElement('input');
					el14.type 		= 	'hidden';
					el14.name 		= 	'serviceName' + iteration;
					el14.id 		= 	'serviceName' + iteration;
					el14.readOnly	=	true;
					cell4.appendChild(el14);
					
					var el14h    	= 	document.createElement('label');
					el14h.name 		= 	'serviceNameh' + iteration;
					el14h.id 		= 	'serviceNameh' + iteration;
					cell4.appendChild(el14h);
					
					var el15 		= 	document.createElement('input');
					el15.type 		= 	'hidden';
					el15.name 		= 	'serviceRenderedID' + iteration;
					el15.id 		= 	'serviceRenderedID' + iteration;
					el15.size		=	5;
					el15.readOnly	=	true;
					cell4.appendChild(el15);
					
					
					var cell8 		= 	row.insertCell(9);
					var el18 		= 	document.createElement('input');
					el18.type 		= 	'checkbox';
					el18.name 		= 	'outSouuce' + iteration;
					el18.id 		= 	'outSouuce' + iteration;
					//el18.size		=	6;
					el18.value		=	"OutSouuce";
					el18.onchange	=	function(){vendorEnable(iteration)}
					cell8.appendChild(el18);
					
					var cell22 		= 	row.insertCell(10);
					var el22 		= 	document.createElement('SELECT') ;
					el22.name 		= 	'acknowledgementID' + iteration;
					el22.id 		= 	'acknowledgementID' + iteration;
					el22.className	=	'input_field_sdropdown';
					var objOption1 	= 	document.createElement('option') ;  
					objOption1.text	=	"Acknowledge"; 
					objOption1.value=	"Acknowledge";
					el22.options.add(objOption1) 
					var objOption2 	= 	document.createElement('option') ;  
					objOption2.text	=	"Wait"; 
					objOption2.value=	"Wait";
					//el22.options.add(objOption2) 
					cell22.appendChild(el22);
					
					var cell23 		= 	row.insertCell(11);
					var el23 		= 	document.createElement('SELECT') ;
					el23.name 		= 	'vendorID' + iteration;
					el23.id 		= 	'vendorID' + iteration;
					el23.disabled	=	true;
					el23.className	=	'input_field_sdropdown validate[required]';
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el23.options.add(objOption)
					
					
					
					
					
					
		<% 			try {
						Hashtable ht			=	 util.getVendorListForLaboratory();
						ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
						String id				=	""; 
						String desc				=	"";
						for(int i=0;i<listOfIds.size();i++) {
							id 					= 	listOfIds.get(i).toString();
							desc 				= 	ht.get(id).toString();	%>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el23.options.add(objOption1);
			<%			}
					} catch (Exception ex) {
						ex.printStackTrace();
					}	%>
					cell23.appendChild(el23);
					
					

					var cell12 		= 	row.insertCell(12);
					var el12h 		= 	document.createElement('label');
					el12h.name 		= 	'orderedDate' + iteration;
					el12h.id 		= 	'orderedDate' + iteration;
					cell12.appendChild(el12h);
					var cellg1	= 	row.insertCell(13);
					var elg1    = 	document.createElement('label');
					elg1.name 	= 	'sampClct' + iteration;
					elg1.id 	= 	'sampClct' + iteration;
					cellg1.appendChild(elg1);

					var cellg11	= 	row.insertCell(14);
					var elg11    = 	document.createElement('label');
					elg11.name 	= 	'ackClct' + iteration;
					elg11.id 	= 	'ackClct' + iteration;
					cellg11.appendChild(elg11);
					
					var cell1112 		= 	row.insertCell(15);
					var el11112 		= 	document.createElement('input');
					el11112.type 		= 	'hidden';
					el11112.name 		= 	'sampleCollectRemarks' + iteration;
					el11112.id 			= 	'sampleCollectRemarks' + iteration;
					el11112.size		=	13;
					el11112.readOnly	=	true;
					cell1112.appendChild(el11112);
					
					var el11112h     = 	document.createElement('label');
					el11112h.name 	 = 	'sampleCollectRemarksh' + iteration;
					el11112h.id 	 = 	'sampleCollectRemarksh' + iteration;
					cell1112.appendChild(el11112h);
					
					var cell11121 		= 	row.insertCell(16);
					var el111121 		= 	document.createElement('label');
					el111121.type 		= 	'hidden';
					el111121.name 		= 'UniqueNumber' + iteration;
					el111121.id 		= 'UniqueNumber' + iteration;
					el111121.size		=	13;
					el111121.readOnly	=	true;
					cell11121.appendChild(el111121);
						
					var el11112h1     = 	document.createElement('input');
					el11112h1.setAttribute('maxlength', 20);
					el11112h1.setAttribute('type', 'text');
					
					el11112h1.name 	 = 	'UniqueNumberh' + iteration;
					el11112h1.id 	 = 	'UniqueNumberh' + iteration;
					
					cell11121.appendChild(el11112h1);
						
					if(res=="Acknowledge" || res=="Rejected"){	
						var cell231		= 	row.insertCell(17);
						var el231 		= 	document.createElement('SELECT') ;
						el231.name 		= 	'rejectionID' + iteration;
						el231.id 		= 	'rejectionID' + iteration;
						el231.className	=	'input_field_sdropdown';
						var objOption1 	= 	document.createElement('option') ; 
						//el231.setAttribute('class','input_field_medium validate[required]');
						objOption1.text	=	"Select"; 
						objOption1.value	=	"";
						el231.options.add(objOption1)
						
				<% 			try {
							Hashtable ht			=	 util.getRejectedId();
							ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
							String id					=	""; 
							String desc				=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 					= 	listOfIds.get(i).toString().trim();
								desc 				= 	ht.get(id).toString();	%>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el231.options.add(objOption1);
				<%			}
						} catch (Exception ex) {
							ex.printStackTrace();
						}	%>
						cell231.appendChild(el231);
					}
					if(res=="Acknowledge"){
						var cell644 	= 	row.insertCell(18);
						var el1644		= 	document.createElement('input');
						el1644.type 	= 	'hidden';
						el1644.name 	= 	'statusFromEpsiodeTbl' + iteration;
						el1644.id 		= 	'statusFromEpsiodeTbl' + iteration;
						el1644.size		=	13;
						el1644.readOnly	=	true;
						cell644.appendChild(el1644);
					}
				}
			}
			
			function vendorEnable(id){
				if(document.getElementById("outSouuce"+id).checked ){
					document.getElementById("vendorID"+id).disabled=false;				
				}else{
					document.getElementById("vendorID"+id).value="";
					document.getElementById("vendorID"+id).disabled=true;					
				} 
			}
			
			function checkValidation(){
				if(document.getElementById("patientID").value!="" || document.getElementById("dateFrom").value!="" || document.getElementById("dateTo").value!="" || document.getElementById("deptId").value!="" || document.getElementById("serviceName").value!=""){
					return true;
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    '', 
					message:  'Please Select Any One Option', 
					timeout:   2000 
				});
				return false;
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Lab Sample Acknowledgement</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveLabAck.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right" width="47%" >Patient ID</td>
							<td width=53%><input type="text" maxlength="14" name="patientID"  id="patientID"  />&nbsp;&nbsp;
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetPatientValue()"/> 
							</td>
						</tr>
						<tr>
							<% 	Date d= new Date();
								String currDate=sdf1.format(d);%>
							<td align="right" width=47%>Date [From - To] </td>
							<td><input type="text" name="dateFrom" id="dateFrom" class="input_field_medium validate[custom[custdate]] text-input datepicker" value="<%=currDate%>"/>	-  <input type="text" name="dateTo" id="dateTo" class="input_field_medium validate[custom[custdate],future[#dateFrom]] text-input datepicker " value="<%=currDate%>"/></td>
						</tr>
						<tr>
							<td align="right">Department</td>							
							<td align="left">
								<select id="deptId" name="deptId" class="input_field_mdropdown" >
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getLabDepartmentList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										String id				=	""; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();%>
												<option value="<%=id%>"><%=desc%></option>
					<%					  	}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="47%" >Service Name</td>
							<td width=53%><input type="text" size="25" class="input_field_medium" name="serviceName" id="serviceName">&nbsp;&nbsp;
							<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/> 
							</td>
						</tr>
						<tr>
							<td align="right">Status</td>
							<td>
								<input type="radio"  id="status1" name="status" value="Collected" checked=true>Collected&nbsp;&nbsp;
								<input type="radio"  id="status2" name="status" value="Acknowledge">Acknowledged&nbsp;&nbsp;
								<input type="radio"  id="status3" name="status" value="Outsourced">Outsourced&nbsp;&nbsp;
								<input type="radio"  id="status4" name="status" value="All">All&nbsp;&nbsp;
								<input type="radio"  id="status5" name="status" value="Rejected">Rejected&nbsp;&nbsp;

							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">
								<input type="submit" id="searchSample" name="searchSample" value="Search" onclick="set('searchAcknowledge');return checkValidation();" />
								<input type="hidden" name="serviceId"  id="serviceId">
								<input type="hidden" name="rejectionID"  id="rejectionID">
							</td>
						</tr>
						<tr>
							<td colspan="2"> 
								<div style="width:100%; height:300px; overflow:auto; border:1px solid;">
									<table id="containerDetailsTbl" border="0" width="300%"  style="table-layout: fixed;">
										<input type="hidden" name="containerDetailsTblLength" id="containerDetailsTblLength" />
									</table>
								</div>
							</td>
						</tr>
						<tr>
							<td align="left" colspan="2">
						<%	if((request.getAttribute("statusType") != null && request.getAttribute("statusType").toString().equalsIgnoreCase("Collected") && request.getAttribute("labSampList") != null && !request.getAttribute("labSampList").equals("")) || onload.equals("Y")) {%>	
							<input type="submit" id="saveAck" name="saveAck" value="Save Acknowledge" class="addPointerEvents" onclick="set('saveAknowledge');return checkPrintCheckBox();" />
						<%  }else if(request.getAttribute("statusType") != null && request.getAttribute("statusType").toString().equalsIgnoreCase("Acknowledge")&& ((request.getAttribute("labSampList") != null && !request.getAttribute("labSampList").equals(""))
																																								|| (samplelabList!=null && samplelabList.size()>0))){%>
						        <table width="100%">
								    <tr>
									    <td><input type="submit" id="rejAck" name="rejAck" value="Reject"  onclick="set('rejectAknowledge');return checkRejectReson();" />&nbsp;&nbsp;<span>***Please check the above and click here for rejection***</span></td>
										<td align="right"><input type="submit" id="updateAck" name="updateAck" value="update"  class="addPointerEvents" onclick="set('saveAknowledge');return checkPrintCheckBox();" /></td>
									</tr>	
								</table>	
						<%  }else if(request.getAttribute("statusType") != null && request.getAttribute("statusType").toString().equalsIgnoreCase("Outsourced")&& ((request.getAttribute("labSampList") != null && !request.getAttribute("labSampList").equals(""))
																																								|| (samplelabList!=null && samplelabList.size()>0))){%>
							    <input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('saveAknowledge');return checkPrintCheckBox();" />
						<%  } %>	
							<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>