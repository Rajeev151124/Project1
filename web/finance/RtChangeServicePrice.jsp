<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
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
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" scope="page" />
<style>
.amount1{
padding-right:70px;
}
</style>
	<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>

	<script>
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchRtOpenEpisodeForModifyScreen",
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
					$(" #episodeType").val( ui.item.episodeType );
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
						document.getElementById("episodeId").value='';
						document.getElementById("episodeType").value='';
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
				.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "</a>" )
				.appendTo( ul );
				
			};
	
		});
		$(function(){
			$(function() {
			   $('#date').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
			 $('#pkgfromdate').datepicker({ 
				
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
			});
			$('#pkgtodate').datepicker({ 
				
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
			});
		});
		
		function deleteDocPrice(){
		}
		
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
		
		
		window.onload = function() {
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
				ArrayList<EpisodeServiceRenderedTbl>	list	=	(ArrayList<EpisodeServiceRenderedTbl>)request.getAttribute("list");
				if(list.size()>0){
				
					String fName	=	"";
					String lName	=	"";
					form	=	(EpisodeServiceRenderedTbl)list.get(0);%>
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
			}
			
			
		
		
		
	</script>
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Modify Service Price</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="rtmodifyServicePrice.do" method="post">
					<table width="100%" border='0'>
					<%Double deposit=0.0;
					Double advanceAmount=0.0;
					Double approvlaAmount=0.0;
					Double dicsount=0.0;
					Double totalAmount=0.0;
					Double dueAmount=0.0;
					String docName="";
					String bedname="";
					String payerType="";
					String md="";
					String whitecardNo="";%>
						<tr>
							<td align=right>Patient ID<span class="mandatory">*</span></td>
							<td colspan='3'>
								<input type="text" 	class="input_field_medium validate[required,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" />
								<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetPatientValue()"/>
								<input 	name="fetch" type="submit" 	value="Search" id="fetch" onclick="set('search');" />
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
						<tr>
							<td align=right width="120px">Total Amount</td>
							<%if(request.getAttribute("totalAmount")!=null){
							totalAmount= Double.parseDouble(request.getAttribute("totalAmount").toString());
							}%>
							<td>
								<input type="text" 	class="input_field_medium" id="totalAmount" readonly="readonly" size="20" 	name="totalAmount" value="<%=Math.round(totalAmount)%>"/>
							</td>
							<td align=right width="120px">Approval Amount</td>
							<%if(request.getAttribute("approvlaAmount")!=null){
							approvlaAmount= Double.parseDouble(request.getAttribute("approvlaAmount").toString());
							}%>
							<td>
								<input type="text" 	class="input_field_medium" id="approvalAmount" readonly="readonly" size="20" 	name="approvalAmount" value="<%=Math.round(approvlaAmount)%>"/>
							</td>
							<td align=right>Deposit Amount</td>
							<%if(request.getAttribute("deposit")!=null){
							deposit= Double.parseDouble(request.getAttribute("deposit").toString());
							}%>
							<td>
								<input type="text" 	class="input_field_medium" id="deposit" readonly="readonly" size="20" name="deposit" value="<%=Math.round(deposit)%>"/>
							</td>
						</tr>
						<tr>
							<td align=right>Advance Amount</td>
							<%if(request.getAttribute("advanceAmount")!=null){
							advanceAmount= Double.parseDouble(request.getAttribute("advanceAmount").toString());
							}%>
							<td>
								<input type="text" 	class="input_field_medium" id="advanceAmount" readonly="readonly" size="20" 	name="advanceAmount" value="<%=Math.round(advanceAmount)%>"/>
							</td>
							<td align=right>White Card Number</td>
							<%if(request.getAttribute("whitecardNo")!=null){
							whitecardNo= request.getAttribute("whitecardNo").toString();
							}%>
							<td>
								<input type="text" 	class="input_field_medium" id="whitecardnumber" readonly="readonly" size="20" 	name="whitecardnumber" value="<%=(whitecardNo)%>"/>
							</td>
							<td align=right width="120px">Category</td>
							<%if(request.getAttribute("payerType")!=null){
							payerType= request.getAttribute("payerType").toString();
							}%>
							<td>
								<input type="text" 	class="input_field_medium" id="payerType" readonly="readonly" size="20" 	name="payerType" value="<%=(payerType)%>"/>
							</td>
						</tr>
						<tr>
							<td align=right width="120px">Discount</td>
							<%if(request.getAttribute("dicsount")!=null){
							dicsount= Double.parseDouble(request.getAttribute("dicsount").toString());
							}%>
							<td>
								<input type="text" 	class="input_field_medium" id="discount" readonly="readonly" size="20" 	name="discount" value="<%=Math.round(dicsount)%>"/>
							</td>
							
							
							<td align=right width="120px">Doctor Name</td>
							<%if(request.getAttribute("docName")!=null){
							docName= request.getAttribute("docName").toString();
							}%>
							<td>
								<input type="text" 	class="input_field_medium" id="docName" readonly="readonly" size="20" 	name="docName" value="<%=(docName)%>"/>
							</td>
						</tr>
						<tr>
							<td align=right>Due Amount</td>
							<%if(request.getAttribute("dueAmount")!=null){
							dueAmount= Double.parseDouble(request.getAttribute("dueAmount").toString());
							}%>
							<td>
								<input type="text" 	class="input_field_medium" id="dueAmount" readonly="readonly" size="20" 	name="dueAmount" value="<%=Math.round(dueAmount)%>"/>
							</td>
							<td align=right>Admission Date</td>
							
							<td>
								<input type="text" 	class="input_field_medium" id="adate" readonly="readonly" size="20" name="adate" value="<%=(rdate)%>"/>
							</td>
						</tr>
						
						
				</table>
					<table width="100%" border='0' cellspacing="2" cellpadding="2" id="serviceDisplay">
						<%if(request.getAttribute("list")!=null && !request.getAttribute("list").equals("")){
							ArrayList<EpisodeServiceRenderedTbl>	list	=	(ArrayList<EpisodeServiceRenderedTbl>)request.getAttribute("list");
							int i=0;
							SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
							ArrayList grpList=new ArrayList();
							grpList.add("29");
							grpList.add("38");
							grpList.add("166");%>
							<tr><td colspan="11"><fieldset class="step"><legend>Service Wise Prices</legend></fieldset></td></tr>
							<tr class="hder" width="100%"><td width="5%">S.No</td><td width="10%">Service Group</td><td width="20%">Service Name</td><td width="15%">Service Alias</td><td width="10%">Service Code</td><td width="18%">Service Price</td><td  width="5%">Qty</td><td  width="5%">Date</td><td width="5%">Delete</td></tr>
							<%for(EpisodeServiceRenderedTbl bean : list){%>
								<tr>
									<td align="center"><%=++i%></td>
									<%if(bean.getMasterMaterialGroupSpTbl()!=null){%>
										<td align="center"><%=bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%></td>
									<%}else{%>
										<td align="center"></td>
									<%}%>
									
									<%String matName="";
									if(bean.getMsMatServiceHeaderSpTbl()!=null){
										if(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001")){
											if(bean.getMsServicePackRateTbl()!=null){
												matName=bean.getMsMatServiceHeaderSpTbl().getMaterialDesc()+"("+bean.getMsServicePackRateTbl().getMasterRateTypeTbl().getRateTypeDesc()+")";
											}else{
												matName=bean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
											}
										}else{
											matName=bean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
										}
									}%>
									<td align="center"><%=matName%></td>
									<%String serAlais="";
									if(bean.getServiceAlias()!=null && !bean.getServiceAlias().equalsIgnoreCase("")){
										serAlais=bean.getServiceAlias();
									}
									String serviceCode="";
									if(bean.getServiceCode()!=null && !bean.getServiceCode().equalsIgnoreCase("")){
										serviceCode=bean.getServiceCode();
									}%>
									<td align="center"><input type="text" 	class="input_field_medium validate[optional]" id="modifySerAlias<%=i%>"  name="modifySerAlias<%=i%>"  value="<%=serAlais%>"/></td>
									<td align="center"><input type="text" 	class="input_field_small validate[optional]" id="modifySerCode<%=i%>" size="10" name="modifySerCode<%=i%>"  value="<%=serviceCode%>"/></td>
									<td align="center"><input type="text" 	class="input_field_small validate[optional,custom[amount]]" style="direction:RTL;" id="modifySerPrice<%=i%>" size="10" name="modifySerPrice<%=i%>" onkeyup="this.value = this.value.replace(/[^0-9.]/, '')" value="<%=df.format(bean.getServicePrice())%>"/></td>
									<td align="center" ><%=bean.getConfirmedQty() %></td>
									<% if(bean.getGeneratedDate()!= null){ %>
										<td align="right" ><%=sdf1.format(bean.getGeneratedDate()) %></td>
									<% }else{%>
									 	<td align="right" ></td>
									 	<% } %>
									<%String disabled="";
									if(bean.getMasterMaterialGroupSpTbl()!=null && grpList.indexOf(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId())!=-1){
										disabled="disabled";
									}%>
									<td align="center"><input type="checkbox" <%=disabled%>	id="deleteService<%=i%>" size="10" name="deleteService<%=i%>" /></td>
								</tr>
								<input type="hidden" id="serviceRenderId<%=i%>" name="serviceRenderId<%=i%>" value="<%=bean.getServiceRenderedId()%>" >								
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
