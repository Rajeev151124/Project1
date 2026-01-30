<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.FoodBeveragesTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.net.InetAddress"%>
<%@ page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<html>
	<head>
		<style>
		
			#photo{
				width:125px;
				height:140px;
				position:relative;
			}

			img{
				position:relative;
			}
			
		
			.pid_bg {
				//background-image:url(images/pid_bg.jpg);
				width:330px;
				height:203px;
			}
			.logo {
				display:inline-block;
				width:100px;
				height:50px;
			}
			.qrcode {
				display:inline;
				width:100px;
				height:75px;
			}
			.id-container {
				background-image:url(images/pid_bg.jpg);
				width:325px;
				height:205px;
				border:0px solid;
			}
			.id-container-column-left {
				width:100px;
				float:left;
			}
			.id-container-column-middle {
				width:120px;
				float:left;
				padding-top: 5px;
				padding-right: 0px;
				padding-bottom: 0px;
				padding-left: 0px;
			}
			.id-container-column-middle label {
				float: left;
				padding: 2px 0px 0px 1px;
				width: 130px;
				text-transform:uppercase;
				font-family:arial;
				font-size:.6em;
			}
			.id-container-column-middle label.dytxt {
				float: left;
				padding: 2px 1px;
				width: 130px;
				text-transform:uppercase;
				font-family:arial;
				font-weight:800;
				font-size:.7em;
			}
			.id-container-column-right{padding-top:10px;text-align:center;}
			.id-container-column-right label{font-family:arial; text-transform:uppercase; color:#309a93;font-size:.6em;}
			.pid{ padding-top: 5px;text-align: center;}
			.pid label{font-family:arial;font-size:.7em; text-transform:uppercase; font-weight:800;}
			.barcode{margin-left:100px;}
			.pht{text-align:right;}
.checkLogo{}			
</style>
		<script>
		
			window.onload = function() {
				//InetAddress ownIP		=	InetAddress.getLocalHost();
				//String ipaddress		=	request.getServerName();//ownIP.getHostAddress();
				//int port				=	request.getLocalPort();
	<%			SimpleDateFormat  sdf  	=   new SimpleDateFormat("dd-MM-yyyy");	
				String foodId			=	request.getParameter("foodId");
				String firstName		=	"";
				String lastName			=	"";
				String patientName		=	"";
				String	floorNo			=	"";
				String dietType			=	"";
				String dietItem			=	"";
				String remarks			=	"";
				String	bedNo			=	"";
				BookBedTbl	bookbed		=	null;
				
				FoodBeveragesTbl bean	=	(FoodBeveragesTbl)util.getObject("FoodBeveragesTbl","foodBeveragesId",foodId,0,0);
				if(bean != null) {
					if(bean.getDieticianWorklistTbl()!=null){
						String patId			=	"";
						String encountId		=	"";
						if(bean.getDieticianWorklistTbl().getPatientDetailsTbl()!=null){
							patId	=	bean.getDieticianWorklistTbl().getPatientDetailsTbl().getPatientId();
						}
						if(bean.getDieticianWorklistTbl().getEpisodeDetailsTbl()!=null){
							encountId	=	bean.getDieticianWorklistTbl().getEpisodeDetailsTbl().getEpisodeId();
						}
						if(!patId.equals("") && !encountId.equals("")){
							bookbed	=	(BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "patientDetailsTbl.patientId", patId, "episodeDetailsTbl.episodeId",encountId);
						}
						if(bookbed!=null){
							if(bookbed.getMasterBedTbl()!=null ){
								bedNo	=	bookbed.getMasterBedTbl().getBedName();
								if(bookbed.getMasterBedTbl().getNursingCategoryTbl()!=null && bookbed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl()!=null ){
									floorNo	=	bookbed.getMasterBedTbl().getNursingCategoryTbl().getMasterFloorTbl().getFloorDesc();
								}	
							}
						}
					}
					if(bean.getDieticianWorklistTbl() != null && bean.getDieticianWorklistTbl().getPatientDetailsTbl()!=null){
						if(bean.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName()!=null && !bean.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName().equals("")){
							firstName	=	bean.getDieticianWorklistTbl().getPatientDetailsTbl().getFirstName();	
						}
						if(bean.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName()!=null && !bean.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName().equals("")){
							lastName	=	bean.getDieticianWorklistTbl().getPatientDetailsTbl().getLastName();	
						}
						patientName		=	firstName+" "+lastName;
					} 
					if(bean.getDieticianWorklistTbl() != null && bean.getDieticianWorklistTbl().getMasterDietTypeTbl() != null) {
						if(bean.getDieticianWorklistTbl().getMasterDietTypeTbl().getDietTypeId()!=null && !bean.getDieticianWorklistTbl().getMasterDietTypeTbl().getDietTypeId().equals("")){
							dietType	=	bean.getDieticianWorklistTbl().getMasterDietTypeTbl().getDietTypeDesc();
						}
					} 
					if(bean.getDieticianWorklistTbl() != null && bean.getDieticianWorklistTbl().getSelectedItems() != null && !bean.getDieticianWorklistTbl().getSelectedItems().equals("")) {
						dietItem		=	bean.getDieticianWorklistTbl().getSelectedItems();
					}
					
					if(bean.getDieticianWorklistTbl() != null && bean.getDieticianWorklistTbl().getRemarks() != null && !bean.getDieticianWorklistTbl().getRemarks().equals("")) {
						remarks		=	bean.getDieticianWorklistTbl().getRemarks();
					}
					
					if(bean.getDieticianWorklistTbl() != null && bean.getDieticianWorklistTbl().getExtraOrder() != null && !bean.getDieticianWorklistTbl().getExtraOrder().equals("")) {
						if(!dietItem.equals("") && dietItem !=null ){
							dietItem	=dietItem+","+bean.getDieticianWorklistTbl().getExtraOrder();
						}
						if(bean.getExtraOrderAtt()!=null){
							dietItem=dietItem+","+bean.getExtraOrderAtt();
						} 
					}
					else{
						if(dietItem.equals("") && dietItem !=null&&bean.getExtraOrderAtt()!=null ){
							dietItem        = dietItem+","+bean.getExtraOrderAtt();
						}
                    }
				}	%>
				window.print();
			}
			
		</script>
	</head>
	
<body>
		<div class="id-container">
		  <div class="checkLogo"> <img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></div>
		  <div class="id-container-column-middle">
			<label>Patient Name</label>
			<label class="dytxt"><%=patientName%></label>
			<label>Room No</label>
			<label class="dytxt"><%=floorNo%>/<%=bedNo%></label>
			<label>Diet Type</label>
			<label class="dytxt"><%=dietType%></label>
			<label>Diet Items</label>
			<label class="dytxt"><%=dietItem%></label>
			<label>Remarks</label>
			<label class="dytxt"><%=remarks%></label>
		  </div>
		  <div class="id-container-column-right"><label>CGSL Patient <br/>Diet Sticker</label></div>
		  <div style="clear:both"></div>
		</div>
	</body>
</html>