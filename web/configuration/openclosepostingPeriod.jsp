<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.OpenClosePostingPeriodsTbl"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>	
<%@ page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance(); %>	
<jsp:useBean id="bean" class="com.cgsl.neura.bean.OpenClosePostingPeriodsTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				document.opencloseForm.dispatch.value=target;		
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function addRowToTable()  {		
				var tbl 		= 	document.getElementById('tblPeriod');
				var lastRow 	= 	tbl.rows.length-1;
				var iteration 	= 	lastRow; 
				var row 		= 	tbl.insertRow(lastRow); 
				var cell0 		= 	row.insertCell(0);
				var sno 		= 	iteration * 1;
				var textNode 	= 	document.createTextNode(sno);
				cell0.appendChild(textNode);  		
				var cell1 		= 	row.insertCell(1);
				var el1 		= 	document.createElement('SELECT');
				el1.name 		= 	'postingPeriodVariant' + iteration;
				el1.id 			= 	'postingPeriodVariant' + iteration;
				el1.className	=	"input_field_mdropdown validate[required]";
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el1.options.add(objOption) 
			<% ArrayList al		=	null; 
				try {		
					Hashtable ht		=	util.getPostingPeriodVarientList();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					Integer id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++) {
						id 		= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 	= 	ht.get(id).toString(); %>
						var objOption1 	= 	document.createElement('option');  
						objOption1.text	=	"<%=desc%>"; 
						objOption1.value=	"<%=id%>";
						el1.options.add(objOption1) 
				 <% } 
				}catch(Exception ex){ex.printStackTrace();} %>
				cell1.appendChild(el1); 
				// create a new cell  --2
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('SELECT');
				el2.name = 'accountType' + iteration;
				el2.id = 'accountType' + iteration;
				el2.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el2.options.add(objOption) 
				<% ArrayList a2=null;
				try {
					Hashtable ht=util.getAccountTypeList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					Integer id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++) {
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
						var objOption2 = document.createElement('option') ;  
						objOption2.text="<%=desc%>"; 
						objOption2.value="<%=id%>";
						el2.options.add(objOption2) 
				 <% } 
				}catch(Exception ex){ex.printStackTrace();} %>	
				cell2.appendChild( el2); 
				// create a new cell   --3  
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
				el3.type = 'text';
				el3.name = 'fromAccountNo' + iteration;
				el3.id = 'fromAccountNo' + iteration;
				el3.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[10]]]";
				el3.size = 11;
				cell3.appendChild(el3);
				// create a new cell   --4  
			   var cell4 = row.insertCell(4);
			   var el4 = document.createElement('input');
			   el4.type = 'text';
			   el4.name = 'toAccountNo' + iteration;
			   el4.id = 'toAccountNo' + iteration;
			   el4.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[10]]]";
			   el4.size = 11;
			   cell4.appendChild(el4);
				var cell5 = row.insertCell(5);
				var el5 = document.createElement('input');
				el5.type = 'text';
				el5.name = 'fromPeriod' + iteration;
				el5.id = 'fromPeriod' + iteration;
				el5.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]";
				el5.size = 11;
				cell5.appendChild(el5);
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('input');
				el6.type = 'text';
				el6.name = 'fromFiscalYear' + iteration;
				el6.id = 'fromFiscalYear' + iteration;
				el6.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[4],maxSize[4]]]";
				el6.size = 11;
				cell6.appendChild(el6);
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'toPeriod' + iteration;
				el7.id = 'toPeriod' + iteration;
				el7.size = 11;
				el7.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]";
				cell7.appendChild(el7);
				var cell8 = row.insertCell(8);
				var el8 = document.createElement('input');
				el8.type = 'text';
				el8.name = 'toFiscalYear' + iteration;
				el8.id = 'toFiscalYear' + iteration;
				el8.size = 11;
				el8.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[4],maxSize[4]]]";
				cell8.appendChild(el8);
				var cell9 = row.insertCell(9);
				var el9 = document.createElement('input');
				el9.type = 'text';
				el9.name = 'fromPeriod1' + iteration;
				el9.id = 'fromPeriod1' + iteration;
				el9.size = 11;
				el9.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]";
				cell9.appendChild(el9);
				var cell10 = row.insertCell(10);
				var el10 = document.createElement('input');
				el10.type = 'text';
				el10.name = 'fromFiscalYear1' + iteration;
				el10.id = 'fromFiscalYear1' + iteration;
				el10.size = 11;
				el10.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[4]]]";
				cell10.appendChild(el10);
				var cell11 = row.insertCell(11);
				var el11 = document.createElement('input');
				el11.type = 'text';
				el11.name = 'toPeriod1' + iteration;
				el11.id = 'toPeriod1' + iteration;
				el11.size = 11;
				el11.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]";
				cell11.appendChild(el11);
				var cell12 = row.insertCell(12);
				var el12 = document.createElement('input');
				el12.type = 'text';
				el12.name = 'toFiscalYear1' + iteration;
				el12.id = 'toFiscalYear1' + iteration;
				el12.size = 11;
				el12.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[4]]]";
				cell12.appendChild(el12);
				document.opencloseForm.tablelength.value=iteration;
			}
			
			function validation() {		
				var length=document.getElementById("tablelength").value;
				var size=0;
				if(length=="") {
					if(document.getElementById('postingPeriodVariant1').value=="" || document.getElementById('postingPeriodVariant').value=="Select"){
						alert("Please Select Posting Period Variant.");
						document.getElementById('postingPeriodVariant1').focus();
						return false;
					} if(document.getElementById('accountType1').value=="" || document.getElementById('accountType').value=="Select"){
						alert("Please Select Account Type.");
						document.getElementById('accountType1').focus();
						return false;
					} if(document.getElementById('fromAccountNo1').value==""){
						alert("Please enter From AccountNo.");
						document.getElementById('fromAccountNo1').focus();
						return false;
					} if(document.getElementById('toAccounttNo1').value==""){
						alert("Please enter To AccounttNo");
						document.getElementById('toAccounttNo1').focus();
						return false;
					} if(document.getElementById('fromPeriod1').value==""){
						alert("Please enter From Period.");
						document.getElementById('fromPeriod1').focus();
						return false;
					} if(document.getElementById('year1').value==""){
						alert("Please enter Year for From Period.");
						document.getElementById('year1').focus();
						return false;
					} if(document.getElementById('toPeriod1').value==""){
						alert("Please enter To Period.");
						document.getElementById('toPeriod1').focus();
						return false;
					} if(document.getElementById('year1').value==""){
						alert("Please enter Year for To Period.");
						document.getElementById('year1').focus();
						return false;
					}			
				}else{
					if(document.getElementById('postingPeriodVariant1').value=="" || document.getElementById('postingPeriodVariant1').value=="Select"){
						alert("Please Select Posting Period Variant.");
						document.getElementById('postingPeriodVariant1').focus();
						return false;
					} if(document.getElementById('accountType1').value=="" || document.getElementById('accountType1').value=="Select"){
						alert("Please Select Account Type.");
						document.getElementById('accountType1').focus();
						return false;
					} if(document.getElementById('fromAccountNo1').value==""){
						alert("Please enter From AccountNo.");
						document.getElementById('fromAccountNo1').focus();
						return false;
					} if(document.getElementById('toAccounttNo1').value==""){
						alert("Please enter To AccounttNo");
						document.getElementById('toAccounttNo1').focus();
						return false;
					} if(document.getElementById('fromPeriod1').value==""){
						alert("Please enter From Period.");
						document.getElementById('fromPeriod1').focus();
						return false;
					} if(document.getElementById('year1').value==""){
						alert("Please enter Year for From Period.");
						document.getElementById('year1').focus();
						return false;
					} if(document.getElementById('toPeriod1').value==""){
						alert("Please enter To Period.");
						document.getElementById('toPeriod1').focus();
						return false;
					} if(document.getElementById('year1').value==""){
						alert("Please enter Year for To Period.");
						document.getElementById('year1').focus();
						return false;
					}	
					size=document.getElementById("tablelength").value;
					alert("size"+size);
					for(var i=2;i<=size;i++){
						if(document.getElementById('postingPeriodVariant'+i).value=="" || document.getElementById('postingPeriodVariant'+i).value=="Select"){
							alert("Please Select Posting Period Variant.");
							document.getElementById('postingPeriodVariant'+i).focus();
							return false;
						}
						if(document.getElementById('accountType'+i).value=="" || document.getElementById('accountType'+i).value=="Select"){
							alert("Please Select Account Type.");
							document.getElementById('accountType'+i).focus();
							return false;
						} if(document.getElementById('fromAccountNo'+i).value==""){
							alert("Please enter From AccountNo.");
							document.getElementById('fromAccountNo'+i).focus();
							return false;
						} if(document.getElementById('toAccounttNo'+i).value==""){
							alert("Please enter To AccounttNo");
							document.getElementById('toAccounttNo'+i).focus();
							return false;
						} if(document.getElementById('fromPeriod'+i).value==""){
							alert("Please enter From Period.");
							document.getElementById('fromPeriod'+i).focus();
							return false;
						} if(document.getElementById('fromFiscalYear'+i).value==""){
							alert("Please enter Year for From Period.");
							document.getElementById('fromFiscalYear'+i).focus();
							return false;
						} if(document.getElementById('toPeriod'+i).value==""){
							alert("Please enter To Period.");
							document.getElementById('toPeriod'+i).focus();
							return false;
						} if(document.getElementById('year1'+i).value==""){
							alert("Please enter Year for To Period.");
							document.getElementById('year1'+i).focus();
							return false;
						}	
					}
				}
				return true;
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#opencloseForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<% 	String msg	=	"";	
				if(request.getAttribute("status")	!=	null) {
					msg = (String)request.getAttribute("status");%>	
					jQuery.blockUI( { 
						theme:     true, 
						title:    'OPEN CLOSE POSTING PERIOD', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
			<%  } %>
			});	
			
			function viewHistory(val){
				var value=document.getElementById('openClosePostingPeriodsId'+val).value;
				window.open('changeHistory.jsp?name=Open Close Posting Period Id&id='+value+'&tableName=open_close_posting_periods_tbl','127','width=500,height=300')
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Open and Close Posting Period </h3>    
				</div>
				<form name="opencloseForm" id="opencloseForm" action="openclosepostingPeriodAction.do"  method=post>
		<%			if(request.getAttribute("FormBean")!=null) {
						bean =(OpenClosePostingPeriodsTbl)request.getAttribute("FormBean");
					}	%>    
					<table width="100%" border="0" id="tblPeriod">  
						<tr class="hder">
							<td width="4%" align="center">Sno.</td>
							<td width="10%" align="center">Posting Period Variant</td>
							<td width="7%" align="center">Account Type</td>
							<td width="7%" align="center" >From A/C No </td>
							<td width="7%" align="center"><p> To A/C No</td>
							<td width="7%" align="center">From Period</td>
							<td width="7%" align="center">Year </td>
							<td width="7%" align="center">To Period </td>
							<td width="7%" align="center">Year </td>
							<td width="7%" align="center">From Period </td>
							<td width="7%" align="center">Year </td>
							<td width="7%" align="center">To Period </td>
							<td width="9%" align="center">Year </td>
							<td width="9%" align="center">History </td>
							<td colspan="2"></td>
						</tr>	
	     <%				int j = 1;
						if(bean.getMasterPostingPeriodVariantTbl() != null) {%>		
						<tr>
							<td align="center">1</td>
							<td align="center"> <select name="postingPeriodVariant<%=j%>" id="postingPeriodVariant<%=j%>" class="input_field_mdropdown validate[required]">
								<option value="" >Select</option>
			  <%				try{
									Hashtable ht		=	util.getPostingPeriodVarientList();	   
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer id=0; String desc="";
									Integer posting		= 0;
									if(bean.getMasterPostingPeriodVariantTbl() != null) {
										 posting		=	bean.getMasterPostingPeriodVariantTbl().getPostingPeriodVariantId(); 
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc= ht.get(id).toString();
											if(posting.equals(id)) { %>
												<option value="<%=id%>" selected> <%=desc%></option>
				  		 <%					} else {  %>
												<option value="<%=id%>" > <%=desc%></option>				 
				         <% 				}
										}
									}
								}catch(Exception ex){ex.printStackTrace();}   %>
							</select></td>
							<td align="center"> <select name="accountType<%=j%>" id="accountType<%=j%>" class="input_field_mdropdown validate[required]">
								<option value="" >Select</option>
			 <%				 	try {
									Hashtable ht=util.getAccountTypeList();	   
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									Integer id=0; String desc="";Integer accId = 0;
									if(bean.getMasterAccountTypeTbl() != null) {
										accId =  bean.getMasterAccountTypeTbl().getAccountTypeId(); 
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc= ht.get(id).toString();
											if(accId.equals(id)) {	%>
												<option value="<%=id%>" selected> <%=desc%></option>
			   			<%					} else {  %>
												<option value="<%=id%>" > <%=desc%></option>				 
			            <%					}
										}
									}
								} catch(Exception ex){ex.printStackTrace();}  %>
							</select>	 </td>
								<td><input type="text" class="input_field_text validate[required,custom[onlyNumbers]]" id="fromAccountNo<%=j%>"  size="11" name="fromAccountNo<%=j%>"  value="<%=bean.getFromAccountNo()%>" /></td>
								<td><input type="text" class="input_field_text validate[required,custom[onlyNumbers]]" id="toAccountNo<%=j%>"  size="11" name="toAccountNo<%=j%>" value="<%=bean.getToAccountNo()%>" /></td>
								<input type="hidden" id="openClosePostingPeriodsId<%=j%>" size="11" name="openClosePostingPeriodsId<%=j%>" value="<%=bean.getOpenClosePostingPeriodsId()%>" />
								<td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]" id="fromPeriod<%=j%>"  size="11" name="fromPeriod<%=j%>" value="<%=bean.getFromPeriod()%>" /></td>
								<td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[4],maxSize[4]]]" id="fromFiscalYear<%=j%>" size="11" name="fromFiscalYear<%=j%>" value="<%=bean.getFromFiscalYear()%>" /></td>
								<td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]" id="toPeriod<%=j%>" size="11" name="toPeriod<%=j%>" value="<%=bean.getToPeriod()%>" /></td>
								<td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[4],maxSize[4]]]" id="toFiscalYear<%=j%>" size="11" name="toFiscalYear<%=j%>" value="<%=bean.getToFiscalYear()%>" /></td>
								<td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]" id="fromPeriod1<%=j%>" size="11" name="fromPeriod1<%=j%>" value="<%=bean.getFromPeriod1()%>" /></td>
								<td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,maxSize[4]]]" id="fromFiscalYear1<%=j%>" size="11" name="fromFiscalYear1<%=j%>" value="<%=bean.getFromFiscalYear1()%>" /></td>
								<td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]" id="toPeriod1<%=j%>" size="11" name="toPeriod1<%=j%>" value="<%=bean.getToPeriod1()%>" /> </td>
								<td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,maxSize[4]]]" id="toFiscalYear1<%=j%>" size="11" name="toFiscalYear1<%=j%>" value="<%=bean.getToFiscalYear1()%>" /> </td>
								<td><input type="button" onClick="viewHistory('<%=j%>')" /></td>
						</tr>
		  <%			}else { %>
							<tr class=odd>
								<td height="26" align="center">1</td>
								<td align="center"> <select name="postingPeriodVariant<%=j%>" id="postingPeriodVariant<%=j%>" class="input_field_mdropdown validate[required]">
									<option value="" >Select</option>
			  <%					try{
										Hashtable ht		=	util.getPostingPeriodVarientList();	   
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";
										Integer posting		= 0;
										if(bean.getMasterPostingPeriodVariantTbl() != null) {
											 posting		=	bean.getMasterPostingPeriodVariantTbl().getPostingPeriodVariantId(); 
										}
										if(listOfIds!=null) {
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc= ht.get(id).toString();
												if(posting.equals(id)) { %>
												 <option value="<%=id%>" selected> <%=desc%></option>
											 <%	} else {  %>
												<option value="<%=id%>" > <%=desc%></option>				 
											 <% }
											}
										 }
									  }catch(Exception ex){ex.printStackTrace();}   %>
								</select></td>
								<td align="center"> <select name="accountType<%=j%>" id="accountType<%=j%>" class="input_field_mdropdown validate[required]">
									<option value="" >Select</option>
									  <% try {
										  Hashtable ht=util.getAccountTypeList();	   
										  ArrayList listOfIds =(ArrayList)ht.get("Ids");
										  Integer id=0; String desc="";Integer accId = 0;
										  if(bean.getMasterAccountTypeTbl() != null) {
											  accId =  bean.getMasterAccountTypeTbl().getAccountTypeId(); 
										  }
											if(listOfIds!=null) {
											  for(int i=0;i<listOfIds.size();i++) {
												 id = Integer.parseInt(listOfIds.get(i).toString());
												 desc= ht.get(id).toString();
												 if(accId.equals(id)) {	%>
													 <option value="<%=id%>" selected> <%=desc%></option>
												<%} else {  %>
												<option value="<%=id%>" > <%=desc%></option>				 
												<%}
											  }
										   }
										 } catch(Exception ex){ex.printStackTrace();}  %>
								  </select>	 </td>
								   <td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[10]]]" id="fromAccountNo<%=j%>"  size="11" name="fromAccountNo<%=j%>"  value="" /></td>
								   <td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[10]]]" id="toAccountNo<%=j%>"  size="11" name="toAccountNo<%=j%>" value="" /></td>
								   <td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]" id="fromPeriod<%=j%>"  size="11" name="fromPeriod<%=j%>" value="" /></td>
								   <td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[4],maxSize[4]]]" id="fromFiscalYear<%=j%>" size="11" name="fromFiscalYear<%=j%>" value="" /></td>
								   <td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]" id="toPeriod<%=j%>" size="11" name="toPeriod<%=j%>" value="" /></td>
								   <td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[4],maxSize[4]]]" id="toFiscalYear<%=j%>" size="11" name="toFiscalYear<%=j%>" value="" /></td>
								   <td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]" id="fromPeriod1<%=j%>" size="11" name="fromPeriod1<%=j%>" value="" /></td>
								   <td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[4]]]" id="fromFiscalYear1<%=j%>" size="11" name="fromFiscalYear1<%=j%>" value="" /></td>
								   <td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[2]]]" id="toPeriod1<%=j%>" size="11" name="toPeriod1<%=j%>" value="" /> </td>
								   <td><input type="text" class="input_field_text validate[required,custom[onlyNumbers,minSize[1],maxSize[4]]]" id="toFiscalYear1<%=j%>" size="11" name="toFiscalYear1<%=j%>" value="" /> </td>
								   <td><input type="button" name="add" value="Add" onclick="addRowToTable(); "/></td>
							<%	} %>
							<tr>
							  <TH class=tblFooters align=right colSpan=15>
									<table width="100%">
										<input type="hidden" name="tablelength" id="tablelength" value="<%=j%>" /> 
									</table> 
							<%		if(request.getAttribute("buttonText")!=null){	
										if(request.getAttribute("buttonText").equals("update")){	   %>
											<input name="update" type="submit" value="Update" id="update" onclick="set('updateOpenclosepostingperiod');"/>
							<%			}
									} else{ %>
										<INPUT name="saveopenclosepostingperiod" type=submit id="saveopenclosepostingperiod" value="Save" onclick="set('saveOpenclosepostingperiod');">
							<% 		}  %>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#opencloseForm').validationEngine('hideAll');"/>
									<input type="hidden" name="dispatch" id="dispatch"/>
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								</TH>
								<td width="1%"></td>
							</tr>
					</TABLE>
				</form>   
			</div>
		</div>
	</body>