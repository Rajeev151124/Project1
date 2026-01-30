<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Iterator" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.FileCreationTbl"%>
<% Utility util = Utility.getInstance(); 
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request); %>

	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script src="https://code.jquery.com/jquery-1.11.0.min.js"></script>
		<script>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			}
			
	 <%
              String fileId="";		
			  if(request.getParameter("fileId")!=null){
			  fileId=request.getParameter("fileId");
			 }
		     String caseSheetId="";
			 String fileStatus="";
		      if(fileId!=null){     
	           String bean	= util.getTwoColumnsFromTblWithTwoConditions("caseSheetId","fileStatus","FileCreationTbl", "fileCreationId",fileId,"","");
				if(bean!=null && !bean.equals("")){
					String[] splited = bean.split(",");
					if(splited[0]!=null && splited[1]!=null){
						caseSheetId=splited[0];
						fileStatus=splited[1];
					}
				}
	          }		 %>
			
			$(document).ready(function() {
			        $("select[name='fileStatus'] option[value='<%=fileStatus%>']").attr("selected", true);
				<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					alert("File Details Updated Successfully");
			       self.close();
			   <%	   }  %>
			   
			 
		});
	$(document).on('change','textarea', function () {
		if (this.value.match(/[^a-zA-Z0-9,.() ]/g)) {
			alert("Special Characters are not allowed");
			  this.value = this.value.replace(/[^a-zA-Z0-9,.() ]/g, '');
		}
	});
	 function refresh(){
		location.reload(true);
	}
	var flag=false;
	function checkCaseSheet(){
		//alert("kkkkkkkkkkkkkkkkk");
		var caseId=document.getElementById("caseID").value;
		caseSheet(caseId);
		
	}
	
	function caseSheet(id){
		//alert(id);
      var caseVal=document.getElementById("caseSheetId").value;
	 // alert(caseVal);
	  if(id!=caseVal){
		$.ajax({
						type: "GET",
						url: "ajaxAction.do?dispatch=fetch&caseSheetId="+caseVal,
						dataType:"json",
						success: function(data){
											if(data.Messages.length){
									var flag="";
									$.each(data.Messages, function(s,mainData){
										flag=mainData.str;
									
										if(flag=="1"){
											alert("This Case Sheet ID is already Exists.Please enter new Case Sheet ID.");
											document.getElementById("caseSheetId").value="";
											falg=true;
										}else{
											var fileVal=document.getElementById("fileID").value;
		                                    var caseSheetValue=document.getElementById("caseSheetId").value;
		                                    var status=document.getElementById("fileStatus").value;
		                                 //alert("fl"+flag);
		                                 if(document.getElementById("caseSheetId").value!=null && flag==false){
						                 var jqxhr = $.post("fileTrackingAction.do?dispatch=updateFileDetails&fileNo="+fileVal+"&caseSheetId="+caseSheetValue+"&fileStatus="+status, {type: "data",success: function (data) {	}	})
											.done(function(responseText){
										    if(responseText!=null && responseText!=undefined ){
														alert(responseText);
														self.close();
												}
			                                 })			
		                                   }
										}
									});
								}
							
						}
						}) 
	  }else{
		  var fileVal=document.getElementById("fileID").value;
		                                    var caseSheetValue=document.getElementById("caseSheetId").value;
		                                    var status=document.getElementById("fileStatus").value;
		                                 //alert("fl"+flag);
		                                 if(document.getElementById("caseSheetId").value!=null && flag==false){
						                 var jqxhr = $.post("fileTrackingAction.do?dispatch=updateFileDetails&fileNo="+fileVal+"&caseSheetId="+caseSheetValue+"&fileStatus="+status, {type: "data",success: function (data) {	}	})
											.done(function(responseText){
										    if(responseText!=null && responseText!=undefined ){
														alert(responseText);
														self.close();
												}
			                                 })			
		                                   }
	  }
	}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h4>Search/Update File Creation Details</h4>     
				</div>
				<form id="saveForm" name="saveForm" action="fileTrackingAction.do" method="post">		
					<table width="100%">
						<tr >
							<td>
								<tr>
									<td align="center">CaseSheet ID<span class="mandatory">*</span><input type="text" required name="caseSheetId" id="caseSheetId" value="<%=caseSheetId%>" readOnly/> </tr>
                                    <tr> <td align="center">File Status<span class="mandatory">*</span>
										<select id="fileStatus" name="fileStatus" required >
										<option value="">Select</option>
								        <option value="1">Active</option>
                                        <option value="0">In-Active</option>										
									    </select>
										</td>
										</tr>
							<th class="tblFooters" align="center" colspan="3">
                                <br></br>
								<input type="button" id="update" name="update" value="Update" onclick="checkCaseSheet();" />
								<input type="Reset" id="reset" name="reset" value="Reset" onclick="refresh();"/>
								<input type="hidden" name="fileID" id="fileID" value="<%=fileId%>"/>
								<input type="hidden" name="caseID" id="caseID" value="<%=caseSheetId%>"/>
								
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							    </th>
						     </tr>
					     </td>
					</table>
				</form>
			</div>
		</div>
	</body>