<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.PostingPeriodTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util 	= 	Utility.getInstance(); %>	
<jsp:useBean id="bean" class="com.cgsl.neura.bean.PostingPeriodTbl" scope="page" /> 
	<head>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value=target;		
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function addRowToTable() {
				var tbl = document.getElementById('tblPosting');
				var lastRow = tbl.rows.length-1;
				var iteration = lastRow-1; 
				var row = tbl.insertRow(lastRow); 	  
				var cell0 = row.insertCell(0);
				var checkBtn = document.createElement('input');
				checkBtn.type = 'CheckBox';
				checkBtn.name = 'checkBtn'+ iteration;
				checkBtn.id = 'checkBtn'+ iteration;
				checkBtn.value = "";
				cell0.appendChild(checkBtn);
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('Select');
				el1.name = 'languageId' + iteration;
				el1.id = 'languageId' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el1.options.add(objOption) 
				<% ArrayList al=null; 
					try {		
					Hashtable ht			=	util.getLanguageList();
					ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					Integer id = 0; String desc	=	"";
					for(int i=0;i<listOfIds.size();i++)	{
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString();%>
						var objOption1 = document.createElement('option');  
						objOption1.text="<%=desc%>"; 
						objOption1.value="<%=id%>";
						el1.options.add(objOption1) 
				 <% } 
				}catch(Exception ex){ex.printStackTrace();} %>	
				cell1.appendChild( el1); 
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
				el2.type = 'text';
				el2.name = 'fiscalMonth' + iteration;
				el2.id = 'fiscalMonth' + iteration;
				//el2.className	=	"input_field_text validate[required,custom[onlyLetters,minSize[1],maxSize[3]]]";
				cell2.appendChild(el2);		  
				 // create a new cell   --3		  
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
				el3.type = 'text';
				el3.name = 'fiscalDay' + iteration;
				el3.id = 'fiscalDay' + iteration;
				//el3.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]";
				cell3.appendChild(el3);
				// create a new cell   --4		  
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('input');
				el4.type = 'text';
				el4.name = 'period' + iteration;
				el4.id = 'period' + iteration;
				//el4.className	=	"input_field_text validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]";
				cell4.appendChild(el4);		 
				var cell5 = row.insertCell(5);
				var el5 = document.createElement('input');
				el5.type = 'text';
				el5.name = 'description' + iteration;
				el5.id = 'description' + iteration;			
				//el5.className	=	"input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]";
				cell5.appendChild(el5);		  
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('input');
				el6.type = 'text';
				el6.name = 'yearShift' + iteration;
				el6.id = 'yearShift' + iteration;
				//el6.className	=	"input_field_text validate[required,custom[integer],minSize[1],maxSize[2]]";				
				cell6.appendChild(el6);
				document.saveForm.tablelength.value	=	iteration;
			}

			function validation() {
				var mlastRow = document.getElementById('tblPosting').rows.length-1;	
				var flag = false;
				for(var i=1 ;i<=mlastRow;i++) {									
					if(document.getElementById("checkBtn"+i).checked == false) {										
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Posting Period', 
							message:  'Please Check Atleast One Check box', 
							timeout:   2000 
						});	
						return false;						
					}else{
						$('#checkBtn'+i).addClass("validate[optional]");
						$('#langid'+i).addClass("validate[required]");
						$('#fiscalMonth'+i).addClass("validate[required,custom[onlyLetters,minSize[1],maxSize[3]]]");
						$('#fiscalDay'+i).addClass("validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]");
						$('#period'+i).addClass("validate[required,custom[onlyNumbers],minSize[1],maxSize[2]]");
						$('#description'+i).addClass("validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]");
						$('#yearShift'+i).addClass("validate[required,custom[integer],minSize[1],maxSize[2]]");				
						return true;
					}					
				}				
			}

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls					   
			<% String msg	=	"";	
				if(request.getAttribute("status")	!=	null) {
					msg = (String)request.getAttribute("status");%>	
					jQuery.blockUI( { 
						theme:     true, 
						title:    'POSTING PERIOD', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
			<%  } %>
			});			
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Posting Periods</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="postingPeriodAction.do"  method="post" >	  
					<table width="100%" border="0">  		 				
					<% 	if(request.getAttribute("PostingFormBean")!=null) {
							bean =(PostingPeriodTbl)request.getAttribute("PostingFormBean");
						} 	%>			
						<tr>
							<td width="49%" align=right>Fiscal Year Variant <span class="mandatory">*</span> </td>
							<td colspan="8"><select name="fiscalYearVariantId" id="fiscalYearVariantId" class="input_field_medium validate[required]">
							<option value="" >Select</option>
							<% try {	  
								Hashtable ht		= 	util.getFiscalYearVarientList();
								ArrayList listOfIds =	(ArrayList)ht.get("Ids");
								Integer id	=	0;String desc	=	"";Integer varId = 0;
								for(int i=0;i<listOfIds.size();i++) {
									id 		= 	Integer.parseInt(listOfIds.get(i).toString());
									desc 	= 	ht.get(id).toString();
									if(bean.getMasterFyVariantTbl() != null) {
										varId =  bean.getMasterFyVariantTbl().getFyVariantId();
									}
									if(varId.equals(id)) { %>
										<option value="<%=id%>" selected > <%=desc%></option>
									<%}else { %> 
										<option value="<%=id%>" > <%=desc%></option>
									<%}
								} 
							}catch(Exception ex) {ex.printStackTrace();} %>
							</select>  </td>
						</tr>		
					</table>	 
					<table width="100%" id="tblPosting" border="0">	  
						<tr align="left">
							<td colspan="7"  align="left">
								<fieldset class="step">
									<legend>Calculation Rules</legend>
								</fieldset>
							</td>
						</tr>
						<tr class="hder">
							<td width="10%">Check</td>
							<td width="15%">Language</td>
							<td width="12%">Month</td>
							<td width="11%">Day</td>
							<td width="17%">Period</td>
							<td width="9%">Description</td>
							<td width="25%">Year Shift</td>
						</tr>
				<%		int j=1; 
						if(request.getAttribute("PostingFormBean")!=null) { %>		
						<tr>
							<td width="10%" align="left"><input type="checkbox" name="checkBtn<%=j%>" id="checkBtn<%=j%>" checked="checked" /></td>
							<td>
								<select name="languageId<%=j%>" id="languageId<%=j%>" class="input_field_mdropdown validate[required]">
									<option value="" >Select</option>
								  <%try{
										Hashtable ht		=  (Hashtable) application.getAttribute("languageList");	   
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";Integer lanId = 0;
										if(bean.getMasterLanguageTbl()  != null) {
											lanId = bean.getMasterLanguageTbl().getLanguageId(); 
										}
										if(listOfIds!=null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 		= 	Integer.parseInt(listOfIds.get(i).toString());
												desc	= 	ht.get(id).toString();
												if(lanId.equals(id)) { %>
													<option value="<%=id%>" selected> <%=desc%></option>
											<%  } else {   %>
													<option value="<%=id%>" > <%=desc%></option>				 
											<%  }
											}
										}
									}catch(Exception ex){ex.printStackTrace();} %>
								</select> 
							</td>
							<td><input type="text" class="input_field_medium" id="fiscalMonth<%=j%>" name="fiscalMonth<%=j%>"  value="<%=bean.getFiscalMonth()%>" /></td>
							<td><input type="text" class="input_field_medium" id="fiscalDay<%=j%>"name="fiscalDay<%=j%>"  value="<%=bean.getFiscalDay()%>" /></td>
							<td><input type="text" class="input_field_medium" id="period<%=j%>" name="period<%=j%>" value="<%=bean.getPeriod()%>" />
							<input type="hidden" id="id" name="id" value="<%=bean.getId()%>" /></td>
							<td><input type="text" class="input_field_medium" id="description<%=j%>" name="description<%=j%>" value="<%=bean.getDescription()%>" /></td>
							<td><input type="text" class="input_field_medium" id="yearShift<%=j%>" name="yearShift<%=j%>" value="<%=bean.getYearShift()%>" /></td>				
				<%		} else {%>
						</tr>
						<tr>
							<td width="10%" align="left"><input type="checkbox" name="checkBtn<%=j%>" id="checkBtn<%=j%>" value=""/></td>
							<td><select name="languageId<%=j%>" id="languageId<%=j%>" class="input_field_mdropdown validate[required]">
								<option value="" >Select</option>
				  <% 			try {
									Hashtable ht		=  (Hashtable) application.getAttribute("languageList");	   
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									Integer id=0; String desc="";					
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 		= 	Integer.parseInt(listOfIds.get(i).toString());
											desc	= 	ht.get(id).toString(); %>
											<option value="<%=id%>" > <%=desc%></option>				 
						<% 				}
									}					
								}catch(Exception ex){ex.printStackTrace();} %>
							</select> </td>
							<td><input type="text" class="input_field_text" id="fiscalMonth<%=j%>" name="fiscalMonth<%=j%>"  value="" /></td>
							<td><input type="text" class="input_field_text" id="fiscalDay<%=j%>" name="fiscalDay<%=j%>"  value="" /></td>
							<td><input type="text" class="input_field_text" id="period<%=j%>" name="period<%=j%>" value="" />			
							<td><input type="text" class="input_field_medium" id="description<%=j%>" name="description<%=j%>" value="" /></td>
							<td><input type="text" class="input_field_text" id="yearShift<%=j%>" name="yearShift<%=j%>" value="" /></td>				
							<td><input type="button" name="add" value="Add" onclick="addRowToTable();" /></td>				
				<%		}%>
						</tr>	
						<tr>
							<th class=tblFooters align=right colSpan=7>
								<table class="odd"  border="1" width="100%">
									<input type="hidden" name="tablelength" id="tablelength" value="1" /> 
								</table> 
								<% if(request.getAttribute("buttonText")!=null) {	
										if(request.getAttribute("buttonText").equals("update")) { %>
									<input name="update" type="submit" value="Update" id="update" onclick="set('update');return validation();"/>
								<%      }
								   }else {  %>   
									<input name="savepostingperiod" type="submit" id="savepostingperiod" value="Save" onclick="set('save');return validation();">
								<% }  %>
							<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' /></TH>
							<td>&nbsp;</td>
						</tr>	 
					</table>
				</form>
			</div>
		</div>
	</body>