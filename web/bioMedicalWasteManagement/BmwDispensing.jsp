<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%  Utility util = Utility.getInstance(); 
	
    String orderName		=	"";
    
    HttpSession userses		=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
	if(user != null) {
		orderName 				=	user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName();
	}
	
 	// HttpSession userSession	=	request.getSession(false);
   // if(userSession.getAttribute("LoginUser") != null) {
		//orderName			=	userSession.getAttribute("LoginUser").toString()};
     %>
<head>
	<style>
		.formErrorArrow{
			float:left !important;
		}
		</style>
     <script>
        <%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	  %>
	  $(function() {
				$('#collectfromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				
			});
	  function set(target) {
			document.saveForm.dispatch.value	=	target;	
		}
		function addTotal(){
			$('#Quantity0').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]"); 
				$('#weightinkgs0').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				var  totalqty=0;
				var first =0;
				var sec = 0;
				var third =0;
				var four =0
				if(document.getElementById("Quantity0").value!=null && document.getElementById("Quantity0").value!="" ){
					first= document.getElementById("Quantity0").value;
				}
				if(document.getElementById("Quantity1").value!=null && document.getElementById("Quantity1").value!="" ){
					sec= document.getElementById("Quantity1").value;
				}
				if(document.getElementById("Quantity2").value!=null && document.getElementById("Quantity2").value!="" ){
					third= document.getElementById("Quantity2").value;
				}
				if(document.getElementById("Quantity3").value!=null && document.getElementById("Quantity3").value!="" ){
					four= document.getElementById("Quantity3").value;
				}
				totalQty = parseInt(first)+parseInt(sec)+parseInt(third)+parseInt(four);
				document.getElementById("totalId").value=totalQty;
			 }
			 function addWeightTotal(){
				var  totalWeight=0;
				var five =0;
				var six= 0;
				var seven =0;
				var eight=0
				if(document.getElementById("weightinkgs0").value!=null && document.getElementById("weightinkgs0").value!="" ){
					five= document.getElementById("weightinkgs0").value;
				}
				if(document.getElementById("weightinkgs1").value!=null && document.getElementById("weightinkgs1").value!="" ){
					six= document.getElementById("weightinkgs1").value;
				}
				if(document.getElementById("weightinkgs2").value!=null && document.getElementById("weightinkgs2").value!="" ){
					seven= document.getElementById("weightinkgs2").value;
				}
				if(document.getElementById("weightinkgs3").value!=null && document.getElementById("weightinkgs3").value!="" ){
					eight= document.getElementById("weightinkgs3").value;
				}
				totalWeight = parseInt(five)+parseInt(six)+parseInt(seven)+parseInt(eight);
				document.getElementById("totalWeightId").value=totalWeight;
			 }
			  $(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // binds form submission and fields to the validation engine
		           <% if(request.getAttribute("Id") != null) {
					Integer status 	=	(Integer) request.getAttribute("Id");  %> 
					//MM_openBrWindow('bioMedicalWasteManagement/printInfoDispensing.jsp?','','width=750,height=900');
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'BMW Dispensing', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
					print('<%=status%>');
		<%		}	%>	
			});
		 	function print(status) {
				MM_openBrWindow('bioMedicalWasteManagement/printInfoDispensing.jsp?pickId='+status);	  
			}
			function printDispensing() {
				MM_openBrWindow('bioMedicalWasteManagement/printInfoDispensing.jsp?');	  
			}
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			} 
			</script>
	</head>
