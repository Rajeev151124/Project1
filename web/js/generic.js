

$(document).ready(function() {
	// Disable autocomplete for all text input fields in the form
	$("input[type=text]").attr("autocomplete", "off");
});

var bg = '#6DEFE8';
function generatePDF(ori, title, date, id, username) {
    var data = false;
    var d = new Date();
    var hours = d.getHours();
    var minutes = d.getMinutes();
    var ampm = hours >= 12 ? 'PM' : 'AM';
    hours = d.getHours() % 12;
    hours = d.getHours() ? d.getHours() : 12;
    minutes = d.getMinutes() < 10 ? '0' + d.getMinutes() : minutes;
    var datetime = d.getDate() + "." + (d.getMonth() + 1) + "." + d.getFullYear() + "  " + hours + ':' + minutes + ' ' + ampm;
    var otArr = new Array();
    var dta = $(id).dataTable();
    var filteredrows = $(id).dataTable()._('tr', {
        "filter": "applied",
        "search": "applied"
    });
    $(id + ' thead tr').each(function(i) {
        x = $(this).children();
        var headArr = new Array();
        x.each(function() {
            if (($(this).text()) === 'Date' || ($(this).text()) === 'Bill Date') {
                headArr.push({
                    text: "Generated   " + $(this).text(),
                    bold: true,
                    fillColor: bg
                });
            } else if (($(this).text()) === 'Discharge Date') {
                headArr.push({
                    text: "Discharge_Date",
                    bold: true,
                    fillColor: bg
                });
            } else if (($(this).text()) === 'Invoice Date') {
                headArr.push({
                    text: "Invoice_Date",
                    bold: true,
                    fillColor: bg
                });
            } else if (($(this).text()) === 'Admit date') {
                headArr.push({
                    text: "Admit_Date",
                    bold: true,
                    fillColor: bg
                });
            } else if (($(this).text()) === 'DOA') {
                headArr.push({
                    text: "Date of        Admission",
                    bold: true,
                    fillColor: bg
                });
            } else if (($(this).text()) === 'Exp Date') {
                headArr.push({
                    text: "Expire_Date",
                    bold: true,
                    fillColor: bg
                });
            } else {
                headArr.push({
                    text: $(this).text(),
                    bold: true,
                    fillColor: bg
                });
            }
        });
        otArr.push(headArr);
    });
    var fontSizeSet = 0;
    if (otArr[0].length > 17) {
        fontSizeSet = 6
    } else if (otArr[0].length >= 16) {
        fontSizeSet = 7
    } else {
        fontSizeSet = 8
    }

    var countRow = 0;
    var ss = 0;
    $.each(filteredrows, function(i, row) {
        ss = ss + 1;
        var fill = '';
        if (i % 2 === 0)
            fill = 'white';
        else
            fill = '#EBF3A3';
        if (null != row) {
            data = true;
            var innerArr = new Array();
            var fold = false;

            $.each(row, function(j, k) {
                if (otArr[0].length >= 17) {
                    k = k.replace(/(.{12})/g, '$1 ');
                } else if (otArr[0].length >= 16) {
                    k = k.replace(/(.{15})/g, '$1 ');
                } else {
                    k = k.replace(/(.{20})/g, '$1 ');
                }

                if (!isNaN(k)) {
                    if (k.length > 11 && !ori) {
                        fold = true;
                        innerArr.push({
                            text: k.replace(/(.{15})/g, '$1 '),
                            bold: true,
                            alignment: 'right',
                            fontSize: 7,
                            fillColor: fill,
                            noWrap: false,
                            style: 'wrapText'

                        });
                    } else {
                        if (fold) {
                            innerArr.push({
                                text: k.replace(/(.{15})/g, '$1 '),
                                alignment: 'right',
                                fontSize: 7,
                                fillColor: fill,
                                noWrap: false,
                                style: 'wrapText'
                            });
                        } else {
                            if (j == 0) {
                                innerArr.push({
                                    text: ss + '',
                                    alignment: 'left',
                                    fillColor: fill,
                                    noWrap: false,
                                    style: 'wrapText'
                                });
                            } else {
                                innerArr.push({
                                    text: k.replace(/(.{15})/g, '$1'),
                                    alignment: 'left',
                                    fillColor: fill,
                                    noWrap: false,
                                    style: 'wrapText'
                                });
                            }
                        }
                    }
                } else {
                    if (isValidDate(k, 'dd/mm/yyyy')) {
                        innerArr.push({
                            text: k.replace(/(.{15})/g, '$1 '),
                            alignment: 'center',
                            fontSize: 7,
                            fillColor: fill,
                            noWrap: false,
                            style: 'wrapText'
                        });
                    } else {
                        innerArr.push({
                            text: k.replace(/(.{15})/g, '$1\u200B'),
                            alignment: 'left',
                            fillColor: fill,
                            noWrap: false,
                            style: 'wrapText'
                        });
                    }
                }
            });
            otArr.push(innerArr);
        } else
            data = false;
    });

    $(id + ' tfoot tr').each(function(i) {
        x = $(this).children();
        var itArr = new Array();
        var font = false;
        x.each(function() {
            if (!isNaN($(this).text())) {
                if (($(this).text()).length > 11) {
                    font = true;
                    itArr.push({
                        text: $(this).text(),
                        bold: true,
                        alignment: 'right',
                        fontSize: 7,
                        fillColor: bg
                    });
                } else {
                    if (font && !ori) {
                        itArr.push({
                            text: $(this).text(),
                            bold: true,
                            alignment: 'right',
                            fontSize: 6,
                            fillColor: bg
                        });
                    } else {
                        itArr.push({
                            text: $(this).text(),
                            bold: true,
                            alignment: 'right',
                            fillColor: bg
                        });
                    }

                }
            } else {
                itArr.push({
                    text: $(this).text(),
                    bold: true,
                    fillColor: bg
                });
            }
        });
        otArr.push(itArr);
    });
    var pageOrientation;
    if (ori)
        pageOrientation = 'portrait';
    else
        pageOrientation = 'landscape';

    var docDefinition = {

        pageSize: 'A4',
        pageOrientation: pageOrientation,
        // [left, top, right, bottom] or [horizontal, vertical] or just a number
        // for equal margins
        pageMargins: [10, 45, 10, 40],
        footer: function(currentPage, pageCount) {
            return {
                margin: [20, 0, 20, 22],
                fontSize: 8,
                columns: [{
                    text: '' + datetime,
                    alignment: 'left',
                    bold: true
                }, {
                    text: 'Page ' + currentPage.toString() + ' of ' + pageCount,
                    alignment: 'center',
                    bold: true
                }, {
                    text: username,
                    alignment: 'right',
                    bold: true
                }]
            };
        },
        header: {
            margin: [20, 10, 20, 0],
            columns: [/*{
					{
						image : 'data:image/png;base64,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',
						height : 30,
						width : 70,
						alignment : 'center'
					},
					},*/
            {
                text: title.toUpperCase() + '\n' + date.toUpperCase(),
                margin: [-70, 0, 0, 0],
                alignment: 'center',
                fontSize: 10,
                bold: true
            }]
        },
        content: [{
            // widths: Array(otArr[0].length).fill('*'),
            widths: Array(otArr[0].length).fill('100%'),
            noWrap: false,
            style: 'wrapText',
            table: {
                headerRows: 1,
                noWrap: false,
                body: otArr,
                tableLayout: 'fixed',
                style: 'wrapText'
            },
            layout: {
                hLineWidth: () => 0.5,
                vLineWidth: () => 0.5,
                hLineColor: () => '#aaa',
                vLineColor: () => '#aaa'
            },
            style: {
                fontSize: 7,
                tableLayout: 'fixed',
                wrapText: {
                    noWrap: false
                }
            },
            defaultStyle: {
                fontSize: 6,
                noWrap: false
            },
            layout: 'fixed',
            fontSize: fontSizeSet
        }]
    };
    if (data) {
        pdfMake.createPdf(docDefinition).download(title + '_' + date + '.pdf');
    } else {
        alert("No data available in table.");
    }
}

