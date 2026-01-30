<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.HsnGstMappingTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.HsnGstMappingTbl" scope="page" />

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
		%>
			
			    $(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");%>
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'HSN GST Mapping', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>
				loadValues();
			});
			function changeMandatoryIgst(value){
			 if ( (value >=1001) && (value <=1014)){
				$('.igst span').remove(); 
				$('#igst').removeClass("validate[required]");
				$('#igst').removeClass("<span class='mandatory'>*</span>");
				document.getElementById('igst').value="";
				document.getElementById('igst').disabled = true; 
				$('.sgst span').remove();				
				$('#sgst').addClass("validate[required]");	
				$('.sgst').append("<span class='mandatory'>*</span>");	
				$('.cgst span').remove();				
				$('#cgst').addClass("validate[required]");	
				$('.cgst').append("<span class='mandatory'>*</span>");
				
			}else {		
				$('.igst span').remove();				
				$('#igst').addClass("validate[required]");	
				$('.igst').append("<span class='mandatory'>*</span>");
				document.getElementById('igst').disabled = false; 
			}
			 var sgst = document.getElementById('sgst').value;
			 var cgst = document.getElementById('cgst').value;
			 sgst = sgst - 5;
			 if(sgst != null && sgst != "" && sgst > 0 && cgst != null && cgst != "" && cgst > 0){
				 if(sgst != cgst){
					 jQuery.blockUI({ 
				            theme:     true, 
				            title:    'HSN GST Mapping', 
				            message:  'CGST and SGST should be equal.', 
				            timeout:   2000 
				        });
					 document.getElementById('sgst').value = "";
					 document.getElementById('cgst').value = "";
				 }
			 }
			}
			function changeMandatoryCgstSgst(value){
			if ( (value >=1011) && (value <=1015)){
				$('.cgst span').remove();
				$('#cgst').removeClass("validate[required]");
				$('#cgst').removeClass("<span class='mandatory'>*</span>");
				document.getElementById('cgst').value="";
				$('.sgst span').remove();
				$('#sgst').removeClass("validate[required]");
				$('#sgst').removeClass("<span class='mandatory'>*</span>");			
				document.getElementById('sgst').value="";
				$('.igst span').remove();				
				$('#igst').addClass("validate[required]");	
				$('.igst').append("<span class='mandatory'>*</span>");
			}
			else{
				$('.cgst span').remove();				
				$('#cgst').addClass("validate[required]");	
				$('.cgst').append("<span class='mandatory'>*</span>");		
				$('.sgst span').remove();				
				$('#sgst').addClass("validate[required]");	
				$('.sgst').append("<span class='mandatory'>*</span>");	
			}
			}
			function removeAssignValidations() {
				$('#cgst').removeClass('validate[required]');
				$('#sgst').removeClass('validate[required]');
				$('#igst').removeClass('validate[required]');
			}	
					
			function loadValues(){
		<%		if(request.getAttribute("formBean")!=null){						
				 	bean =(HsnGstMappingTbl)request.getAttribute("formBean");%>
				<%	if(bean.getMasterHsnGroupTbl()!=null){%>
						$("select[name='hsnGrpId'] option[value='<%=bean.getMasterHsnGroupTbl().getHsnGrpId()%>']").attr("selected", true);
				<%	}else{%>
						$("select[name='hsnGrpId'] option[value='']").attr("selected", false);
				<%	} if(bean.getMasterSgstTaxTbl()!=null){%>
						$("select[name='sgst'] option[value='<%=bean.getMasterSgstTaxTbl().getGstTaxId()%>']").attr("selected", true);
						$('.sgst span').remove();				
						$('#sgst').addClass("validate[required]");	
						$('.sgst').append("<span class='mandatory'>*</span>");
				<%	}else{%>
						$("select[name='sgst'] option[value='']").attr("selected", true);
						$('.sgst span').remove();
						$('#sgst').removeClass("validate[required]");
						$('#sgst').removeClass("<span class='mandatory'>*</span>");
				<%	} if(bean.getMasterCgstTaxTbl()!=null){%>
						$("select[name='cgst'] option[value='<%=bean.getMasterCgstTaxTbl().getGstTaxId()%>']").attr("selected", true);
						$('.cgst span').remove();				
						$('#cgst').addClass("validate[required]");	
						$('.cgst').append("<span class='mandatory'>*</span>");
				<%	}else{%>
						$("select[name='cgst'] option[value='']").attr("selected", true);
						$('.cgst span').remove();
						$('#cgst').removeClass("validate[required]");
						$('#cgst').removeClass("<span class='mandatory'>*</span>");
				<%	} if(bean.getMasterIgstTaxTbl()!=null){%>
						$("select[name='igst'] option[value='<%=bean.getMasterIgstTaxTbl().getGstTaxId()%>']").attr("selected", true);
						$('.igst span').remove();				
						$('#igst').addClass("validate[required]");	
						$('.igst').append("<span class='mandatory'>*</span>");
				<%	}else{%>
						$("select[name='igst'] option[value='']").attr("selected", true);
						$('.igst span').remove(); 
						$('#igst').removeClass("validate[required]");
						$('#igst').removeClass("<span class='mandatory'>*</span>");
				<%	} if(bean.getHsnGstId()!=null && !bean.getHsnGstId().equals("")){ %>
                		document.getElementById("hsnGstId").value=	'<%=bean.getHsnGstId()%>';
				<%      }else{ %>
						document.getElementById("hsnGstId").value='';
				<%      } 
				}
					if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("update")){ %>
					
		    <%		}
				}%>
			}
			function resetAssignValidations(){
				location.reload()
				return false;
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>HSN GST Mapping</h3>   
				</div>
				<form  id="saveForm" name="saveForm" action="saveHSNGSTMappingAction.do" method="post">		
					<table width="100%">
						<tr>
							<td align="right">HSN Group<span class="mandatory">*</span></td>
							<td align="left">
									<select id="hsnGrpId" name="hsnGrpId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 	try {
						Hashtable ht		= 	util.getHsnGroupList();
						ArrayList listOfIds =	(ArrayList)ht.get("Ids");
						int id			=	0;
						String desc			=	"";
						if(listOfIds != null) {
							for(int i=0;i<listOfIds.size();i++) {
								id 			=	Integer.parseInt(listOfIds.get(i).toString());
								desc 		= 	ht.get(id).toString(); %>
								<option value="<%=id%>"><%=desc%></option>
					<%		  	}
						    }
						      } catch (Exception ex) {
							   ex.printStackTrace();
									}	%>
								</select>
								<input type="submit" id="search" name="search" value="Fetch Details" onclick="removeAssignValidations();set('search')"/>
							</td>
						</tr>
						<tr>
							<td align="right" class="cgst">CGST<span class="mandatory">*</span></td>
							<td align="left">
								<select name="cgst" id="cgst" class="input_field_mdropdown validate[required]" style="text-transform:uppercase" onChange="changeMandatoryIgst(this.value)" >	
									<option  value="">Select</option>
				    <%		try {
							Hashtable ht		= 	util.getGstTaxList("CGST");
							ArrayList listOfIds =	(ArrayList)ht.get("Ids");
							int id			=	0; 
							String desc			=	"";
							if(listOfIds != null) {
							int listOfIdsSize	=	listOfIds.size();
								for(int i=0;i<listOfIdsSize;i++) {
									id 						= 	Integer.parseInt(listOfIds.get(i).toString());
									desc 		= 	ht.get(id).toString();	%>
									<option value="<%=id%>"> <%=desc%></option>					 
					 <%				}
									  }
								  }catch(Exception ex) {
									ex.printStackTrace();
								} 	%>
								</select>
							</td>
						</tr>
						<tr>
						<td align="right" class="sgst">SGST<span class="mandatory">*</span></td>
						<td align="left">
							<select name="sgst" id="sgst" class="input_field_mdropdown validate[required]" style="text-transform:uppercase" onChange="changeMandatoryIgst(this.value)" >	
								<option  value="">Select</option>
					<%		try {
							Hashtable ht		= 	util.getGstTaxList("SGST");
							ArrayList listOfIds =	(ArrayList)ht.get("Ids");
							int id			=	0; 
							String desc			=	"";
							if(listOfIds != null) {
							int listOfIdsSize	=	listOfIds.size();
								for(int i=0;i<listOfIdsSize;i++) {
									id 						= 	Integer.parseInt(listOfIds.get(i).toString());
									desc 		= 	ht.get(id).toString();	%>
									<option value="<%=id%>"> <%=desc%></option>					 
					<%				}
										}
										}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">--OR--</td>
							<td align="right"></td>
						</tr>
						<tr>
							<td align="right" class="igst">IGST<span class="mandatory">*</span></td>
							<td align="left">
								<select name="igst" id="igst" class="input_field_mdropdown validate[required]" style="text-transform:uppercase" onChange="changeMandatoryCgstSgst(this.value)">	
									<option  value="">Select</option>					
					<%		try {
							Hashtable ht		= 	util.getGstTaxList("IGST");
							ArrayList listOfIds =	(ArrayList)ht.get("Ids");
							int id			=	0; 
							String desc			=	"";
							if(listOfIds != null) {
							int listOfIdsSize	=	listOfIds.size();
								for(int i=0;i<listOfIdsSize;i++) {
									id 						= 	Integer.parseInt(listOfIds.get(i).toString());
									desc 		= 	ht.get(id).toString();	%>
									<option value="<%=id%>"> <%=desc%></option>					 
					<%				}
										}
										}catch(Exception ex) {
										ex.printStackTrace();
					} 	%>
								</select>
							</td>
						</tr>	
						<tr>
							<th class="tblFooters" align="right" colspan="2">
							<%	if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){%>
									
										<input type="submit" name="update" value="Update" id="update" class="addPointerEvents" onclick="set('update')"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
							<%		}
								}else{%>
									<input type="submit" name="save" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input name="reset" type="reset" value="Reset" id="reset" onclick="resetAssignValidations();"/>
							<% 	}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="hsnGstId" id="hsnGstId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>		
				</form>
			</div>
		</div>
	</body> 