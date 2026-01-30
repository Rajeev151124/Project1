<%@page import="com.cgsl.neura.bean.LabSampleMcTbl"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean. RadiologyPatientAcknowledgementTbl"%>
<%@page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Calendar"%>
<%@ page import="com.cgsl.neura.clinical.RadiologyDAO"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.RadiologyPatientAcknowledgementTbl" scope="page" />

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
			SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
		    Date d= new Date();
			String currDate=sdf1.format(d);
			String onload = "Y";				
		%>
			function set(target) {
					$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.radiologyacknowledge.dispatch.value	=	target;	
			}
			
			function loadValues() {
		       <% ArrayList<RadiologyPatientAcknowledgementTbl> sampleradiologyList	=	new ArrayList<RadiologyPatientAcknowledgementTbl>();
				String dateInString =new SimpleDateFormat("dd/MM/yyyy").format(new Date());
				Date fDate = util.convertStringToDateFormat(dateInString);
				Date tDate = util.convertStringToDateFormat(dateInString);
				if(request.getAttribute("radiologyfromDate") != null){
					fDate = (Date)request.getAttribute("radiologyfromDate");
				}
				if(request.getAttribute("radiologytoDate") != null){
					tDate = (Date)request.getAttribute("radiologytoDate");
				}
				RadiologyDAO radiologyDAO 	= 	 new RadiologyDAO();
				String statusType 		= 	 "";
				if(request.getAttribute("statusType") != null)
					statusType 	= 	request.getAttribute("statusType").toString();
				if(statusType != null && statusType.equalsIgnoreCase("Pending")){
					sampleradiologyList	=	radiologyDAO.searchRadilogyPending("", fDate, tDate, "","","", statusType);
				}else if(statusType != null && statusType.equalsIgnoreCase("Acknowledged")){
					sampleradiologyList  =	radiologyDAO.searchRadiologyAcknowledge("", fDate, tDate, "","","", statusType);
				}else if(statusType != null && statusType.equalsIgnoreCase("Outsourced")){
					sampleradiologyList  =	radiologyDAO.searchRadiologyAckOutSouce("", fDate, tDate, "","","", statusType);
				}else if(statusType != null && statusType.equalsIgnoreCase("Rejected")){
					sampleradiologyList  =	radiologyDAO.searchRadiologyAckRejSearch("", fDate, tDate, "","","", statusType);
				}else{
					onload = "Y";
					sampleradiologyList	=	radiologyDAO.searchRadilogyPending("", fDate, tDate, "","","", "Pending");
				}
		       if(request.getAttribute("radiologySampList") != null && !request.getAttribute("radiologySampList").equals("")) {
					onload = "N";
					ArrayList	radiologyList	=	(ArrayList)request.getAttribute("radiologySampList");
					Iterator serListIt	=	radiologyList.iterator();	
					int ep	=	1;
					while(serListIt.hasNext()){
						RadiologyPatientAcknowledgementTbl radiologyVo		=	(RadiologyPatientAcknowledgementTbl)serListIt.next();  	
							if(radiologyVo.getEpisodeServiceRenderedTbl()!=null && radiologyVo.getMsMatServiceHeaderSpTbl()!=null) { %>
								addRowOfContainers('<%=radiologyVo.getEpisodeServiceRenderedTbl().getPriority()%>','<%= radiologyVo.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>','<%= request.getAttribute("statusType").toString()%>','<%= ep%>');
						<%		if(radiologyVo.getPatientAcknowledgementId()!=null){	%>
										document.getElementById("patientAcknowledgementId<%=ep%>").value    = 	'<%=radiologyVo.getPatientAcknowledgementId()%>';
										document.getElementById("patientAcknowledgementId<%=ep%>").disabled=true;
							<%	}else{ %>
									document.getElementById("patientAcknowledgementId<%=ep%>").disabled=false;
						<%		}if(radiologyVo.getMasterRadiologyTestTypeTbl()!= null) { %>
						            document.getElementById("testType<%=ep%>").value    = 	'<%=radiologyVo.getMasterRadiologyTestTypeTbl().getTestTypeId()%>';
						<%		}if(radiologyVo.getPatientDetailsTbl()!= null) { 	%>
									document.getElementById("patientId<%=ep%>").value    = 	'<%=radiologyVo.getPatientDetailsTbl().getPatientId()%>';
									document.getElementById("patientIdh<%=ep%>").innerHTML    = 	'<%=radiologyVo.getPatientDetailsTbl().getPatientId()%>';
						<%			String patName=	"";
									String ageG	  = "";
									if(radiologyVo.getPatientDetailsTbl().getFirstName()!= null){ 
										patName = radiologyVo.getPatientDetailsTbl().getFirstName();
									}if(radiologyVo.getPatientDetailsTbl().getLastName()!= null){ 
										patName = patName +" " +radiologyVo.getPatientDetailsTbl().getLastName();
									}%>
									document.getElementById("patNameh<%=ep%>").innerHTML    = 	'<%=patName%>';
						<%    	if(radiologyVo.getPatientDetailsTbl().getPatientStatus()!=null && !radiologyVo.getPatientDetailsTbl().getPatientStatus().equals("")
								 && !radiologyVo.getPatientDetailsTbl().getPatientStatus().equals("Active") && !radiologyVo.getPatientDetailsTbl().getPatientStatus().equals("Inactive")){
									ageG = radiologyVo.getPatientDetailsTbl().getPatientStatus();
								}else if(radiologyVo.getPatientDetailsTbl().getDob() != null) {
									String dobStr = radiologyVo.getPatientDetailsTbl().getDob()+"";
									int year = Calendar.getInstance().get(Calendar.YEAR);
									int dob = Integer.parseInt(dobStr.substring(0,4));
									if(dob > 1900 && year > 1900){
										ageG = year - dob + "";
									}
								}
								/* if(radiologyVo.getPatientDetailsTbl().getMasterGenderTbl() != null) {
									if(radiologyVo.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")){
										ageG	=	ageG +"/"+"M";
									}else{
										ageG	=	ageG +"/"+"F";
									} */
									//Gender always came F from FrontEnd so  that change to substring formula 1-M ,0-F
									if(radiologyVo.getPatientDetailsTbl().getMasterGenderTbl() != null) {
										String gender = radiologyVo.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
										if(gender!=null && gender.length()>1){
											ageG	=	ageG +"/"+gender.substring(0,1);
										}
									
								}	 %>
									document.getElementById("ageh<%=ep%>").innerHTML    = 	'<%=ageG%>';
						<%		}if(radiologyVo.getEpisodeDetailsTbl() != null) { 
							String refdoc = null;
							if(radiologyVo!=null && radiologyVo.getEpisodeDetailsTbl() !=null && radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null 
									&& radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl() != null){
								refdoc = radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc() +" "+ radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()
										+" "+ radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()+" "+ radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}%>
									document.getElementById("episodeId<%=ep%>").value  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEpisodeId()%>';
									document.getElementById("episodeIdh<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEpisodeId()%>';
						<%			if(radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {  %>	
										document.getElementById("refdoc<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()%>';
						<%			}if(refdoc != null) {  %>	
										document.getElementById("refdoc<%=ep%>").innerHTML  	 = 	'<%=refdoc%>';
						<%			}if(radiologyVo.getEpisodeDetailsTbl().getBedName() != null && !radiologyVo.getEpisodeDetailsTbl().getBedName().equals("")) {%>
										document.getElementById("bedNo<%=ep%>").innerHTML  	 = '<%=radiologyVo.getEpisodeDetailsTbl().getBedName()%>';
						<%			}
									
								}if(radiologyVo.getEpisodeServiceRenderedTbl()!= null && radiologyVo.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null) { 	%>
									document.getElementById("serviceName<%=ep%>").value	         = 	'<%=radiologyVo.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
									document.getElementById("serviceNameh<%=ep%>").innerHTML	 = 	'<%=radiologyVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
									document.getElementById("serviceRenderedID<%=ep%>").value	 =  '<%=radiologyVo.getEpisodeServiceRenderedTbl().getServiceRenderedId()%>';
									document.getElementById("orderedDate<%=ep%>").innerHTML  	 = 	'<%=sdfT.format(radiologyVo.getEpisodeServiceRenderedTbl().getGeneratedTime())%>';
									document.getElementById("orderId<%=ep%>").value	 			 =  '<%=radiologyVo.getEpisodeServiceRenderedTbl().getOrderId()%>';
									document.getElementById("orderIdh<%=ep%>").innerHTML  	     = 	'<%=radiologyVo.getEpisodeServiceRenderedTbl().getOrderId()%>';
						 <%		}if(radiologyVo.getIsOutsourced()!= null && radiologyVo.getIsOutsourced() == 1) { 	%>
										document.getElementById("outSouuce<%=ep%>").checked=true;
										vendorEnable('<%=ep%>'); 
						<%		} if(radiologyVo.getMasterVendorTbl()!= null) { 	%>
									document.getElementById("vendorID<%=ep%>").value        = 	'<%=radiologyVo.getMasterVendorTbl().getVendorId()%>';			
								
						 <%		}if(radiologyVo.getGeneratedBy() != null && radiologyVo.getRejectedBy() == null ) { 	%>
									document.getElementById("ackClct<%=ep%>").innerHTML		= 	'<%=radiologyVo.getGeneratedBy()%>';
						<%		}if(radiologyVo.getRejectedBy() != null ) { 	%>
									document.getElementById("ackClct<%=ep%>").innerHTML		= 	'<%=radiologyVo.getRejectedBy()%>';
						<%		}if(radiologyVo.getNuclearMedRejReasonTble()!=null){%>
							        document.getElementById("rejectionID<%=ep%>").value		=	'<%=radiologyVo.getNuclearMedRejReasonTble().getRejectionId()%>';
						<%		}if(radiologyVo.getMasterCancerHistoryTbl()!=null && radiologyVo.getMasterCancerHistoryTbl().getCancerId()!=null){%>
				        			document.getElementById("historyID<%=ep%>").value		=	'<%=radiologyVo.getMasterCancerHistoryTbl().getCancerId()%>';
						<%		}
							}
							ep++;
					}
				}else if(sampleradiologyList != null && sampleradiologyList.size() > 0 ){
					ArrayList	radiologyList	=	(ArrayList)sampleradiologyList;
					Iterator serListIt	=	radiologyList.iterator();	
					int ep	=	1;
					while(serListIt.hasNext()){
						RadiologyPatientAcknowledgementTbl radiologyVo		=	(RadiologyPatientAcknowledgementTbl)serListIt.next();  	
							if(radiologyVo.getEpisodeServiceRenderedTbl()!=null && radiologyVo.getMsMatServiceHeaderSpTbl()!=null) { 
							if(request.getAttribute("statusType") != null){%>
							if(statusType.equals("Pending")){onload = "Y";}else{onload = "N";}
								addRowOfContainers('<%=radiologyVo.getEpisodeServiceRenderedTbl().getPriority()%>','<%= radiologyVo.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>','<%= request.getAttribute("statusType").toString()%>','<%= ep%>');
							<%}else{%>
								addRowOfContainers('<%=radiologyVo.getEpisodeServiceRenderedTbl().getPriority()%>','<%= radiologyVo.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>',"Pending",'<%= ep%>');
						<% onload = "Y";
						}
							if(radiologyVo.getPatientAcknowledgementId()!=null){	%>
										document.getElementById("patientAcknowledgementId<%=ep%>").value    = 	'<%=radiologyVo.getPatientAcknowledgementId()%>';
										document.getElementById("patientAcknowledgementId<%=ep%>").disabled=true;
							<%	}else{ %>
									document.getElementById("patientAcknowledgementId<%=ep%>").disabled=false;
						<%		}if(radiologyVo.getMasterRadiologyTestTypeTbl()!= null) { %>
						            document.getElementById("testType<%=ep%>").value    = 	'<%=radiologyVo.getMasterRadiologyTestTypeTbl().getTestTypeId()%>';
						<%		}if(radiologyVo.getPatientDetailsTbl()!= null) { 	%>
									document.getElementById("patientId<%=ep%>").value    = 	'<%=radiologyVo.getPatientDetailsTbl().getPatientId()%>';
									document.getElementById("patientIdh<%=ep%>").innerHTML    = 	'<%=radiologyVo.getPatientDetailsTbl().getPatientId()%>';
						<%			String patName=	"";
									String ageG	  = "";
									if(radiologyVo.getPatientDetailsTbl().getFirstName()!= null){ 
										patName = radiologyVo.getPatientDetailsTbl().getFirstName();
									}if(radiologyVo.getPatientDetailsTbl().getLastName()!= null){ 
										patName = patName +" " +radiologyVo.getPatientDetailsTbl().getLastName();
									}%>
									document.getElementById("patNameh<%=ep%>").innerHTML    = 	'<%=patName%>';
						<%    	if(radiologyVo.getPatientDetailsTbl().getPatientStatus()!=null && !radiologyVo.getPatientDetailsTbl().getPatientStatus().equals("")
								 && !radiologyVo.getPatientDetailsTbl().getPatientStatus().equals("Active") && !radiologyVo.getPatientDetailsTbl().getPatientStatus().equals("Inactive")){
									ageG = radiologyVo.getPatientDetailsTbl().getPatientStatus();
								}else if(radiologyVo.getPatientDetailsTbl().getDob() != null) {
									String dobStr = radiologyVo.getPatientDetailsTbl().getDob()+"";
									int year = Calendar.getInstance().get(Calendar.YEAR);
									int dob = Integer.parseInt(dobStr.substring(0,4));
									if(dob > 1900 && year > 1900){
										ageG = year - dob + "";
									}
								}
								/* if(radiologyVo.getPatientDetailsTbl().getMasterGenderTbl() != null) {
									if(radiologyVo.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")){
										ageG	=	ageG +"/"+"M";
									}else{
										ageG	=	ageG +"/"+"F";
									} */
									//Gender always came F from FrontEnd so  that change to substring formula 1-M ,0-F
									if(radiologyVo.getPatientDetailsTbl().getMasterGenderTbl() != null) {
										String gender = radiologyVo.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
										if(gender!=null && gender.length()>1){
											ageG	=	ageG +"/"+gender.substring(0,1);
										}
									
								}	 %>
									document.getElementById("ageh<%=ep%>").innerHTML    = 	'<%=ageG%>';
						<%		}if(radiologyVo.getEpisodeDetailsTbl() != null) { 
							String refdoc = null;
							if(radiologyVo !=null && radiologyVo.getEpisodeDetailsTbl()!=null && radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null 
									&& radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl() != null){
								refdoc = radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc() +" "+ radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()
										+" "+ radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()+" "+ radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}%>
									document.getElementById("episodeId<%=ep%>").value  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEpisodeId()%>';
									document.getElementById("episodeIdh<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEpisodeId()%>';
						<%			if(radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {  %>	
										document.getElementById("refdoc<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()%>';
						<%			}if(refdoc != null) {  %>	
										document.getElementById("refdoc<%=ep%>").innerHTML  	 = 	'<%=refdoc%>';
						<%			}if(radiologyVo.getEpisodeDetailsTbl().getBedName() != null && !radiologyVo.getEpisodeDetailsTbl().getBedName().equals("")) {%>
										document.getElementById("bedNo<%=ep%>").innerHTML  	 = '<%=radiologyVo.getEpisodeDetailsTbl().getBedName()%>';
						<%			}
									
								}if(radiologyVo.getEpisodeServiceRenderedTbl()!= null && radiologyVo.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null) { 	%>
									document.getElementById("serviceName<%=ep%>").value	         = 	'<%=radiologyVo.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
									document.getElementById("serviceNameh<%=ep%>").innerHTML	 = 	'<%=radiologyVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
									document.getElementById("serviceRenderedID<%=ep%>").value	 =  '<%=radiologyVo.getEpisodeServiceRenderedTbl().getServiceRenderedId()%>';
									document.getElementById("orderedDate<%=ep%>").innerHTML  	 = 	'<%=sdfT.format(radiologyVo.getEpisodeServiceRenderedTbl().getGeneratedTime())%>';
									document.getElementById("orderId<%=ep%>").value	 			 =  '<%=radiologyVo.getEpisodeServiceRenderedTbl().getOrderId()%>';
									document.getElementById("orderIdh<%=ep%>").innerHTML  	     = 	'<%=radiologyVo.getEpisodeServiceRenderedTbl().getOrderId()%>';
						 <%		}if(radiologyVo.getIsOutsourced()!= null && radiologyVo.getIsOutsourced() == 1) { 	%>
										document.getElementById("outSouuce<%=ep%>").checked=true;
										vendorEnable('<%=ep%>'); 
						<%		} if(radiologyVo.getMasterVendorTbl()!= null) { 	%>
									document.getElementById("vendorID<%=ep%>").value        = 	'<%=radiologyVo.getMasterVendorTbl().getVendorId()%>';			
								
						 <%		}if(radiologyVo.getGeneratedBy() != null && radiologyVo.getRejectedBy() == null ) { 	%>
									document.getElementById("ackClct<%=ep%>").innerHTML		= 	'<%=radiologyVo.getGeneratedBy()%>';
						<%		}if(radiologyVo.getRejectedBy() != null ) { 	%>
									document.getElementById("ackClct<%=ep%>").innerHTML		= 	'<%=radiologyVo.getRejectedBy()%>';
						<%		}if(radiologyVo.getNuclearMedRejReasonTble()!=null){%>
							        document.getElementById("rejectionID<%=ep%>").value		=	'<%=radiologyVo.getNuclearMedRejReasonTble().getRejectionId()%>';
						<%		}if(radiologyVo.getMasterCancerHistoryTbl()!=null && radiologyVo.getMasterCancerHistoryTbl().getCancerId()!=null){%>
				        			document.getElementById("historyID<%=ep%>").value		=	'<%=radiologyVo.getMasterCancerHistoryTbl().getCancerId()%>';
						<%		}
							}
							ep++;
					}
				}else{
					onload = "N";
					if(request.getAttribute("status") == null) {%>
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Radiology Acknowledgement', 
				            message:  'No Records Found', 
				            timeout:   2000 
				        });
				<%	}
				}
				   %>
			}
			$(function(){
				$(function() {
				  $('#dateFrom').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						constrainInput: true,
						changeMonth: true,
						changeYear: true
				   });
				});
			});
			$(function(){
				$(function() {
				   $('#dateTo').datepicker({ 
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
						constrainInput: true,
						changeMonth: true,
						changeYear: true
				   });
				});
			});
			
			$(document).ready(function() {
				$("#radiologyacknowledge").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
							String status 	=	(String) request.getAttribute("status");   	%>
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Radiology Acknowledgement', 
								message:  '<%=status%>', 
								timeout:   3000 
							});
		<%		    
		        } %>	
				loadValues();
		        <%		if(request.getAttribute("PatId") != null ) {%>
					document.getElementById("patientID").value    = 	'<%=request.getAttribute("PatId").toString()%>';
		<%		}if(request.getAttribute("radiologyfromDate") != null ) {%>
					document.getElementById("dateFrom").value    = 	'<%=sdf1.format((Date)request.getAttribute("radiologyfromDate"))%>';
		<%		}if(request.getAttribute("radiologytoDate") != null ) {%>
					document.getElementById("dateTo").value    = 	'<%=sdf1.format((Date)request.getAttribute("radiologytoDate"))%>';
		<%		}if(request.getAttribute("radiologydeptID") != null ) {%>
					document.getElementById("testTypeID").value    = 	'<%=request.getAttribute("radiologydeptID").toString()%>';
		<%		}if(request.getAttribute("radiologyepisodeType") != null ) {%>
					document.getElementById("episodeType").value    = 	'<%=request.getAttribute("radiologyepisodeType").toString()%>';
		<%		}	if(request.getAttribute("statusType") != null ) {
					String sType	=	 request.getAttribute("statusType").toString();
					if(sType.equalsIgnoreCase("Pending")){ %>
						document.getElementById("status1").checked=true;
		<%			}else if(sType.equalsIgnoreCase("Acknowledged")){ %>
						document.getElementById("status2").checked=true;
		<%			}else if(sType.equalsIgnoreCase("Rejected")){ %>
						document.getElementById("status3").checked=true;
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
							$(" #patientStatus ").val(ui.item.patientStatus);
							
							if(ui.item.patientStatus=='Inactive'){
								$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
									document.getElementById("marque").textContent = "This Patient is Inactive... Remarks:"+ui.item.remarks;
							}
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
				
				 $('#saveAck').click(function() {
				        if ($(this).is(':checked')) {
				            $('#labcheckID').attr('disabled', 'disabled');
				        }
				    });
			});
			
			//Auto Complete Manager
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchRadiologyServices",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#testNameID" ).val( ui.item.matId);
					//$( "#matGrpId" ).val( ui.item.matGrpId);
					document.getElementById("serviceName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';
						document.getElementById("testNameID").value='';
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
			
			function resetServiceValue(){
				$('#blockedId').html(" ");
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
			}
			
			function resetServiceValue1(){
				document.getElementById('testNameID').value="";
				document.getElementById('serviceName').value="";
				document.getElementById('serviceName').readOnly=false;
		    }
			
			function readInstruction(inst){
		       window.open('radiologyInstruction.jsp?instruction='+inst,'432','width=500 height=200');
	        }
		
			function addRowOfContainers(val,inst,status,iter) {
				var mlastRow=document.getElementById('containerDetailsTbl').rows.length-1;
				//alert(mlastRow);
				var tbl = document.getElementById('containerDetailsTbl');
				var lastRow = tbl.rows.length;
				//alert(lastRow);
				var iteration = iter;
				var row = tbl.insertRow(lastRow);
				if(document.getElementById("status1").checked == true){
					if(val == '49'){
						val = '1'
					}else if(val == '48'){
						val = '0'
					}
				}
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell1 = row.insertCell(0);
					cell1.width="1%";
					var textNode1 = document.createTextNode('Check');
					cell1.appendChild(textNode1);
					
					var cell2 = row.insertCell(1);
					cell2.width="9%";
					var textNode2 = document.createTextNode('Patient ID');
					cell2.appendChild(textNode2);
					
					var cell22 = row.insertCell(2);
					cell22.width="15%";
					var textNode22 = document.createTextNode('Patient Name');
					cell22.appendChild(textNode22);
					
					var cell222 = row.insertCell(3);
					cell222.width="14%";
					var textNode222 = document.createTextNode('Age/Sex   ');
					cell222.appendChild(textNode222);
					
					var cell233 = row.insertCell(4);
					cell233.width="9%";
					var textNode233 = document.createTextNode('Ref. Doctor');
					cell233.appendChild(textNode233);
					
					var cell3 = row.insertCell(5);
					cell3.width="9%";
					var textNode3 = document.createTextNode('Encounter ID');
					cell3.appendChild(textNode3); 

					var cell3 = row.insertCell(6);
					cell3.width="9%";
					var textNode3 = document.createTextNode('Bed No.');
					cell3.appendChild(textNode3); 
					
					var cell4 = row.insertCell(7);
					cell4.width="9%";
					var textNode4 = document.createTextNode('Order ID');
					cell4.appendChild(textNode4);
					
					// cell41 = row.insertCell(7);
					//cell41.width="9%";
					//var textNode41 = document.createTextNode('BarcodeID');
					//cell41.appendChild(textNode41);
					
					var cell5 = row.insertCell(8);
					cell5.width="11%";
					var textNode5 = document.createTextNode('Service Name');
					cell5.appendChild(textNode5);
					
					var cell13 = row.insertCell(9);
					cell13.width="11%";
					var textNode13 = document.createTextNode('Instructions');
					cell13.appendChild(textNode13);
					
					var cell6 = row.insertCell(10);
					cell6.width="1%";
					var textNode6 = document.createTextNode('Outsource');
					cell6.appendChild(textNode6);
					
					var cell7 = row.insertCell(11);
					cell7.width="5%";
					var textNode7 = document.createTextNode('Acknowledgement');
					cell7.appendChild(textNode7);
					
					var cell8 = row.insertCell(12);
					cell8.width="5%";
					var textNode8 = document.createTextNode('Vendor List');
					cell8.appendChild(textNode8);
					
					var cell12 = row.insertCell(13);
					cell12.width="5%";
					var textNode12 = document.createTextNode('History');
					cell12.appendChild(textNode12);
					
					var cell81 = row.insertCell(14);
					cell81.width="5%";
					var textNode81 = document.createTextNode('Ordered Date');
					cell81.appendChild(textNode81);
					//var cell81 = row.insertCell(13);
					//cell81.width="5%";
					//var textNode81 = document.createTextNode('Collected Person');
					//cell81.appendChild(textNode81);
					//added by venky fpr rejection ID
					if(status=="Rejected"){
						var cell82 = row.insertCell(15);
						cell82.width="5%";
						var textNode82 = document.createTextNode('Rejected Person');
						cell82.appendChild(textNode82);
					}else{
						var cell82 = row.insertCell(15);
						cell82.width="5%";
						var textNode82 = document.createTextNode('Acknowledged Person');
						cell82.appendChild(textNode82);
					}
					
					if(status=="Acknowledged" || status=="Rejected" || status=="All"){
						//alert(status);
						var cell231 = row.insertCell(16);
						cell231.width="15%";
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
                    if(status=="Rejected"){
					var cell11 		= 	row.insertCell(0);
					var el111 		= 	document.createElement('input');
					el111.type 		= 	'checkbox';
					el111.name 		= 	'labcheckID' + iteration;
					el111.id 		= 	'labcheckID' + iteration;
                    el111.disabled = true; 
					cell11.appendChild(el111);
                    }else{
                    var cell11 		= 	row.insertCell(0);
					var el111 		= 	document.createElement('input');
					el111.type 		= 	'checkbox';
					el111.name 		= 	'labcheckID' + iteration;
					el111.id 		= 	'labcheckID' + iteration;
					cell11.appendChild(el111);
                    }
					
					var el111p 		= 	document.createElement('input');
					el111p.type 		= 	'hidden';
					el111p.name 		= 	'patientAcknowledgementId' + iteration;
					el111p.id 			= 	'patientAcknowledgementId' + iteration;
					el111p.size			=	13;
					el111p.readOnly		=	true;
					cell11.appendChild(el111p);
					
					var el333 		= 	document.createElement('input');
					el333.type 		= 	'hidden';
					el333.name 		= 	'testType' + iteration;
					el333.id 			= 	'testType' + iteration;
					el333.size			=	13;
					el333.readOnly		=	true;
					cell11.appendChild(el333);
					
					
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
					
					var cellbed 	= 	row.insertCell(6);
					var elbed    = 	document.createElement('label');
					elbed.name 	= 	'bedNo' + iteration;
					elbed.id 	= 	'bedNo' + iteration;
					cellbed.appendChild(elbed);
					
					var cell31 		= 	row.insertCell(7);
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
					
				/*	var cell312 	= 	row.insertCell(7);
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
					cell312.appendChild(el1312h); */
					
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
					
                    if(status=="Rejected"){
					var cel13       =   row.insertCell(9);
					var el13        =   document.createElement('input');
					el13.type 		= 	'button';
					el13.value		=	"..";
					el13.onclick    =   function(){readInstruction(inst);}
                    el13.disabled = true;   
					cel13.appendChild(el13);
                    }else{
                    var cel13       =   row.insertCell(9);
					var el13        =   document.createElement('input');
					el13.type 		= 	'button';
					el13.value		=	"..";
					el13.onclick    =   function(){readInstruction(inst);}
					cel13.appendChild(el13);
                    }
					
                    if(status=="Rejected"){
					var cell8 		= 	row.insertCell(10);
					var el18 		= 	document.createElement('input');
					el18.type 		= 	'checkbox';
					el18.name 		= 	'outSouuce' + iteration;
					el18.id 		= 	'outSouuce' + iteration;
                    el18.disabled = true;
					//el18.size		=	6;
					el18.value		=	"OutSouuce";
					el18.onchange	=	function()
					{vendorEnable(iteration);}
					cell8.appendChild(el18);
                    }else{
                    var cell8 		= 	row.insertCell(10);
					var el18 		= 	document.createElement('input');
					el18.type 		= 	'checkbox';
					el18.name 		= 	'outSouuce' + iteration;
					el18.id 		= 	'outSouuce' + iteration;
					//el18.size		=	6;
					el18.value		=	"OutSouuce";
					el18.onchange	=	function()
					{vendorEnable(iteration);}
					cell8.appendChild(el18);
                    }
					
                    if(status=="Rejected"){
					var cell22 		= 	row.insertCell(11);
					var el22 		= 	document.createElement('SELECT') ;
					el22.name 		= 	'acknowledgementID' + iteration;
					el22.id 		= 	'acknowledgementID' + iteration;
                    el22.disabled = true;
					el22.className	=	'input_field_sdropdown';
					var objOption1 	= 	document.createElement('option') ;  
					objOption1.text	=	"Acknowledge"; 
					objOption1.value=	"Acknowledge";
					el22.options.add(objOption1) 
					var objOption2 	= 	document.createElement('option') ;  
					objOption2.text	=	"Wait"; 
					objOption2.value=	"Wait";
					el22.options.add(objOption2) 
					cell22.appendChild(el22);
					}else{
                    var cell22 		= 	row.insertCell(11);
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
					el22.options.add(objOption2) 
					cell22.appendChild(el22);
                    }
              
					var cell23 		= 	row.insertCell(12);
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
						Hashtable ht			=	 util.getVendorListForRadiology();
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
					
                    if(status=="Rejected"){
					var cell123 		= 	row.insertCell(13);
					var el123 		= 	document.createElement('SELECT') ;
					el123.name 		= 	'historyID' + iteration;
					el123.id 		= 	'historyID' + iteration;
                    el123.disabled	=	true;
					el123.className	=	'input_field_sdropdown';
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el123.options.add(objOption) 
		<% 			try {
						Hashtable ht			=	 util.getHistoryType();
						ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
						int id				= 0; 
					    String desc			=	"";
						if(listOfIds!=null){
							for(int i=0;i<listOfIds.size();i++) {
								id = Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString();%>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el123.options.add(objOption1);
				<%			}
		                }
					} catch (Exception ex) {
						ex.printStackTrace();
					}	%>
					cell123.appendChild(el123);
                    }else{
                    var cell123 		= 	row.insertCell(13);
					var el123 		= 	document.createElement('SELECT') ;
					el123.name 		= 	'historyID' + iteration;
					el123.id 		= 	'historyID' + iteration;
					el123.className	=	'input_field_sdropdown';
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el123.options.add(objOption) 
		<% 			try {
						Hashtable ht			=	 util.getHistoryType();
						ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
						int id				= 0; 
					    String desc			=	"";
						if(listOfIds!=null){
							for(int i=0;i<listOfIds.size();i++) {
								id = Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString();%>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el123.options.add(objOption1);
				<%			}
		                }
					} catch (Exception ex) {
						ex.printStackTrace();
					}	%>
					cell123.appendChild(el123);
                    }
					var cell12 		= 	row.insertCell(14);
					var el12h 		= 	document.createElement('label');
					el12h.name 		= 	'orderedDate' + iteration;
					el12h.id 		= 	'orderedDate' + iteration;
					cell12.appendChild(el12h);
// 					var cellg1	= 	row.insertCell(12);
// 					var elg1    = 	document.createElement('label');
// 					elg1.name 	= 	'sampClct' + iteration;
// 					elg1.id 	= 	'sampClct' + iteration;
// 					cellg1.appendChild(elg1);

					var cellg11	= 	row.insertCell(15);
					var elg11    = 	document.createElement('label');
					elg11.name 	= 	'ackClct' + iteration;
					elg11.id 	= 	'ackClct' + iteration;
					cellg11.appendChild(elg11);
					
					//added by venky
					if(status=="Acknowledged" || status=="Rejected" || status=="All"){
						var cell231		= 	row.insertCell(16);
						var el231 		= 	document.createElement('SELECT') ;
                       if(status=="Rejected"){
						el231.name 		= 	'rejectionID' + iteration;
						el231.id 		= 	'rejectionID' + iteration;
                        el231.disabled	=	true;
                        }else{
                        el231.name 		= 	'rejectionID' + iteration;
						el231.id 		= 	'rejectionID' + iteration;
                        }
						el231.className	=	'input_field_sdropdown';
						var objOption1 	= 	document.createElement('option') ; 
						//el231.setAttribute('class','input_field_medium validate[required]');
						objOption1.text	=	"Select"; 
						objOption1.value	=	"";
						el231.options.add(objOption1)
						
				<% 			try {
							Hashtable ht			=	 util.getNMRejectionId();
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
					
						
				}
			}
			
			function vendorEnable(id){
				//alert(id);
				if(document.getElementById("outSouuce"+id).checked ){
					document.getElementById("vendorID"+id).disabled=false;				
				}else{
					document.getElementById("vendorID"+id).value="";				
					document.getElementById("vendorID"+id).disabled=true;					
				} 
			}
			
			function patientIdDisable(id){
				document.getElementById("labcheckID"+id).disabled=true;
			}
			
			function checkValidation(){
				//alert("checkValidation");
				if(document.getElementById("patientID").value!="" || document.getElementById("dateFrom").value!="" || document.getElementById("dateTo").value!="" || document.getElementById("testTypeID").value!="" ||document.getElementById("episodeType").value!=""){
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
			//added by venky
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
									title:    'Radiology Acknowledgement', 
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
						title:    'Radiology Acknowledgement', 
						message:  'Please Check At Least One Patient', 
						timeout:   3000 
					});
					return false;
				}
				return flag;
			}
			function checkValidation1(){
				//alert("checkValidation1");
				var tbllen 		= 	document.radiologyacknowledge.containerDetailsTblLength.value;
				
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('labcheckID'+i).checked) {
						//alert(document.getElementById('labcheckID'+i));
						return true;
					}
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Radiology Acknowledgement', 
					message:  'Please Check At Least One Check Box', 
					timeout:   2000 
				});
				return false;
			}
			//Method for Reprint functionality(Vijay M)
			function rePrintFun(){
			    var tbllen 		= 	document.radiologyacknowledge.containerDetailsTblLength.value;
				var serid ;
				var popups1 = [];
				var popups2 = [];
				var flag = true;
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('labcheckID'+i).checked) {
					    serid = document.getElementById('serviceRenderedID'+i).value;
					    //var url1		=	'radiologyPrintAck.jsp?srenid='+serid;
						var url2		=	'radiologyPrintId.jsp?srenid='+serid;
						//popups1.push(window.open(url1,'','height=300, width=700'));
						popups2.push(window.open(url2,'','height=450, width=700'));
						flag = false;
					}
				}
				if(flag){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Radiology Acknowledgement', 
						message:  'Please Check At Least One Check Box', 
						timeout:   2000 
					});
				}
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Radiology Acknowledgement</h3>    
				</div>
				<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
				<form id="radiologyacknowledge" name="radiologyacknowledge" action="radiologyAcknowledgeAction.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right" width="47%" >Patient ID</td>
							<td width=53%><input type="text" maxlength="14" name="patientID"  id="patientID"  />&nbsp;&nbsp;
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/> 
							</td>
						</tr>
						<tr>
							<td align="right" width=47%>Date [From - To] <span class="mandatory">*</span></td>
							<td><input type="text" name="dateFrom" id="dateFrom" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" onkeydown="return false" value="<%=currDate%>" />	-  <input type="text" name="dateTo" id="dateTo" class="input_field_medium validate[required,custom[custdate],future[#dateFrom]] text-input datepicker " onkeydown="return false" value="<%=currDate%>" /></td>
						</tr>
						<tr>
								<td align=right >Encounter Type </td>
								<td align="left">
								<select name="episodeType" id="episodeType" class="input_field_mdropdown">
										<option value="">Select</option>
										<% try{
												 Hashtable ht=  (Hashtable) application.getAttribute("episodeTypeList");
												 String epID = "";
												 ArrayList listOfIds =(ArrayList)ht.get("Ids");
												 String id="";
												  String desc="";
													for(int i=0;i<listOfIds.size();i++){
														id = listOfIds.get(i).toString();
														desc = ht.get(id).toString();%>
															<option  value="<%=id%>" > <%=desc%></option>
										<%         }
												  
											}     
											catch(Exception ex){ex.printStackTrace();}		%>
									</select></td>
						</tr>
						
						<tr>
                            <td align="right" width="47%" >Service Name</td>
							<td width=53%><input type="text" size="25" class="input_field_medium" name="serviceName" id="serviceName" />&nbsp;&nbsp;
							    <input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue1()"/> 
							</td>			           
						</tr>
			
						<tr>
							<td align="right">Status</td>
							<td>
								<input type="radio"  id="status1" name="status" value="Pending" checked="true">Pending&nbsp;&nbsp;
								<input type="radio"  id="status2" name="status" value="Acknowledged">Acknowledged&nbsp;&nbsp;
								<!-- <input type="radio"  id="status3" name="status" value="Outsourced">OutSourced&nbsp;&nbsp; -->
								<input type="radio"  id="status3" name="status" value="Rejected">Rejected&nbsp;&nbsp;
								<input type="radio"  id="status4" name="status" value="All">All&nbsp;&nbsp;

							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">
								<input type="submit" id="searchSample" name="searchSample" value="Search" onclick="set('searchAcknowledge');return checkValidation();"/>
								
							</td>
						</tr>
						<tr>
							<td colspan="2"> 
								<div style="width:100%; height:300px; overflow:scroll; border:1px solid;">
									<table id="containerDetailsTbl" border="0" width="100%">
										<input type="hidden" name="containerDetailsTblLength" id="containerDetailsTblLength" />
									</table>
								</div>
							</td>
						</tr>
						<tr>
							<td align="left" colspan="2">
						<%	if((request.getAttribute("statusType") != null && request.getAttribute("statusType").toString().equalsIgnoreCase("Pending") && request.getAttribute("radiologySampList") != null && !request.getAttribute("radiologySampList").equals("")) || onload.equals("Y")){%>	
							<input type="submit" id="saveAck" name="saveAck" value="Save Acknowledge" class="addPointerEvents"  onclick="set('saveRadiologyAknowledge');return checkValidation1()"/>
						<%  }  
						 else if(request.getAttribute("statusType") != null && request.getAttribute("statusType").toString().equalsIgnoreCase("Acknowledged")&& request.getAttribute("radiologySampList") != null && !request.getAttribute("radiologySampList").equals("")){%>
						        <table width="100%">
								    <tr>
									    <td><input type="submit" id="rejAck" name="rejAck" value="Reject" class="addPointerEvents"   onclick="set('rejectAknowledge');return checkRejectReson();" />&nbsp;&nbsp;<span>***Please check the above and click here for rejection***</span></td>
										<td><input type="button" id="reprint" name="reprint" value="RePrint" onclick="rePrintFun()" /></td>
									</tr>							
								</table>
						 <%}%>
							<input type="hidden" id="dispatch" name="dispatch" />
							<input type="hidden" id="testTypeID" name="testTypeID" />
							    <input type="hidden" id="testNameID" name="testNameID" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>