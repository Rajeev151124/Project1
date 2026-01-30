<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterTestgroupTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterTestgroupTestTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%Utility util= Utility.getInstance();%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterTestgroupTbl" scope="page" />
	<head>
		<script>
		
			function set(target){
				document.saveForm.dispatch.value=target;	  
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory(){
				var value=document.getElementById('testgroupId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Test Group Id&id='+value+'&tbl=master_testgroup_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			$(document).ready(function(){
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine();
		<%		ArrayList list=new ArrayList();
				ArrayList listOfIDs = new ArrayList();
				String testgroupName="";
				String tgid="",msg="";
				String udate="";
				if(request.getAttribute("testList")!=null){
					list=(ArrayList)request.getAttribute("testList");
					MasterTestgroupTestTbl tvo=new MasterTestgroupTestTbl();	
					Iterator it=list.iterator();
					while(it.hasNext()){
						tvo=(MasterTestgroupTestTbl)it.next();
						Integer testId=tvo.getMasterTestTbl().getTestId();
						String testIdString=testId.toString();
						listOfIDs.add(testIdString);
					}	   
				}
				if(request.getAttribute("testGroupBean")!=null){
					bean=(MasterTestgroupTbl)request.getAttribute("testGroupBean");%>
					document.getElementById("testgroupId").value='<%=bean.getTestgroupId()%>';
					document.getElementById("testGroupDesc").value='<%=bean.getTestGroupDesc()%>';
		<%			udate="update";
				}
				if(request.getAttribute("Message")!=null){  	
					msg=request.getAttribute("Message").toString();%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'TEST GROUP', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%		}	%>
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Test Group</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="testGroupSave.do" method="post">     
					<table width="100%">
						<tr>
							<td width="50%" align="right">Test Group Name<span class="mandatory">*</span> </td>
							<td ><input type="text" id="testGroupDesc" name="testGroupDesc" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr>
				<%  	try{               
							Hashtable ht=util.getTestList();
							ArrayList listOfIds =(ArrayList)ht.get("Ids");
							String id=""; String desc="";
							int j=4;
							int i=0;
							while(i<listOfIds.size()){ %> 
						<tr >                                      
							 <% while(i<=j){   
									if(i<listOfIds.size()){
										id = listOfIds.get(i).toString();
										desc = ht.get(Integer.parseInt(id)).toString(); %>                                                    
							<td width="20%" ><input name="checkbox" type="checkbox" value="<%=id%>" 
							 <%		if(listOfIDs.contains(id))
							 /*dont remove below print statement*/
							 out.println("checked='checked'");%> />
										<%=desc%>
							</td>
							<%      }
									i++; 
								}  
								j=i+4; %>
						</tr>                                                   
							<%}           
						}catch(Exception e){e.printStackTrace();}%>                                   
						<tr>
							<th class="tblFooters" align="right"  colSpan="2">
							<%if(udate.equals("update")){ %>
								<input type="button" value="View History" onclick="viewHistory()" />
								<INPUT  type="submit" id="Update" name="Update" value="Update" onclick="set('updateTestGroup');"> 
							<%}else{%>
								<INPUT type="submit" id="Assign" name="Assign" value="Save" onclick="set('saveTestGroup');">
							<%}%>    
								 <input type="reset" id="reset" name="reset"  value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
							</th>
						</tr>           
					</table>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="testgroupId" id="testgroupId"/>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</form>
			</div>
		</div>
	</body>