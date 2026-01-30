function calculateDateFromAge(){
	var currMonth = new Date().getMonth()+1;
	var currYear = new Date().getFullYear();
	var currDay = new Date().getDate();
	document.getElementById("dateOfBirth").value="";
	var diff=0;
	var year=document.getElementById("ageYear").value;
	var month=document.getElementById("ageMonth").value;
	var day=document.getElementById("ageDays").value;
	var diffMonth=0;
	var diffYear=0;
	var diffDay=0;
	var count = 0;
	if(year!="" || month!="" || day!=""){
		if(year!="" && parseInt(year)!=0){               
			diffYear = currYear - year;
		}else{
			diffYear = currYear;
		}
		if(month!="" && parseInt(month)!=0){
			if(month>=12){
				alert("please enter valid month");
				document.getElementById("ageMonth").focus();
				return false;
			}
		}else
			month = 0;
		if(day!="" && parseInt(day)!=0){
			if(day>=30){
				alert("Please enter valid Date.");
				document.getElementById("ageDays").focus();
				return false;
			}
		}else
			day = 0;
		if(currMonth >= month ){
			diffMonth = currMonth - month;
			if(diffMonth==0){
			  diffMonth = 12;
			  diffYear = diffYear - 1;
			}
			if(currDay > day){
				diffDay= currDay - day;
			}
			if(currDay == day){
				diffDay = 30;
				diffMonth = diffMonth - 1;
			}
			if(currDay < day){
				diffDay = 30-day + currDay ;
				diffMonth = diffMonth - 1;
			}
			if(diffMonth == 0){
				diffYear = diffYear - 1;
				diffMonth=12;
			} 
		} 
		if(currMonth < month ){
			diffYear = diffYear - 1;
			diffMonth = 12 - month ;
			if(currDay > day){
				diffDay= currDay - day;
				diffMonth = diffMonth + 1;
			}
			if(currDay == day){
				diffDay = 30;
			//  diffMonth = diffMonth - 1;
			}
			if(currDay < day){
				diffDay = 30 - day + currDay ;
				diffMonth = diffMonth + 1;
				if(diffYear==0)
					diffMonth = diffMonth - 1;
			}
			if(diffMonth == 0){
				diffYear = diffYear - 1;
				diffMonth=12;
			} 
		}
		if(diffMonth==2){
			if(diffYear%4 ==0){
				diffDay = diffDay - 1;
				if(diffDay>29){
					diffDay = 29;
				}
			}else{
				if(diffMonth==currMonth){
					diffDay = diffDay - 2;
				}
				if(diffDay>28){
					diffDay = 28;
				}
			} 
		}
		if(diffDay<10){
			diffDay='0'+diffDay;
		}
		if(diffMonth<10){
			diffMonth='0'+diffMonth;
		}
		document.getElementById("dateOfBirth").value=diffDay+"/"+diffMonth+"/"+diffYear;
	}
	return true;
}
function calculateAge(dateOfBirth){
	var currMonth = new Date().getMonth();
	var currYear = new Date().getFullYear();
	var currDay = new Date().getDate();
	var date2 ;
	if(parseInt(dateOfBirth)==0)
		date2 = document.getElementById("dateOfBirth").value;
	else
		date2 = dateOfBirth;
	if(date2!=""){
		var dOBDay = date2.substring(0,date2.indexOf("/"));
		var dOBMonth = date2.substring(date2.indexOf("/")+1,date2.lastIndexOf("/"));
		var dOBYear = date2.substring(date2.lastIndexOf("/")+1,date2.length);
		var diffYears=0;
		var diffMonths=0;
		var diffDays=0;
		var count=0;
		var count1=0;
		var monthCount =30;
		/////////////////
		if(dOBMonth>12){
			alert("Please enter correct Month.");
			document.getElementById("dateOfBirth").focus();
			resetAgeValues();
			//return false;
			return "ID";
		}
		if(dOBDay>31){
			monthCount = 31;
			alert("Please enter correct Date.");
			document.getElementById("dateOfBirth").focus();
			resetAgeValues();
			//return false;
			return "ID";
		}
		if(dOBMonth==4 || dOBMonth==6 || dOBMonth==9 || dOBMonth==11){
			monthCount = 30;
			if(dOBDay>30){
				alert("Please enter correct Date for given month.");
				document.getElementById("dateOfBirth").focus();
				resetAgeValues();
				//return false;
				return "ID";
			}
		}
		if(dOBMonth==2){
			var leaf = parseInt(dOBYear%4);
			if(leaf==0){
				monthCount = 29;
			}else
				monthCount = 28;
			if(leaf==0 && dOBDay>29){
				alert("Please enter correct Date for leaf Year February");
				document.getElementById("dateOfBirth").focus();
				resetAgeValues();
				//return false;
				return "ID";
			}
			if(leaf!=0 && dOBDay>28){
				alert("Please enter correct Date for February");
				document.getElementById("dateOfBirth").focus();
				resetAgeValues();
				//return false;
				return "ID";
			}
		}
		///////////////////////////////////
		if(currYear>=dOBYear ){
			diffYears = currYear - dOBYear;
			if((currMonth + 1 ) >= dOBMonth){
				count = count+1;
				diffMonths = (currMonth + 1 ) - dOBMonth;
				if(diffMonths==0 && diffYears==0 )
					count1 = count1 + 1;
			}else if(diffYears!=0){
				count = count+1;
				diffMonths = (12 - dOBMonth) + (currMonth + 1);
				diffYears = diffYears - 1;
			}
			if(count!=0){
				if(currDay >= dOBDay){
					diffDays = currDay  -  dOBDay;
				}else if(count1==0) {
					diffDays = (monthCount - dOBDay) + currDay;
					if(diffMonths == 0 && dOBDay > currDay){
						diffMonths = 12 - dOBMonth + 2;
						// alert("diffMonths   -->"+diffMonths);
						diffYears = diffYears - 1; 
					}else{
						diffMonths = diffMonths - 1;
					}
				}else {
					alert("Please enter correct DOB. It should not be a future date.");
					document.getElementById("dateOfBirth").value = "";
					document.getElementById("dateOfBirth").focus();
					resetAgeValues();
					//return false;
					return "ID";
				}
			}else{
				alert("Please enter correct DOB. It should not be a future date.");
				document.getElementById("dateOfBirth").focus();
				resetAgeValues();
				//return false;
				return "ID";
			}
		}else{
			alert("Please enter correct DOB. It should not be a future date.");
			document.getElementById("dateOfBirth").value = "";
			document.getElementById("dateOfBirth").focus();
			resetAgeValues();
			//return false;
			return "ID";
		}
		document.getElementById("ageYear").value = diffYears;   
		document.getElementById("ageMonth").value = diffMonths; 
		document.getElementById("ageDays").value = diffDays; 
	}else {
	resetAgeValues();
	}
	//return true;
	return "VD";
}
function resetAgeValues(){
	document.getElementById("ageYear").value = "";   
    document.getElementById("ageMonth").value = ""; 
    document.getElementById("ageDays").value = ""; 
}
function calculateCmsFromFeets(){
	var cms = document.getElementById("height").value;
	var feet = document.getElementById("heightFeet").value;
	document.getElementById("height").value =0;
	document.getElementById("height").value =Math.round(((document.getElementById("heightInches").value)*2.54)+(feet*30.48));
}
function calculateCmsFromInches(){
	var inches = document.getElementById("heightInches").value;
	if(inches!=""){
		if(parseInt(inches)<=11){
			var cms = document.getElementById("height").value;
			document.getElementById("height").value =0;
			document.getElementById("height").value =Math.round(((document.getElementById("heightFeet").value)*30.48)+(inches*2.54)); 
		}else{
			alert("please enter Inches lessthan or equals to 11");
			document.getElementById("heightInches").focus();
		}
	}
}
function calculateFeetInchesFromCms(centimeters){
	if(parseInt(centimeters)<=303){
		var cms = centimeters;
		var value =parseInt(cms/30.48);
		var num = Math.round(cms%30.48);
		num = Math.round(num/2.54);
		if(num==12){
			num = 0;
			value = value + 1;
		}
		document.getElementById("heightFeet").value = value;
		document.getElementById("heightInches").value = num;
	}else{
		alert("Centimeters should not be more than 303");
		document.getElementById("height").value="";
	}
}
function calculatePounds(value){
	var pounds = Math.round(value*2.2);
	document.getElementById("weightPounds").value=pounds;
}
function calculateWeightinKgs(value){
	var kgs = Math.round(value/2.2);
	document.getElementById("weight").value=kgs;
}



