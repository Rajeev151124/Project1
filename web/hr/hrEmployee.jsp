<%@page import="com.cgsl.neura.hrBean.EmployeeContactDetailsTbl"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.hrBean.EmployeeQualDetailsTbl" %>
<%@ page import="com.cgsl.neura.hrBean.EmployeeProfDetailsTbl" %>
<%@ page import="com.cgsl.neura.hrBean.EmployeeExpDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import=" java.lang.Math" %>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.hrBean.EmployeePersonalDetailsTbl" %>
<%@ page import="com.cgsl.neura.hrBean.EmployeeFamilyMemberDependentsTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<jsp:useBean id="saveForm" class="com.cgsl.neura.hrBean.EmployeeProfDetailsTbl" scope="page" />
<jsp:useBean id="form" class="com.cgsl.neura.hrBean.EmployeeContactDetailsTbl" scope="page" />
<jsp:useBean id="dutyForm" class="com.cgsl.neura.hrBean.DutyRoasterTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />
<jsp:useBean id="famform" class="com.cgsl.neura.hrBean.EmployeeFamilyMemberDependentsTbl" scope="page" />
<jsp:useBean id="empperform" class="com.cgsl.neura.hrBean.EmployeePersonalDetailsTbl" scope="page" />
<jsp:useBean id="quaform" class="com.cgsl.neura.hrBean.EmployeeQualDetailsTbl" scope="page" />
<jsp:useBean id="expform" class="com.cgsl.neura.hrBean.EmployeeExpDetailsTbl" scope="page" />

<% HrUtility util = HrUtility.getInstance(); 
Utility util1 = Utility.getInstance();
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   ArrayList list	=	new ArrayList();
   ArrayList salesList	=	new ArrayList();
   String storeDesc="";
   String patId="";
   String fromDate1 = "";
   String toDate1 = "";
	if(request.getAttribute("consumptionList")!=null){
		list	=	(ArrayList)request.getAttribute("consumptionList");
	}
	if(request.getAttribute("saleMaterialList")!=null){
		salesList	=	(ArrayList)request.getAttribute("saleMaterialList");
	}
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	String docName="";
	String docTest="";
	String docTest1="";	
   %>

