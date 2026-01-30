<%@page import="com.cgsl.neura.bean.PreDonorDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.DonorRegTbl"%>
<%@page import="com.cgsl.neura.bean.DonationDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.ScreeningDetailsTbl"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.ScreeningDetailsTbl" scope="page" />
<%	Utility util = Utility.getInstance();
	SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	DonationDetailsTbl donationBean = null;	
	ScreeningDetailsTbl screeningBean = null;
	String genBy = "";
	HttpSession session1							=	request.getSession(false);
	UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");	%>
	<head>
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
				var flag = $("#saveForm").validationEngine('validate');
				if(document.getElementById('hiv1').checked==true || document.getElementById('vdrl1').checked==true || document.getElementById('hbsAg1').checked==true || document.getElementById('antiHcv1').checked==true || document.getElementById('hbs1').checked==true || document.getElementById('malprst1').checked==true ){
					if (document.getElementById('ackType').value=="confirmed"){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Screening Result', 
							message:  'Acknowledgement Status Should Be Discard', 
							timeout:   2000 
							});
							return false;
					}else{
						if(flag){
							document.saveForm.dispatch.value=target;		
							$('#saveForm').trigger('submit');
						}
					}
				}else{
					if(flag){
						document.saveForm.dispatch.value=target;		
						$('#saveForm').trigger('submit');
					}
				}
			}				
			function loadValues() {
			 <%		if(request.getAttribute("donationBean") != null && !request.getAttribute("donationBean").equals("")) {
						donationBean = (DonationDetailsTbl)request.getAttribute("donationBean");
						String fName	=	"";
						String fName1	=	"";
						String lName	=	"";
						String lName1	=	"";
						String donorId	=	"";
						String predonorId	=	"";
						String dnrId = "";
						String age="";
						String gender="";
						String bloodGroup="";
						String donationId	=	"";%>
					<%	if(donationBean!=null){
							if(donationBean.getDonorRegTbl()!=null){%>
								document.getElementById("dnrId").innerHTML		=	'<%=donationBean.getDonorRegTbl().getDonorId()%>';
								document.getElementById("donorId").value		=	'<%=donationBean.getDonorRegTbl().getDonorId()%>';
						<%  } if(donationBean.getDonorRegTbl()!=null&&!donationBean.getDonorRegTbl().getFirstName().equals("")){ 
								fName =donationBean.getDonorRegTbl().getFirstName();
								fName1=fName.substring(0,1).toUpperCase()+fName.substring(1);
							}if(donationBean.getDonorRegTbl()!=null&&!donationBean.getDonorRegTbl().getLastName().equals("")){ 
								lName =donationBean.getDonorRegTbl().getLastName();
								lName1=lName.substring(0,1).toUpperCase()+lName.substring(1);
							}%>
							document.getElementById("dnrName1").innerHTML		=	'<%=fName1+"  "+lName1%>';
						<% 	if(donationBean.getDonorRegTbl()!=null){
								SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(donationBean.getDonorRegTbl().getDob()))%>';
						<%	}if(donationBean.getDonorRegTbl().getMasterGenderTbl()!=null){%>
								document.getElementById("gender").innerHTML		=	'<%=donationBean.getDonorRegTbl().getMasterGenderTbl().getGenderDesc()%>';
						<%	}if(donationBean.getDonorRegTbl().getMasterBloodGroupTbl()!=null){%>
									document.getElementById("bloodgroup").innerHTML		=	'<%=donationBean.getDonorRegTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
									$("select[name='bloodGrpType'] option[value='<%=donationBean.getDonorRegTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
									$("select[name='bloodGrpType'] option[value!='<%=donationBean.getDonorRegTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("disabled", true);
						<%	}else{%>
								$("select[name='bloodGrpType'] option[value='']").attr("disabled", true);
						<%  }if(donationBean.getPreDonorDetailsTbl()!=null){%>
								document.getElementById("preDonID").innerHTML		=	'<%=donationBean.getPreDonorDetailsTbl().getPreDonorId()%>';
								document.getElementById("preDonorId").value		=	'<%=donationBean.getPreDonorDetailsTbl().getPreDonorId()%>';	
						<%  }if(donationBean.getDonationId()!=null){%>
								document.getElementById("donationId").value		=	'<%=donationBean.getDonationId()%>';	
						<%  }if(donationBean.getDonorRegTbl().getDonorImage()!= null) {
								byte[] patIdCardImage;
								patIdCardImage=Base64.encodeBase64(donationBean.getDonorRegTbl().getDonorImage());%>
								document.getElementById('imagePath').style.display='block';
								createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
			<%				} else {
								if(donationBean.getDonorRegTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
									document.getElementById('imagePath').style.display='block';
									photoCard.setAttribute("src", "images/femaleImage.jpeg");
			<%					} else {%>
									document.getElementById('imagePath').style.display='block';
									photoCard.setAttribute("src", "images/maleImage.jpeg");
			<%					}		
							}
						}
				 	}else if(request.getAttribute("screeningBean") != null && !request.getAttribute("screeningBean").equals("")){
						screeningBean = (ScreeningDetailsTbl)request.getAttribute("screeningBean");
						String fName	=	"";
						String fName1	=	"";
						String lName	=	"";
						String lName1	=	"";
						String donorId	=	"";
						String predonorId	=	"";
						String dnrId = "";
						String age="";
						String gender="";
						String bloodGroup="";
						String donationId	=	"";
						String ackType	=	"";
						String bloodGrpType	=	"";%>
						<%	if(screeningBean!=null){
								if(screeningBean.getDonationDetailsTbl().getDonorRegTbl()!=null){%>
									document.getElementById("dnrId").innerHTML		=	'<%=screeningBean.getDonationDetailsTbl().getDonorRegTbl().getDonorId()%>';
									document.getElementById("donorId").value		=	'<%=screeningBean.getDonationDetailsTbl().getDonorRegTbl().getDonorId()%>';
							<%  } if(screeningBean.getDonationDetailsTbl().getDonorRegTbl()!=null&&!screeningBean.getDonationDetailsTbl().getDonorRegTbl().getFirstName().equals("")){ 
									fName =screeningBean.getDonationDetailsTbl().getDonorRegTbl().getFirstName();
									fName1=fName.substring(0,1).toUpperCase()+fName.substring(1);
								}if(screeningBean.getDonationDetailsTbl().getDonorRegTbl()!=null&&!screeningBean.getDonationDetailsTbl().getDonorRegTbl().getLastName().equals("")){ 
									lName =screeningBean.getDonationDetailsTbl().getDonorRegTbl().getLastName();
									lName1=lName.substring(0,1).toUpperCase()+lName.substring(1);
								}%>
								document.getElementById("dnrName1").innerHTML		=	'<%=fName1+"  "+lName1%>';
							<% 	if(screeningBean.getDonationDetailsTbl().getDonorRegTbl()!=null){
								SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(screeningBean.getDonationDetailsTbl().getDonorRegTbl().getDob()))%>';
							<%	}if(screeningBean.getDonationDetailsTbl().getDonorRegTbl().getMasterGenderTbl()!=null){%>
										document.getElementById("gender").innerHTML		=	'<%=screeningBean.getDonationDetailsTbl().getDonorRegTbl().getMasterGenderTbl().getGenderDesc()%>';
							<%	}if(screeningBean.getMasterBloodGroupTbl()!=null){%>
									document.getElementById("bloodgroup").innerHTML		=	'<%=screeningBean.getMasterBloodGroupTbl().getBloodGroupDesc()%>';
									$("select[name='bloodGrpType'] option[value='<%=screeningBean.getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
							<%	}else{%>
									$("select[name='bloodGrpType'] option[value='']").attr("selected", true);
							<%  }if(screeningBean.getDonationDetailsTbl().getPreDonorDetailsTbl()!=null){%>
									document.getElementById("preDonID").innerHTML		=	'<%=screeningBean.getDonationDetailsTbl().getPreDonorDetailsTbl().getPreDonorId()%>';
									document.getElementById("preDonorId").value		=	'<%=screeningBean.getDonationDetailsTbl().getPreDonorDetailsTbl().getPreDonorId()%>';	
							<%  }if(screeningBean.getDonationDetailsTbl().getDonationId()!=null){%>
									document.getElementById("donationId").value		=	'<%=screeningBean.getDonationDetailsTbl().getDonationId()%>';	
							<%  }if(screeningBean.getSampleAckStatus()!=null){%>
									document.getElementById("ackType").value		=	'<%=screeningBean.getSampleAckStatus()%>';
									<%if(screeningBean.getSampleAckStatus().equals("discard")){%>
										document.getElementById('discardReasonLbl').style.display="table-cell";
										document.getElementById('discardReasonTxt').style.display="table-cell";
										document.getElementById("discardReason").value ='<%=screeningBean.getDiscardReason()%>';
									<%}%>
							<%  }if(screeningBean.getHiv()!=null && screeningBean.getHiv().equalsIgnoreCase("yes")){%>
									document.getElementById("hiv1").click();
							<%  }else if(screeningBean.getHiv()!=null && screeningBean.getHiv().equalsIgnoreCase("borderLine")){%>
									document.getElementById("hiv2").click();
							<%	}else if(screeningBean.getHiv()!=null && screeningBean.getHiv().equalsIgnoreCase("no")){%>
									document.getElementById("hiv3").click();
							<%	}if(screeningBean.getHbs()!=null && screeningBean.getHbs().equalsIgnoreCase("yes")){%>
									document.getElementById("hbs1").click();
							<%  }else if(screeningBean.getHbs()!=null && screeningBean.getHbs().equalsIgnoreCase("borderLine")){%>
									document.getElementById("hbs2").click();
							<%	}else if(screeningBean.getHbs()!=null && screeningBean.getHbs().equalsIgnoreCase("no")){%>
									document.getElementById("hbs3").click();
							<%	}if(screeningBean.getHbsag()!=null && screeningBean.getHbsag().equalsIgnoreCase("yes")){%>
									document.getElementById("hbsAg1").click();
							<%  }else if(screeningBean.getHbsag()!=null && screeningBean.getHbsag().equalsIgnoreCase("borderLine")){%>
									document.getElementById("hbsAg2").click();
							<%	}else if(screeningBean.getHbsag()!=null && screeningBean.getHbsag().equalsIgnoreCase("no")){%>
									document.getElementById("hbsAg3").click();
							<%	}if(screeningBean.getHcv()!=null && screeningBean.getHcv().equalsIgnoreCase("yes")){%>
									document.getElementById("antiHcv1").click();
							<%  }else if(screeningBean.getHcv()!=null && screeningBean.getHcv().equalsIgnoreCase("borderLine")){%>
									document.getElementById("antiHcv2").click();
							<%	}else if(screeningBean.getHcv()!=null && screeningBean.getHcv().equalsIgnoreCase("no")){%>
									document.getElementById("antiHcv3").click();
							<%	}if(screeningBean.getVdrl()!=null && screeningBean.getVdrl().equalsIgnoreCase("yes")){%>
									document.getElementById("vdrl1").click();
							<%  }else if(screeningBean.getVdrl()!=null && screeningBean.getVdrl().equalsIgnoreCase("borderLine")){%>
									document.getElementById("vdrl2").click();
							<%	}else if(screeningBean.getVdrl()!=null && screeningBean.getVdrl().equalsIgnoreCase("no")){%>
									document.getElementById("vdrl3").click();
							<%	}if(screeningBean.getMp()!=null && screeningBean.getMp().equalsIgnoreCase("yes")){%>
									document.getElementById("malprst1").click();
							<%  }else if(screeningBean.getMp()!=null && screeningBean.getMp().equalsIgnoreCase("borderLine")){%>
									document.getElementById("malprst2").click();
							<%	}else if(screeningBean.getMp()!=null && screeningBean.getMp().equalsIgnoreCase("no")){%>
									document.getElementById("malprst3").click();
							<%	}if(screeningBean.getScreenId()!=null){%>
									document.getElementById("screenId").value		=	'<%=screeningBean.getScreenId()%>';	
							<%  }if(screeningBean.getGeneratedBy()!=null){%>
									document.getElementById("genBy").value		=	'<%=screeningBean.getGeneratedBy()%>';	
							<%  }if(screeningBean.getGeneratedDate()!=null){%>
									document.getElementById("genDate").value		=	'<%=sdf.format(screeningBean.getGeneratedDate())%>';	
							<%  }if(screeningBean.getGeneratedTime()!=null){%>
									document.getElementById("genTime").value		=	'<%=(sdft.format(screeningBean.getGeneratedTime()))%>';	
							<%  }if(screeningBean.getDonationDetailsTbl().getDonorRegTbl().getDonorImage()!= null) {
									byte[] patIdCardImage;
									patIdCardImage=Base64.encodeBase64(screeningBean.getDonationDetailsTbl().getDonorRegTbl().getDonorImage());%>
									document.getElementById('imagePath').style.display='block';
									createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
							<%	} else {
									if(screeningBean.getDonationDetailsTbl().getDonorRegTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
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
								window.opener.oTable3.fnDraw();
								window.close();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.opener.oTable3.fnDraw();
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
            <form id="saveForm" name="saveForm" action="screeningDetailsAction.do" method="post">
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
											<h3>Record Screening Results</h3>    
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
												 if(form.getMasterBloodGroupTbl() != null) {
													bloodGroupId		=	form.getMasterBloodGroupTbl().getBloodGroupId(); 
												}
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==bloodGroupId){ %>
													<option selected="true" value="<%=id%>" > <%=desc%></option>
												<%  	}	else {  %>
													   <option value="<%=id%>" > <%=desc%></option>
												 <%     }	
												 } 
												 }catch(Exception ex){ex.printStackTrace();} %>
										</select>
										</td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
									<tr>
									</tr>
									<tr>
										<td  width="25%" align="right"> HIV </td>
										<td  width="25%">
											<input type="radio" name="hiv" id="hiv1" value="yes" >Reactive
											<!--<input type="radio" name="hiv" id="hiv2" value="borderLine" >BorderLine-->
											<input type="radio" name="hiv" id="hiv3" value="no" checked >Non-Reactive
										</td>
										
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
										<td width="25%" align="right"> VDRL </td>
										<td width="25%">
											<input type="radio" name="vdrl" id="vdrl1" value="yes" >Reactive
											<!--<input type="radio" name="vdrl" id="vdrl2" value="borderLine" >BorderLine-->
											<input type="radio" name="vdrl" id="vdrl3" value="no" checked >Non-Reactive
										</td>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
										<td width="25%" align="right"> HBsAg </td>
										<td width="25%">
											<input type="radio" name="hbsAg" id="hbsAg1" value="yes" >Positive
											<!--<input type="radio" name="hbsAg" id="hbsAg2" value="borderLine" >BorderLine-->
											<input type="radio" name="hbsAg" id="hbsAg3" value="no" checked >Negative
										</td>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
										<td width="25%" align="right"> Anti HCV </td>
										<td width="25%">
											<input type="radio" name="antiHcv" id="antiHcv1" value="yes" >Positive
											<!--<input type="radio" name="antiHcv" id="antiHcv2" value="borderLine" >BorderLine-->
											<input type="radio" name="antiHcv" id="antiHcv3" value="no" checked >Negative
										</td>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
										<td width="25%" align="right"> HBS </td>
										<td width="25%">
											<input type="radio" name="hbs" id="hbs1" value="yes" >Positive
											<!--<input type="radio" name="hbs" id="hbs2" value="borderLine" >BorderLine-->
											<input type="radio" name="hbs" id="hbs3" value="no" checked >Negative
										</td>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr>
									<tr>
									</tr><tr>
									</tr>
									<tr>
										<td width="25%" align="right"> Malarial Parasites </td>
										<td width="25%">
											<input type="radio" name="malprst" id="malprst1" value="yes" >Found  
											<!--<input type="radio" name="malprst" id="malprst2" value="borderLine" >BorderLine-->
											<input type="radio" name="malprst" id="malprst3" value="no" checked >Not-Found
										</td>
									</tr>
									<tr>
									</tr><tr>
									</tr><tr>
									</tr>
									<tr><tr>
									</tr><tr>
									</tr>
										<td align="center" > Sample Acknowledgement Status <span class="mandatory">*</span></td>
										<td>
										<select name="ackType" id="ackType" class="input_field_mdropdown validate[required]" onChange="rejected(this.value)" >
											<option  value="">Select</option>
											<option value="confirmed">Confirmed</option>
											<option value="discard">Discard</option>
										</select>
										<td   align="center" id="discardReasonLbl" style="display:none" >Discard Reason <span class="mandatory">*</span></td>
										<td  id="discardReasonTxt" style="display:none"> <textarea id="discardReason" name="discardReason" rows="3" cols="25" class="validate[required]"></textarea> </td>
										</td>
									</tr>
									<tr>
										<td></td>
										<td></td>
										<th class="tblFooters" align="right" colspan="2"> 
				<%							if(request.getAttribute("buttonText")!=null) {	
												if(request.getAttribute("buttonText").equals("close")) {   	%>
													<!--<input type="submit" name="update" id="update" value="Update" onClick="set('screeningDetailsUpdate');">-->
													<input type="button"  name="close" id="close" value="Close" onclick="closeWindow()" />					     		
				<%									}
											}else {	  %>
												<input type="button" name="save" id="save" value="Save" onClick="set('screeningDetailsSave');">
				<%	 						}  	%>
											<input type="hidden" name="dispatch" id="dispatch">
											<input type="hidden" name="donationId" id="donationId"/>
											<input type="hidden" name="screenId" id="screenId"/>
											<input type="hidden" name="status" id="status" value="Screened"/>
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