function generatePDF1(ori, title, date, id, username,fontsize) {
	var data = false;
	var d = new Date();
	var hours = d.getHours();
	var minutes = d.getMinutes();
	var ampm = hours >= 12 ? 'PM' : 'AM';
	hours = d.getHours() % 12;
	hours = d.getHours() ? d.getHours() : 12;
	minutes = d.getMinutes() < 10 ? '0' + d.getMinutes() : minutes;
	var datetime = d.getDate() + "." + (d.getMonth() + 1) + "."
			+ d.getFullYear() + "  " + hours + ':' + minutes + ' ' + ampm;
	var otArr = new Array();
	var dta = $(id).dataTable();
	var filteredrows = $(id).dataTable()._('tr', {"filter": "applied","search":"applied"});
	$(id + ' thead tr').each(
			function(i) {
				x = $(this).children();
				var headArr = new Array();
				x.each(function() {
					if (($(this).text()) === 'Date' || ($(this).text()) === 'Bill Date') {
						headArr.push({
							text : "Generated   " + $(this).text(),
							bold : true,
							fillColor:bg
						});
					} else if(($(this).text()) === 'Discharge Date'){
						headArr.push({
							text : "Discharge_Date",
							bold : true,
							fillColor:bg
						});
					} else if(($(this).text()) === 'Invoice Date'){
						headArr.push({
							text : "Invoice_Date",
							bold : true,
							fillColor:bg
						});
					} else if(($(this).text()) === 'Admit date'){
						headArr.push({
							text : "Admit_Date",
							bold : true,
							fillColor:bg
						});
					} else if(($(this).text()) === 'DOA') {
						headArr.push({
							text : "Date of        Admission",
							bold : true,
							fillColor:bg
						});
					} else {
						headArr.push({
							text : $(this).text(),
							bold : true,
							fillColor:bg
						});
					}
				});
				otArr.push(headArr);
			});
			var countRow = 0;
			var ss = 0;
	$.each(filteredrows, function(i, row) {
		ss=ss+1;
	var fill='';
	if(i%2 === 0)
		fill = 'white';
	else
	fill = '#EBF3A3';
		if (null != row) {
			data = true;
			var innerArr = new Array();
			var fold = false;
			$.each(row, function(j, k) {
				if (!isNaN(k)) {
				if(k.length > 11 && !ori)
				{
					fold = true;
					innerArr.push({
						text : k,
						bold : true,
						alignment : 'right',
						fontSize : 7,
						fillColor:fill
					});
				}
				else
				{
				if(fold)
				{
				innerArr.push({
					text :  k,
					alignment : 'right',
					fontSize: 7,
					 fillColor:fill
				});
				}
				else
				{
					if(j==0){
						innerArr.push({
						text :  ss+'',
						alignment : 'left',
						fillColor:fill
						});
					}else{
						innerArr.push({
						text :  k,
						alignment : 'left',
						fillColor:fill
						});
					}
				}
				}
				} else {
				if(isValidDate(k,'dd/mm/yyyy')) {
					innerArr.push({
						text : k,
						alignment : 'center',
						fontSize : 7,
						 fillColor:fill
					});
					}
					else
					{
					innerArr.push({
						text : k,
						alignment : 'left',
						 fillColor:fill
					});
					}
				}
			});
			otArr.push(innerArr);
		} else
			data = false;
	});

	$(id + ' tfoot tr').each(function(i) {
		x = $(this).children();
		var itArr = new Array();
		var font = false;
		x.each(function() {
			if (!isNaN($(this).text())) {
			if(($(this).text()).length > 11)
			{
			font = true;
				itArr.push({
					text : $(this).text(),
					bold : true,
					alignment : 'right',
					fontSize : 7,
					fillColor:bg
				});
			}
			else
			{
				if(font && !ori)
				{
				itArr.push({
					text : $(this).text(),
					bold : true,
					alignment : 'right',
					fontSize: 6,
					fillColor:bg
				});
				}
				else
				{
				itArr.push({
					text : $(this).text(),
					bold : true,
					alignment : 'right',
					fillColor:bg
				});
				}
				
			}
			} else {
				itArr.push({
					text : $(this).text(),
					bold : true,
					fillColor:bg
				});
			}
		});
		otArr.push(itArr);
	});
	var pageOrientation;
	if (ori)
		pageOrientation = 'portrait';
	else
		pageOrientation = 'landscape';
		var size = 0;
		if(fontsize === 0)
			size = 8;
		else if(fontsize === 1)
		 size = 6;
	var docDefinition = {

		pageSize : 'A4',
		pageOrientation : pageOrientation,
		// [left, top, right, bottom] or [horizontal, vertical] or just a number
		// for equal margins
		pageMargins : [ 10, 50, 10, 40  ],
		footer : function(currentPage, pageCount) {
			return {
				margin : [ 20, 5, 20, 22 ],
				fontSize : 8,
				columns : [
						{
							text : '' + datetime,
							alignment : 'left',
							bold : true
						},
						{
							text : 'Page ' + currentPage.toString() + ' of '
									+ pageCount,
							alignment : 'center',
							bold : true
						}, {
							text : username,
							alignment : 'right',
							bold : true
						} ]
			};
		},
		header : {
			margin : [ 20, 10, 20, 0 ],
			columns : [
					/*{
						image : 'data:image/png;base64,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',
					/*{
	//					image : 'data:image/png;base64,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',
						height : 30,
						width : 70,
						alignment : 'center'
					},*/ {
						text : title.toUpperCase() + '\n' + date.toUpperCase(),
						margin : [ -70, 0, 0, 0 ],
						alignment : 'center',
						fontSize : 10,
						bold : true
					} ]
		},
		content : [ {
			widths : [ '*', 'auto', 100, '*' ],
			alignment : 'center',
			table : {
				headerRows : 1,
				alignment : 'center',
				body : otArr
			},
			fontSize : size
		} ]
	};
	if (data) {
		pdfMake.createPdf(docDefinition).download(title + '_' + date + '.pdf');
	} else {
		alert("No data available in table.");
	}
}

