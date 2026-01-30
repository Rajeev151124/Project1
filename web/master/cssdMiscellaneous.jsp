<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>


<% Utility util = Utility.getInstance(); 
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	HttpSession session1	=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
	
							%>
	<head>
		<style>
		html, body {
		overflow-y: auto;
		}
	</style>
		<script>
		
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function loadValues() {
			<%
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String currentDate					=	sdf.format(resultdate);	
					String userName						="";
			%>
			<%if(user!=null && user.getEmpDetailsTbl()!=null){
				userName=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName();

			%>
							document.getElementById("loginBy").value		=	'<%=user.getUserName()+"-"+user.getEmpDetailsTbl().getFirstName()+" "+user.getEmpDetailsTbl().getLastName()%>';
							document.getElementById("loginBy").readOnly   = true;
			<%	}%>
		
			}
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Send Set CSSD', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
				<%	}	%>
				loadValues();
$('#comments').on('keypress', function (e) {
    var ingnore_key_codes = [34, 39,92,96, 124,126,60,62 ];
    if ($.inArray(e.which, ingnore_key_codes) >= 0) {
        e.preventDefault();
    } else {
        $(".error").hide();
    }
});
$("#save").click(function(){
document.getElementById("save").style.pointerEvents = "none";
				  setTimeout(function () {          
                         document.getElementById("save").style.pointerEvents = "unset";
                         
						}, 2000);
});

			});
			
			function set(target){
				document.saveForm.dispatch.value=target;
				$('#saveForm').trigger('submit');				
			}
			function chkQty1(){
				var quant	=	document.getElementById("quantity").value;
				if(quant<=0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Cssd Miscellaneous', 
						message:  'Quantity should not be zero ', 
						timeout:   2000 
					});
					document.getElementById("save").disabled=true;
					return false;
				}
				else
				{
					document.getElementById("save").disabled=false;
				}
					
			}
			$(function() {
				var validOptions = ["'","|","\\","~","`"];
				previousValue = "";
				$( "#setName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchCssdMaterials",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 350
						});					
						},		
					select: function( event, ui ) {
						$(" #setCode ").val( ui.item.code );
						$(" #setName ").val( ui.item.name );
						$(" #setId ").val( ui.item.id );
						$(" #typeSterilizationDesc ").val( ui.item.ster );
						$(" #typeSterilization ").val( ui.item.sterId );
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName").value='';
							document.getElementById("setCode").value='';
							document.getElementById("setId").value='';
							document.getElementById("typeSterilization").value='';
							document.getElementById("typeSterilizationDesc").value='';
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
					.append( "<a>" + item.code + "-" + item.name + "-" +item.ster+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
	$(function () {
				$("#add").click(function() {
					if(document.getElementById("setId").value !="") {
						var setId	=	document.getElementById("setId").value;
						var oTable1 = $("#cssdMaterialTbl").dataTable();
						oTable1.fnDestroy();
						oTable		=	$("#cssdMaterialTbl").dataTable({
													"bServerSide": true,
													"sAjaxSource": "sendSetForSterilizationAction.do?dispatch=searchCssdMaterials&setId="+setId,
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{	"sName":"Sno"},
																	{	"sName":"Details"},
																	{  "sName": "Reference" },
																	{  "sName": "quantity" }
												
																]
													
										} );
						
					}
				});
	});
	function getExpDate(str)	{
		var packageType	  		=	str;
		//fieldName	 		= 	expDate;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getExpDateFromPkgTbl&packageType="+packageType;
			xmlHttp.onreadystatechange	=	dateChanged;
			
			xmlHttp.open("GET",url1,true);
			xmlHttp.send(null);
			jQuery.blockUI({ css: { 
				border: 'none', 
				padding: '10px', 
				backgroundColor: '#000', 
				'-webkit-border-radius': '10px', 
				'-moz-border-radius': '10px', 
				opacity: .5, 
				color: '#fff'
			} });
		}
	}
	function GetXmlHttpObject() {
		var xmlHttp			=	null;
		try {
			// Firefox, Opera 8.0+, Safari
			xmlHttp			=	new XMLHttpRequest();
		}catch(e){
			// Internet Explorer
			try{
				xmlHttp		=	new ActiveXObject("Msxml2.XMLHTTP");
			}catch(e){
				//alert("Microsoft.XMLHTTP");
				xmlHttp		=	new ActiveXObject("Microsoft.XMLHTTP");
			}
		}	
		return xmlHttp;
	}
	function dateChanged(){
		if (xmlHttp.readyState==4) { 
			var results												=	xmlHttp.responseText;	
			if(results!=null){
				document.getElementById('expDate').value											=	results;
				//var items											=	results.childNodes[0].nodeValue.split(":");
			}
			jQuery.unblockUI();	
		}
	}
	
	function refresh(){
		window.location.reload();
	    return false;
	}

	
	
			
		</script>		
	</head>
	<body>	
	<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>CSSD Miscellaneous</h3>    
            </div>
             <form id="saveForm" name="saveForm" action="cssdMiscellaneousAction.do" method="post" >
				
				<table width="100%" border="0">
					<tr>
						<td  width="25%" align="right">Set Name<span class="mandatory">*</span> </td>
						<td  width="25%" >
							<input type="text" id="setName" name="setName" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40"  /> 
							<input type="button" name="add" id="add" value="Fetch ">
						</td>
						<td  width="25%" align="right">Technician</td>
						<td>
							<input type="text" id="loginBy" name="loginBy" value="<%=userName%>"class="input_field_medium validate[required]" />
						</td>
					</tr>
					<tr>
						<td  width="25%" align="right">Set Code<span class="mandatory">*</span> </td>
						<td  width="25%" ><input type="hidden" id="setId" name="setId" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40"  /><input type="text" id="setCode" name="setCode" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" readOnly  /> </td>

						<td  width="25%" align="right">Operated Date & Time<span class="mandatory">*</span> </td>
						<td  width="25%" ><input type="text" id="odate" name="odate" value="<%=currentDate%>" style="text-transform:capitalize;"  class="input_field_medium validate[required,maxSize[40]]" maxlength="40" readOnly /> </td>
						<td></td>
					</tr>
					<tr>
						<td  width="25%" align="right">Quantity<span class="mandatory">*</span> </td>
						<td  width="25%" ><input type="text" id="quantity" name="quantity" style="text-transform:capitalize;" Onblur="chkQty1();" class="input_field_medium validate[required,custom[onlyNumbers],maxSize[3]]" maxlength="3" /> </td>
						<td  width="25%" align="right">Type of Sterilization<span class="mandatory">*</span> </td>
									<td  width="25%" ><input type="hidden" id="typeSterilization" name="typeSterilization"    readOnly /> <input type="text" id="typeSterilizationDesc" name="typeSterilizationDesc" style="text-transform:capitalize;" readonly  /></td>
					</tr>
					<tr > 
						<td width="25%" align="right">Comments<span class="mandatory">*</span> </td>
						<td width="25%" ><textarea id="comments" name="comments"  cols="17" rows="3" class="input_field_medium validate[required]" ></textarea>
						</td>
					</tr>
					<tr height="auto">
						<td colspan="2" valign="top">
							<table id="cssdMaterialTbl" width="100%">
								<thead>
								  <tr class="hder" >
								  <th>S.No.</th>
								  <th>Details</th>
								  <th>Reference</th>
								  <th>Quantity</th>
								</tr>
							  </thead>
						</table>
					  </td>
				   </tr>
					<tr>
					<td colspan="8"> 
					<table width="100%" border="0">
						<tbody>
						<tr>
							<th class="tblFooters" align="right" colSpan="4">
								&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
								<input type="submit" name="save" id="save" value="Save" onclick="set('saveMiscellaneous')" >
								<input id="reset" type="reset" value="Reset" onclick="refresh();" name="reset">
								<input type="hidden" name="dispatch" id="dispatch"/>
							</th>
						</tr>
						</tbody>
					</table>
					</td>
				</tr>
				</table>
			</table>
		</form>
            </div>
      		
	</body>
																																	