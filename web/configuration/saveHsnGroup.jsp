<%@page import="com.cgsl.neura.bean.MasterHsnGroupTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="form"  class="com.cgsl.neura.bean.MasterHsnGroupTbl" scope="page" />
	<head>
	
	<style>
.pointerEvents{
			pointer-events:none !important;
			}
</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 6000);
				document.saveForm.dispatch.value				=	target;
				$('#saveForm').trigger('submit');
				//document.saveForm.dispatch.value	=	target;	
			}
		
			function loadValues() {			
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterHsnGroupTbl) request.getAttribute("formBean");
				} if(form.getHsnGrpId() != null && !form.getHsnGrpId().equals("") ) { %>
					    document.getElementById("hsnGrpId").value = '<%=form.getHsnGrpId()%>';
		<%		}  if(form.getHsnGrpCode() != null && !form.getHsnGrpCode().equals("")) { %>	
					    document.getElementById("hsnGrpCode").value= '<%=form.getHsnGrpCode()%>';
		<%		} if(form.getHsnGrpDesc() != null && !form.getHsnGrpDesc().equals("")) { %>	
	                    document.getElementById("hsnGrpDesc").value= '<%=form.getHsnGrpDesc()%>';
<%		        } if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
	                    document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
          <%    }  else{ %>
						document.getElementById("genBy").value='';
            <%  } if(request.getAttribute("buttonText") != null) {	
				  if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("hsnGrpId").readOnly	= 	true;
						  document.getElementById("hsnGrpCode").readOnly	= 	true;
		  <%	}
				}if(form.getGeneratedDate()!=null && !form.getGeneratedDate().equals("")){ %>
	                    document.getElementById("genDate").value= '<%=form.getGeneratedDate()%>';
          <%    }  else{ %>
						document.getElementById("genDate").value='';
            <%  }if(form.getGeneratedTime()!=null && !form.getGeneratedTime().equals("")){ %>
	                    document.getElementById("genTime").value = '<%=form.getGeneratedTime()%>';
          <%    }  else{ %>
						document.getElementById("genTime").value='';
            <%  }   %>  
			    }
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'HSN Group', 
			            message:  '<%=status%>', 
			            timeout:   3000 
			        });
		<%		}	%>		
				loadValues();
			});
			
			 function Validate(event) {
                                var regex = new RegExp("[a-z 0-9-+\/|.,()@#&=:;]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }
			 function avoidSplChars(e) {
				    e = e || window.event;  
				    var bad = /[^\sa-z\d]/i,  
				        key = String.fromCharCode(e.keyCode || e.which);  
				    if (e.which !== 0 && e.charCode !== 0 && bad.test(key)) {  
				        e.returnValue = false;  
				        if (e.preventDefault) {  
				            e.preventDefault();  
				        }  
				    }  
				}
		</script>
		
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>HSN Group</h3>    
				</div>                                               
				<form id="saveForm" name="saveForm" action="saveHsnGroupAction.do " method="post">			
					<table width="100%">								
						<tr>
							<td align="right">HSN Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="hsnGrpCode" name="hsnGrpCode" onkeypress="avoidSplChars(event)"; class="input_field_medium validate[required]" style="text-transform:uppercase"  maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">HSN Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="hsnGrpDesc" name="hsnGrpDesc"   onkeypress="avoidSplChars(event)"; class="input_field_medium validate[required]" style="text-transform:uppercase" maxlength="50"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" id="update" class="addPointerEvents" name="update" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="button" id="save" class="addPointerEvents" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="hsnGrpId" name="hsnGrpId" />
								  <input type="hidden" name="genBy" id="genBy"/>
								  <input type="hidden" name="genDate" id="genDate"/> 
								<input type="hidden" name="genTime" id="genTime"/>  
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>