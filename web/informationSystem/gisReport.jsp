<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.GISReportVO"%>
<html>
<head>
	<style>
		   html, body, #map-canvas {
        height: 100%;
        margin: 0;
        padding: 0;
      }
	</style>
    <script src="https://maps.googleapis.com/maps/api/js?v=3.exp&sensor=false"></script>
    <script type="text/javascript" src="https://www.google.com/jsapi?.js"></script>
    <script type="text/javascript">
    	
    	function set1(target) {
			document.searchForm.dispatch.value				=	target;
			document.getElementById("searchForm").submit();
		}
    
    	//changesss
    	google.maps.visualRefresh=true;
    	zIndex=100;//used to bring the last infowindow into front    
   
    	google.load( 'visualization', '1', { packages:['corechart'] });
        ChartMarker.prototype = new google.maps.OverlayView;
        ChartMarker.prototype.onAdd = function() {
            $( this.getPanes().overlayMouseTarget ).append( this.$div );
        };

        ChartMarker.prototype.onRemove = function() {
            this.$div.remove();
        };

        ChartMarker.prototype.draw = function() {
            var marker = this;
            var projection = this.getProjection();
            var position = projection.fromLatLngToDivPixel( this.get('position') );

            this.$div.css({
                left: position.x,
                top: position.y,
                display: 'block'
            })

            this.$inner
                    .html( '<img src="' + this.get('image') + '"/>' )
                    .click( function( event ) {
                        var events = marker.get('events');
                        events && events.click( event );
                    });

            this.chart = new google.visualization.PieChart( this.$inner[0] );
            this.chart.draw( this.get('chartData'), this.get('chartOptions') );
        };
		
		//To translate a coordinates into their address location
		function codeLatLng(input,marker,event) {
			var point ="";
			var a = ""+input+"";
			var latlngStr = a.split(",");
			var lat = parseFloat(latlngStr[0].substr(1));
			var lng = parseFloat(latlngStr[1]);
			var latlng = new google.maps.LatLng(lat, lng);
			geocoder.geocode({'latLng': latlng}, function(results, status) {
				if (status == google.maps.GeocoderStatus.OK) {
					if (results[3]) {
						point=results[3].formatted_address;
					} else {
						alert('No results found');
					}
				}else {
					alert('Geocoder failed due to: ' + status);
				}
				
				if(!marker.get('infowindow')){//create only 1 infowindow per marker
					var node        = document.createElement('div'),
					chart       	= new google.visualization.PieChart(node),
					options 		= { title:'Event : '+event.type+'  Location : '+point,
										width:400,
										height:200,
										/*slices: {0: {color: 'orange'}, 1:{color: 'green'},  2:{color: 'yellow'}, 3: {color: 'blue'}, 4:{color: 'red'}},*/
					};
					chart.draw(marker.chartData, options);
					marker.set('infowindow',new google.maps.InfoWindow({content:node,
															position:marker.position,
															map:marker.getMap()}));
					$(node).click(function(){marker.infowindow.setZIndex(zIndex++);})
					
					//To drilldown nd rollup action based on flag value....
					google.visualization.events.addListener(chart, 'select', function(){
			<%			if(Integer.parseInt(request.getAttribute("flag").toString())==0){%>
							var row 		= 	chart.getSelection()[0].row;
							var element 	= 	marker.chartData.getValue(row, 0);
							var count 		= 	marker.chartData.getValue(row, 1);
							document.getElementById("disease").value=element;
							var temp=point.split(",");
							document.getElementById("state").value=temp[0];
							set1('drillDown');
			<%			}else{%>
							set1('rollUp');
			<%			}%>
						//alert('selected: ' + element+' with count '+count+ ' at location '+ point);
					});
					
				}
				marker.infowindow.setZIndex(zIndex++);
				marker.infowindow.open(marker.getMap());
			});
		}

        function drawChart(marker, event)   {
			codeLatLng(marker.position,marker,event);
        }
		
        function ChartMarker( options ) {
            this.setValues( options );
            this.$inner = $('<div>').css({
                position: 'relative',
                left: '-50%', top: '-50%',
                width: options.width,
                height: options.height,
                fontSize: '1px',
                lineHeight: '1px',
                padding: '2px',
                backgroundColor: 'transparent',
                cursor: 'default'
            });
            this.$div = $('<div>')
                    .append( this.$inner )
                    .css({
                        position: 'absolute',
                        display: 'none'
                    });
        };
  
        var map;
        var geocoder;
        function initialize() {
		<%	ArrayList list	=	new ArrayList();
			if(request.getAttribute("list")!=null){
				list=(ArrayList)request.getAttribute("list");
        	}    %>
        	geocoder 	= 	new google.maps.Geocoder();
            var latLng 	= 	new google.maps.LatLng(21.1458004, 79.0881546);
            var mapOptions = {
                center: latLng,
                zoom: 5,
                mapTypeId: google.maps.MapTypeId.ROADMAP
            };
            
            map = new google.maps.Map(document.getElementById("map_canvas"),mapOptions);
			<%	ArrayList tempList=new ArrayList();
				Iterator it=list.iterator();
				int i=1;
				int state=1;
				while(it.hasNext()){
					GISReportVO vo=(GISReportVO)it.next();
					if(!tempList.contains(vo.getState())){
						tempList.add(vo.getState());
						boolean chFlag = false;
						boolean deFlag = false;
						boolean tuFlag = false;		%>
						var finalArray = new Array();
			<%			Iterator iit=list.iterator();
						while(iit.hasNext()){
							GISReportVO ivo=(GISReportVO)iit.next();
							if(ivo.getState().equalsIgnoreCase(vo.getState())) {
								if(ivo.getDisease().equalsIgnoreCase("Cholera")) { 
									chFlag = true;	%>
									var myArray = new Array();
									myArray.push('<%=ivo.getDisease()%>');
									myArray.push('<%=ivo.getCount()%>');
									finalArray.push(myArray);
						<%		} else if(ivo.getDisease().equalsIgnoreCase("Dengue")) { 
									deFlag = true;	%>
									var myArray = new Array();
									myArray.push('<%=ivo.getDisease()%>');
									myArray.push('<%=ivo.getCount()%>');
									finalArray.push(myArray);
						<%		} else if(ivo.getDisease().equalsIgnoreCase("Tuberculosis")) { 
									tuFlag = true;	%>
									var myArray = new Array();
									myArray.push('<%=ivo.getDisease()%>');
									myArray.push('<%=ivo.getCount()%>');
									finalArray.push(myArray);
						<%		}
							}
						} 
						if(!chFlag) { %>
							var myArray = new Array();
							myArray.push('Cholera');
							myArray.push('0');
							finalArray.push(myArray);
					<%	} if(!deFlag) {%>	
							var myArray = new Array();
							myArray.push('Dengue');
							myArray.push('0');
							finalArray.push(myArray);
					<%	} if(!tuFlag) {%>	
							var myArray = new Array();
							myArray.push('Tuberculosis');
							myArray.push('0');
							finalArray.push(myArray);
					<%	} 	%>								
						getCoords('<%=vo.getState()%>', function(latLng,finalArray) {
							var test_arr;
							test_arr = latLng;
							var location = new google.maps.LatLng(test_arr[0],test_arr[1])
						  /*var data = google.visualization.arrayToDataTable(
								//[ 'Disease', 'Count Per Location' ],[ 'Malaria', 60 ],[ 'Dengue', 50 ],[ 'Typhoid',40 ]
								finalArray
							);*/
							//console.log(finalArray);
							var data = new google.visualization.DataTable();
							data.addColumn('string','Disease');
							data.addColumn('number','Count');
							data.addRows(finalArray.length);
							for(var i=0;i<finalArray.length;i++){
								data.setCell(i,0,finalArray[i][0]);
								var t = finalArray[i][1].split("]");
								data.setCell(i,1,Number(t[0]));
							}
							
							var options = {
								enableInteractivity: false,
								fontSize: 8,
								backgroundColor: 'transparent',
								legend: {position: 'none'},
								//slices: {0: {color: 'orange'}, 1:{color: 'green'}, 2:{color: 'yellow'}}
							};
							(function(location,data){//chnge
								var marker = new ChartMarker({
									//raiseOnDrag: true,		//To adjust the size of marker auto...
									map: map,
									position: location,
									width: '100px',
									height: '50px',
									chartData: data,
									chartOptions: options,
									events: {
										click: function( event ) {
											drawChart(marker,event)
										}
									}
								});
							})(location,data,options)//chnge
						},finalArray);
			<%			state++;	
					}
					i++;
				}	%>
        }//End of Intialization
        
        //Function to map the name into address...
        function getCoords(address, callback,finalArray) {
			 var latLng = [];
        	  geocoder.geocode( { 'address': address}, function(results, status)  {
        	    			if (status == google.maps.GeocoderStatus.OK) {
								latLng.push(results[0].geometry.location.lat());
								latLng.push(results[0].geometry.location.lng());
								callback(latLng,finalArray);
        	      			} else {
        	      				alert('Geocode was not successful for the following reason: ' + status);
        	    			}
        	  		});//End of geocoder....
        }//End of function
        google.maps.event.addDomListener(window, 'load', initialize);
    </script>
</head>
<body >
	<form id="searchForm" name="searchForm" action="gisDrillDown.do" method="post">
		<!--<div id="panel">
			<input id="address" type="textbox" value="Hyderabad,India">
			<input type="button" value="Search" onclick="codeAddress()">
		</div> -->
		<div id="map_canvas" style="width: 100%; height: 485px;"></div>
		<input type="hidden" name="disease" id="disease"  />
		<input type="hidden" name="state" id="state"  />
		<input type="hidden" name="dispatch" id="dispatch"/>

	</form>
</body>
</html>