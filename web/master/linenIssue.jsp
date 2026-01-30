<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.LaundryRequestItemTbl"%>
<%@ page import="com.cgsl.neura.bean.LaundryRequestTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterSetTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterFloorTbl"%>
<%@ page import="com.cgsl.neura.bean.MasterStoreTbl"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>	
<% Utility util = Utility.getInstance(); 
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");%>
<jsp:useBean id="laundry" class="com.cgsl.neura.bean.LaundryRequestItemTbl" scope="page" />
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<script>
	$(document).ready(function(){		
		loadValues();
		$("#saveForm").validationEngine();
		<%	if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status"); %>
					jQuery.blockUI( { 
					theme:     true, 
					title:    'Laundry Request Raised with Request Number', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
		<%	}	%>
		
		$('#issue').live('click', function (event) {
			var flag = $("#saveForm").validationEngine('validate');
			if(flag){
				document.getElementById("issue").disabled = true;
				var jqxhr = $.post("housekeepingWorkListAction.do?dispatch=issueRequestLaundry",$("#saveForm").serialize(), {type: "data",success: function (data) {	}	})
							.done(function(responseText) { 
								var temp	=	responseText.split("$");
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Request Laundry', 
										message:  "Issued Sucessfully",
										timeout:   2000 
									});
									//var timer=setInterval(function () {Timer()}, 2000);
								//	document.getElementById("save").disabled = false;
									$('#saveForm')[0].reset();
									$("#laundryMaterialTbl").empty();
							}) 
			}
			
		});
	
	});
	
	// add row concept
	
	
	
	function chkQty(i){
		var quant	=	document.getElementById("reqdQuant"+i).value;
		var issuedQuant=	document.getElementById("issuedQunatity"+i).value;
		if(issuedQuant==0){
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Request For Set', 
				message:  'Issued Quantity should not be zero ', 
				timeout:   2000 
			});
			return false;
		}else if(parseInt(issuedQuant)>parseInt(quant)){
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Request For Set', 
				message:  'Issued Quantity should be less than RequestedQuantity ', 
				timeout:   2000 
			});
			document.getElementById("issuedQunatity"+i).value="";
			return false;
		}
		getBatchNo();		
	}
	
	function set(target) {
		document.saveForm.dispatch.value	=	target;	
		document.getElementById('otherNameLbl').style.display = "table-cell";
		document.getElementById('otherNameText').style.display = "table-cell";

	}
	
	
	function loadValues(){		
		<%if(request.getAttribute("laundryRequestItemBean")!=null){								
			ArrayList<LaundryRequestItemTbl> PerDtsList =(ArrayList<LaundryRequestItemTbl>)request.getAttribute("laundryRequestItemBean");
			if(PerDtsList!=null && PerDtsList.size()>0){
				for(LaundryRequestItemTbl empFamDtsBean:PerDtsList){%>
				<%int k = 1;%>
					addRowToLaundry(); 
				<%if(empFamDtsBean.getMasterLaundryItemTbl().getItemDesc()!=null){%>
					document.getElementById("serSno<%=k%>").value	 =	'<%=empFamDtsBean.getMasterLaundryItemTbl().getItemDesc()%>';
					document.getElementById("itemIdh<%=k%>").value	 =	'<%=empFamDtsBean.getMasterLaundryItemTbl().getItemDesc()%>';
					document.getElementById("laundryrequestItemIdh<%=k%>").value	 =	'<%=empFamDtsBean.getLaundryRequestItemId()%>';
					document.getElementById("setIdh<%=k%>").value	 =	'<%=empFamDtsBean.getMasterLaundrySetTbl().getSetId()%>';
		<%		}if(empFamDtsBean.getMasterLaundrySetTbl()!=null){%>
					document.getElementById("itemName<%=k%>").value	 =	'<%=empFamDtsBean.getMasterLaundryItemTbl().getItemDesc()%>';
		<%		}if(empFamDtsBean.getLaundryRequestItemId()!=null){%>
					document.getElementById("laundryId").value	 =	'<%=empFamDtsBean.getLaundryRequestItemId()%>';
		<%  }if(empFamDtsBean.getLaundryRequestTbl().getMasterStoreTblByStoreId().getStoreDesc()!=null){%>	
					$("#fromStore option[value='<%=empFamDtsBean.getLaundryRequestTbl().getMasterStoreTblByStoreId().getStoreId()%>']").attr("selected",true);
					$("#fromStore option[value!='<%=empFamDtsBean.getLaundryRequestTbl().getMasterStoreTblByStoreId().getStoreId()%>']").attr("disabled","disabled");
		<%  }if(empFamDtsBean.getLaundryRequestTbl().getMasterStoreTblByForToStoreId().getStoreDesc()!=null){%>	
					$("#toStore option[value='<%=empFamDtsBean.getLaundryRequestTbl().getMasterStoreTblByForToStoreId().getStoreId()%>']").attr("selected",true);
					$("#toStore option[value!='<%=empFamDtsBean.getLaundryRequestTbl().getMasterStoreTblByForToStoreId().getStoreId()%>']").attr("disabled","disabled");
		<%		}if(empFamDtsBean.getMasterLaundrySetTbl()!=null){%>
					document.getElementById("setDesc<%=k%>").value	 =	'<%=empFamDtsBean.getMasterLaundrySetTbl().getSetDesc()%>';
		<%		}if(empFamDtsBean.getStockQuantity()!=null){%>							
					document.getElementById("quantOnHand<%=k%>").value	 =	'<%=empFamDtsBean.getStockQuantity()%>';
		<%		}if(empFamDtsBean.getRequestedQuantity()!=null){%>
					document.getElementById("reqdQuant<%=k%>").value	 =	'<%=empFamDtsBean.getRequestedQuantity()%>';
		<%		}if(empFamDtsBean.getIssuedQuantity()!=null){%>							
					document.getElementById("issuedQunatity<%=k%>").value	 =	'<%=empFamDtsBean.getIssuedQuantity()%>';
		<%		}if(empFamDtsBean.getIssueComments()!=null){%>
					document.getElementById("issuedRemarks<%=k%>").value	 =	'<%=empFamDtsBean.getIssueComments()%>';
		<%		}if(empFamDtsBean.getReqddiscardQuantity()!=null){%>
					document.getElementById("discardQunatity<%=k%>").value	 =	'<%=empFamDtsBean.getReqddiscardQuantity()%>';
		<%		}if(empFamDtsBean.getDiscardComments()!=null){%>
					document.getElementById("discardRemarks<%=k%>").value	 =	'<%=empFamDtsBean.getDiscardComments()%>';				
		<%		}  %>	
		<%	 k++;
			}
		}%>
	<%	} %>
}					
	
	
	function addRowToLaundry(){	
	var tbl 		= document.getElementById('laundryMaterialTbl');
	var iteration	= tbl.rows.length;	
	var row = tbl.insertRow(iteration);
	var cell10 		= 	row.insertCell(0);
	var el10			=	document.createElement("div");
	el10.id			=	"serSno"+iteration;
	el10.name		=	"serSno"+iteration;
	var textNode 	= 	document.createTextNode(iteration);
	el10.appendChild(textNode);
	cell10.appendChild(el10);										
	
	var el11a  		= 	document.createElement('input') ;
	el11a.type		=	'hidden';
	el11a.name		=	'itemIdh'+iteration;
	el11a.id		=	'itemIdh'+iteration;
	//el11a.value		=	data.itemId;
	cell10.appendChild(el11a);

	var el11c  		= 	document.createElement('input') ;
	el11c.type		=	'hidden';
	el11c.name		=	'laundryrequestItemIdh'+iteration;
	el11c.id		=	'laundryrequestItemIdh'+iteration;
	//el11c.value		=	data.itemId;
	cell10.appendChild(el11c);
	
	var el11b 		= 	document.createElement('input') ;
	el11b.type		=	'hidden';
	el11b.name		=	'setIdh'+iteration;
	el11b.id		=	'setIdh'+iteration;
	//el11b.value		=	data.setId;
	cell10.appendChild(el11b);
			
	var cell0 = row.insertCell(1);
	var el0=document.createElement("div");
	el0.id="itemName1h"+iteration;
	el0.name="itemName1h"+iteration;
	//var textNode = document.createTextNode(data.itemDesc);
	//el0.appendChild(textNode);
	var el0h = document.createElement('input');
	el0h.type="text";
	el0h.id="itemName"+ iteration;
	el0h.name="itemName"+ iteration;
	//el0h.value=data.itemDesc;
	cell0.appendChild(el0h);
	cell0.appendChild(el0);
	
	var cell1 = row.insertCell(2);
	var el1=document.createElement("div");
	el1.id="setDesc1h"+iteration;
	el1.name="setDesc1h"+iteration;
	//var textNode = document.createTextNode(data.setDesc);
	//el1.appendChild(textNode);
	var el1h = document.createElement('input');
	el1h.type="text";
	el1h.id="setDesc"+ iteration;
	el1h.name="setDesc"+ iteration;
	//el1h.value=data.setDesc;
	cell1.appendChild(el1h);
	cell1.appendChild(el1);
	
	var cell4 = row.insertCell(3);
	var el4 = document.createElement('div');
	el4.name = 'quantOnHand1' + iteration;
	el4.id 	= 'quantOnHand1' + iteration;
	//var textNode =	document.createTextNode(data.quant);
	//el4.appendChild(textNode);
	
	var el4h = document.createElement('input');
	el4h.type="text";
	el4h.id="quantOnHand"+ iteration;
	el4h.name="quantOnHand"+ iteration;
	//el4h.value=data.quant;
	cell4.appendChild(el4h);
	cell4.appendChild(el4);
	//cell4.appendChild(el51);
	
	var cell5 = row.insertCell(4);
	var el5=document.createElement("input");
	el5.type = 'text';
	el5.id="reqdQuant"+iteration;
	el5.name="reqdQuant"+iteration;
	el5.readOnly=true;
	cell5.appendChild(el5);

	var cell6 = row.insertCell(5);
	var el6=document.createElement("input");
	el6.type = 'text';
	el6.id="issuedQunatity"+iteration;
	el6.name="issuedQunatity"+iteration;
	el6.onblur	=	function (){chkQty(iteration);};
	el6.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
	el6.value="";
	cell6.appendChild(el6);

	var cell7 = row.insertCell(6);
	var el7=document.createElement("textarea");
	//el6.type = 'text';
	el7.id="issuedRemarks"+iteration;
	el7.name="issuedRemarks"+iteration;
	el7.setAttribute('class','input_field_medium validate[required]');
	el7.value="";
	cell7.appendChild(el7);

	var cell8 = row.insertCell(7);
	var el8=document.createElement("input");
	el8.type = 'text';
	el8.id="discardQunatity"+iteration;
	el8.name="discardQunatity"+iteration;
	el8.onblur	=	function (){chkQty1(iteration);};
	//el8.setAttribute('class','input_field_medium validate[optional,custom[onlyNumbers]]');
	el8.value="";
	cell8.appendChild(el8);

	var cell9 = row.insertCell(8);
	var el9=document.createElement("textarea");
	//el8.type = 'text';
	el9.id="discardRemarks"+iteration;
	el9.name="discardRemarks"+iteration;
	//el5.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
	el9.value="";
	cell9.appendChild(el9);
	
	/*var cell51 = row.insertCell(5);
	var el51=document.createElement("input");
	el51.type = 'text';
	el51.id="issuedQuant"+iteration;
	el51.name="issuedQuant"+iteration;
	el51.setAttribute('class','input_field_medium validate[required,custom[onlyNumbers]]');
	el51.value="";
	cell51.appendChild(el51);*/
	
	document.getElementById("laundryMaterialTblLength").value=iteration;
}


	
function enable(value){
	if(value=='Reject'){		
	document.getElementById('otherNameLbl').style.display = "table-cell";
	document.getElementById('otherNameText').style.display = "table-cell";
	document.getElementById('otherNameLbl1').style.display = "table-cell";
	document.getElementById('otherNameText1').style.display = "table-cell";
	document.getElementById("accept").checked = false;
	$('.md span').remove();	
	
	$('#issuedItem').removeClass(" validate[required,custom[onlyNumbers],maxSize[40]]");
	$('#issuedItem').addClass(" validate[optional,custom[onlyNumbers],maxSize[40]]");
	
	$('#comments').removeClass("validate[required]");
	$('#comments').addClass("validate[optional]");
	}else{
		document.getElementById('otherNameLbl').style.display = "none";
		document.getElementById('otherNameText').style.display = "none";
		document.getElementById('otherNameLbl1').style.display = "none";
		document.getElementById('otherNameText1').style.display = "none";
		document.getElementById("reject").checked = false;
		$('.md span').remove();
		$('.md').append("<span class='mandatory'>*</span>");		
		$('#issuedItem').addClass(" validate[required,custom[onlyNumbers],maxSize[40]]");
		$('#comments').addClass("validate[required]");
	}
}

