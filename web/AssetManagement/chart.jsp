<html>
<head>
<style>
.growthChart{
height:auto;
width:auto;
margin:auto;
left:0px;
border:4px Solid Black;
padding:50px;
}
</style>
</head>
<body>
<div id="content">
		<div id="wrapper">
<div class="growthChart">
	<canvas id="line-chart" width="800" height="450"></canvas>
</div>
</div></div>
</body>
<script src="autocompleteManager/ChartCGSL.js"></script>
<script>
new Chart(document.getElementById("line-chart"), {
  type: 'line',
  data: {
    labels: ['3 Months','6 Months','9 Months','12 Months','15 Months','18 Months','21 Months','24 Months','27 Months','30 Months'],
    datasets: [{ 
        data: [86,214,306,406,507,611,733,821,1183,2078],
        label: "Height",
        borderColor: "#3e95cd",
        fill: false
      }, { 
        data: [282,350,411,502,635,809,947,1402,2700,3267],
        label: "Weight",
        borderColor: "#8e5ea2",
        fill: false
      }, { 
        data: [168,170,178,190,203,276,408,547,675,734],
        label: "Age",
       borderColor: "#3cba9f",
        fill: false
      }, { 
        data: [40,20,10,16,24,38,74,167,508,784],
       label: "Head  Circumference",
        borderColor: "#e8c3b9",
        fill: false
      }, { 
        data: [6,13,22,32,67,79,82,172,312,433],
       label: "",
       borderColor: "#c45850",
        fill: false
      }
    ]
  },
  options: {
    title: {
      display: true,
      text: 'Growth chart'
    }
  }
});
</script>
</html>