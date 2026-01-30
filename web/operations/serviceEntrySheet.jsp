<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.ServiceEntrySheetVO"%>
<%@page import="com.cgsl.neura.bean.ServiceSearchVO"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="org.hibernate.*"%>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<title>Service Entry Sheet</title>
		<script language="javaScript" type="text/javascript" src="js/calendar.js"></script>
		<script language="JavaScript" type="text/javascript" SRC="js/timepicker.js"></script>
		<script>

			function GetPONoFromChild(id) {
				document.getElementById('po_id').value=id;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			
			function GetValueFromChildSES(id) {
				document.getElementById('entrysheetno').value=id;
			}
		
			function set(target){
				if(document.serviceentryForm.entrysheetno.value==''||document.serviceentryForm.entrysheetno.value=='0') {
					document.serviceentryForm.dispatch.value=target;
				} else {
				    document.serviceentryForm.dispatch.value='fetchSheetService';
				}
			}
			
			function setSave(target) {
				document.serviceentryForm.dispatch.value=target;
			}
			
			$(document).ready(function (){
				$('#serviceentryForm').validationEngine();
				loadValues();
			});
			
			function loadValues(){
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Service Entry Sheet', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	} 
				    if(request.getAttribute("poId")!=null) { %>
						$('#po_id').val('<%=request.getAttribute("poId")%>');
					<%}
					if(request.getAttribute("entryNo")!=null) { %>
						$('#entrysheetno').val('<%=request.getAttribute("entryNo")%>');
					<%}%>
			}
			function viewHistory(){
				var value=document.getElementById('entrysheetno').value;
				targetWin = window.open('changeHistory.jsp?name=Service Entry Sheet No&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<form name="serviceentryForm"  id="serviceentryForm" action="serviceentry.do" method="post">
					<%
					String pono="";
					String sheetno="";
					boolean app=false;
					ArrayList al11=new ArrayList();
					if(request.getAttribute("ServiceSheetSearchForm")!=null){
						ServiceEntrySheetVO serviceVO=(ServiceEntrySheetVO)request.getAttribute("ServiceSheetSearchForm");
						pono=serviceVO.getPo_id() ;
						sheetno=serviceVO.getEntrysheetno();
						app=serviceVO.isApproval();
					}
					if(request.getAttribute("ServiceSearchForm")!=null){
						ServiceEntrySheetVO serviceVO=(ServiceEntrySheetVO)request.getAttribute("ServiceSearchForm");
						pono=serviceVO.getPo_id() ;
						System.out.println("servicesearch");
					}	%>
					<div style=" border:solid;border-width:thin;border-color:#99B8CA">
						<table width=100%>
							<tr align="left">
								<TD colspan="2" align="left"><fieldset class="step"><legend>Service Entry Sheet</legend></fieldset></TD>
								<input type="hidden" name="dispatch" id="dispatch" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</tr> 
							<tbody>
								<tr>
									<td width="258" align="right">Entry Sheet Number</td>
									<td width="229"><input name="entrysheetno" type="text"  id="entrysheetno"  value="<%=sheetno%>" /> &nbsp;&nbsp;<input type='button'  value="..."  onclick="window.open('serviceEntrySheetSearch.jsp','123','width=850,height=650')" /></td>
									<td width="76" align="right">PO#</td>
									<td width="253"><input name="po_id" id="po_id" type="text"  value="<%=pono%>" /> &nbsp;&nbsp;<input type='button'  value="..."  onclick="window.open('purchaseOrderSearch.jsp','123','width=850,height=650')" /></td>
								</tr>
								<tr>
									<th class="tblFooters" align="right"  colSpan="4"> 
										<input name="save" type="submit" value="Search" onclick="set('fetchService');"/> &nbsp;&nbsp;&nbsp;&nbsp;
									</th>
								</tr>
							</tbody>
						</table>
					</div>
					<br/>
					<%System.out.println("servicesearch new");%>
					<div style=" border:solid;border-width:thin;border-color:#99B8CA">
					<%  try {
							HttpSession session2=request.getSession(false);
							if(session2.getAttribute("servicefetchedlist")!=null) {
							  al11=(ArrayList)session2.getAttribute("servicefetchedlist"); 	  %>
					 <table width="100%" >
						<tr>
							<th width="40" height="25">Sr.No</th>
							<th width="121" align="center" height="25">Material</th>
							<th width="100" align="center">Short text</th>
							<th width="81" align="center">Quantity</th>
							<th width="117" align="center">Unit Of measure</th>
							<th width="107" align="center">Gross Price</th>
							<th width="88" align="center">Currency</th>
						   <!-- <th width="90" align="center">GL account</th>-->
							<th width="103" align="center">Cost center</th>
						</tr>
					  <tbody> 
							<%	if(al11.size()>0 && al11!=null){
									int i=1;
									Iterator it = al11.iterator();
										while(it.hasNext()){
										  ServiceSearchVO viVO1=(ServiceSearchVO)it.next(); 	%>
										<tr>
											<td align="center"><%=i%></td>
											<td align="center" name='materialid' id='materialid'><%=viVO1.getMaterialid()%></td>
											<td align="center" name='matdesc' id='matdesc'><%=viVO1.getMatdesc()%></td>
											<td align="center" ><input type='text' maxlength=6 size=5 name='quantity<%=i%>' id='quantity<%=i%>' value='<%=viVO1.getQuantity()%>'/></td>
											<td align="center" name='uomdesc' id='uomdesc'><%=viVO1.getUomdesc()%></td>
											<td align="center" name='grossprice' id='grossprice'><%=viVO1.getGrossprice()%></td>
											<td align="center">INR</td>
											<td>
											   <select name='costcenterId<%=i%>' id='costcenterId<%=i%>'>
												<%  i++;
													ArrayList al1=new ArrayList();
													HttpSession session11=request.getSession(false);
													if(session11.getAttribute("costcenterlist")!=null){
														al1 =(ArrayList)session11.getAttribute("costcenterlist");
													}
													if(al1.size()>0 && al1!=null){
														Iterator it2 = al1.iterator();
														while(it2.hasNext()){
															ServiceEntrySheetVO viVO11=(ServiceEntrySheetVO)it2.next(); %> 
															<option value="<%=viVO11.getCostcenterId()%>" ><%=viVO11.getCostcenterDesc()%></option>
													<%  }
													}  %>
												</select>
											</td>
										</tr>
							  <%	    }	%>
										<tr>
											<th class="tblFooters" align="right"  colSpan="9"> 
												<input  type="submit" id="reset"   name="reset" value="Reset"  onclick="setSave('reset');"/> &nbsp;&nbsp;
												<input  type="submit"  name="save" id="save"value="Save" onclick="setSave('saveService');"/>&nbsp;&nbsp;
											</th>
										</tr>
							<%	}
							}
						} catch(Exception e){e.printStackTrace();}	 %>
						
						
				 <% try{
					  HttpSession session2=request.getSession(false);
					  //ArrayList al11=new ArrayList();
						if(session2.getAttribute("servicesheetfetchedlist")!=null) {
							al11=(ArrayList)session2.getAttribute("servicesheetfetchedlist");    %>    
					<%     if(request.isUserInRole("ServiceEntrySheetUser")){	%>
								&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Approve:&nbsp;<input type='checkbox' name='approval' id='approval' <% if(app) out.println("checked");%>/>
						<%  } %>	  
					<table width="100%" >
						<tr>
							<th width="40" height="25">Sr.No</th>
							<th width="121" align="center" height="25">Material</th>
							<th width="100" align="center">Short text</th>
							<th width="81" align="center">Quantity</th>
							<th width="117" align="center">Unit Of measure</th>
							<th width="107" align="center">Gross Price</th>
							<th width="88" align="center">Currency</th>
						   <!-- <th width="90" align="center">GL account</th>-->
							<th width="103" align="center">Cost center</th>
						</tr>
						<tbody>   
						  <%if(al11.size()>0 && al11!=null){
								int i=1;
								Iterator it = al11.iterator();
								while(it.hasNext()){
									ServiceEntrySheetVO viVO2=(ServiceEntrySheetVO)it.next(); %>
								<tr>
									<td align="center"><%=i%></td>
									<td align="center" name='materialid' id='materialid'><%=viVO2.getMaterialid()%></td>
									<td align="center" name='matdesc' id='matdesc'><%=viVO2.getMatdesc()%></td>
									<td align="center" ><input type='text' maxlength=6 size=5 name='quantity<%=i%>' id='quantity<%=i%>' value='<%=viVO2.getQuantity()%>'/></td>
									<td align="center" name='uomdesc' id='uomdesc'><%=viVO2.getUomdesc()%></td>
									<td align="center" name='grossprice' id='grossprice'><%=viVO2.getGrossprice()%></td>
									<td align="center">INR</td>
									<td>
									   <select name='costcenterId<%=i%>' id='costcenterId<%=i%>'>
									   <%   i++;
									   ArrayList al1=new ArrayList();
									   HttpSession session11=request.getSession(false);
									   if(session11.getAttribute("costcenterlist")!=null){
									   al1 =(ArrayList)session11.getAttribute("costcenterlist");}
										if(al1.size()>0 && al1!=null){
												Iterator it2 = al1.iterator();
												while(it2.hasNext()){
													ServiceEntrySheetVO viVO112=(ServiceEntrySheetVO)it2.next(); %> 
													<option value="<%=viVO112.getCostcenterId()%>" <%if(viVO112.getCostcenterId().equals(viVO2.getCostcenterId()))out.println("selected");%> ><%=viVO112.getCostcenterDesc()%></option>
									<%          }
										}	%>
										</select>
									</td>
								</tr>
						  <%    }	%>
						<%      if(al11.size()==0 && al11!=null){	%>
								<tr>
									<td colspan="9" align="center">No Results Found</td>
								</tr>
							<%	}  %>
								<tr>
									<th class="tblFooters" align="right" colSpan="9"> 
										<input name="reset" type="submit" value="Reset" onclick="setSave('reset');"/> &nbsp;&nbsp;
										<input name="save" type="submit" value="Update" onclick="setSave('updateService');"/>&nbsp;&nbsp;<input type="button" value="View History" onClick="viewHistory()" >
									</th>
								</tr>
						<%	}
						}
					} catch(Exception e){e.printStackTrace();}%>
						</tbody>
					</table>
					</div>
				</form>
			</div>            
        </div>
	</body>
</html>
