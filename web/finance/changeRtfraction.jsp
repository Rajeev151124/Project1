<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="com.cgsl.neura.bean.RtFractionIssueDetalisTbl"%>
<%@page import="com.cgsl.neura.bean.MultiSurAnestOtShedulingTbl"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="com.cgsl.neura.finance.PaymentDAO"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO" %>


<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.RtFractionIssueDetalisTbl" scope="page" />
<style>
.amount1{
padding-right:70px;
}
</style>
	<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>

	<script>
	
	function dynamicCal(iteration) {
			$('#chequeDate'+iteration).datepicker({ 
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
		}
		
		$(function(){
			$(function() {
			   $('#cdate').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
		});
	
	$(function() {
		var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
		previousValue = "";
		$( "#patientId" ).autocomplete({
			minLength: 3,
			source: "ajaxAction.do?dispatch=searchEpisodeRtIp", 
			open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 600
				});					
				},		
			select: function( event, ui ) {
				$(" #patientId ").val( ui.item.id );
				document.getElementById("patientId").readOnly=true;
				$(" #episodeId ").val( ui.item.episode );
				document.getElementById("episodeId").readOnly=true;
				$(" #patientStatus ").val(ui.item.patientStatus);
				
				if(ui.item.patientStatus=='Inactive'){
					$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
						<!--document.getElementById("marque").textContent = "This Patient is Blocked... Remarks:"+ui.item.remarks;-->
				}
				return false;
			},
			
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("patientId").value='';
					document.getElementById("episodeId").value='';
					document.getElementById("patientStatus").value='';
					return false;
				}
			}
		}).keyup(function() {
			var isValid = false;
			for (i in validOptions) {
				if (this.value.includes(validOptions[i])) {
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
			.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "-" +item.openDate+ "</a>" )
			.appendTo( ul );
			
		};	
		});
		
		
		
		function set(target){ 
			document.saveForm.dispatch.value=target; 
		}
		function resetPatientValue(){
			document.getElementById("patientId").value='';
			document.getElementById("episodeId").value='';
			document.getElementById("episodeType").value='';
		}
		
	function restValues(){
			$('#serviceDisplay').empty();
			document.getElementById("patientId").value	=	'';
			document.getElementById("episodeId").value	=	'';
			document.getElementById("patientName").value=	'';
			document.getElementById("gender").value		=	'';
			document.getElementById("age").value		=	'';
		}
		
		
		
		
		$(document).ready(function(){ 
		<%	String msg = "";
			if (request.getAttribute("status") != null) {
				msg = request.getAttribute("status").toString();%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Services', 
					message:  '<%=msg%>', 
					timeout:   2000 
				});
		<%	}
			
			String episodeIds="";
			String rdate = "";
			if(request.getAttribute("list")!=null && !request.getAttribute("list").equals("")){
				ArrayList<RtFractionIssueDetalisTbl>	list	=	(ArrayList<RtFractionIssueDetalisTbl>)request.getAttribute("list");
				if(list.size()>0){
					String fName	=	"";
					String lName	=	"";
					form	=	(RtFractionIssueDetalisTbl)list.get(0);%>
					document.getElementById("patientId").value		=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("episodeId").value		=	'<%=form.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("episodeType").value	=	'<%=form.getEpisodeDetailsTbl().getEpisodeType()%>';
				<%	if(form.getPatientDetailsTbl().getFirstName()!=null && !form.getPatientDetailsTbl().getFirstName().equals("")){
						fName	=	form.getPatientDetailsTbl().getFirstName();
					}
					if(form.getPatientDetailsTbl().getLastName()!=null && !form.getPatientDetailsTbl().getLastName().equals("")){
						lName	=	form.getPatientDetailsTbl().getLastName();
					}
					if(form.getEpisodeDetailsTbl().getGeneratedDate()!=null && !form.getEpisodeDetailsTbl().getGeneratedDate().equals("")){
						SimpleDateFormat sdf		=	new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
						rdate=sdf.format(form.getEpisodeDetailsTbl().getGeneratedTime());
					}
					if(form.getEpisodeDetailsTbl().getEpisodeId()!=null && !form.getEpisodeDetailsTbl().getEpisodeId().equals("")){
						episodeIds=form.getEpisodeDetailsTbl().getEpisodeId();
					}
					%>
					document.getElementById("patientName").value		=	'<%=fName+" "+lName%>';
				<%if(form.getPatientDetailsTbl().getMasterGenderTbl()!=null && form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null && !form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equals("")){%>
					document.getElementById("gender").value		=	'<%=form.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%}if(form.getPatientDetailsTbl().getDob()!=null){
					SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
					String age				=	util.convertDatetoAge(sdf.format(form.getPatientDetailsTbl().getDob()));%>
					document.getElementById("age").value		=	'<%=age%>';
				<%}
				}
			}%>
			$("#saveForm").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
			var flag = false;
			<!--getOTSheduleData(document.getElementById("patientId").value,document.getElementById("episodeId").value);-->
		});
		
		
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>RT Fraction Date Change</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="rTFractionModifyChange.do" method="post">
					<table width="100%" border='0'>
					
						<tr>
							<td align=right>Patient ID<span class="mandatory">*</span></td>
							<td colspan='3'>
								<input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" />
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetPatientValue()"/>
								<input 	name="fetch" type="submit" 	value="Search" id="fetch" onclick="set('search'); " />
								<input type="hidden" id="dispatch" name="dispatch">
							</td>
							<td align=right>Visit ID<span class="mandatory">*</span></td>
							<td>
								<input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="episodeId" readonly="readonly" size="20" 	name="episodeId" value=""/>
								<input type="hidden" name="episodeType" id="episodeType"/>
							</td>
						</tr>
						<tr>
							<td align=right>Patient Name</td>
							<td>
								<input type="text" 	class="input_field_medium" id="patientName" readonly="readonly" size="20" 	name="patientName" value=""/>
							</td>
							<td align=right width="120px">Gender</td>
							<td>
								<input type="text" 	class="input_field_medium" id="gender" readonly="readonly" size="20" 	name="gender" value=""/>
							</td>
							<td align=right>Age</td>
							<td>
								<input type="text" 	class="input_field_medium" id="age" readonly="readonly" size="20" 	name="age" value=""/>
							</td>
						</tr>
						
				</table>
					<table width="100%" border='0' cellspacing="2" cellpadding="2" id="serviceDisplay">
						<%if(request.getAttribute("list")!=null && !request.getAttribute("list").equals("")){
							ArrayList<RtFractionIssueDetalisTbl>	list	=	(ArrayList<RtFractionIssueDetalisTbl>)request.getAttribute("list");
							int i=0;
							SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
							ArrayList grpList=new ArrayList();
							grpList.add("29");
							grpList.add("38");
							grpList.add("166");%>
							<tr><td colspan="11"><fieldset class="step"><legend>Service Wise Prices</legend></fieldset></td></tr>
							<tr class="hder" width="100%"><td width="5%">S.No</td><td width="10%">Service Group</td><td width="20%">Service Name</td><td  width="5%">Date</td><td  width="5%">Delete</td></tr>
							<%for(RtFractionIssueDetalisTbl bean : list){
								%>
								<tr>
									<td align="center"><%=++i%></td>
									<%if(bean.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl()!=null){%>
										<td align="center"><%=bean.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%></td>
									<%}else{%>
										<td align="center"></td>
									<%}%>
									
									<%String matName="";
									if(bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null){
										matName=bean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
										
									}%>
									<td align="center"><%=matName%></td>
										<% if(bean.getGeneratedDate()!= null){ %>
									<td><input type="text" id="chequeDate<%=i%>" name="chequeDate<%=i%>" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" onClick="dynamicCal(<%=i%>)" value=<%=sdf1.format(bean.getGeneratedDate()) %> "/>
									<% }else{%>
									 	<td align="right" ></td>
									 	<% } %>
								<td align="center"><input type="checkbox" name="deleteService<%=i%>" id="deleteService<%=i%>"></td>	
								</tr>
								<input type="hidden" id="serviceRenderId<%=i%>" name="serviceRenderId<%=i%>" value="<%=bean.getRtFractionId()%> " >								
						<%	} %>
								<input type="hidden" id="noofServices" name="noofServices" value="<%=list.size()%>" >
								
								<tr>
										<th class='tblFooters' align='right' colspan='11'>
											<input type="submit" id="save" name="save" value="Save" onclick="set('updatePrice');">
											<input type="submit" id="reset" name="reset" onclick="restValues();" value="Reset"/>
										</th>	
								</tr>
									
					<%	}%>
					</table>
					
					
				</form>				
			</div>
		</div>
	</body>	
