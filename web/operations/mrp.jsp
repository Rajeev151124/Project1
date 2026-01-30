<%@page import="com.cgsl.neura.bean.MRPReportVO"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%Utility ut=Utility.getInstance();%>
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<script>
		
			function set(target){
				document.mrpForm.dispatch.value=target;
			}
			
			function displayValues(){
	<% 		   String location = "", locdesc="";
			   if(request.getAttribute("loc")!=null){
					location = (String)request.getAttribute("loc");
					locdesc = ut.getLocationNameFromLocationId(Integer.parseInt(location));
				}
				String matid="";
				String mat_name="";
				if(request.getAttribute("Material")!=null && !request.getAttribute("Material").toString().equals("") ){ 
					matid = (String)request.getAttribute("Material");
					mat_name = ut.getMaterialNameFromMaterialId(matid);
				}
				String prchecked ="";
				String scchecked ="";
				if(request.getAttribute("ckPR")!=null){
					if(!request.getAttribute("ckPR").equals("")){
					   prchecked="checked";
					   System.out.println(" PRCHECKED "+prchecked);
					}
				}
				if(request.getAttribute("schedule")!=null){
					if(!request.getAttribute("schedule").equals("")){
					   scchecked="checked";
					   System.out.println(" SCCHECKED "+scchecked);
					}
				} %>
			}
			
			function removeValidations() {
				$('#locationID').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				$("#mrpForm").validationEngine(); // for non ajax calls
				displayValues();
			});

		</script>
	</head>
		<%  if(request.getAttribute("SCH")!=null){
				if(request.getAttribute("SCH").equals("SCH")){
					System.out.println(" ***** "+request.getAttribute("SCH"));
				}
			}
			Date d= new Date();
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
			String currDate=sdf.format(d);%>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Material Requirements Planing</h3>    
				</div>
				<form  name="mrpForm"  id="mrpForm"  action="mrpsave.do"  method="post">
					<table width="100%">
						<tbody>
							<tr>
								<td width="23"% align="right">Location <span class="mandatory">*</span></td>
								<td width="41%" ><SELECT id="locationID" name="locationID"  class="input_field_mdropdown validate[required]"  onchange="getMaterial(this.value,'matID') ">
												  <OPTION value="">Select...</OPTION>
													<% try{
														 Hashtable ht= ut.getLocationList();
														 ArrayList listOfIds =(ArrayList)ht.get("Ids");
														 Integer id=0; String desc="";
														 for(int i=0;i<listOfIds.size();i++){
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															int locat=0;
															if(location!=null && !location.equals("")){
																locat=Integer.parseInt(location);
															}
															if(id==locat){ %>
															   <option selected="true" value="<%=id%>"> <%=desc%></option>
															 <% }else {  %>
															  <option value="<%=id%>"> <%=desc%></option>
														  <% }}
														   }catch(Exception ex){ex.printStackTrace();} %>	
												  </SELECT>
								</td>
							</tr>  
							<tr>
								<td width=23% align="right">Material</td>
								<td width="41%" > <SELECT id="matID" name="matID">
								   <option value=>Select</option>
								</SELECT>
								</td>
							</tr>
						   <tr>
								<td height="30" align="right">Create Purchase Requisition</td>
								<td ><input type="checkbox" name="createPR" id="createPR" <%=prchecked%>/></td>
						   </tr>
							<tr>
								<td width=23% align="right">Scheduling</td>
								<td width="41%" ><input type="checkbox" name="scheduling" id="scheduling" <%=scchecked%> /></td>
							</tr>
							<tr>
								<td width=23% align="right">Planning Date</td>
								<td width="41%" >
									<input type="text" id="mrpdate" name="mrpdate" readOnly  value="<%=currDate%>"  />dd/mm/yyyy 
								</td>
							</tr>
							<tr>
								<TH class="tblFooters" align="right" colSpan="2">
									<input name="reset" type="submit" value="Reset" onclick="removeValidations();set('reset');"/>
									<input name="save" type="submit" id="save" value="Execute & Save" onclick="set('executeMRP')"/>
									<input type="hidden" name="dispatch"  id="dispatch" value=""/>
								</TH>
							</tr>
						</tbody>
					</table>
						<br/>
						<br/>
					<table width="100%" border="0">
						<%	ArrayList mrp_list=new ArrayList();
							String mmsg="";
							String loc="",matName="",mattype="",store="",mainstore="";
							Utility util=Utility.getInstance();
							if(request.getAttribute("mrplist")!=null){
								mrp_list=(ArrayList)request.getAttribute("mrplist");
							} if(request.getAttribute("MMsg")!=null){
								mmsg=(String)request.getAttribute("MMsg");
							} if(request.getAttribute("loc")!=null){
								loc=(String)request.getAttribute("loc");
							}	%>
						<tr>
							<td width=14% align="left">Location</td>
							<td width="86%" ><%=locdesc%></td>
						</tr>
						<tr>
							<td width=14% align="left">Material</td>
							<td width="86%" ><%=mat_name%></td>
						</tr>
					</table>
					<br/>
					<script id="xmlDataIsland" type="xml/data">
						<companies>
						<%  int i=1;
							if(mrp_list!=null){
								Iterator it=mrp_list.iterator();
								while(it.hasNext()){
									MRPReportVO mrpvo=(MRPReportVO)it.next();
									System.out.println(" Material ID "+mrpvo.getMaterialid());
									matName=util.getMaterialNameFromMaterialId(mrpvo.getMaterialid().toString());
									mattype=util.getMaterialTypeFromID(Integer.parseInt(mrpvo.getMattypeid()));
									System.out.println(" MAT DESC JSP "+mrpvo.getMatdesc()+" **  "+mrpvo.getMattypeid());
									if(mrpvo.getStoreid()!=null && !mrpvo.getStoreid().equals("")){
										store=util.getStoreDescFromStoreId(Integer.parseInt(mrpvo.getStoreid()));
									} if(mrpvo.getMainStore()!=null && !mrpvo.getMainStore().equals("")){
										mainstore = util.getStoreDescFromStoreId(Integer.parseInt(mrpvo.getMainStore()));	
									}  %>
								<company>
									<DonorId><%=mrpvo.getPrid()%></DonorId>
									<FirstName><%=matName%></FirstName>
									<MiddleName><%=mattype%></MiddleName>
									<LastName><%=currDate%></LastName>
									<Gender><%=mrpvo.getTotalstock()%></Gender>
									<BloodGroup><%=mrpvo.getReqty()%></BloodGroup>
									<DOB><%=store%></DOB>
									<MainStore><%=mainstore%></MainStore>
									<% if(request.getAttribute("SCH")!=null) {%>
									<% if(request.getAttribute("SCH").equals("SCH")){ System.out.println(" **EQUAL** ");%>
									 <DelDate><%=mrpvo.getDeliveryDate()%></DelDate>
									<%}}%>
								</company>
						<%i++;  }
							}%>
						</companies>
					</script>
					<script type="text/javascript">
						//	create ActiveWidgets data model - XML-based table
						var table = new AW.XML.Table;
						//  get reference to the xml data island node
						var xmlNode = document.getElementById("xmlDataIsland");
						// extract xml string
						var xmlString = xmlNode.innerHTML;
						//	assign xml data
						table.setXML(xmlString);
						//	define column labels
					<% 	if(request.getAttribute("SCH")!=null){
							if(request.getAttribute("SCH").equals("SCH")){
								System.out.println(" EQUAL ");  %>
								var columns = ["MRP Element", "Material Name", "Material Type", "Date Of Mrp Run", "Available Stock", "Required Quantity", "Store","Main Store","Delivery Date"];
					<%		}
						} else {	%>
							var columns = ["MRP Element", "Material Name", "Material Type", "Date Of Mrp Run", "Available Stock", "Required Quantity", "Store","Main Store"];
					<%	}	%>
						//	create ActiveWidgets Grid javascript object
						var obj = new AW.UI.Grid;
						//	assign unique id for the grid element
						obj.setId("myGrid");
						obj.setStyle("width","97%");
						//	set number of columns, rows
					<% 	if(request.getAttribute("SCH")!=null){
							if(request.getAttribute("SCH").equals("SCH")){ %>
								obj.setColumnCount(9);
					<%		}
						} else { %>
							obj.setColumnCount(8);
					<%	}	%>
						obj.setRowCount(<%=mrp_list.size()%>);
						//	provide column labels
						obj.setHeaderText(columns);
						//	define data formats
						var str = new AW.Formats.String;
						var num = new AW.Formats.Number;
						//	set data formats
					<% 	if(request.getAttribute("SCH")!=null){
							if(request.getAttribute("SCH").equals("SCH")){   %>
								obj.setCellFormat([str, str, str, str, str,str,str,str]);
					<%		}
						} else {	%>
							obj.setCellFormat([str, str, str, str, str,str,str]);
					<%	}	%>
						//	provide external model as a grid data source
						obj.setCellModel(table);
						//	write grid html to the page
						document.write(obj);
						obj.onCellClicked = function(event, col, row){SelectDonor((this.getCellText(0, row)))};
					</script>
				</form>
			</div>	
		</div>		
	</body>