	var fieldName;	
	var xmlHttp;
	function calculatePounds(val,field){
			var pounds = Math.round(val*2.2);
			document.getElementById(field).value=pounds;
			var tlen = document.getElementById('tblGeneral').rows.length;
			var cms = 0;   
			var age = 0;
			var DOB = 0;
			DOB = document.getElementById('dob').value;
			if(DOB != null && DOB != "") {
				age = document.getElementById("ageYear").value;
			}
			var ii =1;
			for(ii = 1; ii<tlen ; ii++){
				if(document.getElementById('height'+ii)!=null){
					if(document.getElementById('height'+ii).value!=""){
						cms = document.getElementById('height'+ii).value;
					}
				}
			}
			var gender = document.getElementById('gend').value;
			var bmr = 0;
			if(gender == "Male" && cms!=0 && val!=0){
				bmr =  66 + (13.7 * val) + (5 * cms) - (6.8 * age)
			}if(gender == "Female" && cms!=0 && val!=0){
				bmr =  655 + (9.6 * val)+ (1.8 * cms) - (4.7 * age)
			}
			document.getElementById('bmr'+(ii-1)).value = bmr.toFixed(2);
			// BMI CALCULATION
			var bmi = 0;
			if(cms!=0 && val !=0){
				bmi = val/((cms/100)*(cms/100));
			}
			document.getElementById('bmi'+(ii-1)).value = bmi.toFixed(2);
		}

		function calculateWeightinKgs(value,field){
			var kgs = Math.round(value/2.2);
			document.getElementById(field).value=kgs;
			var pounds =  value;
			var tlen = document.getElementById('tblGeneral').rows.length;
			var cms = 0;
			var age = 0;
			var DOB = 0;
			DOB = document.getElementById('dob').value;
			if(DOB != null && DOB != "") {
				age = document.getElementById("ageYear").value;
			}
			var ii =1;
			for(ii = 1; ii<tlen ; ii++){
				if(document.getElementById('height'+ii)!=null){
					if(document.getElementById('height'+ii).value!=""){
						cms = document.getElementById('height'+ii).value;
					}
				}
			}
			var gender = document.getElementById('gend').value;
			var bmr = 0;
			if(gender == "Male" && cms!=0 && pounds!=0){
				bmr = 66 + (6.23 * pounds) + (12.7 * cms * 0.393) - (6.8 * age)
			}if(gender == "Female" && cms!=0 && pounds!=0){
				bmr = 655 + (4.35 * pounds) + (4.7 * cms * 0.393) - (4.7 * age)
			}
			document.getElementById('bmr'+(ii-1)).value = bmr.toFixed(2);
			// BMI CALCULATION
			var bmi = 0;
			if(cms!=0 && kgs !=0){
				bmi = kgs/((cms/100)*(cms/100));
			}
			document.getElementById('bmi'+(ii-1)).value = bmi.toFixed(2);
		}

		function calculateCmsFromFeets(feet,inch,centimeters) {
			var cms = document.getElementById(centimeters).value;
			var f = document.getElementById(feet).value;
			document.getElementById(centimeters).value =0;
			document.getElementById(centimeters).value =Math.round(((document.getElementById(inch).value)*2.54)+(f*30.48));
			cms = document.getElementById(centimeters).value;
			var tlen = document.getElementById('tblGeneral').rows.length;
			var wt = 0;
			var age = 0;
			var DOB = 0;
			DOB = document.getElementById('dob').value;
			if(DOB != null && DOB != "") {
				age = document.getElementById("ageYear").value;
			}
			var ii =1;
			for(ii = 1; ii<tlen ; ii++){
				if(document.getElementById('weightPounds'+ii)!=null){
					if(document.getElementById('weightPounds'+ii).value!=""){
						wt = document.getElementById('weightPounds'+ii).value;
					}
				}
			}
			var gender = document.getElementById('gend').value;
			var bmr = 0;
			if(gender == "Male" && cms!=0 && wt!=0){
				bmr = 66 + (6.23 * wt) + (12.7 * cms * 0.393) - (6.8 * age)
			}if(gender == "Female" && cms!=0 && wt!=0){
				bmr = 655 + (4.35 * wt) + (4.7 * cms * 0.393) - (4.7 * age)
			}
			document.getElementById('bmr'+(ii-1)).value = bmr.toFixed(2);
			// BMI CALCULATION
			var bmi = 0;
			if(cms!=0 && wt !=0){
				bmi = (wt/2.2)/((cms/100)*(cms/100));
			}
			document.getElementById('bmi'+(ii-1)).value = bmi.toFixed(2);
		}

		function calculateCmsFromInches(feet,inch,centimeters){
			var inches = document.getElementById(inch).value;
			var cms = 0;
			if(inches!=""){
				if(parseInt(inches)<=11){
					cms = document.getElementById(centimeters).value;
					document.getElementById(centimeters).value =0;
					document.getElementById(centimeters).value =Math.round(((document.getElementById(feet).value)*30.48)+(inches*2.54)); 
				}else{
					alert("please enter Inches lessthan or equals to 11");
					document.getElementById(inch).focus();
				}
			}
			cms = document.getElementById(centimeters).value;
			var tlen = document.getElementById('tblGeneral').rows.length;
			var wt = 0;   
			var age = 0;
			var DOB = 0;
			DOB = document.getElementById('dob').value;
			if(DOB != null && DOB != "") {
				age = document.getElementById("ageYear").value;
			}
			var ii =1;
			for(ii = 1; ii<tlen ; ii++){
				if(document.getElementById('weightPounds'+ii)!=null){
					if(document.getElementById('weightPounds'+ii).value!=""){
						wt = document.getElementById('weightPounds'+ii).value;
					}
				}
			}
			var gender = document.getElementById('gend').value;
			var bmr = 0;
			if(gender == "Male" && cms!=0 && wt!=0){
				bmr = 66 + (6.23 * wt) + (12.7 * cms * 0.393) - (6.8 * age)
			}if(gender == "Female" && cms!=0 && wt!=0){
				bmr = 655 + (4.35 * wt) + (4.7 * cms * 0.393) - (4.7 * age)
			}
			document.getElementById('bmr'+(ii-1)).value = bmr.toFixed(2);
			// BMI CALCULATION
			var bmi = 0;
			if(cms!=0 && wt !=0){
				bmi = (wt/2.2)/((cms/100)*(cms/100));
			}
			document.getElementById('bmi'+(ii-1)).value = bmi.toFixed(2);
		}
	 
		function calculateFeetInchesFromCms(centimeters,feet,inches){
			var cms = centimeters;
			var value =parseInt(cms/30.48);
			var num = Math.round(cms%30.48);
			num = Math.round(num/2.54);
			if(num==12){
				num = 0;
				value = value + 1;
			}
			document.getElementById(feet).value = value;
			document.getElementById(inches).value = num;
			var tlen = document.getElementById('tblGeneral').rows.length;
			var wt = 0;   
			var age = 0;
			var DOB = 0;
			DOB = document.getElementById('dob').value;
			if(DOB != null && DOB != "") {
				age = document.getElementById("ageYear").value;
			}
			var ii =1;
			for(ii = 1; ii<tlen ; ii++){
				if(document.getElementById('weightPounds'+ii)!=null){
					if(document.getElementById('weightPounds'+ii).value!=""){
						wt = document.getElementById('weightPounds'+ii).value;
					}
				}
			}
			var gender = document.getElementById('gend').value;
			var bmr = 0;
			if(gender == "Male" && cms!=0 && wt!=0){
				bmr = 66 + (6.23 * wt) + (12.7 * cms * 0.393) - (6.8 * age)
			}if(gender == "Female" && cms!=0 && wt!=0){
				bmr = 655 + (4.35 * wt) + (4.7 * cms * 0.393) - (4.7 * age)
			}
			document.getElementById('bmr'+(ii-1)).value = bmr.toFixed(2);
			// BMI CALCULATION
			var bmi = 0;
			if(cms!=0 && wt !=0){
				bmi = (wt/2.2)/((cms/100)*(cms/100));
			}
			document.getElementById('bmi'+(ii-1)).value = bmi.toFixed(2);
		}
		
		
		
		
		
		
	function getSubHdrCheifComp(str,state1)	{
		var country	  		=	str;
		fieldName	 		= 	state1;		
		xmlHttp				=	GetXmlHttpObject();
		if(xmlHttp == null) {
			alert ("Your browser does not support AJAX!");
			return;
		} else {
			var url1        =   "ajaxAction.do?dispatch=getSubHdrCheifComp&subhdr="+country;
			xmlHttp.onreadystatechange	=	subHdrComplaints;
			xmlHttp.open("GET",url1,true);
			xmlHttp.send(null);
			jQuery.blockUI({ css: { 
				border: 'none', 
				padding: '10px', 
				backgroundColor: '#000', 
				'-webkit-border-radius': '10px', 
				'-moz-border-radius': '10px', 
				opacity: .5, 
				color: '#fff'
			} });
		}
	} 
	
	function subHdrComplaints() { 
		if (xmlHttp.readyState == 4) { 
			var combo					=	document.getElementById(fieldName);
			combo.options.length		=	0;
			var results					=	xmlHttp.responseXML.getElementsByTagName("tag")[0];	
			console.log(results);
			if(results != null) {
				if(results.childNodes[0] != null) { 
					var items			=	results.childNodes[0].nodeValue.split("~");		
					var count			=	items.length;
					var i				=	0;
					var j				=	1;
					combo.options[0] 	= 	new Option('others','Others');
					while(i < count) {		
						var m 			= 	new Option(items[i+1],items[i]);
						combo.options[j]=	m;
						if(stateValue!="" && stateValue == items[i]){
							combo.options[j].selected 	= 	true;
						}
						i 				= 	i + 2;
						j 				= 	j + 1;
					}
				}
			}
			jQuery.unblockUI();	
		}
	}
	function getmaterial(val){
		//alert(val);
		var url="materialSFSForAllergy.jsp?lno="+val+"";
		window.open(url,'_blank','width=850,height=650')
	}
	function getmaterialSfsDrugs(val){
		//alert(val);
		var url="materialSFSForDrugs.jsp?lno="+val+"";
		window.open(url,'_blank','width=850,height=650')
	}
	
	function getPhyDoctorNotes(){
		var str="";
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getPhyDoctorNotes&patientId="+document.getElementById('patientID').value+"&episodeId="+document.getElementById('episodeID').value,
				dataType:"json",
				success: function(data){
				//	alert(JSON.stringify(data));
					if(data.phyDoctorNotes.length){
						$.each(data.phyDoctorNotes, function(i,data){
								if(data!=""){
									if(data.remarks!=""){
										if(str==""){
											str	=	data.remarks;
										}else{
											str	=	str+","+data.remarks;
										}
									}
								}	
						});
						if(str!=""){
							document.getElementById("physianAdvice").innerHTML	=	str;
						}else{
							document.getElementById("physianAdvice").innerHTML	=	"NKA";
						}
					}
				}
			});
	}
	
	

	 
	
if ("webkitSpeechRecognition" in window) {
        const recognition = new webkitSpeechRecognition();
        recognition.continuous = true; // Continuous speech recognition
        recognition.interimResults = true; // Provide interim results while speaking
       
		function startR(){
			recognition.start();
		}
		
        function stopR(){
         
          recognition.stop();
        };

        // Event listener for the "result" event when speech is recognized
        recognition.onresult = (event) => {
          // Process each recognized speech result
          for (let i = event.resultIndex; i < event.results.length; i++) {
            // Check if the current result is final (not an interim result)
            if (event.results[i].isFinal) {
              // Append the recognized transcript to the overall transcript variable
              document.getElementById("medicalAndSurgicalHistoryText").value += event.results[i][0].transcript + " ";
            }
          }
          // Update the transcriptElement to display the current transcript
			//console.log(transcript);
         // transcriptElement.value = transcript;
        };
      } else {
        // Display a message in the console if Speech Recognition API is not available
        console.log("Speech Recognition Not Available");
      }
