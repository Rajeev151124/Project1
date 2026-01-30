<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PatientIoDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientIoTimingTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import=" java.text.DateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>	
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientIoDetailsTbl" scope="page" />
	<head>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="autocompleteManager/cgslJquery.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
		<script type="text/javascript" src="webcam_files/jquery.js"></script>
		<script type="text/javascript" src="webcam_files/prettify.js"></script>
		<script src="webcam_files/default.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script src="js/aw.js" type="text/javascript"></script>
		<script language="javaScript" type="text/javaScript" src="js/timepicker.js"></script>
		<script src="js/XYGraph.js" type="text/javascript"></script>
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<style>
	html, body {
	height: 100%;
}
body {
	margin: 0;
	padding: 0;
	border: 0;
	/*background-color: #EFECE6;*/
	height:100%;
}
#contentCA {
	width: 100%;
	height: 100%;
	background-color: #fff;
	margin: 0 auto;
	padding: 0;
	font: 12px/1.5 Verdana;
}
td.contentCA div {
	margin: 0 auto;
	height: 10.9em;
	overflow: auto;
	padding: 2px;
	text-align: left;
	width: 96%;
	background:#FFFFFF;
}
h3{
	padding:0px;
	margin:0px;
}
.activeproblems{
	BORDER-BOTTOM: #aa3234 1px solid;
		 BORDER-TOP: #db8494 1px solid TEXT-ALIGN: left;
			/*background: #c96e76; /* for non-css3 browsers */
			filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#ca677b', endColorstr='#bd404a', GradientType=0 );
		 filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#c14855', endColorstr='#c96e76'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#c14855), to(#c96e76)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #c14855, #c96e76); /* for firefox 3.6+ */
			FONT-FAMILY: Verdana;
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			FONT-WEIGHT: bold;
			display:block;
			height: 18px;
			padding: 2px 0;
}
.currentmedications{
BORDER-BOTTOM: #4c7818 1px solid;
			BORDER-TOP: #b6cd41 1px solid; 
			TEXT-ALIGN: left;
			filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#acbe35', endColorstr='#779b1b', GradientType=0 );
			filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#acbe35', endColorstr='#779b1b'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#acbe35), to(#779b1b)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #acbe35, #779b1b); /* for firefox 3.6+ */
			FONT-FAMILY: Verdana;
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			FONT-WEIGHT: bold;
			display:block;
			height: 18px;
			padding: 2px 0;
}
.clinicalnotes{
BORDER-BOTTOM: #65323a 1px solid;
			TEXT-ALIGN: left;
			BORDER-TOP: #af6c85 1px solid;
			filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#97556d', endColorstr='#7e3e4f', GradientType=0 );
			filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#acbe35', endColorstr='#779b1b'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#acbe35), to(#779b1b)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #97556d, #7e3e4f); /* for firefox 3.6+ */	
			FONT-FAMILY: Verdana;	
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			display:block;
			FONT-WEIGHT: bold;
			height: 18px;
			padding: 2px 0;
}
		div#ccStyle, div#hisIllnessStyle{	
			padding:4px 4px;
		}
		div#icdTableStyle{
			border:1px solid #B2B2B2;
			width:100%;
			height:794px;
			overflow-y: auto;
			overflow-x: auto;
			border-radius: 4px;
			box-shadow: 0 0 2px 1px rgba(0, 0, 0, 0.1) inset;
		}
		tr.withHoldCss{
			background-color:#FF0000;
		} 
		tr.deactivateCss{
			background-color:#C0C0C0;
		}
		tr.narcoticCss{
			background-color:#00CC33;
		}
		tr.highRisk{
			background-color:#FF3333;
		}
		tr.spaceUnderHdr td {
			padding-top: 8px;
		}
		TD.COLUMNHEADERCENTERNEW1 {
			BORDER-BOTTOM: #aa3234 1px solid;
		 BORDER-TOP: #db8494 1px solid TEXT-ALIGN: left;
			/*background: #c96e76; /* for non-css3 browsers */
			filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#ca677b', endColorstr='#bd404a', GradientType=0 );
		 filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#c14855', endColorstr='#c96e76'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#c14855), to(#c96e76)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #c14855, #c96e76); /* for firefox 3.6+ */
			FONT-FAMILY: Verdana;
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			FONT-WEIGHT: bold;
		}
		TD.COLUMNHEADERCENTER1 {
			BORDER-BOTTOM: #db8494 1px solid;
			BORDER-LEFT: #db8494 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #fbf4f6;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		TD.COLUMNHEADERCENTERICONS1 {
			BORDER-BOTTOM: #db8494 1px solid;
			BORDER-LEFT: #db8494 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #fbf4f6;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		.borderhighlight1 {
			BORDER-BOTTOM: #aa3234 1px solid;
			TEXT-ALIGN: left;
			BORDER-LEFT: #aa3234 1px solid;
			MARGIN: 0px;
			BORDER-COLLAPSE: collapse;
			BACKGROUND-REPEAT: repeat-x;
			FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: top;
			BORDER-TOP: #aa3234 1px solid;
			FONT-WEIGHT: normal;
			BORDER-RIGHT: #aa3234 1px solid
		}
		TD.COLUMNHEADERCENTERICONS7 {
			BORDER-BOTTOM: #c0d64e 1px solid;
			BORDER-LEFT: #c0d64e 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #f6f5e7;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		TD.COLUMNHEADERCENTERNEW7 {
			BORDER-BOTTOM: #4c7818 1px solid;
			BORDER-TOP: #b6cd41 1px solid; 
			TEXT-ALIGN: left;
			filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#acbe35', endColorstr='#779b1b', GradientType=0 );
			filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#acbe35', endColorstr='#779b1b'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#acbe35), to(#779b1b)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #acbe35, #779b1b); /* for firefox 3.6+ */
			FONT-FAMILY: Verdana;
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			FONT-WEIGHT: bold;
		}
		.borderhighlight7 {
			BORDER-BOTTOM: #4c7818 1px solid;
			TEXT-ALIGN: left;
			BORDER-LEFT: #4c7818 1px solid;
			MARGIN: 0px;
			BORDER-COLLAPSE: collapse;
			BACKGROUND-REPEAT: repeat-x;
			FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: top;
			BORDER-TOP: #4c7818 1px solid;
			FONT-WEIGHT: normal;
			BORDER-RIGHT: #4c7818 1px solid
		}
		TD.COLUMNHEADERCENTER16 {
			BORDER-BOTTOM: #af6c85 1px solid;
			BORDER-LEFT: #af6c85 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #f3e9ef;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		.borderhighlight16 {
			BORDER-BOTTOM: #65323a 1px solid;
			TEXT-ALIGN: left;
			BORDER-LEFT: #65323a 1px solid;
			MARGIN: 0px;
			BORDER-COLLAPSE: collapse;
			BACKGROUND-REPEAT: repeat-x;
			FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: top;
			BORDER-TOP: #65323a 1px solid;
			FONT-WEIGHT: normal;
			BORDER-RIGHT: #65323a 1px solid
		}
		TD.COLUMNHEADERCENTERNEW16 {
			BORDER-BOTTOM: #65323a 1px solid;
			TEXT-ALIGN: left;
			BORDER-TOP: #af6c85 1px solid;
			filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#97556d', endColorstr='#7e3e4f', GradientType=0 );
			filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#acbe35', endColorstr='#779b1b'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#acbe35), to(#779b1b)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #97556d, #7e3e4f); /* for firefox 3.6+ */	
			FONT-FAMILY: Verdana;	
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			
			FONT-WEIGHT: bold;
		}
		TD.COLUMNHEADERCENTERICONS2 {
			BORDER-BOTTOM: #f3e975 1px solid;
			BORDER-LEFT: #f3e975 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #fefae2;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		.borderhighlight2 {
			BORDER-BOTTOM: #a29c42 1px solid;
			TEXT-ALIGN: left;
			BORDER-LEFT: #a29c42 1px solid;
			MARGIN: 0px;
			BORDER-COLLAPSE: collapse;
			BACKGROUND-REPEAT: repeat-x;
			FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: top;
			BORDER-TOP: #a29c42 1px solid;
			FONT-WEIGHT: normal;
			BORDER-RIGHT: #a29c42 1px solid	
		}
		.allergies {
			BORDER-BOTTOM: #a19419 1px solid;
			TEXT-ALIGN: left;	
			filter: progid:DXImageTransform.Microsoft.gradient( startColorstr='#97556d', endColorstr='#7e3e4f', GradientType=0 );
			filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#eddb5c', endColorstr='#cebb2e'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#eddb5c), to(#cebb2e)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #eddb5c, #cebb2e); /* for firefox 3.6+ */	
			FONT-FAMILY: Verdana;
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			BORDER-TOP: #f3e975 1px solid;
			FONT-WEIGHT: bold;
			display:block;
			height: 18px;
			padding: 2px 0;
		}
		TD.COLUMNHEADERCENTERICONS14 {
			BORDER-BOTTOM: #70bb67 1px solid;
			BORDER-LEFT: #70bb67 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #f0f7eb;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		.borderhighlight14 {
			BORDER-BOTTOM: #2a7e2b 1px solid;
			TEXT-ALIGN: left;
			BORDER-LEFT: #2a7e2b 1px solid;
			MARGIN: 0px;
			BORDER-COLLAPSE: collapse;
			BACKGROUND-REPEAT: repeat-x;
			FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: top;
			BORDER-TOP: #2a7e2b 1px solid;
			FONT-WEIGHT: normal;
			BORDER-RIGHT: #2a7e2b 1px solid
		}
		.Results{
			BORDER-BOTTOM:#2a7e2b 1px solid;
			TEXT-ALIGN:left;
			filter:progid:DXImageTransform.Microsoft.gradient(startColorstr='#59a351', endColorstr='#379234', GradientType=0);
			filter:progid:DXImageTransform.Microsoft.gradient(startColorstr='#59a351', endColorstr='#379234'); /* for IE */
			background:-webkit-gradient(linear, left top, left bottom, from(#59a351), to(#379234)); /* for webkit browsers */
			background:-moz-linear-gradient(top, #59a351, #379234); /* for firefox 3.6+ */
			FONT-FAMILY:Verdana;
			COLOR: white;
			FONT-SIZE:8pt;
			VERTICAL-ALIGN: middle;
			BORDER-TOP:#7d8dbd 1px solid;
			FONT-WEIGHT:bold;
			display:block;
			height: 18px;
			padding: 2px 0;
		}
		.proceduredetails {
			BORDER-BOTTOM: #3b4584 1px solid;
			TEXT-ALIGN: left;
		FILTER: progid:DXImageTransform.Microsoft.gradient( startColorstr='#6576a8', endColorstr='#465696', GradientType=0 );
		filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#6576a8', endColorstr='#465696'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#6576a8), to(#465696)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #6576a8, #465696); /* for firefox 3.6+ */
			FONT-FAMILY: Verdana;
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			BORDER-TOP: #7d8dbd 1px solid;
			FONT-WEIGHT: bold;
			display:block;
			height: 18px;
			padding: 2px 0;
		}
		TD.COLUMNHEADERCENTER4 {
			BORDER-BOTTOM: #50d3bc 1px solid;
			BORDER-LEFT: #50d3bc 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #f0f9f4;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		.borderhighlight4 {
			BORDER-BOTTOM: #159187 1px solid;
			TEXT-ALIGN: left;
			BORDER-LEFT: #159187 1px solid;
			MARGIN: 0px;
			BORDER-COLLAPSE: collapse;
			BACKGROUND-REPEAT: repeat-x;
			FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: top;
			BORDER-TOP: #159187 1px solid;
			FONT-WEIGHT: normal;
			BORDER-RIGHT: #159187 1px solid
		}
		.pendingorders {
			BORDER-BOTTOM: #159187 1px solid;
			TEXT-ALIGN: left;
		FILTER: progid:DXImageTransform.Microsoft.gradient( startColorstr='#36bea3', endColorstr='#12aa91', GradientType=0 );
		filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#36bea3', endColorstr='#12aa91'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#36bea3), to(#12aa91)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #36bea3, #12aa91); /* for firefox 3.6+ */
			FONT-FAMILY: Verdana;
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			BORDER-TOP: #50d3bc 1px solid;
			FONT-WEIGHT: bold;
			display:block;
			height: 18px;
			padding: 2px 0;
		}
		.encounters {
			BORDER-BOTTOM: #159187 1px solid;
			TEXT-ALIGN: left;
		FILTER: progid:DXImageTransform.Microsoft.gradient( startColorstr='#36bea3', endColorstr='#12aa91', GradientType=0 );
		filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#36bea3', endColorstr='#12aa91'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#36bea3), to(#12aa91)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #36bea3, #12aa91); /* for firefox 3.6+ */
			FONT-FAMILY: Verdana;
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			BORDER-TOP: #50d3bc 1px solid;
			FONT-WEIGHT: bold;
			display:block;
			height: 18px;
			padding: 2px 0;
		}
		.borderhighlight9 {
			BORDER-BOTTOM: #3b4584 1px solid;
			TEXT-ALIGN: left;
			BORDER-LEFT: #3b4584 1px solid;
			MARGIN: 0px;
			BORDER-COLLAPSE: collapse;
			BACKGROUND-REPEAT: repeat-x;
			FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: top;
			BORDER-TOP: #3b4584 1px solid;
			FONT-WEIGHT: normal;
			BORDER-RIGHT: #3b4584 1px solid
		}
		
		TD.COLUMNHEADERCENTERICONS5 {
			BORDER-BOTTOM: #50d3bc 1px solid;
			BORDER-LEFT: #50d3bc 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #f0f9f4;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		.borderhighlight5 {
			BORDER-BOTTOM: #159187 1px solid;
			TEXT-ALIGN: left;
			BORDER-LEFT: #159187 1px solid;
			MARGIN: 0px;
			BORDER-COLLAPSE: collapse;
			BACKGROUND-REPEAT: repeat-x;
			FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: top;
			BORDER-TOP: #159187 1px solid;
			FONT-WEIGHT: normal;
			BORDER-RIGHT: #159187 1px solid
		}
		
		TD.COLUMNHEADERCENTER17 {
			BORDER-BOTTOM: #9c74c1 1px solid;
			BORDER-LEFT: #9c74c1 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #efecf5;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		.borderhighlight17 {
			BORDER-BOTTOM: #613474 1px solid;
			TEXT-ALIGN: left;
			BORDER-LEFT: #613474 1px solid;
			MARGIN: 0px;
			BORDER-COLLAPSE: collapse;
			BACKGROUND-REPEAT: repeat-x;
			FONT-FAMILY: Verdana, Arial, Helvetica, sans-serif;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: top;
			BORDER-TOP: #613474 1px solid;
			FONT-WEIGHT: normal;
			BORDER-RIGHT: #613474 1px solid
		}
		.referralsummary {
			BORDER-BOTTOM: #613474 1px solid;
			TEXT-ALIGN: left;
		FILTER: progid:DXImageTransform.Microsoft.gradient( startColorstr='#835baa', endColorstr='#724390', GradientType=0 );
		filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#835baa', endColorstr='#724390'); /* for IE */
			background: -webkit-gradient(linear, left top, left bottom, from(#835baa), to(#724390)); /* for webkit browsers */
			background: -moz-linear-gradient(top, #835baa, #724390); /* for firefox 3.6+ */
			FONT-FAMILY: Verdana;
			COLOR: white;
			FONT-SIZE: 8pt;
			VERTICAL-ALIGN: middle;
			BORDER-TOP: #9c74c1 1px solid;
			FONT-WEIGHT: bold;
			display:block;
			height: 18px;
			padding: 2px 0;

		}
		.gridData
{
		background-color: #DADADA;
		height:18px;
		font-family: Verdana, Arial, Helvetica, sans-serif;
		font-size: 8pt;
		color: #000000;
		font-weight:normal;
		text-align:left;
		padding-left:10px;
		padding-right:10px;
		vertical-align:middle;
		border-bottom:1px;
		border-top:0px;
		border-left:0px;
		border-right:0px;
		border-style:solid;
		border-color:#EEEEEE;
}	
.codeSnippetContainer {
	clear: both;
	min-width: 260px;
}
.codeSnippetContainerTabs {
	height: 23px;
	position: relative;
	vertical-align: middle;
	z-index: 1;
}
.codeSnippetContainerTab {
	color: #2A2A2A;
	float: left;
	font-family: 'Segoe UI', 'Lucida Grande', Verdana, Arial, Helvetica, sans-serif !important;
	font-size: 12px;
	font-style: normal !important;
	height: 22px;
	padding: 0 15px;
	vertical-align: baseline;
	width: auto;
}
.codeSnippetContainerTabActive {
	background: none repeat scroll 0 0 #F8F8F8;
	border-left: 1px solid #939393;
	border-right: 1px solid #939393;
	border-top: 1px solid #939393;
	color: #707070;
	float: left;
	font-family: 'Segoe UI', 'Lucida Grande', Verdana, Arial, Helvetica, sans-serif !important;
	font-size: 12px;
	font-style: normal !important;
	height: 22px;
	padding: 0 15px;
	vertical-align: baseline;
	width: auto;
}
.codeSnippetContainerTabPhantom {
	background: none repeat scroll 0 0 #F8F8F8;
	border-left: 1px solid #939393;
	border-right: 1px solid #939393;
	border-top: 1px solid #939393;
	color: #C2C2C2;
	float: left;
	font-family: 'Segoe UI', 'Lucida Grande', Verdana, Arial, Helvetica, sans-serif !important;
	font-size: 12px;
	font-style: normal !important;
	height: 22px;
	padding: 0 15px;
	vertical-align: baseline;
	width: auto;
}
.codeSnippetContainerTabSingle {
	background-color: #FFFFFF;
	color: #707070;
	float: left;
	font-family: 'Segoe UI', 'Lucida Grande', Verdana, Arial, Helvetica, sans-serif !important;
	font-size: 12px;
	font-style: normal !important;
	height: 23px;
	position: relative;
	vertical-align: baseline;
	width: auto;
}
.codeSnippetContainerTabSingle {
	border-color: #939393 #939393 #FFFFFF;
	border-style: solid;
	border-top-left-radius: 4px;
	border-top-right-radius: 4px;
	border-width: 1px;
}
.codeSnippetContainerTabSingle a {
	display: inline-block;
	padding: 0 8px;
}
.codeSnippetContainerTab a, .codeSnippetContainerTab a:link, .codeSnippetContainerTab a:visited, .codeSnippetContainerTab a:active {
	color: #000000;
	font-weight: bold;
	position: relative;
	text-decoration: none;
	top: 2px;
}
.codeSnippetContainerTabActive a, .codeSnippetContainerTabActive a:link, .codeSnippetContainerTabActive a:visited, .codeSnippetContainerTabActive a:active {
	color: #707070;
	position: relative;
	text-decoration: none;
	top: 2px;
}
.codeSnippetContainerTabPhantom a, .codeSnippetContainerTabPhantom a:link, .codeSnippetContainerTabPhantom a:visited, .codeSnippetContainerTabPhantom a:active {
	color: #8B8B8B !important;
	position: relative;
	text-decoration: none;
	top: 2px;
}
.codeSnippetContainerTabSingle a, .codeSnippetContainerTabSingle a:link, .codeSnippetContainerTabSingle a:visited, .codeSnippetContainerTabSingle a:active {
	color: #000000;
	font-weight: bold;
	position: relative;
	text-decoration: none;
	top: 2px;
}
.codeSnippetContainerTab a:hover {
	color: #707070;
	position: relative;
	top: 2px;
}
.codeSnippetContainerTabActive a:hover {
	color: #707070;
	position: relative;
	top: 2px;
}
.codeSnippetContainerTabPhantom a:hover {
	color: #C2C2C2;
	position: relative;
	top: 2px;
}
.codeSnippetContainerTabSingle a:hover {
	color: #707070;
	position: relative;
	top: 2px;
}
.codeSnippetContainerCodeContainer {
	border-color: #939393;
	border-left: 1px solid #939393;
	border-style: solid;
	border-width: 1px;
	clear: both;
	margin-bottom: 15px;
	position: relative;
	top: -1px;
}
.codeSnippetToolBar {
	height: auto;
	width: auto;
}
.codeSnippetToolBarText {
	background-color: #FFFFFF;
	float: right;
	height: 0;
	padding-left: 0;
	padding-right: 0;
	position: relative;
	top: -8px;
	vertical-align: top;
	width: auto;
}
.codeSnippetToolBarText a:link, .codeSnippetToolBarText a:visited, .codeSnippetToolBarText a:active {
	background-color: #FFFFFF;
	color: #2A2A2A;
	font-family: 'Segoe UI', 'Lucida Grande', Verdana, Arial, Helvetica, sans-serif !important;
	font-size: 10px;
	font-style: normal !important;
	margin-left: 15px;
	margin-right: 15px;
	padding-left: 8px;
	padding-right: 8px;
	text-decoration: none;
}
.codeSnippetToolBarText a:hover {
	color: #3390B1;
}
.codeSnippetToolBarText a, .codeSnippetToolBarText a:link {
	color: #1364C4;
	text-decoration: none;
}
.codeSnippetToolBarText a:visited, .codeSnippetToolBarText a:active {
	color: #03697A;
	text-decoration: none;
}
.codeSnippetContainerCode {
	margin: 0;
	padding: 4px 2px;
	
	overflow:auto;
}
.codeSnippetContainerCode div {
	margin: 0;
	padding: 0;
}
.codeSnippetContainerCode pre {
	font-family: Consolas, Courier, monospace !important;
	font-style: normal;
	font-weight: normal;
	margin: 0;
	overflow: auto;
	padding: 5px;
	word-wrap: normal;
}
.codeSnippetContainerTabSingle {
	background-color: #FFFFFF;
	border-right: 1px solid #939393;
	border-top: 1px solid #939393;
	font-size: 1em;
	left: auto;
	top: auto;
}
		#extraNotes{
	background-image: url(images/journal_icon.png);
	background-repeat: no-repeat;
	background-color:transparent;
	border:0px;
}
#popup_window{
padding: 10px;
background: #267E8A;
cursor: pointer;
color: #FCFCFC;
margin: 20px 0px 0px 20px;
}
.popup-overlay {
    width: 100%;
    height: 100%;
    position: fixed;
    background: rgba(196, 196, 196, .85);
    top: 0;
    left: 100%;
    opacity: 0;
    -ms-filter:"progid:DXImageTransform.Microsoft.Alpha(Opacity=0)";
    -webkit-transition: opacity .2s ease-out;
    -moz-transition: opacity .2s ease-out;
    -ms-transition: opacity .2s ease-out;
    -o-transition: opacity .2s ease-out;
    transition: opacity .2s ease-out;
}
.overlay .popup-overlay {
    opacity: 1;
    left: 0
}
.popup {
    position: fixed;
    top: 15%;
    left: 30%;
    z-index: -9999;
}
.popup .popup-body {
    background: #ffffff;
    background: -moz-linear-gradient(top, #ffffff 0%, #f7f7f7 100%);
    background: -webkit-gradient(linear, left top, left bottom, color-stop(0%, #ffffff), color-stop(100%, #f7f7f7));
    background: -webkit-linear-gradient(top, #ffffff 0%, #f7f7f7 100%);
    background: -o-linear-gradient(top, #ffffff 0%, #f7f7f7 100%);
    background: -ms-linear-gradient(top, #ffffff 0%, #f7f7f7 100%);
    background: linear-gradient(to bottom, #ffffff 0%, #f7f7f7 100%);
    filter: progid:DXImageTransform.Microsoft.gradient(startColorstr='#ffffff', endColorstr='#f7f7f7', GradientType=0);
    opacity: 0;
    height: 350px;
    width: 1000px;
    margin-left: -200px;
    padding: 15px;
    -ms-filter:"progid:DXImageTransform.Microsoft.Alpha(Opacity=0)";
    -webkit-transition: opacity .2s ease-out;
    -moz-transition: opacity .2s ease-out;
    -ms-transition: opacity .2s ease-out;
    -o-transition: opacity .2s ease-out;
    transition: opacity .2s ease-out;
    position: relative;
    -moz-box-shadow: 1px 2px 3px 1px rgb(185, 185, 185);
    -webkit-box-shadow: 1px 2px 3px 1px rgb(185, 185, 185);
    box-shadow: 1px 2px 3px 1px rgb(185, 185, 185);
    text-align: center;
    border: 1px solid #e9e9e9;
}
.popup.visible, .popup.transitioning {
    z-index: 9999;
}
.popup.visible .popup-body {
    opacity: 1;
    -ms-filter:"progid:DXImageTransform.Microsoft.Alpha(Opacity=100)";
}
.popup .popup-exit {
    cursor: pointer;
    display: block;
    width: 24px;
    height: 24px;
    position: absolute;
    top: 350px;
    left: 50%;
    background: url("images/quit.png") no-repeat;
    
}
.popup .popup-content {
    overflow-y: auto;
}
.popup-content .popup-title {
    font-size: 24px;
    border-bottom: 1px solid #e9e9e9;
    padding-bottom: 10px;
}
.popup-content p {
    font-size: 13px;
    text-align: justify;
}
#patientBanner {
    width: 100%;
    overflow: hidden;
    box-sizing: border-box;
}
.ptBannerTxtClr {
    table-layout: fixed;
}
		</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			String ipaddress	=	request.getServerName();
	        int port			=	request.getLocalPort();
			
			
		%>
			$(function() {
			  $('#recFromDate').datepicker({ 
					minDate: new Date,
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
			   });
			   $('#recToDate').datepicker({ 
					minDate: new Date,
					maxDate: "+1d",
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
			   });
		
			   $('#recFromTime').timepicker({
                    showPeriod: true,
                    showLeadingZero: true
                });
			   $('#recToTime').timepicker({
                    showPeriod: true,
                    showLeadingZero: true
                });
		
			});
			function set(target) {
				document.insertForm.dispatch.value=target;
			}
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			function moveOptionsToTnm(){
				var x=document.getElementById("tnmLen").value;
				var tnmlength=document.getElementById("tnmlength").value;
					if(tnmlength<1){
						for (var i = 1; i <= x; i++) {
						  if(document.getElementById("tnm"+i).checked){
							addRowToTnmAddTable(document.getElementById("tnmId"+i).value,document.getElementById("tnm"+i).value,document.getElementById("tnmName"+i).innerHTML,"");
							}
						}
			        }else{
						jQuery.blockUI( { 
						theme:     true, 
						title:    'Cancer Type', 
						message:  'Already Cancer Type is Added ', 
						timeout:   3000 
						});	
					}
				}
			function addRowToTnmAddTable(tnmId,chekAvail,tnmName){
					//var tbl = 	document.getElementById('tnmlengthTbl');
					var tbl = document.getElementById('tnmlengthTbl');
					var lastRow = tbl.rows.length;
			        var iteration = lastRow+1;
			        var row = tbl.insertRow(lastRow);
                     //var lastRow 	= 	document.getElementById('tnmlength').value;
					//var iteration	= 	parseInt(lastRow)+1;
					//var row = 	tbl.insertRow(iteration);
					
					var cell01 	= 	row.insertCell(0);
				    cell01.style=	"width:1%";
				    var el01 	= 	document.createElement('input');
				    el01.type 	= 	'hidden';
				    el01.name 	= 	'tnmIdAdd' + iteration;
				    el01.id 	= 	'tnmIdAdd' + iteration;
				    el01.value	=	tnmId;
				    cell01.appendChild(el01);
				    
				    var e1h 	= 	document.createElement('input');
				    e1h.type 	= 	'hidden';
				    e1h.name 	= 	'tnmCheckAdd' + iteration;
				    e1h.id   	= 	'tnmCheckAdd' + iteration;
				    e1h.value   =    chekAvail;
				    cell01.appendChild(e1h);
					
					var cell1 = row.insertCell(1);
				    var el1=document.createElement("div");
				    el1.id="tnmNameAdd"+iteration;
				    el1.name="tnmNameAdd"+iteration;
				    var textNode = document.createTextNode(tnmName);
				    el1.appendChild(textNode);
				    cell1.appendChild(el1);
				    
				    var e2h 	= 	document.createElement('input');
				    e2h.type 	= 	'hidden';
					e2h.name 	= 	'tnmNameAdd' + iteration;
					e2h.id   	= 	'tnmNameAdd' + iteration;
					e2h.value   =    tnmName;
					cell1.appendChild(e2h);
					
					var cell2 = row.insertCell(2);
				    var el2=document.createElement("textarea");
				    el2.id="tnmDescription"+iteration;
				    el2.name="tnmDescription"+iteration;
				    cell2.appendChild(el2);
					
					var cell3 = row.insertCell(3);
			        var el3 = document.createElement('img');
			        el3.name = 'tnmDel' + iteration;
			        el3.id = 'tnmDel' + iteration;
			        el3.src="images/delete.png";
			        el3.onclick = function(){deleteRecordFromTnmTable(iteration)};
			        cell3.appendChild(el3);
					
					document.getElementById('tnmlength').value= iteration;
				}
			
			function deleteRecordFromTnmTable(event) {
				var index= event;
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							No: function () {
								$(this).dialog("close");
							},
							Yes: function () {
								var tbl 		= 	document.getElementById('tnmlengthTbl');
								var length  	= 	tbl.rows.length;
								document.getElementById("tnmlengthTbl").deleteRow(0);
								$('#tnmlengthTbl').empty();
					            var tnmStageTbl = $('<table id="tnmlengthTbl" name="tnmlengthTbl" border="0" width="100%" ><input type="hidden" id="tnmlength" name="tnmlength" value="0"/></table>').attr({ id: "tnmlengthTbl" });
					            tnmStageTbl .appendTo("#saveForm");
								document.getElementById("tnmlength").value='0';
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('tnmlengthTbl').value != 0){
								document.getElementById(index).onclick			=	function(event){deleteRecordFromTnmTable(event.target.id)};
							}
						}
					});
			}
		function enableStaging(iteration){
			var x=document.getElementById("tnmLen").value
			var b;
			var count=0;
		 for(var i = 1; i <= x; i++) {
				if(document.getElementById("tnm"+i).checked){
						count =count+1;
					}
			}
          if(count>=1){
					document.getElementById("staging").style.display='block';
			}else{
				    $('#saveForm')[0].reset();	
				    document.getElementById("tnmlength").value='0';
					document.getElementById("staging").style.display='none';
					document.getElementById("tnmPrefixlengthTbl").style.display='none';
					document.getElementById("tnmStagelengthTbl").style.display='none';
					$('#tnmlengthTbl').empty();
					var tnmCancerTbl = $('<table id="tnmlengthTbl" name="tnmlengthTbl" border="0" width="100%" ><input type="hidden" id="tnmlength" name="tnmlength" value="0"/></table>').attr({ id: "tnmlengthTbl" });
					tnmCancerTbl.appendTo("#saveForm");
					$('#tnmStagelengthTbl').empty();
					//var tnmStageTbl = $('<table id="tnmStagelengthTbl"  style="display:none"  name="tnmStagelengthTbl" border="1" width="100%" ><caption>T,N,M,Stage</caption><input type="hidden" id="tnmStagelength" name="tnmStagelength" value="0"/></table>').attr({ id: "tnmStagelengthTbl" });
					//tnmStageTbl.appendTo("#saveForm");
					$("#tnmStagelengthTbl").append('<caption>T N M Stage</caption>');
				    $("#tnmStagelengthTbl").append('<table id="tnmStagelengthTbl"  style="display:none"  name="tnmStagelengthTbl" border="1" width="100%" ><caption>T N M Stage</caption><input type="hidden" id="tnmStagelength" name="tnmStagelength" value="0"/></table>');
		    
				
		         }
		  for(b=1;b<=x;b++){
				if(document.getElementById('tnm'+iteration).checked){
					if(iteration!=b && document.getElementById('tnm'+b).checked) {
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Cancer Type', 
							message:  'Please Select Only One Checkbox', 
							timeout:   3000 
							});
							document.getElementById('tnm'+iteration).checked=false;
							return false;
					 }
				}
			}	
		 }
			function addRowToTnmTable(data){
				var tbl 		= 	document.getElementById('tnmLenTbl');
				var lastRow 	= 	document.getElementById('tnmLen').value;
				var iteration	= 	parseInt(lastRow)+1;
				var row 		= 	tbl.insertRow(iteration);
				var cell01 	= 	row.insertCell(0);
				cell01.style=	"width:1%";
				var el01 	= 	document.createElement('input');
				el01.type 	= 	'checkbox';
				el01.name 	= 	'tnm' + iteration;
				el01.id 	= 	'tnm' + iteration;
				el01.onclick=function (){enableStaging(iteration)};
				//el01.value	=	data.codeDesc;
				cell01.appendChild(el01);
				
				var e1h 	= 	document.createElement('input');
				e1h.type 	= 	'hidden';
				e1h.name 	= 	'tnmId' + iteration;
				e1h.id   	= 	'tnmId' + iteration;
				e1h.value   =  data.codeDesc;
				cell01.appendChild(e1h);
				
				
				var cell1 = row.insertCell(1);
				var el1=document.createElement("div");
				el1.id="tnmName"+iteration;
				el1.name="tnmName"+iteration;
				var textNode = document.createTextNode(data.displayDesc);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				var e2h 	= 	document.createElement('input');
				e2h.type 	= 	'hidden';
				e2h.name 	= 	'tnmName' + iteration;
				e2h.id   	= 	'tnmName' + iteration;
				e2h.value   =  data.displayDesc;
				cell1.appendChild(e2h);
				
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('a');
                var textNode = document.createTextNode("View");
                el2.setAttribute('href', "#");
				el2.onclick=function(){viewDetailsForCancer(document.getElementById('tnmId'+iteration).value,data.displayDesc )};
				el2.appendChild(textNode);
                cell2.appendChild(el2);
				
				document.getElementById("tnmLen").value	=	iteration;
			}	
			function viewDetailsForCancer(cancerId,cancerType){
				//alert(cancerId+" "+cancerType);
				//$("#example-popup").css("display","block");
					//$(document).ready(function ($) {
						//$('[data-popup-target]').trigger( "click" );
					//});
               //window.open("userManual/User Manual.pdf","_top");
				if(cancerType=="Carcinoma Breast"){
					   var targetWin = window.open("userManual/Carcinoma Breast.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Carcinoma Cervix"){
					   var targetWin = window.open("userManual/Carcinoma Cervix.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Carcinoma Ovary"){
					   var targetWin = window.open("userManual/Carcinoma Ovary.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Gastric Carcinoma"){
					   var targetWin = window.open("userManual/Gastric Carcinoma.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Carcinoma Colon"){
					   var targetWin = window.open("userManual/Carcinoma Colon.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Renal Cell Carcinoma"){
					   var targetWin = window.open("userManual/Renal Cell Carcinoma.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Hepatocellular Carcinoma"){
					   var targetWin = window.open("userManual/Hepatocellular Carcinoma.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Non Small Cell Carcinoma Lung "){
					   var targetWin = window.open("userManual/Non Small Cell Carcinoma Lung.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Carcinoma Prostate "){
					   var targetWin = window.open("userManual/Carcinoma Prostate.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Carcinoma Bladder"){
					   var targetWin = window.open("userManual/Carcinoma Bladder.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Germ Cell Tumor"){
					   var targetWin = window.open("userManual/Germ Cell Tumor.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Squamous Cell or Basal Cell Carcinoma Skin"){
					   var targetWin = window.open("userManual/Squamous Cell or Basal Cell Carcinoma Skin.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Malignant Melanoma"){
					   var targetWin = window.open("userManual/Malignant Melanoma.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Carcinoma Oesophagus"){
					   var targetWin = window.open("userManual/Carcinoma Oesophagus.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Carcinoma Oesophagogastric Junction"){
					   var targetWin = window.open("userManual/Carcinoma Oesophagogastric Junction.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Carcinoma Vagina"){
					   var targetWin = window.open("userManual/Carcinoma Vagina.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Carcinoma Endometrium"){
					   var targetWin = window.open("userManual/Carcinoma Endometrium.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }	
				if(cancerType=="H&N Oral Cavity and Larynx"){
					   var targetWin = window.open("userManual/H&N Oral Cavity and Larynx.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }	
				if(cancerType=="Oral Cavity and Larynx"){
					   var targetWin = window.open("userManual/Oral Cavity and Larynx.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }	
				if(cancerType=="H&N Nasopharynx"){
					   var targetWin = window.open("userManual/H&N Nasopharynx.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }	
				if(cancerType=="Nasopharynx"){
					   var targetWin = window.open("userManual/Nasopharynx.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }	
				if(cancerType=="H&N Oropharynx and Hypopharynx"){
					   var targetWin = window.open("userManual/H&N Oropharynx and Hypopharynx.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }	
				if(cancerType=="Oropharynx and Hypopharynx"){
					   var targetWin = window.open("userManual/Oropharynx and Hypopharynx.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }	
				if(cancerType==" H&N Nasal Cavity and Paranasal Sinuses"){
					   var targetWin = window.open("userManual/H&N Nasal Cavity and Paranasal Sinuses.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Nasal Cavity and Paranasal Sinuses"){
					   var targetWin = window.open("userManual/Nasal Cavity and Paranasal Sinuses.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="H&N Major salivary glands"){
					   var targetWin = window.open("userManual/H&N Major salivary glands.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Major salivary glands"){
					   var targetWin = window.open("userManual/Major salivary glands.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="H&N Mucosal Melanoma"){
					   var targetWin = window.open("userManual/H&N Mucosal Melanoma.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				if(cancerType=="Mucosal Melanoma"){
					   var targetWin = window.open("userManual/Mucosal Melanoma.htm",'123','scrollbars=yes;dialogWidth:800; dialogHeight:400;')
				   }
				}
		$(document).ready(function () {
				$.ajax({
					  type: "GET",
					  url: "tnm.do?dispatch=getTnmSearch",
					  dataType:"json",
					  success: function(data){
					         if(data.Messages.length){
							  $.each(data.Messages, function(i,data){
								addRowToTnmTable(data);
								});
							}
						jQuery.unblockUI();
						}
					});	
				<%	ArrayList al	=	null;
				if(request.getAttribute("List")!=null){
					al		=	(ArrayList)request.getAttribute("List");
				}if(request.getAttribute("Status") != null) {
					String status 	=	(String) request.getAttribute("Status");  
					if(status=="UP"){
						status=" Update Sucessfully ";
					} else if(status=="SA"){
						status=" Saved Sucessfully ";
					}%>
					jQuery.blockUI( { 	
						theme:     true, 
						title:    'Nursing IO ', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<%	}if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("update")){ %>
						//console.log("update------------");
						document.getElementById('tab1').click();
						document.getElementById('recFromDate').readOnly=true;
						document.getElementById('recToDate').readOnly=true;
						document.getElementById('recFromTime').readOnly=true;
						document.getElementById('recToTime').readOnly=true;
						$('#recFromDate').datepicker("destroy");
						$('#recToDate').datepicker("destroy");
						$('#recFromTime').timepicker('destroy');
						$('#recToTime').timepicker('destroy');
			<%		}else{%>
						document.getElementById('tab2').click();
			<%		}
				}%>		
				loadValues();
			<% 	if(al!=null){%>
					jQuery.unblockUI();
			<%	}%>
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			function loadValues() {
			<%	String userId 					= 	"";
				HttpSession session1			=	request.getSession(false);
				DateFormat timeFormatter		=	new SimpleDateFormat("hh:mm:ss");
				SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
				SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd/MM/yyyy");
				if(session1.getAttribute("LoginUser")!=null){
					userId 			=	session1.getAttribute("LoginUser").toString(); 
				}	
				String userdesc	=	userId;
				String patName	=	"";
				long diffDays	=	0;
				if(request.getAttribute("nurseio")!=null){
					bean =(PatientIoDetailsTbl)request.getAttribute("nurseio");
					if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getFirstName()!=null){
						patName=bean.getPatientDetailsTbl().getFirstName();
					}if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getLastName()!=null){
						patName=patName+" "+bean.getPatientDetailsTbl().getLastName();
					}
					diffDays=bean.getDiffDays();					
					if(bean.getEpisodeDetailsTbl()!=null) {  %> 
						$("#episodeId").val('<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>') ;
						document.getElementById("visit").innerHTML				=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
						document.getElementById("episodeId").value					=	'<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>';
				<%		if(bean.getMasterBedTbl()!=null){%>
							document.getElementById("bedNameView").innerHTML			=	'<%=bean.getMasterBedTbl().getBedName()%>';
							$("#bed").val('<%=bean.getMasterBedTbl().getBedId() %>') ;
							document.getElementById("nursingStationView").innerHTML		=	'<%=bean.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc()%>';
				<%		}
						if(bean.getPatientDetailsTbl()!=null) {
							String imagePath=	bean.getPatientDetailsTbl().getPatientImagePath();		%>
							document.getElementById("patId").innerHTML		=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patientId").value				=	'<%=bean.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patName").innerHTML		=	'<%=patName%>';
				<%			if(bean.getPatientDetailsTbl().getDob() != null) { %>
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf.format(bean.getPatientDetailsTbl().getDob()))%>';
				<%			}
							if(bean.getEpisodeDetailsTbl().getGeneratedDate()!= null) { %>
								document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv.format(bean.getEpisodeDetailsTbl().getGeneratedDate())%>';
				<%			}if(bean.getPatientDetailsTbl().getMasterGenderTbl()!= null) { 	%>
							   document.getElementById("gender").innerHTML			=	'<%=bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';	
				<%		}	
							if(bean.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
								document.getElementById("bloodGroup").innerHTML		=	'<%=bean.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
				<%			}if(bean.getPatientDetailsTbl().getPhotoIdCard() != null) {
								byte[] patIdCardImage;
								patIdCardImage=Base64.encodeBase64(bean.getPatientDetailsTbl().getPhotoIdCard());%>
								//createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%			}else{
							
							}
						}if(bean.getEpisodeDetailsTbl().getEmpDetailsTbl()!=null){%>
							document.getElementById("consdoctor").innerHTML				=	'<%=bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName()+" "+bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName()%>';
							$("#doctorId").val('<%=bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId()%>') ;
				<%		}if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null){%>
							document.getElementById("speciality").innerHTML				=	'<%=bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';		
				<%		}
					} if(bean.getPatientDetailsTbl()!=null) {   %> 
						$("#patientId").val('<%=bean.getPatientDetailsTbl().getPatientId()%>') ;
		   <%		} if(bean.getEmpDetailsTblByDoctorId()!=null) {   %> 
						$("#doctorId").val('<%=bean.getEmpDetailsTblByDoctorId().getEmployeeId()%>') ;	
		   <%		} if(bean.getEmpDetailsTblByDoctorId()!=null) {   %> 
						$("#doctorName").val('<%=bean.getEmpDetailsTblByDoctorId().getFirstName()%>') ;	
		   <%		}if(bean.getMasterWardTbl()!=null) {   %> 
						$("#wardId").val('<%=bean.getMasterWardTbl().getWardId()%>') ;	
		   <%		}if(bean.getMasterWardTbl()!=null) {   %> 
						$("#wardName").val('<%=bean.getMasterWardTbl().getWardName()%>') ;	
		   <%		}if(bean.getMasterDepartmentTbl()!=null) {   %> 
						$("#deptId").val('<%=bean.getMasterDepartmentTbl().getDeptId()%>') ;	
		   <%		}if(bean.getMasterDepartmentTbl()!=null) {   %> 
						$("#deptDesc").val('<%=bean.getMasterDepartmentTbl().getDepartmentDesc()%>') ;	
		   <%		}if(bean.getMasterBedTbl() !=null) {   %> 
						$("#bedNumber").val('<%=bean.getMasterBedTbl().getBedId()%>') ;	
		   <%		}if(bean.getMasterBedTbl() !=null) {   %> 
						$("#bedName").val('<%=bean.getMasterBedTbl().getBedName()%>') ;
						$("#bed").val('<%=bean.getMasterBedTbl().getBedId() %>') ;
		   <%		}if(userdesc!=null) {   %> 
						$("#nurseId").val('<%=userdesc%>') ;	
		   <%		}if( bean.getRecordingDate()!=null) { 
						 SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");		%> 
						$("#recFromDate").val('<%=sdf1. format ( bean.getRecordingDate())%>') ;	
		   <%		}else{%>
						$("#recFromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%		}
					if( bean.getRecordingEndDate()!=null) { 
						 SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");		%> 
						$("#recToDate").val('<%=sdf1. format ( bean.getRecordingEndDate())%>') ;	
		   <%		}else{%>
						$("#recToDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%		}if( bean.getMasterDepartmentTbl()!=null) {   %> 
						$("#dept").val('<%=bean.getMasterDepartmentTbl().getDeptId() %>') ;	
		   <%		}if( bean.getMasterWardTbl() !=null) {   %> 
						$("#ward").val('<%=bean.getMasterWardTbl().getWardId()  %>') ;	
		   <%		}if( bean.getGeneratedDate() !=null) {   %> 
						$("#createdDate").val('<%=bean.getGeneratedDate() %>') ;	
		   <%		}if( bean.getGeneratedBy() !=null) {   %> 
						$("#createdBy").val('<%=bean.getGeneratedBy()  %>') ;	
		   <%		}if( bean.getGeneratedTime()  !=null) {   %> 
						$("#createdTime").val('<%=timeFormatter.format(bean. getGeneratedTime()) %>') ;	
		   <%		}if( bean.getRecordingInterval()  !=null) {   %> 
						$("select[name='recInterval'] option[value='<%=bean.getRecordingInterval()%>']").attr("selected", true);	
		   <%		}if( bean.getRecordingDate() !=null) { 
						 SimpleDateFormat sdf1				=	new SimpleDateFormat("dd/MM/yyyy");	%> 
						$("#recDate1").val('<%=sdf1. format ( bean.getRecordingDate())%>') ;
		   <%		}if( bean.getComments() !=null) {   %> 
						$("#comments").val('<%=bean.getComments() %>') ;	 
		   <%		}if( bean.getFromTime() !=null) {   %> 
						$("#recFromTime").val('<%=bean.getFromTime() %>') ;	 
		   <%		}if( bean.getToTime() !=null) {   %> 
						$("#recToTime").val('<%=bean.getToTime() %>') ;	 
		   <%		}
					if( bean.getIoId() !=null) {   %> 
						$("#ioId").val('<%=bean.getIoId()%>') ;	 
		   <%		}
				}else{%>
					$("#recFromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
					$("#recToDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%	}%>
			 tnmSearch();
			<%    
				String patFullName              = "";
				SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			    if(request.getAttribute("episodeBean") != null)
				{
				     epForm = (EpisodeDetailsTbl) request.getAttribute("episodeBean");
					if(epForm.getPatientDetailsTbl().getMasterTitleTbl()!=null){
						patFullName = epForm.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(epForm.getPatientDetailsTbl().getFirstName()!=null){
						patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getFirstName();
					}
					if(epForm.getPatientDetailsTbl().getMiddleName()!=null){
						patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getMiddleName();
					}
					if(epForm.getPatientDetailsTbl().getLastName()!=null){
						patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getLastName();
					}
					 %>
				 <% if(epForm.getPatientDetailsTbl()!=null) { %>
					  document.getElementById("patName").innerHTML		=	'<%=patFullName%>';	
					  document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()))%>';
				 <%}if(epForm.getPatientDetailsTbl().getMasterGenderTbl()!= null) { 	%>
					   document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>'; 
	             <%}if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
					   document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
		         <%}if(epForm.getMasterDepartmentTbl()!=null){%>
					   document.getElementById("speciality").innerHTML			=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';							   
			     <%}if(epForm.getEmpDetailsTbl()!=null){ %>
						document.getElementById("doctor").innerHTML				=	'<%=epForm.getEmpDetailsTbl().getFirstName()%>';
				 <%}if(epForm.getGeneratedTime()!= null) { %>
					   document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv1.format(epForm.getGeneratedTime())%>';
				 <%}%>
			     <%}
			     %>
			     updatePatientName(window.opener.document.getElementById('patName').innerHTML,'patName',33);
					updatePatientName(window.opener.document.getElementById('doctor').innerHTML,'doctor',40);
					updatePatientName(window.opener.document.getElementById('consDoctor').innerHTML,'consDoctor',40);
			} 	 var patientValue ='<%=bean.getPatientDetailsTbl().getPatientId()%>';
			var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{ document.getElementById('photoCard').style.display='block';
						document.getElementById("photoCard").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg" alt="Photo" height="70" width="70">';
				 } else {
				 
				}
			  }
			
			    function printPatientDetails() {
					var queryString 	= 	"";	 
					var pid				= 	document.getElementById("patientId").value;	 
					queryString 		= 	queryString +"patientId="+pid+"&";   
					MM_openBrWindow('patientInfoForClinical.jsp?'+queryString,'','width=750,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
				}	
			
      function fetchStagingData(iteration){
    	  var tnmId;
		  var a=document.getElementById('tnmPrefixlength').value
		  var cancerType = document.getElementById('tnmLen').value;
		  var b;
		  var count=1;
		  for(var i=1;i<=parseInt(cancerType);i++){
			  if(document.getElementById('tnm'+i).checked){
				  tnmId=document.getElementById('tnmId'+i).value;
			  }
		  }
		  for(b=1;b<=a;b++){
			if(document.getElementById('checkprefix'+iteration).checked){
				if(iteration!=b && document.getElementById('checkprefix'+b).checked) {
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Prefix', 
							message:  'Please Select Only One Checkbox', 
							timeout:   3000 
							});
							document.getElementById('checkprefix'+iteration).checked=false;
							return false;
						    }
						}
					}
		if(document.getElementById('checkprefix'+iteration).checked==false){
			   document.getElementById('tnmStagelengthTbl').style.display='none';
		}else{
			 var tbl = document.getElementById('tnmStagelengthTbl');
		     var lastRow = tbl.rows.length;
			 if(lastRow>1){
				  document.getElementById('tnmStagelengthTbl').style.display='block';
			  }else{		
		        $.ajax({
			    type: "GET",
			    url: "tnm.do?dispatch=getStagingSearch&cancerTypeId="+tnmId,
			    dataType:"json",
				success: function(data){
					    var stageHTML = '<tr><th>check</th><th>T</th><th>N</th><th>M</th><th>Staging</th></tr>';
				        if(data.Messages.length){
				            $.each(data.Messages, function(i,data){
						    fetchStageData(data);
							//var i=1;	
                           // stageHTML += '<tr><td><input type=checkbox id=checkstage name=checkstage onclick=checkSingleStage(); /></td><td>' + data.tCancer + '</td><td>' + data.nCancer + '</td><td>' + data.mCancer + '</td><td>'+data.stagingCancer+'</td><input type="hidden" id="tnmStagelength" name="tnmStagelength" value="0"/></tr>';
							//i++;
						    });
							//$('#stage_table').append(stageHTML);
							//document.getElementById('stage_table').style.display='block';
					    }else{
							jQuery.blockUI( { 
								theme:     true, 
								title:    'TnmStage', 
								message:  'Data is not Available', 
								timeout:   500
								});
						}
						//jQuery.unblockUI();
				 }
			  });	
		    }	
		}
	  }
  function  checkSingleStage(iteration){
	    var a=document.getElementById('tnmStagelength').value;
		var b;
		 for(b=1;b<=a;b++){
			if(document.getElementById('checkstage'+iteration).checked){
				if(iteration!=b && document.getElementById('checkstage'+b).checked) {
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Stage', 
							message:  'Please Select Only One Checkbox', 
							timeout:   3000 
							});
							document.getElementById('checkstage'+iteration).checked=false;
							return false;
				}
			}
		}  
	  }
	function  fetchStageData(data){
		var tbl = document.getElementById('tnmStagelengthTbl');
		var lastRow = tbl.rows.length;
		var iteration = lastRow+1;
		var row = tbl.insertRow(lastRow);
	  
		var cell01 	= 	row.insertCell(0);
		cell01.style=	"width:1%";
		var el01 	= 	document.createElement('input');
		el01.type 	= 	'checkbox';
		el01.name 	= 	'checkstage' + iteration;
		el01.id 	= 	'checkstage' + iteration;
		el01.onclick=function (){checkSingleStage(iteration)};
		cell01.appendChild(el01);
		
		var cell1 = row.insertCell(1);
		var el1=document.createElement("div");
		el1.id="stageT"+iteration;
		el1.name="stageT"+iteration;
		var textNode = document.createTextNode(data.tCancer);
		el1.appendChild(textNode);
		cell1.appendChild(el1);
		
		var elh 	= 	document.createElement('input');
		elh.type 	= 	'hidden';
		elh.name 	= 	'stageId' + iteration;
		elh.id   	= 	'stageId' + iteration;
		elh.value   =    data.stageId;
		cell1.appendChild(elh);
		
		var e2h 	= 	document.createElement('input');
		e2h.type 	= 	'hidden';
		e2h.name 	= 	'stageT' + iteration;
		e2h.id   	= 	'stageT' + iteration;
		e2h.value   =    data.tCancer;
		cell1.appendChild(e2h);
		
		
		var cell2 = row.insertCell(2);
		var el2=document.createElement("div");
		el2.id="stagetN"+iteration;
		el2.name="stagetN"+iteration;
		var textNode = document.createTextNode(data.nCancer);
		el2.appendChild(textNode);
		cell2.appendChild(el2);
		
		var e3h 	= 	document.createElement('input');
		e3h.type 	= 	'hidden';
		e3h.name 	= 	'stagetN' + iteration;
		e3h.id   	= 	'stagetN' + iteration;
		e3h.value   =    data.nCancer;
		cell2.appendChild(e3h);
		
		var cell3 = row.insertCell(3);
		var el3=document.createElement("div");
		el3.id="stagetM"+iteration;
		el3.name="stagetM"+iteration;
		var textNode = document.createTextNode(data.mCancer);
		el3.appendChild(textNode);
		cell3.appendChild(el3);
		
		var e4h 	= 	document.createElement('input');
		e4h.type 	= 	'hidden';
		e4h.name 	= 	'stagetM' + iteration;
		e4h.id   	= 	'stagetM' + iteration;
		e4h.value   =    data.mCancer;
		cell3.appendChild(e4h);
		
		var cell4 = row.insertCell(4);
		var el4=document.createElement("div");
		el4.id="stageS"+iteration;
		el4.name="stageS"+iteration;
		var textNode = document.createTextNode(data.stagingCancer);
		el4.appendChild(textNode);
		cell4.appendChild(el4);
		
		var e5h 	= 	document.createElement('input');
		e5h.type 	= 	'hidden';
		e5h.name 	= 	'stageS' + iteration;
		e5h.id   	= 	'stageS' + iteration;
		e5h.value   =    data.stagingCancer;
		cell4.appendChild(e5h);
		
		document.getElementById('tnmStagelength').value=iteration;
		document.getElementById('tnmStagelengthTbl').style.display='block';
	}
	 function addRowToPrefixTable(data){
		var tbl = document.getElementById('tnmPrefixlengthTbl');
		var lastRow = tbl.rows.length;
		var iteration = lastRow+1;
		var row = tbl.insertRow(lastRow);
	  
		
		var cell01 	= 	row.insertCell(0);
		cell01.style=	"width:1%";
		var el01 	= 	document.createElement('input');
		el01.type 	= 	'checkbox';
		el01.name 	= 	'checkprefix' + iteration;
		el01.id 	= 	'checkprefix' + iteration;
	    el01.onclick=function (){fetchStagingData(iteration)};
		//el01.value	=	data.prefixId;
		cell01.appendChild(el01);
		
		var e0h 	= 	document.createElement('input');
		e0h.type 	= 	'hidden';
		e0h.name 	= 	'prefixId' + iteration;
		e0h.id   	= 	'prefixId' + iteration;
		e0h.value   =    data.prefixId;
		cell01.appendChild(e0h);
		
		var cell1 = row.insertCell(1);
		var el1=document.createElement("div");
		el1.id="prefixCode"+iteration;
		el1.name="prefixCode"+iteration;
		var textNode = document.createTextNode(data.prefixCode);
		el1.appendChild(textNode);
		cell1.appendChild(el1);
		
		var e1h 	= 	document.createElement('input');
		e1h.type 	= 	'hidden';
		e1h.name 	= 	'prefixCode' + iteration;
		e1h.id   	= 	'prefixCode' + iteration;
		e1h.value   =    data.prefixCode;
		cell1.appendChild(e1h);
		
		var cell2 = row.insertCell(2);
		var el2=document.createElement("div");
		el2.id="prefixDescription"+iteration;
		el2.name="prefixDescription"+iteration;
		var textNode = document.createTextNode(data.prefixDescription);
		el2.appendChild(textNode);
		cell2.appendChild(el2);
		
		var e2h 	= 	document.createElement('input');
		e2h.type 	= 	'hidden';
		e2h.name 	= 	'prefixDescription' + iteration;
		e2h.id   	= 	'prefixDescription' + iteration;
		e2h.value   =    data.prefixDescription;
		cell2.appendChild(e2h);
		
		document.getElementById('tnmPrefixlength').value=iteration;
		document.getElementById('tnmPrefixlengthTbl').style.display='block';
		
				
	}
       function getPrefix(check){
		   if(document.getElementById('stagingcheck').checked==false){
			   document.getElementById('tnmPrefixlengthTbl').style.display='none';
			   document.getElementById('tnmStagelengthTbl').style.display='none';
			   document.getElementById('staging').style.display='none';
			   //$('#saveForm')[0].reset();
		     }else{
			      var tbl = document.getElementById('tnmPrefixlengthTbl');
		          var lastRow = tbl.rows.length;
			      if(lastRow>0){
				      document.getElementById('tnmPrefixlengthTbl').style.display='block';
			      }else{
		              $.ajax({
					  type: "GET",
					  url: "tnm.do?dispatch=getPrefixSearch",
					  dataType:"json",
					  success: function(data){
					         if(data.Messages.length){
							  $.each(data.Messages, function(i,data){
								addRowToPrefixTable(data);
								});
							}
						jQuery.unblockUI();
						}
					});	
			   }
	       }
        }	
		$('#tnmSave').live('click', function (event) {
            var tnmlen=document.getElementById("tnmLen").value;
			var count=0;
		    for(var i = 1; i <= tnmlen; i++) {
				if(document.getElementById("tnm"+i).checked){
						count =count+1;
					}
			}
			if(count==0){
                 jQuery.blockUI( { 
				 theme:     true, 
				 title:    'Cancer Type', 
				 message:  'Please Select  One Cancer Type', 
				 timeout:   3000 
				});
				
			}else{
				document.getElementById("tnmSave").disabled = true;
				var patId=document.getElementById('patientId').value;
				var epdId=document.getElementById('episodeId').value;
				var jqxhr = $.post("tnm.do?dispatch=save&patientId="+patId+"&episodeId="+epdId,$( "#saveForm" ).serialize(), {type: "data",success: function (data) {	}	})
									.done(function(responseText) { 
									 alert(responseText);
										$('#saveForm')[0].reset();
										$('#tnmlengthTbl').empty();
					                    var tnmCancer = $('<table id="tnmlengthTbl" name="tnmlengthTbl" border="0" width="100%" ><input type="hidden" id="tnmlength" name="tnmlength" value="0"/></table>').attr({ id: "tnmlengthTbl" });
					                    tnmCancer.appendTo("#saveForm");
					                	document.getElementById("tnmlength").value='0';
										$('#tnmPrefixlengthTbl').empty();
				                    	var tnmPrefix = $(' <table id="tnmPrefixlengthTbl"  style="display:none"  name="tnmPrefixlengthTbl" border="1" width="100%" ><caption>Prefix</caption><input type="hidden" id="tnmPrefixlength" name="tnmPrefixlength" value="0"/></table>').attr({ id: "tnmPrefixlengthTbl" });;
					                    tnmPrefix.appendTo("#saveForm");
										$('#tnmStagelengthTbl').empty();
				                    	var tnmStage = $('<table id="tnmStagelengthTbl"  style="display:none"  name="tnmStagelengthTbl" border="1" width="100%" ><caption>T,N,M,Stage</caption><input type="hidden" id="tnmStagelength" name="tnmStagelength" value="0"/></table>').attr({ id: "tnmStagelengthTbl" });;
				                    	tnmStage.appendTo("#saveForm");
										document.getElementById("tnmSave").disabled = false;
									    document.getElementById('tnmPrefixlengthTbl').style.display='none';
										document.getElementById('tnmStagelengthTbl').style.display='none';
										tnmSearch();
							})
            }		
		});
		
		function tnmSearch(){
			var patId=document.getElementById('patientId').value;
			var epiId=document.getElementById('episodeId').value;
			var diagnosisTable1 = $("#tnmCancerDetails").dataTable();
			diagnosisTable1.fnDestroy();
			var diagnosisTable	=	$("#tnmCancerDetails").dataTable( {
				"bServerSide": true,
				"sAjaxSource": "tnm.do?dispatch=searchCancerDetails&patientId="+patId+"&episodeId="+epiId,
				"bProcessing": true,
				"sPaginationType": "full_numbers",
				"bJQueryUI": true,
				"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
				"iDisplayLength": 5,
				"aoColumns": [	{  "sName": "patientId"},     
								{  "sName": "EncounterId"},
								{  "sName": "cancerType" },
								{ "sName": "Remarks" },
								{ "sName": "PrefixDescription"},
								{ "sName": "T"},
								{ "sName": "N"},
								{ "sName": "M"},
								{ "sName": "StageCancer"},
								{ "sName": "RecordedBy"},
								{ "sName": "recorder_date"}
							 ]
			 });
		}
		function updatePatientName(name,fieldName,charLength) {
	        const patNameLabel = document.getElementById(fieldName);
	        if (name.length > charLength) {
	            patNameLabel.textContent = name.substring(0, charLength) + '...';
	            patNameLabel.setAttribute('title', name);
	        } else {
	            patNameLabel.textContent = name;
	            patNameLabel.setAttribute('title', name);
	        }
	    }
		$(document).ready(function ($) {
			$('#popcontent').load('userManual/neura_update.htm');
			
		    $('[data-popup-target]').click(function () {
		        $('html').addClass('overlay');
		        var activePopup = $(this).attr('data-popup-target');
		        $(activePopup).addClass('visible'); 

		    });

		    $(document).keyup(function (e) {
		        if (e.keyCode == 27 && $('html').hasClass('overlay')) {
		            clearPopup();
		        }
		    });

		    $('.popup-exit').click(function () {
		        clearPopup();

		    });

		    $('.popup-overlay').click(function () {
		        clearPopup();
		    });

		    function clearPopup() {
		        $('.popup.visible').addClass('transitioning').removeClass('visible');
		        $('html').removeClass('overlay');

		        setTimeout(function () {
		            $('.popup').removeClass('transitioning');
					
		        }, 200);
		    }
		}); 
		</script>
	</head>
	<body>
	<button id="popup_window" data-popup-target="#example-popup" style="display: none;">Show POPUP</button>
		<div id="example-popup" class="popup" style="display: none;">
			<div class="popup-body"><span class="popup-exit"></span>
				<div class="popup-content">
					<h2 class="popup-title">Updates Available</h2>
					<div id="popcontent" align="center" style="width: 100%;height:250px;overflow: auto;"> 
					</div>
				</div>
			</div>
		</div>
		<div class="popup-overlay"></div>
		<div id="content">            
			<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>TNM</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="tnm.do"  method="post">
				<%	if(epForm!=null && epForm.getEpisodeType()!=null){
						if(epForm.getEpisodeType().equalsIgnoreCase("opd") || epForm.getEpisodeType().equalsIgnoreCase("hlck") || epForm.getEpisodeType().equalsIgnoreCase("proc")){%>
							<table width="100%">
								<tr>
									<td>
										<div id="patientBanner" class="patientBanner">
											<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
												<tr>
													<td width="10%" align="left">Patient Name</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="10%" align="left">Patient ID</td>
													<td width="20%" align="left">:&nbsp;&nbsp;<a href="#" onclick="printPatientDetails()"><strong><label id="patId" value=""></label></strong></a></td>
													<td width="10%" align="left">Encounter ID</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td rowspan="3" align="left"><input type="button" name="extraNotes" id="extraNotes" tile="Patient Notes"/></div>
													<td width="20%" rowspan="3" align="right"><div id="photoCard" align="center"><img id="photoCard" width="60" height="60">
	</div></td>
												</tr>
												<tr>
													<td align="left">Age</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td align="left">Gender </td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td align="left">Blood Group</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr>
													<td align="left">Speciality</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
													<td align="left">Consulting Doctor</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td align="left">Visit Date</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr>
													<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
													<td><label id="admDate" value="" style="display:none" ></label><label id="admittingDoctor" value="" style="display:none"></td>
													<td><label id="dischargeDate" value="" style="display:none"></label></td>
													<td><label id="nursingStationView" value="" style="display:none"></label><label id="bedNameView" value="" style="display:none"></label></td>
													<td></td>
													<td></td>
													<td></td>
												</tr>
											</table>
										</div>
									</td>
								</tr>
							</table>
				<%			}else{%>
					<table width="100%">
						<tr>
							<td>
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="10%">Patient Name</td>
											<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
											<td width="10%">Patient ID</td>
											<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
											<td width="10%">Encounter ID</td>
											<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
											<td width="20%" rowspan="3" align="right"><div id="photoCard" align="center"><img id="photoCard" width="60" height="60">
	</div></td>
										</tr>
										<tr>
											<td>Age</td>
											<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
											<td>Gender </td>
											<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
											<td>Blood Group</td>
											<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
											<td></td>
										</tr>
										<tr>
											<td>Speciality</td>
											<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
											<td>Attending Doctor</td>
											<td>:&nbsp;&nbsp;<strong><label id="consdoctor" value=""></label></strong></td>
											<td>Admitting Doctor</td>
											<td>:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
											<td></td>
										</tr>
										<tr>
											<td>Date of Admission</td>
											<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
											<td>Nursing Station</td>
											<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong></td>
											<td>Bed</td>
											<td>:&nbsp;&nbsp;<strong><label id="bedNameView" value=""></label></strong></td>
											<td><input type="button" name="extraNotes" id="extraNotes"/></td>
										</tr>
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>			
					</table>
					<%			}
					}%>
					<table id="tnmCancerDetails" class="display" width="100%">
											<thead>
												<tr>
													<th>Patient Id</th>
													<th>Encounter Id</th>
													<th>Cancer Type</th>
													<th>Remarks</th>
													<th>Prefix Description</th>
													<th>T </th>
													<th>N </th>
													<th>M </th>
													<th>Staging</th>
													<th>Recorded By</th>
													<th>Recorded Date &Time</th>
												</tr>
											</thead>
											<tbody> </tbody>
					 </table>
				<table width="100%"  border="0">
						<tr>
						    <td width="32%" valign="top"> 
											<table>
												<tr>
													<td>
														<table width="100%" style="display:none" id="staging">
															<tr>
																<td align="left">
																	<input type="checkbox" id="stagingcheck" name="stagingcheck" onclick="getPrefix(this.value)"/>staging
																</td>
						
															</tr>
														</table>
														
													</td>
												</tr>
												<tr>
													<td width="50%">
														<div id="icdTableStyle"><table id="tnmLenTbl" width="100%"> <tr><input type="hidden" id="tnmLen" name="tnmLen"  value="0"/></tr></table></div>   
													</td>
												</tr>
											</table>
										</td>
							 <td width="52px" valign="top">
											<table border="0" cellspacing="0" cellpadding="0" style="border-spacing: 0 14em;">
												<tr>
													<td class="leftcurvebtn">&nbsp;</td>
													<td>
														<input type="button" value="&nbsp;&gt;&nbsp;" class="middlebtn" onclick="moveOptionsToTnm();"  />																					
													</td>
													<td class="rightcurvebtn"></td>
												</tr>																		
											</table>																					
							</td>
							<td align="left" valign="top">
							  <table>
							    <tr>
								   <td width="50%">
								      <table id="tnmlengthTbl" name="tnmlengthTbl" border="0" width="100%" ><input type="hidden" id="tnmlength" name="tnmlength" value="0"/></table>
								   </td>
							   </tr>
							   <tr>
							       <td>
								    <table id="tnmPrefixlengthTbl"  style="display:none"  name="tnmPrefixlengthTbl" border="1" width="100%" ><caption>Prefix</caption><input type="hidden" id="tnmPrefixlength" name="tnmPrefixlength" value="0"/></table>				
								   </td>
							   </tr>
							   <tr>
							        <td>
									<table id="stage_table" border='1' style="display:none""></table>
									<table id="tnmStagelengthTbl"  style="display:none"  name="tnmStagelengthTbl" border="1" width="100%" ><caption>T,N,M,Stage</caption><input type="hidden" id="tnmStagelength" name="tnmStagelength" value="0"/></table>				
								   </td>
							   </tr>	
							  </table>
								
						   </td>	
					  </tr>
					  <tr>
						<td align="right" colspan="3"> 
							<input type="button" name="tnmSave" id="tnmSave" value="Save" />  
						</td>
					 </tr>
						<input type="hidden" id="ioId" name="ioId" />
						<input type="hidden" id="dept" name="dept" />
						<input type="hidden" id="doctorId" name="doctorId" />
						<input type="hidden" id="deptId" name="deptId" />
						<input type="hidden" id="ward" name="ward"  readonly="readonly"/>
						<input type="hidden" id="bed" name="bed" />
						<input type="hidden" id="patientId" name="patientId"  />
						<input type="hidden"  id="episodeId" name="episodeId"  />
						 <input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						<input type="hidden" name="createdDate" id="createdDate"/>
						<input type="hidden" name="createdBy" id="createdBy"/>
						<input type="hidden" name="createdTime" id="createdTime"/>
						<input type="hidden" name="nursingID" id="nursingID"/>
						<input type="hidden" name="FromTime" id="FromTime"/>
						<input type="hidden" name="ToTime" id="ToTime"/>								
				</table>
                
			</form>
			</div>
		</div>
	</body>