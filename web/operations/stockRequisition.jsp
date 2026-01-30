<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.StockReservationItemTbl"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<% Utility util = Utility.getInstance(); %>
<%@page import="com.cgsl.neura.bean.StockReservationHeaderTbl"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.StockReservationHeaderTbl"  scope="page" />
<!DOCTYPE html>
<html>
	<head>
		<script src="js/aw.js" type="text/javascript"></script>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Stock - Requisition ::..</title>
		<script>
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>
			function set(target){	   
				document.requisition.dispatch.value=target;  
			}
			
			function GetValueFromChild(pId,epId,id){
				document.getElementById('patientId').value=pId;
				document.getElementById('episodeId').value=id;
				document.getElementById('patientId').focus(); 
			}
			
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}

			function checkrow(value){
				document.getElementById("stockId").value = value;
			}
			
			function checkstock(){
				if(document.getElementById('stockId').value=="") {
					alert("check the value");
					return false;
				}	
				return true;
			}
			
			function resetValidation(){
				$('#requisition')[0].submit();
			}
			
			function loadValues() {
			 <% if(request.getAttribute("stock")!=null){
					bean =(StockReservationHeaderTbl)request.getAttribute("stock");
					if(bean.getPatientDetailsTbl()!=null && !bean.getPatientDetailsTbl().equals("")){	%>
						document.getElementById("patientId").value			=	 '<%=bean.getPatientDetailsTbl().getPatientId()%>';	
			<%		}
					if(bean.getEpisodeDetailsTbl()!=null && !bean.getEpisodeDetailsTbl().equals("")){	%>
						document.getElementById("episodeId").value			=	 '<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';	
			<%		}
					if(bean.getMasterMaterialGroupSpTbl()!=null && !bean.getMasterMaterialGroupSpTbl().equals("")){	%>
					document.getElementById("materialGroupId").value			=	 '<%=bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId() %>';	
			<%		}
				} 	 %>
			} 

			
			$(document).ready(function(){
				$('#requisition').validationEngine();
				loadValues();
			<%	if(request.getAttribute("status")!=null){
					String msg=(String)request.getAttribute("status");%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Stock Requisition', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
			<%	}%>	
			});
			 
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Stock Requisition</h3>    
				</div>
				<form name="requisition" id="requisition" action="stockReq.do" method="post">
				 
					<table width="100%">
						<tbody>
							<tr>
								<td align="right" width=10%>Patient Id <span class="mandatory">*</span></td>
								<td width=20% colspan="3">
									<input name="patientId" type="text" id="patientId" class="input_field_medium validate[required]" readOnly />
									<a href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); ">
											<img border="0" src="images/icon_sfs.gif" class="icon">
									</a>
								</td>
							</tr>
							<tr>
								<td align="right" width=10%>Episode Id <span class="mandatory">*</span> </td>
								<td width=20% colspan="3">
									<input name="episodeId" type="text" id="episodeId" class="input_field_medium validate[required]" readOnly />
								</td>
							</tr>	
							<tr>
								<td align="right" width=10%>Material Group <span class="mandatory">*</span></td>
								<td>
										<select id="materialGroupId" name="materialGroupId" class="input_field_mdropdown validate[required]" >
											<option value="">select...</option>
							<% 				try {
												Hashtable ht		=	util.getMasterServiceMaterialGroupListStock();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												Integer id			=	0; 
												String desc			=	"";
												long mgId			=	0;
												if(bean.getMasterMaterialGroupSpTbl() != null) {
													mgId			=	bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId(); 
												}
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();
														if(id == mgId) {    %>
															<option value="<%=id%>" selected><%=desc%></option>
							<%							} else {   			%>
															<option value="<%=id%>"><%=desc%></option>
							<%					  		}
													}
												}
											} catch(Exception ex) {
												ex.printStackTrace();
											}  %>
										</select>
									</td>
							</tr>
							<tr>
								<td align="right" colSpan=5>
									<input type="reset" name="reset" id="reset" value="Reset"/>
									<input name="search"  id="search" type="submit" value="Search" onClick="set('searchReservation');"/>	
									<input type="hidden" name="dispatch" id="dispatch"/>
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />									
								</td>
							</tr>
						</tbody>
					</table>
					<table width="100%">
						<thead>
							<tr>
								<td colspan="6">										
									<fieldset class="step">
										<legend>Consumable Availability</legend>
									</fieldset>
								</td>
							</tr>
						</thead>
						<thead>
							<tr class="hder">
								<TH width="10%" id="th1">Check No.</TH>    
								<TH width="14%" id="th2">Serial No.</TH>    
								<TH width="14%" id="th3">Service Id</TH>
								<TH width="14%" id="th4">Description</TH>
								<TH width="14%" id="th5">Order Quantity</TH>
								<TH width="14%" id="th6">Available Quantity</TH>	
							</tr>
						</thead>	
						<%HttpSession ses=request.getSession(true);%>
						<%
						int k=1;		
						ArrayList reserveList=new ArrayList();	  	 
						if(request.getAttribute("listStock")!=null){
							reserveList =(ArrayList)request.getAttribute("listStock");
							ses.setAttribute("listStock",reserveList);
							reserveList =(ArrayList)ses.getAttribute("listStock");
						}
						if(reserveList.size()>0 && reserveList!=null){
							Iterator it1 = reserveList.iterator();
							while(it1.hasNext()){
								StockReservationItemTbl stockVO = (StockReservationItemTbl)it1.next();	%>
							<tr>
								<td align="middle"><input type="checkbox"  id="checkStock<%=k%>"  name="checkStock" class="input_field_medium validate[required]" value="<%=stockVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>,<%=stockVO.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>,<%=stockVO.getOrderedQuantity()%>,<%=stockVO.getAvailableQuantity()%>" onclick="checkrow('<%=stockVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>');" /></td>   
								<td width="10"><%=k%></td>
								<td><%=stockVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%></td>
								<td><%=stockVO.getMsMatServiceHeaderSpTbl().getMaterialDesc()%></td>
								<td><%=stockVO.getOrderedQuantity()%></td>
								<td><%=stockVO.getAvailableQuantity()%>
								<input type="hidden" id="stockId" name="stockId"/>
								</td>	
							</tr>	
								<%k=++k;  
							}
						}%>
						<thead> <tr> </tr> </thead>	
					</table>
					<table width=100%>	
						<tr><TH class="tblFooters" align="right" colSpan="7"><input name="addStock" id="addStock" type="submit" value="Add" onClick="set('addReservation');"/> </td></tr>
						
					</table>
					<table width="100%" border="0">
						<thead>
							<tr>
								<td colspan="7">										
									<fieldset class="step">
										<legend>Requisition</legend>
									</fieldset>
								</td>
							</tr>
						</thead>
						<thead>
							<tr class="hder">
								<TH width="3%" id="th1"></TH>
								<TH width="10%" id="th1">Serial No.</TH>    
								<TH width="14%" id="th2">Service Id</TH>
								<TH width="14%" id="th3">Description</TH>
								<TH width="14%" id="th4">Order Quantity</TH>
								<TH width="14%" id="th5">Available Quantity</TH>   
								<TH width="14%" id="th6">Requested Quantity</TH>    
							</tr>
						</thead>
						<%	int n=1;
							ArrayList list=new ArrayList();
							if(request.getAttribute("list")!=null){
								list =(ArrayList)request.getAttribute("list");		 		
							}
							if(list.size()>0 && list!=null){
								Iterator it2 = list.iterator();
								while(it2.hasNext()){
								StockReservationItemTbl stockVO = (StockReservationItemTbl)it2.next(); 
									   String service="serviceID"+n;
									   String desc="description"+n;
									   String availableQuan="availableQuantity"+n;
									   String orderQuan="orderQuantity"+n;
									   String requeQuan="requestedQuantity"+n;	  %>
							<tr>
								<td width="10"></td>   
								<td><%=n%></td>
								<td><%=stockVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%></td>
								<td><%=stockVO.getMsMatServiceHeaderSpTbl().getMaterialDesc()%></td>
								<td><%=stockVO.getOrderedQuantity()%></td>
								<td><%=stockVO.getAvailableQuantity()%></td>
								<td>
									<input type="text" id="requestQuantity<%=n%>" name="requestQuantity<%=n%>" size="10" value=""/>
									<input type="hidden" id="<%=service%>" name="<%=service%>" size="10" value="<%=stockVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>"/>
									<input type="hidden" id="<%=desc%>" name="<%=desc%>" size="10" value="<%=stockVO.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>"/>
									<input type="hidden" id="<%=availableQuan%>" name="<%=availableQuan%>" size="10" value="<%=stockVO.getAvailableQuantity()%>"/>
									<input type="hidden" id="<%=orderQuan%>" name="<%=orderQuan%>" size="10" value="<%=stockVO.getOrderedQuantity()%>"/>
									<input type="hidden" id="lineNo" name="lineNo" size="10"/>
								</td> 				
							</tr>	
						<%		n=n+1;  
								}
							}%>
						<thead> <tr> </tr> </thead>
					</table>
						<input type="hidden" name="tablelength" value="<%=n%>"/>
					<table width="100%" border="0">
						<tr>
							<TH class="tblFooters" align="right"  colSpan="7">
								<input name="resetStock" id="resetStock" type="submit" value="Reset" onClick="set('reset'); return resetValidation();"/>
								<input name="saveStock" id="saveStock" type="submit" value="Save" onClick="set('saveReservation');"/>
							</TH>
						</tr>
					</table> 
				</form>
			</div>
		</div>	
	</body>
</html>

