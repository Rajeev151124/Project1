
	jQuery(function ($) {
		/*document.addEventListener('keypress', function (e) {
            if (e.keyCode === 13 || e.which === 13) {
                e.preventDefault();
                return false;
            }
            
        });*/
		$('#rsSave').live('click', function (event) {
			if($("#referralSourceCode").val() != "" && $("#referralSourceDesc").val() != "") {
				var referralSourceCode = $("#referralSourceCode").val();
				var referralSourceDesc = $("#referralSourceDesc").val();
				var jqxhr = $.post("ajaxAction.do?dispatch=saveReferralSource", {type: "data", code:referralSourceCode,desc:referralSourceDesc,success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "rsCreate") {
									jQuery.blockUI( {
										theme:     true,
										title:    'Episode',
										message:  'Referral Source created succesfully',
										timeout:   2000
									});
									$("#referralSourceCode").val('');
									$("#referralSourceDesc").val('');
								} else {
									jQuery.blockUI( {
										theme:     true,
										title:    'Episode',
										message:  'Referral Source already Exist',
										timeout:   2000
									});
								}
							})			
			} else {
				jQuery.blockUI( {
					theme:     true,
					title:    'Episode',
					message:  'plz Enter Code and Description',
					timeout:   2000
				});
			}
		});
		
		$('#referralSourceSave').click(function (e) {
			$('#referralSource-content').modal();
			var hElement = document.createElement("h3");
				hElement.innerHTML ="Save Referral Source Category";
			var maindivTag = document.createElement("div");
				maindivTag.setAttribute("id", "divContainer");
			var divTag1 = document.createElement("div");
				divTag1.className = 'formContainer';
			var ccLabel = document.createElement("div");
				ccLabel.className = 'label';
				ccLabel.innerHTML = "Referral Source Code  ";
			var divTag2 = document.createElement("div");
				divTag2.className = 'formContainer';
			var ccElement = document.createElement("input");
				ccElement.setAttribute("type", 'text');
				ccElement.setAttribute("name", "referralSourceCode");
				ccElement.setAttribute("id", "referralSourceCode");
				ccElement.setAttribute('class','input_field_medium validate[required]');
			var divTag3 = document.createElement("div");
				divTag3.className = 'formContainer';
			var amLabel = document.createElement("div");
				amLabel.className = 'label';
				amLabel.innerHTML = "Referral Source Description ";
			var amElement = document.createElement("input");
				amElement.setAttribute("type", 'text');
				amElement.setAttribute("name", "referralSourceDesc");
				amElement.setAttribute("id", "referralSourceDesc");
				amElement.setAttribute('class','input_field_medium validate[required]');	
			var saveButton = document.createElement("input");
				saveButton.setAttribute("type", "button");
				saveButton.setAttribute("value", "Save");
				saveButton.setAttribute("name", "rsSave");
				saveButton.setAttribute("id", "rsSave");
			var cancelButton = document.createElement("input");
				cancelButton.setAttribute("type", "button");
				cancelButton.setAttribute("value", "Cancel");
				cancelButton.setAttribute("onclick","$.modal.close();");
			var formEl = document.createElement("form");
				formEl.setAttribute("name","saveForm");
				formEl.setAttribute("id","saveForm");
				formEl.setAttribute("method","POST");
			ccLabel.appendChild(ccElement);
			divTag1.appendChild(ccLabel);
			amLabel.appendChild(amElement);
			divTag3.appendChild(amLabel);
			divTag2.appendChild(saveButton);
			divTag2.appendChild(cancelButton);
			formEl.appendChild(divTag1);
			formEl.appendChild(divTag3);
			formEl.appendChild(divTag2);
			maindivTag.appendChild(hElement);
			maindivTag.appendChild(formEl);
			$('.simplemodal-data').append(maindivTag);
			return false;
		});
		
	
	});

 
jQuery(function ($) {
	$('#nirvana_box .toplinks').click(function (e) {
		$('#basic-modal-content').modal();			
		  return false;
	});
	$('#footer_box .terms').click(function (e) {
		$('#basic-terms-content').modal();			
		  return false;
	});
	$('#footer_box .disclaimer').click(function (e) {
		$('#basic-disclaimer-content').modal();			
		  return false;
	});
	$('#pushMsgSetting').click(function (e) {
		$('#statusAlert').modal();			
		  return false;
	});
	$('#profileSetting').click(function (e) {
		$('#basic-modal-content').modal();
		var hElement = document.createElement("h3");
			hElement.innerHTML ="CHANGE PASSWORD";
		var maindivTag = document.createElement("div");
			maindivTag.setAttribute("id", "divContainer");
		var divTag1 = document.createElement("div");
			divTag1.className = 'formContainer';
			var label = document.createElement("div");
			label.className = 'label';
			label.innerHTML = "Old Password";
		var divTag2 = document.createElement("div");
			divTag2.className = 'formContainer';
			var label2 = document.createElement("div");
			label2.className = 'label';
			label2.innerHTML = "New Password";
		var divTag3 = document.createElement("div");
			divTag3.className = 'formContainer';
			var label3 = document.createElement("div");
			label3.className = 'label';
			label3.innerHTML = "Retype Password";				
		var divTag4 = document.createElement("div");
			divTag4.className = 'formContainer';			
		var element = document.createElement("input"); 
			element.setAttribute("type", 'password');
			element.setAttribute("name", "passwordold");
			element.setAttribute("id", "passwordold");
		var element2 = document.createElement("input"); 
			element2.setAttribute("type", 'password');
			element2.setAttribute("name", "intialPassword");
			element2.setAttribute("id", "intialPassword");
		var element3 = document.createElement("input"); 
			element3.setAttribute("type", 'password');
			element3.setAttribute("name", "repeatPassword");
			element3.setAttribute("id", "repeatPassword");
		var element4 = document.createElement("input"); 
			element4.setAttribute("type", "submit");
			element4.setAttribute("value", "Submit");
			element4.setAttribute("onclick", "set1('change');return matchPassword()");
			element4.className = "";
		var element5 = document.createElement("input"); 
			element5.setAttribute("type", 'hidden');
			element5.setAttribute("name", "dispatch");
			element5.setAttribute("id", "dispatch");
		var element6 = document.createElement("input"); 
			element6.setAttribute("type", "button");
			element6.setAttribute("value", "Cancel");
			element6.setAttribute("onclick","$.modal.close();");
		var element7 = document.createElement("input"); 
			element7.setAttribute("type", 'hidden');
			element7.setAttribute("name", "userName");
			element7.setAttribute("id", "userName");
			element7.setAttribute("value",jQuery.session.get('userID'));
		var element8 = document.createElement("input"); 
			element8.setAttribute("type", 'hidden');
			element8.setAttribute("name", "empID");
			element8.setAttribute("id", "empID");
			element8.setAttribute("value",jQuery.session.get('empID'));
		var formEl = document.createElement("form");
			formEl.setAttribute("name","changeForm");
			formEl.setAttribute("action","changeAction.do");
			formEl.setAttribute("method","POST");
		divTag1.appendChild(label);
		divTag1.appendChild(element);
		divTag2.appendChild(label2);
		divTag2.appendChild(element2);
		divTag3.appendChild(label3);
		divTag3.appendChild(element3);
		divTag4.appendChild(element4);
		divTag4.appendChild(element6);
		divTag4.appendChild(element7);
		divTag4.appendChild(element8);
		formEl.appendChild(divTag1);
		formEl.appendChild(divTag2);
		formEl.appendChild(divTag3);
		formEl.appendChild(divTag4);
		formEl.appendChild(element5);
		maindivTag.appendChild(hElement);
		maindivTag.appendChild(formEl);
		$('.simplemodal-data').append(maindivTag);	
		return false;
		});
	});
	