<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>BMW DISPENSING TO CBMWTDF</h3>    
				</div><br>
				<form id="saveForm" name="saveForm" action="requestForCollectionAction.do" method="post">	
				<table width="100%">
				          <tr>
							<td colspan="2"> 
							 <div style="width:1050px; height:160px; border:1px solid;">
									<table id="bmwDispensingtTbl" border="0" width="100%" >
									   <tbody>
										<td colspan="4" valign="top">
						                 <table id="tokenTbl" name="tokenTbl" height="150%" width="100%" border="0"> </table>							
						                  <input type="hidden" id="tokenTblLength" name="tokenTblLength" value="0"/>
										  <thead bgcolor="lightblue">
											   <th align="left" id="color" name="color">Color</th>
											 <th align="center" id="Quantity" name="Quantity">Quantity <span class="mandatory">*</span></th>
											<th align="center" id="weightinkgs" name="weightinkgs">Weight in kgs <span class="mandatory">*</span></th>


                                          </thead>
                                            <tr>
												<th align="left">Red</th>
												<td align="center" ><input type="text" id="Quantity0" name="Quantity0" class="input_field_medium validate[required,custom[onlyNumbers]]"   onblur="addTotal()"/></td>
												<td align="center"><input type="text" id="weightinkgs0" name="weightinkgs0" class="input_field_medium validate[required,custom[onlyNumbers]]"  onblur="addWeightTotal()"/></td>
									          </tr>
											  <tr>
												<th align="left">Yellow</th>
												<td align="center" ><input type="text" id="Quantity1" name="Quantity1" class="input_field_medium validate[required,custom[onlyNumbers]]" onblur="addTotal()"/></td>
												<td align="center"><input type="text" id="weightinkgs1" name="weightinkgs1" class="input_field_medium validate[required,custom[onlyNumbers]]"  onblur="addWeightTotal()"/></td>
									          </tr>
											  <tr>
												<th align="left">Blue</th>
												<td align="center" ><input type="text" id="Quantity2" name="Quantity2" class="input_field_medium validate[required,custom[onlyNumbers]]" onblur="addTotal()"/></td>
												<td align="center"><input type="text" id="weightinkgs2" name="weightinkgs2" class="input_field_medium validate[required,custom[onlyNumbers]]"  onblur="addWeightTotal()"/></td>
									          </tr>
											  <tr>
												<th align="left">White</th>
												<td align="center" ><input type="text" id="Quantity3" name="Quantity3" class="input_field_medium validate[required,custom[onlyNumbers]]" onblur="addTotal()"/></td>
												<td align="center"><input type="text" id="weightinkgs3" name="weightinkgs3" class="input_field_medium validate[required,custom[onlyNumbers]]"  onblur="addWeightTotal()"></td>
									          </tr>
										</tbody>
									</table>
								</div> 
							</td>
						</tr>
						<tr>
							<td colspan="4"> 
								<div style="width:1050px; height:35px; border:1px solid;">
									<table id="bmwDispensingTbl" border="0" width="100%" >
									   <tbody>
										<tr>
										  <th colspan="2"align="left">Total</th>
										  <td align="center"><input type="text" id="totalId" value=""  name="totalId" readonly class="input_field_medium" style="margin-right: -20px;" /></td>
										  <td align="center"><input type="text" id="totalWeightId" name="totalWeightId" readonly class="input_field_medium" style="margin-right: -15px;" /></td>
									    </tr>
										</tbody>
									</table>
								</div>
							</td>
						</tr>
						 <tr>
							<td align="left">Collected From</td>
							<td align="left" style="position: relative;left: -13em"><input type="text" id="collectedFrom" name="collectedFrom"  value='<%=orderName%>' readonly /></td>
						</tr>
						   <tr>
							<td align="left">Collected By<span class="mandatory">*</span></td>
							<td align="left" style="position: relative;left: -13em"><input type="text" id="collectedBy" name="collectedBy"   class="input_field_medium validate[required,custom[onlyLetterSp]]" maxlength="50"/></td>
						</tr>
						<tr>
						<td align="left">From Date<span class="mandatory">*</span></td>
									<td align="left" style="position: relative;left: -13em">
										<input type="text" id="collectfromDate" name="collectfromDate"  class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										
									</td>
						</tr>
						  <tr>
							<td align="left">Waste Segregated</td>
						  	<td style="position: relative;left: -13em"><input type="radio" name="wasteSegregated" id="wasteSegregated" value="Yes" /> Yes
						 		<input type="radio" name="wasteSegregated" id="wasteSegregated1" value="No" checked/>	No
							</td>
						  </tr>
						  <td align="left">Bags Properly Labeled</td>
							<td style="position: relative;left: -13em"><input type="radio" name="bagsProperlyLabeled" id="bagsProperlyLabeled" value="Yes" /> Yes
						 		<input type="radio" name="bagsProperlyLabeled" id="bagsProperlyLabeled1" value="No" checked/>	No
							</td>
						</tr>
							<td align="left">Sealed/Tied Properly</td>
							<td style="position:relative;left: -13em"><input type="radio" name="tiedProperly" id="tiedProperly" value="Yes" /> Yes
						 		<input type="radio" name="tiedProperly" id="tiedProperly1" value="No" checked/>	No
							</td>
						</tr>
					<th class="tblFooters" align="center" colspan="2"> 
					<%	if(request.getAttribute("buttontext")!=null){	
									if(request.getAttribute("buttontext").equals("saveDispensing")){%>
						<input type="button"  id="print" name="print" value="Print" onclick="printDispensing();" />
							<%		}
								}else{%>
								<input type="submit" id="save" name="save" value="Save" onclick="set('saveDispensing');" style="margin-left: 800px;" />
								<%}%>
					</th>
					</table>
					<input type="hidden" id="dispatch" name="dispatch"/>
				   <input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</form>
			</div>
		</div>
    </body>