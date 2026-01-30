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
              Integer fileId=0;		
			  if(request.getParameter("fileId")!=null){
			  fileId=Integer.parseInt(request.getParameter("fileId"));
			 }
			 Byte fileStatus=0;
		      if(fileId!=0){     
	           FileCreationTbl bean	= (FileCreationTbl)util.getObject("FileCreationTbl", "fileCreationId","",fileId,0l);
	          if(bean!=null){
		        fileStatus=bean.getFileStatus();
				}
	          }		 %>
			
			$(document).ready(function() {
			        $("select[name='fileStatus'] option[value='<%=fileStatus%>']").attr("selected", true);
				<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					setTimeout(function () {
					alert("File Details Updated Successfully");
			       self.close();
					}, 100);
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
								<input type="submit" id="update" name="update" value="Update" onclick="set('updateFileDetailsInActive');" />
								<input type="Reset" id="reset" name="reset" value="Reset" onclick="refresh();"/>
								<input type="hidden" name="fileNo" id="fileNo" value="<%=fileId%>"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							    </th>
						     </tr>
					     </td>
					</table>
				</form>
			</div>
		</div>
	</body>