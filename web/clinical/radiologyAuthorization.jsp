<%@page import="java.util.Iterator"%>
<%@page import="com.cgsl.neura.bean.RadiologyPatientResultTbl"%>
<%@page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.RadiologyPatientResultTbl" scope="page" />

<head>
		<style>
			tr.withPriorityCss{
				background-color:#FFA500;
			}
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
			Date d= new Date();
			String currDate=sdf1.format(d);
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.radiologyacknowledge.dispatch.value	=	target;	
			}
								
			function loadValues() {
		<%		if(request.getAttribute("radioAuthList") != null && !request.getAttribute("radioAuthList").equals("")) {
					ArrayList	radiologyList	=	(ArrayList)request.getAttribute("radioAuthList");
					ArrayList patientIdList=new ArrayList();
					Iterator serListIt	=	radiologyList.iterator();	
					int ep	=	1;
					while(serListIt.hasNext()){
						RadiologyPatientResultTbl radiologyVo		=	(RadiologyPatientResultTbl)serListIt.next(); 
						if(radiologyVo.getRadiologyPatientAcknowledgementTbl()!=null && radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl()!=null && radiologyVo.getPatientResultId()!=null && !radiologyVo.getPatientResultId().equals("") ) {  %>
							   
							addRowOfContainers('<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getEpisodeServiceRenderedTbl().getPriority()%>','<%=request.getAttribute("statusType")%>','<%=radiologyVo.getPatientResultId()%>','<%=radiologyVo.getResult()%>','<%=radiologyVo.getStatus()%>'); 
					<%	    if(radiologyVo.getPatientResultId()!=null&&!radiologyVo.getPatientResultId().equals("")){ %>
								document.getElementById("resultId<%=ep%>").value    = 	'<%=radiologyVo.getPatientResultId()%>';
						 <%	}if(radiologyVo.getPatientDetailsTbl()!= null) {  	%>
								document.getElementById("patientId<%=ep%>").value    = 	'<%=radiologyVo.getPatientDetailsTbl().getPatientId()%>';
								document.getElementById("patientIdh<%=ep%>").innerHTML    = 	'<%=radiologyVo.getPatientDetailsTbl().getPatientId()%>';
					<%			String patName=	"";
								//String ageG	  = "";
								if(radiologyVo.getPatientDetailsTbl()!=null && radiologyVo.getPatientDetailsTbl().getFirstName()!= null){  
									patName = radiologyVo.getPatientDetailsTbl().getFirstName();
								}if(radiologyVo.getPatientDetailsTbl()!=null && radiologyVo.getPatientDetailsTbl().getLastName()!= null){ 
									patName = patName +" " +radiologyVo.getPatientDetailsTbl().getLastName();
								} %>
								document.getElementById("patNameh<%=ep%>").innerHTML    = 	'<%=patName%>';
					<%		}if(radiologyVo.getEpisodeDetailsTbl() != null) { 	%> 
								document.getElementById("episodeId<%=ep%>").value  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEpisodeId()%>'; 
								document.getElementById("episodeIdh<%=ep%>").innerHTML  	 = 	'<%=radiologyVo.getEpisodeDetailsTbl().getEpisodeId()%>'; 
					<%		}if(radiologyVo.getRadiologyPatientAcknowledgementTbl()!=null && radiologyVo.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl()!=null) { %>
								document.getElementById("departmentH<%=ep%>").value    =   '<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';
								document.getElementById("departmentH<%=ep%>").innerHTML    =   '<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl().getMasterDepartmentTbl().getDepartmentDesc()%>'; 
					<%      }if(radiologyVo.getRadiologyPatientAcknowledgementTbl()!=null && radiologyVo.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl()!=null)	{ %>	
								document.getElementById("testNameIdh<%=ep%>").innerHTML    =   '<%=radiologyVo.getRadiologyPatientAcknowledgementTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc()%>'; 				
					<%      }if(radiologyVo.isSensitiveResult()==true)	{ %>
								document.getElementById("senResultH<%=ep%>").innerHTML    =   'Yes';
					<%      }else{ %>
								document.getElementById("senResultH<%=ep%>").innerHTML    =   'No';
					<%		}if(radiologyVo.getStatus()!= null){ 	%> 
								document.getElementById("statustext<%=ep%>").value		     = 	'<%=radiologyVo.getResult()%>';
					<%		} if(radiologyVo.getGeneratedBy()!=null) { 	%> 
								document.getElementById("authBy<%=ep%>").innerHTML		     =  '<%=radiologyVo.getGeneratedBy()%>';
					<%		} if(radiologyVo.getStatus()!=null && request.getAttribute("statusType").toString().equalsIgnoreCase("All")) { 	%> 
								document.getElementById("CStatus<%=ep%>").innerHTML		     =  '<%=radiologyVo.getStatus()%>'; 				
					<%		}if(radiologyVo.getReasForRej()!=null && !radiologyVo.getReasForRej().equals("") && !radiologyVo.getReasForRej().equals("\\")) { 	%> 
								document.getElementById("reasonDeAuth<%=ep%>").innerHTML		     =  '<%=radiologyVo.getReasForRej()%>';
								document.getElementById("reasonDeAuth<%=ep%>").readOnly              =true;
					<%      } 
						} 
							ep++;
					}
				}else{
					  if(request.getAttribute("AUTH")==null){%>
					   $('#searchSample').click();
				<%	  }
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
				$("#radiologyacknowledge").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("Message") != null) {
					String status 	=	(String) request.getAttribute("Message");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Radiology Result Authorization', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>	
		<%		if(request.getAttribute("PatId") != null ) {%>
					document.getElementById("patientID").value    = 	'<%=request.getAttribute("PatId").toString()%>';
		<%		}if(request.getAttribute("radiologyfromDate") != null ) {%>
					document.getElementById("dateFrom").value    = 	'<%=sdf1.format((Date)request.getAttribute("radiologyfromDate"))%>';
		<%		}if(request.getAttribute("radiologytoDate") != null ) {%>
					document.getElementById("dateTo").value    = 	'<%=sdf1.format((Date)request.getAttribute("radiologytoDate"))%>';
		<%		}if(request.getAttribute("radiologydeptID") != null ) {%>
					document.getElementById("deptId").value    = 	'<%=request.getAttribute("radiologydeptID").toString()%>';
		<%		}if(request.getAttribute("radiologyepisodeType") != null ) {%>
					document.getElementById("episodeType").value    = 	'<%=request.getAttribute("radiologyepisodeType").toString()%>';
		<%		}	if(request.getAttribute("statusType") != null ) {
					String sType	=	 request.getAttribute("statusType").toString();
					if(sType.equalsIgnoreCase("ResultEntered")){ %>
						document.getElementById("status1").checked=true;
		<%			}else if(sType.equalsIgnoreCase("Authorized")){ %>
						document.getElementById("status2").checked=true;
		<%			}else if(sType.equalsIgnoreCase("De-Authorized")){ %>
						document.getElementById("status3").checked=true;
		<%			}else if(sType.equalsIgnoreCase("All")){ %>
						document.getElementById("status4").checked=true;
		<%			}  
				}    %>
				loadValues();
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
				
				 $('#saveAck').click(function() {
				        if ($(this).is(':checked')) {
				            $('#authCheckId').attr('disabled', 'disabled');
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
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly=false;
			}
			
			function resetServiceValue1(){
				document.getElementById('testNameID').value="";
				document.getElementById('serviceName').value="";
				document.getElementById('serviceName').readOnly=false;
		    }
			
			function checkQuote() {
                if(event.keyCode == 34) {//double quotes
                event.keyCode = 0;
                return false;
                }
                if(event.keyCode == 39) {//single quotes
                event.keyCode = 0;
                return false;
                }
				if (event.keyCode === 60 || event.keyCode === 62) {//<,> symbols
			    event.keyCode = 0;
				return false;
                }
				if (event.keyCode === 92 ) {
			    event.keyCode = 0;
				return false;
                }
				if (event.keyCode === 96 ) {
			    event.keyCode = 0;
				return false;
                }
				if (event.keyCode === 124 ) {
			    event.keyCode = 0;
				return false;
                }
				if (event.keyCode === 126  ) {
			    event.keyCode = 0;
				return false;
                }
				if (event.keyCode === 47  ) {
			    event.keyCode = 0;
				return false;
                }
	}
		
			function addRowOfContainers(val,status,uid,result,status1) {
				//alert(val+"---"+status+"===="+uid+"==="+result+"==="+status1);
				var mlastRow=document.getElementById('containerDetailsTbl').rows.length-1;
				var tbl = document.getElementById('containerDetailsTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					
					var cell1 = row.insertCell(0);
					cell1.width="1%";
					var textNode1 = document.createTextNode('Check');
					cell1.appendChild(textNode1);
					
					var cell2 = row.insertCell(1);
					cell2.width="9%";
					var textNode2 = document.createTextNode('PatientID');
					cell2.appendChild(textNode2);
					
					var cell22 = row.insertCell(2);
					cell22.width="11%";
					var textNode22 = document.createTextNode('Patient Name');
					cell22.appendChild(textNode22);
					
					var cell222 = row.insertCell(3);
					cell222.width="9%";
					var textNode222 = document.createTextNode('Episode ID  ');
					cell222.appendChild(textNode222);
					
					var cell233 = row.insertCell(4);
					cell233.width="9%";
					var textNode233 = document.createTextNode('Department');
					cell233.appendChild(textNode233);
					
					var cell3 = row.insertCell(5);
					cell3.width="9%";
					var textNode3 = document.createTextNode('Test Name');
					cell3.appendChild(textNode3);  
					
					var cell4 = row.insertCell(6);
					cell4.width="9%";
					var textNode4 = document.createTextNode('Sensitive Results');
					cell4.appendChild(textNode4);
					
					var cell5 = row.insertCell(7);
					cell5.width="11%";
					var textNode5 = document.createTextNode('Results');
					cell5.appendChild(textNode5);
					
					/* var cell6 = row.insertCell(8);
					cell6.width="10%";
					var textNode6 = document.createTextNode('Final Comment');
					cell6.appendChild(textNode6); */
					
					var cell7 = row.insertCell(8);
					cell7.width="9%";
					var textNode7 = document.createTextNode('Authorized By');
					cell7.appendChild(textNode7);
					
					if(status!="ResultEntered"){
						var cell8 = row.insertCell(9);
						cell8.width="10%";
						var textNode8 = document.createTextNode('Reason for De-Authorize');
						cell8.appendChild(textNode8);
					}
					if(status=="All"){
						var cell8 = row.insertCell(10);
						cell8.width="10%";
						var textNode8 = document.createTextNode('Status');
						cell8.appendChild(textNode8);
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
					var cell0 		= 	row.insertCell(0);
					var ell0 		= 	document.createElement('input');
					ell0.type 		= 	'hidden';
					ell0.name 		= 	'resultId' + iteration;
					ell0.id 		= 	'resultId' + iteration;
					ell0.size		=	13;
					ell0.readOnly	=	true;
					cell0.appendChild(ell0);
					
					var ell01 		= 	document.createElement('input');
					ell01.type 		= 	'checkbox';
					ell01.name 		= 	'authCheckId' + iteration;
					ell01.id 		= 	'authCheckId' + iteration;
					cell0.appendChild(ell01);
					
					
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
					el1111.size		=	13;
					el1111.readOnly	=	true;
					cell111.appendChild(el1111);
					
					var el1111h     = 	document.createElement('label');
					el1111h.name 	= 	'patNameh' + iteration;
					el1111h.id 		= 	'patNameh' + iteration;
					cell111.appendChild(el1111h);
					
					var cell3 		= 	row.insertCell(3);
					var el13 		= 	document.createElement('input');
					el13.type 		= 	'hidden';
					el13.name 		= 	'episodeId' + iteration;
					el13.id 		= 	'episodeId' + iteration;
					el13.size		=	13;
					el13.readOnly	=	true;
					cell3.appendChild(el13);
					
					
					var el13h 		= 	document.createElement('label');
					el13h.name 		= 	'episodeIdh' + iteration;
					el13h.id 		= 	'episodeIdh' + iteration;
					cell3.appendChild(el13h);
					
					var cell4       =   row.insertCell(4);
					var ell4h       =   document.createElement('label');
					ell4h.name 		= 	'departmentH' + iteration;
					ell4h.id 		= 	'departmentH' + iteration;
					cell4.appendChild(ell4h);
					
					var cell5       =   row.insertCell(5);
					var ell5h       =   document.createElement('label');
					ell5h.name 		= 	'testNameIdh' + iteration;
					ell5h.id 		= 	'testNameIdh' + iteration;
					cell5.appendChild(ell5h);
					
					var cell6       =   row.insertCell(6);
					var ell6h       =   document.createElement('label');
					ell6h.name 		= 	'senResultH' + iteration;
					ell6h.id 		= 	'senResultH' + iteration;
					cell6.appendChild(ell6h);
					
					var cell7	    = 	row.insertCell(7);
					var ell7h       = 	document.createElement('input');
					ell7h.type      = 	'button';
					ell7h.name 	    = 	'statustext' + iteration;
					ell7h.id 	    = 	'statustext' + iteration;
					ell7h.onclick	=	function(){openResult(uid,result,iteration,status)}
					cell7.appendChild(ell7h);
					
					/* var cell8	    = 	row.insertCell(8);
					var ell8h       = 	document.createElement('textarea');
					ell8h.name 	    = 	'finalCmt' + iteration;
					ell8h.id 	    = 	'finalCmt' + iteration;
					cell8.appendChild(ell8h); */
					
					var cell9       =   row.insertCell(8);
					var ell9h       = 	document.createElement('label');
					ell9h.name 	    = 	'authBy' + iteration;
					ell9h.id 		= 	'authBy' + iteration;
					cell9.appendChild(ell9h);
                     
					if(status!="ResultEntered"){ 
                    var cell10	    = 	row.insertCell(9);
					var ell10h      = 	document.createElement('textarea');
					ell10h.name 	= 	'reasonDeAuth' + iteration;
					ell10h.id 	    = 	'reasonDeAuth' + iteration;
					ell10h.onkeypress	=	function(){return checkQuote()}
					cell10.appendChild(ell10h);	
                    }
					
					if(status=="All"){
                    var cell11      =   row.insertCell(10);
					var ell11h      = 	document.createElement('label');
					ell11h.name 	=   'CStatus' + iteration;
					ell11h.id 		= 	'CStatus' + iteration;
					cell11.appendChild(ell11h);					
					}		
				}
			}
			
			function openResult(uid,result,i,status)
	        {
				//alert(status+'---473');
				if(status=="ResultEntered"){
					if(document.getElementById('authCheckId'+i).checked){
						var url='radiologyResultsEntry.jsp?uniqueID='+uid+'&result='+result;
						//targetWin = window.open(url,'123','scrollbar=yes;dialogWidth:1000; dialogHeight:650;');
						window.open(url,'check','scrollbars=yes;dialogWidth:1000; dialogHeight:650;');
					}else{
						//alert("480---");
						jQuery.blockUI( { 
						theme:     true, 
						title:    'Radiology Result Authorization', 
						message:  'Please check the check Box', 
						timeout:   2000 
						});
					}
				}else{
					if(document.getElementById('authCheckId'+i).checked){
						var url='radiologyResultsEntry.jsp?uniqueID='+uid+'&result='+result;
							//targetWin = window.open(url,'123','scrollbar=yes;dialogWidth:1000; dialogHeight:650;');
							window.open(url,'check','scrollbars=yes;dialogWidth:1000; dialogHeight:650;');
							
						/*if(document.getElementById('reasonDeAuth'+i).value == "" && status == "Authorized"){
							alert("==="+document.getElementById('reasonDeAuth'+i).value);
							jQuery.blockUI( { 
								theme:     true, 
								title:    'Radiology Result Authorization', 
								message:  'Please add remarks', 
								timeout:   2000 
							});
						}else{
							var url='radiologyResultsEntry.jsp?uniqueID='+uid+'&result='+result;
							//targetWin = window.open(url,'123','scrollbar=yes;dialogWidth:1000; dialogHeight:650;');
							window.open(url,'check','scrollbars=yes;dialogWidth:1000; dialogHeight:650;');
						}*/
				//targetWin.focus();
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Radiology Result Authorization', 
						message:  'Please check the check Box', 
						timeout:   2000 
					});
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
			
			/*function patientIdDisable(id){
				document.getElementById("labcheckID"+id).disabled=true;
			}*/
			//added by venky
			function checkValidation(){
				var tbllen 		= 	document.radiologyacknowledge.containerDetailsTblLength.value;
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('authCheckId'+i).checked) {
						return true;
					}
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Radiology Result Authorization', 
					message:  'Please Check At Least One Check Box', 
					timeout:   2000 
				});
				return false;
			}
			function checkSearchValidation(){
				if(document.getElementById("patientID").value!="" || document.getElementById("dateFrom").value!="" || document.getElementById("dateTo").value!="" || document.getElementById("deptId").value!="" ||document.getElementById("testNameID").value!=""){
					return true;
				}
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Radiology Result Authorization', 
					message:  'Please Select Any One Option', 
					timeout:   2000 
				});
				return false;
			}
			
		function DeauthorisedValidation() {
    var tbllen = document.radiologyacknowledge.containerDetailsTblLength.value;
    var checkBoxChecked = false;
    var reasonProvidedForChecked = true; 

    for (var i = 1; i <= tbllen; i++) {
        var authChecked = document.getElementById('authCheckId' + i).checked;
        var reasonValue = document.getElementById('reasonDeAuth' + i).value;
        if (authChecked) {
            checkBoxChecked = true;
            if (reasonValue.trim() === "") {
                reasonProvidedForChecked = false;
            }
        }
    }
    if (!checkBoxChecked) {
        jQuery.blockUI({
            theme: true,
            title: 'Radiology Result Authorization',
            message: 'Please Check At Least One Check Box',
            timeout: 2000
        });
        return false;
    }
    if (!reasonProvidedForChecked) {
        jQuery.blockUI({
            theme: true,
            title: 'Radiology Result Authorization',
            message: 'Please Enter Reason For De-Authorize.',
            timeout: 2000
        });
        return false;
    }
    return true;
 }

    function DeauthorisedValidation1(){
    var tbllen = document.radiologyacknowledge.containerDetailsTblLength.value;
	    for (i=1;i<=tbllen;i++){
		if(document.getElementById('authCheckId'+i).checked) {
			return true;
			}
		}
			jQuery.blockUI( { 
			theme:     true, 
			title:    'Radiology Result Authorization', 
			message:  'Please Check At Least One Check Box', 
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
					<h3>Radiology Result Authorization</h3>    
				</div>
				<form id="radiologyacknowledge" name="radiologyacknowledge" action="radioAuthorizationSearch.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right" width="47%" >Patient ID</td>
							<td width=53%><input type="text" maxlength="14" name="patientID"  id="patientID"  />&nbsp;&nbsp;
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValue()"/> 
							</td>
						</tr>
						<tr>
							<td align="right" width=47%>Date [From - To] </td>
							<td><input type="text" name="dateFrom" id="dateFrom" class="input_field_medium validate[custom[custdate]] text-input datepicker" onkeydown="return false" value="<%=currDate%>" />	-  <input type="text" name="dateTo" id="dateTo" class="input_field_medium validate[custom[custdate],future[#dateFrom]] text-input datepicker" onkeydown="return false" value="<%=currDate%>" /></td>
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
								<input type="radio"  id="status1" name="status" value="ResultEntered" checked="true">Pending&nbsp;&nbsp;
								<input type="radio"  id="status2" name="status" value="Authorized">Authorized &nbsp;&nbsp;
								<input type="radio"  id="status3" name="status" value="De-Authorized">	De-Authorized&nbsp;&nbsp;
								<input type="radio"  id="status4" name="status" value="All">All&nbsp;&nbsp;

							</td>
						</tr>
						<tr>
							<td align="right" colspan="2">
								<input type="submit" id="searchSample" name="searchSample" value="Search" onclick="set('radioauthsearch');return checkSearchValidation();" />
								
							</td>
						</tr>
						<tr>
							<td colspan="2"> 
								<div style="width:100%; height:300px; overflow:scroll; border:1px solid;">
									<table id="containerDetailsTbl" border="0" width="112%">
										<input type="hidden" name="containerDetailsTblLength" id="containerDetailsTblLength" />
									</table>
								</div>
							</td>
						</tr>
					<%	if(request.getAttribute("radioAuthList") != null ){ %>
							<tr>
								<div align="right">
									<table align="right">
										<%if(request.getAttribute("statusType")!=null && request.getAttribute("statusType").toString().equalsIgnoreCase("ResultEntered") ){%>
													<tr>
													   <td> 
															<input type="submit"  value="De-Authorised" class="addPointerEvents" onclick=" set('resultDeauthorised');return DeauthorisedValidation1();"/>
														</td>
														<td > 
															<input type="submit" name="Save" value="Authorize" class="addPointerEvents" onclick=" set('radioauthsave');return checkValidation();"/>
														</td>
													
										<%	}	if(request.getAttribute("statusType")!=null && request.getAttribute("statusType").toString().equalsIgnoreCase("Authorized") ){%>
													
														<td> 
															<input type="submit"  value="De-Authorised" class="addPointerEvents" onclick=" set('resultDeauthorised');return DeauthorisedValidation();"/>
														</td>
													</tr>
										<%		}	%>
									</table>
								<div>
							</tr>
					<%  } %>
						<tr>
							<td align="right" colspan="2">
							<input type="hidden" id="dispatch" name="dispatch" />
							    <input type="hidden" id="testNameID" name="testNameID" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>