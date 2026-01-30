<%@page import="com.cgsl.neura.bean.LabResultMcTbl"%>
<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.LaboratoryVO"%>
<%@page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.bean.MasterDepartmentTbl"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.clinical.LabInterFaceDAO"%>
<head>
		<style>
			tr.withPriorityCss{
				background-color:#FFA500;
			}
		</style>
		<script>
		<%	
			Utility util 			= 	Utility.getInstance();
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy hh:mma");
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
								
			function loadValues() {
		<%		ArrayList<LabResultMcTbl> resultlabList	=	new ArrayList<LabResultMcTbl>();
				LabInterFaceDAO dao 	= 	 new LabInterFaceDAO();
				String dateInString =new SimpleDateFormat("dd/MM/yyyy").format(new Date());
				Date fDate = util.convertStringToDateFormat(dateInString);
				Date tDate = util.convertStringToDateFormat(dateInString);
				resultlabList	=	dao.searchAcknowkedgeResult("", fDate, tDate, "", "", "Acknowledged");
				if(request.getAttribute("resultlabList") != null && !request.getAttribute("resultlabList").equals("")) {
					ArrayList	labList	=	(ArrayList)request.getAttribute("resultlabList");
					
					Iterator serListIt	=	labList.iterator();	
					int ep	=	1;
					while(serListIt.hasNext()){
						LabResultMcTbl labVo		=	(LabResultMcTbl)serListIt.next();
						%>
						addRowOfContainers('<%=labVo.getEpisodeServiceRenderedTbl().getPriority()%>','<%=labVo.getIsRecord()%>');
				<%		if(labVo.getPatientDetailsTbl()!= null) { 	%>
							document.getElementById("sNo<%=ep%>").innerHTML	   = 	'<%=ep%>';
							document.getElementById("patientId<%=ep%>").value    = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patientIdh<%=ep%>").innerHTML    = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
				<%			if(labVo.getPatientDetailsTbl().getFirstName()!= null){ 
				                if(labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc().equalsIgnoreCase("Baby Of")){%>
								document.getElementById("patName<%=ep%>").value        = 	'<%=labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+labVo.getPatientDetailsTbl().getFirstName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML   = 	'<%=labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+labVo.getPatientDetailsTbl().getFirstName()%>';
								<%}else{%>
								document.getElementById("patName<%=ep%>").value        = 	'<%=labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+". "+labVo.getPatientDetailsTbl().getFirstName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML   = 	'<%=labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+". "+labVo.getPatientDetailsTbl().getFirstName()%>';
								
								<%		}	}if(labVo.getPatientDetailsTbl().getMiddleName()!= null){  %>
								document.getElementById("patName<%=ep%>").value        = 	document.getElementById("patName<%=ep%>").value +' '+'<%=labVo.getPatientDetailsTbl().getMiddleName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML   = 	document.getElementById("patNameh<%=ep%>").innerHTML+' '+'<%=labVo.getPatientDetailsTbl().getMiddleName()%>';
				<%			}	if(labVo.getPatientDetailsTbl().getLastName()!= null){  %>
								document.getElementById("patName<%=ep%>").value        = 	document.getElementById("patName<%=ep%>").value +' '+'<%=labVo.getPatientDetailsTbl().getLastName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML   = 	document.getElementById("patNameh<%=ep%>").innerHTML+' '+'<%=labVo.getPatientDetailsTbl().getLastName()%>';
				<%			}  
						}if(labVo.getEpisodeDetailsTbl() != null) { 	%>
							document.getElementById("episodeId<%=ep%>").value  	 	   = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
							document.getElementById("episodeIdh<%=ep%>").innerHTML     = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%		}if(labVo.getEpisodeServiceRenderedTbl()!= null) { 	%>
							document.getElementById("serviceName<%=ep%>").value	       = 	'<%=labVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
							document.getElementById("serviceNameh<%=ep%>").innerHTML   = 	'<%=labVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
							document.getElementById("serviceRenderedID<%=ep%>").value  =    '<%=labVo.getEpisodeServiceRenderedTbl().getServiceRenderedId()%>';
							document.getElementById("serviceGenDate<%=ep%>").innerHTML = 	'<%=sdfT.format(labVo.getEpisodeServiceRenderedTbl().getGeneratedTime())%>';
				<%		}if(labVo.getStatus()!=null) { 	%>
							document.getElementById("statustext<%=ep%>").value	 	   = 	'<%=labVo.getStatus()%>';
							document.getElementById("statustexth<%=ep%>").innerHTML	   = 	'<%=labVo.getStatus()%>';
				<%		}if(labVo.getPstatus()!=null){ %>
					        document.getElementById("pstatus<%=ep%>").innerHTML	 	   = 	'<%=labVo.getPstatus()%>';
				<%      }if(labVo.getEmployeeName()!=null){  %>
					        document.getElementById("employee<%=ep%>").innerHTML	   = 	'<%=labVo.getEmployeeName()%>';
				<%      }if(labVo.getOrderId() != null) { 	%>
							document.getElementById("orderId<%=ep%>").value		 	   = 	'<%=labVo.getOrderId()%>';
							document.getElementById("orderIdh<%=ep%>").innerHTML	   = 	'<%=labVo.getOrderId()%>';
				<%		}if(labVo.getBarcodeId() != null) { 	%>
							document.getElementById("barcodeId<%=ep%>").value		   = 	'<%=labVo.getBarcodeId()%>';
							document.getElementById("barcodeIdh<%=ep%>").innerHTML	   = 	'<%=labVo.getBarcodeId()%>';
				<%		}if(labVo.getDeptList()!=null){
							ArrayList<MasterDepartmentTbl> deptList			=	labVo.getDeptList();
							if(deptList.size()>0){
								if(deptList.size()>1){	%>
									$("#serviceDept<%=ep%>").append($("<option value=''>Select</option>"));
							<%	}
								Iterator it1				=	deptList.iterator();	
								while(it1.hasNext()){
									MasterDepartmentTbl dept =	(MasterDepartmentTbl)it1.next();%>
									$("#serviceDept<%=ep%>").append($("<option value='<%=dept.getDeptId()%>'><%=dept.getDepartmentDesc()%></option>"));		
							<%	}
							}
						}
					ep++;
					}
				}else if(resultlabList!=null && resultlabList.size()>0 && request.getAttribute("statusType") == null){
					ArrayList	labList	=	(ArrayList)resultlabList;
					
					Iterator serListIt	=	labList.iterator();	
					int ep	=	1;
					while(serListIt.hasNext()){
						LabResultMcTbl labVo		=	(LabResultMcTbl)serListIt.next();
						%>
						addRowOfContainers('<%=labVo.getEpisodeServiceRenderedTbl().getPriority()%>','<%=labVo.getIsRecord()%>');
				<%		if(labVo.getPatientDetailsTbl()!= null) { 	%>
							document.getElementById("sNo<%=ep%>").innerHTML	   = 	'<%=ep%>';
							document.getElementById("patientId<%=ep%>").value    = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patientIdh<%=ep%>").innerHTML    = 	'<%=labVo.getPatientDetailsTbl().getPatientId()%>';
				<%			if(labVo.getPatientDetailsTbl().getFirstName()!= null){ 
				                if(labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null && labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc().equalsIgnoreCase("Baby Of")){%>
								document.getElementById("patName<%=ep%>").value        = 	'<%=labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+labVo.getPatientDetailsTbl().getFirstName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML   = 	'<%=labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+" "+labVo.getPatientDetailsTbl().getFirstName()%>';
								<%}else{%>
								document.getElementById("patName<%=ep%>").value        = 	'<%=labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+". "+labVo.getPatientDetailsTbl().getFirstName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML   = 	'<%=labVo.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc()+". "+labVo.getPatientDetailsTbl().getFirstName()%>';
								
								<%		}	}if(labVo.getPatientDetailsTbl().getMiddleName()!= null){  %>
								document.getElementById("patName<%=ep%>").value        = 	document.getElementById("patName<%=ep%>").value +' '+'<%=labVo.getPatientDetailsTbl().getMiddleName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML   = 	document.getElementById("patNameh<%=ep%>").innerHTML+' '+'<%=labVo.getPatientDetailsTbl().getMiddleName()%>';
				<%			}if(labVo.getPatientDetailsTbl().getLastName()!= null){  %>
								document.getElementById("patName<%=ep%>").value        = 	document.getElementById("patName<%=ep%>").value +' '+'<%=labVo.getPatientDetailsTbl().getLastName()%>';
								document.getElementById("patNameh<%=ep%>").innerHTML   = 	document.getElementById("patNameh<%=ep%>").innerHTML+' '+'<%=labVo.getPatientDetailsTbl().getLastName()%>';
				<%			}  
						}if(labVo.getEpisodeDetailsTbl() != null) { 	%>
							document.getElementById("episodeId<%=ep%>").value  	 	   = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
							document.getElementById("episodeIdh<%=ep%>").innerHTML     = 	'<%=labVo.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%		}if(labVo.getEpisodeServiceRenderedTbl()!= null) { 	%>
							document.getElementById("serviceName<%=ep%>").value	       = 	'<%=labVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
							document.getElementById("serviceNameh<%=ep%>").innerHTML   = 	'<%=labVo.getEpisodeServiceRenderedTbl().getServiceAlias()%>';
							document.getElementById("serviceRenderedID<%=ep%>").value  =    '<%=labVo.getEpisodeServiceRenderedTbl().getServiceRenderedId()%>';
							document.getElementById("serviceGenDate<%=ep%>").innerHTML = 	'<%=sdfT.format(labVo.getEpisodeServiceRenderedTbl().getGeneratedTime())%>';
				<%		}if(labVo.getStatus()!=null) { 	%>
							document.getElementById("statustext<%=ep%>").value	 	   = 	'<%=labVo.getStatus()%>';
							document.getElementById("statustexth<%=ep%>").innerHTML	   = 	'<%=labVo.getStatus()%>';
				<%		}if(labVo.getPstatus()!=null){ %>
					        document.getElementById("pstatus<%=ep%>").innerHTML	 	   = 	'<%=labVo.getPstatus()%>';
				<%      }if(labVo.getEmployeeName()!=null){  %>
					        document.getElementById("employee<%=ep%>").innerHTML	   = 	'<%=labVo.getEmployeeName()%>';
				<%      }if(labVo.getOrderId() != null) { 	%>
							document.getElementById("orderId<%=ep%>").value		 	   = 	'<%=labVo.getOrderId()%>';
							document.getElementById("orderIdh<%=ep%>").innerHTML	   = 	'<%=labVo.getOrderId()%>';
				<%		}if(labVo.getBarcodeId() != null) { 	%>
							document.getElementById("barcodeId<%=ep%>").value		   = 	'<%=labVo.getBarcodeId()%>';
							document.getElementById("barcodeIdh<%=ep%>").innerHTML	   = 	'<%=labVo.getBarcodeId()%>';
				<%		}if(labVo.getDeptList()!=null){
							ArrayList<MasterDepartmentTbl> deptList			=	labVo.getDeptList();
							if(deptList.size()>0){
								if(deptList.size()>1){	%>
									$("#serviceDept<%=ep%>").append($("<option value=''>Select</option>"));
							<%	}
								Iterator it1				=	deptList.iterator();	
								while(it1.hasNext()){
									MasterDepartmentTbl dept =	(MasterDepartmentTbl)it1.next();%>
									$("#serviceDept<%=ep%>").append($("<option value='<%=dept.getDeptId()%>'><%=dept.getDepartmentDesc()%></option>"));		
							<%	}
							}
						}
					ep++;
					}
				   }else{
					   if(request.getAttribute("status") == null) {%>
							jQuery.blockUI( { 
					            theme:     true, 
					            title:    'Lab Result Search', 
					            message:  'No Records Found', 
					            timeout:   2000 
					        });
				<%		}
				   }%>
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
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab Result Search', 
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
		<%		}if(request.getAttribute("labdeptID") != null ) {%>
					document.getElementById("deptId").value    = 	'<%=request.getAttribute("labdeptID").toString()%>';
		<%		}if(request.getAttribute("labserviceName")!= null){ %>
			       document.getElementById("serviceName").value    = 	'<%=request.getAttribute("labserviceName").toString()%>';
				   document.getElementById("serviceId").value    = 	'<%=request.getAttribute("labserviceID").toString()%>';
		<%      }
				if(request.getAttribute("statusType") != null ) {
					String sType	=	 request.getAttribute("statusType").toString();
					if(sType.equalsIgnoreCase("Acknowledged")){ %>
						document.getElementById("status1").checked=true;
		<%			}else if(sType.equalsIgnoreCase("ResultEntered")){ %>
						document.getElementById("status2").checked=true;
		<%			}else if(sType.equalsIgnoreCase("ResultAuthorized")){ %>
						document.getElementById("status3").checked=true;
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
			
			//*** Auto complete manager by sunayana mehar ***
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
			
			function resetServiceValue(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
			}
		
			function resetServiceValue1(){
				document.getElementById('serviceId').value="";
				document.getElementById('serviceName').value="";
				document.getElementById('serviceName').readOnly=false;
		    }
			function addRowOfContainers(val,isrecord) {
				var mlastRow=document.getElementById('containerDetailsTbl').rows.length-1;
				var tbl = document.getElementById('containerDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell1 = row.insertCell(0);
					var textNode1 = document.createTextNode('S.No');
					cell1.appendChild(textNode1);
					
					var cell1 = row.insertCell(1);
					var textNode1 = document.createTextNode('Check');
					cell1.appendChild(textNode1);
					
					var cell2 = row.insertCell(2);
					var textNode2 = document.createTextNode('Patient ID');
					cell2.appendChild(textNode2);
					
					var cell22 = row.insertCell(3);
					var textNode22 = document.createTextNode('Patient Name');
					cell22.appendChild(textNode22);
					
					var cell3 = row.insertCell(4);
					var textNode3 = document.createTextNode('Encounter ID');
					cell3.appendChild(textNode3);  
					
					var cell4 = row.insertCell(5);
					var textNode4 = document.createTextNode('Order ID');
					cell4.appendChild(textNode4);
					
					var cell41 = row.insertCell(6);
					var textNode41 = document.createTextNode('Barcode ID');
					cell41.appendChild(textNode41);
					
					var cell7 = row.insertCell(7);
					var textNode7 = document.createTextNode('Service Dept.');
					cell7.appendChild(textNode7);
					
					var cell5 = row.insertCell(8);
					var textNode5 = document.createTextNode('Service Name');
					cell5.appendChild(textNode5);
					
					var cell51 = row.insertCell(9);
					var textNode51 = document.createTextNode('Ordered Date');
					cell51.appendChild(textNode51);
					
					var cell6 = row.insertCell(10);
					var textNode6 = document.createTextNode('Status');
					cell6.appendChild(textNode6);
					
					var cell71 = row.insertCell(11);
					var textNode71 = document.createTextNode('PStatus');
					cell71.appendChild(textNode71);
					
					var cell8 = row.insertCell(12);
					var textNode8 = document.createTextNode('Pathologist');
					cell8.appendChild(textNode8);
					
					/* var cell9 = row.insertCell(13);
					var textNode9 = document.createTextNode('SelectPatient');
					cell9.appendChild(textNode9); */
					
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
					var cell012 	= 	row.insertCell(0);
					var el1012    	= 	document.createElement('label');
					el1012.name 	= 	'sNo' + iteration;
					el1012.id 		= 	'sNo' + iteration;
					cell012.appendChild(el1012);
					
					var cell11 		= 	row.insertCell(1);
					var el111 		= 	document.createElement('input');
					el111.type 		= 	'radio';
					el111.name 		= 	'labcheckID' + iteration;
					el111.id 		= 	'labcheckID' + iteration;  
					el111.onclick	=	function(){resultSaveFun(document.getElementById("patientId"+iteration).value,document.getElementById("episodeId"+iteration).value,document.getElementById("orderId"+iteration).value,document.getElementById("serviceRenderedID"+iteration).value,document.getElementById("statustext"+iteration).value,iteration)}
					cell11.appendChild(el111);
									
					var cell1 		= 	row.insertCell(2);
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
					if(isrecord=='0') {
						cell1.setAttribute('bgColor','green');		
					}else if(isrecord=='1') {
						cell1.setAttribute('bgColor','red');		
					}else {
						cell1.setAttribute('bgColor','');		
					}					
					cell1.appendChild(el11h);
					
					var cell111 		= 	row.insertCell(3);
					var el1111 		= 	document.createElement('input');
					el1111.type 	= 	'hidden';
					el1111.name 	= 	'patName' + iteration;
					el1111.id 		= 	'patName' + iteration;
					el1111.readOnly	=	true;
					cell111.appendChild(el1111);
					
					var el1111h     = 	document.createElement('label');
					el1111h.name 	= 	'patNameh' + iteration;
					el1111h.id 		= 	'patNameh' + iteration;
					cell111.appendChild(el1111h);
					
					var cell3 		= 	row.insertCell(4);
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
					
					var cell31 		= 	row.insertCell(5);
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
					
					var cell312 	= 	row.insertCell(6);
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
					
					var cell7 = row.insertCell(7);
					var el7 = document.createElement('select');
					el7.name = 'serviceDept' + iteration;
					el7.id = 'serviceDept' + iteration;
					el7.setAttribute('class','input_field_mdropdown');
					cell7.appendChild(el7);
					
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
					cell4.appendChild(el15);
					
					var cell412 	= 	row.insertCell(9);
					var el14h12    	= 	document.createElement('label');
					el14h12.name 	= 	'serviceGenDate' + iteration;
					el14h12.id 		= 	'serviceGenDate' + iteration;
					cell412.appendChild(el14h12);
					

					var cell8 		= 	row.insertCell(10);
					var el18 		= 	document.createElement('input');
					el18.type 		= 	'hidden';
					el18.name 		= 	'statustext' + iteration;
					el18.id 		= 	'statustext' + iteration;
					el18.readOnly	=	true;
					cell8.appendChild(el18);
					
					var el18h    	= 	document.createElement('label');
					el18h.name 		= 	'statustexth' + iteration;
					el18h.id 		= 	'statustexth' + iteration;
					cell8.appendChild(el18h);
					
					var cell9 		= 	row.insertCell(11);
					var el19    	= 	document.createElement('label');
					el19.name 		= 	'pstatus' + iteration;
					el19.id 		= 	'pstatus' + iteration;
					cell9.appendChild(el19);
					
					var cell10 		= 	row.insertCell(12);
					var el110    	= 	document.createElement('label');
					el110.name 		= 	'employee' + iteration;
					el110.id 		= 	'employee' + iteration;
					cell10.appendChild(el110);
					
					/* var cell11 		= 	row.insertCell(13);
					var el111 		= 	document.createElement('input');
					el111.type 		= 	'radio';
					el111.name 		= 	'checkPatientId';
					el111.id 		= 	'checkPatientId' + iteration;
					el111.onclick	=	function(){setSelectedPatientId(document.getElementById("patientId"+iteration).value)}
					cell11.appendChild(el111); */
					}
			}
			function  setSelectedPatientId(patientId){
				document.getElementById('patientID').value=patientId;
			}
			
			
			function resultSaveFun(patientId,episodeId,orderId,serviceRenId,status,iteration){
				//alert("**-"+patientId+"---"+episodeId+"--"+orderId+"--"+serviceRenId+"--"+status);
				var length	=	document.getElementById('containerDetailsTblLength').value;
				for(var i=1;i<=length;i++){
					if(i!=iteration){
						document.getElementById('labcheckID'+i).checked	=	false;
					}
				}
				if(document.getElementById('serviceDept'+iteration).value==""){
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab Result Search', 
			            message:  'Please Select One Department', 
			            timeout:   2000 
			        });
					return false;
				}
				var url='labresultentrysave.do?dispatch=display&patientId='+patientId+'&episodeId='+episodeId+'&orderId='+orderId+'&serviceRenId='+serviceRenId+'&status='+status+'&testDepartment='+document.getElementById('serviceDept'+iteration).value;
				var targetWin = window.open(url, 'check', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
			}
			
			function checkValidation(){
				if(document.getElementById("patientID").value!="" || document.getElementById("dateFrom").value!="" || document.getElementById("dateTo").value!="" || document.getElementById("deptId").value!="" || document.getElementById("serviceName")){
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
					<h3>Lab Result Entry Search</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="resultentryaction.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right" width="47%" >Patient ID</td>
							<td width=53%><input type="text" maxlength="14" name="patientID"  id="patientID"  />&nbsp;&nbsp;
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/> 
							</td>
						</tr>
						<tr>
							<% 	Date d= new Date();
								String currDate=sdf1.format(d);%>
							<td align="right" width=47%>Date [From - To]</td>
							<td><input  type="text" name="dateFrom" id="dateFrom" class="input_field_medium validate[custom[custdate]] text-input datepicker" value="<%=currDate%>"/>	-  <input type="text"  name="dateTo" id="dateTo" class="input_field_medium validate[custom[custdate],future[#dateFrom]] text-input datepicker " value="<%=currDate%>"/></td>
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
							<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue1()"/> 
							</td>
						</tr>
						<tr>
							<td align="right">Status</td>
							<td>
								<input type="radio"  id="status1" name="status" value="Acknowledged" checked="true">Acknowledged&nbsp;&nbsp;
								<input type="radio"  id="status2" name="status" value="ResultEntered">Result Entered&nbsp;&nbsp;
								<!-- <input type="radio"  id="status4" name="status" value="ResultVerified" >Result Verified&nbsp;&nbsp;  -->
								<input type="radio"  id="status3" name="status" value="ResultAuthorized">Result Authorized&nbsp;&nbsp;
							<!--	<input type="radio"  id="status3" name="status" value="All">All&nbsp;&nbsp; -->

							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">
								<input type="submit" id="searchResult" name="searchResult" value="Search" onclick="set('searchLabResult');return checkValidation();" />
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="serviceId" name="serviceId" />								
								<input type="submit" name="resetPage" id="resetPage" style="display:none;" onClick="set('reset');"/>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<table id="containerDetailsTbl" border="0" style="width:100%;overflow:scroll;">
									<input type="hidden" name="containerDetailsTblLength" id="containerDetailsTblLength" />
								</table>
							</td>
						</tr>
						
					</table>
				</form>
			</div>
		</div>
	</body>