function chkQty1(iteration){
	var issuedQuant=	document.getElementById("issuedQunatity"+iteration).value;
	var discQuant=	document.getElementById("discardQunatity"+iteration).value;
	 if(parseInt(discQuant)>parseInt(issuedQuant)){
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Request For Set', 
			message:  'Requested discardQunatity should be less than issuedQunatity ', 
			timeout:   2000 
		});
		document.getElementById("discardQunatity"+iteration).value="";
		return false;
	}
	//getBatchNo();		
}


function chkQty(){
	var quant	=	document.getElementById("reqdQuant").value;
	var issuedQuant=	document.getElementById("issuedQunatity").value;
	if(issuedQuant==0){
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Request For Set', 
			message:  'Issued Quantity should not be zero ', 
			timeout:   2000 
		});
		return false;
	}else if(parseInt(issuedQuant)>parseInt(quant)){
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Request For Set', 
			message:  'Issued Quantity should be less than RequestedQuantity ', 
			timeout:   2000 
		});
		document.getElementById("issuedQunatity").value="";
		return false;
	}
	getBatchNo();		
}

function chkQty(iteration){
	var quant	=	document.getElementById("reqdQuant"+iteration).value;
	var issuedQuant=	document.getElementById("issuedQunatity"+iteration).value;
	if(issuedQuant==0){
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Request For Set', 
			message:  'Required Quantity should not be zero ', 
			timeout:   2000 
		});
		document.getElementById("issuedQunatity"+iteration).value="";
		return false;
	}else if(parseInt(issuedQuant)>parseInt(quant)){
		jQuery.blockUI( { 
			theme:     true, 
			title:    'Request For Set', 
			message:  'Requested issuedQunatity should be less than reqdQuant ', 
			timeout:   2000 
		});
		document.getElementById("issuedQunatity"+iteration).value="";
		return false;
	}
	//getBatchNo();		
}
	</script>
	
	<div id="content">
	<div id="wrapper">
		<div style="" id="titletxt">
			<h3>Issue Items</h3> 
        </div>
		<form id="saveForm" name="saveForm" action="housekeepingWorkListAction.do" method="post">
				<table width="100%" border="0">
					<table width="100%" border="0">
					<tr id="patId">
						<td width="50%" align="right">Laundry Id </td>
						<td>
							<input type="text" id="laundryId" name="laundryId" class="input_field_medium validate[required]" />
						</td>
					</tr>
					<tr>
						<td width="50%" align="right"> From Store <span class="mandatory">*</span></td>
						<td>
								<select name="fromStore" id="fromStore" class=" input_field_ldropdown validate[optional]" >
									<option value="">Select</option>
									<option value="1034">LAUNDRY FIRST FLOOR BLOCK 3</option>
									
								</select>
							</td>
									
					</tr>
					<tr>
						<td width="50%" align="right"> To Store <span class="mandatory">*</span></td>
						<td>
							<select name="toStore" id="toStore" class="input_field_mdropdown validate[required]" onchange="disableMenuItems()">
								<option value="">Select</option>
									<option value="1033">LAUNDRY STORE</option>
							</select>
						</td>			
					</tr>
					
		           	<tr height="auto">
				            <td colspan="4" valign="top">
				            	<table id="laundryMaterialTbl" width="100%">
					            	<thead>
										<tr class="hder" valign="top">
											<th>S.No</th>
										  	<th>Item Desc</th>
										 	<th>Set Desc</th>
										 	<th>Available Quantity</th>
										  	<th>Requested Quantity</th>
										  	<th>Issued Quantity</th>
										  	<th>Issued Comments</th>												  
										  	<th>Discard Quantity</th>
										  	<th>Discard Reasons<th>
										</tr>
						          	</thead>
						        </table>  
							<input name="laundryMaterialTblLength" id="laundryMaterialTblLength" type="hidden" value="0" />
						</td>
					</tr>							
					<tr>
						<th class="tblFooters" align="right" colSpan="4">
						&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
						
						<input type="button" name="issue" id="issue" value="Issue">
						<input type="hidden" name="requestId" id="requestId"/>	
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="itemCode" id="itemCode"/>
						<input type="hidden" name="setName" id="setName"/>
						<input type="hidden" name="itemIdh" id="itemIdh"/>
						<input type="hidden" name="setIdh" id="setIdh"/>
					<!-- 	<input type="hidden" name="laundryrequestItemIdh" id="laundryrequestItemIdh"/>-->
						</th>
					</tr>									
				</table>				 
			</form>
		</div>
	</div>
</div>
	
</body>
</html>