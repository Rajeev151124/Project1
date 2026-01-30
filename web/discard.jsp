<%@page import="com.cgsl.neura.bean.PreDonorDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.DonorRegTbl"%>
<%@page import="com.cgsl.neura.bean.DonationDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.BbComponentSplittingTbl"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.BbComponentSplittingTbl" scope="page" />
<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	DonationDetailsTbl donationBean = null;	
	BbComponentSplittingTbl componentBean = null;
	String genBy = "";
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");	%>
	<head>
		<style>
			.pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">		
		<script src="autocompleteManager/cgslJquery.js"></script>
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		
		<script type="text/javascript" src="js/jquery-tCGSL.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/jquery-tCGSL.css">
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
			
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			

			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}				
			function loadValues() {
			 <%		if(request.getAttribute("componentBean") != null && !request.getAttribute("componentBean").equals("")){
						componentBean = (BbComponentSplittingTbl)request.getAttribute("componentBean");
						String fName	=	"";
						String lName	=	"";
						String donorId	=	"";
						String predonorId	=	"";
						String dnrId = "";
						String age="";
						String gender="";
						String bloodGroup="";
						String donationId	=	"";
						String ackType	=	"";
						String bloodGrpType	=	"";%>
						<%	if(componentBean!=null){
								if(componentBean.getDonationDetailsTbl().getDonorRegTbl()!=null){%>
									document.getElementById("dnrId").innerHTML		=	'<%=componentBean.getDonationDetailsTbl().getDonorRegTbl().getDonorId()%>';
									document.getElementById("donorId").value		=	'<%=componentBean.getDonationDetailsTbl().getDonorRegTbl().getDonorId()%>';
							<%  } if(componentBean.getDonationDetailsTbl().getDonorRegTbl()!=null){ 
									fName =componentBean.getDonationDetailsTbl().getDonorRegTbl().getFirstName();
								}if(componentBean.getDonationDetailsTbl().getDonorRegTbl()!=null){ 
									lName =componentBean.getDonationDetailsTbl().getDonorRegTbl().getLastName();
								}%>
								document.getElementById("dnrName1").innerHTML		=	'<%=fName+"  "+lName%>';
							<% 	if(componentBean.getDonationDetailsTbl().getDonorRegTbl()!=null){
								SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(componentBean.getDonationDetailsTbl().getDonorRegTbl().getDob()))%>';
							<%	}if(componentBean.getDonationDetailsTbl().getDonorRegTbl().getMasterGenderTbl()!=null){%>
										document.getElementById("gender").innerHTML		=	'<%=componentBean.getDonationDetailsTbl().getDonorRegTbl().getMasterGenderTbl().getGenderDesc()%>';
							<%	}if(componentBean.getDonationDetailsTbl().getMasterBloodGroupTbl()!=null){%>
									document.getElementById("bloodgroup").innerHTML		=	'<%=componentBean.getDonationDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
									$("select[name='bloodGrpType'] option[value='<%=componentBean.getDonationDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
									$("select[name='bloodGrpType'] option[value!='<%=componentBean.getDonationDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("disabled", true);
							<%	}else{%>
									$("select[name='bloodGrpType'] option[value='']").attr("selected", true);
							<%  }if(componentBean.getDonationDetailsTbl().getPreDonorDetailsTbl()!=null){%>
									document.getElementById("preDonID").innerHTML		=	'<%=componentBean.getDonationDetailsTbl().getPreDonorDetailsTbl().getPreDonorId()%>';
									document.getElementById("preDonorId").value		=	'<%=componentBean.getDonationDetailsTbl().getPreDonorDetailsTbl().getPreDonorId()%>';
									document.getElementById("bagNumber").value		=	'<%=componentBean.getDonationDetailsTbl().getPreDonorDetailsTbl().getPreDonorId()%>';
							<%  }if(componentBean.getDonationDetailsTbl().getDonationId()!=null){%>
									document.getElementById("donationId").value		=	'<%=componentBean.getDonationDetailsTbl().getDonationId()%>';	
							<%  }if(componentBean.getCompSplitId()!=null){%>
									document.getElementById("componentId").value		=	'<%=componentBean.getCompSplitId()%>';	
							<%  }if(componentBean.getMsMatServiceHeaderSpTbl()!=null){%>
									document.getElementById("typeOfComponent").value		=	'<%=componentBean.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>';	
							<%  }if(componentBean.getDiscardReason()!=null){%>
									document.getElementById("discardReason").value		=	'<%=componentBean.getDiscardReason()%>';	
							<%  }if(componentBean.getGeneratedBy()!=null){%>
									document.getElementById("genBy").value		=	'<%=componentBean.getGeneratedBy()%>';	
							<%  }if(componentBean.getGeneratedDate()!=null){%>
									document.getElementById("genDate").value		=	'<%=sdf.format(componentBean.getGeneratedDate())%>';	
							<%  }if(componentBean.getGeneratedTime()!=null){%>
									document.getElementById("genTime").value		=	'<%=(sdft.format(componentBean.getGeneratedTime()))%>';	
							<%  }if(componentBean.getDonationDetailsTbl().getDonorRegTbl().getDonorImage()!= null) {
									byte[] patIdCardImage;
									patIdCardImage=Base64.encodeBase64(componentBean.getDonationDetailsTbl().getDonorRegTbl().getDonorImage());%>
									document.getElementById('imagePath').style.display='block';
									createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
							<%	} else {
									if(componentBean.getDonationDetailsTbl().getDonorRegTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
										document.getElementById('imagePath').style.display='block';
										photoCard.setAttribute("src", "images/femaleImage.jpeg");
							<%		} else {%>
										document.getElementById('imagePath').style.display='block';
										photoCard.setAttribute("src", "images/maleImage.jpeg");
								<%	}		
								}%>
						<%}
				}%>
			}
	
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			} 
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status1 	=	(String) request.getAttribute("status");   	%>
					$('<div></div>').appendTo('body').html('<div><h5><%=status1%></h5></div>').dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							Ok: function () {
								$(this).dialog("close");
								window.close();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.close();
						}
					});
		<%		}%>		
				loadValues();
				$('.jqte-test').jqte();
			});
			function closeWindow(){
				window.close();
			}
			function rejected(target){
				if(target=='discard'){
					document.getElementById('discardReasonLbl').style.display="table-cell";
					document.getElementById('discardReasonTxt').style.display="table-cell";
				}else{
					document.getElementById('discardReasonLbl').style.display="none";
					document.getElementById('discardReasonTxt').style.display="none";
				}
				
			}
		
		</script>		
	</head>
	<body>	
	<div id="content">            
            <div id="wrapper1">
            <form id="saveForm" name="saveForm" action="discardAction.do" method="post">
				<table width="100%" border="1">
					<tr width="100%">
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="15%">Donor Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dnrName1" name="dnrName1" ></label></strong></td>
										<td width="15%">Donor ID</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dnrId" name="dnrId"></label></strong></td>
										<td width="20%" rowspan="5" align="right"><div style="display:none;padding-top: 6px;" id="imagePath" ><img id="photoCard" width="80" height="80"></div></td>
									</tr>
									<tr>
										<td>Age</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years"></label></strong></td>
										<td>PreDonation ID</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="preDonID" name="preDonID"></label></strong></td>
										<td></td>
									</tr>
									<tr>
										<td>Gender </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender"></label></strong></td>
										<td>Blood Group</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="bloodgroup" name="bloodgroup"></label></strong></td>
										<td></td>
									</tr>
								</table>
							</div>
						</td>
					</tr>
					<tr width="100%">
						<td>
							<table>
								<tr>
									<td>
										<div style="" id="titletxt">
											<h3>Discard Screen</h3>    
										</div>
									</td>
								</tr>
							
									<tr>
										<td align="right" > Donor ID<span class="mandatory">*</span></td>
										<td><input type="text" id="donorId" name="donorId" class="input_field_medium validate[required]" maxlength="40" readonly /></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Unit Number<span class="mandatory">*</span></td>
										<td><input type="text" id="preDonorId" name="preDonorId"  class="input_field_medium validate[required]" maxlength="40" readonly/></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Bag Number<span class="mandatory">*</span></td>
										<td><input type="text" id="bagNumber" name="bagNumber"  class="input_field_medium validate[required]" maxlength="40" readonly/></td>
										<td></td>
										<td></td>
									</tr>									
									<tr>
										<td  width="25%" align="right"> Blood Group/RH Type <span class="mandatory">*</span></td>
										<td  width="25%">
										<select name="bloodGrpType" id="bloodGrpType" class="input_field_mdropdown validate[required]">
											<option  value="">Select</option>
											<% try{
												Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												Integer id=0;
												String desc="";
												int bloodGroupId=0;
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();%>
													<option value="<%=id%>" > <%=desc%></option>
												<%  	}	 %>
													  
												 	
												 
												<% }catch(Exception ex){ex.printStackTrace();} %>
										</select>
										</td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Type Of Component<span class="mandatory">*</span></td>
										<td><input type="text" id="typeOfComponent" name="typeOfComponent"  class="input_field_medium validate[required]" maxlength="40" readonly/></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
										<td align="right" > Reason For Discard<span class="mandatory">*</span></td>
										<td> <textarea id="discardReason" name="discardReason" rows="3" cols="25" class="validate[required]"></textarea> </td>
										<td></td>
										<td></td>
									</tr>
									<tr>
									</tr>
					</tr>
									</tr>
									<tr>
										<td></td>
										<td></td>
										<th class="tblFooters" align="right" colspan="2"> 
												<input type="submit" class="addPointerEvents" name="save" id="save" value="Save" onClick="set('discard');">
											<input type="hidden" name="dispatch" id="dispatch">
											<input type="hidden" name="donationId" id="donationId"/>
											<input type="hidden" name="componentId" id="componentId"/>
											<input type="hidden" name="status" id="status" value="discard"/>
											<input type="hidden" id="genDate"  name="genDate" value=""/>
											<input type="hidden" id="genTime"  name="genTime" value=""/>
											<input type="hidden" id="genBy"  name="genBy" value=""/>
											<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										</th>
									</tr>
							</table>
							
						</td>
					</tr>
				</table>
			</form>
        </div>		
	</body>