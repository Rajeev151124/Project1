<%@page import="java.util.ArrayList"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.NursingCategoryAssgnTbl" scope="page" />
<html>
<head>
<script>
	$(document).ready(function() {
		$("#rateTypeSelection").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
	});	
	function set(target){
		document.rateTypeSelection.dispatch.value=target;
	}
	function MM_openBrWindow(theURL,winName,features) {
		var rateTypeId=document.getElementById("rateTypeId").value;
        if(rateTypeId==""){
			alert("Please Select Rate Type");
			return false;
		}
		var validate123 = $('#rateTypeSelection').validationEngine('validate');
		if(validate123){
			theURL = theURL +'?dispatch=bedGraphical&rateTypeId='+rateTypeId;
			var targetWin = window.open(theURL,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
		}else{
			return false;
		}
	}
	function MM_openBrWindow1(theURL,winName,features) {
		var floorId=document.getElementById("floorId").value;
        if(floorId==""){
			alert("Please Select Floor");
		    return false;
		}
		var validate123 = $('#rateTypeSelection').validationEngine('validate');
		if(validate123){
			theURL = theURL +'?dispatch=bedGraphicalSearch&floorId='+floorId;
			var targetWin = window.open(theURL,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
		}else{
			return false;
		}
	}
</script>
</head>
<body>
<div id="content">            
	<div id="wrapper">
		<div style="" id="titletxt">
			<h3>Graphical Floor View</h3>    
		</div>
		<form name="rateTypeSelection"  id="rateTypeSelection" method="post" action="bookBedSFSAction.do">
		<table width="100%" border="0">
				<tr>
					<td align=center >Floor Id<span></span>
					  <select id="floorId" name="floorId" style="width:17%">
							<option value="">Select</option>
				<% 			try {	    
								Hashtable ht		= 	util.getFloorList();
								ArrayList listOfIds =	(ArrayList) ht.get("Ids");
								Integer id			=	0; 
								String desc			=	"";
								int floorId			=	0;
								if(bean.getMasterFloorTbl() != null) {
									floorId		=	bean.getMasterFloorTbl().getFloorId(); 
								}
								for(int i=0;i<listOfIds.size();i++) {
									id 				= 	Integer.parseInt(listOfIds.get(i).toString());
									desc 			= 	ht.get(id).toString();
									if(floorId	==	id) {	%>
										<option value="<%=id%>" selected="selected"> <%=desc%></option>
				<%					} else {	%>
										<option value="<%=id%>" > <%=desc%></option>
				<% 					}				
								}
							} catch (Exception e) {
								e.printStackTrace();
							} 	%>
						</select>
					&nbsp;
					<input type="button"  name="search" id="search" value="Search" onclick="MM_openBrWindow1('bookBedSFSAction.do','123','width=600,height=400,scrollbars=Yes');"/>
					</td>
				</tr>
			</table>
			<table width="100%" border="0">
				<tr>
					<td align=center >Rate Type Id<span></span>
					  <select id="rateTypeId" name="rateTypeId" style="width:17%">
							<option value="">Select</option>
				<% 			try {	    
								Hashtable ht		= 	util.getRateTypeListForEncBedBook();
								ArrayList listOfIds =	(ArrayList) ht.get("Ids");
								Integer id			=	0; 
								String desc			=	"";
								int rateTypeId			=	0;
								if(bean.getMasterRateTypeTbl() != null) {
									rateTypeId		=	bean.getMasterRateTypeTbl().getRateTypeId(); 
								}
								for(int i=0;i<listOfIds.size();i++) {
									id 				= 	Integer.parseInt(listOfIds.get(i).toString());
									desc 			= 	ht.get(id).toString();
									if(rateTypeId	==	id) {	%>
										<option value="<%=id%>" selected="selected"> <%=desc%></option>
				<%					} else {	%>
										<option value="<%=id%>" > <%=desc%></option>
				<% 					}				
								}
							} catch (Exception e) {
								e.printStackTrace();
							} 	%>
						</select>
					&nbsp;
					<input type="button"  name="search" id="search" value="Search" onclick="MM_openBrWindow('bookBedSFSAction.do','123','width=600,height=400,scrollbars=Yes');"/>
					</td>
				</tr>
			</table>
			<input type="hidden" name="dispatch" id="dispatch"/>
		</form>
	</div>
</div>
</body>
</html>