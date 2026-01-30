<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.Stage2HeaderTbl"%>
<%@ page import="com.cgsl.neura.bean.Stage2MaternalDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.Stage2FoetusDetailsTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util	=	Utility.getInstance();
   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
 %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.Stage2HeaderTbl" scope="page" />
<jsp:useBean id="maternalChildBean" class="com.cgsl.neura.bean.Stage2MaternalDetailsTbl" scope="page" />
<html>
	<head>
<style>
	
	 .pointerEvents{
                pointer-events:none !important;
                }
	</style>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
	    <script>
		<%  	int g=1;	 
				int tl=0;
				String rno="",matstage2id="",stage2id="";
				int rrno=0;
				int matsize = 0;
				String patient="";
		%>
			
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000);
				document.saveForm.dispatch.value=target;
			}
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Maternity Stage-2', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
						
			function loadValues(){
				
					<%if(request.getAttribute("epiStatus")!=null ){
					String epiStatus  = (String) request.getAttribute("epiStatus");
					if(epiStatus.equalsIgnoreCase("close")){%>
					document.getElementById("update").disabled=true;
					<%}}%>
			<%	if(request.getAttribute("stag2Bean")!=null){
					bean =(Stage2HeaderTbl)request.getAttribute("stag2Bean");
					if(bean!=null){
						if(bean.getPatientDetailsTbl()!=null){  %>
							document.getElementById("patientId").value	 =	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
			<%			}if(bean.getPatientDetailsTbl()!=null){  %>
							document.getElementById("name").value	 =	'<%=util.getPatientFullName(bean.getPatientDetailsTbl())%>';
			<%			}if(bean.getStage2Id()!=null){ %>
							document.getElementById("stage2Id").value	 	 =	'<%=bean.getStage2Id()%>';
			<%			}if(bean.getPlurality()!=null){ %>
							document.getElementById("plurality").value	 	 =	'<%=bean.getPlurality()%>';
							document.getElementById("plurality").readOnly	 =	'true';
							maternalData('<%=bean.getPlurality()%>');
							
			<%			}
						if(bean.getEpisodeDetailsTbl()!=null){	%>
							document.getElementById("episodeid").value	 =	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
			<%			}
					}
					if(request.getAttribute("maternalList")!=null){
						ArrayList mtrlist =(ArrayList)request.getAttribute("maternalList");
						if(mtrlist!=null && mtrlist.size()>0){
							Iterator mit = mtrlist.iterator();
							int k = 1;
							while(mit.hasNext()){
								Stage2MaternalDetailsTbl maternalBean	=	(Stage2MaternalDetailsTbl)mit.next();
								if(maternalBean.getStage2MaternalId()!=null){  %>
									document.getElementById("stage2MaternalId<%=k%>").value	 =	'<%=maternalBean.getStage2MaternalId()%>';
			<%					}if(maternalBean.getMasterDeliveryMethodTbl()!=null){  %>
									document.getElementById("deliveryType<%=k%>").value	 =	'<%=maternalBean.getMasterDeliveryMethodTbl().getDeliveryMethodId()%>';
									displayFieldsRow('<%=k%>');
			<%					}if(maternalBean.getMasterEpisiotomyTypeTbl()!=null){  %>
									document.getElementById("episotomyid<%=k%>").value	 =	'<%=maternalBean.getMasterEpisiotomyTypeTbl().getEpisiotomyTypeId()%>';
			<%					}if(maternalBean.getPerinaelTear()!=null){  %>
									document.getElementById("perTear<%=k%>").value	 =	'<%=maternalBean.getPerinaelTear()%>';
										displayDegreeofTearRow('<%=maternalBean.getPerinaelTear()%>','<%=k%>');
			<%					}if(maternalBean.getMasterDegreeTearTbl()!=null){  %>
									document.getElementById("degreeTear<%=k%>").value	 =	'<%=maternalBean.getMasterDegreeTearTbl().getDegreeTearId()%>';
			<%					}if(maternalBean.getRecordNo()!=null){  %>
									document.getElementById("recordno<%=k%>").value	 =	'<%=maternalBean.getRecordNo()%>';
			<%					}if(maternalBean.getMasterBabyPresentationTbl()!=null){  %>
									document.getElementById("babypresent<%=k%>").value	 =	'<%=maternalBean.getMasterBabyPresentationTbl().getBabyPresentationId()%>';
			<%					}if(maternalBean.getMasterBabyPositionTbl()!=null){  %>
									document.getElementById("babyposition<%=k%>").value	 =	'<%=maternalBean.getMasterBabyPositionTbl().getBabyPositionId()%>';
			<%					}if((byte)maternalBean.getCordAroundNeck()==1){  %>
									document.getElementById("cordaroundneck<%=k%>").value	 =	'Yes';
			<%					}else{ %>
										document.getElementById("cordaroundneck<%=k%>").value	 =	'No';
			<%					}if(maternalBean.getOutcomeOfPregnancy()!=null){  %>
									document.getElementById("outcome<%=k%>").value	 =	'<%=maternalBean.getOutcomeOfPregnancy()%>';
			<%					}%>
			
		
			<%
								k++;
							}
						}
					}
					if(request.getAttribute("foetusList")!=null){
						ArrayList foetuslist =(ArrayList)request.getAttribute("foetusList");
						if(foetuslist!=null && foetuslist.size()>0){
							Iterator fit = foetuslist.iterator();
							int s = 1;
							while(fit.hasNext()){
								Stage2FoetusDetailsTbl foetusBean	=	(Stage2FoetusDetailsTbl)fit.next();
								if(foetusBean.getSage2FoetusId()!=null){  %>
									document.getElementById("sage2FoetusId<%=s%>").value	 =	'<%=foetusBean.getSage2FoetusId()%>';
			<%					}if(foetusBean.getMasterGenderTbl()!=null){  %>
									document.getElementById("gender<%=s%>").value			 =	'<%=foetusBean.getMasterGenderTbl().getGenderId()%>';
			<%					}if(foetusBean.getRecordNo()!=null){  %>
									document.getElementById("recordnof<%=s%>").value		 =	'<%=foetusBean.getRecordNo()%>';
			<%					}if(foetusBean.getDateOfBirth()!=null){  %>
									document.getElementById("dob<%=s%>").value	 		 =	'<%=sdf.format(foetusBean.getDateOfBirth())%>';
			<%					}if(foetusBean.getBHours()!=null){  %>
			
			<%if(foetusBean.getBHours()<10){%>
			document.getElementById("thour<%=s%>").value	 		 =	'0'+<%=foetusBean.getBHours()%>;
			<%}else{%>
			document.getElementById("thour<%=s%>").value	 		 =	'<%=foetusBean.getBHours()%>';
			<%}%>
									
			<%					}if(foetusBean.getBMin()!=null){  %>
			
			<%if(foetusBean.getBMin()<10){%>
			document.getElementById("tminit<%=s%>").value	 		 =	'0'+<%=foetusBean.getBMin()%>;
			<%}else{%>
			document.getElementById("tminit<%=s%>").value	 		 =	'<%=foetusBean.getBMin()%>';
			<%}%>
									
			<%					}if(foetusBean.getBSec()!=null){  %>
			
			<%if(foetusBean.getBSec()<10){%>
			document.getElementById("tsecs<%=s%>").value	 		 =	'0'+<%=foetusBean.getBSec()%>;
			<%}else{%>
			document.getElementById("tsecs<%=s%>").value	 		 =	'<%=foetusBean.getBSec()%>';
			<%}%>
									
			<%					}if(foetusBean.getApgarScore()!=null){  %>
									document.getElementById("apgarScore<%=s%>").value	 		 =	'<%=foetusBean.getApgarScore()%>';
			<%					}if(foetusBean.getAppearance()!=null){  %>
									document.getElementById("appearance<%=s%>").value	 		 =	'<%=foetusBean.getAppearance()%>';
			<%					}if(foetusBean.getAppearanceScore()!=null){  %>
									document.getElementById("appearScore<%=s%>").value	 		 =	'<%=foetusBean.getAppearanceScore()%>';
			<%					}if(foetusBean.getPulse()!=null){  %>
									document.getElementById("pulse<%=s%>").value	 		 =	'<%=foetusBean.getPulse()%>';
			<%					}if(foetusBean.getPulseScore()!=null){  %>
									document.getElementById("pulseScore<%=s%>").value	 		 =	'<%=foetusBean.getPulseScore()%>';
			<%					}if(foetusBean.getGrimace()!=null){  %>
									document.getElementById("grimace<%=s%>").value	 		 =	'<%=foetusBean.getGrimace()%>';
			<%					}if(foetusBean.getGrimaceScore()!=null){  %>
									document.getElementById("grimaceScore<%=s%>").value	 		 =	'<%=foetusBean.getGrimaceScore()%>';
			<%					}if(foetusBean.getActivity()!=null){  %>
									document.getElementById("activity<%=s%>").value	 		 =	'<%=foetusBean.getActivity()%>';
			<%					}if(foetusBean.getActivityScore()!=null){  %>
									document.getElementById("activityScore<%=s%>").value	 		 =	'<%=foetusBean.getActivityScore()%>';
			<%					}if(foetusBean.getRespiration()!=null){  %>
									document.getElementById("respiration<%=s%>").value	 		 =	'<%=foetusBean.getRespiration()%>';
			<%					}if(foetusBean.getRespirationScore()!=null){  %>
									document.getElementById("respirationScore<%=s%>").value	 		 =	'<%=foetusBean.getRespirationScore()%>';
			<%					}if(foetusBean.getTotalScore()!=null){  %>
									document.getElementById("totalscore<%=s%>").value	 		 =	'<%=foetusBean.getTotalScore()%>';
			<%					}
								s++;
							}
						}
					}
				}  %>
			}
			
			function displayFieldsRow(iteration){
				var dm = document.getElementById('deliveryType'+iteration).value;
				if(dm == "1005"){
				    document.getElementById('episotomyid'+iteration).disabled = true;
					document.getElementById('episotomyid'+iteration).value = "";
				}else{
					document.getElementById('episotomyid'+iteration).disabled = false;
				}
			}
			
			function displayDegreeofTearRow(val,iteration){
				var pTear =val; 
				if(pTear == "yes"){
					document.getElementById('degreeTear'+iteration).disabled=false;
				}else{
					document.getElementById('degreeTear'+iteration).disabled=true;
					document.getElementById('degreeTear'+iteration).value="";
				}
			}
			
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				window.open(theURL,winName,features);
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria+"&stage=stage2";
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,dob) {
				document.getElementById("patientId").value=id;
				document.getElementById("name").value=firstName;
				document.getElementById("patientId").focus();
				document.getElementById("episodeid").value=episodeId;
			}
			
			function checkRecordNo(rno){
				var tlen= document.getElementById('mainTable').rows.length-1
				var i =1;
				var rFlag = false;
				for(i=1; i<=tlen; i++){
					if(document.getElementById('recordno'+i)!=null){
						if(document.getElementById('recordno'+i).value == rno){
							rFlag = true;
						}
					}
				}
				return rFlag;
			}
			
			function maternalData(plurarity){
				var i;
				if(plurarity=="Single")
					i=1;
				if(plurarity=="Twin")
					 i=2;
				if(plurarity=="Triplets")
					i=3;				    
				if(plurarity=="Quintuplets")
					i=4;	 
				if(plurarity=="Pentuplets")
					i=5;
				if(plurarity=="Sextuplets")
					i=6;
				if(plurarity=="Septuplets")
					i=7;
				if(plurarity=="Octuplets")
					i=8;
	  
				var tbl = document.getElementById('mainTable');
				var lastRow = tbl.rows.length;
				if(lastRow>1) {
					while(lastRow!=1){
						document.getElementById("mainTable").deleteRow(lastRow-1);
						lastRow--;
					}
				}
				for(var iteration=1;iteration<=i;iteration++){	
					(function(iteration) {
						var row = tbl.insertRow(iteration);
						var cell0 = row.insertCell(0);
						var el0 = document.createElement('input');
						el0.type = 'hidden';
						el0.name = 'stage2MaternalId' + iteration;
						el0.id = 'stage2MaternalId' + iteration;
						//el0.value=iteration;
						cell0.appendChild(el0);
						
						var cell1 		= 	row.insertCell(1);
						var el1 		= 	document.createElement('SELECT') ;
						el1.name 		= 	'deliveryType' + iteration;
						el1.id 			= 	'deliveryType' + iteration;
						el1.className	=	"input_field_mdropdown validate[required]";	
						el1.onchange=function(){displayFieldsRow(iteration)};
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el1.options.add(objOption) 
			<% 			try {
							Hashtable ht			=		util.getDeliveryMethods();
							ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
							int id					=	0; 
							String desc				=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 					= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 				= 	ht.get(id).toString();	 %>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el1.options.add(objOption1)
			<% 				}
						} catch (Exception ex) {
							ex.printStackTrace();
						}	%>
						cell1.appendChild(el1); 
					
						var cell2 		= 	row.insertCell(2);
						var el2 		= 	document.createElement('SELECT') ;
						el2.name 		= 	'episotomyid' + iteration;
						el2.id 			= 	'episotomyid' + iteration;
						el2.className	=	'input_field_sdropdown';
						//el2.className	=	"input_field_mdropdown validate[required]";	
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el2.options.add(objOption) 
			<% 			try {
							Hashtable ht			=	util.getEpisotomy();
							ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
							int id					=	0; 
							String desc				=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 					= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 				= 	ht.get(id).toString();	 %>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el2.options.add(objOption1)
			<% 				}
						} catch (Exception ex) {
							ex.printStackTrace();
						}	%>
						cell2.appendChild(el2); 
				
						var cell3 = row.insertCell(3);
						var el3 = document.createElement('SELECT');
						el3.name = 'perTear' + iteration;
						el3.id = 'perTear' + iteration;
						el3.className	=	"input_field_small validate[required]";
						el3.onchange=function(){displayDegreeofTearRow(this.value ,iteration)};
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el3.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Yes"; 
						objOption1.value="yes";
						el3.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="No"; 
						objOption2.value="no";
						el3.options.add(objOption2) 
						cell3.appendChild(el3);
				
						var cell4 		= 	row.insertCell(4);
						var el4		    = 	document.createElement('SELECT') ;
						el4.name 	= 	'degreeTear' + iteration;
						el4.id 		= 	'degreeTear' + iteration;
						el4.className	=	'input_field_sdropdown';
					//  el4.className	=	"input_field_mdropdown validate[required]";	
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el4.options.add(objOption) 
			<% 			try {
							Hashtable ht			=	util.getDegreeofTear();
							ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
							int id					=	0; 
							String desc				=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 					= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 				= 	ht.get(id).toString();	 %>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el4.options.add(objOption1)
			<% 				}
						} catch (Exception ex) {
							ex.printStackTrace();
						}	%>
						cell4.appendChild(el4); 
				
						var cell6 = row.insertCell(5);
						var el6 = document.createElement('input');
						el6.type = 'text';
						el6.name = 'recordno' + iteration;
						el6.id 	= 'recordno' + iteration;
						el6.value	=	iteration;
						el6.readOnly=true;
						cell6.appendChild(el6);
			  
						var cell7 		= 	row.insertCell(6);
						var el7 		= 	document.createElement('SELECT') ;
						el7.name 		= 	'babypresent' + iteration;
						el7.id 			= 	'babypresent' + iteration;
						el7.className	=	"input_field_mdropdown validate[required]";	
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el7.options.add(objOption) 
			<% 			try {
							Hashtable ht			=	util.getBabyPresentationList();
							ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
							int id					=	0; 
							String desc				=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 					= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 				= 	ht.get(id).toString();	 %>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el7.options.add(objOption1)
			<% 				}
						} catch (Exception ex) {
							ex.printStackTrace();
						}	%>
						cell7.appendChild(el7); 
			  
						var cell8 		= 	row.insertCell(7);
						var el8 		= 	document.createElement('SELECT') ;
						el8.name 		= 	'babyposition' + iteration;
						el8.id 			= 	'babyposition' + iteration;
						el8.className	=	"input_field_mdropdown validate[required]";	
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el8.options.add(objOption) 
			<% 			try {
							Hashtable ht			=	util.getBabyPositionList();
							ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
							int id					=	0; 
							String desc				=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 					= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 				= 	ht.get(id).toString();	 %>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el8.options.add(objOption1)
			<% 				}
						} catch (Exception ex) {
							ex.printStackTrace();
						}	%>
						cell8.appendChild(el8); 
					
						var cell9 = row.insertCell(8);
						var el9 = document.createElement('SELECT');
						el9.name = 'cordaroundneck' + iteration;
						el9.id = 'cordaroundneck' + iteration;
						el9.className	=	"input_field_small validate[required]";
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el9.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Yes"; 
						objOption1.value="Yes";
						el9.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="No"; 
						objOption2.value="No";
						el9.options.add(objOption2) 
						cell9.appendChild(el9);
					
						var cell10 = row.insertCell(9);
						var el10 = document.createElement('SELECT');
						el10.name = 'outcome' + iteration;
						el10.id = 'outcome' + iteration;
						el10.className	=	"input_field_small validate[required]";
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el10.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Live Birth"; 
						objOption1.value="Live Birth";
						el10.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="Still Birth"; 
						objOption2.value="Still Birth";
						el10.options.add(objOption2) 
						cell10.appendChild(el10);
					}(iteration));
				}
				document.saveForm.tablelength.value=i;
				foetusDetails(plurarity);
			}
			
			//For Foetus Details
			
			function foetusDetails(plurarity){
				var i;
				if(plurarity=="Single")
					i=1;
				if(plurarity=="Twin")
					 i=2;
				if(plurarity=="Triplets")
					i=3;				    
				if(plurarity=="Quintuplets")
					i=4;	 
				if(plurarity=="Pentuplets")
					i=5;
				if(plurarity=="Sextuplets")
					i=6;
				if(plurarity=="Septuplets")
					i=7;
				if(plurarity=="Octuplets")
					i=8;	
				var tbl = document.getElementById('foetusDetailsTable');
				var lastRow = tbl.rows.length;
				if(lastRow>1) {
					while(lastRow!=1){
						document.getElementById("foetusDetailsTable").deleteRow(lastRow-1);
						lastRow--;
					}
				}
				for(var iteration=1;iteration<=i;iteration++){	
					(function(iteration) {
						var row = tbl.insertRow(iteration);
						var cell0 = row.insertCell(0);
						var el0 = document.createElement('input');
						el0.type = 'hidden';
						el0.name = 'sage2FoetusId' + iteration;
						el0.id = 'sage2FoetusId' + iteration;
						//el0.value=iteration;
						//el0.onclick = function (){select(iteration)};
						cell0.appendChild(el0);
				
						var cell1 		= 	row.insertCell(1);
						var el1 		= 	document.createElement('SELECT') ;
						el1.name 		= 	'gender' + iteration;
						el1.id 			= 	'gender' + iteration;
						el1.className	=	"input_field_mdropdown validate[required]";	
						el1.onchange=function(){displayFieldsRow(iteration)};
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el1.options.add(objOption) 
			<% 			try {
							Hashtable ht			=  (Hashtable) application.getAttribute("genderList");
							ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
							int id					=	0; 
							String desc				=	"";
							for(int i=0;i<listOfIds.size();i++) {
								id 					= 	Integer.parseInt(listOfIds.get(i).toString());
								desc 				= 	ht.get(id).toString();	 %>
								var objOption1 		= 	document.createElement('option') ;  
								objOption1.text		=	"<%=desc%>"; 
								objOption1.value	=	"<%=id%>";
								el1.options.add(objOption1)
			<% 				}
						} catch (Exception ex) {
							ex.printStackTrace();
						}	%>
						cell1.appendChild(el1); 
					
						var cell2 = row.insertCell(2);
						var el2 = document.createElement('input');
						el2.type = 'text';
						el2.name = 'recordnof' + iteration;
						el2.id 	= 'recordnof' + iteration;
						el2.value	=	iteration;
						el2.readOnly=true;
						el2.size=1;
						
						cell2.appendChild(el2); 
						
						var cell3 = row.insertCell(3);
						var el3 = document.createElement('input');
						el3.type = 'text';
						el3.name = 'dob' + iteration;
						el3.id 	= 'dob' + iteration;
						//el3.value	=	iteration;
						el3.readOnly=true;
						el3.setAttribute('class','input_field_medium validate[custom[custdate],past[now]] text-input datepicker ');
						cell3.appendChild(el3); 
						mDynCalendar(iteration);
						
						var cell4 = row.insertCell(4);
						var el4 = document.createElement('SELECT');
						el4.type = 'text';
						el4.name = 'thour' + iteration;
						el4.id 	= 'thour' + iteration;
						el4.className	=	"input_field_mdropdown validate[required]";	
						el4.readOnly=true;
			  		    for(var hh=0; hh<=23;hh++){
							var objOption 	= 	document.createElement('option') ;
							if(hh<10){
								objOption.text	=	'0'+hh;
								objOption.value	=	'0'+hh;
							}else{
								objOption.text	=	hh;
								objOption.value	=	hh;
							}
							
							el4.options.add(objOption) 
			 		    }
						cell4.appendChild(el4); 
						
						var cell5 = row.insertCell(5);
						var el5 = document.createElement('SELECT');
						el5.type = 'text';
						el5.name = 'tminit' + iteration;
						el5.id 	= 'tminit' + iteration;
						el5.className	=	"input_field_mdropdown validate[required]";	
						el5.readOnly=true;
			  		    for(var mm=0; mm<=59;mm++){
							var objOption 	= 	document.createElement('option') ;
							if(mm<10){
							objOption.text	=	'0'+mm; 
							objOption.value	=	'0'+mm;
							}else{
								objOption.text	=	mm; 
							objOption.value	=	mm;
							}
							el5.options.add(objOption) 
			 		    }
						cell5.appendChild(el5); 
						
						var cell6 = row.insertCell(6);
						var el6 = document.createElement('SELECT');
						el6.type = 'text';
						el6.name = 'tsecs' + iteration;
						el6.id 	 = 'tsecs' + iteration;
						el6.className	=	"input_field_mdropdown validate[required]";		
						el6.readOnly=true;
			  		    for(var ss=0; ss<=59;ss++){
							var objOption 	= 	document.createElement('option') ;
							if(ss<10){
								objOption.text	=	'0'+ss; 
							objOption.value	=	'0'+ss;
							}else{
								objOption.text	=	ss; 
							objOption.value	=	ss;
							}
							
							el6.options.add(objOption) 
			 		    }
						cell6.appendChild(el6); 
						
					
						
						var cell8 = row.insertCell(7);
						var el8 = document.createElement('SELECT');
						el8.name = 'apgarScore' + iteration;
						el8.id = 'apgarScore' + iteration;
						el8.className	=	"input_field_small validate[required]";
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el8.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="1"; 
						objOption1.value="1";
						el8.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="5"; 
						objOption2.value="5";
						el8.options.add(objOption2) 
						var objOption3 = document.createElement('option') ;  
						objOption3.text="10"; 
						objOption3.value="10";
						el8.options.add(objOption3) 
						var objOption4 = document.createElement('option') ;  
						objOption4.text="15"; 
						objOption4.value="15";
						el8.options.add(objOption4) 
						var objOption5 = document.createElement('option') ;  
						objOption5.text="30"; 
						objOption5.value="30";
						el8.options.add(objOption5)
						cell8.appendChild(el8);
			//	appearance		
						var cell9 = row.insertCell(8);
						var el9 = document.createElement('SELECT');
						el9.name = 'appearance' + iteration;
						el9.id = 'appearance' + iteration;
						el9.className	=	"input_field_small validate[required]";
						el9.onchange=function(){calappear(iteration)};
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el9.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Blue or Pale"; 
						objOption1.value="Blue or Pale";
						el9.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="Body Pink,Hand and Feet Blue"; 
						objOption2.value="Body Pink,Hand and Feet Blue";
						el9.options.add(objOption2) 
						var objOption3 = document.createElement('option') ;  
						objOption3.text="Completely Pink"; 
						objOption3.value="Completely Pink";
						el9.options.add(objOption3) 
						cell9.appendChild(el9);
			//score			
						var cel10 = row.insertCell(9);
						var el10 = document.createElement('input');
						el10.type = 'text';
						el10.name = 'appearScore' + iteration;
						el10.id 	= 'appearScore' + iteration;
						//el10.value	=	iteration;
						el10.readOnly=true;
						el10.size=1;
						cel10.appendChild(el10); 
						
			//	pulse		
						var cel111 = row.insertCell(10);
						var el111 = document.createElement('SELECT');
						el111.name = 'pulse' + iteration;
						el111.id = 'pulse' + iteration;
						el111.className	=	"input_field_small validate[required]";
						el111.onchange=function(){calpulse(iteration)};
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el111.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Absent"; 
						objOption1.value="Absent";
						el111.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="Less than 100 beats per min"; 
						objOption2.value="Less than 100 beats per min";
						el111.options.add(objOption2) 
						var objOption3 = document.createElement('option') ;  
						objOption3.text="More than 100 beats per min"; 
						objOption3.value="More than 100 beats per min";
						el111.options.add(objOption3) 
						cel111.appendChild(el111);
			//score			
						var cel112 = row.insertCell(11);
						var el12 = document.createElement('input');
						el12.type = 'text';
						el12.name = 'pulseScore' + iteration;
						el12.id 	= 'pulseScore' + iteration;
						//el10.value	=	iteration;
						el12.readOnly=true;
						cel112.appendChild(el12); 
			//grimace		
						var cel113 = row.insertCell(12);
						var el113 = document.createElement('SELECT');
						el113.name = 'grimace' + iteration;
						el113.id = 'grimace' + iteration;
						el113.className	=	"input_field_small validate[required]";
						el113.onchange=function(){calgrimace(iteration)};
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el113.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Abscent"; 
						objOption1.value="Abscent";
						el113.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="Grimace"; 
						objOption2.value="Grimace";
						el113.options.add(objOption2) 
						var objOption3 = document.createElement('option') ;  
						objOption3.text="Grimace And Caugh Or Sneeze"; 
						objOption3.value="Grimace And Caugh Or Sneeze";
						el113.options.add(objOption3) 
						cel113.appendChild(el113);			
				//score			
						var cel114 = row.insertCell(13);
						var el14   = document.createElement('input');
						el14.type  = 'text';
						el14.name  = 'grimaceScore' + iteration;
						el14.id    = 'grimaceScore' + iteration;
						//el10.value	=	iteration;
						el14.size=1;
						el14.readOnly=true;
						cel114.appendChild(el14); 		
						
			//	activity		
						var cel115 = row.insertCell(14);
						var el115 = document.createElement('SELECT');
						el115.name = 'activity' + iteration;
						el115.id = 'activity' + iteration;
						el115.className	=	"input_field_small validate[required]";
						el115.onchange=function(){calactivity(iteration)};
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el115.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Limp"; 
						objOption1.value="Limp";
						el115.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="Some Flexing of Arms and Legs"; 
						objOption2.value="Some Flexing of Arms and Legs";
						el115.options.add(objOption2) 
						var objOption3 = document.createElement('option') ;  
						objOption3.text="Active motion"; 
						objOption3.value="Active motion";
						el115.options.add(objOption3) 
						cel115.appendChild(el115);			
				//score			
						var cel116 = row.insertCell(15);
						var el16   = document.createElement('input');
						el16.type  = 'text';
						el16.name  = 'activityScore' + iteration;
						el16.id    = 'activityScore' + iteration;
						//el10.value	=	iteration;
						el16.size=1;
						el16.readOnly=true;
						cel116.appendChild(el16); 		
						
			//respiration		
						var cel117 = row.insertCell(16);
						var el117 = document.createElement('SELECT');
						el117.name = 'respiration' + iteration;
						el117.id = 'respiration' + iteration;
						el117.className	=	"input_field_small validate[required]";
						el117.onchange=function(){calrespiration(iteration)};
						var objOption = document.createElement('option') ;  
						objOption.text="Select"; 
						objOption.value="";
						el117.options.add(objOption) 
						var objOption1 = document.createElement('option') ;  
						objOption1.text="Abscent"; 
						objOption1.value="Abscent";
						el117.options.add(objOption1) 
						var objOption2 = document.createElement('option') ;  
						objOption2.text="Slow,Weekly and Irregularly"; 
						objOption2.value="Slow,Weekly and Irregularly";
						el117.options.add(objOption2) 
						var objOption3 = document.createElement('option') ;  
						objOption3.text="Good,Strong Cry"; 
						objOption3.value="Good,Strong Cry";
						el117.options.add(objOption3) 
						cel117.appendChild(el117);			
				//score			
						var cel118 = row.insertCell(17);
						var el18   = document.createElement('input');
						el18.type  = 'text';
						el18.name  = 'respirationScore' + iteration;
						el18.id    = 'respirationScore' + iteration;
						//el10.value	=	iteration;
						el18.size=1;
						el18.readOnly=true;
						cel118.appendChild(el18); 			
				//tot score			
						var cel119 = row.insertCell(18);
						var el19   = document.createElement('input');
						el19.type  = 'text';
						el19.name  = 'totalscore' + iteration;
						el19.id    = 'totalscore' + iteration;
						//el10.value	=	iteration;
						el19.size=2;
						el19.readOnly=true;
						cel119.appendChild(el19); 
						
					}(iteration));
				}
				document.saveForm.tablelengthfoetus.value=i;
			}
			function mDynCalendar(iteration) {
				$('#dob'+iteration).datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			}
			
			function calappear(iteration) {
				if(document.getElementById("appearance"+iteration).value=="Blue or Pale"){
					document.getElementById("appearScore"+iteration).value="0";
					totscore(iteration);
				}
				if(document.getElementById("appearance"+iteration).value=="Body Pink,Hand and Feet Blue"){
					document.getElementById("appearScore"+iteration).value="1";
					totscore(iteration);
				}
				if(document.getElementById("appearance"+iteration).value=="Completely Pink"){
					document.getElementById("appearScore"+iteration).value="2";
					totscore(iteration);
				}
			}
			
			function calactivity(iteration) {
				if(document.getElementById("activity"+iteration).value=="Limp"){
					document.getElementById("activityScore"+iteration).value="0";
					totscore(iteration);
				}
				if(document.getElementById("activity"+iteration).value=="Some Flexing of Arms and Legs"){
					document.getElementById("activityScore"+iteration).value="1";
					totscore(iteration);
				}
				if(document.getElementById("activity"+iteration).value=="Active motion"){
					document.getElementById("activityScore"+iteration).value="2";
					totscore(iteration);
				}
			}
			
			function calrespiration(iteration){
				if(document.getElementById("respiration"+iteration).value=="Abscent"){
					document.getElementById("respirationScore"+iteration).value="0";
					totscore(iteration);
				}
				if(document.getElementById("respiration"+iteration).value=="Slow,Weekly and Irregularly")	{
					document.getElementById("respirationScore"+iteration).value="1";
					totscore(iteration);
				}
				if(document.getElementById("respiration"+iteration).value=="Good,Strong Cry"){
					document.getElementById("respirationScore"+iteration).value="2";
					totscore(iteration);
				}
			}

			function calgrimace(iteration) {
				if(document.getElementById("grimace"+iteration).value=="Abscent"){
					document.getElementById("grimaceScore"+iteration).value="0";
					totscore(iteration);
				}
				if(document.getElementById("grimace"+iteration).value=="Grimace"){
					document.getElementById("grimaceScore"+iteration).value="1";
					totscore(iteration);
				}
				if(document.getElementById("grimace"+iteration).value=="Grimace And Caugh Or Sneeze")	{
					document.getElementById("grimaceScore"+iteration).value="2";
					totscore(iteration);
				}
			}
			
			function calpulse(iteration){
				if(document.getElementById("pulse"+iteration).value=="Absent"){
					document.getElementById("pulseScore"+iteration).value="0";
					totscore(iteration);
				}
				if(document.getElementById("pulse"+iteration).value=="Less than 100 beats per min"){		
					document.getElementById("pulseScore"+iteration).value="1";
					totscore(iteration);
				}
				if(document.getElementById("pulse"+iteration).value=="More than 100 beats per min"){
					document.getElementById("pulseScore"+iteration).value="2";
					totscore(iteration);
				}
			}
			
			function totscore(iteration) {
				var i = 0;
				var i1=0;
				var j = 0;
				var j1=0;
				var i2=0;
				var tot = 0;
				i = Number(document.getElementById("appearScore"+iteration).value);
				j = Number(document.getElementById("pulseScore"+iteration).value);
				i1 = Number(document.getElementById("grimaceScore"+iteration).value);
				j1= Number(document.getElementById("activityScore"+iteration).value);
				i2 = Number(document.getElementById("respirationScore"+iteration).value);
				tot =Number(i+j+i1+j1+i2);
				document.getElementById("totalscore"+iteration).value = Number(tot);
			}
			
			function removeValidations() {
				$('#episodeid').removeClass('validate[required]');
				$('#deliveryType').removeClass('validate[required]');
				$('#episotomyid').removeClass('validate[required]');
				$('#perTear1').removeClass('validate[required]');
				$('#babypresent').removeClass('validate[required]');
				$('#babyposition').removeClass('validate[required]');
				$('#degreeTear').removeClass('validate[required]');
				$('#recordno').removeClass('validate[required]');
				$('#plurality').removeClass('validate[required]');
			}
			function refreshData(){
					location.reload();
							}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Maternity Stage-2</h3>    
				</div>
				<form  id="saveForm" name="saveForm" action="stageTwoAction.do" method="post">
					<table id="prno">
						<tr>
							<td width="50%" align="right">Patient ID<span class="mandatory"> *</span></td>
					<%	if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){ %>		
							<td>
								<input type="text"  id="patientId" name="patientId"  size="15" maxlength="15" class="input_field_medium validate[required]" readOnly="readOnly"/></td>
					<%	}else{ %>
							<td>
								<input type="text"  id="patientId" name="patientId"  size="15" maxlength="15" class="input_field_medium validate[required]" readOnly="readOnly"/>
									<a href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); ">
											<img border="0" src="images/icon_sfs.gif" class="icon">
									</a>
								<input name="fetch" type="submit" id="fetch" value="Fetch details..." onclick="set('fetch');removeValidations();" style="display:none;"/>
							</td>
					<%  }	%>
							<input type="hidden" name="dispatch" id="dispatch"/>
						</tr>  
						<input type="hidden" id="stage2Id"  name="stage2Id" />
						<input name="rhide" id ="rhide" type="hidden" value="" />
						<input name="FlagHide" id="FlagHide" type="hidden" value=""/>
						<input name="indexval" id="indexval" type="hidden" value=""/>
						<tr>
							<td width="50%" align="right">Patient Name<span class="mandatory">*</span></td>
							<td><input type="text" id="name" size="30" maxlength="30"  name="name"  readOnly /></td>
						</tr> 
						<tr>
							<td width="50%" align="right">Episode ID<span class="mandatory">*</span></td>
							<td><input type="text" id="episodeid" size="15" maxlength="15"  name="episodeid" class="input_field_medium validate[required]" readOnly /></td>
						</tr> 
						<tr>
							<td width="50%" align="right">Plurality<span class="mandatory">*</span></td>
							<td>
								<select type="select" id="plurality"  name="plurality" class="input_field_mdropdown validate[required]" onchange="maternalData(this.value);" >
									<option value="">Select</option>
									<option value="Single">Single</option>
									<option value="Twin">Twin</option>
									<option value="Triplets">Triplets</option>
									<option value="Quintuplets">Quintuplets</option>
									<option value="Pentuplets">Pentuplets</option>
									<option value="Sextuplets">Sextuplets</option>
									<option value="Septuplets">Septuplets</option>
									<option value="Octuplets">Octuplets</option>
								</select>	
							</td>
						</tr> 
					</table>
					<table width ="100%" id="metr">
						<div style="" align = "left" id="titletxt">
							<h4>Maternal Details</h4>    
						</div>
					</table>
					<table  id="mainTable">
						 <thead>
							<tr  class="hder">
								<th></th>
								<th>Delivery Method</th>
								<th>Episiotomy</th>
								<th>Perineal Tear</th>
								<th>Degree of Tear</th>
								<th>Record No.</th>
								<th>Baby Presentation</th>
								<th>Baby Position</th>
								<th>Cord Around Neck</th>
								<th>Outcome Of Pregnancy</th>
							</tr>
						</thead>
						<input name="tablelength" id="tablelength" type="hidden" value="" />
					</table>
					<table width ="100%" id="fos">
						<div style="" align = "left" id="titletxt">
							<h4>Foetus Details</h4>    
						</div>
					</table>
					<table id="foetusDetailsTable">
						<thead>
							<tr  class="hder">
								<th></th>
								<th>Gender</th>
								<th>Record<br>No.</th>
								<th>DOB</th>
								<th>Hours</th>
								<th>Minutes</th>
								<th>Secs.</th>
								<th>APGAR Score At</th>
								<th>Appearance</th>
								<th>Appearance Score</th>
								<th>Pulse</th>
								<th>Pulse Score</th>
								<th>Grimace (Reflex Irritability)</th>
								<th>Grimace (Reflex Irritability) Score</th>
								<th>Activity (Muscle Tone)</th>
								<th>Activity (Muscle Tone) Score</th>
								<th>Respiration</th>
								<th>Respiration Score</th>
								<th>Total Score</th>
							</tr>
						</thead>
						<input name="tablelengthfoetus" id="tablelengthfoetus" type="hidden" value="" />
					</table>
					<table width="100%">
						<tr>
							<th class="tblFooters" align="right" colSpan="5">
				<%				if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("update")){ %>
										<input name="update" type="submit" value="Update" class="addPointerEvents" id="update" onclick="set('update');"/>
										
				<%			    } else {	%>
									<input name="save" type="submit" id="save" class="addPointerEvents" value="Save" onclick="set('save');"/>
									
				<%     			}  	%>
				                   <input name="reset" id="reset"  type="button" value="Reset" onclick="refresh()" />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>
</html>