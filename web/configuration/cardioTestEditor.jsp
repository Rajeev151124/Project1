<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="com.cgsl.neura.bean.TemplateEditorTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>

<jsp:useBean id="tempBean" class="com.cgsl.neura.bean.TemplateEditorTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		
		<script>
		<%
			TokenProcessor tp 		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			TemplateEditorTbl tempTbl = null;
		%>
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
			}
			
			$(document).ready(function(){		
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<% 		if(request.getAttribute("status")!=null){
					String msg = request.getAttribute("status").toString();%>
						jQuery.blockUI( { 
						theme:     true, 
						title:    'CARDIOLOGY', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<% 		}	%>
				loadValues();
				$('.jqte-test').jqte();
			});
			
			function loadValues(){
				<%	if(request.getAttribute("tempBean") != null) {
						tempTbl =(TemplateEditorTbl)request.getAttribute("tempBean");					
						if(tempTbl.getTempedId() != null) { %>
						    document.getElementById('tempedId').value='<%=tempTbl.getTempedId()%>'; 
					    <% } if(tempTbl.getServiceName()!=null && !tempTbl.getServiceName().equals("")){ %> 
							  document.getElementById('serviceName').value='<%=tempTbl.getServiceName()%>';
							  document.getElementById('serviceName').readOnly=true;
						<% } if(tempTbl.getMsMatServiceHeaderSpTbl()!=null && tempTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()!=null){   %>
								document.getElementById('serviceId').value='<%=tempTbl.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>';
						<% } if(tempTbl.getMasterMaterialGroupSpTbl()!=null){ %>
							    document.getElementById('matGrpId').value='<%=tempTbl.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>'; 
						<% } if(tempTbl.getGeneratedDate()!=null){ %>
								document.getElementById("genDate").value		=	'<%=sdf.format(tempTbl.getGeneratedDate())%>';
						<% } if(tempTbl.getGeneratedTime()!=null){ %>
								document.getElementById("genTime").value		=	'<%=sdft.format(tempTbl.getGeneratedTime())%>';
						<% } if(tempTbl.getGeneratedBy()!=null && !tempTbl.getGeneratedBy().equals("")){ %>
								document.getElementById("genBy").value=	'<%=tempTbl.getGeneratedBy()%>'; 
						<% }
						   String templeDataResult	=	"";
						   if(tempTbl.getEditorData() != null  && !tempTbl.getEditorData().equals("")) {	
								templeDataResult	=	tempTbl.getEditorData().toString().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						   } %>
						    var tempHistory = '<%=templeDataResult%>';
                            document.getElementById('editorData').value =	tempHistory;
		    <%  }  %>
			}
			
			function resetServiceValue(){
				document.getElementById('serviceId').value="";
				document.getElementById('serviceName').value="";
				document.getElementById('serviceName').readOnly=false;
				document.getElementById('matGrpId').value="";
		    }
			
			function resetResult(res){
				if(res=="save"){
					    document.getElementById('serviceId').value="";
						document.getElementById('serviceName').value="";
						document.getElementById('serviceName').readOnly=false;
						document.getElementById('matGrpId').value="";
				}
				$('#editorTable').empty();
				var mytable = $('<tr><td><textarea  class="jqte-test" cols="80" rows="50" name="editorData" id="editorData"></textarea></td></tr>');
				mytable.appendTo("#editorTable");
				$('.jqte-test').jqte();
			}
			
			//Auto Complete Manager
			$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchCardiologyServices",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#serviceId" ).val( ui.item.matId);
					$( "#matGrpId" ).val( ui.item.matGrpId);
					document.getElementById("serviceName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';
						document.getElementById("serviceId").value='';
						return false;
					}else{
						document.getElementById("serviceName").readOnly=true;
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
				.append( "<a>" + item.matName +"=>"+item.matGrpName+"=>"+item.matDeptName+"</a>" )
				.appendTo( ul );
				
			};	
		});	
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>CARDIOLOGY TEMPLATE EDITOR</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="saveCardiologyTemplateeAction.do" method="post">			
					<table width="100%" border="0">
						<tr>
							<td width="100%">
                                <table width="100%">
									<tbody>									
										<tr>
										    <td align="right">Service Name <span class="mandatory">*</span></td>
											<td>
												<input type="text" size="25" class="input_field_mlarge validate[required]" name="serviceName" id="serviceName" style="text-transform:uppercase" />
												<input type="hidden" name="serviceId"  id="serviceId" />
												<input type="hidden" name="matGrpId"  id="matGrpId" />
												<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()" />
											</td>
										</tr>
									</tbody>
								</table >							
								<table id="editorTable" width="100%" >
									<tr>
										<td>
											<textarea name="editorData" id ="editorData" class="jqte-test" rows="12" cols="80"></textarea>
										</td>
									</tr>
								</table>
								<table width="100%">
									<tbody>
										<tr>
											<th class="tblFooters" align="right" colSpan="2">
					<%							if(request.getAttribute("buttonText")!=null){
													if(request.getAttribute("buttonText").equals("update")){%> 
														<!--<input type="button" value="View History" onClick="viewHistory()">-->
														<input id="update" name="update" type="submit"  value="Update" class="addPointerEvents" onclick="set('update');"/>
														<input type="button" id="reset" name="reset" value="Reset" onclick="resetResult('update');"/>
					<%								}
												}else{ %>
													<!-- <input type="submit" id="save" name="save" value="Save" onclick="set('saveTestParameter');checkParameterValues()"/> -->
													<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save')"/>
													<input type="button" id="reset" name="reset" value="Reset" onclick="resetResult('save');"/>
					                          <%}%>
												<input type="hidden" name="dispatch" id="dispatch"/>
												<input type="hidden" id="tempedId"  size="20" name="tempedId" value=""/>
												<input type="hidden" id="genDate"  name="genDate" value=""/>
					                            <input type="hidden" id="genTime"  name="genTime" value=""/>
					                            <input type="hidden" id="genBy"  name="genBy" value=""/>
												<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
											</th>  
										</tr>
									</tbody>
								</table>
							</td>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>