<html>
	<head>
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/hrEmployee.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javaScript" src="js/ajax.js"></script>
			
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		</style>
		<script>
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$("#quaForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$("#expForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$("#contForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$("#dutyForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});// for non ajax calls
				$("#perForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				getQualificationDts();
				getContDtlsOfEmp();
				getExperinceDts();
				getPersonalDts();

				<%	if(request.getAttribute("saleMaterialList")!=null){
						if(request.getAttribute("patientId")!=null){
							patId = (String)request.getAttribute("patientId");
						}
						if(request.getAttribute("fromDate")!=null){
							fromDate1 = (String)request.getAttribute("fromDate");
						}
						if(request.getAttribute("toDate")!=null){
							toDate1 = (String)request.getAttribute("toDate");
						}%>
						$('#patientId').val('<%=patId%>');
						$('#frmDate').val('<%=fromDate1%>');
						$('#toDate').val('<%=toDate1%>');
						getSalesMaterialData();
						document.getElementById('saleTbl').style.display	=	"table";
				<%	}%>
			});
			function set(target){
				document.searchForm.dispatch.value	=	target;
			}
			function getPhotoValue(phaotoId){
					document.getElementById('photVal').value=phaotoId;
			}
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Employee Master</h3>
				</div> 
				<div class="webfx-main-body">
					<!-- begin tab pane -->
					<div class="tab-pane" id="article-tab">
						<script type="text/javascript">
							tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
						</script>
						<!--  BEGIN OF Professional Search TAB -->
					    <form name="saveForm" id="saveForm"  method="post" action="saveHrEmployee.do" enctype="multipart/form-data">
							<div class="tab-page" id="usage-page" >
								<h2 id="tab1" class="tab">Professional Details</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "usage-page" ) );
								</script>
								<script>
									$(function() {
										$('#frmDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   $('#toDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   $('#doj').datepicker({ 
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });

										$('#endDt').datepicker({ 
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   $('#doc').datepicker({ 
										    minDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+100"
									   });
									   $('#doresign').datepicker({ 
											//maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "100"
									   });
									   $('#increment').datepicker({ 
											minDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true
										});
								   });
								   function set(target){
									   var flag =$("#saveForm").validationEngine('validate');
									   if(flag){
										  document.saveForm.dispatch.value=target;
										  document.saveForm.submit();
									  }else{
										  return false;
									  }
								   }
								   function getEmpDetails()
									{
										var url="employeeSFS.jsp";
										window.open(url,'123','width=850,height=650');
									}
								   
								   function ProfessionalReset() {
                                         document.getElementById("empId").value		    =	"";
										 document.getElementById("empFirstName").value	=	"";
										 document.getElementById("middleName").value	=	"";
										 document.getElementById("empLastName").value	=	"";
										 document.getElementById("panCard").value	    =	"";
										 document.getElementById("bankAccount").value   =	"";
										 document.getElementById("branch").value        =	"";
										 document.getElementById("isfc").value		    =	"";
										 document.getElementById("postalCode").value    =	"";
										 document.getElementById("doj").value		    =	"";
										 document.getElementById("doc").value		    =	"";
										 document.getElementById("mail").value		    =	"";
										 document.getElementById("toDate").value	    =	"";
										 document.getElementById("pfNo").value		    =	"";
										 document.getElementById("empstatus").value		=	"active";
										 document.getElementById("emptype").value	    =	"";
										 document.getElementById("actionType").value	=	"";
										 document.getElementById("desigination").value	=	"";
										 document.getElementById("department").value	=	"";
										 document.getElementById("position").value	    =	"";
										 document.getElementById("title").value		    =	"";	
										 document.getElementById("file").value		    =	"";
										 document.getElementById("company").value		=	"";
										 document.getElementById("doresign").value	    =	"";
										 document.getElementById("reportManager").value	=	"";
										 document.getElementById("uan").value			=	"";
										 document.getElementById("increment").value			=	"";
										document.getElementById('imagePath').style.display='none';
							   }
								   
								   
								   function getEmployeeSearchSFS(employeeId){
										  if(employeeId!=""){
											   if(employeeId[20]!="Active"){//In Active
												    if(employeeId[0]!=null){
											 	      document.getElementById("empId").value=employeeId[0];
											 	      document.getElementById("empId").disabled = false;
											 	      document.getElementById("empId").readOnly = true;
											        }if(employeeId[1]!=null){
												       $("#empFirstName").val(employeeId[1]); 
												       document.getElementById("empFirstName").readOnly = true;
											        }if(employeeId[2]!=null){
														$("#middleName").val(employeeId[2]);
													}if(employeeId[3]!=null){
												        $("#empLastName").val(employeeId[3]); 
														document.getElementById("empLastName").readOnly = true;
											        }if(employeeId[4]!=null){
											 	        $("#toDate").val(employeeId[4]); 
													    document.getElementById("toDate").readOnly = true;
											        }if(employeeId[5]!=null){
							                           $("#endDt").val(employeeId[5]); 
													   document.getElementById("endDt").readOnly = true;
							  				        }if(employeeId[6]!=null){
								                        $("#pfNoSt").val(employeeId[6].substring(0, 2));
														$("#pfNoDt").val(employeeId[6].substring(2, 5));
														$("#pfNoCd").val(employeeId[6].substring(5, 12));
														$("#pfNo").val(employeeId[6].substring(12, 22));
														document.getElementById("pfNoSt").readOnly = true;
	                                                    document.getElementById("pfNoDt").readOnly = true;
														document.getElementById("pfNoCd").readOnly = true;
														document.getElementById("pfNo").readOnly = true;													
													}if(employeeId[7]!=null){
														 $("#title").val(employeeId[7]); 
														   document.getElementById("title").readOnly = true;
													}if(employeeId[8]!=null){
														$("#postalCode").val(employeeId[8].substring(0, 17));  
														$("#postalCode1").val(employeeId[8].substring(17, 27));  
														document.getElementById("postalCode").readOnly = true;
														document.getElementById("postalCode1").readOnly = true;
													}if(employeeId[9]!=null){
														  $("#department").val(employeeId[9]); 
														  document.getElementById("department").readOnly = true;
													}if(employeeId[10]!=null){
														 $("#bankAccount").val(employeeId[10]);  
														  document.getElementById("bankAccount").readOnly = true;
												    }if(employeeId[11]!=null){
														 $("#panCard").val(employeeId[11]); 
	                                                     document.getElementById("panCard").readOnly = true;													 
													}if(employeeId[12]!=null){
														 $("#actionType").val(employeeId[12]);  
														 document.getElementById("actionType").readOnly = true;
													}if(employeeId[13]!=null){
														 $("#position").val(employeeId[13]);
														 document.getElementById("position").readOnly = true;
													}if(employeeId[14]!=null){
														 $("#desigination").val(employeeId[14]);
														 document.getElementById("desigination").readOnly = true;
													}if(employeeId[15]!=null){
														 $("#branch").val(employeeId[15]);
														 document.getElementById("branch").readOnly = true;
													}if(employeeId[16]!=null){
														$("#isfc").val(employeeId[16].substring(0, 4)); 
														$("#isfc1").val(employeeId[16].substring(4, 5)); 
														$("#isfc2").val(employeeId[16].substring(5, 11)); 
														document.getElementById("isfc").readOnly = true;
														document.getElementById("isfc1").readOnly = true;
														document.getElementById("isfc2").readOnly = true;
													}if(employeeId[17]!=null){
														 $("#doj").val(employeeId[17]);
														 document.getElementById("doj").readOnly = true;
													}if(employeeId[18]!=null){
														$("#emptype").val(employeeId[18]);  
														document.getElementById("emptype").readOnly = true;
													}if(employeeId[19]!=null){
														$("#doc").val(employeeId[19]);
														document.getElementById("doc").readOnly = true;
													}if(employeeId[20]!=null){
														var theText = employeeId[20];
                                                        $("#empstatus option:contains(" + theText + ")").attr('selected', 'selected');
														//$("#empstatus").val(employeeId[19]);
														document.getElementById("empstatus").readOnly = true;
													}if(employeeId[21]!=null){
														$("#mail").val(employeeId[21]);
														document.getElementById("mail").readOnly = true;
													} 
													if(employeeId[22]!=null){														
														createThumbNailForPhoto(employeeId[22]);
													}if(employeeId[23]!=null){
														 $("#company").val(employeeId[23]); 
														   document.getElementById("company").readOnly = true;
													}if(employeeId[25]!=null){
														 $("#doresign").val(employeeId[25]); 
														   document.getElementById("doresign").readOnly = false;
													}if(employeeId[28]!=null){
														 $("#reportManager").val(employeeId[28]); 
														   document.getElementById("reportManager").readOnly = true;
													}if(employeeId[26]!=null){
														 $("#increment").val(employeeId[26]);    
													} if(employeeId[27]!=null){
														 $("#uan").val(employeeId[27]);    
													} 
													
													document.getElementById('save').disabled = true; 
													document.getElementById('update').disabled = false; 
													document.getElementById('resetProfessional').disabled = true;										 
													document.getElementById('view').disabled=false;
												}else{
											          if(employeeId[0]!=null){
														 document.getElementById("empId").value=employeeId[0];
														 document.getElementById("empId").disabled = false;
														 document.getElementById("empId").readOnly = true;
													    }if(employeeId[1]!=null){
														  $("#empFirstName").val(employeeId[1]); 
													    }if(employeeId[2]!=null){
															$("#middleName").val(employeeId[2]);
														}if(employeeId[3]!=null){
														  $("#empLastName").val(employeeId[3]);    
													    }if(employeeId[4]!=null){
													  	  $("#toDate").val(employeeId[4]);    
													    }if(employeeId[5]!=null){
														  $("#endDt").val(employeeId[5]);    
													    }if(employeeId[6]!=null){
															$("#pfNoSt").val(employeeId[6].substring(0, 2));
															$("#pfNoDt").val(employeeId[6].substring(2, 5));
															$("#pfNoCd").val(employeeId[6].substring(5, 12));
															$("#pfNo").val(employeeId[6].substring(12, 22));
														}if(employeeId[7]!=null){
															 $("#title").val(employeeId[7]);    
														}if(employeeId[8]!=null){
															$("#postalCode").val(employeeId[8].substring(0, 17));
															$("#postalCode1").val(employeeId[8].substring(17, 27));     
														}if(employeeId[9]!=null){
															  $("#department").val(employeeId[9]);    
														}if(employeeId[10]!=null){
															 $("#bankAccount").val(employeeId[10]);    
														}if(employeeId[11]!=null){
															 $("#panCard").val(employeeId[11]);    
														}if(employeeId[12]!=null){
															 $("#actionType").val(employeeId[12]);    
														}if(employeeId[13]!=null){
															 $("#position").val(employeeId[13]);    
														}if(employeeId[14]!=null){
															 $("#desigination").val(employeeId[14]);    
														}if(employeeId[15]!=null){
															 $("#branch").val(employeeId[15]);    
														}if(employeeId[16]!=null){
															$("#isfc").val(employeeId[16].substring(0, 4));
															$("#isfc1").val(employeeId[16].substring(4, 5)); 
															$("#isfc2").val(employeeId[16].substring(5, 11)); 															 
														}if(employeeId[17]!=null){
															 $("#doj").val(employeeId[17]);    
														}if(employeeId[18]!=null){
															$("#emptype").val(employeeId[18]);    
														}if(employeeId[19]!=null){
															$("#doc").val(employeeId[19]);    
														}if(employeeId[20]!=null){
															var theText = employeeId[20];
	                                                        $("#empstatus option:contains(" + theText + ")").attr('selected', 'selected');
															//$("#empstatus").val(employeeId[19]);
														}if(employeeId[21]!=null){
															$("#mail").val(employeeId[21]);
														} 
														if(employeeId[22]!=null){
															createThumbNailForPhoto(employeeId[22]);															
														}if(employeeId[23]!=null){
															 $("#company").val(employeeId[23]);    
														}if(employeeId[25]!=null){
															 $("#doresign").val(employeeId[25]);    
														}if(employeeId[28]!=null){
															 $("#reportManager").val(employeeId[28]);    
														} if(employeeId[26]!=null){
															 $("#increment").val(employeeId[26]);    
														} if(employeeId[27]!=null){
															 $("#uan").val(employeeId[27]);    
														} 	
														document.getElementById('save').disabled=true;		
														document.getElementById('resetProfessional').disabled=true;		
														document.getElementById('update').disabled=false; 
														document.getElementById('view').disabled=false;		
											        }										 
										    } 
									    }
										function createThumbNailForPhoto(imag){
												if(imag){
												document.getElementById('imagePath').style.display='block';
												imag = 'data:image/png;base64,'+imag;
												photoCard.setAttribute("src", imag);
												}else{
												document.getElementById('imagePath').style.display='none';	
												}
										}
							$(document).ready(function(){
									<% if(request.getAttribute("status")!=null){
											String status =(String)request.getAttribute("status");%>
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Employee', 
												message:  '<%=status%>', 
												timeout:   2000 
											});
									<%  } %>
									loadValues();
							 });
							function checkQuote() {
								if(event.keyCode == 58 || event.keyCode == 59 || event.keyCode == 60 || event.keyCode == 61 || event.keyCode == 62) {
									event.keyCode=0;
					                  return false;
								}else if(event.keyCode == 63 || event.keyCode == 64 || event.keyCode == 91 || event.keyCode == 92 || event.keyCode == 93 || event.keyCode == 94 || event.keyCode == 96 || event.keyCode == 123 || event.keyCode == 124 || event.keyCode == 125 || event.keyCode == 126 || event.keyCode == 33 || event.keyCode == 34 || event.keyCode == 35 || event.keyCode == 36 || event.keyCode == 37 || event.keyCode == 38 || event.keyCode == 39 || event.keyCode == 40 || event.keyCode == 41 || event.keyCode == 42 || event.keyCode == 43 || event.keyCode == 44 || event.keyCode == 46 || event.keyCode == 47 ){//undserscore
					                 event.keyCode=0;
					                  return false;
					            }else{
					                  return true;
								} 
							}
							function loadValues(){
								<%if(request.getAttribute("prof")!=null){
									saveForm =(EmployeeProfDetailsTbl)request.getAttribute("prof");
									if(saveForm.getStartDate()!=null && !saveForm.getStartDate().equals("")){%>
										document.getElementById("toDate").value	=	'<%=sdf.format(saveForm.getStartDate())%>';
								<%	}if(saveForm.getEndDate()!=null && !saveForm.getEndDate().equals("")){%>
										document.getElementById("endDt").value	=	'<%=sdf.format(saveForm.getEndDate())%>';
								<%	}if(saveForm.getFirstName()!=null && !saveForm.getFirstName().equals("")){%>
										document.getElementById("empFirstName").value	=	'<%=saveForm.getFirstName()%>';
								<%	}if(saveForm.getMiddleName()!=null && !saveForm.getMiddleName().equals("")){%>
										document.getElementById("middleName").value	=	'<%=saveForm.getMiddleName()%>';
								<%	}if(saveForm.getLastName()!=null && !saveForm.getLastName().equals("")){%>
										document.getElementById("empLastName").value	=	'<%=saveForm.getLastName()%>';
								<%	}if(saveForm.getMasterHrTitleTbl()!=null && !saveForm.getMasterHrTitleTbl().equals("")){%>
										$("select[name='title'] option[value='<%=saveForm.getMasterHrTitleTbl().getTitleId()%>']").attr("selected", true);
								<%	}else{%>
										$("select[name='title'] option[value!='<%=saveForm.getMasterHrTitleTbl().getTitleId()%>']").attr("selected", true);
								<%	}if(saveForm.getPanNo()!=null && !saveForm.getPanNo().equals("")){%>
										document.getElementById("panCard").value	=	'<%=saveForm.getPanNo()%>'
								<%	}if(saveForm.getBankAc()!=null && !saveForm.getBankAc().equals("")){%>
										document.getElementById("bankAccount").value	=	'<%=saveForm.getBankAc()%>'
								<%	}if(saveForm.getBankBranch()!=null && !saveForm.getBankBranch().equals("")){%>
										document.getElementById("branch").value	=	'<%=saveForm.getBankBranch()%>'
								<%	}if(saveForm.getIfscCode()!=null && !saveForm.getIfscCode().equals("")){%>
										document.getElementById("isfc").value	=	'<%=saveForm.getIfscCode().substring(0, 4)%>'
										document.getElementById("isfc1").value	=	'<%=saveForm.getIfscCode().substring(4, 5)%>'
										document.getElementById("isfc2").value	=	'<%=saveForm.getIfscCode().substring(5, 11)%>'										
								<%	}if(saveForm.getPfNo()!=null && !saveForm.getPfNo().equals("")){%>
										document.getElementById("pfNoSt").value	=	'<%=saveForm.getPfNo().substring(0, 2)%>'
										document.getElementById("pfNoDt").value	=	'<%=saveForm.getPfNo().substring(2, 5)%>'
										document.getElementById("pfNoCd").value	=	'<%=saveForm.getPfNo().substring(5, 12)%>'
										document.getElementById("pfNo").value	=	'<%=saveForm.getPfNo().substring(12, 22)%>'
								<%	}if(saveForm.getEsiNo()!=null && !saveForm.getEsiNo().equals("")){%>
										document.getElementById("postalCode").value	=	'<%=saveForm.getEsiNo().substring(0, 17)%>'
										document.getElementById("postalCode1").value	=	'<%=saveForm.getEsiNo().substring(17, 27)%>'
								<%	}if(saveForm.getMasterPositionTbl()!=null && !saveForm.getMasterPositionTbl().equals("")){%>
										$("select[name='position'] option[value='<%=saveForm.getMasterPositionTbl().getPositionId()%>']").attr("selected", true);
								<%	}else{%>
										$("select[name='position'] option[value!='<%=saveForm.getMasterPositionTbl().getPositionId()%>']").attr("selected", true);
								<%	}if(saveForm.getMasterDesignationTbl()!=null && !saveForm.getMasterDesignationTbl().equals("")){%>
										$("select[name='desigination'] option[value='<%=saveForm.getMasterDesignationTbl().getDesignId()%>']").attr("selected", true);
								<%	}else{%>
										$("select[name='desigination'] option[value!='<%=saveForm.getMasterDesignationTbl().getDesignId()%>']").attr("selected", true);
								<%	}if(saveForm.getMasterHrDepartmentTbl()!=null && !saveForm.getMasterHrDepartmentTbl().equals("")){%>
										$("select[name='department'] option[value='<%=saveForm.getMasterHrDepartmentTbl().getDeptHrId()%>']").attr("selected", true);
								<%	}else{%>
										$("select[name='department'] option[value!='<%=saveForm.getMasterHrDepartmentTbl().getDeptHrId()%>']").attr("selected", true);
								<%	}if(saveForm.getEmployeeActionTypeTbl()!=null && !saveForm.getEmployeeActionTypeTbl().equals("")){%>
										$("select[name='actionType'] option[value='<%=saveForm.getEmployeeActionTypeTbl().getActionTypeId()%>']").attr("selected", true);
								<%	}else{%>
										$("select[name='actionType'] option[value!='<%=saveForm.getEmployeeActionTypeTbl().getActionTypeId()%>']").attr("selected", true);
								<%	}if(saveForm.getMasterHrEmpTypeTbl()!=null && !saveForm.getMasterHrEmpTypeTbl().equals("")){%>
										$("select[name='emptype'] option[value='<%=saveForm.getMasterHrEmpTypeTbl().getEmpHrId()%>']").attr("selected", true);
								<%	}else{%>
										$("select[name='emptype'] option[value!='<%=saveForm.getMasterHrEmpTypeTbl().getEmpHrId()%>']").attr("selected", true);
								<%	}if(saveForm.getDateOfJoining()!=null && !saveForm.getDateOfJoining().equals("")){%>
										document.getElementById("doj").value	=	'<%=sdf.format(saveForm.getDateOfJoining())%>'
								<%	}if(saveForm.getDateOfConfirmation()!=null && !saveForm.getDateOfConfirmation().equals("")){%>
										document.getElementById("doc").value	=	'<%=sdf.format(saveForm.getDateOfConfirmation())%>'
								<%	}if(saveForm.getMailId()!=null && !saveForm.getMailId().equals("")){%>
										document.getElementById("mail").value	=	'<%=saveForm.getMailId()%>'
								<%	}if(saveForm.getPhotoIdCard() != null && !saveForm.getPhotoIdCard().equals("")) {
										byte[] patIdCardImage;
										patIdCardImage=Base64.encodeBase64(saveForm.getPhotoIdCard());%>
										document.getElementById('imagePath').style.display='block';
										createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
							<%		}if(saveForm.getMasterHrCompanyTbl()!=null && !saveForm.getMasterHrCompanyTbl().equals("")){%>
										$("select[name='company'] option[value='<%=saveForm.getMasterHrCompanyTbl().getId()%>']").attr("selected", true);
								<%	}else{%>
										$("select[name='company'] option[value!='<%=saveForm.getMasterHrCompanyTbl().getId()%>']").attr("selected", true);
								<%	}if(saveForm.getEmployeeProfDetailsTblByRM()!=null && !saveForm.getEmployeeProfDetailsTblByRM().equals("")){%>
										$("select[name='reportManager'] option[value='<%=saveForm.getEmployeeProfDetailsTblByRM()%>']").attr("selected", true);
								<%	}else{%>
										$("select[name='reportManager'] option[value!='<%=saveForm.getEmployeeProfDetailsTblByRM()%>']").attr("selected", true);
								<%	}if(saveForm.getDor()!=null && !saveForm.getDor().equals("")){%>
										document.getElementById("doresign").value	=	'<%=sdf.format(saveForm.getDor())%>'
								<%	}if(saveForm.getIncrementDt()!=null && !saveForm.getIncrementDt().equals("")){%>
										document.getElementById("increment").value	=	'<%=sdf.format(saveForm.getIncrementDt())%>'
								<%	}if(saveForm.getUan()!=null && !saveForm.getUan().equals("")){%>
										document.getElementById("uan").value	=	'<%=saveForm.getUan()%>'
								<%	}
									
								}if(request.getAttribute("UpdateFlag")!=null){%>
									document.getElementById('save').disabled=true;		
								 	//document.getElementById('update').disabled=false; 
								 	document.getElementById('view').disabled=true;
							<%	}else{%>
									document.getElementById('update').disabled=true;
									document.getElementById('view').disabled=true;
							<%	}%>
							}
							
							
							function clearProfessional() {
								document.getElementById("empId").value		    =	"";
								document.getElementById("empId").disabled 		= true;
						 	    document.getElementById("empId").readOnly 		= false;
							}
								</script>
									<table width="100%" border="0">
										<tr>
											<td colspan="2"> 
												<table width="100%">
													<tbody>
														<tr align="left">
															<td>										
															<fieldset class="step">
															<legend> Professional Details </legend>
															</fieldset>
															</td>
														</tr>
													</tbody>
												</table> 
												
												<table width="100%" border="0">
											
												<tr>
														<td width="25%" align="right">Company<span class="mandatory">*</span> </td>
														<td><select  id="company" name="company" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getCompany();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");									
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>

												        </td>
												        
												        <td width="25%" align="right">Is Reporting Manager</td>
												        <td><input type="checkbox" id="rm" name="rm">
												</tr>
												
												  <tr>
													<td  width="25%" align="right">Start Date<span class="mandatory">*</span></td>
													<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,maxSize[10]] text-input datepicker"  maxlength="10"/>

													<td  width="25%" align="right">End Date</td>
													<td><input type="text" id="endDt" name="endDt" value="" maxlength="10" class="input_field_medium validate[optional,maxSize[10]]"></td>

												 </tr>
												<tr> 
														<td  width="25%" align="right">Employee Id</td>
														<td  width="25%" >  <input type="text" id="empId" name="empId" style="text-transform:uppercase" class="input_field_medium validate[maxSize[15s]]" maxLength='15' onkeypress="return checkQuote();" disabled="true" /><input type='button'  value="..."  onclick="getEmpDetails();"/> 
														<input type='button'  value="Clear"  onclick="clearProfessional()"/> </td>
														<td width="25%" align="right" class=spouseMD">Employee First Name<span class="mandatory">*</span> </td>
														<td width="25%"><input type="text" id="empFirstName" style="text-transform:uppercase" name="empFirstName" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[50]]"  /> </td>
												</tr>
												<tr>
														<td width="25%" align="right" class="fatherNameMD ">Middle Name</td>
														<td width="25%" ><input type="text" id="middleName" name="middleName" style="text-transform:uppercase" class="input_field_medium validate[optinal,custom[onlyLetterSp],maxSize[50]]"  /></td>
														<td width="25%" align="right" class="fatherNameMD ">Last Name<span class="mandatory">*</span> </td>
														<td width="25%" ><input type="text" id="empLastName" name="empLastName" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[50]]"/></td>
												</tr>
												<tr >
														<td width="25%" align="right">Title<span class="mandatory">*</span> </td>
														<td><select  id="title" name="title" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getTitle();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>

												        </td>
														<td align="right">Pan Card </td>
														<td><input type="text" id="panCard" name="panCard" maxLength="10" class="input_field_medium validate[optional,custom[onlyLetterNumber],minSize[10],maxSize[10]]"/></td>
												</tr>
												<tr >
													    <td width="25%" align="right">Bank A/c</td>
														<td width="25%" ><input type="text" id="bankAccount"  name="bankAccount"  maxLength="17" class="input_field_medium validate[optional,custom[integer],minSize[9],maxSize[17]]"></td>
														<td width="25%" align="right" class="md">Branch/Bank</td>
														<td width="25%" ><input type="text" id="branch" name="branch" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[35]]" /> </td>
														
												</tr>
												<tr>
													    <td width="25%" align="right" class="md">ISFC code</td>
														<td width="25%" ><input type="text" id="isfc" name="isfc" size="4" maxlength="4" class="input_field_color validate[optional,custom[onlyLetterSp],minSize[4],maxSize[4]]" />
															<input type="text" id="isfc1" name="isfc1"  size="1" value="0" readonly="true"/>
															<input type="text" id="isfc2" name="isfc2"  size="6" maxlength="6" class="input_field_color validate[custom[integer],minSize[6],maxSize[6]]"/>
														
														</td>	
														<td  width="25%" align="right">P.F No.</td>
														<!-- <td  width="25%" ><input type="text" id="pfNo" name="pfNo" class="input_field_medium validate[optional,custom[onlyLetterNumber],maxSize[16]]" /></td> -->
												       	<td width="25%" ><input type="text" id="pfNoSt" name="pfNoSt"  size="1" maxlength="2"  class="input_field_color validate[custom[onlyLetterSp],minSize[2],,maxSize[2]]"/> /
															<input type="text"id="pfNoDt" name="pfNoDt"  size="1" maxlength="3" class="input_field_color validate[custom[onlyLetterSp],minSize[3],maxSize[3]]"/> /
															<input type="text" id="pfNoCd" name="pfNoCd" size="4" maxlength="7" class="input_field_color validate[custom[onlyNumbers],minSize[7],maxSize[7]]"/>/
					                                        <input type="text" id="pfNo" name="pfNo" size="8" maxlength="10"  class="input_field_color validate[custom[onlyNumbers],minSize[10],maxSize[10]]"/>	
														</td>														
												</tr>
												<tr >
													 	<td width="25%" align="right">ESIC No.</td>
														<td ><input type="text" id="postalCode" name="postalCode" maxlength="17" size="10"  class="input_field_color validate[custom[integer],minSize[17],maxSize[17]]"/>
														<input type="text" id="postalCode1" name="postalCode1" size="7" maxlength="10" class="input_field_color validate[custom[integer],minSize[10],maxSize[10]]"></td>			  
														<td width="25%" align="right">Position<span class="mandatory">*</span></td>
														<td><select  id="position" name="position" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getPositionType();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>	
												</tr>
												<tr>
													 <td align="right">Designation<span class="mandatory">*</span></td>
													<td><select  id="desigination" name="desigination" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getDesiginationType();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>	
														 <td width="25%" align="right">Department <span class="mandatory">*</span></td>
														<td><select  id="department" name="department" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getDepartmentType();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>	
												</tr>
													
												<tr>
														<td width="25%" align="right" class="md">Action Type<span class="mandatory">*</span></td>
														<td><select  id="actionType" name="actionType" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getActionType();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>	
														<td width="25%" align="right">Date of Joining<span class="mandatory">*</span></td>
														<td width="25%" ><input type="text" id="doj" name="doj" class="input_field_medium validate[required] text-input datepicker"/></td>
												</tr>
												<tr >
														<td width="25%" align="right" class="md">Employee Type<span class="mandatory">*</span></td>
														<td><select  id="emptype" name="emptype" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getEmpType();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>	
														<td width="25%" align="right">Date of  Confirmation </td>
														<td width="25%" ><input type="text" id="doc" name="doc" class="input_field_medium validate[optional] text-input datepicker"/>     </td>
												</tr>
												<tr >
														<td width="25%" align="right" class="md">Employee Status<span class="mandatory">*</span></td>
														<td><select  id="empstatus" name="empstatus" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getEmpStatusType();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              int id				=	0; 
												                              String desc			=	"";
																			  int stausId           = 0;
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();																						 
																					 if(stausId!=0 && id==stausId){ %>
																					 <option selected="true" value="<%=id%>"> <%=desc%></option>
													 									<% }else if(id==1001){  %>
												  									<option  selected="true" value="<%=id%>"><%=desc%></option>
													  										<% }else {  %>																					 
														                            <option value="<%=id%>"> <%=desc%></option>					 
																			  <%	} }	}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>
													     <td width="25%" align="right" class="md">Official Mail Id</td>
														 <td width="25%" ><input type="text" id="mail" name="mail" class="input_field_medium validate[optional,custom[email]]"/></td>
												</tr>
												
												
												
												<tr >
														<td width="25%" align="right">Report Manager</td>
														<td><select  id="reportManager" name="reportManager" class="input_field_mdropdown validate[optional]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getReportManager();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              String id				=	""; 
												                              String desc			=	"";
																			  int stausId           = 0;
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	listOfIds.get(i).toString();
														                             desc 		    = 	ht.get(id).toString();																						 
																					 if(stausId!=0 ){ %>
																					 <option selected="true" value="<%=id%>"> <%=desc%></option>
													 									<% }else {  %>																					 
														                            <option value="<%=id%>"> <%=desc%></option>					 
																			  <%	} }	}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>
													    <td width="25%" align="right">Date of Resignation</td>
														<td width="25%" ><input type="text" id="doresign" name="doresign" class="input_field_medium validate[optional] text-input datepicker"/></td>
												</tr> 
												<tr>													
													<td width="25%" align="right">UAN</td>
													<td width="25%"><input type="text" id="uan" name="uan"  class="input_field_color validate[custom[onlyNumbers],minSize[12],maxSize[12]]" /></td>
													<td width="25%" align="right">Increment Due Date</td>
													<td width="25%"><input type="text" id="increment" name="increment" class="input_field_medium validate[optional] text-input datepicker"/></td>
												</tr>
												<tr>
													<td></td>
													<td></td>
													<td width="25%" align=right><a id="linkColor" href="javascript:window.open('webcam.htm','111','scrollbars=yes;dialogWidth:750;dialogHeight:340;');  ">Capture Through WebCam </a>Photo</td>  
													<td width="25%"><input type="file" name="file" id="file" value=""/></td>
												</tr>
												<tr>
													<td width="25%" align=right></td>
													<td width="25%" ><div style="display:none;" id="imagePath" align="center"><img id="photoCard" width="104" height="127"></div></td>
													<td width="25%" align=right></td>  
													<td width="25%"></td>
												</tr>
												<tr>
											           <td colspan="100" align="right">
											           <input type="button" id="save" value="Save" name="save" style="height:25px;width:85px" class="input_field_medium" onclick="set('saveProfessionalDetails');"  />
												       <input type="button" id="update" style="height:25px;width:85px" value="Update" name="consumptionPatId" class="input_field_medium" onclick="set('updateProfessionalDetails');"/>
												       <input type="button" id="resetProfessional" value="Reset" style="height:25px;width:85px" name="resetProfessional" class="input_field_medium" onclick="ProfessionalReset()"/>
												       <input type="button" id="view" style="height:25px;width:85px" value="View History" onClick="viewHistory(document.getElementById('empId').value,'employee_prof_details_tbl')" >
											           </td>
										          </tr>
											</table>
										  </td>
										</tr>
									</table>
									<input type="hidden" id="dispatch" name="dispatch" />
									<input type="hidden" id="photVal" name="photVal"/>
							   </div>
							</form>
							<!--  END OF Sale Search TAB    -->
						<!--  End Of Professional Details TAB    -->
						<!-- Start Of Qualification Details TAB-->
						<form name="quaForm" id="quaForm"  method="post" action="saveHrEmpQua.do" enctype="multipart/form-data">
							<div class="tab-page" id="api-page">
								<h2 id="tab2" class="tab">Qualification Details</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "api-page" ) );
								</script>
								<script>		
									function quaDynamicCal(iteration) {
										$('.datepicker').live('focus', function(){
											$('#quaFromDate'+iteration).datepicker({ 
												maxDate: new Date,
												dateFormat: 'dd/mm/yy',
												changeMonth: true,
												changeYear: true,
												yearRange: "-100:+0"
											});
										});
										$('.datepicker').live('focus', function(){
											$('#quaToDate'+iteration).datepicker({ 
												maxDate: new Date,
												dateFormat: 'dd/mm/yy',
												changeMonth: true,
												changeYear: true,
												yearRange: "-100:+0"
											});
										});
									}	
								function getQualificationDts(){									
						<%			if(request.getAttribute("QualDtsList")!=null){
										byte[] docImage=null;
										ArrayList QualDtsList =(ArrayList)request.getAttribute("QualDtsList");
										if(QualDtsList!=null && QualDtsList.size()>0){
											Iterator mit = QualDtsList.iterator();
											int k = 0;
											while(mit.hasNext()){
												EmployeeQualDetailsTbl empQualDtsBean	=	(EmployeeQualDetailsTbl)mit.next();%>
													addRowForQuaDts();
						<%						if(empQualDtsBean.getMasterHrEduTypeTbl()!=null){%>
													$("#quaEduType<%=k%> option[value='<%=empQualDtsBean.getMasterHrEduTypeTbl().getEduId()%>']").attr("selected","selected");
													$("#quaEduType<%=k%> option[value!='<%=empQualDtsBean.getMasterHrEduTypeTbl().getEduId()%>']").attr("disabled","disabled");
													document.getElementById("quaRowDel<%=k%>").onclick=false;
						<%						}
												if(empQualDtsBean.getFromDate()!=null){%>
													document.getElementById("quaFromDate<%=k%>").value	 =	'<%=sdf.format(empQualDtsBean.getFromDate())%>';
						<%						}if(empQualDtsBean.getToDate()!=null){%>
													document.getElementById("quaToDate<%=k%>").value	 =	'<%=sdf1.format(empQualDtsBean.getToDate())%>';
						<%						}if(empQualDtsBean.getCollegeName()!=null){%>
													document.getElementById("quaInstOrColleg<%=k%>").value	 =	'<%=empQualDtsBean.getCollegeName()%>';
						<%						}if(empQualDtsBean.getCertificate()!=null){%>
													document.getElementById("quaCertificate<%=k%>").value	 =	'<%=empQualDtsBean.getCertificate()%>';
						<%						}if(empQualDtsBean.getPercentageGrade()!=null){%>
													document.getElementById("quaPercOrGrade<%=k%>").value	 =	'<%=empQualDtsBean.getPercentageGrade()%>';
						<%						}if(empQualDtsBean.getImagePath()!=null && !empQualDtsBean.getImagePath().equals("")){												
													docName	=	empQualDtsBean.getImagePath();
													docImage=Base64.encodeBase64(empQualDtsBean.getQualUploadFiles());													%>					
													document.getElementById("file<%=k%>").style.display='none';
													document.getElementById("imageLink<%=k%>").style.display='table-row';
													document.getElementById("imageLink<%=k%>").innerHTML	 =	'<%=docName%>';
													document.getElementById("imageLink<%=k%>").style.textDecoration="underline";
													document.getElementById("imageData<%=k%>").value		 =	'<%=new String(docImage)%>';
													/*document.getElementById("uploadedFiles").style.display='table-row';
													document.getElementById("uploadFile").style.display='none';	*/												
						<%						}else{%>
														document.getElementById("file<%=k%>").style.display='table-row';
														document.getElementById("imageLink<%=k%>").style.display='none';
						<%							
												}if(empQualDtsBean.getEmployeeQualId()!=null){%>													
													document.getElementById("employeeQualId<%=k%>").value	 =	'<%=empQualDtsBean.getEmployeeQualId()%>';
						<%						}
												%>
						<%					 k++;
											}%>											
											document.getElementById("quaSave").style.display		=	"none";
											document.getElementById("quaReset").style.display		=	"none";
						<%				}else{%>
											addRowForQuaDts();
											document.getElementById("quaUpdate").style.display	=	"none";
						<%				}%>
										document.getElementById("quaEmpId").value	 	=	'<%=request.getAttribute("quaEmpId")%>';
										document.getElementById("quaEmpName").value		=	'<%=request.getAttribute("empName")%>';
						<%			}else{ %>
										addRowForQuaDts();
										document.getElementById("quaUpdate").style.display	=	"none";
						<%			}  	   %>
								}
								   function addRowForQuaDts(){
										var mlastRow=document.getElementById('qualificationDsTbl').rows.length-1;
										var tbl = document.getElementById('qualificationDsTbl');
										var lastRow = tbl.rows.length;
										// if there's no header row in the table, then iteration = lastRow + 1
										if(lastRow < 20){
										//if(lastRow < 7){
											var iteration = lastRow-1;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
											$(row).addClass('hder');
										
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('Education Type');
												cell0.appendChild(textNode);
												
												var cell1 = row.insertCell(1);
												var textNode = document.createTextNode('From Date');
												cell1.appendChild(textNode);
												
												var cell2 = row.insertCell(2);
												var textNode = document.createTextNode('To Date');
												cell2.appendChild(textNode);
												
												var cell3 = row.insertCell(3);
												var textNode = document.createTextNode('Inst. / College');
												cell3.appendChild(textNode);
												
												var cell4 = row.insertCell(4);
												var textNode = document.createTextNode('Certificate');
												cell4.appendChild(textNode);
												
												var cell5 = row.insertCell(5);
												var textNode = document.createTextNode('Percentage / Grade');
												cell5.appendChild(textNode);
												
												var cell6 = row.insertCell(6);
												var textNode = document.createTextNode('Upload File');
												cell6.appendChild(textNode);
												
												var cell7 = row.insertCell(7);
												var textNode = document.createTextNode('Delete');
												cell7.appendChild(textNode);
												
												var iteration = 0;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('qualificationDtsTblLength').value=iteration;
											if(mlastRow>=0){
												// create a new cell   --0 type of text field
												var cell10 		= 	row.insertCell(0);
												var el0 		= 	document.createElement('SELECT');
												el0.name 		= 	'quaEduType' + iteration;
												el0.id 			= 	'quaEduType' + iteration;
												cell10.align	=	'center'
												el0.className	=	'input_field_mdropdown validate[required]';	
												var objOption 	= 	document.createElement('option') ;  
												objOption.text	=	"Select"; 
												objOption.value	=	"";
												el0.options.add(objOption) 
									<% 			try {
													Hashtable ht			=	 util.getEducationType();
													ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");										
														int id				=	0; 
														String desc			=	"";
													for(int i=0;i<listOfIds.size();i++) {
														id 			        = 	Integer.parseInt(listOfIds.get(i).toString());
														desc 				= 	ht.get(id).toString();	%>
														var objOption1 		= 	document.createElement('option') ;  
														objOption1.text		=	"<%=desc%>"; 
														objOption1.value	=	"<%=id%>";
														el0.options.add(objOption1);
										<%	
													}
												} catch (Exception ex) {
													ex.printStackTrace();
												}	%>
												cell10.appendChild(el0);
												// create a new cell   --1 text field name
												var cell1 = row.insertCell(1);
												var el1 = document.createElement('input');
													el1.type = 'text';
													el1.name = 'quaFromDate' + iteration;
													el1.id 	 = 'quaFromDate' + iteration;
													el1.placeholder	="DD/MM/YYYY"
													el1.size = '8';
													el1.className	=	"input_field_medium validate[optional,custom[custdate]] text-input datepicker";
													cell1.align	=	'center'
												var el1h = document.createElement('input');
													el1h.type = 'hidden';
													el1h.name = 'employeeQualId' + iteration;
													el1h.id = 'employeeQualId' + iteration;		
													cell1.appendChild(el1);	
													cell1.appendChild(el1h);
												// create a new cell   --2 text field value
												var cell2 = row.insertCell(2);
												var el2 = document.createElement('input');
													el2.type = 'text';
													el2.name = 'quaToDate' + iteration;
													el2.id = 'quaToDate' + iteration;
													el2.placeholder	="DD/MM/YYYY"
													el2.size = '8';
													el2.className	=	"input_field_medium validate[optional,custom[custdate],future[#quaFromDate"+iteration+"],past[now]] text-input datepicker";  
													cell2.align	=	'center'
													cell2.appendChild(el2);
												// create a new cell   --3 //text filed size  
												var cell3 = row.insertCell(3);
												var el3 = document.createElement('input');
												el3.type = 'text';
												el3.name = 'quaInstOrColleg' + iteration;
												el3.id = 'quaInstOrColleg' + iteration;
												//el3.size = '16';
												el3.className	=	"input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]";											
												cell3.align	=	'center'
												cell3.appendChild(el3);	
												// create a new cell   --4 //text field validation 
												var cell14 		= 	row.insertCell(4);
												var el4 		= 	document.createElement('input');
												el4.type		=	'text';
												el4.name 		= 	'quaCertificate' + iteration;
												el4.id 			= 	'quaCertificate' + iteration;
												el4.className	=	"input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]";												
												cell14.align	=	'center'											
												cell14.appendChild(el4);
												// create a new cell   --5 //text field validation 
												var cell15 		= 	row.insertCell(5);
												var el5 		= 	document.createElement('input');
												el5.type		=	'text';
												el5.style.width	=	'60px';
												el5.name 		= 	'quaPercOrGrade' + iteration;
												el5.id 			= 	'quaPercOrGrade' + iteration;										
												cell15.align	=	'center'
												var el5h 		= 	document.createElement('input');
												el5h.type		=	'hidden';
												el5h.style.width=	'60px';
												el5h.name 		= 	'imageData' + iteration;
												el5h.id 		= 	'imageData' + iteration;				
												cell15.appendChild(el5h);
												cell15.appendChild(el5);
												//create a cell for delete --6
												
												var cell16 		= 	row.insertCell(6);
												var el6 		= 	document.createElement('input');
												el6.type		=	'file';
												el6.name 		= 	'uploads['+iteration+']';
												el6.id 			= 	'file' + iteration;
												cell16.align	=	'center'
												var el6h 		= 	document.createElement('a');
												el6h.onclick	=	function(){ showBlogImage(iteration,'','')};
												el6h.name 		= 	'imageLink' + iteration;
												el6h.id 		= 	'imageLink' + iteration;
												cell16.align	=	'center'				
												cell16.appendChild(el6h);
												cell16.appendChild(el6);
												
												var cell11 = row.insertCell(7);
												var el11 = document.createElement('img');
												el11.name = 'quaRowDel' + iteration;
												el11.id = 'quaRowDel' + iteration;
												el11.src="images/delete.png";
												el11.onclick = function(){deleteRecordFromQualDtsTbl(iteration)};
												cell11.appendChild(el11);
												quaDynamicCal(iteration);
												$('#quaForm').validationEngine();
											}
										}else{
											jQuery.blockUI({ 
												theme:     true, 
												title:    'Qualification Details', 
												message:  'Can Not Allow More Than 20 Rows ', 
												timeout:   2000 
											});
										}	
									}
									//Delete from QualificationDetails Table
									function deleteRecordFromQualDtsTbl(index) {
										document.getElementById('quaRowDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
										.html('<div><h6><br> Do you want to Delete?</h6></div>')
										.dialog({
											modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
											width: 'auto', resizable: false,
											buttons: {
												No: function () {
													$(this).dialog("close");
													document.getElementById('quaRowDel' + index).onclick			=	function(){deleteRecordFromQualDtsTbl(index)};
												},
												Yes: function () {
													var length=document.getElementById('qualificationDsTbl').rows.length-1;
													document.getElementById("qualificationDsTbl").deleteRow(index+1);
													for(var i=index+1;i<=length-1;i++) {
														(function(i) {
															var j	=	i-1;
															document.getElementById('quaEduType'+i).id			=	'quaEduType' + j;
															document.getElementById('quaEduType'+j).name		=	'quaEduType' + j;
															document.getElementById('quaFromDate'+i).id			=	'quaFromDate' + j;
															document.getElementById('quaFromDate'+j).name		=	'quaFromDate' + j;
															document.getElementById('quaFromDate' + j).setAttribute('class','input_field_medium validate[optional,custom[custdate]] text-input datepicker');  
															document.getElementById('employeeQualId'+i).id		=	'employeeQualId' + j;
															document.getElementById('employeeQualId'+j).name	=	'employeeQualId' + j;
															document.getElementById('quaToDate' + i).id			=	'quaToDate' + j;
															document.getElementById('quaToDate' + j).name		=	'quaToDate' + j;
															document.getElementById('quaToDate' + j).setAttribute('class','input_field_medium validate[optional,custom[custdate],future[#quaFromDate'+j+'],past[now]] text-input datepicker');  
															document.getElementById('quaInstOrColleg' + i).id	=	'quaInstOrColleg' + j;
															document.getElementById('quaInstOrColleg' + j).name	=	'quaInstOrColleg' + j;
															document.getElementById('quaCertificate' + i).id	=	'quaCertificate' + j;
															document.getElementById('quaCertificate' + j).name	=	'eduCertificate' + j;
															document.getElementById('quaPercOrGrade' + i).id	=	'quaPercOrGrade' + j;
															document.getElementById('quaPercOrGrade' + j).name	=	'quaPercOrGrade' + j;
															document.getElementById('file' + i).id				=	'file' + j;
															document.getElementById('file' + j).name			=	'uploads['+j+']';	
															document.getElementById('quaRowDel' + i).id			=	'quaRowDel' + j;
															document.getElementById('quaRowDel' + j).name		=	'quaRowDel' + j;
															document.getElementById('quaRowDel' + j).onclick	=	function(){deleteRecordFromQualDtsTbl(j)};
														}(i));	
													}
													document.getElementById('qualificationDtsTblLength').value		=	length-1;
													if(document.getElementById('qualificationDtsTblLength').value == 0) {
														//document.getElementById("serviceTbl").deleteRow(0);
														document.getElementById("qualificationDsTbl").style.display ="none";
													}
													$(this).remove();
												}
											},
											close: function (event, ui) {
												$(this).remove();
												if(document.getElementById('qualificationDtsTblLength').value != 0){
													document.getElementById('quaRowDel' + index).onclick			=	function(){deleteRecordFromQualDtsTbl(index)};
												}
											}
										});
									}
									
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#quaEmpId" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #quaEmpId ").val( ui.item.id );												
												document.getElementById("quaEmpId").readOnly=true;
												$( "#quaEmpName" ).val( ui.item.name );
												document.getElementById("quaEmpName").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("quaEmpId").value='';
													document.getElementById("quaEmpName").value='';
													return false;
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
											.append( "<a>" + item.id + "-" + item.name + "</a>" )
											.appendTo( ul );
											
										};	
										
									});
									
									function setQuaDts(target){
										if(target=="searchQualificationDetails"){
											document.quaForm.dispatch.value=target;
											document.quaForm.submit();
										}else{
											var flag =$("#quaForm").validationEngine('validate');
											if(flag){
												var length = document.getElementById('qualificationDtsTblLength').value;
												if(document.getElementById("quaEmpId").value==''){
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Qualification Details', 
														message:  'Please Select Employee Id', 
														timeout:   2000 
													});
													return false;
												}
												if(parseFloat(length)>=0){
													//var flag = $("#quaForm").validationEngine('validate');
													if(flag){
														document.quaForm.dispatch.value=target;
														document.quaForm.submit();
													}
												}else{
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Qualification Details', 
														message:  'Please Select Atleast One Row', 
														timeout:   2000 
													});
													return false;
												}
											}
										}
									}
									function reSetQuaDts(){
										document.getElementById("quaEmpId").value		=	"";
										document.getElementById("quaEmpName").value		=	"";
										document.getElementById("quaEmpId").readOnly	=	false;
										document.getElementById("quaEmpName").readOnly	=	false;
										if(document.getElementById("qualificationDtsTblLength").value>=0){
											var len	=	document.getElementById("qualificationDtsTblLength").value;
											for(var i=0;parseInt(i)<=parseInt(len);i++){
												document.getElementById("qualificationDsTbl").deleteRow(1);
											}
											document.getElementById("qualificationDtsTblLength").value=0;
										}
									}
									function clearQuaDts(){
										document.getElementById("quaEmpId").value		=	"";
										document.getElementById("quaEmpName").value		=	"";
										document.getElementById("quaEmpId").readOnly	=	false;
										document.getElementById("quaEmpName").readOnly	=	false;
									}
									
									function showBlogImage(iteration, title,type){
										var docImage	=	document.getElementById("imageData"+iteration).value;	
										//console.log(image);
										$('#blog-image-modal').empty();
										image = 'data:image/jpg;base64,'+docImage;
										var $img = $("<img />").attr("src", image).attr("alt", title); // Create an image element and set it's src and alt attributes. This can be shortened with attr({src: im_url, alt: title}); instead of double .attr methods.
										$('#blog-image-modal').append($img);
										$('#blog-image-modal').dialog({modal: true, title: title, zIndex: 10000, autoOpen: true,width: '640px'});
									} 
								</script>
								<table width="100%" border="0">									
									<tr>
										<td>
											<table width="100%" border="0">
												<tr>
													<td colspan="11" align="left"><fieldset class="step"><legend>Qualification Details</legend></fieldset></td>													
												</tr>
												<tr>
													<td  width="20%" align="right">Employee Id<span class="mandatory">*</span> </td>
													<td width="25%"><input type="text" width="20" id="quaEmpId" name="quaEmpId"/>
														<input type="button" width="10" id="quaClear" name="quaClear" value="Clear" onClick="clearQuaDts()";/>
														<input type="button" width="10" id="quaSearch" name="quaSearch" value="Fetch" onClick="setQuaDts('searchQualificationDetails')";/>
													</td>
													<td  width="15%" align="right">Employee Name </td>
													<td width="40%"><input type="text" id="quaEmpName" name="quaEmpName" readonly /></td>	
												</tr>
												<tr>
												</tr>
												<tr>
													<td colspan="6">
														<table width="100%" border="0" id="qualificationDsTbl">
														<!--	<tr class="hder">
																<td>Education Type<span class="mandatory">*</span></td>
																<td>From date<span class="mandatory">*</span></td>
																<td>To date</td>
																<td>Inst. / College</td>
																<td>Certificate</td>
																<td>Percentage / Grade</td>
																<td id="uploadFile">Upload File</td>
																<td id="uploadedFiles" style="display:none">Uploaded Files</td>
																<td>Delete</td>
															</tr>
															<tr>
																<td align="center"><select  id="quaEduType1" name="quaEduType1" class="input_field_mdropdown validate[optinal]" >
																	  <option value="">Select</option>
																			 </select>
																</td>
																<td align="center"><input type="text" name="quaFromDate1" id="quaFromDate1" placeholder="DD/MM/YYYY"   readOnly> 
																					<input type="hidden" name="employeeQualId1" id="employeeQualId1"/>
																</td>
																<td align="center"><input type="text" name="quaToDate1" id="quaToDate1" placeholder="DD/MM/YYYY" readOnly> </td>
																<td align="center">
																	<input type="text" name="quaInstOrColleg1" id="quaInstOrColleg1" >
																</td>
																<td align="center"><input type="text" name="quaCertificate1" id="quaCertificate1"/></td>
																<td align="center"><input type="text" name="quaPercOrGrade1" id="quaPercOrGrade1" size="5"/></td>
																<td align="center" id="browse"><input type="file" name="uploads[1]" id="file1" value=""/></td>																	
																
															</tr>-->
														</table>
													</td>
												</tr>
												<tr>
													<td colspan="4" align="right">
														<input type="button" id="quaBtnAdd" value="Add Row" onClick="addRowForQuaDts()">
													</td>
												</tr>
												<tr>
													<input type="hidden" id="qualificationDtsTblLength" name="qualificationDtsTblLength" value="0">
												</tr>
											</table>
										</td>
									</tr>
									<tr align="right">
										<td>
										<!--	<input type="reset" id="quaReset" name="quaReset" value="Reset" class="input_field_medium" style="height:25px;width:85px" onClick="reSetQuaDts()";>-->
											<input type="button" id="quaSave" value="Save" name="quaSave" class="input_field_medium" style="height:25px;width:85px" onclick="setQuaDts('saveQualificationDetails');"/>
											<input type="button" id="quaReset" value="Reset" name="quaReset" class="input_field_medium" style="height:25px;width:85px" onclick="reSetQuaDts()"/>
											<input type="button" id="quaUpdate" value="Update" name="quaUpdate" class="input_field_medium" style="height:25px;width:85px" onclick="setQuaDts('updateQualificationDetails');"/>
										</td>
									</tr>
								</table>	
								<input type="hidden" id="dispatch" name="dispatch" />
							</div>
						</form>
						<div id="blog-image-modal" ></div>
						<!-- End Of Qualification Details -->
						<!-- Start Of Employment Details-->
						<form name="expForm" id="expForm"  method="post" action="saveHrEmpExp.do" enctype="multipart/form-data">
							<div class="tab-page" id="apiexp-page">
								<h2 id="tab3" class="tab">Employment Details</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "apiexp-page" ) );
								</script>
								<script>									
									function expDynamicCal(iteration) {
										$('.datepicker').live('focus', function(){
											$('#expFromDate'+iteration).datepicker({ 
												maxDate: new Date,
												dateFormat: 'dd/mm/yy',
												changeMonth: true,
												changeYear: true,
												yearRange: "-100:+0"
											});
										});
										$('.datepicker').live('focus', function(){
											$('#expToDate'+iteration).datepicker({ 
												maxDate: new Date,
												dateFormat: 'dd/mm/yy',
												changeMonth: true,
												changeYear: true,
												yearRange: "-100:+0"
											});
										});
									}
									function getExperinceDts(){
							<%			if(request.getAttribute("ExpDtsList")!=null){
											ArrayList ExpDtsList =(ArrayList)request.getAttribute("ExpDtsList");
											if(ExpDtsList!=null && ExpDtsList.size()>0){
												Iterator mit = ExpDtsList.iterator();
												int k = 0;
												byte[] docImage1=null;
												while(mit.hasNext()){
													EmployeeExpDetailsTbl empExpDtsBean	=	(EmployeeExpDetailsTbl)mit.next(); 
													if(k>=0){%>
														addRowForExpDts();
							<%						}if(empExpDtsBean.getIndustryName()!=null){%>
														document.getElementById("expIndustry<%=k%>").value	 =	'<%=empExpDtsBean.getIndustryName()%>';
							<%						}if(empExpDtsBean.getEmployer()!=null){%>
														document.getElementById("expEmployer<%=k%>").value	 =	'<%=empExpDtsBean.getEmployer()%>';
							<%						}if(empExpDtsBean.getFromDate()!=null){%>
														document.getElementById("expFromDate<%=k%>").value	 =	'<%=sdf.format(empExpDtsBean.getFromDate())%>';
							<%						}if(empExpDtsBean.getToDate()!=null){%>
														document.getElementById("expToDate<%=k%>").value	 =	'<%=sdf1.format(empExpDtsBean.getToDate())%>';
							<%						}if(empExpDtsBean.getJobPost()!=null){%>
														document.getElementById("expJobOrPost<%=k%>").value	 =	'<%=empExpDtsBean.getJobPost()%>';
							<%						}if(empExpDtsBean.getTempPermanent()!=null){%>
														$("#expTempOrPermanent<%=k%> option[value='<%=empExpDtsBean.getTempPermanent()%>']").attr("selected","selected");
							<%						}if(empExpDtsBean.getEmployeeExpId()!=null){%>
														document.getElementById("employeeExpId<%=k%>").value	 =	'<%=empExpDtsBean.getEmployeeExpId()%>';
							<%						}if(empExpDtsBean.getImagePath()!=null && !empExpDtsBean.getImagePath().equals("")){												
														docName	=	empExpDtsBean.getImagePath();
														docImage1=Base64.encodeBase64(empExpDtsBean.getExpUploadFiles());													%>					
														document.getElementById("filee<%=k%>").style.display='none';
														document.getElementById("expImageLink<%=k%>").style.display='table-row';
														document.getElementById("expImageLink<%=k%>").innerHTML	 =	'<%=docName%>';
														document.getElementById("expImageLink<%=k%>").style.textDecoration="underline";
														document.getElementById("expImageData<%=k%>").value		 =	'<%=new String(docImage1)%>';											
							<%						}else{%>
															document.getElementById("filee<%=k%>").style.display='table-row';
															document.getElementById("expImageLink<%=k%>").style.display='none';
							<%							
													}
													k++;
												}%>											
												document.getElementById("expSave").style.display	=	"none";
												document.getElementById("expReset1").style.display	=	"none";
							<%				}else{%>
												addRowForExpDts();
												document.getElementById("expUpdate").style.display	=	"none";
							<%				}%>
											document.getElementById("expEmpId").value	 	=	'<%=request.getAttribute("expEmpId")%>';
											document.getElementById("expEmpName").value		=	'<%=request.getAttribute("expEmpName")%>';
							<%			}else{ %>
											addRowForExpDts();
											document.getElementById("expUpdate").style.display	=	"none";
							<%			}  	   %>
									}
									
									function addRowForExpDts(){
										var mlastRow=document.getElementById('expDtsTbl').rows.length-1;
										var tbl = document.getElementById('expDtsTbl');
										var lastRow = tbl.rows.length;
										// if there's no header row in the table, then iteration = lastRow + 1
										if(lastRow < 20){
										//if(lastRow < 7){
											var iteration = lastRow-1;
											var row = tbl.insertRow(lastRow);
											if(lastRow ==0)
											$(row).addClass('hder');
										
											if(mlastRow==-1) {
												var cell0 = row.insertCell(0);
												var textNode = document.createTextNode('Industry');
												cell0.appendChild(textNode);
												
												var cell1 = row.insertCell(1);
												var textNode = document.createTextNode('Employer');
												cell1.appendChild(textNode);
												
												var cell2 = row.insertCell(2);
												var textNode = document.createTextNode('From Date');
												cell2.appendChild(textNode);
												
												var cell3 = row.insertCell(3);
												var textNode = document.createTextNode('To Date');
												cell3.appendChild(textNode);
												
												var cell4 = row.insertCell(4);
												var textNode = document.createTextNode('Job / Post');
												cell4.appendChild(textNode);
												
												var cell5 = row.insertCell(5);
												var textNode = document.createTextNode('Temp / Permanent');
												cell5.appendChild(textNode);
												
												var cell6 = row.insertCell(6);
												var textNode = document.createTextNode('Upload File');
												cell6.appendChild(textNode);
												
												var cell7 = row.insertCell(7);
												var textNode = document.createTextNode('Delete');
												cell7.appendChild(textNode);
												
												var iteration = 0;
												var row = tbl.insertRow(1);
												mlastRow=0;
											}
											document.getElementById('expDtsTblLength').value=iteration;
											if(mlastRow>=0){
												// create a new cell   --0 type of text field
												var cell10 		= 	row.insertCell(0);
												var el0 		= 	document.createElement('input');
												el0.name 		= 	'expIndustry' + iteration;
												el0.id 			= 	'expIndustry' + iteration;
												el0.type		=	'text';
												cell10.align	=	'center'
												el0.className	=	'input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]';		
												cell10.appendChild(el0);
												// create a new cell   --1 text field name
												var cell1 = row.insertCell(1);
												var el1 = document.createElement('input');
												el1.type = 'text';
												el1.name = 'expEmployer' + iteration;
												el1.id = 'expEmployer' + iteration;
												//el1.size = '10';
												el1.className	=	"input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]";
												cell1.align	=	'center'
												var el1h = document.createElement('input');
												el1h.type = 'hidden';
												el1h.name = 'employeeExpId' + iteration;
												el1h.id = 'employeeExpId' + iteration;		
												cell1.appendChild(el1);	
												cell1.appendChild(el1h);	
												// create a new cell   --2 text field value
												var cell2 = row.insertCell(2);
												var el2 = document.createElement('input');
												el2.type = 'text';
												el2.name = 'expFromDate' + iteration;
												el2.id = 'expFromDate' + iteration;
												el2.className	=	"input_field_medium validate[optional,custom[custdate]] text-input datepicker";
												cell2.align	=	'center'
												cell2.appendChild(el2);
												// create a new cell   --3 //text filed size  
												var cell3 = row.insertCell(3);
												var el3 = document.createElement('input');
												el3.type = 'text';
												el3.name = 'expToDate' + iteration;
												el3.id = 'expToDate' + iteration;
												//el3.size = '16';
												el3.className	=	"input_field_medium validate[optional,custom[custdate],future[#expFromDate"+iteration+"],past[now]] text-input datepicker";
												cell3.align	=	'center'
												cell3.appendChild(el3);	
												// create a new cell   --4 //text field validation 
												var cell14 		= 	row.insertCell(4);
												var el4 		= 	document.createElement('input');
												el4.name 		= 	'expJobOrPost' + iteration;
												el4.id 			= 	'expJobOrPost' + iteration;
												el4.type		=	'text';
												el4.className	=	'input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]';			
												cell14.align	=	'center'											
												cell14.appendChild(el4);
												// create a new cell   --5 //text field validation 
												var cell15 		= 	row.insertCell(5);
												var el5 		= 	document.createElement('SELECT');
												//el5.type		=	'text';
												el5.name 		= 	'expTempOrPermanent' + iteration;
												el5.id 			= 	'expTempOrPermanent' + iteration;
												el5.className	=	'input_field_mdropdown validate[optional]';
												cell15.align	=	'center'
												var objOption 	= 	document.createElement('option') ;  
												objOption.text	=	"Select"; 
												objOption.value	=	"";
												var objOption1 	= 	document.createElement('option') ;  
												objOption1.text	=	"Temporary"; 
												objOption1.value=	"Temporary";
												var objOption2 	= 	document.createElement('option') ;  
												objOption2.text	=	"Permanent"; 
												objOption2.value=	"Permanent";
												el5.options.add(objOption) 
												el5.options.add(objOption1)
												el5.options.add(objOption2)
									
												var el5h 		= 	document.createElement('input');
												el5h.type		=	'hidden';
												el5h.style.width=	'60px';
												el5h.name 		= 	'expImageData' + iteration;
												el5h.id 		= 	'expImageData' + iteration;				
												cell15.appendChild(el5h);
												cell15.appendChild(el5);												
												//create a cell for delete --6												
												var cell16 		= 	row.insertCell(6);
												var el6 		= 	document.createElement('input');
												el6.type		=	'file';
												el6.name 		= 	'uploads['+iteration+']';
												el6.id 			= 	'filee' + iteration;
												cell16.align	=	'center'
												var el6h 		= 	document.createElement('a');
												el6h.onclick	=	function(){ showBlogImage1(iteration,'','')};
												el6h.name 		= 	'expImageLink' + iteration;
												el6h.id 		= 	'expImageLink' + iteration;
												cell16.align	=	'center'				
												cell16.appendChild(el6h);
												cell16.appendChild(el6);
												
												var cell11 = row.insertCell(7);
												var el11 = document.createElement('img');
												el11.name = 'expRowDel' + iteration;
												el11.id = 'expRowDel' + iteration;
												el11.src="images/delete.png";
												el11.onclick = function(){deleteRecordFromExpDtsTbl(iteration)};
												cell11.appendChild(el11);
												expDynamicCal(iteration);
												$('#expForm').validationEngine();
											}
										}else{
											jQuery.blockUI({ 
												theme:     true, 
												title:    'Qualification Details', 
												message:  'Can Not Allow More Than 20 Rows ', 
												timeout:   2000 
											});
										}	
									}
									function showBlogImage1(iteration, title,type){
										var docImage	=	document.getElementById("expImageData"+iteration).value;	
										//console.log(image);
										$('#blog-image-modal').empty();
										image = 'data:image/jpg;base64,'+docImage;
										var $img = $("<img />").attr("src", image).attr("alt", title); // Create an image element and set it's src and alt attributes. This can be shortened with attr({src: im_url, alt: title}); instead of double .attr methods.
										$('#blog-image-modal').append($img);
										$('#blog-image-modal').dialog({modal: true, title: title, zIndex: 10000, autoOpen: true,width: '640px'});
									}
									//Delete from Experience Table
									function deleteRecordFromExpDtsTbl(index) {
										document.getElementById('expRowDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
										.html('<div><h6><br> Do you want to Delete?</h6></div>')
										.dialog({
											modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
											width: 'auto', resizable: false,
											buttons: {
												No: function () {
													$(this).dialog("close");
													document.getElementById('expRowDel' + index).onclick			=	function(){deleteRecordFromExpDtsTbl(index)};
												},
												Yes: function () {
													var length=document.getElementById('expDtsTbl').rows.length-1;
													document.getElementById("expDtsTbl").deleteRow(index+1);
													for(var i=index+1;i<=length-1;i++) {
														(function(i) {
															var j	=	i-1;
															document.getElementById('expIndustry'+i).id			=	'expIndustry' + j;
															document.getElementById('expIndustry'+j).name		=	'expIndustry' + j;
															document.getElementById('expEmployer'+i).id			=	'expEmployer' + j;
															document.getElementById('expEmployer'+j).name		=	'expEmployer' + j;
															document.getElementById('expFromDate' + i).id		=	'expFromDate' + j;
															document.getElementById('expFromDate' + j).name		=	'expFromDate' + j;
															document.getElementById('expFromDate' + j).setAttribute('class','input_field_medium validate[optional,custom[custdate]] text-input datepicker');  
															document.getElementById('expToDate' + i).id			=	'expToDate' + j;
															document.getElementById('expToDate' + j).name		=	'expToDate' + j;
															document.getElementById('expToDate' + j).setAttribute('class','input_field_medium validate[optional,custom[custdate],future[#expFromDate'+j+'],past[now]] text-input datepicker');  
															document.getElementById('expJobOrPost' + i).id		=	'expJobOrPost' + j;
															document.getElementById('expJobOrPost' + j).name	=	'expJobOrPost' + j;
															document.getElementById('expTempOrPermanent' + i).id	=	'expTempOrPermanent' + j;
															document.getElementById('expTempOrPermanent' + j).name	=	'expTempOrPermanent' + j;
															document.getElementById('expImageData' + i).id		=	'expImageData' + j;
															document.getElementById('expImageData' + j).name	=	'expImageData' + j;
															document.getElementById('filee' + i).id				=	'filee' + j;
															document.getElementById('filee' + j).name			=	'uploads['+j+']';	
															document.getElementById('expRowDel' + i).id			=	'expRowDel' + j;
															document.getElementById('expRowDel' + j).name		=	'expRowDel' + j;
															document.getElementById('expRowDel' + j).onclick	=	function(){deleteRecordFromExpDtsTbl(j)};
														}(i));	
													}
													document.getElementById('expDtsTblLength').value		=	length-1;
													if(document.getElementById('expDtsTblLength').value == 0) {
														//document.getElementById("serviceTbl").deleteRow(0);
														document.getElementById("expDtsTbl").style.display ="none";
													}
													$(this).remove();
												}
											},
											close: function (event, ui) {
												$(this).remove();
												if(document.getElementById('expDtsTblLength').value != 0){
													document.getElementById('expRowDel' + index).onclick			=	function(){deleteRecordFromExpDtsTbl(index)};
												}
											}
										});
									}	
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#expEmpId" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #expEmpId ").val( ui.item.id );												
												document.getElementById("expEmpId").readOnly=true;
												$( "#expEmpName" ).val( ui.item.name );
												document.getElementById("expEmpName").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("expEmpId").value='';
													document.getElementById("expEmpName").value='';
													return false;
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
											.append( "<a>" + item.id + "-" + item.name + "</a>" )
											.appendTo( ul );
											
										};										
									});
									
									function setExpDts(target){
										if(target=="searchExperienceDetails"){
											document.expForm.dispatch.value=target;
											document.expForm.submit();
										}else{
											var flag =$("#expForm").validationEngine('validate');
											if(flag){
												var length = document.getElementById('expDtsTblLength').value;
												if(document.getElementById("expEmpId").value==''){
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Employment Details', 
														message:  'Please Select Employee Id', 
														timeout:   2000 
													});
													return false;
												}
												if(parseFloat(length)>=0){
													if(flag){
														document.expForm.dispatch.value=target;
														document.expForm.submit();
													}
												}else{
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Employment Details', 
														message:  'Please Select Atleast One Row', 
														timeout:   2000 
													});
													return false;
												}
											}
										}
									}
									function reSetExpDts(){
										document.getElementById("expEmpId").value		=	"";
										document.getElementById("expEmpName").value		=	"";
										document.getElementById("expEmpId").readOnly	=	false;
										document.getElementById("expEmpName").readOnly	=	false;
										if(document.getElementById("expDtsTblLength").value>=0){
											var len	=	document.getElementById("expDtsTblLength").value;
											for(var i=0;parseInt(i)<=parseInt(len);i++){
												document.getElementById("expDtsTbl").deleteRow(1);
											}
											document.getElementById("expDtsTblLength").value=0;
										}
									}
									function clearExpDts(){
										document.getElementById("expEmpId").value		=	"";
										document.getElementById("expEmpName").value		=	"";
										document.getElementById("expEmpId").readOnly	=	false;
										document.getElementById("expEmpName").readOnly	=	false;
									}

								</script>
									<table width="100%" border="0">									
										<tr>
											<td>
												<table width="100%" border="0">
													<tr>
														<td colspan="11" align="left"><fieldset class="step"><legend>Employment Details</legend></fieldset></td>													
													</tr>
													<tr>
														<td  width="20%" align="right">Employee Id<span class="mandatory">*</span> </td>
														<td width="25%"><input type="text" width="20" id="expEmpId" name="expEmpId">
															<input type="reset" width="10" id="expReset" name="expReset" value="Clear" onClick="clearExpDts()";>
															<input type="button" width="10" id="expSearch" name="expSearch" value="Fetch" onClick="setExpDts('searchExperienceDetails')";>
														</td>
														<td  width="15%" align="right">Employee Name </td>
														<td width="40%"><input type="text" id="expEmpName" name="expEmpName" readonly /></td>	
													</tr>
													<tr>
													</tr>
													<tr>
														<td colspan="6">
															<table width="100%" border="0" id="expDtsTbl">
															<!--	<tr class="hder">
																	<td>Industry</td>
																	<td>Employer</td>
																	<td>From date</td>
																	<td>To date</td>
																	<td>Job / Post</td>
																	<td>Temp / Permanent</td>
																	<td>Delete</td>
																</tr>
																<tr>
																	<td align="center"><input type="text" name="expIndustry1" id="expEduType1"/></td>
																	<td align="center"><input type="text" name="expEmployer1" id="expEmployer1"/></td>
																	<td align="center"><input type="text" name="expFromDate1" id="expFromDate1" placeholder="DD/MM/YYYY"   readOnly>
																					   <input type="hidden" name="employeeExpId1" id="employeeExpId1"/>
																	</td>
																	<td align="center"><input type="text" name="expToDate1" id="expToDate1" placeholder="DD/MM/YYYY" readOnly> </td>
																	<td align="center"><input type="text" name="expJobOrPost1" id="expJobOrPost1"/></td>
																	<td align="center"><input type="text" name="expTempOrPermanent1" id="expTempOrPermanent1"/></td>														
																</tr>-->
															</table>
														</td>
													</tr>
													<tr>
														<td colspan="4" align="right">
															<input type="button" id="expBtnAdd" value="Add Row" onClick="addRowForExpDts()">
														</td>
													</tr>													
													<tr>
														<input type="hidden" id="expDtsTblLength" name="expDtsTblLength" value="0">
													</tr>
												</table>
											</td>
										</tr>
										<tr align="right">
											<td>
												<input type="button" id="expSave" value="Save" name="expSave" class="input_field_medium" style="height:25px;width:85px" onclick="setExpDts('saveExperienceDetails');"/>
												<input type="button" id="expReset1" value="Reset" name="expReset1" class="input_field_medium" style="height:25px;width:85px" onclick="reSetExpDts()"/>
												<input type="button" id="expUpdate" value="Update" name="expUpdate" class="input_field_medium" style="height:25px;width:85px" onclick="setExpDts('updateExperienceDetails');"/>
											</td>
										</tr>
									</table>
									<input type="hidden" id="dispatch" name="dispatch" />
							</div>
						</form>
						<!-- End Of Employment Details-->
						<!-- START Of PERSONAL Details-->
						<form name="perForm" id="perForm"  method="post" action="saveHrEmployee.do">
							<div class="tab-page" id="apiper-page">
								<h2 id="tab4" class="tab">Personal Details</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "apiper-page" ) );
								</script>
								<script>		
									
									         $(function() {
												var date = new Date();
										  		var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#birthDate').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });

											   
											});
											$(function() {
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#since').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });
											   
											});
											$(function() {
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#dOB1').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });
											   
											});
									/* $(function() {
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#actualDateofBirth').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });
											   
											}); */
										$(function() {
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#examinationDate').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });
											   
											});	
										$(function() {
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#lastExamination').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });
											   
											});	
										
									function dynamicCal(iteration) {
										var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											  $('#dOB'+iteration).datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });
										
									}
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#perempId" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #perempId ").val( ui.item.id );												
												document.getElementById("perempId").readOnly=true;
												$( "#perempName" ).val( ui.item.name );
												document.getElementById("perempName").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("perempId").value='';
													document.getElementById("perempName").value='';
													return false;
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
											.append( "<a>" + item.id + "-" + item.name + "</a>" )
											.appendTo( ul );
											
										};	
										
									});
									function getPersonalDts(){
									
									<%		if(request.getAttribute("perempId") != null) {	
												if (request.getAttribute("empperBean")!= null) { 
													empperform =	(EmployeePersonalDetailsTbl)request.getAttribute("empperBean");
													if(empperform.getEmployeeProfDetailsTbl().getEmployeeId()!=null){%>
														document.getElementById("perempId").value='<%=empperform.getEmployeeProfDetailsTbl().getEmployeeId()%>'
											<%		}else{%>
														document.getElementById("perempId").value='';
											<%		}if(empperform.getEmpName()!=null){%>
														document.getElementById("perempName").value='<%=empperform.getEmpName()%>'
											<%		}else{%>
														document.getElementById("perempName").value='';
											<%		}if(empperform.getMasterGenderTbl()!=null){%>
														$("select[name='gender'] option[value='<%=empperform.getMasterGenderTbl().getGenderId()%>']").attr("selected", true);
											<%		}else{%>
														$("select[name='gender'] option[value='']").attr("selected", true);
											<%		}if(empperform.getMasterBloodGroupTbl()!=null){%>
														$("select[name='bloodGroup'] option[value='<%=empperform.getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
											<%		}else{%>
														$("select[name='bloodGroup'] option[value='']").attr("selected", true);
											<%		}if(empperform.getBirthDate()!=null){%>
														document.getElementById("birthDate").value='<%=sdf.format(empperform.getBirthDate())%>'
											<%		}else{%>
														document.getElementById("birthDate").value=''
											<%		}if(empperform.getMartialStatus()!=null){%>
														$("select[name='maritalStatus'] option[value='<%=empperform.getMartialStatus()%>']").attr("selected", true);
											<%		}else {%>
														$("select[name='maritalStatus'] option[value='']").attr("selected", true);
											<%		}if(empperform.getBirthPlace()!=null){%>
														document.getElementById("birthplace").value='<%=empperform.getBirthPlace()%>'
											<%		}else{%>
														document.getElementById("birthplace").value='';
											<%		}if(empperform.getSince()!=null){%>
														document.getElementById("since").value='<%=sdf.format(empperform.getSince())%>'
											<%		}else{%>
														document.getElementById("since").value=''
											<%		}if(empperform.getMasterCountryTbl()!=null){%>
														$("select[name='countryofbirth'] option[value='<%=empperform.getMasterCountryTbl().getCountryId()%>']").attr("selected", true);
											<%		}else{%>
														$("select[name='countryofbirth'] option[value='']").attr("selected", true);
											<%		}if(empperform.getMasterStateTbl()!=null){%>
														$("select[name='state'] option[value='<%=empperform.getMasterStateTbl().getStateId()%>']").attr("selected", true);
											<%		}else{%>
														$("select[name='state'] option[value='']").attr("selected", true);
											<%		}if(empperform.getMasterReligionTbl()!=null){%>
														$("select[name='religion'] option[value='<%=empperform.getMasterReligionTbl().getReligionId()%>']").attr("selected", true);
											<%		}else{%>
														$("select[name='religion'] option[value='']").attr("selected", true);
											<%		}if(empperform.getMasterNationalityTbl()!=null){%>
														$("select[name='nationality'] option[value='<%=empperform.getMasterNationalityTbl().getNationalityId()%>']").attr("selected", true);
											<%		}else{%>
														$("select[name='nationality'] option[value='']").attr("selected", true);
											<%		}if(empperform.getIdentificationMark()!=null){%>
														document.getElementById("identificationMark").value='<%=empperform.getIdentificationMark()%>'
											<%		}else{%>
														document.getElementById("identificationMark").value=''
											<%		}if(empperform.getPhysicalInfirmity()!=null){%>
														document.getElementById("physicalInfirmity").value='<%=empperform.getPhysicalInfirmity()%>'
											<%		}else{%>
														document.getElementById("physicalInfirmity").value=''
											<%		}if(empperform.getExaminationDate()!=null){%>
														document.getElementById("examinationDate").value='<%=sdf.format(empperform.getExaminationDate())%>'
											<%		}else{%>
														document.getElementById("examinationDate").value=''
											<%		}if(empperform.getResults()!=null){%>
														document.getElementById("results").value='<%=empperform.getResults()%>'
											<%		}else{%>
														document.getElementById("results").value=''
											<%		}if(empperform.getLastExamination()!=null){%>
														document.getElementById("lastExamination").value='<%=sdf.format(empperform.getLastExamination())%>'
											<%		}else{%>
														document.getElementById("lastExamination").value=''
											<%		}if(empperform.getDiagnosis()!=null){%>
														document.getElementById("diagnosis").value='<%=empperform.getDiagnosis()%>'
											<%		}else{%>
														document.getElementById("diagnosis").value=''
											<%		}if(empperform.getHeight()!=null){%>
														document.getElementById("height").value='<%=empperform.getHeight()%>'
											<%		}else{%>
														document.getElementById("height").value=''
											<%		}if(empperform.getWeight()!=null){%>
														document.getElementById("weight").value='<%=empperform.getWeight()%>'
											<%		}else{%>
														document.getElementById("weight").value=''
											<%		}if(empperform.getWaist()!=null){%>
														document.getElementById("waist").value='<%=empperform.getWaist()%>'
											<%		}else{%>
														document.getElementById("waist").value=''
											<%		}if(empperform.getEyeSight()!=null){%>
														document.getElementById("eyeSight").value='<%=empperform.getEyeSight()%>'
											<%		}else{%>
														document.getElementById("eyeSight").value=''
											<%		}if(empperform.getThoracicCircumInh()!=null){%>
														document.getElementById("thoracicInh").value='<%=empperform.getThoracicCircumInh()%>'
											<%		}else{%>
														document.getElementById("thoracicInh").value=''
											<%		}if(empperform.getThoracicCircumExh()!=null){%>
														document.getElementById("thoracicExh").value='<%=empperform.getThoracicCircumExh()%>'
											<%		}else{%>
														document.getElementById("thoracicExh").value=''
											<%		}if(empperform.getPhysicalConstitution()!=null){%>
														document.getElementById("physConstitution").value='<%=empperform.getPhysicalConstitution()%>'
											<%		}else{%>
														document.getElementById("physConstitution").value=''
											<%		}if(empperform.getNutrition()!=null){%>
														document.getElementById("nutrition").value='<%=empperform.getNutrition()%>'
											<%		}else{%>
														document.getElementById("nutrition").value=''
											<%		}if(empperform.getSensitization()!=null){%>
														document.getElementById("sensitization").value='<%=empperform.getSensitization()%>'
											<%		}else{%>
														document.getElementById("sensitization").value=''
											<%		}if(empperform.getInfluenzaVaccinat()!=null){%>
														document.getElementById("influenzaVaccinat").value='<%=empperform.getInfluenzaVaccinat()%>'
											<%		}else{%>
														document.getElementById("influenzaVaccinat").value=''
											<%		}if(empperform.getTetanusVaccination()!=null){%>
														document.getElementById("tetanusVaccination").value='<%=empperform.getTetanusVaccination()%>'
											<%		}else{%>
														document.getElementById("tetanusVaccination").value=''
											<%		}if(empperform.getOtherVaccinations()!=null){%>
														document.getElementById("otherVaccinations").value='<%=empperform.getOtherVaccinations()%>'
											<%		}else{%>
														document.getElementById("otherVaccinations").value=''
											<%		}if(empperform.getStateOfHealth()!=null){%>
														document.getElementById("stateOfHealth").value='<%=empperform.getStateOfHealth()%>'
											<%		}else{%>
														document.getElementById("stateOfHealth").value=''
											<%		}if(empperform.getWorkCapacity()!=null){%>
														document.getElementById("workCapacity").value='<%=empperform.getWorkCapacity()%>'
											<%		}else{%>
														document.getElementById("workCapacity").value=''
											<%		}if(empperform.getMedicalPathology()!=null){%>
														document.getElementById("medicalPathology").value='<%=empperform.getMedicalPathology()%>'
											<%		}else{%>
														document.getElementById("medicalPathology").value=''
											<%		}if(empperform.getSurgicalPathology()!=null){%>
														document.getElementById("surgicalPathology").value='<%=empperform.getSurgicalPathology()%>'
											<%		}else{%>
														document.getElementById("surgicalPathology").value=''
											<%		} 
													if(empperform.getEmployeePersonalId()!=null){%>
														document.getElementById("peremployeeId").value='<%=empperform.getEmployeePersonalId()%>'
											<%		}else{%>
														document.getElementById("peremployeeId").value=''
											<%		} %>

									<% }
										
												if(request.getAttribute("PerDtsList")!=null){
													ArrayList PerDtsList =(ArrayList)request.getAttribute("PerDtsList");
													if(PerDtsList!=null && PerDtsList.size()>0){
														Iterator mit = PerDtsList.iterator();
														int k = 1;
														while(mit.hasNext()){
															EmployeeFamilyMemberDependentsTbl empFamDtsBean	=	(EmployeeFamilyMemberDependentsTbl)mit.next(); 
															if(k>1){%>
															addRowforFamilyMembers();
									<%						}if(empFamDtsBean.getMasterRelationTbl()!=null){%>
																$("#familyMember<%=k%> option[value='<%=empFamDtsBean.getMasterRelationTbl().getRelationId()%>']").attr("selected","selected");
																$("#familyMember<%=k%> option[value!='<%=empFamDtsBean.getMasterRelationTbl().getRelationId()%>']").attr("disabled","disabled");
									<%						}if(empFamDtsBean.getFamilyMemberName()!=null){%>
																document.getElementById("familyMemberName<%=k%>").value	 =	'<%=empFamDtsBean.getFamilyMemberName()%>';
									<%						} if(empFamDtsBean.getMasterGenderTbl()!=null){%>
																$("#famgender<%=k%> option[value='<%=empFamDtsBean.getMasterGenderTbl().getGenderId()%>']").attr("selected","selected");
																$("#famgender<%=k%> option[value!='<%=empFamDtsBean.getMasterGenderTbl().getGenderId()%>']").attr("disabled","disabled");
									<%						}	if(empFamDtsBean.getDob()!=null ){%>																
																document.getElementById("dOB<%=k%>").value	 =	'<%=sdf.format(empFamDtsBean.getDob())%>';
									<%						}if(empFamDtsBean.getMasterBloodGroupTbl()!=null ){%>
																$("#perbloodGroup<%=k%> option[value='<%=empFamDtsBean.getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected","selected");
																$("#perbloodGroup<%=k%> option[value!='<%=empFamDtsBean.getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("disabled","disabled");
									<%						}if(empFamDtsBean.getEmployeeFamilyMemberId()!=null){%>
																document.getElementById("employeeFamId<%=k%>").value	 =	'<%=empFamDtsBean.getEmployeeFamilyMemberId()%>';
									<%						}  %>															
									<%					 k++;
														}
													}%>
													
											<%	} %>
												 document.getElementById('perSave').style.display = 'none';
											   document.getElementById('reset').style.display = 'none';
								<% 		}else{ %>
								              document.getElementById('update1').style.display = 'none';
								<%		}%>
										}
						
					
									function addRowforFamilyMembers(){
										var mlastRow=document.getElementById('familyMembersTbl').rows.length-1;
										var tbl = document.getElementById('familyMembersTbl');
										var lastRow = tbl.rows.length;
										// if there's no header row in the table, then iteration = lastRow + 1
										if(lastRow < 20){
										//if(lastRow < 7){
											var iteration = lastRow;
											var row = tbl.insertRow(lastRow);
											// create a new cell   --0 type of text field
											var cell10 = row.insertCell(0);
											var el0 = document.createElement('select');
												el0.type = 'text';
												el0.name = 'familyMember' + iteration;
												el0.id = 'familyMember' + iteration;
												var objOption = document.createElement('option') ;
												objOption.text="Select"; 
												objOption.value="";
												el0.options.add(objOption) 
												el0.className='input_field_mdropdown';
												var objOption = document.createElement('option') ;  
												//el0.size = '40';
												<% try{
														 Hashtable ht=  (Hashtable)application.getAttribute("relationList");
														 ArrayList listOfIds =(ArrayList) ht.get("Ids");
														 Integer id=0; String desc="";
														 int relationId=0;
														 if(famform.getMasterRelationTbl() != null) {
															relationId		=	famform.getMasterRelationTbl().getRelationId(); 
														}
														for(int i=0;i<listOfIds.size();i++){
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString(); %>
															var objOption2 = document.createElement('option') ;  
																objOption2.text="<%=desc%>"; 
																objOption2.value="<%=id%>";
																el0.options.add(objOption2)
														 <% 	} }catch(Exception ex){ex.printStackTrace();} %>
										
												cell10.align	=	'center'
												cell10.appendChild(el0);
											// create a new cell   --1 text field name
											
											var cell1 = row.insertCell(1);
											var el1 = document.createElement('input');
												el1.type = 'text';
												el1.name = 'familyMemberName' + iteration;
												el1.id = 'familyMemberName' + iteration;
												//el1.size = '10';
												el1.className	=	"input_field_medium validate[optional]";
												cell1.align	=	'center';
											var el1h = document.createElement('input');
												el1h.type = 'hidden';
												el1h.name = 'employeeFamId' + iteration;
												el1h.id = 'employeeFamId' + iteration;		
												cell1.appendChild(el1);	
												cell1.appendChild(el1h);		
											// create a new cell   --2 text field value
											var cell2 = row.insertCell(2);
											var el2 = document.createElement('select');
												el2.type = 'text';
												el2.name = 'famgender' + iteration;
												el2.id = 'famgender' + iteration;
												var objOption = document.createElement('option') ;
												objOption.text="Select"; 
												objOption.value="";
												el2.options.add(objOption) 
												el2.className='input_field_mdropdown';
												var objOption = document.createElement('option') ;  
												//el2.size = '40';
												<% try{
														Hashtable ht=  (Hashtable)application.getAttribute("genderList");
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														Integer id=0;
														String desc="";
														int genderId=0;
														 if(famform.getMasterGenderTbl() != null) {
															genderId		=	famform.getMasterGenderTbl().getGenderId(); 
														}
														for(int i=0;i<listOfIds.size();i++){
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString(); %>
															var objOption1 = document.createElement('option') ;  
																objOption1.text="<%=desc%>"; 
																objOption1.value="<%=id%>";
																el2.options.add(objOption1)
														 <% 	} }catch(Exception ex){ex.printStackTrace();} %>
										
												cell2.align	=	'center'
												cell2.appendChild(el2);
											// create a new cell   --3 //text filed size  
											var cell3 = row.insertCell(3);
											var el3 = document.createElement('input');
												el3.type = 'text';
												el3.name = 'dOB' + iteration;
												el3.id = 'dOB' + iteration;
												el3.placeholder	="DD/MM/YYYY"
												//el3.size = '16';
												el3.className	=	"input_field_medium validate[optional, text-input datepicker]";   
												cell3.align	=	'center'
											
												cell3.appendChild(el3);	
											// create a new cell   --4 //text field validation 
											var cell14 = row.insertCell(4);
											var el4 = document.createElement('select');
												el4.type = 'text';
												el4.name = 'perbloodGroup' + iteration;
												el4.id = 'perbloodGroup' + iteration;
												var objOption = document.createElement('option') ;
												objOption.text="Select"; 
												objOption.value="";
												el4.options.add(objOption) 
												el4.className='input_field_mdropdown';
												var objOption = document.createElement('option') ;  
												//el4.size = '40';
												<% try{
														 Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															Integer id=0;
															String desc="";
															int bloodGroupId=0;
															 if(famform.getMasterBloodGroupTbl() != null) {
																 bloodGroupId		=	famform.getMasterBloodGroupTbl().getBloodGroupId(); 
															}
														for(int i=0;i<listOfIds.size();i++){
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString(); %>
															var objOption3 = document.createElement('option') ;  
																objOption3.text="<%=desc%>"; 
																objOption3.value="<%=id%>";
																el4.options.add(objOption3)
														 <% 	} }catch(Exception ex){ex.printStackTrace();} %>
										
												cell14.align	=	'center'
												cell14.appendChild(el4);
											
											//create a cell for delete --5
											var cell11 = row.insertCell(5);
											var el11 = document.createElement('img');
											el11.name = 'rowDel' + iteration;
											el11.id = 'rowDel' + iteration;
											el11.src="images/delete.png";
											el11.onclick = function(){deleteRecordFromFamilyMembersTbl(iteration)};
											cell11.appendChild(el11);
											dynamicCal(iteration);
												document.getElementById("familyMemberDtsTblLength").value	=	lastRow;
										}else{
											jQuery.blockUI({ 
												theme:     true, 
												title:    'Personal Details ', 
												message:  'Can Not Allow More Than 20 Rows ', 
												timeout:   2000 
											});
										}	
									}
										//Delete from QualificationDetails Table
										function deleteRecordFromFamilyMembersTbl(index) {

											document.getElementById('rowDel' + index).onclick			=	"";
											$('<div></div>').appendTo('body')
												.html('<div><h6><br> Do you want to Delete?</h6></div>')
												.dialog({
													modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
													width: 'auto', resizable: false,
													buttons: {
														No: function () {
															$(this).dialog("close");
															document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromFamilyMembersTbl(index)};
														},
														Yes: function () {
															var length=document.getElementById('familyMembersTbl').rows.length-1;
															document.getElementById("familyMembersTbl").deleteRow(index);
															for(var i=index+1;i<=length;i++) {
																(function(i) {
																	var j	=	i-1;
																	document.getElementById('familyMember'+i).id				=	'familyMember' + j;
																	document.getElementById('familyMember'+j).name				=	'familyMember' + j;
																	document.getElementById('familyMemberName'+i).id			=	'familyMemberName' + j;
																	document.getElementById('familyMemberName'+j).name			=	'familyMemberName' + j;
																	document.getElementById('famgender' + i).id					=	'famgender' + j;
																	document.getElementById('famgender' + j).name				=	'famgender' + j;
																	document.getElementById('dOB' + i).id						=	'dOB' + j;
																	document.getElementById('dOB' + j).name						=	'dOB' + j;
																	document.getElementById('perbloodGroup' + i).id				=	'perbloodGroup' + j;
																	document.getElementById('perbloodGroup' + j).name				=	'perbloodGroup' + j;																	
																	document.getElementById('rowDel' + i).id			=	'rowDel' + j;
																	document.getElementById('rowDel' + j).name			=	'rowDel' + j;
																	document.getElementById('rowDel' + j).onclick		=	function(){deleteRecordFromFamilyMembersTbl(j)};
																}(i));	
															}
															document.getElementById('familyMemberDtsTblLength').value		=	length-1;
															if(document.getElementById('familyMemberDtsTblLength').value == 0) {
																//document.getElementById("serviceTbl").deleteRow(0);
																document.getElementById("familyMembersTbl").style.display ="none";
															}
															$(this).remove();
														}
													},
													close: function (event, ui) {
														$(this).remove();
														if(document.getElementById('familyMemberDtsTblLength').value != 0){
															document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromFamilyMembersTbl(index)};
														}
													}
												});
										}
								
									
										/* function setPerDts(target){
											alert("***************in 333 perform Details********************");
											var length = document.getElementById('familyMemberDtsTblLength').value;
											if(document.getElementById("perempId").value==''){
													
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Personal Details', 
															message:  'Please Select Employee Id', 
															timeout:   2000 
														});
														return false;
													}
												if(parseFloat(length)>0){
													
															document.perForm.dispatch.value=target;
															document.perForm.submit();
														
													}else{
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Personal Details', 
															message:  'Please Select Atleast One Row', 
															timeout:   2000 
														});
														return false;
													}
													
												
											} */ 
											
											
									    function setPerDts(target){
											if(target=="searchPersonalDetails"){ 
												document.perForm.dispatch.value=target;
												document.perForm.submit();
											}else{
												var flag =$("#perForm").validationEngine('validate');
												if(flag){
													if(document.getElementById("perempId").value==''){
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Personal Details', 
															message:  'Please Select Employee Id', 
															timeout:   2000 
														});
														return false;
													}else{
														if(flag){
															document.perForm.dispatch.value=target;
															document.perForm.submit();
														}
													}
												}
											}
										}
										
										function setPerDts1(target){	
										document.perForm.dispatch.value=target;
										document.perForm.submit();
										}
											
									function reSetPersonal() {
										document.getElementById("perempId").value		            =	"";
										document.getElementById("perempId").readOnly=false;
										document.getElementById("perempName").value	 	            =	"";
										document.getElementById("results").value		            =	"";
										//document.getElementById("actualDateofBirth").value		    =	"";										
										document.getElementById("identificationMark").value		    =	"";
										document.getElementById("physicalInfirmity").value		    =	"";
										document.getElementById("examinationDate").value		    =	"";
										document.getElementById("lastExamination").value		    =	"";
										document.getElementById("diagnosis").value		            =	"";
										document.getElementById("height").value		                =	"";
										document.getElementById("weight").value		                =	"";
										document.getElementById("waist").value		                =	"";
										document.getElementById("eyeSight").value		            =	"";
										document.getElementById("thoracicInh").value		        =	"";
										document.getElementById("thoracicExh").value		        =	"";
										document.getElementById("physConstitution").value		    =	"";
										document.getElementById("nutrition").value		            =	"";										
										document.getElementById("sensitization").value		        =	"";
										document.getElementById("influenzaVaccinat").value		    =	"";
										document.getElementById("tetanusVaccination").value		    =	"";
										document.getElementById("stateOfHealth").value		        =	"";
										document.getElementById("workCapacity").value		        =	"";
										document.getElementById("medicalPathology").value		    =	"";
										document.getElementById("surgicalPathology").value		    =	"";
										document.getElementById("otherVaccinations").value		    =	"";
										document.getElementById("since").value		                =	"";
										document.getElementById("birthplace").value		            =	"";
										document.getElementById("birthDate").value		            =	"";
										document.getElementById("gender").value		                =	"";
										document.getElementById("bloodGroup").value		            =	"";
										document.getElementById("maritalStatus").value		        =	"";
										document.getElementById("countryofbirth").value		        =	"";
										document.getElementById("state").value		                =	"";
										document.getElementById("religion").value		            =	"";
										document.getElementById("nationality").value		        =	"";
									}

									
									
									function clearPersonal() {
										document.getElementById("perempId").value		            =	"";
										document.getElementById("perempId").readOnly=false;
										document.getElementById("perempName").value	 	            =	"";
									}

									function reSetPerDts(){
										document.getElementById("perempId").value		=	"";
										document.getElementById("perempName").value		=	"";
										document.getElementById("perempId").readOnly	=	false;
										document.getElementById("perempName").readOnly	=	false;
										
									}


								</script>
								<table width="100%" border="0">
									<tr>
										<td colspan="11"> 
											<table width="100%">
												<tbody>
													<tr align="left">
														<td>										
														<fieldset class="step">
														<legend>Personal Data</legend>
														</fieldset>
														</td>
													</tr>
												</tbody>
											</table> 
											
											<table width="100%" border="0">
												<tr>
												<td  width="25%" align="right">Employee Id<span class="mandatory">*</span> </td>
													

												<td><input type="text" id="perempId" name="perempId" class="input_field_medium validate[required]">
												<input type="button" width="10" id="persearch" name="persearch" value="Fetch" onClick="setPerDts('searchPersonalDetails');">
												<input type='button'  value="Clear"  onclick="clearPersonal()"/></td>

												</td>

												<td  width="25%" align="right">Employee Name </td>
												<td width="25%"><input type="text" id="perempName" name="perempName" readOnly class="input_field_medium validate[required]"></td>
												</tr>
												
												 <tr>
													
													<td width="25%" align="right">Gender<span class="mandatory">*</span></td>
													
												<td><select name="gender" id="gender" class="input_field_mdropdown validate[required]" >	
															<option  value="">Select</option>
															<% try{
																Hashtable ht=  (Hashtable)application.getAttribute("genderList");
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																Integer id=0;
																String desc="";
																int genderId=0;
																 if(famform.getMasterGenderTbl() != null) {
																	genderId		=	famform.getMasterGenderTbl().getGenderId(); 
																}
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(id==genderId){ %>
																	<option selected="true" value="<%=id%>" > <%=desc%></option>
																<%  	}	else {  %>
																	   <option value="<%=id%>" > <%=desc%></option>
																 <%     }	
																 } }catch(Exception ex){ex.printStackTrace();} %>
													</select></td>
													<td width="25%" align="right">Blood Group</td>
													<td><select id="bloodGroup"  name="bloodGroup" class="input_field_mdropdown validate[optional]" >
													  <option  value="">Select</option>
															<% try{
																Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																Integer id=0;
																String desc="";
																int bloodGroupId=0;
																 if(famform.getMasterBloodGroupTbl() != null) {
																	 bloodGroupId		=	famform.getMasterBloodGroupTbl().getBloodGroupId(); 
																}
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(id==bloodGroupId){ %>
																	<option selected="true" value="<%=id%>" > <%=desc%></option>
																<%  	}	else {  %>
																	   <option value="<%=id%>" > <%=desc%></option>
																 <%     }	
																 } }catch(Exception ex){ex.printStackTrace();} %>
													</select></td>
													
												</tr>
												
												<tr> 
													<td  width="25%" align="right">Birth Date<span class="mandatory">*</span></td>
													<td  width="25%" >  <input type="text" id="birthDate" name="birthDate" placeholder="DD/MM/YYYY" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
													<td  width="25%" align="right">Marital Status<span class="mandatory">*</span></td>
													<td  width="25%" >
																<select name="maritalStatus" id="maritalStatus" class="input_field_mdropdown validate[required]">
																	<option  value="">Select</option>
																	<option value="Single">Single</option>
																	<option value="Married">Married</option>
																	<option value="Divorced">Divorced</option>	
																</select>
													</td>
												</tr>
												
												<tr >
													<td width="25%" align="right">Birth Place </td>
													<td><input type="text" id="birthplace" name="birthplace" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[20]]" ></td>
													
													<td width="25%" align="right">Since</td>
													<td ><input type="text" id="since" name="since" placeholder="DD/MM/YYYY" class="term input_field_medium validate[custom[custdate],past[now]] text-input datepicker"  ></td>
												</tr>
												<tr>
													
													<td width="25%" align="right" >Country of birth </td>
													<td width="25%"><select id="countryofbirth" name="countryofbirth" class="input_field_mdropdown validate[required]" onChange="getStates(this.value,'state');changeValue(this.value)" />
													  <OPTION value="">Select</OPTION>
													<%
													int coId=0;	
													try{
													Hashtable ht=  (Hashtable)application.getAttribute("countryWithFlagList");
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													Integer id=0; String desc="";int countryId=0;
													if(empperform.getMasterCountryTbl() != null) {
														countryId		=	empperform.getMasterCountryTbl().getCountryId(); 
													} 
													for(int i=0;i<listOfIds.size();i++){
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														String[] couAr=desc.split("@");
														int countryFlag=0;
														if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
															countryFlag=Integer.parseInt(couAr[1]);
															if(countryFlag==1){
																coId=id;
															}
														}
														if( countryId!=0 && id==countryId){ %>
														   <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
													  <%}else if(countryId==0 && countryFlag==1){  %>
														  <option  selected="true" value="<%=id%>"> <%=couAr[0]%></option>
													  <%}else{  %>
														  <option value="<%=id%>"> <%=couAr[0]%></option>
													  <%}		
												   
												 } }catch(Exception ex){ex.printStackTrace();} %>	
												  </select>
												  </td>
													<td width="25%" align="right" >State<span class="mandatory">*</span></td>
													<td width="25%" ><select id="state" name="state" class="input_field_mdropdown validate[required]" />
													<option  value="">Select</option>
												   <% try{
													int lid				=	0;
													lid					=	coId;
													int sid = 0;
													if(empperform.getMasterCountryTbl() != null) {
														lid				=	empperform.getMasterCountryTbl().getCountryId();
													}
													//Hashtable ht= util.getStatesListByCountry(lid);
													Hashtable ht = util.getStatesListForPatReg(lid+"");
													ArrayList listOfIds = (ArrayList)ht.get("Ids");
													Integer id=0;
													String desc="";
													int stateId=0;
													if(empperform.getMasterStateTbl() != null) {
														stateId				=	empperform.getMasterStateTbl().getStateId();
													}
													for(int i=0; i<listOfIds.size();i++){
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														String[] couAr=desc.split("@");
														
														int stateFlag=0;
														if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
															stateFlag=Integer.parseInt(couAr[1]);
															if(stateFlag==1){
																sid=id;
															}
														}																							
														if(stateId!=0 && id==stateId){ %>
														 <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
														 <% }else if(id==1001){  %>
														  <option  selected="true" value="<%=id%>"> <%=couAr[0]%></option>
														<%}else {  %>
															  <option value="<%=id%>"> <%=couAr[0]%></option>
														 <%    }		
													
													} }catch(Exception ex){ex.printStackTrace();}%>
													</select>
												</td>
												</tr>
												<tr >
													<td width="25%" align="right">Religion<span class="mandatory">*</span></td>
													<td width="25%" ><select id="religion"  name="religion" class="input_field_mdropdown validate[required]">
													<option  value="">Select</option>
													<% try{
														 Hashtable ht=  (Hashtable) application.getAttribute("religionList");
														 ArrayList listOfIds =(ArrayList) ht.get("Ids");
														 Integer id=0; String desc="";
														 int religionId=0;
														 if(empperform.getMasterReligionTbl() != null) {
															religionId		=	empperform.getMasterReligionTbl().getReligionId(); 
														}
														 for(int i=0;i<listOfIds.size();i++){
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc =  ht.get(id).toString();
														   if(id==religionId){ %>
																<option selected="true" value="<%=id%>"> <%=desc%></option>
															<% 	}else {  %>
																   <option value="<%=id%>"> <%=desc%></option>
													   <%     }	
														 
													  } }catch(Exception ex){ex.printStackTrace();} %>								
															</select>									</td>
													<td align="right">Nationality<span class="mandatory">*</span></td>
													<td> 
														<select id="nationality"  name="nationality" class="input_field_mdropdown validate[required]">
														<option  value="">Select</option>
														<% try{
															 Hashtable ht=  (Hashtable)application.getAttribute("nationalityList");
															 ArrayList listOfIds =(ArrayList)ht.get("Ids");
															 int id=0; String desc="";Byte nFlag=0;
															 Integer nationalityId=0;
															if(empperform.getMasterNationalityTbl() != null) {
																nationalityId		=	empperform.getMasterNationalityTbl().getNationalityId(); 
															}
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();%>
																	   <option value="<%=id%>"> <%=desc%></option>
														   <%     
															} }catch(Exception ex){ex.printStackTrace();} %>	
														</select>
													</td>
																		 
												</tr>
												
											</table>
										</td>
									</tr>
									<tr align="left">
										<td colspan="11 align="left">
											<fieldset class="step">
											<legend>Additional Details </legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td width="25%" align="right" class="md" style="display:none;">Actual Date of Birth</td>
										<td width="25%" style="display:none;"><input type="text" id="actualDateofBirth" name="actualDateofBirth"  placeholder="DD/MM/YYYY" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>        </td>
									</tr>
									<tr>
										<td width="25%" align="right" class="md">Identification Mark</td>
										<td width="25%" ><textarea id="identificationMark" name="identificationMark" style="text-transform:capitalize;" cols="50" rows="3" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[80]]" ></textarea>        </td>
									
									
										<td width="25%" align="right">Physical Infirmity<span class="mandatory">*</span></td>
										<td width="25%" ><textarea id="physicalInfirmity" name="physicalInfirmity" style="text-transform:capitalize;" cols="50" rows="3" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[80]]" ></textarea>          </td>
									</tr>
					
						
									<tr align="left">
										<td colspan="11" align="left"><fieldset class="step"><legend>Family members / Dependents</legend></fieldset></td>													
									</tr>												
									<tr>
										<td colspan="6">
											<table width="100%" border="0" id="familyMembersTbl">
												<tr class="hder">
													<td>Family Member<span class="mandatory">*</span></td>
													<td>Name<span class="mandatory">*</span></td>
													<td>Gender</td>
													<td>DOB</td>
													<td>Blood Group</td>
													
												</tr>
												<tr>
													<td align="center">
															<select name="familyMember1"	id="familyMember1" class="input_field_mdropdown" class="input_field_mdropdown validate[required]">
																	<option  value="">Select</option>
																	<% try{
																		 Hashtable ht=  (Hashtable)application.getAttribute("relationList");
																		 ArrayList listOfIds =(ArrayList) ht.get("Ids");
																		 Integer id=0; String desc="";
																		 int relationId=0;
																		 if(famform.getMasterRelationTbl() != null) {
																			relationId		=	famform.getMasterRelationTbl().getRelationId(); 
																		}
																		 for(int i=0;i<listOfIds.size();i++){
																			id = Integer.parseInt(listOfIds.get(i).toString());
																			desc =  ht.get(id).toString();
																		   if(id==relationId){ %>
																				<option selected="true" value="<%=id%>"> <%=desc%></option>
																			<% 	}else {  %>
																				   <option value="<%=id%>"> <%=desc%></option>
																	   <%     }	
																		 
																	  } }catch(Exception ex){ex.printStackTrace();} %>
																	</select>
													</td>
														
													<td align="center"><input type="text" name="familyMemberName1" id="familyMemberName1"  class="input_field_mdropdown validate[required]" /> 
														<input type="hidden" name="employeeFamId1" id="employeeFamId1"   />
													</td>
													<td align="center">
														<select name="famgender1" id="famgender1" class="input_field_mdropdown validate[optional]" >	
															<option  value="">Select</option>
															<% try{
																Hashtable ht=  (Hashtable)application.getAttribute("genderList");
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																Integer id=0;
																String desc="";
																int genderId=0;
																 if(famform.getMasterGenderTbl() != null) {
																	genderId		=	famform.getMasterGenderTbl().getGenderId(); 
																}
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(id==genderId){ %>
																	<option selected="true" value="<%=id%>" > <%=desc%></option>
																<%  	}	else {  %>
																	   <option value="<%=id%>" > <%=desc%></option>
																 <%     }	
																 } }catch(Exception ex){ex.printStackTrace();} %>
													</select></td>
													<td align="center"><input type="text" name="dOB1" id="dOB1" placeholder="DD/MM/YYYY" class="term input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker"/></td>
													<td align="center"><select id="perbloodGroup1"  name="perbloodGroup1" class="input_field_mdropdown validate[optional]" >
													  <option  value="">Select</option>
															<% try{
																Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																Integer id=0;
																String desc="";
																int bloodGroupId=0;
																 if(famform.getMasterBloodGroupTbl() != null) {
																	 bloodGroupId		=	famform.getMasterBloodGroupTbl().getBloodGroupId(); 
																}
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(id==bloodGroupId){ %>
																	<option selected="true" value="<%=id%>" > <%=desc%></option>
																<%  	}	else {  %>
																	   <option value="<%=id%>" > <%=desc%></option>
																 <%     }	
																 } }catch(Exception ex){ex.printStackTrace();} %>
													</select></td>
																											
												</tr>
											</table>
										</td>
									</tr>
									<tr id="familyMembersId">
										<td colspan="4" align="right">
											<input type="button" id="btnAdd" value="Add Row" onClick="addRowforFamilyMembers()">
										</td>
									</tr>
									
									<tr>
										<input type="hidden" id="familyMemberDtsTblLength" name="familyMemberDtsTblLength" value="1">
									</tr>
									<tr align="left">
										<td colspan="11" align="left">
											<fieldset class="step">
											<legend>Health Details</legend>
											</fieldset>
										</td>
									</tr>
									
									<tr>
										<td width="25%" align="right">Examination Date</td>
										<td><input type="text" id="examinationDate" name="examinationDate" placeholder="DD/MM/YYYY" class="term input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker"></td>
										<td width="25%" align="right">Result</td>
										<td><input type="text" id="results" name="results" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[80]]"></td>									
									</tr>								
									<tr> 
										<td  width="25%" align="right">Last Examination</td>
										<td  width="25%" >  <input type="text" id="lastExamination" name="lastExamination" placeholder="DD/MM/YYYY" class="term input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker" /></td>
										<td  width="25%" align="right">Diagnosis</td>
										<td  width="25%" ><input type="text" id="diagnosis" name="diagnosis" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]" /></td>
									</tr>								
									<tr >
										<td width="25%" align="right">Height</td>
										<td><input type="text" id="height" name="height" class="input_field_medium validate[optional,custom[integer],maxSize[5]]"></td>
										
										<td width="25%" align="right">Weight</td>
										<td><input type="text" id="weight" name="weight" class="input_field_medium validate[optional,custom[integer],maxSize[5]]" ></td>
									</tr>
									<tr>
										
										<td width="25%" align="right" >Waist </td>
										<td width="25%"><input type="text" id="waist" name="waist" class="input_field_medium validate[optional,custom[integer],maxSize[5]]" /> </td>
									
										<td width="25%" align="right" >Eye-Sight</td>
										<td width="25%" ><input type="text" id="eyeSight" name="eyeSight"  class="input_field_medium validate[optional,custom[integer],maxSize[5]]" /></td>
									</tr>
									<tr >
										<td width="25%" align="right">Thoracic circum.inh.</td>
										<td width="25%" ><input type="text" id="thoracicInh"  name="thoracicInh" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]" ></td>
										<td align="right">Thoracic circum.exh.</td>
										<td><input type="text" id="thoracicExh"  name="thoracicExh" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]"/></td>									 
									</tr>								
									<tr >
										<td width="25%" align="right">Phys.constitution</td>
										<td width="25%" ><input type="text" id="physConstitution"  name="physConstitution" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]"></td>
										<td align="right">Nutrition</td>
										<td><input type="text" id="nutrition" name="nutrition" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]"/></td>									 
									</tr>							
									<tr >
										<td width="25%" align="right">Sensitization</td>
										<td width="25%" ><input type="text" id="sensitization"  name="sensitization" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]" ></td>
										<td align="right">Influenza vaccination</td>
										<td><input type="text" id="influenzaVaccinat"  name="influenzaVaccinat" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]"/></td>
										 
									</tr>
									<tr >
										<td width="25%" align="right">Tetanus vaccination</td>
										<td width="25%" ><input type="text" id="tetanusVaccination"  name="tetanusVaccination" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]"></td>
										<td align="right">Other vaccinations</td>
										<td><input type="text" id="otherVaccinations"  name="otherVaccinations" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]"/></td>									 
									</tr>
									<tr >
										<td width="25%" align="right">State of health</td>
										<td width="25%" ><input type="text" id="stateOfHealth"  name="stateOfHealth" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]"></td>
										<td align="right">Work capacity</td>
										<td><input type="text" id="workCapacity"  name="workCapacity" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]"/></td>
										 
									</tr>
									<tr >
										<td width="25%" align="right">Medical pathology</td>
										<td width="25%" ><input type="text" id="medicalPathology"  name="medicalPathology" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]"></td>
										<td align="right">Surgical pathology</td>
										<td><input type="text" id="surgicalPathology" name="surgicalPathology" class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[30]]"/></td>
										 
									</tr>
									<tr>
										<td colspan="100" align="right">
											<input type="button" id="perSave" value="Save" name="perSave"class="input_field_medium"  style="height:25px;width:85px"onclick="setPerDts('savePersonalDetails');"  />
											<input type='button'  id ="reset" value="Reset" name="reset"  class="input_field_medium" style="height:25px;width:85px" onclick="reSetPersonal()"/>
											<input type="button" id="update1" value="Update" name="update" class="input_field_medium"  style="height:25px;width:85px" onclick="setPerDts('updatePersonalDetails');"/>
										</td>
									</tr>	
								</table>
								<input type="hidden" id="peremployeeId" name="peremployeeId" />
								<input type="hidden" id="dispatch" name="dispatch" />
							</div>
						</form>
						<!-- END Of PERSONAL Details TAB-->
						<!-- Start Of Contact Details TAB-->
						<form name="contForm" id="contForm"  method="post" action="saveHrEmployee.do">
							<div class="tab-page" id="apicon-page">
								<h2 id="tab5" class="tab">Contact Details</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "apicon-page" ) );
								</script>
								<script>									
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#contEmpId" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #contEmpId").val( ui.item.id );												
												document.getElementById("contEmpId").readOnly=true;
												$( "#contEmpName" ).val( ui.item.name );
												document.getElementById("contEmpName").readOnly=true;
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("contEmpId").value='';
													document.getElementById("contEmpName").value='';
													return false;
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
											.append( "<a>" + item.id + "-" + item.name +"</a>" )
											.appendTo( ul );
											
										};	
										
									});
																		
									 function setContDtls(target){
											if(target=="getContDetailsOfEmp"){
												document.contForm.dispatch.value=target;
												document.contForm.submit();
											}else{
												var flag =$("#contForm").validationEngine('validate');
												if(flag){
													if(document.getElementById("contEmpId").value==''){
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Contact Details', 
															message:  'Please Select Employee Id', 
															timeout:   2000 
														});
														return false;
													}else{
														if(flag){
															document.contForm.dispatch.value=target;
															document.contForm.submit();
														}
													}
												}
											}
										}
									
								 	function getContDtlsOfEmp(){				
								<%	     if (request.getAttribute("empContactBean")!= null) { 
											form =	(EmployeeContactDetailsTbl)request.getAttribute("empContactBean");
											if(form.getEmployeeProfDetailsTbl().getEmployeeId()!=null) { %>	
												document.getElementById("contEmpId").value='<%=form.getEmployeeProfDetailsTbl().getEmployeeId()%>'							
								<%	    	} else { %>
												document.getElementById("contEmpId").value='';							
								<%      	}if(form.getEmployeeName()!=null){%>
												document.getElementById("contEmpName").value='<%=form.getEmployeeName()%>'
								<%			}else{%>
												document.getElementById("contEmpName").value='';
								<%			}if(form.getHouseNo()!=null){%>
												document.getElementById("houseNo").value='<%=form.getHouseNo()%>'
								<%			}else{%>
												document.getElementById("houseNo").value='';
								<%			}if(form.getStreet()!=null){%>
												document.getElementById("street").value='<%=form.getStreet()%>'
								<%			}else{%>
												document.getElementById("street").value='';
								<%			}if(form.getPincode()!=null){%>
												document.getElementById("pinCode").value='<%=form.getPincode()%>'
								<%			}else{%>
												document.getElementById("pinCode").value='';
								<%			}if(form.getMasterDistrictTbl().getDistrictId()!=null){%>
												document.getElementById("district").value='<%=form.getMasterDistrictTbl().getDistrictId()%>'
								<%			}else{%>
												document.getElementById("district").value='';
								<%			}if(form.getMasterStateTbl().getStateId()!=null){%>
												document.getElementById("state1").value='<%=form.getMasterStateTbl().getStateId()%>'
								<%			}else{%>
												document.getElementById("state1").value='';
								<%			}if(form.getMasterCountryTbl().getCountryId()!=null){%>
												document.getElementById("country").value='<%=form.getMasterCountryTbl().getCountryId()%>'
								<%			}else{%>
												document.getElementById("country").value='';
								<%			}if(form.getEmergencyNo()!=null){%>
												document.getElementById("emergencyNo").value='<%=form.getEmergencyNo()%>'
								<%			}else{%>
												document.getElementById("emergencyNo").value='';
								<%			}if(form.getPrimaryNo()!=null){%>
												document.getElementById("mobile").value='<%=form.getPrimaryNo()%>'
								<%			}else{%>
												document.getElementById("mobile").value='';
								<%			}if(form.getSecoundryNo()!=null){%>
												document.getElementById("secContactNo").value='<%=form.getSecoundryNo()%>'
								<%			}else{%>
												document.getElementById("secContactNo").value='';
								<%			}if(form.getMailId()!=null){%>
												document.getElementById("mailAddress").value='<%=form.getMailId()%>'
								<%			}else{%>
												document.getElementById("mailAddress").value='';
								<%			}if(form.getEmergencyName()!=null){%>
												document.getElementById("emgContactName").value='<%=form.getEmergencyName()%>'
								<%			}else{%>
											document.getElementById("emgContactName").value='';
								<%			}  if(form.getDrivinglicense()!=null){%>
												document.getElementById("drivingLicense").value='<%=form.getDrivinglicense()%>'
								<%			}else{%>
												document.getElementById("drivingLicense").value='';
								<%			}if(form.getAadharNo()!=null){%>
												document.getElementById("aadharNo").value='<%=form.getAadharNo()%>'
								<%			}else{%>
												document.getElementById("aadharNo").value='';
								<%			}if(form.getPassportNo()!=null){%>
												document.getElementById("passPort").value='<%=form.getPassportNo()%>'
								<%			}else{%>
												document.getElementById("passPort").value='';
								<%			}if(form.getEmployeeContId()!=null){%>
												document.getElementById("empCountId").value='<%=form.getEmployeeContId()%>'
								<%			}else{%>
												document.getElementById("empCountId").value='';
								<%			}if(form.getTempHouseNo()!=null){%>
												document.getElementById("tempHouseNo").value='<%=form.getTempHouseNo()%>'
								<%			}else{%>
												document.getElementById("tempHouseNo").value='';
								<%			}if(form.getTempStreet()!=null){%>
												document.getElementById("tempStreet").value='<%=form.getTempStreet()%>'
								<%			}else{%>
												document.getElementById("tempStreet").value='';
								<%			}if(form.getTempPincode()!=null){%>
												document.getElementById("tempPincode").value='<%=form.getTempPincode()%>'
								<%			}else{%>
												document.getElementById("tempPincode").value='';
								<%			}if(form.getTempDistrict()!=null){%>
												document.getElementById("tempDistrict").value='<%=form.getTempDistrict()%>'
								<%			}else{%>
												document.getElementById("tempDistrict").value='';
								<%			}if(form.getTempState()!=null){%>
												document.getElementById("tempState").value='<%=form.getTempState()%>'
								<%			}else{%>
												document.getElementById("tempState").value='';
								<%			}if(form.getTempCountry()!=null){%>
												document.getElementById("tempCountry").value='<%=form.getTempCountry()%>'
								<%			}else{%>
												document.getElementById("tempCountry").value='';
								<%			}if(form.getTempCity()!=null){%>
												document.getElementById("tempCity").value='<%=form.getTempCity()%>'
								<%			}else{%>
												document.getElementById("tempCity").value='';
								<%			}if(form.getCity()!=null){%>
												document.getElementById("city").value='<%=form.getCity()%>'
								<%			}else{%>
												document.getElementById("city").value='';
								<%			} %>
								               document.getElementById('contSave').style.display = 'none';
											   document.getElementById('reset1').style.display = 'none';
								<% 		}else{ %>
								              document.getElementById('contUpdate').style.display = 'none';
								<%		}%>
											
										
									} // end of function  
											
											
											
									function reSetCont() {
										document.getElementById("contEmpId").value		    =	"";
										document.getElementById("contEmpId").readOnly=false;
										document.getElementById("contEmpName").value	 	=	"";
										document.getElementById("houseNo").value		    =	"";
										document.getElementById("street").value		        =	"";										
										document.getElementById("district").value		    =	"";
										document.getElementById("country").value		    =	"";
										document.getElementById("mailAddress").value		=	"";
										document.getElementById("panCard").value		    =	"";
										document.getElementById("aadharNo").value		    =	"";
										document.getElementById("passPort").value		    =	"";
										document.getElementById("drivingLicense").value		=	"";
										document.getElementById("pinCode").value		    =	"";
										document.getElementById("state1").value		        =	"";
										document.getElementById("emergencyNo").value		=	"";
										document.getElementById("emgContactName").value		=	"";
										document.getElementById("mobile").value		        =	"";
										document.getElementById("secContactNo").value		=	"";										
										document.getElementById("tempHouseNo").value		=	"";
										document.getElementById("tempStreet").value		    =	"";
										document.getElementById("tempCity").value		    =	"";
										document.getElementById("tempDistrict").value		=	"";
										document.getElementById("tempState").value		    =	"";
										document.getElementById("tempCountry").value		=	"";
										document.getElementById("tempPincode").value		=	"";
										document.getElementById("city").value		        =	"";
									}
									
									function fillAddressDetails(value,to,from){
										if(value==true){					
											document.getElementById("houseNo").value=document.getElementById("tempHouseNo").value;
											document.getElementById("street").value=document.getElementById("tempStreet").value;
											document.getElementById("city").value=document.getElementById("tempCity").value;
											
											var caCountries = document.getElementById("tempCountry");
											var value = caCountries.options[caCountries.selectedIndex].value;
											document.getElementById("country").options[caCountries.selectedIndex].selected = true;
											
											var caStates = document.getElementById("tempState");
											var stateValue = caStates.options[caStates.selectedIndex].value;
											$('select[name=state] option[value='+stateValue+']').attr("selected", true);		
											
											var caDistrict = document.getElementById("tempDistrict");
											var districtValue = caDistrict.options[caDistrict.selectedIndex].value;
											console.log('districtText  '+districtValue);
											
											getDistrictsandSelect(stateValue,'district',districtValue);									
											document.getElementById("pinCode").value=document.getElementById("tempPincode").value;
											
										}else {
										   document.getElementById("houseNo").value="";
										   document.getElementById("street").value="";
										   document.getElementById("city").value="";
										   document.getElementById("pinCode").value="";				  
										   document.getElementById("country").options[0].selected = true;
										   document.getElementById("state").options[0].selected = true;
										   document.getElementById("district").options[0].selected = true;
										}
									}
									
									function clearContact() {
										document.getElementById("contEmpId").value="";
										document.getElementById("contEmpId").readOnly=false;
										document.getElementById("contEmpName").value	 	=	"";
									}
		

								</script>
								<table width="100%" border="0">
									<tr>
										<td colspan="5">											
											<table width="100%" border="0">
												<tr align="left">
													<td colspan="11" align="left"><fieldset class="step"><legend>Contact Details</legend></fieldset></td>
												</tr>
												<tr>
												<td align="right">Employee Id<span class="mandatory">*</span> </td>
												<td><input type="text" id="contEmpId" name="contEmpId" class="input_field_medium validate[required]"/>
													<input type='button'  value="Clear"  onclick="clearContact()"/>
													<input type='button'  value="Fetch"  onclick="setContDtls('getContDetailsOfEmp');"/>
												</td>
												<td  width="25%" align="right">Employee Name </td>
												<td><input type="text" id="contEmpName" name="contEmpName" readonly>
												<input type="hidden" name="empCountId" id="empCountId"/>
												</td>
												
												</tr>
												<tr>
													<td align="right">Emergency Contact Name<span class="mandatory">*</span></td>
												    <td><input type="text" id="emgContactName"  name="emgContactName" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[50]]" /></td>
													<td align="right">Emergency No <span class="mandatory">*</span></td>
													<td><input type="text" id="emergencyNo" style="text-transform:capitalize;" name="emergencyNo" maxLength="10" class="input_field_medium validate[required,custom[integer],minSize[10],maxSize[10]]"/></td>
												</tr>
												
												<tr >
													<td width="25%" align="right" class="md">Primary Contact Number<span class="mandatory">*</span></td>
													<td width="25%" ><input type="text" id="mobile" name="mobile" maxLength="15" class="input_field_medium validate[required,custom[integer],minSize[10],maxSize[15]]" />        </td>
													<td width="25%" align="right">Secondary Contact Number</td>
													<td width="25%" ><input type="text" id="secContactNo" name="secContactNo" maxLength="15" class="input_field_medium validate[optional,custom[integer],minSize[10],maxSize[15]]"/>     </td>
												</tr>												
											</table>
										</td>
									</tr>
									<tr width="120%">					
										<td width="50%" align="left">
											<table width="100%">
												<tbody>
													<tr align="left">
														<td colspan="2" align="left">
														<fieldset class="step">
														<legend>Temporary Address </legend>
														</fieldset></td>
													</tr>
													<tr >
														<td width="35%" align="right" class="md">House No.</td>
														<td ><input type="text" id="tempHouseNo" name="tempHouseNo" style="text-transform:capitalize;" class="input_field_medium validate[maxSize[40]]" maxlength="40"/ >        </td>
													</tr>
													<tr >
														<td width="50%" align="right" class="md">Street </td>
														<td ><input type="text" id="tempStreet" name="tempStreet" style="text-transform:capitalize;" class="input_field_medium validate[maxSize[40]]" maxlength="40" />        </td>
													</tr>
													<tr >
														<td width="50%" align="right" class="md">City </td>
														<td ><input type="text" id="tempCity" name="tempCity" style="text-transform:capitalize;" class="input_field_medium validate[custom[onlyLetterSp],maxSize[40]]" maxlength="40" /></td>
													</tr>
													<tr >
														<td width="50%" align="right" >Country </td>
														<td><select id="tempCountry" name="tempCountry"  onChange="getStates(this.value,'tempState');changeValue(this.value)">
															  <OPTION value="">Select</OPTION>
														 <%
															int coId1=0;	
															try{
															Hashtable ht=  (Hashtable)application.getAttribute("countryWithFlagList");
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															Integer id=0; String desc="";int countryId=0;
															if(form.getMasterCountryTbl() != null) {
																countryId		=	form.getMasterCountryTbl().getCountryId(); 
															} 
															for(int i=0;i<listOfIds.size();i++){
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																String[] couAr=desc.split("@");
																int countryFlag=0;
																if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
																	countryFlag=Integer.parseInt(couAr[1]);
																	if(countryFlag==1){
																		coId1=id;
																	}
																}
																if( countryId!=0 && id==countryId){ %>
																   <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
															  <%}else if(countryId==0 && countryFlag==1){  %>
																  <option  selected="true" value="<%=id%>"> <%=couAr[0]%></option>
															  <%}else{  %>
																  <option value="<%=id%>"> <%=couAr[0]%></option>
															  <%}		
														   
														 } }catch(Exception ex){ex.printStackTrace();} %>	
														  </select>
														</td>
													</tr>
													<tr >
														<td width="50%" align="right" >State </td>
														<td ><select id="tempState" name="tempState" class="input_field_mdropdown validate[optional]" onChange="getDistricts(this.value,'tempDistrict')">
															<option  value="">Select</option>
														  <% try{
															int lid				=	0;
															lid					=	coId1;
															int sid = 0;
															if(form.getMasterCountryTbl() != null) {
																lid				=	form.getMasterCountryTbl().getCountryId();
															}
															//Hashtable ht= util.getStatesListByCountry(lid);
															Hashtable ht = util.getStatesListForPatReg(lid+"");
															ArrayList listOfIds = (ArrayList)ht.get("Ids");
															Integer id=0;
															String desc="";
															int stateId=0;
															if(form.getMasterStateTbl() != null) {
																stateId				=	form.getMasterStateTbl().getStateId();
															}
															for(int i=0; i<listOfIds.size();i++){
																id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																String[] couAr=desc.split("@");
																
																int stateFlag=0;
																if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
																	stateFlag=Integer.parseInt(couAr[1]);
																	if(stateFlag==1){
																		sid=id;
																	}
																}																							
																if(stateId!=0 && id==stateId){ %>
																 <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
																 <% }else if(id==1001){  %>
																  <option  selected="true" value="<%=id%>"> <%=couAr[0]%></option>
																<%}else {  %>
																	  <option value="<%=id%>"> <%=couAr[0]%></option>
																 <%    }		
															
															} }catch(Exception ex){ex.printStackTrace();}%> 
															</select>
														</td>
													</tr> 
													<tr >
														<td width="50%" align="right">District </td>
														<td ><select id="tempDistrict" name="tempDistrict" class="input_field_mdropdown validate[optional]">
															<option  value="">Select</option>
															<% try{
																int stateId				=	0;											
																if(form.getMasterStateTbl() != null) {
																	stateId				=	form.getMasterStateTbl().getStateId();
																}
																Hashtable ht= util1.getDistrictListByState(stateId);
																ArrayList listOfIds = (ArrayList)ht.get("Ids");
																Integer id=0;
																String desc="";
																int districtId=0;
																if(form.getMasterDistrictTbl() != null) {
																	districtId				=	form.getMasterDistrictTbl().getDistrictId();
																}
																for(int i=0; i<listOfIds.size();i++){
																	id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(districtId!=0 && id==districtId){ %>
																	 <option selected="true" value="<%=id%>"> <%=desc%></option>
																	 <% }else if(id==1736){  %>
																  <option  selected="true" value="<%=id%>"><%=desc%></option>
																	  <% }else {  %>
																		  <option value="<%=id%>"> <%=desc%></option>
																	  <%    }		
																
																} }catch(Exception ex){ex.printStackTrace();}%> 
															</select>
														</td>
													</tr> 
													<tr >
														<td align=right >Pincode </td>
														<td ><input type="text" id="tempPincode" name="tempPincode"  size=6 maxlength="6" class="input_field_medium validate[optional,custom[onlyNumbers, minSize[6],maxSize[6]]]" />        </td>
													</tr>
													
												</tbody>
											</table>
										</td>						
										<td width="70%"  align="right">
											<table width="100%">
												<tbody>
													<tr align="left">
														<td width="50%" align="left"><fieldset class="step">
															<legend>Permanent Address</legend>
															</fieldset> </td>
															<td align="center" bgcolor="#D3DCE3">Copy from - 
																<input type="checkbox" id="paCopyFromCA" name="paCopyFromCA" onClick="fillAddressDetails(this.checked,'permanent','temporary')"/>
																Mailing
															</td>
													</tr>
													<tr >
														<input type="hidden" id="permanentAddressId" name="permanentAddressId" />
														<td width="40%"  align=right>House No. </td>
														<td ><input type="text" id="houseNo" name="houseNo" style="text-transform:capitalize;"  maxlength="40"   class="input_field_medium"/>        </td>
													</tr>
													<tr >
														<td  align=right>Street </td>
														<td ><input type="text" id="street" name="street" style="text-transform:capitalize;"  maxlength="40"   class="input_field_medium"/>        </td>
													</tr>
													<tr >
														<td align=right>City</td>
														<td ><input type="text" id="city" name="city" style="text-transform:capitalize;"  maxlength="40"    class="input_field_medium validate[optional,custom[onlyLetterSp],maxSize[40]]" /></td>
													</tr>
													<tr >
														<td align=right>Country</td>
														<td><select id="country" name="country" onChange="getStates(this.value,'state1')" class="input_field_mdropdown">
															 <OPTION value="">Select</OPTION>
														 <% int cId=0;
															try{
																Hashtable ht=  (Hashtable)application.getAttribute("countryWithFlagList");
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";int countryId=0;
																if(perForm.getMasterCountryTbl() != null) {
																	countryId		=	perForm.getMasterCountryTbl().getCountryId(); 
																} 
																 for(int i=0;i<listOfIds.size();i++){
																	id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	String[] couAr=desc.split("@");
																	int countryFlag=0;
																	if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
																		countryFlag=Integer.parseInt(couAr[1]);
																		if(countryFlag==1){
																			cId=id;
																		}
																	}
																	if(id==countryId || countryFlag==1){ %>
																	   <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
																	  <% }else {  %>
																		  <option value="<%=id%>"> <%=couAr[0]%></option>
																	  <%    }	
															   
															 } }catch(Exception ex){ex.printStackTrace();} %>								  
															</select>
														</td>
													</tr>
													<tr >
														<td  align=right>State</td>
														<td ><select id="state1" name="state1" class="input_field_mdropdown"  onChange="getDistricts(this.value,'district')">
															<OPTION value="">Select</OPTION>
															<% try{
																int plid				=	0;	
																plid					=	cId;
																int sid = 0;
																if(perForm.getMasterCountryTbl() != null) {
																	plid				=	perForm.getMasterCountryTbl().getCountryId();
																}
																Hashtable ht= util.getStatesListForPatReg(plid+"");
																ArrayList listOfIds = (ArrayList)ht.get("Ids");
																Integer id=0;
																String desc="";
																int stateId=0;
																if(perForm.getMasterStateTbl() != null) {
																	stateId				=	perForm.getMasterStateTbl().getStateId();
																}
																for(int i=0; i<listOfIds.size();i++){
																	id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	String[] couAr=desc.split("@");
																	
																	int stateFlag=0;
																	if(couAr!=null && couAr[1]!=null && !couAr[1].equals("")){
																		stateFlag=Integer.parseInt(couAr[1]);
																		if(stateFlag==1){
																			sid=id;
																		}
																	}
																	if(stateId!=0 && id==stateId){ %>
																	 <option selected="true" value="<%=id%>"> <%=couAr[0]%></option>
																	 <% }else if(id==1001){  %>
																	  <option  selected="true" value="<%=id%>"> <%=couAr[0]%></option>
																	<%}else {  %>
																		  <option value="<%=id%>"> <%=couAr[0]%></option>
																	 <%    }									
																} }catch(Exception ex){ex.printStackTrace();}%> 
															</select>
														</td>
													</tr>
													<tr >
														<td width="50%" align="right">District </td>
														<td ><select id="district" name="district" class="input_field_mdropdown validate[optional]">
															<option  value="">Select</option>
															<% try{
																int stateId				=	0;											
																if(perForm.getMasterStateTbl() != null) {
																	stateId				=	perForm.getMasterStateTbl().getStateId();
																}
																Hashtable ht= util1.getDistrictListByState(stateId);
																ArrayList listOfIds = (ArrayList)ht.get("Ids");
																Integer id=0;
																String desc="";
																int distId=0;
																if(perForm.getMasterDistrictTbl() != null) {
																	distId				=	perForm.getMasterDistrictTbl().getDistrictId();
																}
																for(int i=0; i<listOfIds.size();i++){
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc = ht.get(id).toString();
																		if(distId!=0 && id==distId){ %>
																		 <option selected="true" value="<%=id%>"> <%=desc%></option>
																		 <% }else if(id==1736){  %>
																	  <option  selected="true" value="<%=id%>"><%=desc%></option>
																		  <% }else {  %>
																			  <option value="<%=id%>"> <%=desc%></option>
																		  <%    }											
																} }catch(Exception ex){ex.printStackTrace();}%> 
															</select>
														</td>
													</tr>
													<tr >
														<td align=right>Pincode </td>
														<td ><input type="text" id="pinCode" name="pinCode" size="6"  maxlength="6" class="input_field_medium validate[custom[onlyNumbers,minSize[6], maxSize[6]]]"/>        </td>
													</tr>
													
												</tbody>
											</table>
										</td>
									</tr>		
									<tr>
										<td colspan="4"> 
											<table width="99%" border="0">
												<tr align="left">
													<td colspan="11" align="left"><fieldset class="step"><legend>Personal Details</legend></fieldset></td>
												</tr>
										<tr>
											 <td align="right">Email Id<span class="mandatory">*</span></td>
											 <td><input type="text" id="mailAddress"  name="mailAddress" class="input_field_medium validate[required,custom[email]]"/></td>
												
											<td align="right">Driving License Number</td>
											<td><input type="text" id="drivingLicense" name="drivingLicense" maxLength="16" class="input_field_medium validate[optional,custom[onlyLetterNumber],minSize[16],maxSize[16]]"/>     </td>
										</tr>
										<tr>
											<td align="right">Aadhar Number</td>
											<td ><input type="text" id="aadharNo" name="aadharNo" maxLength="12" class="input_field_medium validate[custom[onlyNumbers,minSize[12], maxSize[12]]]" />        </td>
											<td align="right">Passport Number</td>
											<td ><input type="text" id="passPort" name="passPort" maxLength="8" class="input_field_medium validate[optional,custom[onlyLetterNumber],minSize[8],maxSize[10]]"/>     </td>
										</tr>
										  <tr>
											  <td colspan="100" align="right">									   
												<input type="button" id="contSave" value="Save" name="contSave" class="input_field_medium" style="height:25px;width:85px" onclick="setContDtls('saveContactDetails');"  />
												<input type='button'  id ="reset1" value="Reset" name="reset"  class="input_field_medium" style="height:25px;width:85px" onclick="reSetCont()"/>
												<input type="button" id="contUpdate" value="Update" name="contUpdate" class="input_field_medium" style="height:25px;width:85px" onclick="setContDtls('updateContactDetails');"/>										
											  </td>
										 </tr>		
											</table>
										</td>
									</tr>
								</table>
								<input type="hidden" id="dispatch" name="dispatch" />		
							</div>
						</form>
						<!--End Of Contact Details TAB-->						
					</div>
				</div>
				<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>" value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
				<input type="hidden" id="dispatch" name="dispatch" />				
			</div>
		</div>
	</body>
</html>	