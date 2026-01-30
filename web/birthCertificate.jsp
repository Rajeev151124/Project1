<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.BirthRegistrationTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.text.DateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat"%>

<%  Utility util = Utility.getInstance(); 
	DateFormat sdfTime 			= 	 new SimpleDateFormat("HH:mm:ss");
	SimpleDateFormat sdf 		=	 new SimpleDateFormat("yyyy-MM-dd");
	String bid = request.getParameter("babyId");
	BirthRegistrationTbl bean			=	(BirthRegistrationTbl)util.getObject("BirthRegistrationTbl","birthRegistrationId",bid,0,0);
	String pid ="",doctor="",patientName="",spousename="",address="",city="",country="",state="",housno="",phone="",street="",pincode="",name="",eid="",deliveryMethod="",deliveryDate="",time ="",gend ="",stillBirth="",dob="",dod="",tob="",tod="",gender="";
	if(bean !=null && bean.getPatientDetailsTbl()!=null){
		pid=bean.getPatientDetailsTbl().getPatientId();
		
		if(bean.getPatientDetailsTbl().getFirstName() != null && bean.getPatientDetailsTbl().getLastName() != null){
			name = bean.getPatientDetailsTbl().getFirstName();
		}
		if(bean.getPatientDetailsTbl().getMiddleName() != null){
			name = name +" "+bean.getPatientDetailsTbl().getMiddleName();
		}
		if(bean.getPatientDetailsTbl().getLastName() != null){
			name = name +" "+bean.getPatientDetailsTbl().getLastName();
		}
		if(bean.getPatientDetailsTbl().getCorrHsno()!=null){
			housno=bean.getPatientDetailsTbl().getCorrHsno();
		}
		if(bean.getPatientDetailsTbl().getMasterCountryTbl()!=null){
			country=bean.getPatientDetailsTbl().getMasterCountryTbl().getCountryDesc();
		}
		if(bean.getPatientDetailsTbl().getCorrPhone()!=null){
			phone=bean.getPatientDetailsTbl().getCorrPhone();
		}
		if(bean.getPatientDetailsTbl().getCorrCity()!=null){
			city=bean.getPatientDetailsTbl().getCorrCity();
		}
		if(bean.getPatientDetailsTbl().getCorrPincode()!=null){
			pincode=bean.getPatientDetailsTbl().getCorrPincode();
		}
		if(bean.getPatientDetailsTbl().getCorrStreet()!=null){
			street=bean.getPatientDetailsTbl().getCorrStreet();
		}
		if(bean.getPatientDetailsTbl().getSpouseName()!=null){
			spousename=" <b>:-</b>  "+bean.getPatientDetailsTbl().getSpouseName();
		}
		if(bean.getPatientDetailsTbl().getMasterStateTbl()!=null){
			state=bean.getPatientDetailsTbl().getMasterStateTbl().getStateDesc();
		}
	}
	if(bean.getEpisodeDetailsTbl()!=null){
		eid=bean.getEpisodeDetailsTbl().getEpisodeId();
		if(bean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){
			
			if(bean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl()!=null){
				doctor				=	doctor+bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(bean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()!=null){
				doctor				=	doctor+" "+bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
			}
			if(bean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName()!=null){
				doctor				=	doctor+" "+bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
			}
			if(bean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()!=null){
				doctor				=	doctor+" "+bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
			}
		}
	}
	if(bean.getMasterDeliveryMethodTbl()!=null){
		deliveryMethod=bean.getMasterDeliveryMethodTbl().getDeliveryMethodDesc();
	}
	if(bean.getIsStillBirth()==0 && bean.getDateOfBirth()!=null){
		dob=util.convertDateFormat(bean.getDateOfBirth());
	}else if(bean.getIsStillBirth()==1 && bean.getDateBirthDeath()!=null){
		dod=util.convertDateFormat(bean.getDateBirthDeath());
	}
	if(bean.getIsStillBirth()==1 && bean.getTimeBirthDeath()!=null){
		tod=(bean.getTimeBirthDeath());		
	}else if(bean.getIsStillBirth()==0 && bean.getTimeOfBirth()!=null){
		tob=sdfTime.format(bean.getTimeOfBirth()).toString();
	}	
	if(bean.getMasterGenderTbl()!=null){
		gender=bean.getMasterGenderTbl().getGenderDesc();
	} 
	%>
<html>
<head>
	<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
	<title>Untitled Document</title>
	<style type="text/css">
		<!--
		body {
			margin-left: 10%;
			margin-right: 5%;
		}
		.style1 {
			font-size: large;
			font-weight: bold;
		}
		-->
	</style>

</head>
<script>
	 function birthCertification(){
	   // alert("HIII");
		 window.print("birthCertificate.jsp");
	  }
</script>
<body onload="birthCertification()" >
	<form name="birthcertif.do" action="">
	
	<%if(bean!=null && bean.getIsStillBirth()==1){%>
		<p align="center" class="style1">Death Certificate </p>
		<p align="center"><em><strong>This is to certify that</strong></em></p>
		<p><em><strong>Ms.</strong></em> <%=name%> &nbsp;<hr/></p>
		<p><em><strong>Wife Of</strong></em> &nbsp;<%=spousename%>&nbsp;<hr/>
		</p>
		<p> <em><strong>Residing at </strong></em><%=housno%>&nbsp;, <%=street%>
		<hr/></p>
		<p> <%=city%>&nbsp; ,  <%=state%>
		</p>
		<hr/>
		<%=country%>&nbsp; <%=pincode%>
		</p>
		<hr/>
		<pre><em><strong>delivered     </strong></em><%=gender%><em><strong>    child </strong></em> </pre>
		</p>
		<em><strong>on </strong></em><%=dod%> <em><strong> at</strong></em> <%=tod%>
		<hr/></p>
		<p><em><strong> by   </strong></em>     <%=deliveryMethod%>  ,<em><strong>    Under the Care of</strong></em></p>
		<p><em><strong>Obstetrician Doctor</strong></em></p>
		<%=doctor%> 
		<p><em><strong>  </strong></em></p>
		<p><strong>and Paediatrician Doctor</strong>
		</p>
		<hr/>
		<p align="center"><em><strong>Issuing authority
		</strong>
		</em>
	<%}else{%>
		<p align="center" class="style1">Birth Certificate </p>
		<p align="center"><em><strong>This is to certify that</strong></em></p>
		<p><em><strong>Ms.</strong></em> <%=name%> &nbsp;<hr/></p>
		<p><em><strong>Wife Of </strong></em>  <%=spousename%> &nbsp;&nbsp;<hr/>
		</p>
		<p> <em><strong>Residing at </strong></em><%=housno%>&nbsp;, <%=street%>
		<hr/></p>
		<p> <%=city%>&nbsp; ,  <%=state%>
		</p>
		<hr/>
		<%=country%>&nbsp; <%=pincode%>
		</p>
		<hr/></p>
		<pre><em><strong>delivered     </strong></em><%=gender%><em><strong>    child </strong></em> </pre>
		</p>
		<em><strong>on </strong></em><%=dob%> <em><strong> at</strong></em> <%=tob%>
		<hr/></p>
		<p><em><strong> by   </strong></em>     <%=deliveryMethod%>  ,<em><strong>    Under the Care of</strong></em></p>
		<p><em><strong>Obstetrician Doctor</strong></em></p>
		<%=doctor%>
		<p><em><strong>  </strong></em></p>
		<p><strong>and Paediatrician Doctor</strong>
		</p>
		<hr/>
		<p align="center"><em><strong>Issuing authority
		</strong>
		</em>
		<%}%>
	</form>
</body>
</html>
