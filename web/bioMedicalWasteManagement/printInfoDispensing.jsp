<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.BMWDispensingTbl"%>
<%@ page import="com.cgsl.neura.bioMedicalWasteManagement.RequestForCollectionDAO"%>
<%@ page import="javax.servlet.http.HttpServletRequest"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%RequestForCollectionDAO dao = new RequestForCollectionDAO();%>
<script>
<% Utility util = Utility.getInstance(); 
int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }%>
	window.onLoad = function() {
		var path ="<%=request.getContextPath()%>";
		//alert("27"+path);
	<%	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");	
	Integer dispenId=null;
	
            ArrayList<BMWDispensingTbl> Bean = null; 
           
	 if(request.getParameter("pickId")!=null && !request.getParameter("pickId").equals("")){
					 dispenId  =	Integer.parseInt(request.getParameter("pickId"));					 
					 Bean	=	dao.getList(dispenId,request);
				}				
				
	        if(request.getAttribute("pickIdlist")!=null){
				int qty=0;
				int weight=0;
				ArrayList itemList =(ArrayList)request.getAttribute("pickIdlist");
						if(itemList!=null && itemList.size()>0){
						Iterator it = itemList.iterator();
						int k = 0;
						
						while(it.hasNext()){
							BMWDispensingTbl be	=	(BMWDispensingTbl)it.next();	
							//qty
							if(be!=null && be.getQuantity()!=null){
							qty	=	qty+be.getQuantity();%>
								document.getElementById('Quantity<%=k%>').innerHTML = "<%=be.getQuantity()%>";
						<%	}
						//weight
						if(be!=null && be.getWeight()!=null){
						        weight	=	weight+be.getWeight();%>
								document.getElementById('weightinkgs<%=k%>').innerHTML = "<%=be.getWeight()%>";
						<%	}
						if(be!=null && be.getCollectedFrom()!=null){%>
								document.getElementById('collectedFrom').innerHTML  = "<%=be.getCollectedFrom()%>";
						<%	}
						if(be!=null && be.getCollectedBy()!=null){%>
								document.getElementById('collectedBy').innerHTML  = "<%=be.getCollectedBy()%>";
						<%	}
						if(be!=null && be.getDispenceDate()!=null){%>
								document.getElementById('collectDate').innerHTML  = "<%=sdf.format(be.getDispenceDate())%>";
						<%	}
						if(be!=null && be.getWasteSegregatedFlag()!=null && be.getWasteSegregatedFlag().toString().equals("0")){%>
								document.getElementById('wasteSegregated').innerHTML  = "Yes";
						<%	}else{ %>
							document.getElementById('wasteSegregated').innerHTML  = "No";
						<%}
						if(be!=null && be.getProperlyLabeledFlag()!=null && be.getProperlyLabeledFlag().toString().equals("0")){%>
								document.getElementById('bagsProperlyLabeled').innerHTML = "Yes";
						<%	}else{ %>
							document.getElementById('bagsProperlyLabeled').innerHTML = "No";
						<%}
						if(be!=null && be.getTiedProperlyFlag()!=null && be.getTiedProperlyFlag().toString().equals("0")){%>
								document.getElementById('tiedProperly').innerHTML = "Yes";
						<%	}else{ %>
							document.getElementById('tiedProperly').innerHTML= "No";
						<%}
						k++;
					}
		      }%>
			  document.getElementById('totalId').innerHTML = "<%=qty%>";
			  document.getElementById('totalWeightId').innerHTML ="<%=weight%>";
		
		<%	}else{%>
					if(window.opener.document.getElementById("Quantity0")!=null && window.opener.document.getElementById("Quantity0").value!=""){
				var qty0 = window.opener.document.getElementById("Quantity0").value;
					document.getElementById('Quantity0').innerHTML = qty0;
				}
			if(window.opener.document.getElementById("weightinkgs0")!=null && window.opener.document.getElementById("weightinkgs0").value!=""){
					var weight0 = window.opener.document.getElementById("weightinkgs0").value;
					document.getElementById('weightinkgs0').innerHTML = weight0;
				}
				if(window.opener.document.getElementById("Quantity1")!=null && window.opener.document.getElementById("Quantity1").value!=""){
					var qty1 = window.opener.document.getElementById("Quantity1").value;
					document.getElementById('Quantity1').innerHTML = qty1;
				}
			if(window.opener.document.getElementById("weightinkgs1")!=null && window.opener.document.getElementById("weightinkgs1").value!=""){
					var weight1 = window.opener.document.getElementById("weightinkgs1").value;
					document.getElementById('weightinkgs1').innerHTML = weight1;
				}
				if(window.opener.document.getElementById("Quantity2")!=null && window.opener.document.getElementById("Quantity2").value!=""){
					var qty2 = window.opener.document.getElementById("Quantity2").value;
					document.getElementById('Quantity2').innerHTML = qty2;
				}
			if(window.opener.document.getElementById("weightinkgs2")!=null && window.opener.document.getElementById("weightinkgs2").value!=""){
					var weight2 = window.opener.document.getElementById("weightinkgs2").value;
					document.getElementById('weightinkgs2').innerHTML = weight2;
				}
				if(window.opener.document.getElementById("Quantity3")!=null && window.opener.document.getElementById("Quantity3").value!=""){
					var qty3= window.opener.document.getElementById("Quantity3").value;
					document.getElementById('Quantity3').innerHTML = qty3;
				}
			if(window.opener.document.getElementById("weightinkgs3")!=null && window.opener.document.getElementById("weightinkgs3").value!=""){
					var weight3 = window.opener.document.getElementById("weightinkgs3").value;
					document.getElementById('weightinkgs3').innerHTML = weight3;
				}
				if(window.opener.document.getElementById("totalId")!=null && window.opener.document.getElementById("totalId").value!=""){
					var totQty= window.opener.document.getElementById("totalId").value;
					document.getElementById('totalId').innerHTML = totQty;
				}
				if(window.opener.document.getElementById("totalWeightId")!=null && window.opener.document.getElementById("totalWeightId").value!=""){
					var totWeight = window.opener.document.getElementById("totalWeightId").value;
					document.getElementById('totalWeightId').innerHTML = totWeight;
				}
				if(window.opener.document.getElementById("collectedFrom")!=null && window.opener.document.getElementById("collectedFrom").value!=""){
					var collectFrom = window.opener.document.getElementById("collectedFrom").value;
					document.getElementById('collectedFrom').innerHTML = collectFrom;
				}
				if(window.opener.document.getElementById("collectedBy")!=null && window.opener.document.getElementById("collectedBy").value!=""){
					var collectBy= window.opener.document.getElementById("collectedBy").value;
					document.getElementById('collectedBy').innerHTML = collectBy;
				}
				if(window.opener.document.getElementById("collectDate")!=null && window.opener.document.getElementById("collectDate").value!=""){
					var collecttDate= window.opener.document.getElementById("collectDate").value;
					document.getElementById('collectDate').innerHTML = collecttDate;
				}
				if(window.opener.document.getElementById("wasteSegregated").checked ){
					var segregate= window.opener.document.getElementById("wasteSegregated").value;
					document.getElementById('wasteSegregated').innerHTML = segregate;
				}else{
					var segregate= window.opener.document.getElementById("wasteSegregated1").value;
					document.getElementById('wasteSegregated').innerHTML = segregate;
				}
				if(window.opener.document.getElementById("bagsProperlyLabeled").checked ){
					var labled= window.opener.document.getElementById("bagsProperlyLabeled").value;
					document.getElementById('bagsProperlyLabeled').innerHTML = labled;
				}else{
					var labled= window.opener.document.getElementById("bagsProperlyLabeled1").value;
					document.getElementById('bagsProperlyLabeled').innerHTML = labled;
				}
				
				if(window.opener.document.getElementById("tiedProperly").checked ){
					var tiedProper= window.opener.document.getElementById("tiedProperly").value;
					document.getElementById('tiedProperly').innerHTML = tiedProper;
				}else{
					var tiedProper= window.opener.document.getElementById("tiedProperly1").value;
					document.getElementById('tiedProperly').innerHTML = tiedProper;
				}
				<%}%>
	
				//window.print();
			}
		</script>
	
    <body onload="onLoad()">
		<div id="content">        
            <div id="wrapper" >
				<div style="" id="titletxt">
				<table id="receiptWithlogoTbl"width="100%">
								<td width="80%"><div align="left" id="innerOpdDiv">
								<% if(selectedLoc==1001){%>
										<img src="../images/Print_logos/logoAndAddress.png" align="left" style="margin:5px  5px 0; width:100%;height: auto;" />
										<% }else if(selectedLoc==1004 || selectedLoc==1005){%>
										<img  align="left" src="../images/Print_logos/logoAndAddress.png" style="margin:5px  5px 0; width:100%;height: auto;">
										<%}%></div></td>
								</table>
				<h3>Dispensing Sheet</h3> 
				</div>
				
				<table width="90%">
				          <tr>
							<td colspan="2"> 
							 <div style="width:800px; ">
									<table id="bmwDispensingtbl" border="0" width="75%" >
									    <tbody>
										  <thead>
											   <th align="left" id="color" name="color">Color</th>
											  <th align="center" id="Quantity" name="Quantity">Quantity</th>
											  <th align="center" id="weightinkgs" name="weightinkgs">Weight in kgs</th>
                                          </thead>
                                            <tr>
												<th align="left">Red</th>
												<td align="center"><label id="Quantity0"></label></td>
												<td align="center"><label id="weightinkgs0"></label></td>
									          </tr>
											  <tr>
												<th align="left">Yellow</th>
												<td align="center"><label id="Quantity1"></label></td>
												<td align="center"><label id="weightinkgs1"></label></td>
									          </tr>
											  <tr>
												<th align="left">BLUE</th>
												<td align="center"><label id="Quantity2"></label></td>
												<td align="center"><label id="weightinkgs2"></label></td>
									          </tr>
											  <tr>
												<th align="left">White</th>
												<td align="center"><label id="Quantity3"></label></td>
												<td align="center"><label id="weightinkgs3"></label></td>
									          </tr>
										</tbody>
									</table>
								</div> 
							</td>
						</tr>
						<tr>
							<td colspan="4"> 
								<div style="width:600px; border:1px solid;">
									<table id="bmwDispensingtbl" border="0" width="60%" >
									   <tbody>
										<tr>
										  <th colspan="2" align="left">Total</th>
										   <td align="left" style="padding-left: 10.2em;"><label id="totalId"></label></td>
										  <td align="right" style="position: relative;left: 7em"><label id="totalWeightId"></label></td>
									    </tr>
										</tbody>
									</table>
								</div>
							</td>
						</tr>
						 <tr>
							<td align="left">Collected From</td>
							<td align="left" style="position: relative;left: -17em"><label id="collectedFrom"></label></td>
						</tr>
						 <tr>
							<td align="left">Collected By</td>
							<td align="left" style="position: relative;left: -17em"><label id="collectedBy"></label></td>
						</tr>
						 <tr>
							<td align="left">Date</td>
							<td align="left" style="position: relative;left: -17em"><label id="collectDate"></label></td>
						</tr>
						  <tr>
							<td align="left">Waste Segregated</td>
						  	<td align="left" style="position: relative;left: -17em"><label id="wasteSegregated"></label></td>
						  </tr>
						  <tr>
						  <td align="left">Bags Properly Labeled</td>
						  <td align="left" style="position: relative;left: -17em"><label id="bagsProperlyLabeled"></label></td>
						</tr>
						<tr>
							<td align="left">Sealed/Tied Properly</td>
							 <td align="left" style="position: relative;left: -17em"><label id="tiedProperly"></label></td>
						</tr>
						
					</table>
					<table>
					<tr>
							<td align="left" style="padding-top:50px;padding-left:500px">Authorized By</td>
							
						</tr>
					</table>
					
		
		</div>
	 </body>
	