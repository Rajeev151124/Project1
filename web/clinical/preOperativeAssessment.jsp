<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.OtPoaTbl" %>
<%@ page import="com.cgsl.neura.bean.PreAnesthesiaCheckupTbl" %>
<%@ page import="com.cgsl.neura.bean.PreOpCheckListTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientReviewOfSystemsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientGeneralExaminationTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.OtPoaTbl" scope="page" />
<jsp:useBean id="pacForm" class="com.cgsl.neura.bean.PreAnesthesiaCheckupTbl" scope="page" />
<jsp:useBean id="preOPCheckListForm" class="com.cgsl.neura.bean.PreOpCheckListTbl" scope="page" />
	<head>
		<title>..:: Neura - preOperativeAssessment ::..</title>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/descOTajax.js"></script>
		<script type="text/javascript" src="js/aw.js"></script>
		<link rel="stylesheet" type="text/css" href="css/aw.css">
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value					=	target;
			}
			
			// Patient SFS
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,DOB) {
				document.getElementById("patientId").value			=	id;
				document.getElementById("gender").value				=	gender;
				document.getElementById("dob").value				=	DOB;
				if(DOB != "") {
					findAgeFromDOB(DOB,'ageYear','','','dob');
				}
				document.getElementById("episodeId").value			=	episodeId;
			}
			
			// mallumpatti
			function getMallumPattiFromSFS(myValue,value) {
				document.getElementById('mallumpatti').value		=	myValue;
				document.getElementById('mallumpatti1').value		=	value;
				document.getElementById('mallumpatti1').focus();
			}
			
			// nyha Classication
			function getNyhaClassicationFromSFS(myValue,value) {
				document.getElementById('nyhaClassifation').value	=	myValue;
				document.getElementById('nyhaClassifation1').value	=	value;
				document.getElementById('nyhaClassifation1').focus();
			}			
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			
			function addROSRows() {
				var flag				=	"false";
				if(document.getElementById('ros').value == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'PreOperative Assessment', 
						message:  'Select Review Of Systems', 
						timeout:   2000 
					});
					flag 				= 	"true";
				}
				if (document.getElementById('rostablelength').value >= 1) {
					var a				=	document.getElementById('rostablelength').value;
					var b;
					for(b=1;b<=a;b++) {
						if( (document.getElementById('hross'+b).value) == (document.getElementById('ros').value) ) {
							jQuery.blockUI( { 
								theme:     true, 
								title:    'PreOperative Assessment', 
								message:  'Review Of Systems Already Added', 
								timeout:   2000 
							});
							flag		=	"true";
						}
					}
				}
				if (flag != "true") {
					var mlastRow		=	document.getElementById('tblROS').rows.length-1;
					var aRow1 			= 	document.getElementById('txtRow1'+mlastRow);
					var tbl 			= 	document.getElementById('tblROS');
					var lastRow 		= 	tbl.rows.length;
					var iteration 		= 	lastRow;
					var row 			= 	tbl.insertRow(lastRow);
					if(lastRow == 0) {
						$(row).addClass('hder');
					}
					var flag			=	"false";
					if(mlastRow == -1) {
						var cell0 		= 	row.insertCell(0);
						var textNode	= 	document.createTextNode('S.No.');
						cell0.appendChild(textNode);
						var cell2 		= 	row.insertCell(1);
						var textNode	= 	document.createTextNode('Review of System');
						cell2.appendChild(textNode);					  
						var cell3 		= 	row.insertCell(2);
						var textNode	= 	document.createTextNode('Examination');
						cell3.appendChild(textNode);					  
						var cell4 		= 	row.insertCell(3);
						var textNode	= 	document.createTextNode('Assessment');
						cell4.appendChild(textNode);					  
						var cell5 		= 	row.insertCell(4);
						var textNode	= 	document.createTextNode('Finding 1');
						cell5.appendChild(textNode);					  
						var cell6 		= 	row.insertCell(5);
						var textNode	= 	document.createTextNode('Finding 2');
						cell6.appendChild(textNode);					  
						var cell7 		= 	row.insertCell(6);
						var textNode	= 	document.createTextNode('Finding 3');
						cell7.appendChild(textNode);					  
						var cell8 		= 	row.insertCell(7);
						var textNode	= 	document.createTextNode('Finding 4');
						cell8.appendChild(textNode);
						var cell9 		= 	row.insertCell(8);
						var textNode	= 	document.createTextNode('Duration');
						cell9.appendChild(textNode);
						var cell10 		= 	row.insertCell(9);
						var textNode	= 	document.createTextNode('Description');
						cell10.appendChild(textNode);
						var iteration 	= 	1;
						var row 		= 	tbl.insertRow(1);
						mlastRow		=	0;
					}
					document.getElementById('rostablelength').value	=	iteration;		  
					if(mlastRow >= 0) {
						// if there's no header row in the table, then iteration = lastRow + 1 
						// create a new cell  --0 or Index
						var cell0 		= 	row.insertCell(0);
						var textNode 	= 	document.createTextNode(iteration);
						cell0.appendChild(textNode);
						// create a new cell --1
						var cell2 		= 	row.insertCell(1);
						var el2h 		= 	document.createElement('input');
						el2h.type 		= 	'hidden';
						el2h.name 		= 	'hross' + iteration;
						el2h.id 		= 	'hross' + iteration;
						el2h.value 		= 	document.getElementById('ros').value;
						var el2 		= 	document.createElement('input');
						el2.type 		= 	'text';
						el2.className	=	'input_field_small';
						el2.name 		= 	'ross' + iteration;
						el2.id 			= 	'ross' + iteration;
						el2.readonly	=	true;
						el2.disabled	=	true;
						getClinicalDescriptionFromId(document.getElementById('ros').value,'ross','ross',iteration);
						el2.onkeypress	=	function (){};
						cell2.appendChild(el2); 
						cell2.appendChild(el2h);
						// create a new cell  --2
						var cell3 		= 	row.insertCell(2);
						var el3 		= 	document.createElement('select') ;
						el3.name 		= 	'examination' + iteration;
						el3.id 			= 	'examination' + iteration;
						el3.className	=	'input_field_sdropdown';
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el3.options.add(objOption)
						getRos(document.getElementById('ros').value,'examination',iteration);
						el3.onchange 	= 	function() { getRos(document.getElementById('examination'+iteration).value,'assessment',iteration)  };
						cell3.appendChild(el3);
						// create a new cell   --3
						var cell4 		= 	row.insertCell(3);
						var el4 		= 	document.createElement('select');
						el4.name 		= 	'assessment' + iteration;
						el4.id 			= 	'assessment' + iteration;
						el4.className	=	'input_field_sdropdown';
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el4.options.add(objOption)
						el4.onchange 	= 	function() { getRos(document.getElementById('assessment'+iteration).value,'finding1',iteration)  };
						cell4.appendChild(el4);
						// create a new cell   --4
						var cell5 		= 	row.insertCell(4);
						var el5 		= 	document.createElement('select');
						el5.name 		= 	'finding1' + iteration;
						el5.id 			= 	'finding1' + iteration;
						el5.className	=	'input_field_sdropdown';
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el5.options.add(objOption)
						el5.onchange 	= 	function() { getRos(document.getElementById('finding1'+iteration).value,'finding2',iteration)  };
						cell5.appendChild(el5);
						// create a new cell   --5
						var cell6 		= 	row.insertCell(5);
						var el6 		= 	document.createElement('select') ;
						el6.name 		= 	'finding2' + iteration;
						el6.id 			= 	'finding2' + iteration;
						el6.className	=	'input_field_sdropdown';
						var objOption 	=	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el6.options.add(objOption)
						el6.onchange 	= 	function() { getRos(document.getElementById('finding2'+iteration).value,'finding3',iteration)  };
						cell6.appendChild(el6);
						// create a new cell   --6
						var cell7 		= 	row.insertCell(6);
						var el7 		= 	document.createElement('select');
						el7.name 		= 	'finding3' + iteration;
						el7.id 			= 	'finding3' + iteration;
						el7.className	=	'input_field_sdropdown';
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el7.options.add(objOption)
						el7.onchange 	= 	function() { getRos(document.getElementById('finding3'+iteration).value,'finding4',iteration)  };
						cell7.appendChild(el7);
						// create a new cell   --7
						var cell8	 	= 	row.insertCell(7);
						var el8 		= 	document.createElement('select') ;
						el8.name 		= 	'finding4' + iteration;
						el8.id 			= 	'finding4' + iteration;
						el8.className	=	'input_field_sdropdown';
						var objOption 	= 	document.createElement('option') ;  
						objOption.text	=	"Select"; 
						objOption.value	=	"";
						el8.options.add(objOption)			  
						cell8.appendChild(el8);
						// create a new cell   --8
						var cell9 		= 	row.insertCell(8);
						var el9 		= 	document.createElement('textarea');
						el9.name 		= 	'duration' + iteration;
						el9.id 			= 	'duration' + iteration;
						el9.className	=	'input_textarea validate[custom[onlyLettersNumbersSpace],maxSize[25]]';
						el9.cols 		= 	8;
						el9.style.overflow	=	"auto";
						cell9.appendChild(el9);					  
						// create a new cell   --9
						var cell10 		= 	row.insertCell(9);
						var el10 		= 	document.createElement('textarea');
						el10.name 		=	'description' + iteration;
						el10.id 		= 	'description' + iteration;
						el10.className	=	'input_textarea';
						el10.cols 		= 	8;
						el10.style.overflow	=	"auto";			  
						cell10.appendChild(el10); 		  			  
					}
				}
			}
			
			function deleteROSRows() {
			<%	int rosSize1			=	0;
				ArrayList roList1		=	new ArrayList();
				if(request.getAttribute("roList") != null) {
					roList1				=	(ArrayList)request.getAttribute("roList");
					rosSize1			=	roList1.size(); %>
					var mlastRow		=	'<%=rosSize1+1%>';
					var tbl 			= 	document.getElementById('tblROS');
					while(document.getElementById("rostablelength").value >= mlastRow) {
						tbl.deleteRow(<%=rosSize1+1%>);
						document.getElementById("rostablelength").value = document.getElementById("rostablelength").value - 1;
					}
			<%	}	%>
			}
			
			function deleteGERows() {
			<%	int geSize1				=	0;
				ArrayList geList1		=	new ArrayList();
				if(request.getAttribute("geList") != null) {
					geList1				=	(ArrayList)request.getAttribute("geList");
					geSize1				=	geList1.size(); %>
					var mlastRow		=	'<%=geSize1+1%>';
					var tbl 			= 	document.getElementById('tblGeneral');
					while(document.getElementById("generaltablelength").value >= mlastRow) {
						tbl.deleteRow(<%=geSize1+1%>);
						document.getElementById("generaltablelength").value = document.getElementById("generaltablelength").value - 1;
					}
			<%	}	%>
			}
			
			function addGERows() {
				var flag				=	"false";
				if(document.getElementById('generalExam').value == "") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'PreOperative Assesment', 
						message:  'Select General Examination', 
						timeout:   2000 
					});
					flag 				= 	"true";
				}
				if (document.getElementById('generaltablelength').value >= 1) {
					var a				=	document.getElementById('generaltablelength').value;
					var b;
					for(b=1;b<=a;b++) {
						if( (document.getElementById('hgeneralExams'+b).value) == (document.getElementById('generalExam').value) ) {
							jQuery.blockUI( { 
								theme:     true, 
								title:    'PreOperative Assesment', 
								message:  'General Examination Already Added', 
								timeout:   2000 
							});
							flag		=	"true";
						}
					}
				}
				if (flag != "true") {
					var mlastRow1		=	document.getElementById('tblGeneral').rows.length-1;
					var aRow1 			= 	document.getElementById('txtRow1'+mlastRow1);
					var tbl 			= 	document.getElementById('tblGeneral');
					lastRow1 			= 	tbl.rows.length;
					var iteration 		= 	lastRow1;
					var row 			= 	tbl.insertRow(lastRow1);
					var cheif			= 	document.getElementById('generalExam').value;
					var flag			=	"false";
					if(lastRow1 == 0) {
						$(row).addClass('hder');
					}
					if(mlastRow1 == -1) {
						var cell0 		= 	row.insertCell(0);
						var textNode 	= 	document.createTextNode('S.No.');
						cell0.appendChild(textNode);
						var cell2 		= 	row.insertCell(1);
						var textNode 	= 	document.createTextNode('General Examination');
						cell2.appendChild(textNode);
						var cell3 		= 	row.insertCell(2);
						var textNode 	= 	document.createTextNode('Built');
						cell3.appendChild(textNode);
						var cell4 		= 	row.insertCell(3);
						var textNode	= 	document.createTextNode('Edema');
						cell4.appendChild(textNode);
						var cell5 		= 	row.insertCell(4);
						var textNode 	= 	document.createTextNode('Decubitus/Thyromegaly');
						cell5.appendChild(textNode);
						var cell6 		= 	row.insertCell(5);
						var textNode 	= 	document.createTextNode('Description');
						cell6.appendChild(textNode);
						var cell7 		= 	row.insertCell(6);
						var textNode 	= 	document.createTextNode('Height [ fts-inches-cms ]');
						cell7.appendChild(textNode);
						var cell8 		= 	row.insertCell(7);
						var textNode 	= 	document.createTextNode('Weight [ kg(s)./ pnd(s).]');
						cell8.appendChild(textNode);
						var cell9 		= 	row.insertCell(8);
						var textNode 	= 	document.createTextNode('BMR');
						cell9.appendChild(textNode);			 
						var cell10 		= 	row.insertCell(9);
						var textNode 	= 	document.createTextNode('Head Circumference [ Cm ]');
						cell10.appendChild(textNode);				   
						var cell11 		= 	row.insertCell(10);
						var textNode 	= 	document.createTextNode('Others');
						cell11.appendChild(textNode);				   
						var iteration 	= 	1;
						var row 		= 	tbl.insertRow(1);
						mlastRow1		=	0;
					}
					document.getElementById('generaltablelength').value		=	iteration;		  
					if(mlastRow1 >= 0) {
						// if there's no header row in the table, then iteration = lastRow + 1 
						// create a new cell  --0 or Index
						var cell0 		= 	row.insertCell(0);
						var textNode 	= 	document.createTextNode(iteration);
						cell0.appendChild(textNode); 
						// create a new cell --1
						var genExa 		= 	document.getElementById('generalExam').value;	
						var cell2 		= 	row.insertCell(1);
						var el2h 		= 	document.createElement('input');
						el2h.type 		= 	'hidden';
						el2h.name 		= 	'hgeneralExams' + iteration;
						el2h.id 		= 	'hgeneralExams' + iteration;
						el2h.value 		= 	document.getElementById('generalExam').value;
						var el2 		= 	document.createElement('input');
						el2.type 		= 	'text';
						el2.className	=	'input_field_small ';
						el2.name 		= 	'generalExams' + iteration;
						el2.id 			= 	'generalExams' + iteration;
						el2.readonly	=	true;
						el2.disabled	=	true;
						getClinicalDescriptionFromId(document.getElementById('generalExam').value,'generalExams','generalExams',iteration);
						cell2.appendChild(el2); 
						cell2.appendChild(el2h); 	
						// create a new cell   --2
					    var cell4 		= 	row.insertCell(2);
						var el4 		= 	document.createElement('select');
						el4.name 		= 	'built' + iteration;
						el4.id 			= 	'built' + iteration;
						el4.className	=	'input_field_sdropdown';
						var objOption0 	= 	document.createElement('option') ;  
						objOption0.text	=	""; 
						objOption0.value=	"";
						el4.options.add(objOption0)  			  
						var objOption1 	= 	document.createElement('option') ;  
						objOption1.text	=	"Normal"; 
						objOption1.value=	"Normal";
						el4.options.add(objOption1)  			  
						var objOption2 	= 	document.createElement('option') ;  
						objOption2.text	=	"Short"; 
						objOption2.value=	"Short";
						el4.options.add(objOption2) 
						var objOption3 	= 	document.createElement('option') ;  
						objOption3.text	=	"Tall Stature"; 
						objOption3.value=	"Tall Stature";
						el4.options.add(objOption3) 
						if(genExa == "1002" || genExa == "1003" || genExa == "1004" || genExa == "1005" || genExa == "1006" || genExa == "1007" || genExa == "1008" || genExa == "1011" || genExa == "1012" || genExa == "1014") {
							el4.readonly = true;
							el4.disabled = true;
						}				  		
						cell4.appendChild(el4); 
						// create a new cell   --3
						var cell5 		= 	row.insertCell(3);
						var el5 		= 	document.createElement('select');
						el5.name 		= 	'edema' + iteration;
						el5.id 			= 	'edema' + iteration;
						el5.className	=	'input_field_sdropdown';
						var objOption0 	= 	document.createElement('option') ;  
						objOption0.text	=	""; 
						objOption0.value=	"";
						el5.options.add(objOption0)  			  
						var objOption1 	= 	document.createElement('option') ;  
						objOption1.text	=	"Pedal"; 
						objOption1.value=	"Pedal";
						el5.options.add(objOption1)
						var objOption2 	= 	document.createElement('option') ;  
						objOption2.text	=	"Generalized"; 
						objOption2.value=	"Generalized";			  
						el5.options.add(objOption2)  		
						var objOption3	= 	document.createElement('option') ;  
						objOption3.text	=	"Localized"; 
						objOption3.value=	"Localized";
						el5.options.add(objOption3)  		
						if(genExa == "1001" || genExa == "1002" || genExa == "1003" || genExa == "1004" || genExa == "1006" || genExa == "1007" || genExa == "1008" || genExa == "1011" || genExa == "1012" || genExa == "1014") {
							el5.readonly = true;
							el5.disabled = true;
						}				  
						cell5.appendChild(el5);
		 				// create a new cell   --4
						var cell6 		= 	row.insertCell(4);
						var el6 		= 	document.createElement('select') ;
						el6.name 		= 	'decuThyr' + iteration;
						el6.id 			= 	'decuThyr' + iteration;
						el6.className	=	'input_field_sdropdown';
						var objOption0 	= 	document.createElement('option') ;  
						objOption0.text	=	""; 
						objOption0.value=	"";
						el6.options.add(objOption0)  			  
						var objOption1 	= 	document.createElement('option') ;  
						objOption1.text	=	"Yes"; 
						objOption1.value=	"Yes";
						el6.options.add(objOption1)
						var objOption2 	= 	document.createElement('option') ;  
						objOption2.text	=	"No"; 
						objOption2.value=	"No";			  
						el6.options.add(objOption2)  			  
						if(genExa == "1001" || genExa == "1002" || genExa == "1004" || genExa == "1005" || genExa == "1006" || genExa == "1007" || genExa == "1008" || genExa == "1011" || genExa == "1012" || genExa == "1014") {
							el6.readonly = true;
							el6.disabled = true;
						}					  
						cell6.appendChild(el6); 
					 	// create a new cell   --5
						var cell7 		= 	row.insertCell(5);
						var el7 		= 	document.createElement('select');
						el7.name 		= 	'description' + iteration;
						el7.id 			= 	'description' + iteration;
						el7.className	=	'input_field_sdropdown';
						if(genExa == '1002' || genExa == '1006') {
							var objOption0 	= 	document.createElement('option') ;  
							objOption0.text	=	""; 
							objOption0.value=	"";
							el7.options.add(objOption0)  			  
							var objOption1 	= 	document.createElement('option') ;  
							objOption1.text	=	"Present"; 
							objOption1.value=	"Present";
							el7.options.add(objOption1)
							var objOption2 	= 	document.createElement('option') ;  
							objOption2.text	=	"Not Present"; 
							objOption2.value=	"Not Present";			  
							el7.options.add(objOption2)  			  
						}
						if(genExa == '1004') {
							var objOption0 	= 	document.createElement('option') ;  
							objOption0.text	=	""; 
							objOption0.value=	"";
							el7.options.add(objOption0)  			  
							var objOption1 	= 	document.createElement('option') ;  
							objOption1.text	=	"Central"; 
							objOption1.value=	"Central";
							el7.options.add(objOption1)
							var objOption2 	= 	document.createElement('option') ;  
							objOption2.text	=	"Peripheral"; 
							objOption2.value=	"Peripheral";			  
							el7.options.add(objOption2)  			  
							var objOption3 	= 	document.createElement('option') ;  
							objOption3.text	=	"Mixed"; 
							objOption3.value=	"Mixed";			  
							el7.options.add(objOption3) 
						}		
						if(genExa == '1007') {
							var objOption0 	= 	document.createElement('option') ;  
							objOption0.text	=	""; 
							objOption0.value=	"";
							el7.options.add(objOption0)  			  
							var objOption1 	= 	document.createElement('option') ;  
							objOption1.text	=	"Supraclavicular fossa"; 
							objOption1.value=	"Supraclavicular fossa";
							el7.options.add(objOption1)
							var objOption2 	= 	document.createElement('option') ;  
							objOption2.text	=	"Axillary glands"; 
							objOption2.value=	"Axillary glands";			  
							el7.options.add(objOption2)  			  
							var objOption3 	= 	document.createElement('option') ;  
							objOption3.text	=	"Supratraochlear lymph nodes"; 
							objOption3.value=	"Supratraochlear lymph nodes";			  
							el7.options.add(objOption3)
							var objOption4 	= 	document.createElement('option') ;  
							objOption4.text	=	"Inquinal nodes"; 
							objOption4.value=	"Inquinal nodes";			  
							el7.options.add(objOption4)
							var objOption5 	= 	document.createElement('option') ;  
							objOption5.text	=	"Scalene nodes"; 
							objOption5.value=	"Scalene nodes";			  
							el7.options.add(objOption5)				  				   
						}				  	  
						if(genExa == '1008') {
							var objOption0 	= 	document.createElement('option') ;  
							objOption0.text	=	""; 
							objOption0.value=	"";
							el7.options.add(objOption0)  			  
							var objOption1 	= 	document.createElement('option') ;  
							objOption1.text	=	"Grade I"; 
							objOption1.value=	"Grade I";
							el7.options.add(objOption1)
							var objOption2 	= 	document.createElement('option') ;  
							objOption2.text	=	"Grade II"; 
							objOption2.value=	"Grade II";			  
							el7.options.add(objOption2)  			  
							var objOption3 	= 	document.createElement('option') ;  
							objOption3.text	=	"Grade III"; 
							objOption3.value=	"Grade III";			  
							el7.options.add(objOption3)
							var objOption4 	= 	document.createElement('option') ;  
							objOption4.text	=	"Grade IV"; 
							objOption4.value=	"Grade IV";			  
							el7.options.add(objOption4)
						}	
						if(genExa == "1001" || genExa == "1003" || genExa == "1005" || genExa == "1011" || genExa == "1012" || genExa == "1014") {
							el7.readonly = true;
							el7.disabled = true;
						}
						cell7.appendChild(el7);
						// create a new cell   --6
						var cell8 			= 	row.insertCell(6);
						var el8 			= 	document.createElement('input') ;
						el8.type 			= 	'text';
						el8.name 			= 	'heightFeet' + iteration;
						el8.id 				= 	'heightFeet' + iteration;
						el8.className		=	'input_field_color validate[custom[onlyNumbers],maxSize[1]]';
						el8.size 			= 	1;
						el8.onblur			=	function(){calculateCmsFromFeets('heightFeet'+iteration,'heightInches'+iteration,'height'+iteration)};			  
						var el81 			= 	document.createElement('input') ;
						el81.type 			= 	'text';
						el81.name 			= 	'heightInches' + iteration;
						el81.id 			= 	'heightInches' + iteration;
						el81.className		=	'input_field_color validate[custom[onlyNumbers],maxSize[2]]';
						el81.size 			= 	2;
						el81.onblur			=	function(){calculateCmsFromInches('heightFeet'+iteration,'heightInches'+iteration,'height'+iteration)};	
						var el82 			= 	document.createElement('input') ;
						el82.type 			= 	'text';
						el82.name 			= 	'height' + iteration;
						el82.id 			= 	'height' + iteration;
						el82.className		=	'input_field_color validate[custom[onlyNumbers],maxSize[3]]';
						el82.size 			= 	3;
						el82.onblur			=	function(){calculateFeetInchesFromCms(this.value,'heightFeet'+iteration,'heightInches'+iteration)};
						if(genExa == "1001" || genExa == "1002" || genExa == "1003" || genExa == "1004" || genExa == "1005" || genExa == "1007" || genExa == "1008" || genExa == "1012" || genExa == "1014") {
							el8.readonly 	= 	true;
							el8.disabled 	= 	true;
							el81.readonly 	= 	true;
							el81.disabled 	= 	true;				
							el82.readonly 	= 	true;
							el82.disabled 	= 	true;	
						}					  
						cell8.appendChild(el8);
					    cell8.appendChild(el81);
					    cell8.appendChild(el82);
						// create a new cell   --7
						var cell9 			= 	row.insertCell(7);
						var el9 			= 	document.createElement('input') ;
						el9.type 			= 	'text';
						el9.name 			= 	'weight' + iteration;
						el9.id 				= 	'weight' + iteration;
						el9.className		=	'input_field_color validate[custom[onlyNumbers],maxSize[3]]';
						el9.size 			= 	3;
						el9.onblur			=	function(){calculatePounds(this.value,'weightPounds'+iteration)};
						var el91 			= 	document.createElement('input') ;
						el91.type 			= 	'text';
						el91.name 			= 	'weightPounds' + iteration;
						el91.id 			= 	'weightPounds' + iteration;
						el91.className		=	'input_field_color validate[custom[onlyNumbers],maxSize[3]]';
						el91.size 			= 	3;			  
						el91.onblur			=	function(){calculateWeightinKgs(this.value,'weight'+iteration)};
						if(genExa == "1001" || genExa == "1002" || genExa == "1003" || genExa == "1004" || genExa == "1005" || genExa == "1007" || genExa == "1008" || genExa == "1011" || genExa == "1014") {
							el9.readonly 	= 	true;
							el9.disabled 	= 	true;
							el91.readonly 	= 	true;
							el91.disabled 	= 	true;
						}
						cell9.appendChild(el9); 
						cell9.appendChild(el91);
						// create a new cell   --8
						var cell10 			= 	row.insertCell(8);
						var el10 			= 	document.createElement('input') ;
						el10.type 			= 	'text';
						el10.name 			= 	'bmr' + iteration;
						el10.id 			= 	'bmr' + iteration;
						el10.className		=	'input_field_small';
						el10.size 			= 	11;
						el10.readonly 		= 	true;
						el10.disabled 		= 	true;
						cell10.appendChild(el10 ); 
						// create a new cell   --9
						var cell11 			= 	row.insertCell(9);
						var el11 			= 	document.createElement('input') ;
						el11.type 			= 	'text';
						el11.name 			= 	'headCircum' + iteration;
						el11.id 			= 	'headCircum' + iteration;
						el11.className		=	'input_field_small';
						el11.maxLength 		= 	4;
						el11.size 			= 	11;
						if(genExa == "1001" || genExa == "1002" || genExa == "1003" || genExa == "1004" || genExa == "1005" || genExa == "1007" || genExa == "1008" || genExa == "1011" || genExa == "1012") {
							el11.readonly 	= 	true;
							el11.disabled 	= 	true;
						}					  
						cell11.appendChild(el11 ); 	
						// create a new cell   --10
						var cell12		 	= 	row.insertCell(10);
						var el12 			= 	document.createElement('input') ;
						el12.type 			= 	'text';
						el12.name 			= 	'others' + iteration;
						el12.id 			= 	'others' + iteration;
						el12.className		=	'input_field_small';
						el12.size 			= 	11;
						if(genExa == "1001" || genExa == "1002" || genExa == "1003" || genExa == "1004" || genExa == "1005" || genExa == "1007" || genExa == "1008" || genExa == "1011" || genExa == "1012" || genExa == "1014") {
							el12.readonly 	= 	true;
							el12.disabled 	= 	true;
						}					  
						cell12.appendChild(el12 ); 				  		  
					}
				}
			}
			
			function calculateFeetInchesFromCms(centimeters,feet,inches) {
				var cms 		=	 centimeters;
				var value 		=	parseInt(cms/30.48);
				var num 		= 	Math.round(cms%30.48);
				num 			= 	Math.round(num/2.54);
				if(num == 12) {
					num 		= 	0;
					value 		= 	value + 1;
				}
				document.getElementById(feet).value 	=	value;
				document.getElementById(inches).value 	= 	num;
				var tlen 		= 	document.getElementById('tblGeneral').rows.length;
				var wt 			=	0;   
				var age 		= 	0;
				var DOB 		= 	document.getElementById('dob').value;
				if(DOB != null && DOB != "") {
					age 		= 	document.getElementById("ageYear").value;
				}
				var ii 			=	1;
				for(ii = 1; ii<tlen; ii++) {
					if(document.getElementById('weightPounds'+ii) != null) {
						if(document.getElementById('weightPounds'+ii).value != "") {
							wt 	= 	document.getElementById('weightPounds'+ii).value;
						}
					}
				}
				var gender 		= 	document.getElementById('gender').value;
				var bmr 		= 	0;
				if(gender == "Male" && cms != 0 && pounds != 0) {
					bmr 		= 	66 + (6.23 * pounds) + (12.7 * cms * 0.393) - (6.8 * age)
				} if(gender == "Female" && cms != 0 && pounds != 0) {
					bmr			= 	655 + (4.35 * pounds) + (4.7 * cms * 0.393) - (4.7 * age)
				}
				document.getElementById('bmr'+(ii-1)).value = 	bmr;
			}
			
			function calculateCmsFromFeets(feet,inch,centimeters) {
				var cms 		= 	document.getElementById(centimeters).value;
				var f 			= 	document.getElementById(feet).value;
				document.getElementById(centimeters).value 	=	0;
				document.getElementById(centimeters).value 	=	Math.round(((document.getElementById(inch).value)*2.54)+(f*30.48));
				cms 			= 	document.getElementById(centimeters).value;
				var tlen 		= 	document.getElementById('tblGeneral').rows.length;
				var wt 			= 	0;   
				var age 		= 	0;
				var DOB 		= 	document.getElementById('dob').value;
				if(DOB != null && DOB != "") {
					age 		= 	document.getElementById("ageYear").value;
				}
				var ii 			=	1;
				for(ii = 1; ii<tlen; ii++) {
					if(document.getElementById('weightPounds'+ii) != null) {
						if(document.getElementById('weightPounds'+ii).value != "") {
							wt 	= 	document.getElementById('weightPounds'+ii).value;
						}
					}
				}
				var gender 		= 	document.getElementById('gender').value;
				var bmr 		= 	0;
				if(gender == "Male" && cms != 0 && pounds != 0) {
					bmr 		= 	66 + (6.23 * pounds) + (12.7 * cms * 0.393) - (6.8 * age)
				} if(gender == "Female" && cms != 0 && pounds != 0) {
					bmr			= 	655 + (4.35 * pounds) + (4.7 * cms * 0.393) - (4.7 * age)
				}
				document.getElementById('bmr'+(ii-1)).value 		= 	bmr;
			}
			
			function calculateCmsFromInches(feet,inch,centimeters) {
				var inches 		= 	document.getElementById(inch).value;
				var cms 		= 	0;
				if(inches != "") {
					if(parseInt(inches) <= 11) {
						cms 	= 	document.getElementById(centimeters).value;
						document.getElementById(centimeters).value 	=	0;
						document.getElementById(centimeters).value 	=	Math.round(((document.getElementById(feet).value)*30.48)+(inches*2.54)); 
					} else {
						alert("please enter Inches lessthan or equals to 11");
						document.getElementById(inch).focus();
					}
				}
				cms 			= 	document.getElementById(centimeters).value;
				var tlen 		= 	document.getElementById('tblGeneral').rows.length;
				var wt 			= 	0;   
				var age 		= 	0;
				var DOB 		= 	document.getElementById('dob').value;
				if(DOB != null && DOB != "") {
					age 		= 	document.getElementById("ageYear").value;
				}
				var ii 			=	1;
				for(ii = 1; ii<tlen; ii++) {
					if(document.getElementById('weightPounds'+ii) != null) {
						if(document.getElementById('weightPounds'+ii).value != "") {
							wt 	= 	document.getElementById('weightPounds'+ii).value;
						}
					}
				}
				var gender 		= 	document.getElementById('gender').value;
				var bmr 		= 	0;
				if(gender == "Male" && cms != 0 && pounds != 0) {
					bmr 		= 	66 + (6.23 * pounds) + (12.7 * cms * 0.393) - (6.8 * age)
				} if(gender == "Female" && cms != 0 && pounds != 0) {
					bmr			= 	655 + (4.35 * pounds) + (4.7 * cms * 0.393) - (4.7 * age)
				}
				document.getElementById('bmr'+(ii-1)).value 	= 	bmr;
			}
			
			function calculatePounds(value,field) {
				var pounds 		= 	Math.round(value*2.2);
				document.getElementById(field).value			=	pounds;
				var tlen 		= 	document.getElementById('tblGeneral').rows.length;
				var cms 		= 	0;   
				var age 		= 	0;
				var DOB 		= 	document.getElementById('dob').value;
				if(DOB != null && DOB != "") {
					age 		= 	document.getElementById("ageYear").value;
				}
				var ii 			=	1;
				for(ii = 1; ii<tlen ; ii++) {
					if(document.getElementById('height'+ii) != null) {
						if(document.getElementById('height'+ii).value != "") {
							cms = 	document.getElementById('height'+ii).value;
						}
					}
				}
				var gender 		= 	document.getElementById('gender').value;
				var bmr 		= 	0;
				if(gender == "Male" && cms != 0 && pounds != 0) {
					bmr 		= 	66 + (6.23 * pounds) + (12.7 * cms * 0.393) - (6.8 * age)
				} if(gender == "Female" && cms != 0 && pounds != 0) {
					bmr			= 	655 + (4.35 * pounds) + (4.7 * cms * 0.393) - (4.7 * age)
				}
				document.getElementById('bmr'+(ii-1)).value 	= 	bmr;
			}
			
			function calculateWeightinKgs(value,field) {
				var kgs 		= 	Math.round(value/2.2);
				document.getElementById(field).value			=	kgs;
				var pounds 		=  	value;
				var tlen 		= 	document.getElementById('tblGeneral').rows.length;
				var cms 		= 	0;   
				var age 		= 	0;
				var DOB 		= 	document.getElementById('dob').value;
				if(DOB != null && DOB != "") {
					age 		= 	document.getElementById("ageYear").value;
				}
				var ii 			=	1;
				for(ii = 1; ii<tlen; ii++) {
					if(document.getElementById('height'+ii) != null) {
						if(document.getElementById('height'+ii).value != "") {
							cms = 	document.getElementById('height'+ii).value;
						}
					}
				}
				var gender 		= 	document.getElementById('gender').value;
				var bmr 		= 	0;
				if(gender == "Male" && cms != 0 && pounds != 0) {
					bmr 		= 	66 + (6.23 * pounds) + (12.7 * cms * 0.393) - (6.8 * age)
				} if(gender == "Female" && cms != 0 && pounds != 0) {
					bmr			= 	655 + (4.35 * pounds) + (4.7 * cms * 0.393) - (4.7 * age)
				}
				document.getElementById('bmr'+(ii-1)).value 	= 	bmr;
			}
			
			function displayPAComments(value) {
				if(value == "true") {
					document.getElementById("com1").style.display 		= 	"table-cell";
					document.getElementById("com2").style.display 		= 	"table-cell";
				} else {
					document.getElementById("com1").style.display 		= 	"none";
					document.getElementById("com2").style.display 		= 	"none";
				}
			}

			function removeSaveValidations() {
				$('#episodeId').removeClass('validate[required]');
				$('#procedure').removeClass('validate[required]');
				$('#procedureDate1').removeClass('validate[required]');
				$('#assignAnesthist').removeClass('validate[required]');
				$('#pacStatus').removeClass('validate[required]');
				$('#poaStatus').removeClass('validate[required]');
			}
			
			function addSaveValidations(val) {
				var formStatus = $('#saveForm').validationEngine('validate');
				if(formStatus) {
					$('#episodeId').addClass('validate[required]');
					$('#procedure').addClass('validate[required]');
					$('#procedureDate1').addClass('validate[required]');
					$('#assignAnesthist').addClass('validate[required]');
					$('#pacStatus').addClass('validate[required]');
					$('#poaStatus').addClass('validate[required]');
					if(document.getElementById("poaStatus").value == "Unfit") {
						$('<div></div>').appendTo('body')
						.html('<div><h6> Patient is Unfit Do you still want to proceed?</h6></div>')
						.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								No: function () {
									$(this).dialog("close");
								},
								Yes: function () {
									if(val == "Save") {
										document.saveForm.dispatch.value	=	'savePreOperativeAssessment';
									} else {
										document.saveForm.dispatch.value	=	'updatePreOperativeAssessment';
									}								
									$("#saveForm")[0].submit();
									$(this).dialog("close");
								}
							},
							close: function (event, ui) {
								$(this).remove();
							}
						});
					} else {
						if(val == "Save") {
							document.saveForm.dispatch.value	=	'savePreOperativeAssessment';
						} else {
							document.saveForm.dispatch.value	=	'updatePreOperativeAssessment';
						}
						$("#saveForm")[0].submit();
					}
				}	
			}

			function loadValues() {
			<%	if(request.getAttribute("pacBean") != null) {
					pacForm 			=	(PreAnesthesiaCheckupTbl) request.getAttribute("pacBean"); 	%>
					document.getElementById("pacId").value					=	'<%=pacForm.getPacId()%>';
					document.getElementById("episodeId").value				=	'<%=pacForm.getEpisodeDetailsTbl().getEpisodeId()%>';
					document.getElementById("procedureId").value			=	'<%=pacForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
					document.getElementById("procedure").value				=	'<%=pacForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()%>';
					document.getElementById("procedureDate").value			=	'<%=pacForm.getOperationDate()%>';
					document.getElementById("procedureDate1").value			=	'<%=util.convertDateFormat(pacForm.getOperationDate())%>';
					document.getElementById("anesthetistId").value			=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByAnesthetisticId().getEmployeeId()%>';
					document.getElementById("assignAnesthist").value		=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblByAnesthetisticId().getFirstName()%>';
					document.getElementById("surgeonId").value				=	'<%=pacForm.getOtShedulingTbl().getEmpDetailsTblBySurgeonId().getEmployeeId()%>';
			<%		if(pacForm.isIsPreviousAnesthesiaUsed()) {	%>
						document.getElementById("previousAnesthesiaUsed1").click();	
			<%		} else {	%>
						document.getElementById("previousAnesthesiaUsed2").click();	
			<%		} if(pacForm.isIsPreviousAnestheticComplication()) {	%>
						document.getElementById("previousAnestheticComplication1").click();	
			<%		} else {	%>
						document.getElementById("previousAnestheticComplication2").click();	
			<%		} if(pacForm.isIsThromboembolismRisk()) {	%>
						document.getElementById("thermboemRisk1").click();
			<%		} else {	%>
						document.getElementById("thermboemRisk2").click();	
			<%		} if(pacForm.getMasterPeriphralPulsesTbl() != null) { 	%>			
						$("select[name='peripheralPulses'] option[value='<%=pacForm.getMasterPeriphralPulsesTbl().getPeriphralPulsesId()%>']").attr("selected", true);
			<%		} if(pacForm.getMasterOralCavityTbl() != null) { 	%>			
						$("select[name='oralCavity'] option[value='<%=pacForm.getMasterOralCavityTbl().getOralCavityId()%>']").attr("selected", true);
			<%		} if(pacForm.getMasterNeckExamTbl() != null) { 	%>			
						$("select[name='neckExam'] option[value='<%=pacForm.getMasterNeckExamTbl().getNeckExamId()%>']").attr("selected", true);
			<%		} if(pacForm.getMasterAnesthesiaPlanTbl() != null) { 	%>			
						$("select[name='anesthesianPlan'] option[value='<%=pacForm.getMasterAnesthesiaPlanTbl().getAnesthesiaPlanId()%>']").attr("selected", true);
			<%		} if(pacForm.getMasterAsaClassificationTbl() != null) { 	%>			
						$("select[name='asaClassification'] option[value='<%=pacForm.getMasterAsaClassificationTbl().getAsaClassificationId()%>']").attr("selected", true);
			<%		} if(pacForm.getMasterMallumpattiClassessTbl() != null) { 	%>			
						document.getElementById("mallumpatti1").value		=	'<%=pacForm.getMasterMallumpattiClassessTbl().getMallumPattiClassessShortDesc()%>';
						document.getElementById("mallumpatti").value		=	'<%=pacForm.getMasterMallumpattiClassessTbl().getMallumpattiClassessId()%>';
			<%		} if(pacForm.getMasterNyhaClassificationTbl() != null) { 	%>			
						document.getElementById("nyhaClassifation1").value	=	'<%=pacForm.getMasterNyhaClassificationTbl().getNyhaClassificationShortDesc()%>';
						document.getElementById("nyhaClassifation").value	=	'<%=pacForm.getMasterNyhaClassificationTbl().getNyhaClassificationId()%>';
			<%		} if(pacForm.getPreviousAnestheticComplicationComments() != null) {	%>			
						document.getElementById("previousAnestheticComplicationComments").value	=	'<%=pacForm.getPreviousAnestheticComplicationComments()%>';
			<%		} if(pacForm.getAssessmentNotes() != null) { 	%>			
						document.getElementById("assessmentNotes").value	=	'<%=pacForm.getAssessmentNotes()%>';
			<%		} if(pacForm.getAssociatedNotes() != null) { 	%>			
						document.getElementById("associatedNotes").value	=	'<%=pacForm.getAssociatedNotes()%>';
			<%		} if(pacForm.getPreOpInstructions() != null) {	%>			
						document.getElementById("preOPInstructions").value	=	'<%=pacForm.getPreOpInstructions()%>';
			<%		} if(pacForm.getPacStatus() != null) {	%>			
						document.getElementById("pacStatus").value			=	'<%=pacForm.getPacStatus()%>';
			<%		}
				} if(request.getAttribute("formBean") != null && request.getAttribute("pacBean") == null) {
					form 					=	(OtPoaTbl) request.getAttribute("formBean"); %>
					document.getElementById("otId").value					=	'<%=form.getOtId()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
			<%		if(pacForm.isIsPreviousAnesthesiaUsed() || form.isIsPreviousAnesthesiaUsed()) {	%>
						document.getElementById("previousAnesthesiaUsed1").click();	
			<%		} else {	%>
						document.getElementById("previousAnesthesiaUsed2").click();	
			<%		} if(pacForm.isIsPreviousAnestheticComplication() || form.isIsPreviousAnestheticComplication()) {	%>
						document.getElementById("previousAnestheticComplication1").click();	
			<%		} else {	%>
						document.getElementById("previousAnestheticComplication2").click();	
			<%		} if(pacForm.isIsThromboembolismRisk() || form.isIsThromboembolismRisk()) {	%>
						document.getElementById("thermboemRisk1").click();
			<%		} else {	%>
						document.getElementById("thermboemRisk2").click();	
			<%		} if(form.getMasterPeriphralPulsesTbl() != null) { 	%>			
						$("select[name='peripheralPulses'] option[value='<%=form.getMasterPeriphralPulsesTbl().getPeriphralPulsesId()%>']").attr("selected", true);
			<%		} if(form.getMasterOralCavityTbl() != null) { 	%>			
						$("select[name='oralCavity'] option[value='<%=form.getMasterOralCavityTbl().getOralCavityId()%>']").attr("selected", true);
			<%		} if(form.getMasterNeckExamTbl() != null) { 	%>			
						$("select[name='neckExam'] option[value='<%=form.getMasterNeckExamTbl().getNeckExamId()%>']").attr("selected", true);
			<%		} if(form.getMasterAnesthesiaPlanTbl() != null) { 	%>			
						$("select[name='anesthesianPlan'] option[value='<%=form.getMasterAnesthesiaPlanTbl().getAnesthesiaPlanId()%>']").attr("selected", true);
			<%		} if(form.getMasterAsaClassificationTbl() != null) { 	%>			
						$("select[name='asaClassification'] option[value='<%=form.getMasterAsaClassificationTbl().getAsaClassificationId()%>']").attr("selected", true);
			<%		} if(form.getMasterMallumpattiClassessTbl() != null) { 	%>			
						document.getElementById("mallumpatti1").value		=	'<%=form.getMasterMallumpattiClassessTbl().getMallumPattiClassessShortDesc()%>';
						document.getElementById("mallumpatti").value		=	'<%=form.getMasterMallumpattiClassessTbl().getMallumpattiClassessId()%>';
			<%		} if(form.getMasterNyhaClassificationTbl() != null) { 	%>			
						document.getElementById("nyhaClassifation1").value	=	'<%=form.getMasterNyhaClassificationTbl().getNyhaClassificationShortDesc()%>';
						document.getElementById("nyhaClassifation").value	=	'<%=form.getMasterNyhaClassificationTbl().getNyhaClassificationId()%>';
			<%		} if(form.getPreviousAnestheticComplicationComments() != null) {	%>			
						document.getElementById("previousAnestheticComplicationComments").value	=	'<%=form.getPreviousAnestheticComplicationComments()%>';
			<%		} if(form.getAssessmentNotes() != null) { 	%>			
						document.getElementById("assessmentNotes").value	=	'<%=form.getAssessmentNotes()%>';
			<%		} if(form.getAssociatedNotes() != null) { 	%>			
						document.getElementById("associatedNotes").value	=	'<%=form.getAssociatedNotes()%>';
			<%		} if(form.getPreOpInstructions() != null) {	%>			
						document.getElementById("preOPInstructions").value	=	'<%=form.getPreOpInstructions()%>';
			<%		} if(form.getPacStatus() != null ) {	%>			
						document.getElementById("pacStatus").value			=	'<%=form.getPacStatus()%>';
			<%		} 	%>
					var obj1 	= 	document.getElementById("poaStatus")
					for(var j=0;j< obj1.options.length;j++) {
						if(obj1.options[j].text == '<%=form.getPoaStatus()%>') {
							obj1.options[j].selected 	= 	true;
						}
					}
			<%	} if(request.getAttribute("formBean") != null && request.getAttribute("pacBean") != null) {
					form 					=	(OtPoaTbl) request.getAttribute("formBean"); %>
					document.getElementById("otId").value					=	'<%=form.getOtId()%>';
					document.getElementById("patientId").value				=	'<%=form.getPatientDetailsTbl().getPatientId()%>';
			<%	}if(request.getAttribute("preOPCheckListBean") != null) {
					preOPCheckListForm 			=	(PreOpCheckListTbl) request.getAttribute("preOPCheckListBean"); %>
					document.getElementById("episodeId").value				=	'<%=preOPCheckListForm.getEpisodeDetailsTbl().getEpisodeId()%>';					
					document.getElementById("preOpId").value				=	'<%=preOPCheckListForm.getNursingPreOpTbl().getPreOpId()%>';
					document.getElementById("procedureId").value			=	'<%=preOPCheckListForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceId()%>';
					document.getElementById("procedure").value				=	'<%=preOPCheckListForm.getMasterMaterialServiceHeaderTbl().getMaterialServiceDesc()%>';
					document.getElementById("procedureDate").value			=	'<%=preOPCheckListForm.getOperationDate()%>';
					document.getElementById("procedureDate1").value			=	'<%=util.convertDateFormat(preOPCheckListForm.getOperationDate())%>';
					document.getElementById("anesthetistId").value			=	'<%=preOPCheckListForm.getEmpDetailsTblByAnesthetistId().getEmployeeId()%>';
					document.getElementById("assignAnesthist").value		=	'<%=preOPCheckListForm.getEmpDetailsTblByAnesthetistId().getFirstName()%>';
					document.getElementById("surgeonId").value				=	'<%=preOPCheckListForm.getEmpDetailsTblBySurgeonId().getEmployeeId()%>';
					document.getElementById("technicianId").value			=	'<%=preOPCheckListForm.getEmpDetailsTblByTechnicianId().getEmployeeId()%>';
					document.getElementById("nurseId").value				=	'<%=preOPCheckListForm.getEmpDetailsTblByNurseId().getEmployeeId()%>';
			<%	}
				ArrayList preOpDiagList		=	new ArrayList();
				if(request.getAttribute("preOpDiagList") != null) {
					preOpDiagList 			=	(ArrayList)request.getAttribute("preOpDiagList");
				}
				ArrayList pastSurgeryList	=	new ArrayList();
				if(request.getAttribute("pastSurgeryList") != null) {
					pastSurgeryList 		=	(ArrayList)request.getAttribute("pastSurgeryList");
				}	%>
				deleteROSRows();
				deleteGERows();
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'PreOperative Assessment',
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} 	%>	
				loadValues();
			});
			
			function viewHistory(){
				var value=document.getElementById('otId').value;
				window.open('changeHistory.jsp?name=Pre Operative Assessment ID&id='+value,'127','width=500,height=300')
			}
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Pre Operative Assessment</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="preOperativeAssessmentAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td width="23%" align="right">Patient Id <span class="mandatory">*</span></td>
							<td width="30%"><input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" readOnly />
								<a href="javascript:PopupCenter('patientOTSFS.jsp','111',835,650,'search');">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>
								<input type="submit" id="fetch" name="fetch" value="Fetch ..." onClick="removeSaveValidations();set('fetchOTPOADetails');"/>
							</td>
							<td width="19%" align="right">Episode Id <span class="mandatory">*</span></td>
							<td width="28%"><input type="text" class="input_field_medium validate[required]" id="episodeId" name="episodeId" readOnly />&nbsp;</td>
						</tr>
						<tr>
							<td align="right">Procedure <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_large validate[required]" id="procedure" name="procedure" readOnly /></td>
							<td align="right">Procedure Date <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="procedureDate1" name="procedureDate1" readOnly />&nbsp;</td>
						</tr>
						<tr>
							<td align="right">Assigned Anesthetist <span class="mandatory">*</span></td>
							<td colspan="3"><input type="text" class="input_field_medium validate[required]" id="assignAnesthist" name="assignAnesthist" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Pre OP Diagnosis</td>
							<td>
								<script id="xmlDataIsland" type="xml/data">
									<companies>
				<%			 			try {
											Iterator it						=	preOpDiagList.iterator();
											while(it.hasNext()) {
												OtPoaTbl pa	=	(OtPoaTbl)it.next();	%>
												<company>
													<ICDCode><%=pa.getIcdCodeShortDesc()%></ICDCode>
													<Description><%=pa.getIcdCodeDesc()%></Description>
												</company>
				<%							}	
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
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
									var columns = ["ICD Code","Description"];
									//	create ActiveWidgets Grid javascript object
									var obj = new AW.UI.Grid;
									//	assign unique id for the grid element
									obj.setId("myGrid");
									obj.setStyle("width","70%");
									obj.setColumnWidth([70,150]);
									obj.setSize(225,60);
									//	obj.setStyle("height","100%");
									//	set number of columns, rows
									obj.setColumnCount(2);
									obj.setRowCount(<%=preOpDiagList.size()%>);
									//	provide column labels
									obj.setHeaderText(columns);
									//	define data formats
									var str = new AW.Formats.String;
									var num = new AW.Formats.Number;
									//	set data formats
									obj.setCellFormat([str,str]);
									//	provide external model as a grid data source
									obj.setCellModel(table);
									//	write grid html to the page
									document.write(obj);
									obj.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)))};
								</script>
							</td>
							<td align="right">Past/Medical Surgical History</td>
							<td>
								<script id="xmlDataIsland1" type="xml/data">
									<companies1>
				<%			 			try {
											Iterator it						=	pastSurgeryList.iterator();
											while(it.hasNext()) {
												OtPoaTbl pa	=	(OtPoaTbl)it.next();	%>
												<company>
													<ICDCode><%=pa.getSurgeryId()%></ICDCode>
													<Description><%=pa.getSurgeryDesc()%></Description>
												</company>
				<%							}	
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
									</companies1>
								</script>
								<script type="text/javascript">
									//	create ActiveWidgets data model - XML-based table
									var table1 = new AW.XML.Table;
									//  get reference to the xml data island node
									var xmlNode1 = document.getElementById("xmlDataIsland1");
									// extract xml string
									var xmlString1 = xmlNode1.innerHTML;
									//	assign xml data
									table1.setXML(xmlString1);
									//	define column labels
									var columns1= ["Code","Description"];
									//	create ActiveWidgets Grid javascript object
									var obj1 = new AW.UI.Grid;
									//	assign unique id for the grid element
									obj1.setId("myGrid1");
									obj1.setStyle("width","70%");
									obj1.setSize(205,60);
									obj1.setColumnWidth([50,150]);
									//	set number of columns, rows
									obj1.setColumnCount(2);
									obj1.setRowCount(<%=pastSurgeryList.size()%>);
									//	provide column labels
									obj1.setHeaderText(columns1);
									//	define data formats
									var str1 = new AW.Formats.String;
									var num1 = new AW.Formats.Number;
									//	set data formats
									obj1.setCellFormat([str1,str1]);
									//	provide external model as a grid data source
									obj1.setCellModel(table1);
									//	write grid html to the page
									document.write(obj1);
									obj1.onCellClicked = function(event, col, row){setValue((this.getCellText(0, row)))};
								</script>
							</td>	
						</tr>
						<tr>
							<td align="right">Previous Anesthesia Used</td>
							<td colspan="3">
								<input type="radio" name="previousAnesthesiaUsed" id="previousAnesthesiaUsed1" value="true" > Yes
								<input type="radio" name="previousAnesthesiaUsed" id="previousAnesthesiaUsed2" value="false" checked="true" > No
							</td> 
						</tr>
						<tr>
							<td align="right">Periphral Pulses</td>
							<td>
								<select id="peripheralPulses" name="peripheralPulses" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		=  (Hashtable) application.getAttribute("periphralPulsesList");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>	
													<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right">Oral Cavity</td>
							<td>
								<select id="oralCavity" name="oralCavity" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		=  (Hashtable) application.getAttribute("oralCavityList");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>	
													<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">MallumPatti classess</td>
							<td><input type="text" id="mallumpatti1" name="mallumpatti1" class="input_field_medium" readOnly />
								<a href="javascript:PopupCenter('mallumpatti.jsp','112',425,130,'search'); ">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>
							</td>	
							<td align="right">Neck Exam</td>
							<td>
								<select id="neckExam" name="neckExam" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		=  (Hashtable) application.getAttribute("neckExamList");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>	
													<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Anesthesia plan</td>
							<td>
								<select id="anesthesianPlan" name="anesthesianPlan" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		=  (Hashtable) application.getAttribute("anesthesiaPlanList");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>	
													<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
							<td align="right">ASA Classification</td>
							<td>
								<select id="asaClassification" name="asaClassification" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		=  (Hashtable) application.getAttribute("aSAClassificationList");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>	
													<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">NYHA Classification</td>
							<td><input type="text" id="nyhaClassifation1" name="nyhaClassifation1" class="input_field_medium" readOnly />
								<a href="javascript:PopupCenter('nyhaClassifation.jsp','113',425,130,'search'); ">
									<img border="0" src="images/icon_sfs.gif" class="icon">
								</a>
							</td>
							<td align="right">Thormboembolism Risk </td>
							<td>
								<input type="radio" name="thermboemRisk" id="thermboemRisk1" value="true" > Yes
								<input type="radio" name="thermboemRisk" id="thermboemRisk2" value="false" checked="true"> No
							</td>
						</tr>
						<tr>
							<td align="right">Previous Anesthetic Complication</td>
							<td colspan="3">
								<input type="radio" name="previousAnestheticComplication" id="previousAnestheticComplication1" value="true" onClick="displayPAComments(this.value)"> Yes
								<input type="radio" name="previousAnestheticComplication" id="previousAnestheticComplication2" value="false" onClick="displayPAComments(this.value)" checked="true"> No
							</td> 
						</tr>
						<tr>
							<td align="right">Pre OP  Instructions</td>
							<td><textarea id="preOPInstructions" name="preOPInstructions" style="border: outset;overflow:auto;" class="input_field_color" cols="25" rows="3" ></textarea></td>
							<td align="right" id="com1" style="display:none;">Previous Anesthesia Complication Comments</td>
							<td id="com2" style="display:none;"><textarea id="previousAnestheticComplicationComments" name="previousAnestheticComplicationComments" style="border: outset;overflow:auto;" class="input_field_color" cols="22" rows="3" ></textarea></td>
						</tr>
						<tr>
							<td align="right">Assessment Notes</td>
							<td><textarea id="assessmentNotes" name="assessmentNotes" style="border: outset;overflow:auto;" class="input_field_color" cols="25" rows="3"></textarea></td>
							<td align="right">Associated Notes</td>
							<td><textarea id="associatedNotes" name="associatedNotes" style="border: outset;overflow:auto;" class="input_field_color" cols="22" rows="3"></textarea></td>
						</tr>
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Essentials</legend></fieldset></td>
						</tr>
						<tr>
							<td align="right">Review Of Systems</td>
							<td colspan="3">
								<select id="ros" name="ros" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getRosList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>	
													<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>&nbsp;&nbsp;&nbsp;<input type="button" name="add" value="Add" onclick="addROSRows(); "/></td>
						</tr>
						<tr>
							<td colspan="4">
								<div style="width:100%; height:150px; overflow:scroll; border:1px solid">    
									<table class="odd" id="tblROS" border="0" width="100%">
				<%						int j				=	1;
										int rosSize			=	0;
										ArrayList roList	=	new ArrayList();
										if(request.getAttribute("roList") != null) {
											roList			=	(ArrayList)request.getAttribute("roList");
											rosSize			=	roList.size();
										}
										if(roList.size() != 0) {	%>
											<tr class="hder">
												<th>S.No</th>
												<th>Review of System</th>
												<th>Examination</th>
												<th>Assessment</th>
												<th>Finding1</th>
												<th>Finding2</th>
												<th>Finding3</th>        
												<th>Finding4</th>
												<th>Duration</th>      
												<th>Description</th>
											</tr>
				<%  						Iterator roIt 				= 	roList.iterator();
											while(roIt.hasNext()) {
												PatientReviewOfSystemsTbl ros 	= 	(PatientReviewOfSystemsTbl)roIt.next();
												String ros1 			= 	util.getRosDescFromId(ros.getMasterReviewSystemsTbl().getReviewSystemsId());
												String exam				=	"";
												if(ros.getMasterRosExaminationTbl() != null) {
													exam 				= 	util.getRosExaminationDescFromId(ros.getMasterRosExaminationTbl().getExaminationId());
												}
												String assess 			= 	"";
												if(ros.getMasterAssessmentTbl() != null) {
													assess 				= 	util.getAssessmentDescFromId(ros.getMasterAssessmentTbl().getAssesssmentId());
												}
												String finding1			=	"";
												if(ros.getMasterFinding1Tbl() != null) {
													if(ros.getMasterFinding1Tbl().getFindingId1() != 0) {			
														finding1 		= 	util.getFinding1DescFromId( ros.getMasterFinding1Tbl().getFindingId1());
													}
												}
												String finding2			=	"";
												if(ros.getMasterFinding2Tbl() != null) {
													if(ros.getMasterFinding2Tbl().getFindingId2() != 0) {
														finding2 		= 	util.getFinding2DescFromId(ros.getMasterFinding2Tbl().getFindingId2());
												  }
												}
												String finding3			=	"";
												if(ros.getMasterFinding3Tbl() != null) {
													if(ros.getMasterFinding3Tbl().getFindingId3() != 0) {
														finding3 		= 	util.getFinding3DescFromId(ros.getMasterFinding3Tbl().getFindingId3());	
													}
												}
												String finding4			=	"";
												if(ros.getMasterFinding4Tbl() != null) {
													if(ros.getMasterFinding4Tbl().getFindingId4() != 0) {
														finding4 		= 	util.getFinding4DescFromId(ros.getMasterFinding4Tbl().getFindingId4());
													}	
												}
												String duration 		=	"";
												if(ros.getDuration() != null) {
													duration			=	ros.getDuration(); 
												}
												String desc				=	"";
												if(ros.getDescription() != null) {
													desc				=	ros.getDescription(); 
												}	 %>
												<tr>
													<td><%=j%></td>
													<td><%=ros1%></td>
													<td><%=exam%></td>
													<td><%=assess%></td>
													<td><%=finding1%></td>
													<td><%=finding2%></td>
													<td><%=finding3%></td>
													<td><%=finding4%></td>
													<td><%=duration%></td>	      	      
													<td><%=desc%></td>
												</tr>
												<input type="hidden" id="hross<%=j%>" name="hross<%=j%>" value="<%=ros.getMasterReviewSystemsTbl().getReviewSystemsId()%>">
				<%								if(ros.getMasterRosExaminationTbl() != null) {	%>
													<input type="hidden" id="examination<%=j%>" name="examination<%=j%>" value="<%=ros.getMasterRosExaminationTbl().getExaminationId()%>">
				<%								}  if(ros.getMasterAssessmentTbl() != null) {	%>								
													<input type="hidden" id="assessment<%=j%>" name="assessment<%=j%>" value="<%=ros.getMasterAssessmentTbl().getAssesssmentId()%>">
				<%								}  if(ros.getMasterFinding1Tbl() != null) {	%>									
													<input type="hidden" id="finding1<%=j%>" name="finding1<%=j%>" value="<%=ros.getMasterFinding1Tbl().getFindingId1()%>">
				<%								}  if(ros.getMasterFinding2Tbl() != null) {	%>									
													<input type="hidden" id="finding2<%=j%>" name="finding2<%=j%>" value="<%=ros.getMasterFinding2Tbl().getFindingId2()%>">
				<%								}  if(ros.getMasterFinding3Tbl() != null) {	%>									
													<input type="hidden" id="finding3<%=j%>" name="finding3<%=j%>" value="<%=ros.getMasterFinding3Tbl().getFindingId3()%>">
				<%								}  if(ros.getMasterFinding4Tbl() != null) {	%>									
													<input type="hidden" id="finding4<%=j%>" name="finding4<%=j%>" value="<%=ros.getMasterFinding4Tbl().getFindingId4()%>">
				<%								}  if(ros.getDuration() != null) {	%>									
													<input type="hidden" id="duration<%=j%>" name="duration<%=j%>" value="<%=ros.getDuration()%>">
				<%								}  if(ros.getDescription() != null) {	%>									
													<input type="hidden" id="description<%=j%>" name="description<%=j%>" value="<%=ros.getDescription()%>">
				<%								}	
												j++;
											}
										}	%>
										<input type="hidden" id="rostablelength" name="rostablelength" value="<%=rosSize%>"/>  
									</table>
								</div>
							</td>
						</tr>
						<tr>
							<td align="right">General Examination</td>
							<td colspan="3">
								<select id="generalExam" name="generalExam" class="input_field_mdropdown">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getGeneralExaminationList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>	
													<option value="<%=id%>"> <%=desc%></option>					 
				<%							}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>&nbsp;&nbsp;&nbsp;<input type="button" name="add" value="Add" onclick="addGERows(); "/></td>
						</tr>
						<tr>
							<td colspan="4">
								<div style="width:100%; height:150px; overflow:scroll; border:1px solid">    
									<table class="odd" id="tblGeneral" border="0" width="100%">
				<%						int k				=	1;
										int geSize			=	0;
										ArrayList geList	=	new ArrayList();
										if(request.getAttribute("geList") != null) {
											geList			=	(ArrayList)request.getAttribute("geList");
											geSize			=	geList.size();
										}
										if(geList.size() != 0) {	%>
											<tr class="hder">
												<th>S.No</th>
												<th>General Examination</th>
												<th>Built</th>
												<th>Edema</th>
												<th>Decubitus/Thyromegaly</th>
												<th>Description</th>
												<th>Height</th>        
												<th>Weight</th>
												<th>BMR</th>      
												<th>Head Circumference</th>
												<th>Others</th>                
											 </tr>
				<%  						Iterator geIt 				= 	geList.iterator();
											while(geIt.hasNext()) {
												PatientGeneralExaminationTbl ge 	= 	(PatientGeneralExaminationTbl)geIt.next();
												String genExam 			=	 util.getGeneralExamDescFromId(ge.getMasterGeneralExaminationTbl().getGeneralExaminationId()) ;
												String built			=	"";
												if(ge.getBuilt() != null) {
													built				=	ge.getBuilt(); 
												}
												String edema			=	"";
												if(ge.getEdema() != null) {
													edema				=	ge.getEdema(); 
												}
												String decubitus		=	"";
												if(ge.getDecubitusThyromegaly() != null) {
													decubitus			=	ge.getDecubitusThyromegaly(); 
												}
												String desc				=	"";
												if(ge.getDescription() != null) {
													desc				=	ge.getDescription(); 
												}
												Double height			=	0.0;
												if(ge.getHeight() != null) {
													height 				=	ge.getHeight();				
												}
												Double weight			=	0.0;
												if(ge.getWeight() != null) {
													weight 				=	ge.getWeight();				
												}
												String bmr				=	"0.0"; 
												if(ge.getBmr() != null) {
													bmr					=	ge.getBmr();
												}
												String  headCir			=	"";
												if(ge.getHeadCircumference() != null) {
													headCir				=	ge.getHeadCircumference();
												}
												String other			=	""; 
												if(ge.getOthers() != null) {
													other				=	ge.getOthers();
												}	 %>
												<tr>
													<td><%=k%></td>
													<td><%=genExam%></td>
													<td><%=built%></td>
													<td><%=edema%></td>
													<td><%=decubitus%></td>
													<td><%=desc%></td>
													<td><%=height%></td>
													<td><%=weight%></td>
													<td><%=bmr%></td>	      	      
													<td><%=headCir%></td>
													<td><%=other%></td>
												</tr>
												<input type="hidden" id="hgeneralExams<%=k%>" name="hgeneralExams<%=k%>" value="<%=ge.getMasterGeneralExaminationTbl().getGeneralExaminationId()%>">
				<%								if(ge.getBuilt() != null) {		%>
													<input type="hidden" id="built<%=k%>" name="built<%=k%>" value="<%=ge.getBuilt()%>">
				<%								} if(ge.getEdema() != null) {		%>								
													<input type="hidden" id="edema<%=k%>" name="edema<%=k%>" value="<%=ge.getEdema()%>">
				<%								} if(ge.getDecubitusThyromegaly() != null) {		%>																	
													<input type="hidden" id="decuThyr<%=k%>" name="decuThyr<%=k%>" value="<%=ge.getDecubitusThyromegaly()%>">
				<%								} if(ge.getDescription() != null) {		%>																
													<input type="hidden" id="description<%=k%>" name="description<%=k%>" value="<%=ge.getDescription()%>">
				<%								} if(ge.getHeight() != null) {		%>																
													<input type="hidden" id="height<%=k%>" name="height<%=k%>" value="<%=ge.getHeight()%>">
				<%								} if(ge.getWeight() != null) {		%>																
													<input type="hidden" id="weight<%=k%>" name="weight<%=k%>" value="<%=ge.getWeight()%>">
				<%								} if(ge.getBmr() != null) {		%>																
													<input type="hidden" id="bmr<%=k%>" name="bmr<%=k%>" value="<%=ge.getBmr()%>">
				<%								} if(ge.getHeadCircumference() != null) {		%>																
													<input type="hidden" id="headCircum<%=k%>" name="headCircum<%=k%>" value="<%=ge.getHeadCircumference()%>">
				<%								} if(ge.getOthers() != null) {		%>																
													<input type="hidden" id="others<%=k%>" name="others<%=k%>" value="<%=ge.getOthers()%>">
				<%								}
												k++;
											}
										}	%>
										<input type="hidden" id="generaltablelength" name="generaltablelength" value="<%=geSize%>" />  
									</table>
								</div>
							</td>
						</tr>
						<tr>
							<td align="right">PAC Status <span class="mandatory">*</span></td>
							<td><input type="text" id="pacStatus" name="pacStatus" class="input_field_small validate[required]" readOnly /></td>
							<td align="right">POA Status <span class="mandatory">*</span></td>
							<td>
								<select id="poaStatus" name="poaStatus" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
									<option value="Fit">Fit</option>
									<option value="Unfit">Unfit</option>
								</select>
							</td>
						</tr>
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" id="update" name="update" value="Update" onclick="addSaveValidations(this.value);" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();" >
										<input type="button" value="View History" onClick="viewHistory()" />
				<%					}
								} else {	%>
									<input type="button" id="save" name="save" value="Save" onclick="addSaveValidations(this.value);" />
									<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
				<% 				}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="otId" name="otId"/>
								<input type="hidden" id="procedureId" name="procedureId"/>
								<input type="hidden" id="procedureDate" name="procedureDate"/>
								<input type="hidden" id="anesthetistId" name="anesthetistId"/>
								<input type="hidden" id="surgeonId" name="surgeonId"/>
								<input type="hidden" id="nurseId" name="nurseId"/>
								<input type="hidden" id="technicianId" name="technicianId"/>
								<input type="hidden" id="mallumpatti" name="mallumpatti"/>
								<input type="hidden" id="nyhaClassifation" name="nyhaClassifation"/>
								<input type="hidden" id="pacId" name="pacId"/>
								<input type="hidden" id="preOpId" name="preOpId"/>
								<input type="hidden" id="gender" name="gender"/> 
								<input type="hidden" id="dob" name="dob"/>
								<input type="hidden" id="ageYear" name="ageYear" value=""/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>