var isValidDate = function(value, userFormat) {
	var userFormat = userFormat || 'mm/dd/yyyy', // default format

	delimiter = /[^mdy]/.exec(userFormat)[0], theFormat = userFormat
			.split(delimiter), theDate = value.split(delimiter),

	isDate = function(date, format) {
		var m, d, y
		for ( var i = 0, len = format.length; i < len; i++) {
			if (/m/.test(format[i]))
				m = date[i]
			if (/d/.test(format[i]))
				d = date[i]
			if (/y/.test(format[i]))
				y = date[i]
		}
		return (m > 0 && m < 13 && y && y.length === 4 && d > 0 && d <= (new Date(
				y, m, 0)).getDate())
	}

	return isDate(theDate, theFormat)

}

function getMobileOperatingSystem() {
  var userAgent = navigator.userAgent || navigator.vendor || window.opera;

  if( userAgent.match( /iPad/i ) || userAgent.match( /iPhone/i ) || userAgent.match( /iPod/i ) )
  {
    return 'iOS';
  }
  else if( userAgent.match( /Android/i ) )
  {
    return 'Android';
  }
  else
  {
    return 'unknown';
  }
}

/**
* 
* @author Priyanka
* Determine the browser.
* This function either returns 'chrome', 'firefox', 'opera', 'safari' or 'ie'
*
* @returns {String}
*/
function getBrowser()
{
var isOpera = !!window.opera || navigator.userAgent.indexOf(' OPR/') >= 0;
var isFirefox = typeof InstallTrigger !== 'undefined';
var isSafari = Object.prototype.toString.call(window.HTMLElement).indexOf('Constructor') > 0;
var isChrome = !!window.chrome && !isOpera;
var isIE = /*@cc_on!@*/false || !!document.documentMode;

if(isChrome)
	return 'chrome';
else if(isFirefox)
	return 'firefox';
else if(isOpera)
	return 'opera';
else if(isSafari)
	return 'safari';
else if(isIE)
	return 'ie';
}
/**
 * 
 * @author Priyanka
 * Shows the popups based on OS. Written for Mobile Compatibility.
 * 
 */
function popupdialog(a,b,c)
{
	var targetWin;
	if(getMobileOperatingSystem() === 'Android')
		targetWin = window.open(a,b,c);
	else if(getBrowser() === 'chrome')
		targetWin = window.open(a,b,c);
	else
		targetWin = window.open(a,b,c);
		
}
/*function getMobileOperatingSystem() {
  var userAgent = navigator.userAgent || navigator.vendor || window.opera;
  if( userAgent.match( /iPad/i ) || userAgent.match( /iPhone/i ) || userAgent.match( /iPod/i ) )
  {
    return 'iOS';
  }
  else if( userAgent.match( /Android/i ) )
  {
    return 'Android';
  }
  else
  {
    return 'unknown';
  }
}
*//**
 * 
 * @author Priyanka
 * Shows the popups based on OS. Written for Mobile Compatibility.
 * 
 *//*
function popupdialog(a,b,c)
{
	var targetWin;
	if(getMobileOperatingSystem() === 'Android')
		targetWin = window.open(a,b,c);
	else
		targetWin = window.open(a,b,c);
}*/