jQuery(function ($) {
	$('#nirvana_box .toplinks').click(function (e) {
		$('#basic-material-content').modal();			
		  return false;
	});
	$('#materialSetting').click(function (e) {
		$('#basic-material-content').modal();
			var hElement = document.createElement("h3");
				hElement.innerHTML ="Material Type  Creation";
			var maindivTag = document.createElement("div");
				maindivTag.setAttribute("id", "divContainer");
			var divTag1 = document.createElement("div");
				divTag1.className = 'formContainer';
				var label = document.createElement("div");
				label.className = 'label';
				label.innerHTML = "Material Type Description";
			var divTag4 = document.createElement("div");
				divTag4.className = 'formContainer';
			var element = document.createElement("input"); 
				element.setAttribute("type", 'text');
				element.setAttribute("name", "masterMaterialgroupDesc");
				element.setAttribute("id", "masterMaterialgroupDesc");
			var element4 = document.createElement("input"); 
				element4.setAttribute("type", "submit");
				element4.setAttribute("value", "Create");
				element4.setAttribute("onclick", "set1('saveMaterialType');return materialValidation()");
				element4.className = "";
			var element5 = document.createElement("input"); 
				element5.setAttribute("type", 'hidden');
				element5.setAttribute("name", "dispatch");
				element5.setAttribute("id", "dispatch");
			var element6 = document.createElement("input"); 
				element6.setAttribute("type", "button");
				element6.setAttribute("value", "Cancel");
				element6.setAttribute("onclick","$.modal.close();");
			var formEl = document.createElement("form");
				formEl.setAttribute("name","materialForm");
				formEl.setAttribute("action","materialGroupTypeAction.do");
				formEl.setAttribute("method","POST");
			divTag1.appendChild(label);
			divTag1.appendChild(element);
			divTag4.appendChild(element4);
			divTag4.appendChild(element6);
			formEl.appendChild(divTag1);
			formEl.appendChild(divTag4);
			formEl.appendChild(element5);
			maindivTag.appendChild(hElement);
			maindivTag.appendChild(formEl);
				$('.simplemodal-data').append(maindivTag);	
			  return false;
		});
	});

	jQuery(function ($) {
		$('#ccSave').live('click', function (event) {
			if($("#ccName").val() != "") {
				var ccName = $("#ccName").val();
				var jqxhr = $.post("ajaxAction.do?dispatch=saveChiefComplaint", {type: "data", id:ccName,success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "ccCreate") {
									jQuery.blockUI( {
										theme:     true,
										title:    'Clinical Record',
										message:  'Chief Complaint created successfully',
										timeout:   2000
									});
									$("#ccName").val('');
								} else {
									jQuery.blockUI( {
										theme:     true,
										title:    'Clinical Record',
										message:  'Chief Complaint already Exist',
										timeout:   2000
									});
								}
							})			
			} else {
				jQuery.blockUI( {
					theme:     true,
					title:    'Clinical Record',
					message:  'Enter Name of Chief Compliant',
					timeout:   2000
				});
			}
		});

		$('#cchSave').live('click', function (event) {
			if($("#cc1Name").val() != "") {
				if($("#cchName").val() != "") {
					var cc1Name = $("#cc1Name").val();
					var cchName = $("#cchName").val();
					var jqxhr = $.post("ajaxAction.do?dispatch=saveChiefComplaintHistory", {type: "data", id:cc1Name,id1:cchName,success: function (data){} })
								.done(function(responseText) { 
									if(responseText == "cchCreate") {
										jQuery.blockUI( {
										theme:     true,
										title:    'Clinical Record',
										message:  'Chief Complaint History created successfully',
										timeout:   2000
									});
										$("#cc1Name").val('');
										$("#cchName").val('');
									} else {
										jQuery.blockUI( {
										theme:     true,
										title:    'Clinical Record',
										message:  'Chief Complaint History already Exist',
										timeout:   2000
									});
									}
								})
				} else {
					jQuery.blockUI( {
						theme:     true,
						title:    'Clinical Record',
						message:  'Enter Chief Compliant History Description',
						timeout:   2000
					});
				}				
			} else {
				jQuery.blockUI( {
					theme:     true,
					title:    'Clinical Record',
					message:  'Select Chief Compliant',
					timeout:   2000
				});
			}
		});
		
		$('#newCC').click(function (e) {
			$('#basic-chief-content').modal();
			var hElement = document.createElement("h3");
				hElement.innerHTML ="Chief Compliants";
			var maindivTag = document.createElement("div");
				maindivTag.setAttribute("id", "divContainer");
			var divTag1 = document.createElement("div");
				divTag1.className = 'formContainer';
			var ccLabel = document.createElement("div");
				ccLabel.className = 'label';
				ccLabel.innerHTML = "Name of Chief Compliant  ";
			var divTag2 = document.createElement("div");
				divTag2.className = 'formContainer';
			var ccElement = document.createElement("input");
				ccElement.setAttribute("type", 'text');
				ccElement.setAttribute("name", "ccName");
				ccElement.setAttribute("id", "ccName");
				ccElement.setAttribute('class','input_field_medium validate[required]');
			var saveButton = document.createElement("input");
				saveButton.setAttribute("type", "button");
				saveButton.setAttribute("value", "Save");
				saveButton.setAttribute("name", "ccSave");
				saveButton.setAttribute("id", "ccSave");
			var cancelButton = document.createElement("input");
				cancelButton.setAttribute("type", "button");
				cancelButton.setAttribute("value", "Cancel");
				cancelButton.setAttribute("onclick","$.modal.close();");
			var formEl = document.createElement("form");
				formEl.setAttribute("name","saveForm");
				formEl.setAttribute("id","saveForm");
				formEl.setAttribute("method","POST");
			var brElement		=	 document.createElement('br');
			var hrElement = document.createElement('hr');
			var hElement1 = document.createElement("h3");
				hElement1.innerHTML ="Chief Compliants History";
			var divTag3 = document.createElement("div");
				divTag3.className = 'formContainer';
			var cc1Label = document.createElement("div");
				cc1Label.className = 'label';
				cc1Label.innerHTML = "Chief Compliant  ";
			var cc1Select = document.createElement("select");
				cc1Select.setAttribute("name", "cc1Name");
				cc1Select.setAttribute("id", "cc1Name");
				cc1Select.setAttribute("onfocus","getChiefComplaints(this.id)");
			var cchLabel = document.createElement("div");
				cchLabel.className = 'label';
				cchLabel.innerHTML = "History Description ";
			var cchElement = document.createElement("input");
				cchElement.setAttribute("type", 'text');
				cchElement.setAttribute("name", "cchName");
				cchElement.setAttribute("id", "cchName");
				cchElement.setAttribute('class','input_field_medium validate[required]');
			var cchSaveButton = document.createElement("input");
				cchSaveButton.setAttribute("type", "button");
				cchSaveButton.setAttribute("value", "Save");
				cchSaveButton.setAttribute("name", "cchSave");
				cchSaveButton.setAttribute("id", "cchSave");
			var ccCancelButton = document.createElement("input");
				ccCancelButton.setAttribute("type", "button");
				ccCancelButton.setAttribute("value", "Cancel");
				ccCancelButton.setAttribute("onclick","$.modal.close();");	
			cchLabel.appendChild(cchElement);
			cc1Label.appendChild(cc1Select);
			ccLabel.appendChild(ccElement);
			divTag1.appendChild(ccLabel);
			divTag2.appendChild(saveButton);
			divTag2.appendChild(cancelButton);
			divTag2.appendChild(brElement);
			divTag2.appendChild(hrElement);
			divTag3.appendChild(cc1Label);
			divTag3.appendChild(brElement);
			divTag3.appendChild(cchLabel);
			divTag3.appendChild(cchSaveButton);
			divTag3.appendChild(ccCancelButton);
			formEl.appendChild(divTag1);
			formEl.appendChild(divTag2);
			formEl.appendChild(hElement1);
			formEl.appendChild(divTag3);
			maindivTag.appendChild(hElement);
			maindivTag.appendChild(formEl);
			$('.simplemodal-data').append(maindivTag);
			return false;
		});
	});
	
	jQuery(function ($) {
		$('#pmSave').live('click', function (event) {
			if($("#pmName").val() != "") {
				var pmName = $("#pmName").val();
				var jqxhr = $.post("ajaxAction.do?dispatch=savePastMedical", {type: "data", id:pmName,success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "pmCreate") {
									jQuery.blockUI( {
										theme:     true,
										title:    'Clinical Record',
										message:  'Past Medical/Surgical History created succesfully',
										timeout:   2000
									});
									$("#pmName").val('');
								} else {
									jQuery.blockUI( {
										theme:     true,
										title:    'Clinical Record',
										message:  'Past Medical/Surgical Historyt already Exist',
										timeout:   2000
									});
								}
							})			
			} else {
				jQuery.blockUI( {
					theme:     true,
					title:    'Clinical Record',
					message:  'Enter Name of Past Medical/Surgical History',
					timeout:   2000
				});
			}
		});
		
		$('#newPM').click(function (e) {
			$('#basic-chief-content').modal();
			var hElement = document.createElement("h3");
				hElement.innerHTML ="Past Medical/Surgical history";
			var maindivTag = document.createElement("div");
				maindivTag.setAttribute("id", "divContainer");
			var divTag1 = document.createElement("div");
				divTag1.className = 'formContainer';
			var ccLabel = document.createElement("div");
				ccLabel.className = 'label';
				ccLabel.innerHTML = "Name of Past Medical/Surgical history  ";
			var divTag2 = document.createElement("div");
				divTag2.className = 'formContainer';
			var ccElement = document.createElement("input");
				ccElement.setAttribute("type", 'text');
				ccElement.setAttribute("name", "pmName");
				ccElement.setAttribute("id", "pmName");
				ccElement.setAttribute('class','input_field_medium validate[required]');
			var saveButton = document.createElement("input");
				saveButton.setAttribute("type", "button");
				saveButton.setAttribute("value", "Save");
				saveButton.setAttribute("name", "pmSave");
				saveButton.setAttribute("id", "pmSave");
			var cancelButton = document.createElement("input");
				cancelButton.setAttribute("type", "button");
				cancelButton.setAttribute("value", "Cancel");
				cancelButton.setAttribute("onclick","$.modal.close();");
			var formEl = document.createElement("form");
				formEl.setAttribute("name","saveForm");
				formEl.setAttribute("id","saveForm");
				formEl.setAttribute("method","POST");
			ccLabel.appendChild(ccElement);
			divTag1.appendChild(ccLabel);
			divTag2.appendChild(saveButton);
			divTag2.appendChild(cancelButton);
			formEl.appendChild(divTag1);
			formEl.appendChild(divTag2);
			maindivTag.appendChild(hElement);
			maindivTag.appendChild(formEl);
			$('.simplemodal-data').append(maindivTag);
			return false;
		});
	});
	jQuery(function ($) {
		$('#phSave').live('click', function (event) {
			if($("#phName").val() != "") {
				var phName = $("#phName").val();
				var jqxhr = $.post("ajaxAction.do?dispatch=savePersonalHistory", {type: "data", id:phName,success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "pmCreate") {
									jQuery.blockUI( {
										theme:     true,
										title:    'Clinical Record',
										message:  'Personal History created succesfully',
										timeout:   2000
									});
									$("#phName").val('');
								} else {
									jQuery.blockUI( {
										theme:     true,
										title:    'Clinical Record',
										message:  'Personal Historyt already Exist',
										timeout:   2000
									});
								}
							})			
			} else {
				jQuery.blockUI( {
					theme:     true,
					title:    'Clinical Record',
					message:  'Enter Name of Personal History',
					timeout:   2000
				});
			}
		});
		
		$('#newPH').click(function (e) {
			$('#basic-chief-content').modal();
			var hElement = document.createElement("h3");
				hElement.innerHTML ="Personal History";
			var maindivTag = document.createElement("div");
				maindivTag.setAttribute("id", "divContainer");
			var divTag1 = document.createElement("div");
				divTag1.className = 'formContainer';
			var ccLabel = document.createElement("div");
				ccLabel.className = 'label';
				ccLabel.innerHTML = "Name of Past Personal history  ";
			var divTag2 = document.createElement("div");
				divTag2.className = 'formContainer';
			var ccElement = document.createElement("input");
				ccElement.setAttribute("type", 'text');
				ccElement.setAttribute("name", "phName");
				ccElement.setAttribute("id", "phName");
				ccElement.setAttribute('class','input_field_medium validate[required]');
			var saveButton = document.createElement("input");
				saveButton.setAttribute("type", "button");
				saveButton.setAttribute("value", "Save");
				saveButton.setAttribute("name", "phSave");
				saveButton.setAttribute("id", "phSave");
			var cancelButton = document.createElement("input");
				cancelButton.setAttribute("type", "button");
				cancelButton.setAttribute("value", "Cancel");
				cancelButton.setAttribute("onclick","$.modal.close();");
			var formEl = document.createElement("form");
				formEl.setAttribute("name","saveForm");
				formEl.setAttribute("id","saveForm");
				formEl.setAttribute("method","POST");
			ccLabel.appendChild(ccElement);
			divTag1.appendChild(ccLabel);
			divTag2.appendChild(saveButton);
			divTag2.appendChild(cancelButton);
			formEl.appendChild(divTag1);
			formEl.appendChild(divTag2);
			maindivTag.appendChild(hElement);
			maindivTag.appendChild(formEl);
			$('.simplemodal-data').append(maindivTag);
			return false;
		});
	});
	
	jQuery(function ($) {
		$('#ohSave').live('click', function (event) {
			if($("#ohName").val() != "") {
				var ohName = $("#ohName").val();
				var jqxhr = $.post("ajaxAction.do?dispatch=saveOccupationalHistory", {type: "data", id:ohName,success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "pmCreate") {
									jQuery.blockUI( {
										theme:     true,
										title:    'Clinical Record',
										message:  'Occupational History created succesfully',
										timeout:   2000
									});
									$("#ohName").val('');
								} else {
									jQuery.blockUI( {
										theme:     true,
										title:    'Clinical Record',
										message:  'Occupational Historyt already Exist',
										timeout:   2000
									});
								}
							})			
			} else {
				jQuery.blockUI( {
					theme:     true,
					title:    'Clinical Record',
					message:  'Enter Name of Occupational History',
					timeout:   2000
				});
			}
		});
		
		$('#newOH').click(function (e) {
			$('#basic-chief-content').modal();
			var hElement = document.createElement("h3");
				hElement.innerHTML ="Occupational History";
			var maindivTag = document.createElement("div");
				maindivTag.setAttribute("id", "divContainer");
			var divTag1 = document.createElement("div");
				divTag1.className = 'formContainer';
			var ccLabel = document.createElement("div");
				ccLabel.className = 'label';
				ccLabel.innerHTML = "Name of Past Occupational history  ";
			var divTag2 = document.createElement("div");
				divTag2.className = 'formContainer';
			var ccElement = document.createElement("input");
				ccElement.setAttribute("type", 'text');
				ccElement.setAttribute("name", "ohName");
				ccElement.setAttribute("id", "ohName");
				ccElement.setAttribute('class','input_field_medium validate[required]');
			var saveButton = document.createElement("input");
				saveButton.setAttribute("type", "button");
				saveButton.setAttribute("value", "Save");
				saveButton.setAttribute("name", "ohSave");
				saveButton.setAttribute("id", "ohSave");
			var cancelButton = document.createElement("input");
				cancelButton.setAttribute("type", "button");
				cancelButton.setAttribute("value", "Cancel");
				cancelButton.setAttribute("onclick","$.modal.close();");
			var formEl = document.createElement("form");
				formEl.setAttribute("name","saveForm");
				formEl.setAttribute("id","saveForm");
				formEl.setAttribute("method","POST");
			ccLabel.appendChild(ccElement);
			divTag1.appendChild(ccLabel);
			divTag2.appendChild(saveButton);
			divTag2.appendChild(cancelButton);
			formEl.appendChild(divTag1);
			formEl.appendChild(divTag2);
			maindivTag.appendChild(hElement);
			maindivTag.appendChild(formEl);
			$('.simplemodal-data').append(maindivTag);
			return false;
		});
		
		$('#digitalImg').click(function (e) {
			$('#basic-image-content').modal();
			jQuery.blockUI({ css: { 
				border: 'none', 
				padding: '10px', 
				backgroundColor: '#000', 
				'-webkit-border-radius': '10px', 
				'-moz-border-radius': '10px', 
				opacity: .5, 
				color: '#fff'
			} });
			var maindivTag = document.createElement("div");
				maindivTag.setAttribute("id", "divContainer");
			var ohName = $("#transId").val();
			var jqxhr = $.post("ajaxAction.do?dispatch=getImageAttachment", {type: "data", id:ohName,success: function (data){} })
						.done(function(responseText) {
							if(responseText=="No Attachment Found"){
								jQuery.blockUI( {
									theme:     true,
									title:    'Image',
									message:  responseText,
									timeout:   2000
								});
							}else{
								//alert(responseText);
								responseText = 'data:image/png;base64,'+responseText;
								var divTag = document.createElement('div');												
								divTag.setAttribute("id", "imgThumb");
								divTag.setAttribute("name", "imgThumb");
								divTag.setAttribute("style", "border: 3px solid #CCCCCC;display:table;padding:4px;");
								var imgTag = document.createElement('img');
								imgTag.setAttribute("src", responseText);
								imgTag.setAttribute("id", "img");
								imgTag.setAttribute("width", "595");
								imgTag.setAttribute("height", "425");
								divTag.appendChild(imgTag);
								maindivTag.appendChild(divTag);
								jQuery.unblockUI();	
							}
						})
					
			$('.basic-image-content').append(maindivTag);
			return false;
		});
	});
	
	jQuery(function ($) {
		$('#patCatSave').live('click', function (event) {
			if($("#patCatName").val() != "" && $("#patCatCode").val() != "" && $("#regAmount").val() != "") {
				var pmName = $("#patCatName").val();
				var pmCode = $("#patCatCode").val();
				var amount = $("#regAmount").val();
				var jqxhr = $.post("ajaxAction.do?dispatch=savePatientCategory", {type: "data", id:pmName,code:pmCode,amount:amount,success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "pmCreate") {
									jQuery.blockUI( {
										theme:     true,
										title:    'Patient Registration',
										message:  'Patient Category created succesfully',
										timeout:   2000
									});
									$("#patCatName").val('');
									$("#regAmount").val('');
								} else {
									jQuery.blockUI( {
										theme:     true,
										title:    'Patient Registration',
										message:  'Patient Category already Exist',
										timeout:   2000
									});
								}
							})			
			} else {
				jQuery.blockUI( {
					theme:     true,
					title:    'Patient Registration',
					message:  'Enter All values to save',
					timeout:   2000
				});
			}
		});
		
		$('#newCategory').click(function (e) {
			$('#patientCategory-content').modal();
			var hElement = document.createElement("h3");
				hElement.innerHTML ="Save Patient Category";
			var maindivTag = document.createElement("div");
				maindivTag.setAttribute("id", "divContainer");
			var divTag1 = document.createElement("div");
				divTag1.className = 'formContainer';
			var ccLabel = document.createElement("div");
				ccLabel.className = 'label';
				ccLabel.innerHTML = "Patient Category Name";
			var divTag2 = document.createElement("div");
				divTag2.className = 'formContainer';
			var ccElement = document.createElement("input");
				ccElement.setAttribute("type", 'text');
				ccElement.setAttribute("name", "patCatName");
				ccElement.setAttribute("id", "patCatName");
				ccElement.setAttribute('class','input_field_medium validate[required]');
			var divTag3 = document.createElement("div");
				divTag3.className = 'formContainer';
			var amLabel = document.createElement("div");
				amLabel.className = 'label';
				amLabel.innerHTML = "Registration Amount  ";
			var amElement = document.createElement("input");
				amElement.setAttribute("type", 'text');
				amElement.setAttribute("name", "regAmount");
				amElement.setAttribute("id", "regAmount");
				amElement.setAttribute('class','input_field_medium validate[required]');
			
			var divTag4 = document.createElement("div");
				divTag4.className = 'formContainer';
			var pcLabel = document.createElement("div");
				pcLabel.className = 'label';
				pcLabel.innerHTML = "Patient Category Code ";
			var pcElement = document.createElement("input");
				pcElement.setAttribute("type", 'text');
				pcElement.setAttribute("name", "patCatCode");
				pcElement.setAttribute("id", "patCatCode");
				pcElement.setAttribute('class','input_field_medium validate[required]');		
			
			var saveButton = document.createElement("input");
				saveButton.setAttribute("type", "button");
				saveButton.setAttribute("value", "Save");
				saveButton.setAttribute("name", "patCatSave");
				saveButton.setAttribute("id", "patCatSave");
			var cancelButton = document.createElement("input");
				cancelButton.setAttribute("type", "button");
				cancelButton.setAttribute("value", "Cancel");
				cancelButton.setAttribute("onclick","$.modal.close();");
			var formEl = document.createElement("form");
				formEl.setAttribute("name","saveForm");
				formEl.setAttribute("id","saveForm");
				formEl.setAttribute("method","POST");
			ccLabel.appendChild(ccElement);
			divTag1.appendChild(ccLabel);
			amLabel.appendChild(amElement);
			divTag3.appendChild(amLabel);
			pcLabel.appendChild(pcElement);
			divTag4.appendChild(pcLabel);
			divTag2.appendChild(saveButton);
			divTag2.appendChild(cancelButton);
			formEl.appendChild(divTag4);
			formEl.appendChild(divTag1);
			formEl.appendChild(divTag3);
			formEl.appendChild(divTag2);
			maindivTag.appendChild(hElement);
			maindivTag.appendChild(formEl);
			$('.simplemodal-data').append(maindivTag);
			return false;
		});
	});
	jQuery(function ($) {
		$('#authenticateSave').live('click', function (event) {
			if($("#userName").val() != "" && $("#password").val() != "") {
				var usName = $("#userName").val();
				var pwd = $("#password").val();
				var tranId = $("#transactionId").val();
				var jqxhr = $.post("ajaxAction.do?dispatch=authenticate", {type: "data", usName:usName,pwd:pwd,tranId:tranId,success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "Authenticated succesfully") {
									jQuery.blockUI( {
										theme:     true,
										title:    'Patient Registration',
										message:  'Authenticated succesfully',
										timeout:   2000
									});
									$("#dueFlag").val('true');
									//alert(usName);
									$("#authenticatedBy").val(usName);
									$("#userName").val('');
									$("#password").val('');
								} else {
									jQuery.blockUI( {
										theme:     true,
										title:    'Patient Registration',
										message:  responseText,
										timeout:   2000
									});
									$("#userName").val('');
									$("#password").val('');
								}
							})			
			} else {
				jQuery.blockUI( {
					theme:     true,
					title:    'Authentication',
					message:  'Enter Username and Password',
					timeout:   2000
				});
			}
		});
		
		$('#authenticate').click(function (e) {
			$('#patientCategory-content').modal();
			var hElement = document.createElement("h3");
				hElement.innerHTML ="Business Authentication";
			var maindivTag = document.createElement("div");
				maindivTag.setAttribute("id", "divContainer");
			var divTag1 = document.createElement("div");
				divTag1.className = 'formContainer';
			var ccLabel = document.createElement("div");
				ccLabel.className = 'label';
				ccLabel.innerHTML = "User Name";
			var divTag2 = document.createElement("div");
				divTag2.className = 'formContainer';
			var ccElement = document.createElement("input");
				ccElement.setAttribute("type", 'text');
				ccElement.setAttribute("name", "userName");
				ccElement.setAttribute("id", "userName");
				ccElement.setAttribute('class','input_field_medium validate[required]');
			var divTag3 = document.createElement("div");
				divTag3.className = 'formContainer';
			var amLabel = document.createElement("div");
				amLabel.className = 'label';
				amLabel.innerHTML = "Password";
			var amElement = document.createElement("input");
				amElement.setAttribute("type", 'password');
				amElement.setAttribute("name", "password");
				amElement.setAttribute("id", "password");
				amElement.setAttribute('class','input_field_medium validate[required]');	
			var saveButton = document.createElement("input");
				saveButton.setAttribute("type", "button");
				saveButton.setAttribute("value", "Authenticate");
				saveButton.setAttribute("name", "authenticateSave");
				saveButton.setAttribute("id", "authenticateSave");
			var cancelButton = document.createElement("input");
				cancelButton.setAttribute("type", "button");
				cancelButton.setAttribute("value", "Cancel");
				cancelButton.setAttribute("onclick","$.modal.close();");
			var formEl = document.createElement("form");
				formEl.setAttribute("name","saveForm");
				formEl.setAttribute("id","saveForm");
				formEl.setAttribute("method","POST");
			ccLabel.appendChild(ccElement);
			divTag1.appendChild(ccLabel);
			amLabel.appendChild(amElement);
			divTag3.appendChild(amLabel);
			divTag2.appendChild(saveButton);
			divTag2.appendChild(cancelButton);
			formEl.appendChild(divTag1);
			formEl.appendChild(divTag3);
			formEl.appendChild(divTag2);
			maindivTag.appendChild(hElement);
			maindivTag.appendChild(formEl);
			$('.simplemodal-data').append(maindivTag);
			return false;
		});
		
		$('#authenticateSave1').live('click', function (event) {
			if($("#userName").val() != "" && $("#password").val() != "") {
				var usName = $("#userName").val();
				var pwd = $("#password").val();
				var jqxhr = $.post("ajaxAction.do?dispatch=authenticate", {type: "data", usName:usName,pwd:pwd,success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "failed") {
									jQuery.blockUI( {
										theme:     true,
										title:    'Payment',
										message:  'Authentication Failed',
										timeout:   2000
									});
								} else {
									$("#authenticatedBy").val(usName);
									$("#userName").val('');
									$("#password").val('');
									//document.outpatient.dispatch.value	=	'outPatient';
									//$('#outpatient').trigger('submit'); 
								}
							})			
			} else {
				jQuery.blockUI( {
					theme:     true,
					title:    'Authentication',
					message:  'Enter Username and Password',
					timeout:   2000
				});
			}
		});
		
		$('#payamentAuthenticate').click(function (e) {
			var flag1	=	false;
			var length = document.getElementById("length").value;
			for(var j=1;j<=length;j++){
				if((document.getElementById("authorize"+j).checked)){
					flag1= true;
				}
			}
			if(flag1){
				$('#patientCategory-content').modal();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Business Authentication";
				var maindivTag = document.createElement("div");
					maindivTag.setAttribute("id", "divContainer");
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.innerHTML = "User Name";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", 'text');
					ccElement.setAttribute("name", "userName");
					ccElement.setAttribute("id", "userName");
					ccElement.setAttribute('class','input_field_medium validate[required]');
				var divTag3 = document.createElement("div");
					divTag3.className = 'formContainer';
				var amLabel = document.createElement("div");
					amLabel.className = 'label';
					amLabel.innerHTML = "Password";
				var amElement = document.createElement("input");
					amElement.setAttribute("type", 'password');
					amElement.setAttribute("name", "password");
					amElement.setAttribute("id", "password");
					amElement.setAttribute('class','input_field_medium validate[required]');	
				var saveButton = document.createElement("input");
					saveButton.setAttribute("type", "button");
					saveButton.setAttribute("value", "Authenticate");
					saveButton.setAttribute("name", "authenticateSave");
					saveButton.setAttribute("id", "authenticateSave");
				var cancelButton = document.createElement("input");
					cancelButton.setAttribute("type", "button");
					cancelButton.setAttribute("value", "Cancel");
					cancelButton.setAttribute("onclick", "if (typeof $.modal !== 'undefined') $.modal.close();");
				var formEl = document.createElement("form");
					formEl.setAttribute("name","saveForm");
					formEl.setAttribute("id","saveForm");
					formEl.setAttribute("method","POST");
				ccLabel.appendChild(ccElement);
				divTag1.appendChild(ccLabel);
				amLabel.appendChild(amElement);
				divTag3.appendChild(amLabel);
				divTag2.appendChild(saveButton);
				divTag2.appendChild(cancelButton);
				formEl.appendChild(divTag1);
				formEl.appendChild(divTag3);
				formEl.appendChild(divTag2);
				maindivTag.appendChild(hElement);
				maindivTag.appendChild(formEl);
				$('.simplemodal-data').append(maindivTag);
				return false;
			}else{
				return false;
			}
		});
		
		$('#FinalPaymentAuthenticate').click(function (e) {
			var flag1	=	false;
				if(parseFloat(document.getElementById("totalDueAmt").value)>0){
					flag1= true;
				}
			if(flag1){
				$('#patientCategory-content').modal();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Business Authentication";
				var maindivTag = document.createElement("div");
					maindivTag.setAttribute("id", "divContainer");
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.innerHTML = "User Name";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", 'text');
					ccElement.setAttribute("name", "userName");
					ccElement.setAttribute("id", "userName");
					ccElement.setAttribute('class','input_field_medium validate[required]');
				var divTag3 = document.createElement("div");
					divTag3.className = 'formContainer';
				var amLabel = document.createElement("div");
					amLabel.className = 'label';
					amLabel.innerHTML = "Password";
				var amElement = document.createElement("input");
					amElement.setAttribute("type", 'password');
					amElement.setAttribute("name", "password");
					amElement.setAttribute("id", "password");
					amElement.setAttribute('class','input_field_medium validate[required]');	
				var saveButton = document.createElement("input");
					saveButton.setAttribute("type", "button");
					saveButton.setAttribute("value", "Authenticate");
					saveButton.setAttribute("name", "authenticateSave");
					saveButton.setAttribute("id", "authenticateSave");
				var cancelButton = document.createElement("input");
					cancelButton.setAttribute("type", "button");
					cancelButton.setAttribute("value", "Cancel");
					cancelButton.setAttribute("onclick","$.modal.close();");
				var formEl = document.createElement("form");
					formEl.setAttribute("name","saveForm");
					formEl.setAttribute("id","saveForm");
					formEl.setAttribute("method","POST");
				ccLabel.appendChild(ccElement);
				divTag1.appendChild(ccLabel);
				amLabel.appendChild(amElement);
				divTag3.appendChild(amLabel);
				divTag2.appendChild(saveButton);
				divTag2.appendChild(cancelButton);
				formEl.appendChild(divTag1);
				formEl.appendChild(divTag3);
				formEl.appendChild(divTag2);
				maindivTag.appendChild(hElement);
				maindivTag.appendChild(formEl);
				$('.simplemodal-data').append(maindivTag);
				return false;
			}else{
				return false;
			}
		});
		
		$('#discountAuthenticate').click(function (e) {
		    $('#patientCategory-content').modal();
		    
		    var hElement = document.createElement("h3");
		    hElement.innerHTML = "Business Authentication";

		    var maindivTag = document.createElement("div");
		    maindivTag.setAttribute("id", "divContainer");

		    var divTag1 = document.createElement("div");
		    divTag1.className = 'formContainer';

		    var ccLabel = document.createElement("div");
		    ccLabel.className = 'label';
		    ccLabel.innerHTML = "User Name";

		    var divTag2 = document.createElement("div");
		    divTag2.className = 'formContainer';

		    var ccElement = document.createElement("input");
		    ccElement.setAttribute("type", 'text');
		    ccElement.setAttribute("name", "userName");
		    ccElement.setAttribute("id", "userName");
		    ccElement.setAttribute('class', 'input_field_medium validate[required]');

		    var divTag3 = document.createElement("div");
		    divTag3.className = 'formContainer';

		    var amLabel = document.createElement("div");
		    amLabel.className = 'label';
		    amLabel.innerHTML = "Password";

		    var amElement = document.createElement("input");
		    amElement.setAttribute("type", 'password');
		    amElement.setAttribute("name", "password");
		    amElement.setAttribute("id", "password");
		    amElement.setAttribute('class', 'input_field_medium validate[required]');

		    var saveButton = document.createElement("input");
		    saveButton.setAttribute("type", "button");
		    saveButton.setAttribute("value", "Authenticate");
		    saveButton.setAttribute("name", "authenticateSave");
		    saveButton.setAttribute("id", "authenticateSave");

		    var cancelButton = document.createElement("input");
		    cancelButton.setAttribute("type", "button");
		    cancelButton.setAttribute("value", "Cancel");
		    
		    // Fixing modal close function
		    cancelButton.onclick = function () {
		        $.modal.close();
		    };

		    var formEl = document.createElement("form");
		    formEl.setAttribute("name", "saveForm");
		    formEl.setAttribute("id", "saveForm");
		    formEl.setAttribute("method", "POST");

		    ccLabel.appendChild(ccElement);
		    divTag1.appendChild(ccLabel);
		    amLabel.appendChild(amElement);
		    divTag3.appendChild(amLabel);
		    divTag2.appendChild(saveButton);
		    divTag2.appendChild(cancelButton);
		    formEl.appendChild(divTag1);
		    formEl.appendChild(divTag3);
		    formEl.appendChild(divTag2);
		    maindivTag.appendChild(hElement);
		    maindivTag.appendChild(formEl);
		    
		    $('.simplemodal-data').append(maindivTag);

		    return false;
		});

		$('#discountAuthenticate1').click(function (e) {
			var flag1= true;
			
			if(flag1){
				$('#patientCategory-content').modal();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Business Authentication";
				var maindivTag = document.createElement("div");
					maindivTag.setAttribute("id", "divContainer");
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.innerHTML = "User Name";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", 'text');
					ccElement.setAttribute("name", "userName");
					ccElement.setAttribute("id", "userName");
					ccElement.setAttribute('class','input_field_medium validate[required]');
				var divTag3 = document.createElement("div");
					divTag3.className = 'formContainer';
				var amLabel = document.createElement("div");
					amLabel.className = 'label';
					amLabel.innerHTML = "Password";
				var amElement = document.createElement("input");
					amElement.setAttribute("type", 'password');
					amElement.setAttribute("name", "password");
					amElement.setAttribute("id", "password");
					amElement.setAttribute('class','input_field_medium validate[required]');	
				var saveButton = document.createElement("input");
					saveButton.setAttribute("type", "button");
					saveButton.setAttribute("value", "Authenticate");
					saveButton.setAttribute("name", "authenticateSave");
					saveButton.setAttribute("id", "authenticateSave");
				var cancelButton = document.createElement("input");
					cancelButton.setAttribute("type", "button");
					cancelButton.setAttribute("value", "Cancel");
					cancelButton.setAttribute("onclick","$.modal.close();");
				var formEl = document.createElement("form");
					formEl.setAttribute("name","saveForm");
					formEl.setAttribute("id","saveForm");
					formEl.setAttribute("method","POST");
				ccLabel.appendChild(ccElement);
				divTag1.appendChild(ccLabel);
				amLabel.appendChild(amElement);
				divTag3.appendChild(amLabel);
				divTag2.appendChild(saveButton);
				divTag2.appendChild(cancelButton);
				formEl.appendChild(divTag1);
				formEl.appendChild(divTag3);
				formEl.appendChild(divTag2);
				maindivTag.appendChild(hElement);
				maindivTag.appendChild(formEl);
				$('.simplemodal-data').append(maindivTag);
				return false;
			}else{
				return false;
			}
		});
		
		$('#billAuthenticate').click(function (e) {
			var flag1	=	true;
			/*var length = document.getElementById("length").value;
			for(var j=1;j<=length;j++){
				if((document.getElementById("authorize"+j).checked)){
					flag1= true;
				}
			}*/
			if(flag1){
				$('#patientCategory-content').modal();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Business Authentication";
				var maindivTag = document.createElement("div");
					maindivTag.setAttribute("id", "divContainer");
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.innerHTML = "User Name";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", 'text');
					ccElement.setAttribute("name", "userName");
					ccElement.setAttribute("id", "userName");
					ccElement.setAttribute('class','input_field_medium validate[required]');
				var divTag3 = document.createElement("div");
					divTag3.className = 'formContainer';
				var amLabel = document.createElement("div");
					amLabel.className = 'label';
					amLabel.innerHTML = "Password";
				var amElement = document.createElement("input");
					amElement.setAttribute("type", 'password');
					amElement.setAttribute("name", "password");
					amElement.setAttribute("id", "password");
					amElement.setAttribute('class','input_field_medium validate[required]');	
				var saveButton = document.createElement("input");
					saveButton.setAttribute("type", "button");
					saveButton.setAttribute("value", "Authenticate");
					saveButton.setAttribute("name", "authenticateSave");
					saveButton.setAttribute("id", "authenticateSave");
				var cancelButton = document.createElement("input");
					cancelButton.setAttribute("type", "button");
					cancelButton.setAttribute("value", "Cancel");
					cancelButton.addEventListener('click', function() {$.modal.close();});  // Close the modal
				var formEl = document.createElement("form");
					formEl.setAttribute("name","saveForm");
					formEl.setAttribute("id","saveForm");
					formEl.setAttribute("method","POST");
				ccLabel.appendChild(ccElement);
				divTag1.appendChild(ccLabel);
				amLabel.appendChild(amElement);
				divTag3.appendChild(amLabel);
				divTag2.appendChild(saveButton);
				divTag2.appendChild(cancelButton);
				formEl.appendChild(divTag1);
				formEl.appendChild(divTag3);
				formEl.appendChild(divTag2);
				maindivTag.appendChild(hElement);
				maindivTag.appendChild(formEl);
				$('.simplemodal-data').append(maindivTag);
				return false;
			}else{
				return false;
			}
		});
		
		
		
		
		$('#authenticateABC').click(function (e) {
		
		var flag1	=	true;
			/*var length = document.getElementById("length").value;
			for(var j=1;j<=length;j++){
				if((document.getElementById("authorize"+j).checked)){
					flag1= true;
				}
			}*/
			if(flag1){
			$('#authenticateABC-content').modal();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Business Authentication";
				var maindivTag = document.createElement("div");
					maindivTag.setAttribute("id", "divContainer");
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.innerHTML = "User Name";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", 'text');
					ccElement.setAttribute("name", "userName");
					ccElement.setAttribute("id", "userName");
					ccElement.setAttribute('class','input_field_medium validate[required]');
				var divTag3 = document.createElement("div");
					divTag3.className = 'formContainer';
				var amLabel = document.createElement("div");
					amLabel.className = 'label';
					amLabel.innerHTML = "Password";
				var amElement = document.createElement("input");
					amElement.setAttribute("type", 'password');
					amElement.setAttribute("name", "password");
					amElement.setAttribute("id", "password");
					amElement.setAttribute('class','input_field_medium validate[required]');	
				var saveButton = document.createElement("input");
					saveButton.setAttribute("type", "button");
					saveButton.setAttribute("value", "Authenticate");
					saveButton.setAttribute("name", "authenticateSave");
					saveButton.setAttribute("id", "authenticateSave");
					var cancelButton = document.createElement("input");
					cancelButton.setAttribute("type", "button");
					cancelButton.setAttribute("value", "Cancel");
					$(cancelButton).click(function() {
					    if (typeof $.modal !== "undefined" && $.modal.close) {
					        $.modal.close();  // For SimpleModal
					    } else if ($('#authenticateABC-content').hasClass('modal')) {
					        $('#authenticateABC-content').modal('hide'); // For Bootstrap
					    } else if ($('#authenticateABC-content').hasClass('ui-dialog-content')) {
					        $('#authenticateABC-content').dialog("close"); // For jQuery UI
					    } else {
					        console.error("No supported modal library found.");
					    }
					});
				var formEl = document.createElement("form");
					formEl.setAttribute("name","saveForm");
					formEl.setAttribute("id","saveForm");
					formEl.setAttribute("method","POST");
		ccLabel.appendChild(ccElement);
				divTag1.appendChild(ccLabel);
				amLabel.appendChild(amElement);
				divTag3.appendChild(amLabel);
				divTag2.appendChild(saveButton);
				divTag2.appendChild(cancelButton);
				formEl.appendChild(divTag1);
				formEl.appendChild(divTag3);
				formEl.appendChild(divTag2);
				maindivTag.appendChild(hElement);
				maindivTag.appendChild(formEl);
				$('.simplemodal-data').append(maindivTag);
				return false;
			}else{
				return false;
			}
		});
		
			
	});
	