<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MsCustomerSpTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.InsuranceCoverAddressTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.InsuranceCoverAddressTbl" scope="page" />
<% Utility util = Utility.getInstance();
 SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");%>
<html>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Insurance Cover Address ::..</title>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
	    <script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value=target;
				
			}
			function loadValues() {
			<%	if(request.getAttribute("formBean") != null) {
					form =(InsuranceCoverAddressTbl)request.getAttribute("formBean"); %>
			<%    	if(form.getMsCustomerSpTbl()!=null && form.getMsCustomerSpTbl().getCustomerSpCode()!=null ){%>
						document.getElementById("payerPlan1").value	   	= '<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>';
						//$("#payerPlan1 option[value='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("selected",true);
						$("#payerPlan1 option[value!='<%=form.getMsCustomerSpTbl().getCustomerSpCode()%>']").attr("disabled","disabled");
			<%		}   if(form.getInsuranceCoverAddress() != null) {         
                       String templeDataResult=form.getInsuranceCoverAddress().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("\"", "").replaceAll("\'", "");
                                                        %>
                                                var erAddress= '<%=templeDataResult%>';
                                                var ss2="'";  												
                                                while(erAddress.indexOf('>>111>>') != -1){
                                                        erAddress = erAddress.replace('>>111>>',ss2 );
                                                }
												while(erAddress.indexOf('<br/>') != -1){
                                                        erAddress = erAddress.replace('<br/>','\n' );
                                                }
                                                document.getElementById("address").value = erAddress;
                        <%                }else{%>
                                                $('#templeDataResult').val('');
						<% 		}if (form.getGeneratedDate()!=null){%>	
						document.getElementById("genDate").value		=	'<%=sdf.format(form.getGeneratedDate())%>';
			<% 		}else{ %>
		                 document.getElementById("genDate").value='';
            <% 		}if (form.getInsuranceCoverId()!=null){%>	
		                 document.getElementById("InsuranceCoverId").value		=	'<%=form.getInsuranceCoverId()%>';
            <% 		}else{ %>
                       document.getElementById("InsuranceCoverId").value='';
			<% 		}if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
					    document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
		    <%      }else{ %>
					    document.getElementById("genBy").value='';
		    <%      }
				}  %>
		}  
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    '', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			function selfValidate(cg) {
				if(cg != "") {
					getPayerPlan(cg,'payerPlan1');
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Episode', 
						message:  'Please Select Customer Group', 
						timeout:   2000 
					});
					document.getElementById('customerGroup1').value		=	"";
					return false;
				}
				return true;
			}
		</script>
	</head>
	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Insurance Cover Address</h3> 
				</div>
				<form  id="saveForm" name="saveForm" action="saveInsuranceCoverAddressAction.do" method="post">
					<table width="100%">
							<tr>
									<td align="right">Customer Code<span class="mandatory">*</span></td>
									<td align="left">
									<select  name="payerPlan1" id="payerPlan1" style="text-transform:uppercase" class="input_field_sdropdown validate[required]">
									           <option value="">Select</option>
									   <%	 	try{
														Hashtable ht		= 	util.getPayerList();
														ArrayList listOfIds =	(ArrayList)ht.get("Ids");
														String  id			=	"";
														String desc			=	"";
														if(listOfIds != null) {
															for(int i=0;i<listOfIds.size();i++) {
																id 			= 	listOfIds.get(i).toString();
																desc 		= 	ht.get(id).toString();	%>
																	<option  value="<%=id%>"> <%=desc%></option>
															<%}
														}
													} catch(Exception ex) {
														ex.printStackTrace();
													} 	%>
									</select>        
									</td>
						    </tr>
						<tr>
						   <td width="50%" align="right">Insurance Cover Address<span class="mandatory">*</span></td>
						   <td><textarea required name="address" id="address" rows="6" style="text-transform:uppercase" cols="35"></textarea></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
		<%							}
								}else {   	%>
								<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('saveInsuranceAddress');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="InsuranceCoverId" id="InsuranceCoverId"/> 
								<input type="hidden" id="genDate"  name="genDate" value=""/>
					            <input type="hidden" id="genTime"  name="genTime" value=""/>
					            <input type="hidden" id="genBy"  name="genBy" value=""/>  
							</th>    
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>
</html>