/*function validateNumericFields(e){
var keynum;
var keychar;
var numcheck;

if(window.event){
keynum=e.keyCode;
}
else if(e.which){
keynum=e.which;
}
keychar=String.fromCharCode(keynum);
numcheck=/\d/;
return !numcheck.test(keychar);
}
function validateIntegerFields(e){
var keynum;
var keychar;
var numcheck;

if(window.event){
keynum=e.keyCode;
}
else if(e.which){
keynum=e.which;
}
keychar=String.fromCharCode(keynum);
numcheck=/\d/;
return numcheck.test(keychar);
}



function validateTime(e)
{
var validchars='1234567890.:';
var keynum;
var keychar;
var numcheck;

 if(window.event){
   keynum=e.keyCode;
  }else if(e.which){
	   keynum=e.which;
   }
  keychar=String.fromCharCode(keynum);

  if(validchars.indexOf(keychar)==-1)
   {
	  return false;
	}
	else
   {
	return true;
   }
}








function validateDateField(e)
{
var validchars='0123456789/';
var keynum;
var keychar;
var numcheck;

 if(window.event){
   keynum=e.keyCode;
  }else if(e.which){
       keynum=e.which;
   }
  keychar=String.fromCharCode(keynum);

  if(validchars.indexOf(keychar)==-1)
   {
      return false;
    }
    else
   {
    return true;
   }
}

function validateDate()
{
   var date = document.getElementById('dateOfBirth').value;
   var d = date.split("/");
   var ddsize = 0;
   var mmsize = 0;
   var yysize = 0;

   if(d[0]!=null){
    ddsize = d[0].length;
   }
   if(d[1]!=null){
    mmsize = d[1].length;
   }
   if(d[2]!=null){
    yysize = d[2].length;
   }
   var dFlag = true;
   var mFlag = true;
   var yFlag = true;

   //alert(ddsize+" "+mmsize+" "+yysize);

   if(ddsize == 1 || ddsize == 2){

   }else{
      dFlag = false;
   }

   if(mmsize == 1 || mmsize == 2){

   }else{
      mFlag = false;
   }
   if(yysize==4){

   }else{
      yFlag = false;
   }

   if(dFlag==true && mFlag == true && yFlag == true){
   }else{
      alert(" Enter Date correctly ");
   }
   
}

function validateAlphaNumericCharacters(e)
{
var validchars='abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890 .-_/,';
var keynum;
var keychar;
var numcheck;

 if(window.event){
   keynum=e.keyCode;
  }else if(e.which){
       keynum=e.which;
   }
  keychar=String.fromCharCode(keynum);

  if(validchars.indexOf(keychar)==-1)
   {
      return false;
    }
    else
   {
    return true;
   }
}
function validateSpecialCharacters(e)
{
var validchars='abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ .';
var keynum;
var keychar;
var numcheck;

 if(window.event){
   keynum=e.keyCode;
  }else if(e.which){
       keynum=e.which;
   }
  keychar=String.fromCharCode(keynum);

  if(validchars.indexOf(keychar)==-1)
   {
      return false;
    }
    else
   {
    return true;
   }
}
function validatePriceFields(e)
{
var validchars='0123456789.';
var keynum;
var keychar;
var numcheck;

 if(window.event){
   keynum=e.keyCode;
  }else if(e.which){
       keynum=e.which;
   }
  keychar=String.fromCharCode(keynum);

  if(validchars.indexOf(keychar)==-1)
   {
      return false;
    }
    else
   {
    return true;
   }
}

function validateDimensionFields(e)
{
var validchars='0123456789x';
var keynum;
var keychar;
var numcheck;

 if(window.event){
   keynum=e.keyCode;
  }else if(e.which){
       keynum=e.which;
   }
  keychar=String.fromCharCode(keynum);

  if(validchars.indexOf(keychar)==-1)
   {
      return false;
    }
    else
   {
    return true;
   }
}

function calculateCmsFromFeets()
{
 var cms = document.getElementById("heightCentimetres").value;
 var feet = document.getElementById("heightFeet").value;
 document.getElementById("heightCentimetres").value =0;
 document.getElementById("heightCentimetres").value =Math.round(((document.getElementById("heightInches").value)*2.54)+(feet*30.48));
 }
function calculateCmsFromInches()
{
 var inches = document.getElementById("heightInches").value;
  if(inches!=""){
    if(parseInt(inches)<=11){
      var cms = document.getElementById("heightCentimetres").value;
 
     document.getElementById("heightCentimetres").value =0;
     document.getElementById("heightCentimetres").value =Math.round(((document.getElementById("heightFeet").value)*30.48)+(inches*2.54)); 
    }else{
	alert("please enter Inches lessthan or equals to 11");
	document.getElementById("heightInches").focus();
   }
  }
}
 
 function calculateFeetInchesFromCms(centimeters){
 
//  var cms = document.getElementById("heightCentimetres").value;
 var cms = centimeters;
  var value =parseInt(cms/30.48);
  var num = Math.round(cms%30.48);
//   alert(num);
 // if(num>=15){
  //  value = (value) - 1;
//  }

  num = Math.round(num/2.54);

  if(num==12){
    num = 0;
    value = value + 1;
  }
  document.getElementById("heightFeet").value = value;
 
  document.getElementById("heightInches").value = num;
 }
 
 function validateData(field,name){

  var previousField = document.getElementById(field).value;
  if(previousField==""){
     alert("Please enter "+name)
     document.getElementById(field).focus();
  }
 
 
 }
 function setGender(value){
var genderList = document.getElementById("gender");
var genderValue = document.getElementById("gender").value;
if(genderValue!="Intermediate"){
var title;
if(value==1001 || value==1003)
    title ="Male";
 if(value=="" || value==1005)
    title ="";
if(value==1002 || value==1004)
     title ="Female";  
for(var i=0;i<genderList.options.length;i++){
   if(genderList.options[i].value==title){
    genderList.options[i].selected = true;
   }
  }
 }
}
 function setTitle(value){
var titleList = document.getElementById("title");
var titleValue = document.getElementById("title").value;

if(titleValue!=1005){
var title;
if(value=="Male")
    title =1001;
else if(value=="")
    title ="";
else if(value=="Intermediate")
    title ="";
else
    title =1004;  
for(var i=0;i<titleList.options.length;i++){
   if(titleList.options[i].value==title){
    titleList.options[i].selected = true;
   }
  }
 }
}
function setEmpDetails(value){
 if(value=='Hospital Employee'){
   
    document.getElementById('isHospitalEmployee').checked = true;
     visibility(true);
   }else{
   document.getElementById('isHospitalEmployee').checked = false;
   visibility(false);
   }
} 
function calculateAge(dateOfBirth){
var currMonth = new Date().getMonth();
var currYear = new Date().getFullYear();
var currDay = new Date().getDate();
var date2 ;
if(parseInt(dateOfBirth)==0)
 date2 = document.getElementById("dateOfBirth").value;
 else
 date2 = dateOfBirth;
if(date2!=""){
var dOBDay = date2.substring(0,date2.indexOf("/"));
var dOBMonth = date2.substring(date2.indexOf("/")+1,date2.lastIndexOf("/"));
var dOBYear = date2.substring(date2.lastIndexOf("/")+1,date2.length);
var diffYears=0;
var diffMonths=0;
var diffDays=0;
var count=0;
var count1=0;
var monthCount =30;
/////////////////
if(dOBMonth>12){
   alert("Please enter correct Month.");
  document.getElementById("dateOfBirth").focus();
  resetAgeValues();
 //return false;
 return "ID";
}
if(dOBDay>31){
   monthCount = 31;
   alert("Please enter correct Date.");
   document.getElementById("dateOfBirth").focus();
   resetAgeValues();
	//return false;
   return "ID";

}
if(dOBMonth==4 || dOBMonth==6 || dOBMonth==9 || dOBMonth==11){
   monthCount = 30;
  if(dOBDay>30){
   alert("Please enter correct Date for given month.");
   document.getElementById("dateOfBirth").focus();
   resetAgeValues();
	//return false;
   return "ID";

}
}
if(dOBMonth==2){
   
  var leaf = parseInt(dOBYear%4);
 
  if(leaf==0){
     monthCount = 29;
   }else
      monthCount = 28;
  if(leaf==0 && dOBDay>29){
       
      alert("Please enter correct Date for leaf Year February");
      document.getElementById("dateOfBirth").focus();
      resetAgeValues();
 	 //return false;
     return "ID";
   }
   if(leaf!=0 && dOBDay>28){
      alert("Please enter correct Date for February");
      document.getElementById("dateOfBirth").focus();
      resetAgeValues();
 	 //return false;
     return "ID";
   }
}
///////////////////////////////////

if(currYear>=dOBYear ){
  diffYears = currYear - dOBYear;
  if((currMonth + 1 ) >= dOBMonth){
     count = count+1;
     diffMonths = (currMonth + 1 ) - dOBMonth;
     if(diffMonths==0 && diffYears==0 )
          count1 = count1 + 1;
    }else if(diffYears!=0){
      count = count+1;
      diffMonths = (12 - dOBMonth) + (currMonth + 1);
      diffYears = diffYears - 1;
    }
   if(count!=0){
     if(currDay >= dOBDay){
        diffDays = currDay  -  dOBDay;
      }else if(count1==0) {
            diffDays = (monthCount - dOBDay) + currDay;
     
          if(diffMonths == 0 && dOBDay > currDay){
              
              diffMonths = 12 - dOBMonth + 2;
               // alert("diffMonths   -->"+diffMonths);
              diffYears = diffYears - 1; 
           }else{
           
                diffMonths = diffMonths - 1;
           }
       }else {
         alert("Please enter correct DOB. It should not be a future date.");
         document.getElementById("dateOfBirth").value = "";
         document.getElementById("dateOfBirth").focus();
         resetAgeValues();
		 //return false;
		 return "ID";
         }
   }else{
      alert("Please enter correct DOB. It should not be a future date.");
      document.getElementById("dateOfBirth").focus();
      resetAgeValues();
	   //return false;
		 return "ID";
      }
 }else{
    alert("Please enter correct DOB. It should not be a future date.");
    document.getElementById("dateOfBirth").value = "";
    document.getElementById("dateOfBirth").focus();
    resetAgeValues();
	 //return false;
		 return "ID";
    }
  document.getElementById("ageYear").value = diffYears;   
  document.getElementById("ageMonth").value = diffMonths; 
  document.getElementById("ageDays").value = diffDays; 
 

 }else {
   
   resetAgeValues();
 }
 //return true;
  return "VD";
 
}






function resetAgeValues(){
   document.getElementById("ageYear").value = "";   
    document.getElementById("ageMonth").value = ""; 
    document.getElementById("ageDays").value = ""; 


}






function refreshFields(value){

 personal.refresh.click();
}

function disableRefreshTable(){

  document.getElementById('refreshMandatory').style.visibility="hidden";
  
}
function fillAddressDetails(value,to,from){
 if(value==true){
    document.getElementById(to+"HouseNo").value=document.getElementById(from+"HouseNo").value;
	document.getElementById(to+"Street").value=document.getElementById(from+"Street").value;
	document.getElementById(to+"City").value=document.getElementById(from+"City").value;
	var caCountries = document.getElementById(from+"Country");
	var value = caCountries.options[caCountries.selectedIndex].value;
	
	document.getElementById(to+"Country").options[caCountries.selectedIndex].selected = true;
	
	var caStates = document.getElementById(from+"State");
	var stateValue = caStates.options[caStates.selectedIndex].text;
	getStatesandSelect(value,to+'State',stateValue);
	
	document.getElementById(to+"PinCode").value=document.getElementById(from+"PinCode").value;
	document.getElementById(to+"PhoneNum").value=document.getElementById(from+"PhoneNum").value;
 }else {
   document.getElementById(to+"HouseNo").value="";
   document.getElementById(to+"Street").value="";
   document.getElementById(to+"City").value="";
   document.getElementById(to+"PinCode").value="";
   document.getElementById(to+"PhoneNum").value="";
   document.getElementById(to+"Country").options[0].selected = true;
   document.getElementById(to+"State").options[0].selected = true;
 }
   
 }

function fillTemporaryAddressFromCA(flag){
 if(flag==true)
    document.getElementById("taCopyFromPA").checked = false;  
 
    fillAddressDetails(flag,'temporary','correspondence');

} 
function fillTemporaryAddressFromPA(flag){
 if(flag==true){
    document.getElementById("taCopyFromCA").checked = false;
   }
    fillAddressDetails(flag,'temporary','permanent');
 
} 
function fillNextToKinAddressFromCA(flag){
 if(flag==true){
    document.getElementById("kaCopyFromPA").checked = false;
    document.getElementById("kaCopyFromTA").checked = false;
  }
   fillAddressDetails(flag,'nextToKeen','correspondence');
}
function fillNextToKinAddressFromPA(flag){
 if(flag==true){
    document.getElementById("kaCopyFromCA").checked = false;
    document.getElementById("kaCopyFromTA").checked = false;
   }
    fillAddressDetails(flag,'nextToKeen','permanent');
}
function fillNextToKinAddressFromTA(flag){
 if(flag==true){
    document.getElementById("kaCopyFromPA").checked = false;
    document.getElementById("kaCopyFromCA").checked = false;
   }
  fillAddressDetails(flag,'nextToKeen','temporary');
}

function emailcheck(str) {

var at="@"
var dot="."
var lat=str.indexOf(at)
var lstr=str.length
var ldot=str.indexOf(dot)
if (str.indexOf(at)==-1){
alert("Invalid E-mail ID")
return false
}

if (str.indexOf(at)==-1 || str.indexOf(at)==0 || str.indexOf(at)==lstr){
alert("Invalid E-mail ID")
return false
}

if (str.indexOf(dot)==-1 || str.indexOf(dot)==0 || str.indexOf(dot)==lstr){
alert("Invalid E-mail ID")
return false
}

if (str.indexOf(at,(lat+1))!=-1){
alert("Invalid E-mail ID")
return false
}

if (str.substring(lat-1,lat)==dot || str.substring(lat+1,lat+2)==dot){
alert("Invalid E-mail ID")
return false
}

if (str.indexOf(dot,(lat+2))==-1){
alert("Invalid E-mail ID")
return false
}

if (str.indexOf(" ")!=-1){
alert("Invalid E-mail ID")
return false
}
return true 
}


function calculatePounds(value){
  var pounds = Math.round(value*2.2);
  document.getElementById("weightPounds").value=pounds;
}

function calculateWeightinKgs(value){
  var kgs = Math.round(value/2.2);
  document.getElementById("weightKgs").value=kgs;

}

function calculateDateFromAge(){
var currMonth = new Date().getMonth()+1;
var currYear = new Date().getFullYear();
var currDay = new Date().getDate();
document.getElementById("dateOfBirth").value="";
var diff=0;
var year=document.getElementById("ageYear").value;
var month=document.getElementById("ageMonth").value;
var day=document.getElementById("ageDays").value;
var diffMonth=0;
var diffYear=0;
var diffDay=0;
 var count = 0;
if(year!="" || month!="" || day!=""){
  if(year!="" && parseInt(year)!=0){               
      diffYear = currYear - year;
   }else{
      diffYear = currYear;
   }
   
  if(month!="" && parseInt(month)!=0){
    if(month>=12){
        alert("please enter valid month");
        document.getElementById("ageMonth").focus();
        return false;
     }
    }else
       month = 0;
    if(day!="" && parseInt(day)!=0){
       if(day>=30){
         alert("Please enter valid Date.");
         document.getElementById("ageDays").focus();
	     return false;
        }
     }else
         day = 0;
    
     if(currMonth >= month ){
        diffMonth = currMonth - month;
        if(diffMonth==0){
          diffMonth = 12;
          diffYear = diffYear - 1;
          }
       
       if(currDay > day){
          diffDay= currDay - day;
         
        }
        if(currDay == day){

           diffDay = 30;
           diffMonth = diffMonth - 1;
        }
       if(currDay < day){
          diffDay = 30-day + currDay ;
         diffMonth = diffMonth - 1;
        }
       if(diffMonth == 0){
           diffYear = diffYear - 1;
           diffMonth=12;
        } 
      } 
      if(currMonth < month ){
      diffYear = diffYear - 1;

        diffMonth = 12 - month ;
       if(currDay > day){
          diffDay= currDay - day;
         diffMonth = diffMonth + 1;
        }
        if(currDay == day){

           diffDay = 30;
         //  diffMonth = diffMonth - 1;
        }
       if(currDay < day){
          diffDay = 30 - day + currDay ;
           diffMonth = diffMonth + 1;

         if(diffYear==0)
          diffMonth = diffMonth - 1;
        }
      

       if(diffMonth == 0){
           diffYear = diffYear - 1;
           diffMonth=12;
        } 
     }
     
    if(diffMonth==2){
       if(diffYear%4 ==0){
             diffDay = diffDay - 1;
           if(diffDay>29){
               diffDay = 29;
            }
        }else{
             if(diffMonth==currMonth){
               diffDay = diffDay - 2;

               }
               if(diffDay>28){
               diffDay = 28;
            }

           } 
    } 

   document.getElementById("dateOfBirth").value=diffDay+"/"+diffMonth+"/"+diffYear;
 }
 return true;
}



function searchcalculateAge(dateOfBirth){
var currMonth = new Date().getMonth();
var currYear = new Date().getFullYear();
var currDay = new Date().getDate();
var date2 ;
if(parseInt(dateOfBirth)==0)
 date2 = document.getElementById("dateOfBirth").value;
 else
 date2 = dateOfBirth;
if(date2!=""){
var dOBDay = date2.substring(0,date2.indexOf("/"));
var dOBMonth = date2.substring(date2.indexOf("/")+1,date2.lastIndexOf("/"));
var dOBYear = date2.substring(date2.lastIndexOf("/")+1,date2.length);
var diffYears=0;
var diffMonths=0;
var diffDays=0;
var count=0;
var count1=0;
var monthCount =30;
/////////////////
if(dOBMonth>12){
   alert("Please enter correct Month.");
  document.getElementById("dateOfBirth").focus();
  resetAgeValues();
 //return false;
 return "ID";
}
if(dOBDay>31){
   monthCount = 31;
   alert("Please enter correct Date.");
   document.getElementById("dateOfBirth").focus();
   resetAgeValues();
	//return false;
   return "ID";

}
if(dOBMonth==4 || dOBMonth==6 || dOBMonth==9 || dOBMonth==11){
   monthCount = 30;
  if(dOBDay>30){
   alert("Please enter correct Date for given month.");
   document.getElementById("dateOfBirth").focus();
   resetAgeValues();
	//return false;
   return "ID";

}
}
if(dOBMonth==2){
   
  var leaf = parseInt(dOBYear%4);
 
  if(leaf==0){
     monthCount = 29;
   }else
      monthCount = 28;
  if(leaf==0 && dOBDay>29){
       
      alert("Please enter correct Date for leaf Year February");
      document.getElementById("dateOfBirth").focus();
      resetAgeValues();
 	 //return false;
     return "ID";
   }
   if(leaf!=0 && dOBDay>28){
      alert("Please enter correct Date for February");
      document.getElementById("dateOfBirth").focus();
      resetAgeValues();
 	 //return false;
     return "ID";
   }
}
///////////////////////////////////

if(currYear>=dOBYear ){
  diffYears = currYear - dOBYear;
  if((currMonth + 1 ) >= dOBMonth){
     count = count+1;
     diffMonths = (currMonth + 1 ) - dOBMonth;
     if(diffMonths==0 && diffYears==0 )
          count1 = count1 + 1;
    }else if(diffYears!=0){
      count = count+1;
      diffMonths = (12 - dOBMonth) + (currMonth + 1);
      diffYears = diffYears - 1;
    }
   if(count!=0){
     if(currDay >= dOBDay){
        diffDays = currDay  -  dOBDay;
      }else if(count1==0) {
            diffDays = (monthCount - dOBDay) + currDay;
     
          if(diffMonths == 0 && dOBDay > currDay){
              diffMonths = dOBMonth;
              diffYears = diffYears - 1; 
           }else{
           
                diffMonths = diffMonths - 1;
           }
       }else {
         alert("Please enter correct DOB. It should not be a future date.");
         document.getElementById("dateOfBirth").focus();
         resetAgeValues();
		 //return false;
		 return "ID";
         }
   }else{
      alert("Please enter correct DOB. It should not be a future date.");
      document.getElementById("dateOfBirth").focus();
      resetAgeValues();
	   //return false;
		 return "ID";
      }
 }else{
    alert("Please enter correct DOB. It should not be a future date.");
    document.getElementById("dateOfBirth").focus();
    resetAgeValues();
	 //return false;
		 return "ID";
    }
 

 }
 //return true;
  return "VD";
 
}


function validateEmail(){
var emailID=document.getElementById("emailId").value;
if(emailID.length>0){
if(emailcheck(emailID)==false){
document.getElementById("emailId").focus()
return false
}
}
return true
}
 function validPinCode(value,fieldName){
  if(value!==""){
  if(value.length!=6){
   alert("Please enter 6 digit pinCode");
  document.getElementById(fieldName).focus();
   return "Invalid";
  }
  }
   return "Valid"; 
 }
 function validateMobileFields(value){
 if(value!=""){
 var startDigit = value.substring(0,1);
  if(startDigit==0){
   if(value.length!=11){
     alert("Please enter 11 digit Mobile number starting with '0' ");
     document.getElementById("mobile").focus();
    }
   }else {
        alert("Please enter 11 digit Mobile number Starting with '0' ");
       document.getElementById("mobile").focus();
   } 
  }
 }
 
 function PaymentModeInfo(modeOfPayment){
 /* var mode = modeOfPayment;
 if(mode=="Credit Card" ||mode=="Debit Card"  ){
      document.getElementById('creditCard').style.visibility="visible";
      document.getElementById('free').style.visibility="visible";
 }else if(mode=="Cash") {
      document.getElementById('creditCard').style.visibility="hidden";
      document.getElementById('free').style.visibility="visible";
 }else {
       document.getElementById('free').style.visibility="hidden";
      document.getElementById('creditCard').style.visibility="hidden";
 }
  
   personal.refresh.click(); */
