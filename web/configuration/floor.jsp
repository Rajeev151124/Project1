<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MasterFloorTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterFloorTbl" scope="page" />

<html>
	<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Floor ::..</title>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
		    SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		    SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
            tp.saveToken(request);
            Utility util = Utility.getInstance();
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
				
			}
			/* function viewHistory() {
				var value=document.getElementById('floorCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Floor Code &id='+value+'&tbl=master_floor_tbl','127','width=500,height=300')
				targetWin.focus();
			}	 */		
			function viewHistory() {
			    var value = document.getElementById('floorId').value; // Use floorId instead of floorCode
			    targetWin = window.open('changeViewHistory.jsp?name=Floor Code &id=' + value + '&tbl=master_floor_tbl', '127', 'width=500,height=300');
			    targetWin.focus();
			}
	function loadValues() {
			<%	if(request.getAttribute("floorCodeFormBean") != null) {
					form =(MasterFloorTbl)request.getAttribute("floorCodeFormBean"); %>
			<%    	if(form.getFloorCode()!=null){ %>
						document.getElementById('floorCode').value='<%=form.getFloorCode()%>';
						document.getElementById('floorCode').readOnly=true;
			<%		}if(form.getFloorDesc()!=null)	{%>
						document.getElementById('floorDesc').value='<%=form.getFloorDesc()%>'; 
			<%		}if (form.getFloorId()!=null){%>
						document.getElementById('floorId').value='<%=form.getFloorId()%>';
			<% 		}if (form.getGeneratedDate()!=null){%>	
						document.getElementById("genDate").value		=	'<%=sdf.format(form.getGeneratedDate())%>';
			<% 		}else{ %>
		                 document.getElementById("genDate").value='';
            <%      }if (form.getGeneratedTime()!=null){%>
						document.getElementById("genTime").value		=	'<%=sdft.format(form.getGeneratedTime())%>';
			<%	    }else{ %>
		                 document.getElementById("genTime").value='';
			<% 		}if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
					    document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
		    <%      }else{ %>
					    document.getElementById("genBy").value='';
		    <%      }if(form.getMasterBuildingTbl()!=null && form.getMasterBuildingTbl().getBuildingId()!=null){%>
			            document.getElementById('buildingId').value='<%=form.getMasterBuildingTbl().getBuildingId()%>';
		<%	}
			}  %>
		}	 


			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Floor Code', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			function checkQuote() {
                    if(event.keyCode == 34) {//double quotes
                    event.keyCode = 0;
                    return false;
                    }
                    if(event.keyCode == 39) {//single quotes
                    event.keyCode = 0;
                    return false;
                    }
					if (event.keyCode === 60 || event.keyCode === 62) {//<,> symbols
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 92 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 96 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 124 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 126  ) {
				    event.keyCode = 0;
					return false;
                    }
					
		}
			
		</script>
	</head>
	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Floor Details</h3> 
				</div>
				<form  id="saveForm" name="saveForm" action="saveFloorAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Floor Code <span class="mandatory">*</span></td>
							<td><input type="text" id="floorCode" name="floorCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" /></td>
						<tr>  
							<td align="right" >Floor Description <span class="mandatory">*</span></td>
							<td ><input type="text" id="floorDesc" name="floorDesc" style="text-transform:uppercase" onkeypress="return checkQuote();" onkeyup="this.value = this.value.replace(/[^0-9,a-z, ,_,/,-]/, '')" class="input_field_medium validate[required],maxSize[40]]"  maxlength="40"/></td>
						</tr>
						<tr>
							<td width="50%" align="right">Building Type <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select style="text-transform:uppercase" class="input_field_mdropdown validate[required]" id="buildingId" name="buildingId"  />            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getBuildingList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int buildingId		=	0;
									if(form.getMasterBuildingTbl() != null) {
										buildingId		=	form.getMasterBuildingTbl().getBuildingId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(buildingId	==	id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="floorId" id="floorId"/> 
								<input type="hidden" id="genDate"  name="genDate" value=""/>
					            <input type="hidden" id="genTime"  name="genTime" value=""/>
					            <input type="hidden" id="genBy"  name="genBy" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>
</html>