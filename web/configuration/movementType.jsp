<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterMovementTypeTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterMovementTypeTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>	
			function viewHistory(){
				var value=document.getElementById('movementTypeCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Movement Type Code&id='+value+'&tbl=master_movement_type_tbl','127','width=500,height=300')
				targetWin.focus();
			}
	
			function loadValues() {	
			<%	if(request.getAttribute("FormBean")!=null){
					bean =(MasterMovementTypeTbl)request.getAttribute("FormBean");
				} if(bean.getMovementTypeCode()!=null){ %>
					document.getElementById("movementTypeCode").value='<%=bean.getMovementTypeCode()%>';
			<%	} if(bean.getMovementTypeDesc()!=null){ %>	
					document.getElementById("movementTypeDesc").value='<%=bean.getMovementTypeDesc()%>';
			<%	} if(bean.getBlocked()!=null && bean.getBlocked()==1){ %>	
					document.getElementById("movementFlag").checked = true;
			<%	}else{%>
					document.getElementById("movementFlag").checked = false;
			<%	}
				if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("update")){ 	%>	
						document.getElementById("movementTypeCode").readOnly	= true;
						document.getElementById("movementTypeId").value	= '<%=bean.getMovementTypeId()%>';
			<%		}
				} 	%>	
			}

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				<%	String locStatus = "";
					if(request.getAttribute("status")!=null){
						locStatus =(String)request.getAttribute("status"); 
						System.out.println("locasttatus"+locStatus);
					}if(!locStatus.equals("")) {%>
						jQuery.blockUI( { 
							theme:     true, 
							title:    'MOVEMENT TYPE', 
							message:  '<%=locStatus%>', 
							timeout:   2000 
						});
				<%	} %>
				loadValues();
			});
			function valueAt(val){
				//alert(document.getElementById('checkVal').value);
				if(document.getElementById('movementFlag').checked==true){
				document.getElementById('checkVal').value='1';
				}else{
					document.getElementById('checkVal').value='0';
				}
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Movement Type</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="movementTypeAction.do" method="post">
					<table width="100%">
						<tr>
							<td align=right width="50%">Movement Type Code <span class="mandatory">*</span></td>
							<td><input type="text" id="movementTypeCode" name="movementTypeCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[3],maxSize[4]]" maxlength="4" /></td>
						</tr>
						<tr>
							<td align="right">Movement Type Description <span class="mandatory">*</span></td>
							<td><input type="text" id="movementTypeDesc" name="movementTypeDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[80]]" maxlength="80"/></td>
						</tr>
						<tr>
							<td align="right">Block</td>
							<%	if(bean.getBlocked()!=null && bean.getBlocked()!=0){
									if(bean.getBlocked()==1) {	%>	
										<td><input type="checkbox" id="movementFlag" name="movementFlag"  value="<%=bean.getBlocked()%>" checked  /></td>
							<%		}
								} else {	%>	
									<td><input type="checkbox" id="movementFlag" name="movementFlag" onclick="valueAt(this.value);"/></td>
							<%	}	%>
						</tr>	
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
							<%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){		%>
										<input type="button" value="View History" onClick="viewHistory()">
										<input name="update" type="submit" id="update" value="Update" class="addPointerEvents" onClick="set('update');" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
							<%		}
								} else { %>
									<input name="save" type="submit" id="save"  value="Save" class="addPointerEvents" onclick="set('saveMovementType');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
							<% 	}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" id="movementTypeId" name="movementTypeId" />
								 <input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/>
								<input type="hidden" name="checkVal" id="checkVal" value=""/>
								<input type="hidden" name="genTime" id="genTime"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>