/*}

function validateCardNo(value){
if(value!="" && value!="0"){
if(value.length!=16){
  alert("Please enter 16 digit card number");
  document.getElementById("cardNo").focus();
  }
  }
}
function validateApprovalNo(value){

if(value.length!=12){
  alert("Please enter 12 digit Approval number");
  document.getElementById("approvalNo").focus();
  }

}
function validateFields(){

  var type = document.getElementsByName("patientType");
  
  var value ="";
  for(var i =0 ; i< type.length ; i++){
    if(type[i].checked){
      value = type[i].value;
      }
    } 

  var category = document.getElementById("category").value;
    var title = document.getElementById("title").value;
  var firstName1 = document.getElementById("firstName").value;
  var lastName = document.getElementById("lastName").value;
  var dateOfBirth = document.getElementById("dateOfBirth").value;
  
  var gender = document.getElementById("gender").value;
 /* var nextKinName = document.getElementById("nextToKeenNameOfContactPerson").value;
  var nextKinRel = document.getElementById("nextToKeenRelationship").value; */
  /*var nationality = document.getElementById("nationality").value;
  var language = document.getElementById("language").value;
 
 
  var houseNo = document.getElementById("correspondenceHouseNo").value;
  var location = document.getElementById("correspondenceStreet").value;
  var city = document.getElementById("correspondenceCity").value;
  var state = document.getElementById("correspondenceState").value;
  var country = document.getElementById("correspondenceCountry").value;
  
  var corrPin = document.getElementById("correspondencePinCode").value;
  var permPin = document.getElementById("permanentPinCode").value;
  var tempPin = document.getElementById("temporaryPinCode").value;
  var kinPin = document.getElementById("nextToKeenPinCode").value;
    var mobile = document.getElementById("mobile").value;
  
  
/* var empId = document.getElementById("employeeId").value;
   var amount = document.getElementById("registrationFee").value; */
   
  /*var payMode = document.getElementsByName("paymentMode");
  
  var modeValue ="";
  for(var i =0 ; i< payMode.length ; i++){
    if(payMode[i].checked){
      modeValue = payMode[i].value;
      }
    }  

 if(value!=1002){
  if(category==""){
      alert("Please Select Category");
       document.getElementById("category").focus();
        return false;
  }
  
  if(title==""){
       alert("Please Select Title");
         document.getElementById("title").focus();
          return false;
   }
   
   if(firstName1==""){
    alert("Please Enter First Name");
     document.getElementById("firstName").focus();
      return false;
  }
  
  
  if(lastName==""){
    alert("Please Enter Last Name");
      document.getElementById("lastName").focus();
       return false;
  }
  
  if(dateOfBirth=="") { 
    alert("Please Enter Date Of Birth");
     document.getElementById("dateOfBirth").focus();
     return false;
  }else{
		var myFlag = calculateAge('0');
		 if (myFlag == "ID")
		 	return false;
		
			
	}
		
	if(gender==""){
    alert("Please Select Gender");
      document.getElementById("gender").focus();
       return false;
   }
   
   if(nationality==""){
     alert("Please Select Nationality");
       document.getElementById("nationality").focus();
        return false;
   }
   
   if(language==""){
      alert("Please Select Language");
        document.getElementById("language").focus();
         return false;
   }
  
 /*  if(nextKinName==""){
     alert("Please enter Kin Name");
       document.getElementById("nextToKeenNameOfContactPerson").focus();
        return false;
   }
   
   if(nextKinRel==""){
      alert("Please Select Kin Relation");
        document.getElementById("nextToKeenRelationship").focus();
         return false;
   } */
   
   /*if(houseNo=="") { 
    alert("Please Enter Correspondence HouseNo");
      document.getElementById("correspondenceHouseNo").focus();
       return false;
  }
  
  if(location==""){
    alert("Please Enter Correspondence Location");
      document.getElementById("correspondenceStreet").focus();
       return false;
  }
  
  if(city=="") { 
    alert("Please Enter Correspondence City");
      document.getElementById("correspondenceCity").focus();
       return false;
  }
  
  if(country=="") { 
    alert("Please Select Correspondence Country");
      document.getElementById("correspondenceCountry").focus();
      return false;
  }
  
  if(state=="") { 
    alert("Please Select Correspondence State");
      document.getElementById("correspondenceState").focus();
      return false;
  }
  if(corrPin!=""){
	var flag = validPinCode(corrPin,'correspondencePinCode');
	if(flag=="Invalid")
	  return false;
  } 
   if(permPin!=""){
	 var flag = validPinCode(permPin,'permanentPinCode');
	 if(flag=="Invalid")
	  return false;
  }
   if(tempPin!=""){
	var flag = validPinCode(tempPin,'temporaryPinCode');
	if(flag=="Invalid")
	  return false;
  } 
   if(kinPin!=""){
	 var flag = validPinCode(kinPin,'nextToKeenPinCode');
	 if(flag=="Invalid")
	  return false;
  }
  
  if(category==1001){
     var employeeId = document.getElementById("employeeId").value;
      var employeeDesignation = document.getElementById("employeeDesignation").value;
        var empployeeRelationship = document.getElementById("empployeeRelationship").value;
    if(employeeId=="0" || employeeId==""){
     alert("Please enter Employee ID");
       document.getElementById("employeeId").focus();
        return false;
   }
    if(employeeDesignation==""){
     alert("Please enter Emplyoee Designation");
       document.getElementById("employeeDesignation").focus();
        return false;
   }
   if(empployeeRelationship==""){
     alert("Please Select Emplyoee Relationship");
       document.getElementById("empployeeRelationship").focus();
        return false;
   }
  
  
  }
 
  if(modeValue=="Debit Card" || modeValue=="Credit Card"){
     var cardHolderName = document.getElementById("cardHolderName").value;
      var cardNo = document.getElementById("cardNo").value;
     var approvalNo = document.getElementById("approvalNo").value;
   if(cardHolderName==""){
     alert("Please enter Card Holder Name");
       document.getElementById("cardHolderName").focus();
        return false;
   }
    if(cardNo=="0" || cardNo==""){
     alert("Please enter Card No");
       document.getElementById("cardNo").focus();
        return false;
   }
   if(approvalNo=="0" || approvalNo==""){
     alert("Please enter Approval Number");
       document.getElementById("approvalNo").focus();
        return false;
   }
   if(approvalNo.length!=12){
       alert("Please enter 12 digit Approval number");
         document.getElementById("approvalNo").focus();
         return false;
  }
  
  }
  
 }else{
       if(category==""){
        alert("Please Select Category");
        document.getElementById("category").focus();
        return false;
      }  
        
      if(gender==""){
        alert("Please Select Gender");
        document.getElementById("gender").focus();
        return false;
      }

   }
 return true;
}


////////////////////////////////////////////////////////////////////////




var previousIndex = 0;
// This function is used to define if the browser supports the needed
// features
function hasSupport() {

  if (typeof hasSupport.support != "undefined")
    return hasSupport.support;
  
  var ie55 = /msie 5\.[56789]/i.test( navigator.userAgent );
  
  hasSupport.support = ( typeof document.implementation != "undefined" &&
      document.implementation.hasFeature( "html", "1.0" ) || ie55 )
      
  // IE55 has a serious DOM1 bug... Patch it!
  if ( ie55 ) {
    document._getElementsByTagName = document.getElementsByTagName;
    document.getElementsByTagName = function ( sTagName ) {
      if ( sTagName == "*" )
        return document.all;
      else
        return document._getElementsByTagName( sTagName );
    };
  }

  return hasSupport.support;
}

///////////////////////////////////////////////////////////////////////////////////
// The constructor for tab panes
//
// el : HTMLElement    The html element used to represent the tab pane
// bUseCookie : Boolean  Optional. Default is true. Used to determine whether to us
//            persistance using cookies or not
//
function WebFXTabPane( el, bUseCookie ) {
  if ( !hasSupport() || el == null ) return;
  
  this.element = el;
  this.element.tabPane = this;
  this.pages = [];
  this.selectedIndex = null;
  this.useCookie = bUseCookie != null ? bUseCookie : true;
  
  // add class name tag to class name
  this.element.className = this.classNameTag + " " + this.element.className;
  
  // add tab row
  this.tabRow = document.createElement( "div" );
  this.tabRow.className = "tab-row";
  el.insertBefore( this.tabRow, el.firstChild );

  var tabIndex = 0;
  if ( this.useCookie ) {
    tabIndex = Number( WebFXTabPane.getCookie( "webfxtab_" + this.element.id ) );
    if ( isNaN( tabIndex ) )
      tabIndex = 0;
  }
  this.selectedIndex = tabIndex;
  previousIndex = this.selectedIndex;
  // loop through child nodes and add them
  var cs = el.childNodes;
  var n;
  for (var i = 0; i < cs.length; i++) {
    if (cs[i].nodeType == 1 && cs[i].className == "tab-page") {
      this.addTabPage( cs[i] );
    }
  }
}

WebFXTabPane.prototype.classNameTag = "dynamic-tab-pane-control";

WebFXTabPane.prototype.setSelectedIndex = function ( n ) {
  if (this.selectedIndex != n) {
    if (this.selectedIndex != null && this.pages[ this.selectedIndex ] != null )
      this.pages[ this.selectedIndex ].hide();
    this.selectedIndex = n;
    this.pages[ this.selectedIndex ].show();
    
    if ( this.useCookie )
      WebFXTabPane.setCookie( "webfxtab_" + this.element.id, n );  // session cookie
  }
};
  
WebFXTabPane.prototype.getSelectedIndex = function () {
  return this.selectedIndex;
};
  
WebFXTabPane.prototype.addTabPage = function ( oElement ) {
  if ( !hasSupport() ) return;
  
  if ( oElement.tabPage == this )  // already added
    return oElement.tabPage;

  var n = this.pages.length;
  var tp = this.pages[n] = new WebFXTabPage( oElement, this, n );
  tp.tabPane = this;
  
  // move the tab out of the box
  this.tabRow.appendChild( tp.tab );
      
  if ( n == this.selectedIndex )
    tp.show();
  else
    tp.hide();
    
  return tp;
};
  
WebFXTabPane.prototype.dispose = function () {
  this.element.tabPane = null;
  this.element = null;    
  this.tabRow = null;
  
  for (var i = 0; i < this.pages.length; i++) {
    this.pages[i].dispose();
    this.pages[i] = null;
  }
  this.pages = null;
};



// Cookie handling
WebFXTabPane.setCookie = function ( sName, sValue, nDays ) {
  var expires = "";
  if ( nDays ) {
    var d = new Date();
    d.setTime( d.getTime() + nDays * 24 * 60 * 60 * 1000 );
    expires = "; expires=" + d.toGMTString();
  }

  document.cookie = sName + "=" + sValue + expires + "; path=/";
};

WebFXTabPane.getCookie = function (sName) {
  var re = new RegExp( "(\;|^)[^;]*(" + sName + ")\=([^;]*)(;|$)" );
  var res = re.exec( document.cookie );
  return res != null ? res[3] : null;
};

WebFXTabPane.removeCookie = function ( name ) {
  setCookie( name, "", -1 );
};








///////////////////////////////////////////////////////////////////////////////////
// The constructor for tab pages. This one should not be used.
// Use WebFXTabPage.addTabPage instead
//
// el : HTMLElement      The html element used to represent the tab pane
// tabPane : WebFXTabPane  The parent tab pane
// nindex :  Number      The index of the page in the parent pane page array
//
function WebFXTabPage( el, tabPane, nIndex ) {
  if ( !hasSupport() || el == null ) return;
  
  this.element = el;
  this.element.tabPage = this;
  this.index = nIndex;
  
  var cs = el.childNodes;
  for (var i = 0; i < cs.length; i++) {
    if (cs[i].nodeType == 1 && cs[i].className == "tab") {
      this.tab = cs[i];
      break;
    }
  }
  
  // insert a tag around content to support keyboard navigation
  
  
  var a = document.createElement( "A" );
  this.aElement = a;
  a.href = "#";
  a.onclick = function () { return false; };
  while ( this.tab.hasChildNodes() )
  a.appendChild( this.tab.firstChild );
 this.tab.appendChild( a );
 // hook up events, using DOM0
  var oThis = this;
  this.tab.onclick = function () { oThis.select(); };
  this.tab.onmouseover = function () { WebFXTabPage.tabOver( oThis ); };
  this.tab.onmouseout = function () { WebFXTabPage.tabOut( oThis ); };
}

WebFXTabPage.prototype.show = function () {
  var el = this.tab;
  var s = el.className + " selected";
  s = s.replace(/ +/g, " ");
  el.className = s;
  
  this.element.style.display = "block";
};

WebFXTabPage.prototype.hide = function () {
  var el = this.tab;
  var s = el.className;
  s = s.replace(/ selected/g, "");
  el.className = s;

  this.element.style.display = "none";
};
  var changeState=0;
  var nextTabIndex = 0;
WebFXTabPage.prototype.select = function () {
      nextTabIndex = this.index;
      validateAllFields(); 
      if(changeState==0){
        previousIndex = this.index;
       this.tabPane.setSelectedIndex( this.index ); 
    }
};

 function validateAllFields(){
  changeState=0;
 
  var type = document.getElementsByName("patientType");
  var value ="";
  for(var i =0 ; i<type.length ; i++){
    if(type[i].checked){
      value = type[i].value;
      }
    } 
  if(nextTabIndex!=0){  
   if(value=="General"){  
    if(previousIndex==1  ){
 
       var fName = document.getElementById("firstName").value;
       var lName = document.getElementById("lastName").value;
       var dob = document.getElementById("dateOfBirth").value;
       var gen = document.getElementById("gender").value;
       var nation = document.getElementById("nationality").value;
       var lang = document.getElementById("language").value;
      if(fName==""){
         alert("Please Enter First Name");
         changeState=1;
         document.getElementById("firstName").focus();
       }else if(lName==""){
          alert("Please Enter Last Name");
         changeState=1;
         document.getElementById("lastName").focus();
       }else if(dob==""){
           alert("Please Enter Date Of Birth");
         changeState=1;
         document.getElementById("dateOfBirth").focus();
        }else if(gen==""){
           alert("Please Select Gender");
         changeState=1;
         document.getElementById("gender").focus();
        }else if(nation==""){
           alert("Please Select Nationality");
         changeState=1;
         document.getElementById("nationality").focus();
        }else if(lang==""){
           alert("Please Select Language");
         changeState=1;
         document.getElementById("language").focus();
        }
    }
    else if(previousIndex==2){
    
        var houseNo = document.getElementById("correspondenceHouseNo").value;
        var location = document.getElementById("correspondenceStreet").value;
        var country = document.getElementById("correspondenceCountry").value;
       if(houseNo=="") { 
          alert("Please Enter Correspondence HouseNo");
          changeState=1;
          document.getElementById("correspondenceHouseNo").focus();
      } else if(location==""){
         alert("Please Enter Correspondence Location");
         changeState=1;
         document.getElementById("correspondenceStreet").focus();
      }else if(country=="") { 
         alert("Please Select Correspondence Country");
        changeState=1;
         document.getElementById("correspondenceCountry").focus();
       }
     } 
     else if(previousIndex==3){
         var category = document.getElementById("category").value;
         var empId = document.getElementById("employeeId").value;
         var empStatus= document.getElementById("employeeStatus").value;
         var  empDes = document.getElementById("employeeDesignation").value;
         var  empRel = document.getElementById("empployeeRelationship").value;
         if(category=="Hospital Employee" && empId==""){
           alert("Please Enter Employee Id");
            changeState=1;
            document.getElementById("employeeId").focus();
        }else if(category=="Hospital Employee" && empDes==""){
           alert("Please Enter Employee Designation");
           changeState=1;
           document.getElementById("employeeDesignation").focus();
        }else if(category=="Hospital Employee" && empStatus==""){
           alert("Please Select Employee Status");
           changeState=1;
           document.getElementById("employeeStatus").focus();
        }else if(category=="Hospital Employee" && empRel==""){
           alert("Please Select Employee Relationship");
           changeState=1;
          document.getElementById("empployeeRelationship").focus();
        }
      } 
      else if(previousIndex==4){
         var mode = document.getElementsByName("paymentMode");
			  var value;
			  for(var i =0 ; i<mode.length ; i++){
			    if(mode[i].checked){
			      value = mode[i].value;
			      }
			    } 
		  if(value=="Debit Card" || value=="Credit Card"){	 
		    var cardNo = document.getElementById("cardNo").value;
           var cardHolderName = document.getElementById("cardHolderName").value;    
           if(cardHolderName==""){
              alert("Please Enter Card Holder Name");
              changeState=1;
              document.getElementById("cardHolderName").focus();
          }else if(cardNo==""){
             alert("Please Enter Card Number");
             changeState=1;
            document.getElementById("cardNo").focus();
          }
         }
      } 
       else{
       changeState=0;
       }
     } 
    }  
  }
WebFXTabPage.prototype.dispose = function () {
  this.aElement.onclick = null;
  this.aElement = null;
  this.element.tabPage = null;
  this.tab.onclick = null;
  this.tab.onmouseover = null;
  this.tab.onmouseout = null;
  this.tab = null;
  this.tabPane = null;
  this.element = null;
};

WebFXTabPage.tabOver = function ( tabpage ) {
  var el = tabpage.tab;
  var s = el.className + " hover";
  s = s.replace(/ +/g, " ");
  el.className = s;
};

WebFXTabPage.tabOut = function ( tabpage ) {
  var el = tabpage.tab;
  var s = el.className;
  s = s.replace(/ hover/g, "");
  el.className = s;
};


// This function initializes all uninitialized tab panes and tab pages
function setupAllTabs() {
  if ( !hasSupport() ) return;

  var all = document.getElementsByTagName( "*" );
  var l = all.length;
  var tabPaneRe = /tab\-pane/;
  var tabPageRe = /tab\-page/;
  var cn, el;
  var parentTabPane;
  
  for ( var i = 0; i < l; i++ ) {
    el = all[i]
    cn = el.className;

    // no className
    if ( cn == "" ) continue;
    
    // uninitiated tab pane
    if ( tabPaneRe.test( cn ) && !el.tabPane )
      new WebFXTabPane( el );
  
    // unitiated tab page wit a valid tab pane parent
    else if ( tabPageRe.test( cn ) && !el.tabPage &&
          tabPaneRe.test( el.parentNode.className ) ) {
      el.parentNode.tabPane.addTabPage( el );      
    }
  }
}

function disposeAllTabs() {
  if ( !hasSupport() ) return;
  
  var all = document.getElementsByTagName( "*" );
  var l = all.length;
  var tabPaneRe = /tab\-pane/;
  var cn, el;
  var tabPanes = [];
  
  for ( var i = 0; i < l; i++ ) {
    el = all[i]
    cn = el.className;

    // no className
    if ( cn == "" ) continue;
    
    // tab pane
    if ( tabPaneRe.test( cn ) && el.tabPane )
      tabPanes[tabPanes.length] = el.tabPane;
  }
  
  for (var i = tabPanes.length - 1; i >= 0; i--) {
    tabPanes[i].dispose();
    tabPanes[i] = null;
  }
}


// initialization hook up

// DOM2
if ( typeof window.addEventListener != "undefined" )
  window.addEventListener( "load", setupAllTabs, false );

// IE 
else if ( typeof window.attachEvent != "undefined" ) {
  window.attachEvent( "onload", setupAllTabs );
  window.attachEvent( "onunload", disposeAllTabs );
}

else {
  if ( window.onload != null ) {
    var oldOnload = window.onload;
    window.onload = function ( e ) {
      oldOnload( e );
      setupAllTabs();
    };
  }
  else 
    window.onload = setupAllTabs;
}*/