<%@ page import="com.cgsl.neura.administration.PatientRegistrationDAO" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.DonationDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>

<% 
    DecimalFormat df = new DecimalFormat("#0.00");
    Utility util = Utility.getInstance();

    String preDonorId = request.getParameter("preDonorId") != null ? request.getParameter("preDonorId") : "";
    String donorRegId = request.getParameter("donorRegId") != null ? request.getParameter("donorRegId") : "";
    String donorName = "", donorFatherName = "", address = "", bloodGrp = "", mobileNo = "";
    Long bottleNo = 0L;
    String date = "", volume = "";

    if (!preDonorId.isEmpty() && !donorRegId.isEmpty()) {
        DonationDetailsTbl donationDetails = (DonationDetailsTbl) util.getObjectWithTwoConditions("DonationDetailsTbl", "preDonorDetailsTbl.preDonorId", preDonorId, "donorRegTbl.donorId", donorRegId);
        if (donationDetails != null) {
            donorName = donationDetails.getDonorRegTbl().getFirstName() + " " + donationDetails.getDonorRegTbl().getLastName();
            donorFatherName = donationDetails.getDonorRegTbl().getFatherName();
            address = donationDetails.getDonorRegTbl().getAddress1();
            bloodGrp = donationDetails.getDonorRegTbl().getMasterBloodGroupTbl() != null ? donationDetails.getDonorRegTbl().getMasterBloodGroupTbl().getBloodGroupDesc() : "";
            mobileNo = donationDetails.getDonorRegTbl().getPhoneNo();
            bottleNo = donationDetails.getTubeNo();
            date = new SimpleDateFormat("dd/MM/yyyy").format(donationDetails.getGeneratedDate());
            volume = donationDetails.getMasterBloodVolTypeTbl().getVolTypeDesc();
        }
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Voluntary Blood Donor's Card</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            padding: 0;
        }
        .container {
            width: 100%;
            max-width: 800px;
            margin: auto;
            padding: 20px;
        }
        .header {
            text-align: center;
            margin-bottom: 20px;
        }
        .header img {
            width: 90%;
            height: auto;
        }
        .section {
            margin-bottom: 15px;
        }
        .section strong {
            display: block;
            text-align: center;
            font-size: 18px;
        }
        .info {
            display: flex;
            justify-content: space-between;
        }
        .info p {
            margin: 5px 0;
        }
        .table {
            width: 30%;
            border-collapse: collapse;
            margin-top: 10px;
        }
        .table th, .table td {
            border: 1px solid black;
            padding: 8px;
            text-align: center;
        }
        .signature {
            text-align: right;
            margin-top: 20px;
        }
        @media print {
            body {
                margin: 0;
                padding: 0;
            }
            .container {
                width: 100%;
                max-width: none;
                padding: 0;
            }
        }
    </style>
    <script>
        window.onload = function () {
            window.print();
        };
    </script>
</head>
<body>

<div class="container">
    <div class="header">
        <img src="images/Print_logos/logoAndAddress.png" alt="Hospital Logo">
    </div>

    <div class="section">
        <strong>VOLUNTARY BLOOD DONOR'S CARD<br>BLOOD BANK</strong>
    </div>

    <div class="info">
        <div>
            <p><strong>Name:</strong> <%= donorName %></p>
            <p><strong>Father's/Husband's Name:</strong> <%= donorFatherName %></p>
            <p><strong>Address:</strong> <%= address %></p>
            <p><strong>Blood Group:</strong> <%= bloodGrp %></p>
        </div>

        <table class="table">
            <tr>
                <th>S.No</th>
                <th>No. of Units</th>
                <th>Date</th>
                <th>Location</th>
            </tr>
            <tr>
                <td>1</td>
                <td><%= volume %></td>
                <td><%= date %></td>
                <td></td>
            </tr>
            <tr>
                <td>2</td>
                <td></td>
                <td></td>
                <td></td>
            </tr>
            <tr>
                <td>3</td>
                <td></td>
                <td></td>
                <td></td>
            </tr>
            <tr>
                <td>4</td>
                <td></td>
                <td></td>
                <td></td>
            </tr>
        </table>
    </div>

    <div class="section">
        <p>(i) This donation entitles the availability of blood for the donor and family to the extent donated.</p>
        <p>(ii) This entitlement is valid for one year, subject to the availability of blood.</p>
        <p>(iii) This card is acceptable in all Regional Blood Transfusion Centres, Indian Red Cross Blood Bank, and all government blood banks.</p>
    </div>

    <div class="signature">
        <p>Signature of Medical Officer</p>
    </div>

    <hr>

    <div class="section">
        <p>This is to certify that Sri / Smt. whose particulars are given below has donated blood on <%= date %> with Blood Bottle No. <%= bottleNo %>. He/She is recommended/entitled (as per company's rule) for one day's special leave with full pay.</p>
    </div>

    <div class="info">
        <div>
            <p><strong>Name:</strong> <%= donorName %></p>
            <p><strong>Address:</strong> <%= address %></p>
            <p><strong>Personal No.:</strong> <%= mobileNo %></p>
            <p><strong>Department:</strong> ____________________</p>
            <p><strong>Company:</strong> ____________________</p>
        </div>
        <div class="signature">
		<br><br><br><br><br><br><br>
            <p><%= util.getHospitalFullName() %> Hospital Blood Center</p>
            <p>Authorized Signatory</p>
        </div>
    </div>
</div>

</body>
</html>
