<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.utility.Utility" %>
<%@page import="com.cgsl.neura.bean.MasterBedTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterBedTbl" scope="page" />
<%Utility util=Utility.getInstance();%>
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
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function viewHistory()  {
				var value=document.getElementById('bedId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Bed Code&id='+value+'&tbl=master_bed_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			function set(target)  {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
			}
			function loadValues(){
				<%	if(request.getAttribute("FormBean")!=null){
							bean =(MasterBedTbl)request.getAttribute("FormBean");;
						}if(bean.getBedCode()!=null){ %>
						$("#bedCode").val('<%=bean.getBedCode()%>');
						$("#bedId").val('<%=bean.getBedId()%>');
						$("select[name='nursingCategoryAssgnId'] option[value='<%=bean.getNursingCategoryTbl().getNursingCategoryAssgnId()%>']").attr("selected", true);
				    <%	}if(bean.getBedName()!=null){ %>
						$("#bedName").val('<%=bean.getBedName()%>');
					<%	} if(request.getAttribute("buttonText")!=null){	
							if(request.getAttribute("buttonText").equals("update")){ 
								%>	
								document.getElementById("bedCode").readOnly	= true;
					<%		}
						} 	%>
				}
			
			$(document).ready(function(){
				 // binds form submission and fields to the validation engine
				 $("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				 <%	String locStatus = "";
					if(request.getAttribute("status")!=null){
						locStatus =(String)request.getAttribute("status"); 
					}if(locStatus != null && !locStatus.isEmpty()) {%>
						jQuery.blockUI( { 
						theme:     true, 
						title:    'BED', 
						message:  '<%=locStatus%>', 
						timeout:   2000 
					});
				<%	} %>
				 loadValues();
			});
			
			function Validate(event) {
                                var regex = new RegExp("[a-z A-Z 0-9-_/]");
                                var key = String.fromCharCode(event.charCode ? event.which : event.charCode);
                                if (!regex.test(key)) {
                                        event.preventDefault();
                                        return false;
                                }
                        }

		</script>
	</head>
	<body>
<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Bed</h3>    
            </div>	
		<form id="saveForm" name="saveForm" method="post" action="bedAction.do">
			<table width="100%" border="0">				
				<tr>
					<td align="right" width="50%">Bed Code <span class="mandatory"> *</span></td>
					<td><input type="text" id="bedCode" name="bedCode" style="text-transform:uppercase"  onkeypress="return Validate(event);" class="input_field_medium validate[required]" maxlength="10"/></td> 
				</tr>
				<tr>
					<td align="right">Bed Name<span class="mandatory"> *</span></td>
					<td><input type="text" id="bedName" name="bedName" style="text-transform:uppercase" onkeypress="return Validate(event);" class="input_field_medium validate[required]" maxlength="10" /> </td> 
				</tr>
				<tr >
					<td align=right>Nursing Station Category<span class="mandatory">*</span></td>
					<td align="left" >
						<select name="nursingCategoryAssgnId" id="nursingCategoryAssgnId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
							<option value="">Select</option>
							<% try{
								Hashtable ht= util.getNursingStationCategoryList();
								ArrayList listOfIds =(ArrayList)ht.get("Ids");
								int id=0; String desc="";int contId=0;
								//int id=0; int contId=0;
								if(listOfIds!=null){
									for(int i=0;i< listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();%>
										<option value="<%=id%>"><%=desc%></option>
						<% 			} 
								}
							}catch(Exception ex){}%>
						</select>
					</td>
				</tr>
				<tr>
					<td class="tblFooters" align="right" colspan="2">
					 <%if(request.getAttribute("buttonText")!=null){	
						  if(request.getAttribute("buttonText").equals("update")) { %>
						  	<input type="button" value="View History" onClick="viewHistory()">
							<input name="update" type="submit" value="Update" class="addPointerEvents" id="update" onclick="set('updateBed');"/>
							<input name="reset" type="button" value="Reset" id="reset" onclick="loadValues();"/>
					 <%}
					   } else { %>
						<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('saveBed');"/>
						<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% }  %>
					<input type="hidden" name="dispatch" id="dispatch"/> </td>
					<input type="hidden" id="bedId" name="bedId" />
				 	<input type="hidden" name="genBy" id="genBy"/>
					<input type="hidden" name="genDate" id="genDate"/>
					<input type="hidden" name="genTime" id="genTime"/> 
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				</tr>
			</table>
		</form>
		</div>
		</div>
	</body>