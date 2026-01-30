<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.DietPlanTbl"%>
<%@page import="com.cgsl.neura.bean.DietServicePlanMaterialTbl"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<%@page import="java.util.Iterator"%>
<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.bean.PatientGeneralExaminationTbl"%>
<% Utility util = Utility.getInstance(); %>
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
%>
<jsp:useBean id="dietFormBean" class="com.cgsl.neura.bean.DietPlanTbl" scope="page" />
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/validations.js"></script>    
		<script>
		
			$(function() {
			  $('#fromDate1').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
			   });
			   $('#toDate1').datepicker({ 
					minDate:0,
					dateFormat: 'dd/mm/yy',
					constrainInput: true
			   });
			});
		
			function set(target){
				document.insertForm.dispatch.value=target;
			}
		  
			function viewHistory(){
				var value=document.getElementById('dietPlanID').value;
				window.open('changeHistory.jsp?name=Diet Plan ID&id='+value,'127','width=500,height=300')
			} 
		  
			function GetValueFromChild(id,firstName,alias,gender,bloodGroup,DOB,age,mobile,city,country,state,pinCode) {
				document.getElementById("patientID").value	=	id;
			}

			var nextSelect=0;
			var nextValue = 0;
			var rowValue=0;
			var selectValue = 0;
			function addRowToAmSnacks(tablename,fooditem,quantity,calories,foodValue,qtyValue,calValue)		{
				var mlastRow=document.getElementById(tablename).rows.length-1;
				var aRow1 = document.getElementById((fooditem)+mlastRow);
				var aRow2 = document.getElementById((quantity)+mlastRow);
				var aRow3 = document.getElementById((calories)+mlastRow);
		   		var tbl = document.getElementById(tablename);
				var lastRow = tbl.rows.length;
		 		// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
		 		// create a new cell --1
				var cell1 = row.insertCell(1);
				var el1=document.createElement('select');
				el1.name = fooditem + iteration;
				el1.id = fooditem + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el1.options.add(objOption) 
				if(tablename == "tab1") {
					document.getElementById("amSnacksCount").value = lastRow;
			<% 		try { 
						Hashtable ht= null; 
						ht =  util.getAMSnacksDetails(); 
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						Integer id=0; String desc="";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc = ht.get(id).toString();    %>
							var objOption1 = document.createElement('option') ;
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							el1.options.add(objOption1) 		
							if(foodValue==<%=id%>){
								objOption1.selected = true;
							}
			<%			}
					}catch(Exception ex){ex.printStackTrace();} %>
				} else  if(tablename=="tab2"){
					document.getElementById("breakFastCount").value = lastRow;
			<% 		try { 
						Hashtable ht= null;   
						ht =   util.getBreakFastDetails();   
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						Integer id=0; String desc="";
						for(int i=0;i<listOfIds.size();i++){
							id =  Integer.parseInt(listOfIds.get(i).toString());
							desc = ht.get(id).toString();     %>
							var objOption1 = document.createElement('option') ;
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							el1.options.add(objOption1) 
							if(foodValue==<%=id%>){
								objOption1.selected = true;
							}
			<%	     	}
					}catch(Exception ex){ex.printStackTrace();} %>
				} else  if(tablename=="tab3"){
					document.getElementById("afterNoonCount").value = lastRow;
			<% 		try {
						Hashtable ht= null;
						ht = util.getAfterNoonSnacksDetails();  
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						Integer id=0; String desc="";
						for(int i=0;i<listOfIds.size();i++){
							id =  Integer.parseInt(listOfIds.get(i).toString());
							desc = ht.get(id).toString();  %>
							var objOption1 = document.createElement('option') ;
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							el1.options.add(objOption1) 		
							if(foodValue==<%=id%>){
								objOption1.selected = true;
							}
			<%	     	}
					}catch(Exception ex){ex.printStackTrace();} %>
				} else if(tablename=="tab4"){
					document.getElementById("lunchCount").value = lastRow;
			<% 		try {
						Hashtable ht= null;  
						ht = util.getLunchFoodDetails(); 
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						Integer id=0; String desc="";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc = ht.get(id).toString();   %>
							var objOption1 = document.createElement('option') ;
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							el1.options.add(objOption1) 		
							if(foodValue==<%=id%>){
								objOption1.selected = true;
							}
			<%	     	}
					}catch(Exception ex){ex.printStackTrace();} %>
				} else if(tablename=="tab5"){
					document.getElementById("eveningCount").value = lastRow;
			<% 		try {
						Hashtable ht= null;  
						ht =  util.getEveningSnacksDetails();  
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						Integer id=0; String desc="";
						for(int i=0;i<listOfIds.size();i++){
							id =   Integer.parseInt(listOfIds.get(i).toString());
							desc = ht.get(id).toString(); %>
							var objOption1 = document.createElement('option') ;
					 		objOption1.value="<%=id%>";
							objOption1.text="<%=desc%>"; 
							el1.options.add(objOption1) 		
							if(foodValue==<%=id%>){
								objOption1.selected = true;
							}	
			<%	     	}
					}catch(Exception ex){ex.printStackTrace();} %>
				} else if(tablename=="tab6"){
					document.getElementById("dinnerCount").value = lastRow;
			<% 		try {
						Hashtable ht= null;    
						ht = util.getDinnerFoodDetails(); 
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						Integer id=0; String desc="";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc = ht.get(id).toString();  %>
							var objOption1 = document.createElement('option') ;
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							el1.options.add(objOption1) 		
							if(foodValue==<%=id%>){
								objOption1.selected = true;
							}
			<%	     	}
					}catch(Exception ex){ex.printStackTrace();} %>
				} else{
					document.getElementById("nightCount").value = lastRow;
			<% 		try { 
						Hashtable ht= null; 
						ht =  util.getNightSnacksDetails(); 
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						Integer id=0; String desc="";
						for(int i=0;i<listOfIds.size();i++){
							id =Integer.parseInt(listOfIds.get(i).toString());
							desc = ht.get(id).toString(); %>
							var objOption1 = document.createElement('option') ;
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							el1.options.add(objOption1) 		
							if(foodValue==<%=id%>){
								objOption1.selected = true;
							}
			<%			} 
					}catch(Exception ex){ex.printStackTrace();} %>
				}
				cell1.appendChild(el1);
				el1.onchange = function(){
					getCaloriesFromDietItem1(this.value,quantity+iteration, calories+iteration);
				} 
				el1.onblur = function(){
					calcTotalCalories();
				}
				// create a new cell --2
				var cell2 = row.insertCell(2);
				//var textNode = document.createTextNode(iteration);
				var el2=document.createElement('select');
				el2.name = quantity + iteration;
				el2.id = quantity + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="Select";
				el2.options.add(objOption) 
				for(var i=1;i<=6;i++){
					var objOption1 = document.createElement('option') ;  
					objOption1.text=i; 
					objOption1.value=i;
					if(nextSelect==1){
						objOption1.selected = true;
						nextSelect=0;
					}
					if(qtyValue==i){
						nextSelect=1;
					}
					el2.options.add(objOption1) 
				}
				cell2.appendChild(el2);
				el2.onchange = function(){
					calculateCaloriesFromQty(this.value,fooditem+iteration, calories+iteration,quantity + iteration);
				} 
				el2.onblur = function(){
					calcTotalCalories();
				}
				// create a new cell  --3
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
				el3.type = 'text';
				el3.name = calories + iteration;
				el3.id = calories + iteration;
				el3.size = 11;
				el3.maxlength = 5;
				el3.value = calValue;
				cell3.appendChild(el3); 
				el3.onchange=function(){
					calcTotalCalories();
				} 
				el3.onkeypress=function(){
					return validateIntegerFields(event);
				} 
			}

			function displaySuccessMessage(message,patientId){
				if(message=="SCR"){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Diet Plan', 
						message:  "Diet Plan ID "+patientId+" created successfully", 
						timeout:   2000 
					});
				} if(message=="SUR"){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Diet Plan', 
						message:  "Diet Plan ID "+patientId+" updated successfully", 
						timeout:   2000 
					});
				} if(message=="FCR"){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Diet Plan', 
						message:  'Fail Create the Record ', 
						timeout:   2000 
					});
				} if(message=="FUR"){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Diet Plan', 
						message:  "Fail to Update the Record for DietPlan Id :"+patientId, 
						timeout:   2000 
					});
				} if(message=="DCR"){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Diet Plan', 
						message:  "Already available the Record with DietPlan Id :"+patientId, 
						timeout:   2000 
					});
				} if(message=="DUR"){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Diet Plan', 
						message:  "Already available the Record with DietPlan Id :"+patientId, 
						timeout:   2000 
					});
				} 
			}

			function display(){
				var chk=document.insertForm.npo.checked;
				if(chk==true){
					document.getElementById("npoDisp").style.display="none";
					document.insertForm.breakFast.checked=false;
					document.insertForm.lunch.checked=false;
					document.insertForm.dinner.checked=false;
					document.insertForm.morning.checked=false;
					document.insertForm.afterNoon.checked=false;
					document.insertForm.evening.checked=false;
					document.insertForm.night.checked=false;
					display1();
					display2();
					display3();
					display4();
					display5();
					display6();
					display7();
				}else{
					document.getElementById("npoDisp").style.display="inline";
				}
			}

			function deleteRow(tableName , fieldName, buttonName){
				var tbl=document.getElementById(tableName);
				if(rowValue!=0){
					tbl.deleteRow(rowValue);
					rowValue =0;
					var count = parseInt(document.getElementById(fieldName).value);
					count =parseInt(count) - 1;
					document.getElementById(fieldName).value = count;
					document.getElementById(buttonName).disabled = true;
				}else {
					alert("please select a row");
				}
			}

			function defalt(){
				var bf=document.insertForm.breakFast.checked;
				var lunc=document.insertForm.lunch.checked;
				var dinn=document.insertForm.dinner.checked;
				var msnack=document.insertForm.morning.checked;
				var aftSnack=document.insertForm.afterNoon.checked;
				var evngSnack=document.insertForm.evening.checked;
				var nigSnack=document.insertForm.night.checked;
				if(bf==true || lunc==true || dinn==true || msnack==true || aftSnack==true ||evngSnack==true ||nigSnack==true){
					document.getElementById("display").style.display="table";
					document.getElementById("tab8").style.display="table";
				}else{
					document.getElementById("display").style.display="none";
					document.getElementById("tab8").style.display="none";
				}
			}

			//Performing display actions on MEALS and SNACKS
			function display1() {
				var bf=document.insertForm.breakFast.checked;
				if(bf==true){
					document.getElementById("tab2").style.display="table";
					document.getElementById("addBut2").style.display="table";
				}else{
					document.getElementById("tab2").style.display="none";
					deletePreviousRows('tab2','bkCalories','breakFastCount');
					document.getElementById("addBut2").style.display="none";
					calcTotalCalories();
				}
			}

			function display2(){
				var lunc=document.insertForm.lunch.checked;
				if(lunc==true){
					document.getElementById("tab4").style.display="table";
					document.getElementById("addBut4").style.display="table";
				}else{
					document.getElementById("tab4").style.display="none";
					document.getElementById("addBut4").style.display="none";
					deletePreviousRows('tab4','lunchCalories','lunchCount');
					calcTotalCalories();
				}
			}
			
			function display3()	{
				var dinn=document.insertForm.dinner.checked;
				if(dinn==true){
					document.getElementById("tab6").style.display="table";
					document.getElementById("addBut6").style.display="table";
				}else{
					document.getElementById("tab6").style.display="none";
					document.getElementById("addBut6").style.display="none";
					deletePreviousRows('tab6','dinnerCalories','dinnerCount');
					calcTotalCalories();
				}
			}
			
			function display4(){
				var mrngSnack=document.insertForm.morning.checked;
				if(mrngSnack==true)	{
					document.getElementById("tab1").style.display="table";
					document.getElementById("addBut1").style.display="table";
				}else{
					document.getElementById("tab1").style.display="none";
					document.getElementById("addBut1").style.display="none";
					deletePreviousRows('tab1','amCalories','amSnacksCount');
					calcTotalCalories();
				}
				 return true;
			}
			
			function display5()	{
				var aftSnack=document.insertForm.afterNoon.checked;
				if(aftSnack==true){
					document.getElementById("tab3").style.display="table";
					document.getElementById("addBut3").style.display="table";
				}else{
					document.getElementById("tab3").style.display="none";
					document.getElementById("addBut3").style.display="none";
					deletePreviousRows('tab3','anCalories','afterNoonCount');
					calcTotalCalories();
				}
			}
			
			function display6(){
				var evngSnack=document.insertForm.evening.checked;
				if(evngSnack==true){
					document.getElementById("tab5").style.display="table";
					document.getElementById("addBut5").style.display="table";
				}else{
					document.getElementById("tab5").style.display="none";
					document.getElementById("addBut5").style.display="none";
					deletePreviousRows('tab5','esCalories','eveningCount');
					calcTotalCalories();
				}
			}
		
			function display7(){
				var nigSnack=document.insertForm.night.checked;
				if(nigSnack==true){
					document.getElementById("tab7").style.display="table";
					document.getElementById("addBut7").style.display="table";
				}else{
					document.getElementById("tab7").style.display="none";
					document.getElementById("addBut7").style.display="none";
					deletePreviousRows('tab7','nsCalories','nightCount');
					calcTotalCalories();
				}
			}
			
			function deletePreviousRows(tableName,field1,field2){
				document.getElementById(field1).value = "";
				document.getElementById(field2).value = "";
				var tbl = document.getElementById(tableName);
				var j =0;
				j = parseInt(tbl.rows.length);
				var i=1;
				while(j!=1){
				   tbl.deleteRow(i);
				   j = parseInt(tbl.rows.length);
				   i = 1;
				}
			}

			function calculateCalories(gender){
				if(gender!=""){
					var height =document.getElementById("height").value;
					var weight =document.getElementById("weight").value;
					var diffAge= document.getElementById("diffAge").value;
					var cal=0;
					if(gender=="Male"){
						cal = 66 + (13.7*weight) + (5*height) - (6.8*diffAge);
					}
					if(gender=="Female"){
						cal = 655 + (9.6*weight ) + (1.8*height) - (4.7*diffAge);
					}
					cal = parseInt(cal);
					document.getElementById("calories").value = cal;
				}
			}

			function getTotalCal(caloriesField){
				var tot=0;
				var count = document.getElementById("totalCalories").value;
				if(count!="")
					tot  = parseInt(count);
				var cal = document.getElementById(caloriesField).value;
				if(cal!="")
					tot = parseInt(tot)+parseInt(cal);
				document.getElementById("totalCalories").value= tot;
			}
			
			function calcTotalCalories(){
				var total=0;
				var cal = document.getElementById("amCalories").value;
				if(cal!="")
					total = parseInt(total)+parseInt(cal);
					var count = document.getElementById("amSnacksCount").value;
					if(count!=""){
						for(var i=1;i<=parseInt(count);i++){
							var cal = document.getElementById("amCalories"+i).value;
							if(cal!="")
								total = parseInt(total)+parseInt(cal);
						}
					}
					cal = document.getElementById("bkCalories").value;
				if(cal!="")
					total = parseInt(total)+parseInt(cal);
					var count = document.getElementById("breakFastCount").value;
					if(count!=""){
						for(var i=1;i<=parseInt(count);i++){
							var cal = document.getElementById("bkCalories"+i).value;
							if(cal!="")
							total = parseInt(total)+parseInt(cal);
						}
					}
					cal = document.getElementById("anCalories").value;
				if(cal!="")
					total = parseInt(total)+parseInt(cal);
					var count = document.getElementById("afterNoonCount").value;
					if(count!=""){
						for(var i=1;i<=parseInt(count);i++){
							var cal = document.getElementById("anCalories"+i).value;
							if(cal!="")
							total = parseInt(total)+parseInt(cal);
						}	
					}
					cal = document.getElementById("lunchCalories").value;
				if(cal!="")
				total = parseInt(total)+parseInt(cal);
				var count = document.getElementById("lunchCount").value;
				if(count!=""){
					for(var i=1;i<=parseInt(count);i++){
						var cal = document.getElementById("lunchCalories"+i).value;
						if(cal!="")
						total = parseInt(total)+parseInt(cal);
					}
				}
				cal = document.getElementById("esCalories").value;
				if(cal!="")
				total = parseInt(total)+parseInt(cal);
				var count = document.getElementById("eveningCount").value;
				if(count!=""){
					for(var i=1;i<=parseInt(count);i++){
					   var cal = document.getElementById("esCalories"+i).value;
					   if(cal!="")
							total = parseInt(total)+parseInt(cal);
					}
				}
				cal = document.getElementById("dinnerCalories").value;
				if(cal!="")
				total = parseInt(total)+parseInt(cal);
				var count = document.getElementById("dinnerCount").value;
				if(count!=""){
					for(var i=1;i<=parseInt(count);i++){
					   var cal = document.getElementById("dinnerCalories"+i).value;
					   if(cal!="")
							total = parseInt(total)+parseInt(cal);
					}
				}
				cal = document.getElementById("nsCalories").value;
				if(cal!="")
				total = parseInt(total)+parseInt(cal);
				var count = document.getElementById("nightCount").value;
				if(count!=""){
					for(var i=1;i<=parseInt(count);i++){
						var cal = document.getElementById("nsCalories"+i).value;
						if(cal!="")
							total = parseInt(total)+parseInt(cal);
					}
				}
				document.getElementById("totalCalories").value= total;
			}
		
			function validateMaterialFields(){
				var fdate =document.getElementById('fromDate1').value;
				var tdate = document.getElementById('toDate1').value;
				var npo=document.insertForm.npo.checked;
				var dietProfile = document.getElementById('dietProfile').value;
				var dietType = document.getElementById('dietType').value;
				var dietPreference = document.getElementById('dietPreference').value;
				var dietModifier =  document.getElementById('dietModifier').value;
				var check=0; var c=0;
				var patientID = document.getElementById("patientID").value;
				var npo = $('#npo').attr('checked');
				var formStatus = $('#insertForm').validationEngine('validate');
				if(formStatus) {				
					if (npo!="checked"){
						var input = $("form [input:checkbox]:checked").parent().hasClass('chk');
						if(!input){
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Diet Plan', 
								message:  'Select at least One Snack', 
								timeout:   3000 
							});
							return false;
						}
					}
				}	
				return true;
			}
		
			function defDisp() {
				// Hiding Table2- amSnacks
				document.getElementById('display').style.display="none";
				document.getElementById('tab1').style.display="none";
				document.getElementById('addBut1').style.display="none";
				//Hiding Table2 && Button2 table2-BreakFast
				document.getElementById('tab2').style.display="none";
				document.getElementById('addBut2').style.display="none";
				//Hiding Table3 && Button3  table3-AfternoonSnacks
				document.getElementById('tab3').style.display="none";
				document.getElementById('addBut3').style.display="none";
				//Hiding Table4 && Button4  table4-Lunch
				document.getElementById('tab4').style.display="none";
				document.getElementById('addBut4').style.display="none";
				//Hiding Table5 && Button5  table5-Evining Snacks
				document.getElementById('tab5').style.display="none";
				document.getElementById('addBut5').style.display="none";
				//Hiding Table6 && Button6 table6-DinnerFood
				document.getElementById('tab6').style.display="none";
				document.getElementById('addBut6').style.display="none";
				//Hiding Table7 && Button7  table7- NightSnacks
				document.getElementById('tab7').style.display="none";
				document.getElementById('addBut7').style.display="none";
				//Hiding calories field Table8 table8- Total calories
				document.getElementById('tab8').style.display="none";
			}
		
			function materials(serviceTime,food,qty,calories,value){
				if(serviceTime=='AMSnacks')  {
					document.getElementById('morning').checked = true;
					display4();
					defalt();
					if(value!=0){
					  addRowToAmSnacks('tab1','amFoodItem','amQuantity','amCalories',food,qty,calories); 
					}
				}else
				if(serviceTime=='BreakFast')  {
					document.getElementById('breakFast').checked = true;
					display1();
					defalt();
					if(value!=0){
						addRowToAmSnacks('tab2','bkFoodItem','bkQuantity','bkCalories',food,qty,calories); 
					 }
				}else if(serviceTime=='Lunch')  {
					document.getElementById('lunch').checked = true;
					display2();
					defalt();
					if(value!=0){
						addRowToAmSnacks('tab4','lunchFoodItem','lunchQuantity','lunchCalories',food,qty,calories); 
					}
				}else if(serviceTime=='AfterNoon')  {
					document.getElementById('afterNoon').checked = true;
					display5();
					defalt();
					if(value!=0){
						addRowToAmSnacks('tab3','anFoodItem','anQuantity','anCalories',food,qty,calories); 
					}
				}else if(serviceTime=='Evening')  {
					document.getElementById('evening').checked = true;
					display6();
					defalt();
					if(value!=0){
						addRowToAmSnacks('tab5','esFoodItem','esQuantity','esCalories',food,qty,calories); 
					}
				}else if(serviceTime=='Night')  {
					document.getElementById('night').checked = true;
					display7();
					defalt();
					if(value!=0){
						addRowToAmSnacks('tab7','nsFoodItem','nsQuantity','nsCalories',food,qty,calories); 
					}
				}else if(serviceTime=='Dinner')  {
					document.getElementById('dinner').checked = true;
					display3();
					defalt();
					if(value!=0){
						addRowToAmSnacks('tab6','dinnerFoodItem','dinnerQuantity','dinnerCalories',food,qty,calories); 
					}
				}
			}

			function validate(){
				var id = document.getElementById("patientID").value;
				if(id=="0" || id==""){
					alert("Please provide Patient ID");
					document.getElementById('patientID').focus();
					return false;
				}
				return true;
			}

			function displayMessage(value){
				if(value=="BedDetails"){
					 jQuery.blockUI({ 
						theme:     true, 
						title:    'Diet Plan', 
						message:  'Bed booking is not done. Please book the bed', 
						timeout:   2000 
					 });
					 document.getElementById('patientID').focus();
				}
				if(value=="EpisodeOpen"){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Diet Plan', 
						message:  'No open episode', 
						timeout:   2000 
					 });
				}
				if(value=="patientNotExist"){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Diet Plan', 
						message:  'Patient Not Exist', 
						timeout:   2000 
					 });
				}
				document.getElementById('patientID').focus();
			}

			function getCaloriesFromDietItem1(value,qty,calories){
				if(value!=""){
					getCaloriesFromDietItem(value,calories,1);
					document.getElementById(qty).options[1].selected = true; 
				}else{
					document.getElementById(qty).value="";
					document.getElementById(calories).value="";
				}
			}

			function calculateCaloriesFromQty(value,foodItem,calories,quantity){
				var itemValue =  document.getElementById(foodItem).value;
				if(itemValue!=""){
					getCaloriesFromDietItem(itemValue,calories,value);
				}else{
					document.getElementById(calories).value="";
					document.getElementById(quantity).value="";
				}
				calcTotalCalories();
			}

			function displayRecordExistMessage(fromdate,todate){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Diet Plan', 
					message:  "Diet record already exists between "+fromdate + " - "+todate, 
					timeout:   2000 
				 });
			}
		
		$(document).ready(function(){
			$("#insertForm").validationEngine();
			//resetValues();
			defDisp();
		   <%   String dpId="";
				if(request.getAttribute("DietPlanFormBean")!=null){
					dietFormBean =(DietPlanTbl)request.getAttribute("DietPlanFormBean");
					dpId=  dietFormBean.getDietPlanId();
					if(dietFormBean.getFromDate()!=null && !dietFormBean.getFromDate().equals("")){
						Date d 		= dietFormBean.getFromDate();
						String dob=util.convertDateFormat(d);                                            %>
						document.getElementById("fromDate1").value='<%=dob%>';
			<%	    }
					if(dietFormBean.getToDate()!=null && !dietFormBean.getToDate().equals("")){
						Date d 		= dietFormBean.getToDate();
						String dob=util.convertDateFormat(d);                                            %>
						document.getElementById("toDate1").value='<%=dob%>';
			<%	    }
					String 	PPID			=	 "";
					String 	clinicalID		=	 "";
					if(dietFormBean.getPatientDetailsTbl()!=null){
						PPID 		=  dietFormBean.getPatientDetailsTbl().getPatientId();
						clinicalID  =  util.getClinicalIDFromPatID(PPID);
						PatientGeneralExaminationTbl pg	=	null;
						ArrayList<PatientGeneralExaminationTbl> alist	=	null;
						try{
						    if(PPID!=null && clinicalID!=null){
						    alist	=	(ArrayList<PatientGeneralExaminationTbl>)util.getPatientGenExamCidPid(PPID,clinicalID);
							if(alist != null && alist.size()>0){
							    	for(int i=0; i<alist.size(); i++){	
							    		pg	=(PatientGeneralExaminationTbl)alist.get(i);
										if(pg!=null && !pg.equals("")){
											if(pg.getHeight()!=null ){  %>
												document.getElementById("height").value		  =	'<%=pg.getHeight()%>';
										<%	}
											if(pg.getWeight()!=null){  %>
												document.getElementById("weight").value		  =	'<%=pg.getWeight()%>';
										<%	}
											if(pg.getBmr()!=null && pg.getBmr()!=""){     %>
												document.getElementById("calories").value	  =	'<%=pg.getBmr()%>';
										<%	}
										}
							    	}
						    	}
						    }
						}catch(Exception e){
							e.printStackTrace();
						}
						if(dietFormBean.getAllergies()!=null){ %>
							document.getElementById("allergyId").value	  =	'<%=dietFormBean.getAllergies()%>';
					<%	}
					}  
				} 
				HttpSession sessionDiet=request.getSession(false);
				if(sessionDiet.getAttribute("DietPlanFormBean")!=null){
				   sessionDiet.setAttribute("DietPlanFormBean",null);
				}
				if(sessionDiet.getAttribute("DietPlanSearchList")!=null){
				   sessionDiet.setAttribute("DietPlanSearchList",null);
				} 
			    ArrayList bannerlist = null;
				if(request.getAttribute("Banner")!=null){
					String str = request.getAttribute("Banner").toString();
					javax.servlet.http.HttpSession sess = request.getSession(false);
					if(sess.getAttribute("BannerList")!=null){
						bannerlist =(ArrayList)sess.getAttribute("BannerList");
						if(str.equalsIgnoreCase("DietPlanOrder")&& bannerlist.size()>0){ %>
			<%			}
					}  
				}
				String call=""; long totCalories=0;
			    Hashtable htMaterialValues = new Hashtable();
			    if(request.getAttribute("DietMaterialsList")!=null){
					ArrayList list =(ArrayList)request.getAttribute("DietMaterialsList");
					if(list.size()>0 && list!=null){
				    int amCount=1;int bfCount=1; int afCount=1; int lCount=1;int esCount=1;
				    int nCount=1; int dCount=1;
				    Iterator it = list.iterator();
						while(it.hasNext()){
							DietServicePlanMaterialTbl dietMaterialVO = (DietServicePlanMaterialTbl)it.next(); 
							String name 	=	dietMaterialVO.getMasterDietServiceTimeTbl().getServiceTimeId().toString();
							Integer matIDD	=	dietMaterialVO.getMasterMaterialServiceHeaderTbl().getMaterialServiceId();
							int dietItem	=	util.getDietItemID(matIDD,dietMaterialVO.getMasterDietServiceTimeTbl().getServiceTimeId());	
							
							if(name.equalsIgnoreCase("1004")){
								
								if(amCount==1){
									
									htMaterialValues.put("AMFoodItem",dietItem);
									htMaterialValues.put("AMQty",dietMaterialVO.getQuantity());
									htMaterialValues.put("AMCalories",dietMaterialVO.getCalories()); 
									totCalories = totCalories + dietMaterialVO.getCalories();  %>
									 materials('AMSnacks','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>',   
									 '<%=dietMaterialVO.getCalories()%>',0);
				<%				}else {
									 
									totCalories = totCalories + dietMaterialVO.getCalories();	   %>
									 materials('AMSnacks','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>',   
									 '<%=dietMaterialVO.getCalories()%>',1);
				<%				}
								amCount++;
							}else if(name.equalsIgnoreCase("1001")){
								
								if(bfCount==1){
									
									htMaterialValues.put("BFoodItem",dietItem);
									htMaterialValues.put("BQty",dietMaterialVO.getQuantity());
									htMaterialValues.put("BCalories",dietMaterialVO.getCalories());
									
									totCalories = totCalories + dietMaterialVO.getCalories();
									 %>
									 materials('BreakFast','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>',   
									 '<%=dietMaterialVO.getCalories()%>',0);
				<%				}else{
									
									totCalories = totCalories + dietMaterialVO.getCalories();		%>
									 materials('BreakFast','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>',   
									 '<%=dietMaterialVO.getCalories()%>',1);
				<%				}
								bfCount++;
							}else if(name.equalsIgnoreCase("1006")){
								
								if(afCount==1){
									
									htMaterialValues.put("AFoodItem",dietItem);
									htMaterialValues.put("AQty",dietMaterialVO.getQuantity());
									htMaterialValues.put("ACalories",dietMaterialVO.getCalories());
									
									totCalories = totCalories + dietMaterialVO.getCalories();	   %>
									 materials('AfterNoon','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>',   
									 '<%=dietMaterialVO.getCalories()%>',0);
				<%				}else{
									
									totCalories = totCalories + dietMaterialVO.getCalories();	%>
									 materials('AfterNoon','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>',   
									 '<%=dietMaterialVO.getCalories()%>',1);
				<%				}
								afCount++;
							}else if(name.equalsIgnoreCase("1002")){
								
								if(lCount==1){
									
									htMaterialValues.put("LFoodItem",dietItem);
									htMaterialValues.put("LQty",dietMaterialVO.getQuantity());
									htMaterialValues.put("LCalories",dietMaterialVO.getCalories());
									
									totCalories = totCalories + dietMaterialVO.getCalories();	 %>
									materials('Lunch','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>',   
									'<%=dietMaterialVO.getCalories()%>',0);
				<%				}else{
									totCalories = totCalories + dietMaterialVO.getCalories(); %>
									materials('Lunch','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>',   
									'<%=dietMaterialVO.getCalories()%>',1);						
				<%				}
								lCount++;
							}else if(name.equalsIgnoreCase("1005")){
								
								if(esCount==1){
									
									htMaterialValues.put("EFoodItem",dietItem);
		     						htMaterialValues.put("EQty",dietMaterialVO.getQuantity());
									htMaterialValues.put("ECalories",dietMaterialVO.getCalories());
									
									totCalories = totCalories + dietMaterialVO.getCalories();		 %>
									 materials('Evening','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>',   
									 '<%=dietMaterialVO.getCalories()%>',0);
				<%				}else{
								  
								   totCalories = totCalories + dietMaterialVO.getCalories();	 %>
									 materials('Evening','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>',   
									 '<%=dietMaterialVO.getCalories()%>',1);							
				<%				}
								esCount++;
							}else if(name.equalsIgnoreCase("1007")){
								
								if(nCount==1){
									
									htMaterialValues.put("NFoodItem",dietItem);
									htMaterialValues.put("NQty",dietMaterialVO.getQuantity());
									htMaterialValues.put("NCalories",dietMaterialVO.getCalories());
									
									totCalories = totCalories + dietMaterialVO.getCalories();	 %>
									materials('Night','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>','<%=dietMaterialVO.getCalories()%>',0);
				<%				}else{
									totCalories = totCalories + dietMaterialVO.getCalories();
									 %>
									materials('Night','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>','<%=dietMaterialVO.getCalories()%>',1);
						<%		}
								nCount++;
							}else if(name.equalsIgnoreCase("1003")){
								
								if(dCount==1){
									
									htMaterialValues.put("DFoodItem",dietItem);
									htMaterialValues.put("DQty",dietMaterialVO.getQuantity());
									htMaterialValues.put("DCalories",dietMaterialVO.getCalories());
									 
									totCalories = totCalories + dietMaterialVO.getCalories();   %>
									materials('Dinner','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>','<%=dietMaterialVO.getCalories()%>',0); 
						<%	 	}else{
									totCalories = totCalories + dietMaterialVO.getCalories();
									 %>
									materials('Dinner','<%=dietItem%>','<%=dietMaterialVO.getQuantity()%>','<%=dietMaterialVO.getCalories()%>',1);
							<%	}
								dCount++;
							}
						}
					}
				}else {%>
					defDisp();			  
			  <%}
				String ss = "";
				if(request.getAttribute("Success")!=null){
					String s = (String)request.getAttribute("Success");  
					String dietID = "";
					if(request.getAttribute("DietID")!=null){
						dietID = (String)request.getAttribute("DietID");  
					}
				   if(s!=null){ %>
						displaySuccessMessage('<%=s%>','<%=dietID%>');
				<%	}
				} if(request.getAttribute("EpisodeOpen")!=null){
					String message = (String)request.getAttribute("EpisodeOpen");  
					if(message.equalsIgnoreCase("No")){ %> 
						displayMessage('EpisodeOpen');
		   <%		}
				} if(request.getAttribute("BedDetails")!=null){
					String message = (String)request.getAttribute("BedDetails");  
					if(message.equalsIgnoreCase("No")){ %> 
						displayMessage('BedDetails');
		   <%		}
				} if(request.getAttribute("NPOExist")!=null){	 %> 
					document.insertForm.npo.checked=true;
					display();
		   <%	} if(request.getAttribute("patientNotExist")!=null){
					String message = (String)request.getAttribute("patientNotExist");  
					if(message.equalsIgnoreCase("No")){ %> 
						displayMessage('patientNotExist');
		   <%		}
				} if(request.getAttribute("FromDate")!=null){
					SimpleDateFormat sdf	=	new	 SimpleDateFormat("dd/MM/yyyy");
					String fromdate1 = 	sdf.format(request.getAttribute("FromDate"));
					String todate1 	 =	sdf.format(request.getAttribute("ToDate"));	%>
					displayRecordExistMessage('<%=fromdate1%>','<%=todate1%>');
			<%	}	%>
		});
		
		function chkMandatory(){
			$("#fromDate1").removeClass('validate[required,custom[custdate],future[now]] text-input datepicker');
			$("#toDate1").removeClass('input_field_medium validate[required,custom[custdate],future[#fromDate1]] text-input datepicker');
			$("#dietProfile").removeClass('validate[required]');
			$("#dietType").removeClass('validate[required]');
			$("#dietPreference").removeClass('validate[required]');
			$("#dietModifier").removeClass('validate[required]');
		}
		
		function resetValues() {
			if(document.getElementById("npo").checked) {
				document.getElementById("npo").click();
			}
		}
		
		function PopupCenter(pageURL, title,w,h,criteria) {
			var pageURL				=	""+pageURL+"?criteria="+criteria;
			var left 				= 	(screen.width/2)-(w/2)+85;
			var top 				= 	(screen.height/2)-(h/2)-32;
			var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
			targetWin.focus();
		}
		
		function removeValidations() {
			$("#fromDate1").removeClass('validate[required,custom[custdate],future[now]] text-input datepicker');
			$("#toDate1").removeClass('input_field_medium validate[required,custom[custdate],future[#fromDate1]] text-input datepicker');
		}
		</script>
		
	</head>
	<body>	   
	   <div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Diet Plan</h3>    
				</div> 
				<form name="insertForm" id="insertForm" action="createdietPlan.do" method="post">
					<table width="100%" border="0">
						<tr>
					<%   	String PPID = "";
							if(dietFormBean.getPatientDetailsTbl()!=null){
								PPID = dietFormBean.getPatientDetailsTbl().getPatientId();
								
							}      %>	
							<td width="40%" align="right">Patient ID <span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required]" id="patientID" size="15" name="patientID" value="<%=PPID%>" readonly/>
					<%			if(dietFormBean.getUpdateFlag()==false) {%>
									<a href="javascript:PopupCenter('patientIPDSFS.jsp','111',835,650,'search'); "><img border="0" src="images/icon_sfs.gif" class="icon"></a>
									<input type="submit" id="getDetails" name="getDetails" value="Fetch Details" onclick="set('getDetails'); chkMandatory();"/> 
					<%			}	%>
								<input type="hidden" id="dietPlanID" name="dietPlanID" value="<%=dpId%>"/>
							</td>
						</tr>
						<tr align="left">
							<th height="27" colspan="2" align="left"><fieldset class="step"><legend>Patient Details</legend></fieldset> </th>
						</tr>
						<tr >
					<%   	String eID = "";
							if(dietFormBean.getEpisodeDetailsTbl()!=null){
								eID = dietFormBean.getEpisodeDetailsTbl().getEpisodeId();
							}          %>	
							<td width="40%" height="24" align=right>Episode ID<span class="mandatory"></span></td>
							<td ><input type="text" class="input_field_medium" id="episodeID"  size="15" maxlength="14" name="episodeID" value="<%=eID%>" readonly /></td>
						</tr>  
						<tr >
					<%   	String firstname = "";
							if(dietFormBean.getPatientDetailsTbl()!=null){
								if(dietFormBean.getPatientDetailsTbl().getFirstName()!=null){
									firstname= dietFormBean.getPatientDetailsTbl().getFirstName()+" "+dietFormBean.getPatientDetailsTbl().getMiddleName()+" "+dietFormBean.getPatientDetailsTbl().getLastName();
								}
							}   %>
							<td width="40%" height="24" align=right>Patient Name <span class="mandatory"></span></td>
							<td ><input type="text" class="input_field_medium" id="patientName"  size="15" maxlength="40" name="patientName" value="<%=firstname%>"  readonly /></td>
						</tr>  
						<tr >
					<%   	String dat = "";
							if(dietFormBean.getEpisodeDetailsTbl()!=null){
								Date db = dietFormBean.getEpisodeDetailsTbl().getGeneratedDate();
								dat=util.convertDateFormat(db).toString();
							}	%>
							<td width="40%" height="24" align=right>Admission Date<span class="mandatory"></span></td>
							<td ><input type="text" class="input_field_medium" id="adminDate" size="15" maxlength="15" name="adminDate"  value="<%=dat%>" readonly /></td>
						</tr>
						<tr >
					<%   	String dept = "";
							int deptId=0;
							if(dietFormBean.getMasterDepartmentTbl()!=null){
								dept= dietFormBean.getMasterDepartmentTbl().getDepartmentDesc();
								deptId=dietFormBean.getMasterDepartmentTbl().getDeptId();
							}          %>
							<td align=right>Department<span class="mandatory"></span></td>
							<td><input type="text" class="input_field_medium" id="department" size="15" maxlength="40" name="department" value="<%=dept%>"  readonly /></td>
								<input type="hidden" id="deptTypeid"  size="11" maxlength="5" name="deptTypeid" value="<%=deptId%>"/>
						</tr>
						<tr >
					<%   	String romT = "";
							int rId=0;
							if(dietFormBean.getMasterWardTbl()!=null){
								romT=   dietFormBean.getMasterWardTbl().getWardName();
								rId=	dietFormBean.getMasterWardTbl().getWardId();
							}        %>
							<td align=right>Room Type</td>
							<td ><input type="text" class="input_field_medium" id="roomType" size="15" maxlength="14" name="roomType" value="<%=romT%>" readonly /></td>
								<input type="hidden" id="roomTypeid"  size="11" maxlength="5" name="roomTypeid" value="<%=rId%>"/>
						</tr>
						<tr >
					<%   	String bedN = "";
							int bId	=0;
							if(dietFormBean.getMasterBedTbl()!=null){
								bedN= dietFormBean.getMasterBedTbl().getBedName();
								bId= dietFormBean.getMasterBedTbl().getBedId();
							}          %>
							<td align=right>Bed No</td>
							<td ><input type="text" class="input_field_medium" id="bedNo" size="15" maxlength="14" name="bedNo" value="<%=bedN%>" readonly /></td>
							<input type="hidden" id="bedTypeid"  size="11" maxlength="5" name="bedTypeid" value="<%=bId%>"/>
						</tr>
						<tr >
							<td height="24" align=right>Diagnosis</td>
					<%   	String diag = "";
							int    icd_id=0;
							String diagid	="";
							if(dietFormBean.getPatientDiagnosisTbl()!=null){
								if(dietFormBean.getPatientDiagnosisTbl().getId()!=null){
									diagid = dietFormBean.getPatientDiagnosisTbl().getId().toString();
								}
								if(dietFormBean.getPatientDiagnosisTbl().getMasterIcdCodesTbl()!=null){
								   diag = dietFormBean.getPatientDiagnosisTbl().getMasterIcdCodesTbl().getIcdCodeLongDesc();
								   icd_id=dietFormBean.getPatientDiagnosisTbl().getMasterIcdCodesTbl().getIcdCodeId();
								}
							}	%>
							<td>
								<textarea class="input_field_color" cols="25" rows="3" name="diagnosis" id="diagnosis" readonly ><%=diag%></textarea>
								<input type="hidden" id="icd_Id"  size="11" maxlength="5" name="icd_Id" value="<%=icd_id%>"/>
								<input type="hidden" id="pdiaId"  size="11" maxlength="5" name="pdiaId" value="<%=diagid%>"/>
							</td>
						</tr>
						<tr >
							<td height="24" align="right">Allergy</td>
							<td ><textarea class="input_field_color" cols="25" rows="3" name="allergyId" id="allergyId" readonly ></textarea></td>
						</tr>
						<tr>
							<td height="24" align="right">Height</td>
							<td ><input type="text" class="input_field_medium" align="right" id="height"  size="15" maxlength="5" name="height" value=""/></td>
						</tr>
						<tr>
							<td align="right">Weight</td>
							<td ><input type="text" class="input_field_medium" id="weight" align="right" size="15" maxlength="5" name="weight" value=""/></td>
						</tr>
						<tr>
							<td width="40%" align="right">Calories</td>
							<td align="left"><input type="text" name="calories" id="calories"  size="15" value="" readonly /></td>
						</tr> 
						<tr align="left">
							<th height="27" colspan="2" align="left"><fieldset class="step"><legend>Diet Details</legend></fieldset> </th>
						</tr>  
						<tr>
							<td width="40%" height="24" align="right"> Date [From - To]<span class="mandatory">*</span></td>
							<td><input type="text" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" id="fromDate1"  size="11" name="fromDate1"/>  
								-
								<input type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate1]] text-input datepicker" id="toDate1"  size="11" name="toDate1" />
							</td>
						</tr>
						<tr>
							<td height="24" align="right">NPO</td>
							<td ><input type="checkbox" name="npo" id="npo" value="false" onclick="display()"/></td>
						</tr>	
					</table>
					<table width="100%" id="npoDisp">
						<tr >
							<td width="40%" height="24" align="right">Meals</td>
							<td> 
								<input type="checkbox" name="lunch" id="lunch"  value="false" onclick="display2();defalt()"/> Lunch
								<input type="checkbox" name="dinner" id="dinner"  value="false" onclick="display3();defalt()"/> Dinner
							</td>
						</tr>
						<tr >
							<td height="24" align="right">Snacks <span class="mandatory">*</span></td>
							<td class="chk">
								<input type="checkbox" name="breakFast" id="breakFast"  value="false" onclick="display1();defalt()" class="input_field_color"/> BreakFast
								<input type="checkbox" name="morning" id="morning" onclick="display4();defalt()" class="input_field_color"/> Morning
								<input type="checkbox" name="afterNoon" id="afterNoon" onclick="display5();defalt()" class="input_field_color"/> Afternoon
								<input type="checkbox" name="evening" id="evening" onclick="display6();defalt()" class="input_field_color"/> Evening
								<input type="checkbox" name="night" id="night" onclick="display7();defalt()" class="input_field_color"/> Night
							</td>
						</tr>
						<tr >
							<td height="24" align="right">Diet Profile<span class="mandatory">*</span></td>
							<td><select id="dietProfile"   name="dietProfile" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
				 <%				 try{
									Hashtable ht= util.getDietProfile();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int dId=0;
									if(dietFormBean.getMasterDietProfileTbl()!=null){
										dId=dietFormBean.getMasterDietProfileTbl().getDietProfileId();
									}
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==dId){%>
											<option selected value="<%=id%>" > <%=desc%></option>
				<%				 		}else{%>   
											<option value="<%=id%>" > <%=desc%></option>
				<%						}		
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
						</tr>
						<tr >
							<td height="24" align="right">Diet Type<span class="mandatory">*</span></td>
							<td ><select id="dietType"   name="dietType" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
				<% 				try{
									Hashtable ht= util.getDietType();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int dtId=0;
									if(dietFormBean.getMasterDietTypeTbl()!=null){
										dtId=dietFormBean.getMasterDietTypeTbl().getDietTypeId();
									}
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==dtId){%>
											<option selected="true" value="<%=id%>" > <%=desc%></option>
				<% 						}else{%>   
											<option value="<%=id%>" > <%=desc%></option>
				<%						}		
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
						</tr>
						<tr >
							<td height="24" align="right">Diet Preference<span class="mandatory">*</span></td>
							<td ><select id="dietPreference"   name="dietPreference" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
				<% 				try{
									Hashtable ht= util.getDietPreference();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int pId=0;
									if(dietFormBean.getMasterDietPreferenceTbl()!=null){
										pId = dietFormBean.getMasterDietPreferenceTbl().getDietPreferenceId();
									}
									for(int i=0;i<listOfIds.size();i++){
										id =Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==pId){%>
											<option selected="true" value="<%=id%>" > <%=desc%></option>
				<% 						}else{%>   
											<option value="<%=id%>" > <%=desc%></option>
				<%						}		
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
						</tr>
						<tr >
							<td height="24" align="right">Diet Modifier<span class="mandatory">*</span></td>
							<td ><select id="dietModifier"   name="dietModifier" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
				<% 				try{
									Hashtable ht= util.getDietModifier();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int dmId=0;
									if(dietFormBean.getMasterDietModifierTbl()!=null){
										dmId=dietFormBean.getMasterDietModifierTbl().getDietModifierId();
									}
									for(int i=0;i<listOfIds.size();i++){
										id =Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==dmId){%>
											<option selected="true" value="<%=id%>" > <%=desc%></option>
				<% 						}else{%>   
											<option value="<%=id%>" > <%=desc%></option>
				<%						}		
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
						</tr>
						<tr >
							<td height="24" align="right">Modifications</td>
				<%   		String modification = "";
							String specialItem="";
							if(dietFormBean.getModification()!=null)
								modification= dietFormBean.getModification();
							if(dietFormBean.getSpecialItem()!=null)
								specialItem= dietFormBean.getSpecialItem();	    %>
							<td >
								<textarea class="input_field_color"  cols="20" rows="2" name="modification" id="modification" ><%=modification%></textarea>
							</td>
						</tr>
						<tr >
							<td align=right>Special Items</td>
							<td >
								<textarea class="input_field_color" cols="20" rows="2" name="specialItem" id="specialItem" ><%=specialItem%></textarea>
							</td>
						</tr>
					</table>
					<table width="100%" id="display">
						<tr align="left">
							<th colspan="4" align="left"><fieldset class="step"><legend>Diet Plan</legend></fieldset></th>
						</tr>
						<tr class="hder">
							<td width="21%"  align="right"><strong>Service Timing</strong></td>
							<td width="28%" align="center" ><strong>Food Item</strong></td>
							<td width="28%" align="center" ><strong>Quantity</strong></td>
							<td width="23%" align="center" ><strong>Calories</strong></td>
						</tr>
					</table>
					<!-- kiran -->
					<table width="100%" border="0" id="tab1">
						<tr >
				<%		  int food=0;String qty="";String cal="";
							try{
								if(htMaterialValues.get("AMFoodItem")!=null)
									food =Integer.parseInt(htMaterialValues.get("AMFoodItem").toString());
								if(htMaterialValues.get("AMQty")!=null)
									qty = htMaterialValues.get("AMQty").toString();
								if(htMaterialValues.get("AMCalories")!=null)
									cal = htMaterialValues.get("AMCalories").toString();
						  }catch(Exception e){}			%>
							<td width="21%"  align="right"><label id="amsnacks">Morning Snacks</label><span class="mandatory"></span></td>
							<td width="28%" align="center" ><select id="amFoodItem"   name="amFoodItem" onchange="getCaloriesFromDietItem1(this.value,'amQuantity','amCalories')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				try{
									Hashtable ht= util.getAMSnacksDetails();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==food){ %>    
											<option  selected="true" value="<%=id%>" > <%=desc%></option>
				<%						}else{%>  
											<option value="<%=id%>" > <%=desc%></option>
				<%						}		
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
							<td width="28%" align="center" ><select id="amQuantity"   name="amQuantity" onchange="calculateCaloriesFromQty(this.value,'amFoodItem','amCalories','amQuantity')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				for(int i=1;i<=6;i++){
									if(qty.equals(""))	
										qty="0";
									if(i==new Integer(qty).intValue()){ %>
										<option  selected="true" value="<%=i%>"><%=i%></option>
				<% 					}else { %> 
										<option value="<%=i%>"><%=i%></option>     
				<%					}
								}	%>
							</select></td>
							<td width="23%" align="center" ><input type="text" class="input_field_medium" id="amCalories"  size="11" maxlength=5 name="amCalories" value="<%=cal%>" onchange="calcTotalCalories()" onkeypress=" return validateIntegerFields(event)"/></td>
						</tr>
					</table>
					<table border=0 width="100%" id="addBut1">
						<tr >
							<td colspan="4" align="right"> <input name="add1" type="button" id="add1" value="Add" onclick="addRowToAmSnacks('tab1','amFoodItem','amQuantity','amCalories',0,0,0)">
								<!--  &nbsp;&nbsp;&nbsp;<input name="delete1" type=button id="delete1" value="Delete" disabled onclick="deleteRow('tab1','amSnacksCount','delete1')" /> -->
								<input type="hidden" name="amSnacksCount" id = "amSnacksCount" value="" />
							</td>
						</tr>
					</table>
					<table border=0 width="100%" id="tab2">
						<tr >
			   <%		  food=0;qty="";cal="";
							try{
								if(htMaterialValues.get("BFoodItem")!=null)
									food = Integer.parseInt(htMaterialValues.get("BFoodItem").toString());
								if(htMaterialValues.get("BQty")!=null)
									qty = htMaterialValues.get("BQty").toString();
								if(htMaterialValues.get("BCalories")!=null)
									cal = htMaterialValues.get("BCalories").toString();
							}catch(Exception e){}	%>
							<td width="21%"  align="right">BreakFast<span class="mandatory"></span></td>
							<td width="28%" align="center" ><select id="bkFoodItem"   name="bkFoodItem" onchange="getCaloriesFromDietItem1(this.value,'bkQuantity','bkCalories')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				try{
									Hashtable ht= util.getBreakFastDetails();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==food){ %>    
											<option selected="true" value="<%=id%>" > <%=desc%></option>
				<%						}else{%>  
											<option value="<%=id%>" > <%=desc%></option>
				<%						}	
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
							<td width="28%" align="center" ><select id="bkQuantity"   name="bkQuantity" onchange="calculateCaloriesFromQty(this.value,'bkFoodItem','bkCalories','bkQuantity')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				for(int i=1;i<=6;i++){
									if(qty.equals(""))	
										qty="0";
									if(i==new Integer(qty).intValue()){ %>
										<option  selected="true" value="<%=i%>"><%=i%></option>
				<% 					}else { %> 
										<option value="<%=i%>"><%=i%></option>     
				<%					}
								}	%>
				  			</select></td>
							<td width="23%" align="center" ><input  type="text" class="input_field_medium" id="bkCalories"  size="11" maxlength=5  name="bkCalories" value="<%=cal%>" onchange="calcTotalCalories()" onkeypress=" return validateIntegerFields(event)" /></td>
						</tr>
					</table> 
					<table border=0 width="100%" id="addBut2"> 
						<tr >
							<td colspan="4" align="right"> <input name="add2" type="button" id="add2" value="Add" onclick="addRowToAmSnacks('tab2','bkFoodItem','bkQuantity','bkCalories',0,0,0)">
								<!-- &nbsp;&nbsp;&nbsp;<input name="delete2" type=button id="delete2" value="Delete" disabled onclick="deleteRow('tab2','breakFastCount','delete2')" />  -->
								<input type="hidden" name="breakFastCount" id = "breakFastCount" value="" />
							</td>
						</tr>
					</table>
					<table border=0 width="100%" id="tab3">
						<tr >
			   <%			food=0;qty="";cal="";
							try{
								if(htMaterialValues.get("AFoodItem")!=null)
									food = Integer.parseInt(htMaterialValues.get("AFoodItem").toString());
								if(htMaterialValues.get("AQty")!=null)
									qty = htMaterialValues.get("AQty").toString();
								if(htMaterialValues.get("ACalories")!=null)
									cal = htMaterialValues.get("ACalories").toString();
							}catch(Exception e){}	%>
							<td width="21%" align="right">AfterNoon Snacks<span class="mandatory"></span></td>
							<td width="28%" align="center"><select id="anFoodItem" name="anFoodItem" onchange="getCaloriesFromDietItem1(this.value,'anQuantity','anCalories')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				try{
									Hashtable ht= util.getAfterNoonSnacksDetails();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==food){ %>    
											<option selected="true" value="<%=id%>" > <%=desc%></option>
				<%						}else{%>  
											<option value="<%=id%>" > <%=desc%></option>
				<%						}		
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
							<td width="28%" align="center"><select id="anQuantity"   name="anQuantity" onchange="calculateCaloriesFromQty(this.value,'anFoodItem','anCalories','anQuantity')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				for(int i=1;i<=6;i++){
									if(qty.equals(""))	
										qty="0";
									if(i==new Integer(qty).intValue()){ %>
										<option  selected="true" value="<%=i%>"><%=i%></option>
				<% 					}else { %> 
										<option value="<%=i%>"><%=i%></option>     
				<%					}
								}	%>
				  			</select></td>
							<td width="23%" align="center"><input  type="text" class="input_field_medium" id="anCalories"  size="11" maxlength=5 name="anCalories" value="<%=cal%>" onchange="calcTotalCalories()" onkeypress=" return validateIntegerFields(event)"/></td>
						</tr>
					</table>
					<table border=0 width="100%" id="addBut3">
						<tr >
							<td colspan="4" align="right"><input name="add3" type="button" id="add3" value="Add" onclick="addRowToAmSnacks('tab3','anFoodItem','anQuantity','anCalories',0,0,0)"/>
								<!--	 &nbsp;&nbsp;&nbsp;<input name="delete3" type=button id="delete3" value="Delete" disabled onclick="deleteRow('tab3','afterNoonCount','delete3')" /> -->
								<input type="hidden" name="afterNoonCount" id = "afterNoonCount" value="" />
							</td>
						</tr>
					</table>
					<table border=0 width="100%" id="tab4">
						<tr >
			   <%			food=0;qty="";cal="";
							try{
								if(htMaterialValues.get("LFoodItem")!=null)
									food = Integer.parseInt(htMaterialValues.get("LFoodItem").toString());
								if(htMaterialValues.get("LQty")!=null)
									qty = htMaterialValues.get("LQty").toString();
								if(htMaterialValues.get("LCalories")!=null)
									cal = htMaterialValues.get("LCalories").toString();
							}catch(Exception e){}	%>
							<td width="21%" align="right">Lunch<span class="mandatory"></span></td>
							<td width="28%" align="center"><select id="lunchFoodItem" name="lunchFoodItem" onchange="getCaloriesFromDietItem1(this.value,'lunchQuantity','lunchCalories')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<%				try{
									Hashtable ht= util.getLunchFoodDetails();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==food){ %>    
											<option selected="true" value="<%=id%>" > <%=desc%></option>
				<%						}else{%>  
											<option value="<%=id%>" > <%=desc%></option>
				<%						}		
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
							<td width="28%" align="center"><select id="lunchQuantity" name="lunchQuantity" onchange="calculateCaloriesFromQty(this.value,'lunchFoodItem','lunchCalories','lunchQuantity')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				for(int i=1;i<=6;i++){
									if(qty.equals(""))	
										qty="0";
									if(i==new Integer(qty).intValue()){ %>
										<option  selected="true" value="<%=i%>"><%=i%></option>
				<% 					}else { %> 
										<option value="<%=i%>"><%=i%></option>     
				<%					}
								}	%>
				  			</select></td>
							<td width="23%" align="center"><input type="text" class="input_field_medium" id="lunchCalories"  size="11" maxlength=5 name="lunchCalories" value="<%=cal%>" onchange="calcTotalCalories()" onkeypress=" return validateIntegerFields(event)"/></td>
						</tr>
					</table>
					<table border=0 width="100%" id="addBut4">
						<tr >
							<td colspan="4" align=right><input name="add4" type="button" id="add4" value="Add" onclick="addRowToAmSnacks('tab4','lunchFoodItem','lunchQuantity','lunchCalories',0,0,0)"/>
								<!--	&nbsp;&nbsp;&nbsp;<input name="delete4" type=button id="delete4" value="Delete" disabled onclick="deleteRow('tab4','lunchCount','delete4')" /> -->
								<input type="hidden" name="lunchCount" id = "lunchCount" value="" />
							</td>
						</tr>
					</table>
					<table border=0  width="100%" id="tab5">
						<tr>
				<%			food=0;qty="";cal="";
							try{
								if(htMaterialValues.get("EFoodItem")!=null)
									food = Integer.parseInt(htMaterialValues.get("EFoodItem").toString());
								if(htMaterialValues.get("EQty")!=null)
									qty = htMaterialValues.get("EQty").toString();
								if(htMaterialValues.get("ECalories")!=null)
									cal = htMaterialValues.get("ECalories").toString();
							}catch(Exception e){}		%>
							<td width="21%" align=right>Evening Snacks<span class="mandatory"></span></td>
							<td width="28%" align="center"><select id="esFoodItem" name="esFoodItem" onchange="getCaloriesFromDietItem1(this.value,'esQuantity','esCalories')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				try{
									Hashtable ht= util.getEveningSnacksDetails();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==food){ %>    
											<option selected="true" value="<%=id%>" > <%=desc%></option>
				<%						}else{	%>  
											<option value="<%=id%>" > <%=desc%></option>
				<%						}	
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
							<td width="28%" align="center"><select id="esQuantity" name="esQuantity" onchange="calculateCaloriesFromQty(this.value,'esFoodItem','esCalories','esQuantity')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				for(int i=1;i<=6;i++){
									if(qty.equals(""))	
										qty="0";
									if(i==new Integer(qty).intValue()){ %>
										<option  selected="true" value="<%=i%>"><%=i%></option>
				<% 					}else { %> 
										<option value="<%=i%>"><%=i%></option>     
				<%					}
								}	%>
							</select></td>
							<td width="23%" align="center"><input type="text" class="input_field_medium" id="esCalories"  size="11" maxlength=5 name="esCalories" value="<%=cal%>" onchange="calcTotalCalories()" onkeypress=" return validateIntegerFields(event)" /></td>
						</tr>
					</table>
					<table border=0 width="100%" id="addBut5">
						<tr >
							<td colspan="4" align=right><input name="add5" type="button" id="add5" value="Add" onclick="addRowToAmSnacks('tab5','esFoodItem','esQuantity','esCalories',0,0,0)" />
								<!--	 &nbsp;&nbsp;&nbsp;<input name="delete5" type=button id="delete5" value="Delete" disabled onclick="deleteRow('tab5','eveningCount','delete5')" /> -->
								<input type="hidden" name="eveningCount" id = "eveningCount" value="" />
							</td>
						</tr>
					</table>
					<table border=0 width="100%" id="tab6">
						<tr >
				<%  		food=0;qty="";cal="";
							try{
								if(htMaterialValues.get("DFoodItem")!=null)
									food = Integer.parseInt(htMaterialValues.get("DFoodItem").toString());
								if(htMaterialValues.get("DQty")!=null)
									qty = htMaterialValues.get("DQty").toString();
								if(htMaterialValues.get("DCalories")!=null)
									cal = htMaterialValues.get("DCalories").toString();
							}catch(Exception e){}				%>
							<td width="21%" height="24" align=right>Dinner<span class="mandatory"></span></td>
							<td width="28%" align="center"><select id="dinnerFoodItem" name="dinnerFoodItem" onchange="getCaloriesFromDietItem1(this.value,'dinnerQuantity','dinnerCalories')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				try{
									Hashtable ht= util.getDinnerFoodDetails();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id =Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==food){ %>    
											<option selected="true" value="<%=id%>" > <%=desc%></option>
				<%						}else{%>  
											<option value="<%=id%>" > <%=desc%></option>
				<%						}		
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
							<td width="28%" align="center"><select id="dinnerQuantity" name="dinnerQuantity" onchange="calculateCaloriesFromQty(this.value,'dinnerFoodItem','dinnerCalories','dinnerQuantity')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
				<% 				for(int i=1;i<=6;i++){
									if(qty.equals(""))	
										qty="0";
									if(i==new Integer(qty).intValue()){ %>
										<option  selected="true" value="<%=i%>"><%=i%></option>
				<% 					}else { %> 
										<option value="<%=i%>"><%=i%></option>     
				<%					}
								}	%>
						  	</select></td>
							<td width="23%" align="center"><input  type="text" class="input_field_medium" id="dinnerCalories"  size="11" maxlength=5 name="dinnerCalories" value="<%=cal%>" onchange="calcTotalCalories()" onkeypress=" return validateIntegerFields(event)" /></td>
						</tr>
					</table>
					<table border=0 width="100%" id="addBut6">
						<tr >
							<td colspan="4" align="right"><input name="add6" type="button" id="add6" value="Add" onclick="addRowToAmSnacks('tab6','dinnerFoodItem','dinnerQuantity','dinnerCalories',0,0,0)"/>
								<!--   &nbsp;&nbsp;&nbsp;<input name="delete6" type=button id="delete6" value="Delete" disabled onclick="deleteRow('tab6','dinnerCount','delete6')" /> -->
								<input type="hidden" name="dinnerCount" id = "dinnerCount" value="" />
							</td>
						</tr>
					</table>
					<table border=0 width="100%" id="tab7">
						<tr >
				<%			food=0;qty="";cal="";
							try{
								if(htMaterialValues.get("NFoodItem")!=null)
									food =Integer.parseInt(htMaterialValues.get("NFoodItem").toString());
								if(htMaterialValues.get("NQty")!=null)
									qty = htMaterialValues.get("NQty").toString();
								if(htMaterialValues.get("NCalories")!=null)
									cal = htMaterialValues.get("NCalories").toString();
							}catch(Exception e){}	%>
							<td width="21%" align=right>Night Snacks</td>
							<td width="28%" align="center" ><select id="nsFoodItem" name="nsFoodItem" onchange="getCaloriesFromDietItem1(this.value,'nsQuantity','nsCalories')" onblur="calcTotalCalories()" class="input_field_mdropdown">
								<option value="">Select</option>
			<% 					try{
									Hashtable ht= util.getNightSnacksDetails();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==food){ %>    
											<option selected="true" value="<%=id%>" > <%=desc%></option>
			<%							}else{%>  
											<option value="<%=id%>" > <%=desc%></option>
			<%							}		
									}
								}catch(Exception ex){ex.printStackTrace();} %>
							</select></td>
							<td width="28%" align="center" ><select id="nsQuantity" name="nsQuantity" onchange="calculateCaloriesFromQty(this.value,'nsFoodItem','nsCalories','nsQuantity')" onblur="calcTotalCalories()">
								<option value="">Select</option>
			<% 					for(int i=1;i<=6;i++){
									if(qty.equals(""))	
										qty="0";
									if(i==new Integer(qty).intValue()){ %>
										<option  selected="true" value="<%=i%>"><%=i%></option>
			<% 						}else { %> 
										<option value="<%=i%>"><%=i%></option>     
			<%						}
								}%>
							</select></td>
							<td width="23%" align="center" ><input type="text" class="input_field_medium" id="nsCalories"  size="11" maxlength=5 name="nsCalories" value="<%=cal%>" onchange="calcTotalCalories()" onkeypress=" return validateIntegerFields(event)" /></td>
						</tr>
					</table>
					<table border=0 width="100%" id="addBut7">
						<tr >
							<td colspan="4" align=right><input name="add7" type="button" id="add7" value="Add" onclick="addRowToAmSnacks('tab7','nsFoodItem','nsQuantity','nsCalories',0,0,0)"/>
								<!--	&nbsp;&nbsp;&nbsp;<input name="delete7" type=button id="delete7" value="Delete" disabled onclick="deleteRow('tab7','nightCount','delete7')"> -->
								<input type="hidden" name="nightCount" id = "nightCount" value="" />
							</td>
						</tr>
					</table>
					<table width="100%" id="tab8">
						<tr >
							<td width="153" align=right> </td>
							<td width="194" >&nbsp;</td>
							<td width="205" align="right">Total Calories</td>
							<td width="158" align="right"><input  type="text" class="input_field_medium" id="totalCalories" size="11" name="totalCalories" value="<%=totCalories%>"/></td>
						</tr>
					</table>
					<table width="100%" height="29" id="footer" >
						<tr>
							<Th  align="right">
							<%  if(dietFormBean.getUpdateFlag()==false) {%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save'); return validateMaterialFields()" /> 
									<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#insertForm').validationEngine('hide');resetValues();"/>
							<%  }else {%>
									<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
									<input type="submit" name="reset" id="reset" value="Reset" onclick="removeValidations();set('reset');$('#insertForm').validationEngine('hideAll');"/>
									<input type="button" value="View Change History" onClick="viewHistory()">
							<%  }%>
							   <input type="hidden" name="dispatch" id="dispatch"/>
							   <input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</Th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>