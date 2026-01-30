/*package com.cgsl.neura.utility;

import java.io.File;
import java.io.FileOutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.Properties;

import org.apache.log4j.Logger;

import com.cgsl.neura.bean.DrugsReturnVO;
import com.cgsl.neura.bean.DrugsVo;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.IndentVO;
import com.cgsl.neura.bean.MasterBillHeadsTbl;
import com.cgsl.neura.bean.MasterContainerTypeTbl;
import com.cgsl.neura.bean.MasterCountryTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterEmpTypeTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterLanguageTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MasterMethodologySpTbl;
import com.cgsl.neura.bean.MasterRoleTbl;
import com.cgsl.neura.bean.MasterRouteTbl;
import com.cgsl.neura.bean.MasterSpecimenSpTbl;
import com.cgsl.neura.bean.MasterSpecimenVolSpTbl;
import com.cgsl.neura.bean.MasterStateTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MasterTestgroupTbl;
import com.cgsl.neura.bean.MasterTitleTbl;
import com.cgsl.neura.bean.MasterUomSpTbl;
import com.cgsl.neura.bean.MatRouteAssgnTbl;
import com.cgsl.neura.bean.MsCustAcctAssgnSpTbl;
import com.cgsl.neura.bean.MsCustAcctGrpSpTbl;
import com.cgsl.neura.bean.MsCustomerSpTbl;
import com.cgsl.neura.bean.MsFormOfDosageSpTbl;
import com.cgsl.neura.bean.MsGlAccountSpTbl;
import com.cgsl.neura.bean.MsLaboratorySpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.MsMaterialPackGroupSpTbl;
import com.cgsl.neura.bean.MsMaterialTypeSpTbl;
import com.cgsl.neura.bean.MsPcPlantAssgnSpTbl;
import com.cgsl.neura.bean.MsPlantSpTbl;
import com.cgsl.neura.bean.MsPriceControlTbl;
import com.cgsl.neura.bean.MsProfitCenterSpTbl;
import com.cgsl.neura.bean.MsStorageLocAssgnSpTbl;
import com.cgsl.neura.bean.MsStorageLocationSpTbl;
import com.cgsl.neura.bean.MsValuationClassSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PaymentInvoiceVO;
import com.cgsl.neura.bean.PharStockIssueHeaderTbl;
import com.cgsl.neura.bean.RetServiceDrugsItemTbl;
import com.cgsl.neura.bean.SapLogsTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.sap.conn.jco.AbapException;
import com.sap.conn.jco.JCoDestination;
import com.sap.conn.jco.JCoDestinationManager;
import com.sap.conn.jco.JCoException;
import com.sap.conn.jco.JCoFunction;
import com.sap.conn.jco.JCoParameterList;
import com.sap.conn.jco.JCoStructure;
import com.sap.conn.jco.JCoTable;
import com.sap.conn.jco.ext.DestinationDataProvider;

@SuppressWarnings({"unchecked","rawtypes"})
public class JCOUtility {
	static org.apache.log4j.Logger log				=	Logger.getLogger(JCOUtility.class);	
	private static JCOUtility instance = null;	
	public static JCOUtility getInstance() {
		if (instance == null) {
			instance = new JCOUtility();
		}
		return instance;
	}
	private JCOUtility(){
		
	}
	
	static Utility util		  =		Utility.getInstance();
	
	static String ABAP_AS = 	"ABAP_AS_WITHOUT_POOL";
	static String ABAP_AS_POOLED = "ABAP_AS_WITH_POOL";
    static{
    	
        Properties connectProperties = new Properties();
        connectProperties.setProperty(DestinationDataProvider.JCO_ASHOST, util.getPropertyValueByPropertyFileAndPropertyName("jco.properties", "JCO_ASHOST"));
        connectProperties.setProperty(DestinationDataProvider.JCO_SYSNR,  util.getPropertyValueByPropertyFileAndPropertyName("jco.properties", "JCO_SYSNR"));
        connectProperties.setProperty(DestinationDataProvider.JCO_CLIENT, util.getPropertyValueByPropertyFileAndPropertyName("jco.properties", "JCO_CLIENT"));
        connectProperties.setProperty(DestinationDataProvider.JCO_USER,   util.getPropertyValueByPropertyFileAndPropertyName("jco.properties", "JCO_USER"));
        connectProperties.setProperty(DestinationDataProvider.JCO_PASSWD, util.getPropertyValueByPropertyFileAndPropertyName("jco.properties", "JCO_PASSWD"));
        connectProperties.setProperty(DestinationDataProvider.JCO_LANG,   util.getPropertyValueByPropertyFileAndPropertyName("jco.properties", "JCO_LANG"));
        createDestinationDataFile(ABAP_AS, connectProperties);
        connectProperties.setProperty(DestinationDataProvider.JCO_POOL_CAPACITY, util.getPropertyValueByPropertyFileAndPropertyName("jco.properties", "JCO_POOL_CAPACITY"));
        connectProperties.setProperty(DestinationDataProvider.JCO_PEAK_LIMIT,    util.getPropertyValueByPropertyFileAndPropertyName("jco.properties", "JCO_PEAK_LIMIT"));
        createDestinationDataFile(ABAP_AS_POOLED, connectProperties);
    }
    static void createDestinationDataFile(String destinationName, Properties connectProperties){
        File destCfg = new File(destinationName+".jcoDestination");
        try{
            FileOutputStream fos = new FileOutputStream(destCfg, false);
            connectProperties.store(fos, "for tests only !");
            fos.close();
        }catch (Exception e){
            throw new RuntimeException("Unable to create the destination files", e);
        }
    }
    *//*******New Changes completed***//*
    
	public static void step4WorkWithTable() throws JCoException  {
        JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("BAPI_COMPANYCODE_GETLIST");
        if(function == null)
            throw new RuntimeException("BAPI_COMPANYCODE_GETLIST not found in SAP.");
        try {
        	function.execute(destination);
        }catch(AbapException e) {
            System.out.println(e.toString());
            return;
        }
        JCoStructure returnStructure = function.getExportParameterList().getStructure("RETURN");
        if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
           throw new RuntimeException(returnStructure.getString("MESSAGE"));
        }else{
        	System.out.println("Message------"+returnStructure.getString("MESSAGE"));
        }
        JCoTable codes = function.getTableParameterList().getTable("COMPANYCODE_LIST");
        for (int i = 0; i < codes.getNumRows(); i++){
            codes.setRow(i);
         ;
        }
        //move the table cursor to first row
        codes.firstRow();
        for (int i = 0; i < codes.getNumRows(); i++, codes.nextRow()) {
            function = destination.getRepository().getFunction("BAPI_COMPANYCODE_GETDETAIL");
            if (function == null) 
                throw new RuntimeException("BAPI_COMPANYCODE_GETDETAIL not found in SAP.");
            	function.getImportParameterList().setValue("COMPANYCODEID", codes.getString("COMP_CODE"));
            //We do not need the addresses, so set the corresponding parameter to inactive.
            //Inactive parameters will be  either not generated or at least converted.  
            function.getExportParameterList().setActive("COMPANYCODE_ADDRESS",false);
            try{
                function.execute(destination);
            }catch (AbapException e){
                System.out.println(e.toString());
                return;
            }
            returnStructure = function.getExportParameterList().getStructure("RETURN");
            if (! (returnStructure.getString("TYPE").equals("") || returnStructure.getString("TYPE").equals("S") || returnStructure.getString("TYPE").equals("W")) ) {
                throw new RuntimeException(returnStructure.getString("MESSAGE"));
            }else{
            	System.out.println("Message------"+returnStructure.getString("MESSAGE"));
            }
            JCoStructure detail = function.getExportParameterList().getStructure("COMPANYCODE_DETAIL");
            	System.out.println(detail.getString("COMP_CODE") + '\t' + detail.getString("COUNTRY") + '\t' +  detail.getString("CITY"));
        }//for
   }
	
	 --------------------Start of Methods For Inventory Indent ------------------------------
	public Hashtable getStores() throws JCoException  {
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_INDENT_STRGLOC");
		if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_INDENT_STRGLOC not found in SAP.");
        try {
        	function.execute(destination);
        	JCoTable codes = function.getTableParameterList().getTable("T_STR");
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                listOfIds.add(codes.getString("LGORT"));
                ht.put(codes.getString("LGORT"), codes.getString("LGOBE"));
                
            }
            ht.put("Ids", listOfIds);
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return ht;
	}
	
	public Hashtable getIndentIssuingStore() throws JCoException  {
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_INDENT_STORE_DESC");
		if(function == null)
            throw new RuntimeException("ZNR_FM_INDENT_STORE_DESC not found in SAP.");
        try {
        	function.execute(destination);
        	JCoTable codes = function.getTableParameterList().getTable("T_TAB");
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                listOfIds.add(codes.getString("LGORT"));
                ht.put(codes.getString("LGORT"), codes.getString("STRG_DES"));
                
            }
            ht.put("Ids", listOfIds);
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return ht;
	}
	
	public ArrayList<IndentVO> getIndentMaterialDetails(String id,String store) throws JCoException  {
		System.out.println("--------------********getIndentMaterialDetails JCO************-----------");
		String desc	=	null;
		ArrayList<IndentVO> listOfIds	=	new ArrayList();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_INDENT_BATCH_NEW");// Initial ZNR_FM_MATR_INDENT_BATCH
        if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_INDENT_BATCH_NEW not found in SAP.");
        System.out.println("----------ID--------"+id);
        System.out.println("----------Store-----"+store);
        function.getImportParameterList().setValue("LV_MATNR", id);
        function.getImportParameterList().setValue("LV_LGORT", store);
    	try {
        	function.execute(destination);
        	IndentVO bean	=	null;
        	JCoTable codes4 = function.getTableParameterList().getTable("T_MATR");
            for (int i = 0; i < codes4.getNumRows(); i++){
                codes4.setRow(i);
                bean	=	new IndentVO();
                System.out.println("-----------------S.no-----------------"+i);
                
                bean.setMaterialId(codes4.getString("MATNR"));
                //bean.setMaterialName(codes4.getString("MAKTX"));
        		//bean.setBatchNo(codes4.getString("CHARG"));
        		bean.setUom(codes4.getString("MEINS"));
        		bean.setPlant(codes4.getString("WERKS"));
        		bean.setStore(codes4.getString("LGORT"));
        		bean.setQuantOnHand(Double.parseDouble(codes4.getString("LABST")));
               	
                listOfIds.add(bean);
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return listOfIds;	
	}
	
	public String raiseIndent(ArrayList list){
		boolean flag	=	false;
		String indentBy	=	"";
		String indentNo	=	"";
		System.out.println("------raise Indent-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
	        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_INDENT_RESERV");
	        if(function == null)
	            throw new RuntimeException("ZNR_FM_MATR_INDENT_RESERV not found in SAP.");
	        
	        JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_RESERVATION_HEADER");
	        
	        JCoParameterList userChangeInput1=function.getTableParameterList();
	        JCoTable t1 = userChangeInput1.getTable("T_RESERVATION_ITEM");
	        for(int i=0;i<list.size();i++){
	        	IndentVO	bean	=	(IndentVO)list.get(i);
	        	if(i==0){
	        		System.out.println("-----------******Into Structure******-------"+i);
	        		st.setValue("RES_DATE",bean.getCurrDate());
	    	        st.setValue("MOVE_TYPE",301);
	    	        st.setValue("MOVE_PLANT",bean.getIssuePlant());//From Stores and plant
	    	        st.setValue("MOVE_STLOC", bean.getIssueStore());
	    	        indentBy	= bean.getIndentedBy();
	    	    }
	        	t1.appendRow();
		        System.out.println("--------*******In T_RESERVATION_ITEM Table*****-----------"+bean.getMaterialId());
		        System.out.println("----------MATERIAL----------"+bean.getMaterialId());
		        System.out.println("----------PLANT-------------"+bean.getPlant());
		        System.out.println("----------ENTRY_QNT---------"+bean.getReqQuant());
		        t1.setValue("MATERIAL", bean.getMaterialId());
		    	t1.setValue("PLANT", bean.getPlant());//To Store and plant
		    	t1.setValue("STGE_LOC", bean.getStore());
		    	t1.setValue("ENTRY_QNT", bean.getReqQuant());
		    	t1.setValue("MOVEMENT", "X");
	        }
	  
	        function.getImportParameterList().setValue("IS_RESERVATION_HEADER", st);
	        function.getImportParameterList().setValue("INDICATOR", "R");
	        function.getImportParameterList().setValue("IS_INDENTBY", indentBy);
	        try {
	        	function.execute(destination);
	        	flag=true;
	        }catch(AbapException e) {
	        	util.printStackTraceMessage(e);
				log.error(e);
	        }
	        JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
	        if(!returnStructure.isEmpty()){
	        	if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
		        	System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
		        	indentNo	=	"Message in Failure"+"$"+returnStructure.getString("MESSAGE");
		         }else{
		        	 System.out.println("Message-----in succes---"+returnStructure.getString("MESSAGE"));
		        	 indentNo= function.getExportParameterList().getString("RESERVATION")+"$";
		        	 if(indentNo!=null){
		        		 System.out.println("----------indentNo----------"+indentNo);
		        	 }
		         }
	        }
	        
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
		}
		return indentNo;
	}
	
	public ArrayList<IndentVO> getIndentMaterialDetailsForConsumption(String id,String storeId,String locId) throws JCoException  {
		System.out.println("--------------********getIndentMaterialDetailsForConsumption JCO************-----------");
		String desc	=	null;
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		
		ArrayList<IndentVO> listOfIds	=	new ArrayList();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_CONSUMABLE_GOODS_RECPT");
        if(function == null)
            throw new RuntimeException("ZNR_FM_CONSUMABLE_GOODS_RECPT not found in SAP.");
        function.getImportParameterList().setValue("IV_MATNR", id);
        function.getImportParameterList().setValue("IV_LGORT", storeId);
        function.getImportParameterList().setValue("IV_WERKS", locId);
    	try {
        	function.execute(destination);
        	IndentVO bean	=	null;
        	JCoTable codes2 = function.getTableParameterList().getTable("T_MSEG");
        	JCoTable codes3 = function.getTableParameterList().getTable("T_MCHB");
        	JCoTable codes4 = function.getTableParameterList().getTable("T_MCHA");
        	for (int i = 0; i < codes2.getNumRows(); i++){
                codes2.setRow(i);
                bean	=	new IndentVO();
                bean.setMaterialId(codes2.getString("MATNR"));
                bean.setPrice(Double.parseDouble(codes2.getString("ZZMRP")));
        		bean.setUom(codes2.getString("MEINS"));
        		bean.setBatchNo(codes2.getString("CHARG"));
        		
        		for(int j = 0; j < codes3.getNumRows(); j++){
        			codes3.setRow(j);
        			if(codes2.getString("CHARG").equalsIgnoreCase(codes3.getString("CHARG"))){
        				System.out.println("---------Stock--------------"+codes3.getString("CLABS"));
        				bean.setPlant(codes3.getString("WERKS"));
                		bean.setStore(codes3.getString("LGORT"));
                		bean.setQuantOnHand(Double.parseDouble(codes3.getString("CLABS")));
                		break;
        			}
        		}
        		
        		for(int k = 0; k < codes4.getNumRows(); k++){
        			codes4.setRow(k);
        			if(codes2.getString("CHARG").equalsIgnoreCase(codes4.getString("CHARG"))){
        				try{
        	            	if(!codes4.getString("VFDAT").equals("")){
        	            		Date expDate	=	sdf.parse(codes4.getString("VFDAT"));
        	            		System.out.println("-----expdate-----"+expDate);
        	            		bean.setExpDate(sdf1.format(expDate));
        	            	}else
        	            		bean.setExpDate("");
        	            	if(!codes4.getString("HSDAT").equals("")){
        	            		Date mfgDate	=	sdf.parse(codes4.getString("HSDAT"));
        	            		System.out.println("---mdf------"+mfgDate);
        	            		bean.setMfgDate(sdf1.format(mfgDate));
        	            	}else
        	            		bean.setMfgDate("");
                        		
                    	}catch(Exception e){
                    		util.printStackTraceMessage(e);
                			log.error(e);
                    	}
                		break;
        			}
        		}
        		if(bean.getExpDate()!=null && !bean.getExpDate().equals("")){
        			listOfIds.add(bean);
        		}
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return listOfIds;	
	}
	
	public String reduceIndentMaterialStockForPatient(ArrayList list,int movType){
		boolean flag	=	false;
		String indentBy	=	"";
		String returnStr =	"";
		Date date		=	new Date();	
		System.out.println("-------reduceIndentMaterialStockForPatient----------movType----------"+movType);
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_SUBSTORE_PAT_SALE");
	        if(function == null)
	            throw new RuntimeException("ZNR_FM_SUBSTORE_PAT_SALE not found in SAP.");
	        
	        JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_MAT");
	        
	        JCoParameterList userChangeInput1=function.getTableParameterList();
	        JCoTable t1 	= 	userChangeInput1.getTable("T_ITEM");
	        String patId	=	"";
	        for(int i=0;i<list.size();i++){
	        	IndentVO	bean	=	(IndentVO)list.get(i);
	        	patId				=	"";
	        	if(i==0){
	        		st.setValue("PSTNG_DATE",date);
	    	        st.setValue("DOC_DATE",date);
	    	        st.setValue("MOVE_TYPE",movType);
	    	        st.setValue("PLANT", bean.getPlant());
	    	        st.setValue("STR_LOC", bean.getStore());
	    	        //st.setValue("KOSTL", "C888");
	    	        indentBy	=	bean.getIndentedBy();
	        	}
	        	t1.appendRow();
		        System.out.println("--------*******In Indent Fr Pat*****---MatID--------"+bean.getMaterialId());
		        System.out.println("--------*******In Indent Fr Pat*****---Batch--------"+bean.getBatchNo());
		        System.out.println("--------*******In Indent Fr Pat*****---Quant--------"+bean.getReqQuant());
		        System.out.println("--------*******In Indent Fr Pat*****---UOM----------"+bean.getUom());
		        t1.setValue("MATNR", bean.getMaterialId());
		    	t1.setValue("BATCH", bean.getBatchNo());
		    	t1.setValue("ERFMG", bean.getReqQuant());
		    	t1.setValue("ERFME", bean.getUom());
		    	if(bean.getPatientId()!=null && bean.getPatientId().startsWith("EXT")){
	    			patId	=	bean.getPatientId().substring(3);
	    		}else if(bean.getPatientId()!=null){
	    			patId	=	"00"+bean.getPatientId().substring(2);
	    		}
		        t1.setValue("CUSTOMER", patId);
	        }
	        function.getImportParameterList().setValue("IS_MAT", st);
	        function.getImportParameterList().setValue("IS_INDENTBY", indentBy);
	        try {
	        	function.execute(destination);
	        	flag=true;
	        }catch(AbapException e) {
	        	util.printStackTraceMessage(e);
				log.error(e);
	        }
	        JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
	        if(!returnStructure.isEmpty()){
	        	if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
		        	System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
		        	returnStr	=	"Message in Failure"+"&"+returnStructure.getString("MESSAGE");
		         }else{
		        	 System.out.println("Message-----in succes---"+returnStructure.getString("MESSAGE"));
		        	 returnStr	=	function.getExportParameterList().getString("MAT_DOC")+"&";
		         }
	        }
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
		}
		return returnStr;
	}
	
	public String reduceIndentMaterialStockForConsumption(ArrayList list,int movType){
		boolean flag	=	false;
		String indentBy	=	"";
		String returnStr =	"";
		Date date		=	new Date();	
		System.out.println("-------reduceIndentMaterialStockForConsumption----------movType----------"+movType);
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
	        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_INDENT_CONSUM");
	        if(function == null)
	            throw new RuntimeException("ZNR_FM_INDENT_CONSUM not found in SAP.");
	        
	        JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_MAT");
	        
	        JCoParameterList userChangeInput1=function.getTableParameterList();
	        JCoTable t1 = userChangeInput1.getTable("T_ITEM");
	        
	        for(int i=0;i<list.size();i++){
	        	IndentVO	bean	=	(IndentVO)list.get(i);
	        	if(i==0){
	        		st.setValue("PSTNG_DATE",date);
	    	        st.setValue("DOC_DATE",date);
	    	        st.setValue("MOVE_TYPE",movType);
	    	        st.setValue("PLANT", bean.getPlant());
	    	        st.setValue("STR_LOC", bean.getStore());
	    	        st.setValue("KOSTL", util.getCostCenter());
	    	        indentBy	=	bean.getIndentedBy();
	        	}
	        	t1.appendRow();
		        System.out.println("--------*******In t_item*****-----------"+bean.getMaterialId());
		        t1.setValue("MATNR", bean.getMaterialId());
		    	t1.setValue("BATCH", bean.getBatchNo());
		    	t1.setValue("ERFMG", bean.getReqQuant());
		    	t1.setValue("ERFME", bean.getUom());
		    	if(bean.getPatientId()!=null && !bean.getPatientId().equals("")){
		    		if(bean.getPatientId().startsWith("EXT")){
		    			t1.setValue("CUSTOMER", bean.getPatientId().substring(3));
		    		}else{
		    			t1.setValue("CUSTOMER", "00"+bean.getPatientId().substring(2));
		    		}
		    		t1.setValue("ITEM_TEXT", bean.getPatientId());
		    	}else{
		    		t1.setValue("CUSTOMER", "");
		    		t1.setValue("ITEM_TEXT","");
		    	}
		    	
	        }
	        function.getImportParameterList().setValue("IS_MAT", st);
	        function.getImportParameterList().setValue("IS_INDENTBY", indentBy);
	        try {
	        	function.execute(destination);
	        	flag=true;
	        }catch(AbapException e) {
	        	util.printStackTraceMessage(e);
				log.error(e);
	        }
	        JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
	        if(!returnStructure.isEmpty()){
	        	if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
		        	System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
		        	returnStr	=	"Message in Failure"+"&"+returnStructure.getString("MESSAGE");
	        	}else{
	        		System.out.println("Message-----in succes---"+returnStructure.getString("MESSAGE"));
	        		returnStr	=	function.getExportParameterList().getString("MAT_DOC")+"&";
	        	}
	        }
	        
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
		}
		return returnStr;
	}
	
	public String saveIndentMaterialInvoice(UserProfilesTbl user,String patientId,int patCat,double amount,ArrayList list){
		boolean flag	=	false;
		String billNo	=	"";
		String patId	=	"";
		Date date		=	new Date();
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE not found in SAP.");
			
			JCoParameterList userChangeInput=function.getImportParameterList();
			JCoStructure st= userChangeInput.getStructure("IS_PAT");
			
			JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
			
	        if(patCat == 1009){
	   			 patId	=	patientId.substring(3);
	   		}else{
	   			 patId	=	"00"+patientId.substring(2);
	   		}
	        System.out.println("---------------------PatId----------"+patId);
	        st.setValue("KUNNR",patId);
			st.setValue("BUKRS",user.getMasterServiceEntityTbl().getServiceEntityCode());
			st.setValue("DOC_DATE",date);
			st.setValue("PSTNG_DATE",date);
			st.setValue("AMT_DOCCUR",amount);
			
			IndentVO bean	=	null;
	        for(int i=0;i<list.size();i++){
	        	bean	=	(IndentVO)list.get(i);
	        	st1.appendRow();
        		System.out.println("****************----i-----"+i+"-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
	        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
	        	st1.setValue("ITEM_TEXT","Sub Store Sales");
	        	st1.setValue("AMT_DOCCUR", bean.getTotalPriceByItem());
	        	st1.setValue("GL_ACCOUNT","00"+util.getIpdGlAccount());
	        }
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE","DR");
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				e.printStackTrace();
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}
			
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			System.out.println("******************************Bill no------"+billNo);
		}catch(Exception e){
			e.printStackTrace();
		}
		return billNo;
	}
	
	public ArrayList<IndentVO> searchMaterialForConsumption(String storeId,String fdate,String tdate,String patId) throws JCoException  {
		System.out.println("--------------********searchMaterialForConsumption JCO************-----------");
		String desc	=	null;
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		
		ArrayList<IndentVO> listOfIds	=	new ArrayList();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_INDENT_SRCH");
        if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_INDENT_SRCH not found in SAP.");
        
        try {
    		function.getImportParameterList().setValue("IV_LGORT", storeId);
            if(fdate!=null && !fdate.equals("")){
            	function.getImportParameterList().setValue("IV_DATE", sdf1.parse(fdate));
            }
            if(tdate!=null && !tdate.equals("")){
            	function.getImportParameterList().setValue("IV_TODATE", sdf1.parse(tdate));
            }
            if(patId!=null && !patId.equals("")){
            	if(patId.startsWith("EXT")){
            		function.getImportParameterList().setValue("IV_PATID", patId.substring(3));
	    		}else{
	    			function.getImportParameterList().setValue("IV_PATID", "00"+patId.substring(2));
	    		}
            }
        	function.execute(destination);
        	
        	IndentVO bean	=	null;
        	JCoTable codes2 = function.getTableParameterList().getTable("T_TAB");
        	for (int i = 0; i < codes2.getNumRows(); i++){
                codes2.setRow(i);
                bean	=	new IndentVO();
                bean.setMaterialId(codes2.getString("MATNR"));
                bean.setMaterialName(codes2.getString("MAKTX"));
                bean.setQuantOnHand(Double.parseDouble(codes2.getString("MENGE")));
        		bean.setIndentedBy(codes2.getString("WEMPF"));
        		bean.setCurrDate(codes2.getDate("DATE"));
        		bean.setStore(codes2.getString("LGORT"));
        		if(!codes2.getString("CUSTOMER").equals("")){
        			bean.setPatientId(codes2.getString("CUSTOMER"));
        		}else{
        			bean.setPatientId(null);
        		}
        		if(!codes2.getString("ITEM_TEXT").equals("")){
        			bean.setPatientId(codes2.getString("ITEM_TEXT"));
        		}else{
        			bean.setPatientId(null);
        		}
        		listOfIds.add(bean);
            }
        }catch(Exception e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return listOfIds;	
	}
	 --------------------End of Methods For Inventory Indent ------------------------------
	
	public String getSuperSpecialityFromSubSpeciality(String id) throws JCoException  {
        String desc	=	null;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_DEPART_IDOC");
        if(function == null)
            throw new RuntimeException("ZNR_FM_DEPART_IDOC not found in SAP.");
    	function.getImportParameterList().setValue("IV_MATKL", id);
        try {
        	function.execute(destination);
        	
        	JCoTable codes = function.getTableParameterList().getTable("T_MARA");
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                desc	=	codes.getString("DEPARTMENT");
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return desc;
	}
	
	public String getMaterialRouteFromSAP(String id) throws JCoException  {
        System.out.println("===========: getMaterialRouteFromSAP :==============="+id);
		String route	=	null;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MAR_CHARATERSTICS_NEW");
        if(function == null)
            throw new RuntimeException("ZNR_FM_MAR_CHARATERSTICS_NEW not found in SAP.");
    	function.getImportParameterList().setValue("IV_MATERIAL", id);
        try {
        	function.execute(destination);
        	JCoTable codes = function.getTableParameterList().getTable("T_TAB");
        	for (int i = 0; i < codes.getNumRows(); i++){
        		codes.setRow(i);
        		if(route!=null && !route.equals("")){
                	route	=	route + "#" +codes.getString("ATWRT");
                }else{
                	route	=	codes.getString("ATWRT");
                }
        	}
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return route;
	}
	
	public String getConvertedUOMFromSAP(String uom) throws JCoException  {
        String desc	=	null;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_UOM_CONVERT1");
        if(function == null)
            throw new RuntimeException("ZNR_FM_UOM_CONVERT1 not found in SAP.");
    	function.getImportParameterList().setValue("IV_INPUT", uom);
        try {
        	function.execute(destination);
        	desc	= function.getExportParameterList().getString("IV_OUTPUT");
        	System.out.println("=============converted UOM in JCO================"+desc);
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return desc;
	}
	
	public Hashtable getDietMaterials() throws JCoException  {
		Hashtable ht 				= 	new Hashtable();
		ArrayList listOfIds 		= 	new ArrayList();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_CHL_DIET");
		if(function == null)
            throw new RuntimeException("ZNR_CHL_DIET not found in SAP.");
        try {
        	function.execute(destination);
        	JCoStructure returnStructure = function.getExportParameterList().getStructure("RETURN");
            if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
               throw new RuntimeException(returnStructure.getString("MESSAGE"));
            }
            JCoTable codes = function.getTableParameterList().getTable("T_MAKT");
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                listOfIds.add(codes.getString("MATNR"));
                ht.put(codes.getString("MATNR"), codes.getString("MAKTX"));
                
            }
            ht.put("Ids", listOfIds);
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return ht;
	}
	

	public String getDietMaterialName(String id) throws JCoException  {
        String desc	=	null;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_CHL_FM_DIETNUM");
        if(function == null)
            throw new RuntimeException("ZNR_CHL_FM_DIETNUM not found in SAP.");
    	function.getImportParameterList().setValue("IV_MATNR", id);
        try {
        	function.execute(destination);
        	
        	JCoTable codes = function.getTableParameterList().getTable("T_MAKT");
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                desc	=	codes.getString("MAKTX");
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return desc;
	}
	
	
	//for Pharmacy, Diet and Other materials
	public boolean getMaterialMasterForPharmacyAndDiet() throws JCoException  {
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_MASTER");
		if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_MASTER not found in SAP.");
        try {
        	function.execute(destination);
            JCoTable codes = function.getTableParameterList().getTable("T_MARA");
            MsMatServiceHeaderSpTbl matBean	=	null;
            MsMaterialTypeSpTbl matType		=	null;
            MsPlantSpTbl plant				=	null;
            MsStorageLocationSpTbl storageLoc=	null;
            MasterUomSpTbl baseunit			=	null;
            MasterMaterialGroupSpTbl msGrp	=	null;
            MasterBillHeadsTbl billHd		=	null;
            MasterMethodologySpTbl methodlog=   null;
            MasterSpecimenSpTbl specimen	=	null;
            MsProfitCenterSpTbl profit		=	null;
            MsValuationClassSpTbl valution	=	null;
            MsLaboratorySpTbl lab			=	null;
            MsMaterialPackGroupSpTbl mspgrp	=	null;
            MsFormOfDosageSpTbl msfod		=	null;
            MasterDepartmentTbl dept		=	null;
            //MasterNarcoticsTbl narcotic		=	null;
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                matBean	=	new MsMatServiceHeaderSpTbl();
                matBean.setMaterialServiceSpId(codes.getString("MATNR"));
                matBean.setMaterialDesc(codes.getString("MATR_DES"));
                
                if(!codes.getString("MTART").equals("")){
                	matType	=	new  MsMaterialTypeSpTbl();
                    matType.setMaterialTypeSpId(codes.getString("MTART"));
                    System.out.println("------------MTART---------"+codes.getString("MTART"));
                }matBean.setMsMaterialTypeSpTbl(matType);
                
                if(!codes.getString("MATKL").equals("")){
                	//MATKL is department in neura Modified by ANIL
                	String deptId=util.getIDFromDesc("departmentCode", "deptId", "MasterDepartmentTbl", codes.getString("MATKL")) ;
                	dept=new MasterDepartmentTbl();
                	dept.setDeptId(Integer.parseInt(deptId));
	                System.out.println("------------MATKL---------"+codes.getString("MATKL"));
                }matBean.setMasterDepartmentTbl(dept);
                
                if(!codes.getString("CLIN1").equals("")){
                	//CLIN1 is service group in neura Modified by ANIL
                    msGrp	=	new MasterMaterialGroupSpTbl();
	                msGrp.setMaterialGroupSpId(String.valueOf(Integer.parseInt(codes.getString("CLIN1"))));
	                matBean.setMasterMaterialGroupSpTbl(msGrp);
	                System.out.println("------------MATKL---------"+codes.getString("CLIN1"));
                }
                if(!codes.getString("MEINS").equals("")){
	                baseunit	=	new	MasterUomSpTbl();
	                baseunit.setUomSpCode(codes.getString("MEINS"));
	                System.out.println("------------MEINS---------"+codes.getString("MEINS"));
                }matBean.setMasterUomSpTbl(baseunit);
               
                matBean.setBasicMaterialDesc(codes.getString("WRKST"));
                
                if(!codes.getString("LABOR").equals("")){
                	lab	=	new MsLaboratorySpTbl();
                    lab.setLaboratorySpId(codes.getString("LABOR"));
                    
                    System.out.println("------------LABOR---------"+codes.getString("LABOR"));
                }matBean.setMsLaboratorySpTbl(lab);
                
                //matBean.setLaboratorySpDesc(laboratorySpDesc);
                if(!codes.getString("SPART").equals("")){
	                billHd = new  MasterBillHeadsTbl();
	                billHd.setBillHeadsCode(codes.getString("SPART"));
	                
	                System.out.println("------------SPART---------"+codes.getString("SPART"));
                }matBean.setMasterBillHeadsTbl(billHd);
                if(!codes.getString("ETIAR").equals("")){
	                methodlog	=	new MasterMethodologySpTbl();
	                methodlog.setMethodologySpId(codes.getString("ETIAR"));
	                
	                
                }matBean.setMasterMethodologySpTbl(methodlog);
                if(!codes.getString("ETIFO").equals("")){
	                specimen	=	new MasterSpecimenSpTbl();
	                specimen.setSpecimenSpId(codes.getString("ETIFO"));
	                
	                
                }matBean.setMasterSpecimenSpTbl(specimen);
                matBean.setProductHierarchy(codes.getString("PRDHA"));
              //matBean.setLaboratorySpDesc(laboratorySpDesc);
                if(!codes.getString("MAGRV").equals("")){
                	mspgrp = new  MsMaterialPackGroupSpTbl();
                	mspgrp.setMaterialPackGroupSpCode(codes.getString("MAGRV"));
	                
	               ;
                }matBean.setMsMaterialPackGroupSpTbl(mspgrp);
               // matBean.setMaterialPackagingGroup(codes.getString("MAGRV"));
                if(!codes.getString("EXTWG").equals("")){
                	msfod = new  MsFormOfDosageSpTbl();
                	msfod.setFormOfDosageSpId(codes.getString("EXTWG"));
	                
	               ;
                }matBean.setMsFormOfDosageSpTbl(msfod);
               // matBean.setFormOfDosageSpDesc(codes.getString("EXTWG"));
                if(!codes.getString("PROFL").equals("")){
                	narcotic = new  MasterNarcoticsTbl();
                	narcotic.setNarcoticsId(codes.getString("PROFL"));
	                matBean.setMasterNarcoticsTbl(narcotic);
	               ;
                }
                matBean.setNarcoticsDrugs(codes.getString("PROFL"));
                matBean.setLaslDrug(codes.getString("KZUMW"));
                matBean.setHighlyRiskyDrugs(codes.getString("IHIVI"));
                matBean.setRestrictedAntibiotics(codes.getString("ILOOS"));
                matBean.setMtposMara(codes.getString("MTPOS_MARA"));
                saveFlag	=	util.update(matBean);
                System.out.println("******************--i--"+i+"--------"+codes.getString("MATNR")+"-----"+codes.getString("MTPOS_MARA"));
            }
            util.deleteTable("MsPcPlantAssgnSpTbl");
            util.deleteTable("MsStorageLocAssgnSpTbl");
            util.deleteTable("MsPriceControlTbl");
            util.deleteTable("MatRouteAssgnTbl");
            getProfitCenterForPharmacyAndDiet();
            getStorageLocationForPharmacyAndDiet();
            getPriceControlForPharmacyAndDiet();
           // getMaterialRoutesForPharmacyAndDiet();
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}
					
	public boolean getProfitCenterForPharmacyAndDiet() throws JCoException  {
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_MASTER");
		if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_MASTER not found in SAP.");
        try {
        	function.execute(destination);
        	JCoStructure returnStructure = function.getExportParameterList().getStructure("RETURN");
            if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
               throw new RuntimeException(returnStructure.getString("MESSAGE"));
            }
            JCoTable codes = function.getTableParameterList().getTable("T_MARC");
            MsPcPlantAssgnSpTbl	assignBean	=	null;
            MsProfitCenterSpTbl profit		=	null;
            MasterLocationTbl	loc			=	null;
            //MsPlantSpTbl plant				=	null;
        	MsMatServiceHeaderSpTbl mat		=	null;
            
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                assignBean=	new MsPcPlantAssgnSpTbl();
                
                if(!codes.getString("MATNR").equals("")){
                	mat	=	new  MsMatServiceHeaderSpTbl();
                	mat.setMaterialServiceSpId(codes.getString("MATNR"));
                	assignBean.setMsMatServiceHeaderSpTbl(mat);
                    System.out.println("------------MATNR---------"+codes.getString("MATNR"));
                }
                if(!codes.getString("WERKS").equals("")){
                	loc	=	new MasterLocationTbl();
                	String id =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl", codes.getString("WERKS"));
                	
                	loc.setLocationId(Integer.parseInt(id));
                	assignBean.setMasterLocationTbl(loc);
                	plant	=	new  MsPlantSpTbl();
                	plant.setPlantSpCode(codes.getString("WERKS"));
                	assignBean.setMsPlantSpTbl(plant);
                   ;
                }
                if(!codes.getString("PRCTR").equals("")){
                	profit	=	new  MsProfitCenterSpTbl();
                	profit.setProfitCenterSpId(codes.getString("PRCTR"));
                	assignBean.setMsProfitCenterSpTbl(profit);
                   ;
                   ;
                }
                saveFlag	=	util.save(assignBean);
                System.out.println("******getProfitCenter************--i--"+i);
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}
	
	public boolean getStorageLocationForPharmacyAndDiet() throws JCoException  {
		
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_MASTER");
		if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_MASTER not found in SAP.");
        try {
        	function.execute(destination);
        	JCoStructure returnStructure = function.getExportParameterList().getStructure("RETURN");
            if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
               throw new RuntimeException(returnStructure.getString("MESSAGE"));
            }
            JCoTable codes = function.getTableParameterList().getTable("T_MARD");
            MsStorageLocAssgnSpTbl	stoBean	=	null;
            MasterStoreTbl			store	=	null;
            //MsStorageLocationSpTbl stoLoc	=	null;
            MsMatServiceHeaderSpTbl mat		=	null;
            
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                stoBean=	new MsStorageLocAssgnSpTbl();
                
                if(!codes.getString("MATNR").equals("")){
                	mat	=	new  MsMatServiceHeaderSpTbl();
                	mat.setMaterialServiceSpId(codes.getString("MATNR"));
                	stoBean.setMsMatServiceHeaderSpTbl(mat);
                    System.out.println("------------MATNR---------"+codes.getString("MATNR"));
                }
                if(!codes.getString("LGORT").equals("")){
                	store	=	new MasterStoreTbl();
                	String id =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl", codes.getString("LGORT"));
                	
                	store.setStoreId(Integer.parseInt(id));
                	stoBean.setMasterStoreTbl(store);
                	
                	stoLoc	=	new  MsStorageLocationSpTbl();
                	stoLoc.setStorageLocationSpId(codes.getString("LGORT"));
                	stoBean.setMsStorageLocationSpTbl(stoLoc);
                   ;
                }
                saveFlag	=	util.save(stoBean);
                System.out.println("******getStorageLocation************--i--"+i);
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}

	public boolean getPriceControlForPharmacyAndDiet() throws JCoException  {
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_MASTER");
		if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_MASTER not found in SAP.");
        try {
        	function.execute(destination);
            JCoTable codes = function.getTableParameterList().getTable("T_MBEW");
            MsPriceControlTbl	priceBean	=	null;
            MsValuationClassSpTbl val		=	null;
        	MsMatServiceHeaderSpTbl mat		=	null;
            
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                priceBean=	new MsPriceControlTbl();
                
                if(!codes.getString("MATNR").equals("")){
                	mat	=	new  MsMatServiceHeaderSpTbl();
                	mat.setMaterialServiceSpId(codes.getString("MATNR"));
                	priceBean.setMsMatServiceHeaderSpTbl(mat);
                    
                }
                priceBean.setPriceControl(codes.getString("VPRSV"));
                priceBean.setMovingPrice(Double.parseDouble(codes.getString("VERPR")));
                priceBean.setStandardPrice(Double.parseDouble(codes.getString("STPRS")));
                priceBean.setPriceUnit(codes.getString("PEINH"));
                
                if(!codes.getString("BKLAS").equals("")){
                	val	=	new  MsValuationClassSpTbl();
                	val.setValuationClassSpId(codes.getString("BKLAS"));
                	priceBean.setMsValuationClassSpTbl(val);
                    
                }
                
                saveFlag	=	util.save(priceBean);
                
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}
	
	public boolean getMaterialRoutesForPharmacyAndDiet() throws JCoException  {
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MAR_CHARATERSTICS");
		if(function == null)
            throw new RuntimeException("ZNR_FM_MAR_CHARATERSTICS not found in SAP.");
        try {
        	function.execute(destination);
            JCoTable codes = function.getTableParameterList().getTable("T_TAB");
            MatRouteAssgnTbl routeBean		=	null;
            MasterRouteTbl route			=	null;
        	MsMatServiceHeaderSpTbl mat		=	null;
            
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                routeBean	=	new MatRouteAssgnTbl();
                
                if(!codes.getString("MATNR").equals("")){
                	mat	=	new  MsMatServiceHeaderSpTbl();
                	mat.setMaterialServiceSpId(codes.getString("MATNR"));
                    System.out.println("------------MATNR---------"+codes.getString("MATNR"));
                }routeBean.setMsMatServiceHeaderSpTbl(mat);
                
                if(!codes.getString("ATWRT").equals("")){
                	route	=	new  MasterRouteTbl();
                	route.setRouteCode(codes.getString("ATWRT"));
                    System.out.println("------------ATWRT---------"+codes.getString("ATWRT"));
                }routeBean.setMasterRouteTbl(route);
                
                saveFlag	=	util.save(routeBean);
                System.out.println("******routeBean************--i--"+i);
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}
	
	//for  Services
	public boolean getMaterialMasterForServices() throws JCoException  {
		
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_MASTER_DEPART");
		if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_MASTER_DEPART not found in SAP.");
        try {
        	function.execute(destination);
        	JCoStructure returnStructure = function.getExportParameterList().getStructure("RETURN");
            if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
               throw new RuntimeException(returnStructure.getString("MESSAGE"));
            }
            JCoTable codes = function.getTableParameterList().getTable("T_MARA");
            MsMatServiceHeaderSpTbl matBean	=	null;
            MsMaterialTypeSpTbl matType		=	null;
            MsPlantSpTbl plant				=	null;
            MsStorageLocationSpTbl storageLoc=	null;
            MasterUomSpTbl baseunit			=	null;
            MasterMaterialGroupSpTbl msGrp	=	null;
            MasterBillHeadsTbl billHd		=	null;
            MasterMethodologySpTbl methodlog=   null;
            MasterSpecimenSpTbl specimen	=	null;
            MsProfitCenterSpTbl profit		=	null;
            MsValuationClassSpTbl valution	=	null;
            MsLaboratorySpTbl lab			=	null;
            MsMaterialPackGroupSpTbl mspgrp	=	null;
            MsFormOfDosageSpTbl msfod		=	null;
            MasterDepartmentTbl dept		=	null;
            MasterTestTbl testBean			=	null;
            MasterTestgroupTbl testGrpBean	=	null;
            MasterSpecimenVolSpTbl specVol	=	null;
            MasterContainerTypeTbl contType	=	null;
            //MasterNarcoticsTbl narcotic		=	null;
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                matBean		=	new MsMatServiceHeaderSpTbl();
                testBean	=	new MasterTestTbl();
                testGrpBean	=	new MasterTestgroupTbl();
                
                matBean.setMaterialServiceSpId(codes.getString("MATNR"));
                matBean.setMaterialDesc(codes.getString("MATR_DES"));
                
                if(!codes.getString("MTART").equals("")){
                	matType	=	new  MsMaterialTypeSpTbl();
                     matType.setMaterialTypeSpId(codes.getString("MTART"));
                     
                     System.out.println("------------MTART---------"+codes.getString("MTART"));
                }matBean.setMsMaterialTypeSpTbl(matType);
               
                if(!codes.getString("MATKL").equals("")){
                	//MATKL is department in neura Modified by ANIL
                	String deptId=util.getIDFromDesc("departmentCode", "deptId", "MasterDepartmentTbl", codes.getString("MATKL")) ;
                	dept=new MasterDepartmentTbl();
                	dept.setDeptId(Integer.parseInt(deptId));
                	
	                
                }matBean.setMasterDepartmentTbl(dept);
                if(!codes.getString("CLIN1").equals("")){
                	//CLIN1 is service group in neura Modified by ANIL
                    msGrp	=	new MasterMaterialGroupSpTbl();
	                msGrp.setMaterialGroupSpId(String.valueOf(Integer.parseInt(codes.getString("CLIN1"))));
	                
	                
                }matBean.setMasterMaterialGroupSpTbl(msGrp);
                if(!codes.getString("DEPARTMENT").equals("")){
                	//CLIN1 is service group in neura Modified by ANIL
                    msGrp	=	new MasterMaterialGroupSpTbl();
	                msGrp.setMaterialGroupSpId(String.valueOf(Integer.parseInt(codes.getString("DEPARTMENT"))));
	                
	                
                }matBean.setMasterMaterialGroupSpTbl(msGrp);
                if(!codes.getString("MEINS").equals("")){
	                baseunit	=	new	MasterUomSpTbl();
	                baseunit.setUomSpCode(codes.getString("MEINS"));
	                
	                
                }matBean.setMasterUomSpTbl(baseunit);
                matBean.setBasicMaterialDesc(codes.getString("WRKST"));
                
                if(!codes.getString("LABOR").equals("")){
                	lab	=	new MsLaboratorySpTbl();
                    lab.setLaboratorySpId(codes.getString("LABOR"));
                    
                    System.out.println("------------LABOR---------"+codes.getString("LABOR"));
                }matBean.setMsLaboratorySpTbl(lab);
                
                //matBean.setLaboratorySpDesc(laboratorySpDesc);
                if(!codes.getString("SPART").equals("")){
	                billHd = new  MasterBillHeadsTbl();
	                billHd.setBillHeadsCode(codes.getString("SPART"));
	                
	                
                }matBean.setMasterBillHeadsTbl(billHd);
                if(!codes.getString("ETIAR").equals("")){
	                methodlog	=	new MasterMethodologySpTbl();
	                methodlog.setMethodologySpId(codes.getString("ETIAR"));
	                
	                
                }matBean.setMasterMethodologySpTbl(methodlog);
                if(!codes.getString("ETIFO").equals("")){
	                specimen	=	new MasterSpecimenSpTbl();
	                specimen.setSpecimenSpId(codes.getString("ETIFO"));
	                
	                
                }matBean.setMasterSpecimenSpTbl(specimen);
                matBean.setProductHierarchy(codes.getString("PRDHA"));
              //matBean.setLaboratorySpDesc(laboratorySpDesc);
                if(!codes.getString("MAGRV").equals("")){
                	mspgrp = new  MsMaterialPackGroupSpTbl();
                	mspgrp.setMaterialPackGroupSpCode(codes.getString("MAGRV"));
	                
	                
                }matBean.setMsMaterialPackGroupSpTbl(mspgrp);
               // matBean.setMaterialPackagingGroup(codes.getString("MAGRV"));
                if(!codes.getString("EXTWG").equals("")){
                	msfod = new  MsFormOfDosageSpTbl();
                	msfod.setFormOfDosageSpId(codes.getString("EXTWG"));
	                
	                
                }matBean.setMsFormOfDosageSpTbl(msfod);
            
                if(!codes.getString("PROFL").equals("")){
                	narcotic = new  MasterNarcoticsTbl();
                	narcotic.setNarcoticsId(codes.getString("PROFL"));
	                matBean.setMasterNarcoticsTbl(narcotic);
	               ;
                }
                matBean.setNarcoticsDrugs(codes.getString("PROFL"));
                // matBean.setFormOfDosageSpDesc(codes.getString("EXTWG"));
                matBean.setLaslDrug(codes.getString("KZUMW"));
                matBean.setHighlyRiskyDrugs(codes.getString("IHIVI"));
                matBean.setRestrictedAntibiotics(codes.getString("ILOOS"));
                matBean.setMtposMara(codes.getString("MTPOS_MARA"));
                saveFlag	=	util.update(matBean);
                System.out.println("******************--i--"+i+"--------"+codes.getString("MATNR")+"-----"+codes.getString("MTPOS_MARA"));
                
                if( matBean.getMasterMaterialGroupSpTbl()!=null && matBean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()!=null && (matBean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals("29") || matBean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().equals("20")) && matBean.getMtposMara()!=null && matBean.getMtposMara().equals("LEIS") ){
                	testBean	=	(MasterTestTbl)util.getObject("MasterTestTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", codes.getString("MATNR"), 0, 0);  
                	if(testBean==null){
                		testBean	=	new MasterTestTbl();
                	}
                	if(!codes.getString("MATNR").equals("")){
                      	 matBean.setMaterialServiceSpId(codes.getString("MATNR"));
                      	 testBean.setTestDesc(codes.getString("MATR_DES"));
                      	 testBean.setMsMatServiceHeaderSpTbl(matBean);
                      }
                      if(!codes.getString("TEMPB").equals("")){
                      	specVol	=	new MasterSpecimenVolSpTbl();
                      	specVol.setSpecimenVolSpId(codes.getString("TEMPB"));
                      	testBean.setMasterSpecimenVolSpTbl(specVol);
                      }
                      if(!codes.getString("BEHVO").equals("")){
                      	contType	=	new MasterContainerTypeTbl();
                      	contType.setContainerTypeId(Integer.parseInt(codes.getString("BEHVO")));
                      	testBean.setMasterContainerTypeTbl(contType);
                      }
                      util.update(testBean);
                      System.out.println("-----------------------Master Test--------------------------"+i+"------MATNR----"+codes.getString("MATNR"));
                }else if(matBean.getMtposMara()!=null && matBean.getMtposMara().equals("ZER1")){
                	testGrpBean	=	(MasterTestgroupTbl)util.getObject("MasterTestgroupTbl", "msMatServiceHeaderSpTbl.materialServiceSpId", codes.getString("MATNR"), 0, 0);  
                	if(testGrpBean==null){
                		testGrpBean	=	new MasterTestgroupTbl();
                	}
                	if(!codes.getString("MATNR").equals("")){
                      	 matBean.setMaterialServiceSpId(codes.getString("MATNR"));
                      	 testGrpBean.setTestGroupDesc(codes.getString("MATR_DES"));
                      	 testGrpBean.setMsMatServiceHeaderSpTbl(matBean);
                      }
                      if(!codes.getString("TEMPB").equals("")){
                      	specVol	=	new MasterSpecimenVolSpTbl();
                      	specVol.setSpecimenVolSpId(codes.getString("TEMPB"));
                      	testGrpBean.setMasterSpecimenVolSpTbl(specVol);
                      }
                      if(!codes.getString("BEHVO").equals("")){
                      	contType	=	new MasterContainerTypeTbl();
                      	contType.setContainerTypeId(Integer.parseInt(codes.getString("BEHVO")));
                      	testGrpBean.setMasterContainerTypeTbl(contType);
                      }
                      util.update(testGrpBean);
                      System.out.println("-----------------------Master Test Group Table--------------------------"+i+"------MATNR----"+codes.getString("MATNR"));
                }
            }
            getMaterialRoutesForPharmacyAndDiet();
            getProfitCenterForServices();
            getStorageLocationForServices();
            getPriceControlForServices();
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}
	
	public boolean getProfitCenterForServices() throws JCoException  {
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_MASTER_DEPART");
		if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_MASTER_DEPART not found in SAP.");
        try {
        	function.execute(destination);
        	JCoStructure returnStructure = function.getExportParameterList().getStructure("RETURN");
            if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
               throw new RuntimeException(returnStructure.getString("MESSAGE"));
            }
            JCoTable codes = function.getTableParameterList().getTable("T_MARC");
            MsPcPlantAssgnSpTbl	assignBean	=	null;
            MsProfitCenterSpTbl profit		=	null;
            MasterLocationTbl	loc			=	null;
            //MsPlantSpTbl plant				=	null;
        	MsMatServiceHeaderSpTbl mat		=	null;
            
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                assignBean=	new MsPcPlantAssgnSpTbl();
                
                if(!codes.getString("MATNR").equals("")){
                	mat	=	new  MsMatServiceHeaderSpTbl();
                	mat.setMaterialServiceSpId(codes.getString("MATNR"));
                	assignBean.setMsMatServiceHeaderSpTbl(mat);
                    System.out.println("------------MATNR---------"+codes.getString("MATNR"));
                }
                if(!codes.getString("WERKS").equals("")){
                	loc	=	new MasterLocationTbl();
                	String id =	util.getIDFromDesc("locationCode", "locationId", "MasterLocationTbl", codes.getString("WERKS"));
                	
                	loc.setLocationId(Integer.parseInt(id));
                	assignBean.setMasterLocationTbl(loc);
                	plant	=	new  MsPlantSpTbl();
                	plant.setPlantSpCode(codes.getString("WERKS"));
                	assignBean.setMsPlantSpTbl(plant);
                   ;
                }
                if(!codes.getString("PRCTR").equals("")){
                	profit	=	new  MsProfitCenterSpTbl();
                	profit.setProfitCenterSpId(codes.getString("PRCTR"));
                	assignBean.setMsProfitCenterSpTbl(profit);
                    
                    
                }
                saveFlag	=	util.save(assignBean);
                System.out.println("******getProfitCenter************--i--"+i);
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}

	public boolean getStorageLocationForServices() throws JCoException  {
		
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_MASTER_DEPART");
		if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_MASTER_DEPART not found in SAP.");
        try {
        	function.execute(destination);
        	JCoStructure returnStructure = function.getExportParameterList().getStructure("RETURN");
            if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
               throw new RuntimeException(returnStructure.getString("MESSAGE"));
            }
            JCoTable codes = function.getTableParameterList().getTable("T_MARD");
            MsStorageLocAssgnSpTbl	stoBean	=	null;
            MasterStoreTbl			store	=	null;
            //MsStorageLocationSpTbl stoLoc	=	null;
            MsMatServiceHeaderSpTbl mat		=	null;
            
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                stoBean=	new MsStorageLocAssgnSpTbl();
                
                if(!codes.getString("MATNR").equals("")){
                	mat	=	new  MsMatServiceHeaderSpTbl();
                	mat.setMaterialServiceSpId(codes.getString("MATNR"));
                	stoBean.setMsMatServiceHeaderSpTbl(mat);
                    System.out.println("------------MATNR---------"+codes.getString("MATNR"));
                }
                if(!codes.getString("LGORT").equals("")){
                	store	=	new MasterStoreTbl();
                	String id =	util.getIDFromDesc("storeCode", "storeId", "MasterStoreTbl", codes.getString("LGORT"));
                	
                	store.setStoreId(Integer.parseInt(id));
                	stoBean.setMasterStoreTbl(store);
                	
                	stoLoc	=	new  MsStorageLocationSpTbl();
                	stoLoc.setStorageLocationSpId(codes.getString("LGORT"));
                	stoBean.setMsStorageLocationSpTbl(stoLoc);
                   ;
                }
                saveFlag	=	util.save(stoBean);
               ;
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}

	public boolean getPriceControlForServices() throws JCoException  {
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_MASTER_DEPART");
		if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_MASTER_DEPART not found in SAP.");
        try {
        	function.execute(destination);
        	JCoStructure returnStructure = function.getExportParameterList().getStructure("RETURN");
            if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
            }
            JCoTable codes = function.getTableParameterList().getTable("T_MBEW");
            MsPriceControlTbl	priceBean	=	null;
            MsValuationClassSpTbl val		=	null;
        	MsMatServiceHeaderSpTbl mat		=	null;
            
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                priceBean=	new MsPriceControlTbl();
                
                if(!codes.getString("MATNR").equals("")){
                	mat	=	new  MsMatServiceHeaderSpTbl();
                	mat.setMaterialServiceSpId(codes.getString("MATNR"));
                	priceBean.setMsMatServiceHeaderSpTbl(mat);
                    System.out.println("------------MATNR---------"+codes.getString("MATNR"));
                }
                priceBean.setPriceControl(codes.getString("VPRSV"));
                priceBean.setMovingPrice(Double.parseDouble(codes.getString("VERPR")));
                priceBean.setStandardPrice(Double.parseDouble(codes.getString("STPRS")));
                priceBean.setPriceUnit(codes.getString("PEINH"));
                
                if(!codes.getString("BKLAS").equals("")){
                	val	=	new  MsValuationClassSpTbl();
                	val.setValuationClassSpId(codes.getString("BKLAS"));
                	priceBean.setMsValuationClassSpTbl(val);
                    
                }
                
                saveFlag	=	util.save(priceBean);
                
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}
	
	public boolean getCustomerMaster() throws JCoException  {
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_CUST_MASTER");
		if(function == null)
            throw new RuntimeException("ZNR_FM_CUST_MASTER not found in SAP.");
        try {
        	function.execute(destination);
        	JCoStructure returnStructure = function.getExportParameterList().getStructure("RETURN");
            if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
               throw new RuntimeException(returnStructure.getString("MESSAGE"));
            }
            JCoTable codes = function.getTableParameterList().getTable("T_KNA1");
            MsCustomerSpTbl bean	=	null;
            MasterCountryTbl country	=	null;
        	MasterStateTbl state		=	null;
        	MsCustAcctGrpSpTbl custAcc	=	null;
        	MasterTitleTbl title		=	null;
//  		STKZA	STKZN	
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                bean	=	new MsCustomerSpTbl();
                bean.setCustomerSpCode(codes.getString("KUNNR"));
                
                if(!codes.getString("LAND1").equals("")){
                	 country	=	new  MasterCountryTbl();
                	 String id =	util.getIDFromDesc("countryCode", "countryId", "MasterCountryTbl", codes.getString("LAND1"));
                	 country.setCountryId(Integer.parseInt(id));
                     bean.setMasterCountryTbl(country);
                    ;
                }
                bean.setName1(codes.getString("NAME1"));
                bean.setName2(codes.getString("NAME2"));
                bean.setCity(codes.getString("ORT01"));
                bean.setPincode(codes.getString("PSTLZ"));
                if(!codes.getString("REGIO").equals("")){
                	state	=	new  MasterStateTbl();
                	String id =	util.getIDFromDesc("stateCode", "stateId", "MasterStateTbl", codes.getString("REGIO"));
                	state.setStateId(Integer.parseInt(id));
                	bean.setMasterStateTbl(state);
                	
                }
                bean.setStreet(codes.getString("STRAS"));
                bean.setMobile(codes.getString("TELF1"));
                if(!codes.getString("KTOKD").equals("")){
                	custAcc	=	new  MsCustAcctGrpSpTbl();
                	custAcc.setCustAcctGrpSpCode(codes.getString("KTOKD"));
                	bean.setMsCustAcctGrpSpTbl(custAcc);
                	
                }
                if(!codes.getString("TITLE").equals("")){
                	title	=	new  MasterTitleTbl();
                	String id =	util.getIDFromDesc("titleCode", "titleId", "MasterTitleTbl", codes.getString("TITLE"));
                	title.setTitleId(Integer.parseInt(id));
                	bean.setMasterTitleTbl(title);
                	
                }
                saveFlag	=	util.update(bean);
                
            }
            util.deleteTable("MsCustAcctAssgnSpTbl");
            getCustomerAccountAssign();
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}

	public boolean getCustomerAccountAssign() throws JCoException  {
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_CUST_MASTER");
		if(function == null)
            throw new RuntimeException("ZNR_FM_CUST_MASTER not found in SAP.");
        try {
        	function.execute(destination);
        	JCoStructure returnStructure = function.getExportParameterList().getStructure("RETURN");
            if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
            }
            JCoTable codes = function.getTableParameterList().getTable("T_KNB1");
            MsCustAcctAssgnSpTbl	bean	=	null;
            MsCustomerSpTbl cust		=	null;
            MsGlAccountSpTbl glAcc		=	null;
            
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                bean	=	new MsCustAcctAssgnSpTbl();
                if(!codes.getString("KUNNR").equals("")){
                	cust	=	new  MsCustomerSpTbl();
                	cust.setCustomerSpCode(codes.getString("KUNNR"));
                	bean.setMsCustomerSpTbl(cust);
                   ;
                	if(!codes.getString("BEGRU").equals("")){
                    	util.updateStringColumn("MsCustomerSpTbl", "customerSpCode",codes.getString("KUNNR"),"payerCode",codes.getString("BEGRU"));
                       ;
                    }
                    
                }
                bean.setCompanyCode(codes.getString("BUKRS"));
                if(!codes.getString("AKONT").equals("")){
                	glAcc	=	new  MsGlAccountSpTbl();
                	glAcc.setGlAccountSpId(Integer.parseInt(codes.getString("AKONT")));
                	bean.setMsGlAccountSpTbl(glAcc);
                   ;
                }
                
                saveFlag	=	util.save(bean);
                
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return  saveFlag;
	}
	
	public boolean getEmployeeMaster() throws JCoException  {
		boolean saveFlag	=	false;
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_EMPLY_MASTER");
		if(function == null)
            throw new RuntimeException("ZNR_FM_EMPLY_MASTER not found in SAP.");
        try {
        	function.execute(destination);
        	JCoTable codes = function.getTableParameterList().getTable("T_EMP");
            EmpDetailsTbl bean			=	null;
            MasterTitleTbl title		=	null;
        	MasterGenderTbl	gender		=	null;
        	MasterLanguageTbl lang		=	null;
        	MasterEmpTypeTbl emptyp		=	null;	
        	MasterCountryTbl country	=	null;
        	MasterStateTbl state		=	null;
        	MasterRoleTbl role			=	new MasterRoleTbl();
			MasterDepartmentTbl	dept	=	new MasterDepartmentTbl();
        	SimpleDateFormat sdf		=	new SimpleDateFormat("yyyy-MM-dd");
        	
            for (int i = 0; i < codes.getNumRows(); i++){
                codes.setRow(i);
                bean	=	new EmpDetailsTbl();
                System.out.println("---*******************getEmployeeMaster****"+codes.getString("PERNR")+"*************----"+i);
                
                bean.setEmployeeId(Long.parseLong(codes.getString("PERNR")));
                bean.setEmpCode("EP"+codes.getString("PERNR"));
                if(!codes.getString("ATEXT").equals("")){
                	System.out.println("------------------ATEXT------------------"+codes.getString("ATEXT"));
                	 title	=	new  MasterTitleTbl();
                	 String id =	util.getIDFromDesc("titleDesc", "titleId", "MasterTitleTbl", codes.getString("ATEXT"));
                	 title.setTitleId(Integer.parseInt(id));
                     bean.setMasterTitleTbl(title);
                }
                
                bean.setFirstName(codes.getString("VORNA"));
                bean.setLastName(codes.getString("NACHN"));
                
                if(!codes.getString("GESCH").equals("")){
                	System.out.println("------------------GESCH------------------"+codes.getString("GESCH"));
                	 gender	=	new  MasterGenderTbl();
                	 if(codes.getString("GESCH").equals("1")){
                		 gender.setGenderId(1001);
                		 bean.setMasterGenderTbl(gender);
                	 }else if(codes.getString("GESCH").equals("2")){
                		 gender.setGenderId(1002);
                		 bean.setMasterGenderTbl(gender);
                	 }
                     
                }
                System.out.println("-----------------DOJ-------------------------------"+codes.getString("BEGDA"));
                bean.setDoj(sdf.parse(codes.getString("BEGDA")));
                System.out.println("-----------------DOB-------------------------------"+codes.getString("GBDAT"));
                bean.setDob(sdf.parse(codes.getString("GBDAT")));
                
                if(!codes.getString("SPRSL").equals("")){
                	System.out.println("------------------SPRSL------------------"+codes.getString("SPRSL"));
                	lang	=	new  MasterLanguageTbl();
                	String id =	util.getIDFromDesc("languageCode", "languageId", "MasterLanguageTbl", codes.getString("SPRSL"));
                	lang.setLanguageId(Integer.parseInt(id));
                    bean.setMasterLanguageTbl(lang);
                }
                
                bean.setMaritalStatus(codes.getString("FTEXT"));
                bean.setDesigation(codes.getString("PLSTX"));
                
                if(!codes.getString("PKTXT").equals("")){
                	System.out.println("------------------PKTXT------------------"+codes.getString("PKTXT"));
                	emptyp	=	new  MasterEmpTypeTbl();
                	String id =	util.getIDFromDesc("empDesc", "empTypeId", "MasterEmpTypeTbl", codes.getString("PKTXT"));
                	emptyp.setEmpTypeId(Integer.parseInt(id));
                    bean.setMasterEmpTypeTbl(emptyp);
                }
                
                bean.setRelHsno(codes.getString("STRAS"));
                bean.setRelCity(codes.getString("ORT01"));
                
                if(!codes.getString("LAND1").equals("")){
                	System.out.println("------------------LAND1------------------"+codes.getString("LAND1"));
                	country	=	new  MasterCountryTbl();
                	String id =	util.getIDFromDesc("countryCode", "countryId", "MasterCountryTbl", codes.getString("LAND1"));
                	country.setCountryId(Integer.parseInt(id));
                    bean.setMasterCountryTblByRelCountryId(country);
                }
                
                if(!codes.getString("TELNR").equals("")){
                	System.out.println("------------------TELNR------------------"+codes.getString("TELNR"));
                	bean.setRelPhone(Integer.parseInt(codes.getString("TELNR")));
                }
                System.out.println("-------------------Set Department 1001-----------------------");
                dept.setDeptId(1001);
				bean.setMasterDepartmentTblByDeptId(dept);
				System.out.println("-------------------Set Role 1011-----------------------");
				role.setRoleId(1011);
				bean.setMasterRoleTbl(role);
                //dept-1001
                //role-1011
                
                if(!codes.getString("STATE").equals("")){
                	System.out.println("------------------STATE------------------"+codes.getString("STATE"));
                	state	=	new  MasterStateTbl();
                	String id =	util.getIDFromDesc("stateCode", "stateId", "MasterStateTbl", codes.getString("STATE"));
                	state.setStateId(Integer.parseInt(id));
                    bean.setMasterStateTblByRelStateId(state);
                }
                saveFlag	=	util.save(bean);
            }
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        } catch (ParseException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
		}
        return  saveFlag;
	}
	

	public ArrayList<DrugsVo> getDrugsMaster(String id,String locationCode,String storeCode) throws JCoException  {
		System.out.println("--------------********Into JCO Drugs Function************-----------");
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		String desc				=	null;
		String message			=	"";
		ArrayList<DrugsVo> listOfIds	=	new ArrayList();
		//Hashtable ht	=	new Hashtable();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_GOODS_RECPT_NEW");
        if(function == null)
            throw new RuntimeException("ZNR_FM_GOODS_RECPT_NEW not found in SAP.");
        System.out.println("----------ID--------"+id);
        System.out.println("-----storeCode-------"+storeCode);
        System.out.println("-----locationCode-------"+locationCode);
    	function.getImportParameterList().setValue("IV_MATNR", id);
    	function.getImportParameterList().setValue("IV_LGORT", storeCode);
    	function.getImportParameterList().setValue("IV_WERKS", locationCode);
        try {
        	function.execute(destination);
        	//												
        	DrugsVo bean	=	null;
        	JCoTable codes2 = function.getTableParameterList().getTable("T_MSEG");
        	JCoTable codes3 = function.getTableParameterList().getTable("T_MCHB");
        	JCoTable codes4 = function.getTableParameterList().getTable("T_MCHA");
        	JCoTable codes5 = function.getTableParameterList().getTable("T_EKPO");
        	for (int i = 0; i < codes2.getNumRows(); i++){
                //codes1.setRow(i);
            	System.out.println("-------i------"+i);
                codes2.setRow(i);
            	//codes3.setRow(i);
            	//codes4.setRow(i);
                bean	=	new DrugsVo();
                System.out.println("-----------MATNR-------"+codes2.getString("MATNR"));
                System.out.println("-----------ZZMRP-------"+codes2.getString("ZZMRP"));
                System.out.println("-----------MEINS-------"+codes2.getString("MEINS"));
                System.out.println("-----------CHARG-------"+codes2.getString("CHARG")); 
                System.out.println("-----------MWSKZ-------"+codes5.getString("MWSKZ")); 
                bean.setMaterialNo(codes2.getString("MATNR"));
                bean.setPrice(codes2.getString("ZZMRP"));
                bean.setUom(codes2.getString("MEINS"));
                bean.setBatchNo(codes2.getString("CHARG"));
                if(!codes5.getString("MWSKZ").equals("")){
                	System.out.println("-----------MWSKZ-------"+codes5.getString("MWSKZ")); 
                	bean.setVatPer(codes5.getString("MWSKZ"));
                }
                for(int j = 0; j < codes3.getNumRows(); j++){
        			codes3.setRow(j);
        			if(codes2.getString("CHARG").equalsIgnoreCase(codes3.getString("CHARG"))){
        				bean.setPlant(codes3.getString("WERKS"));
                		bean.setStorageLoc(codes3.getString("LGORT"));
                		bean.setQuantity(Double.parseDouble(codes3.getString("CLABS")));
                		break;
        			}
        		}
                
                for(int k = 0; k < codes4.getNumRows(); k++){
        			codes4.setRow(k);
        			if(codes2.getString("CHARG").equalsIgnoreCase(codes4.getString("CHARG"))){
        				try{
        	            	if(!codes4.getString("VFDAT").equals("")){
        	            		Date expDate	=	sdf.parse(codes4.getString("VFDAT"));
        	            		System.out.println("-----expdate-----"+expDate);
        	            		bean.setExpDate(sdf1.format(expDate));
        	            	}else
        	            		bean.setExpDate("");
        	            	if(!codes4.getString("HSDAT").equals("")){
        	            		Date mfgDate	=	sdf.parse(codes4.getString("HSDAT"));
        	            		System.out.println("---mdf------"+mfgDate);
        	            		bean.setMfgDate(sdf1.format(mfgDate));
        	            	}else
        	            		bean.setMfgDate("");
                    	}catch(Exception e){
                    		e.printStackTrace();
                    	}
                		break;
        			}
        		}
                listOfIds.add(bean);
            }
        }catch(AbapException e) {
        	e.printStackTrace();
        }

        JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
        if(!returnStructure.isEmpty()){
        	if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
        		listOfIds	=	new ArrayList<DrugsVo>();
        		message=returnStructure.getString("MESSAGE");
        		DrugsVo	drugVo	=	new DrugsVo();
        		drugVo.setMessage(message);
        		listOfIds.add(drugVo);
	        	System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
	            //throw new RuntimeException(returnStructure.getString("MESSAGE"));
	         }else{
	        	 message=returnStructure.getString("MESSAGE");
	        	 System.out.println("Message-----in succes---"+returnStructure.getString("MESSAGE"));	
	         }
        }
        System.out.println("******************---"+listOfIds.size());
        return listOfIds;	
	}
	
	public ArrayList<DrugsVo> getDrugsMaster(String id,String locationCode,String storeCode) throws JCoException  {
		System.out.println("--------------********Into JCO Drugs Function************-----------");
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		String desc				=	null;
		String message			=	"";
		ArrayList<DrugsVo> listOfIds	=	new ArrayList();
		//Hashtable ht	=	new Hashtable();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_GOODS_RECPT_TAB_PRICE");
        if(function == null)
            throw new RuntimeException("ZNR_FM_GOODS_RECPT_TAB_PRICE not found in SAP.");
        System.out.println("----------ID--------"+id);
        System.out.println("-----storeCode-------"+storeCode);
        System.out.println("-----locationCode-------"+locationCode);
    	function.getImportParameterList().setValue("IV_MATNR", id);
    	function.getImportParameterList().setValue("IV_LGORT", storeCode);
    	function.getImportParameterList().setValue("IV_WERKS", locationCode);
        try {
        	function.execute(destination);
        	//												
        	DrugsVo bean	=	null;
        	JCoTable codes2 = function.getTableParameterList().getTable("T_FINAL");
        	for (int i = 0; i < codes2.getNumRows(); i++){
        		System.out.println("-------i------"+i);
        		codes2.setRow(i);
        		bean	=	new DrugsVo();
                System.out.println("-----------MATNR-------"+codes2.getString("MATNR"));
                System.out.println("-----------MEINS-------"+codes2.getString("MEINS"));
                System.out.println("-----------ERFME-------"+codes2.getString("ERFME"));
                System.out.println("-----------BATCH-------"+codes2.getString("BATCH")); 
                System.out.println("-----------TAX-------"+codes2.getString("TAX")); 
                bean.setMaterialNo(codes2.getString("MATNR"));
                bean.setBatchNo(codes2.getString("BATCH"));
                bean.setUom(codes2.getString("MEINS"));
                
                if(codes2.getString("MEINS").equals(codes2.getString("ERFME"))){
                	bean.setPrice(codes2.getString("MRP"));
                    System.out.println("-----------MRP-------"+codes2.getString("MRP"));
                }else{//This is converted price
                	bean.setPrice(codes2.getString("ACTL_PRICE"));
                    System.out.println("-----------ACTL_PRICE-------"+codes2.getString("ACTL_PRICE"));
                }
                
                if(!codes2.getString("TAX").equals("")){
                	System.out.println("-----------TAX-------"+codes2.getString("TAX")); 
                	bean.setVatPer(codes2.getString("TAX"));
                }
				bean.setPlant(codes2.getString("PLANT"));
	    		bean.setStorageLoc(codes2.getString("STR_LOC"));
	    		bean.setQuantity(Double.parseDouble(codes2.getString("STOCK")));
	    		if(!codes2.getString("EXP_DAT").equals("")){
            		Date expDate	=	sdf.parse(codes2.getString("EXP_DAT"));
            		System.out.println("-----expdate-----"+expDate);
            		bean.setExpDate(sdf1.format(expDate));
            	}else{
            		bean.setExpDate("");
            	}
	    		if(!codes2.getString("MANF_DAT").equals("")){
            		Date mfgDate	=	sdf.parse(codes2.getString("MANF_DAT"));
            		System.out.println("---mdf------"+mfgDate);
            		bean.setMfgDate(sdf1.format(mfgDate));
            	}else{
            		bean.setMfgDate("");
            	}	
                
                listOfIds.add(bean);
            }
        }catch(Exception e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }

        JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
        if(!returnStructure.isEmpty()){
        	if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
        		listOfIds	=	new ArrayList<DrugsVo>();
        		message=returnStructure.getString("MESSAGE");
        		DrugsVo	drugVo	=	new DrugsVo();
        		drugVo.setMessage(message);
        		listOfIds.add(drugVo);
	        	System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
	            //throw new RuntimeException(returnStructure.getString("MESSAGE"));
	         }else{
	        	 message=returnStructure.getString("MESSAGE");
	        	 System.out.println("Message-----in succes---"+returnStructure.getString("MESSAGE"));	
	         }
        }
        System.out.println("******************---"+listOfIds.size());
        return listOfIds;	
	}
	

	public String saveDrugsReduction(ArrayList list){
		boolean flag		=	false;
		SapLogsTbl sapObj 	=	null;
		Date date			=	new Date();
		System.out.println("------saveDrugsReduction-----");
		String materialNo	=	null; 
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
	        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_SALE_CONSM_PRCY");
	        if(function == null)
	            throw new RuntimeException("ZNR_FM_SALE_CONSM_PRCY not found in SAP.");
	        
	        JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st		= userChangeInput.getStructure("IS_MAT");
	        
	        JCoParameterList userChangeInput1=function.getTableParameterList();
	        JCoTable t1 		= userChangeInput1.getTable("T_ITEM");
	        String patId		=	"";
	        String episodeId	=	"";
	        String refNo		=	"";
	        DrugsVo	bean		=	null;
	        for(int i=0;i<list.size();i++){
	        	bean		=	(DrugsVo)list.get(i);
	        	patId		=	"";
	        	if(i==0){
	        		System.out.println("-----------******PSTNG_DATE in IS_MAT******-------"+date);
	    	        st.setValue("PSTNG_DATE",date);
	    	        st.setValue("DOC_DATE",date);
	    	        st.setValue("MOVE_TYPE",bean.getMovementType());
	    	        st.setValue("PLANT", bean.getPlant());
	    	        st.setValue("STR_LOC", bean.getStorageLoc());
	    	        st.setValue("KOSTL", bean.getCostCenter());
	    	        st.setValue("UNIQUE_ID", bean.getStockReductionRefNo());
	    	        System.out.println("------PLANT-------"+ bean.getPlant());
	    	        System.out.println("----------KOSTL--------------"+bean.getCostCenter());
	    	        System.out.println("----------STR_LOC--------------"+bean.getStorageLoc());
	    	        System.out.println("----------UNIQUE_ID--------------"+bean.getStockReductionRefNo());
	    	        
	    	        refNo		=	bean.getStockReductionRefNo();
	    	        episodeId	=	bean.getEpisodeId();
	        	}
	        	t1.appendRow();
		        System.out.println("--------*******In t_item*****-----------"+bean.getMaterialNo());
		        System.out.println("----------MATNR----------"+bean.getMaterialNo());
		        System.out.println("----------BATCH----------"+bean.getBatchNo());
		        System.out.println("----------ERFMG----------"+bean.getQuantityOrdered());
		        t1.setValue("MATNR", bean.getMaterialNo());
		    	t1.setValue("BATCH", bean.getBatchNo());
		    	t1.setValue("ERFMG", bean.getQuantityOrdered());
		    	if(bean.getUom()!=null && !bean.getUom().equals("")){
		    		t1.setValue("ERFME", bean.getUom());
		    		System.out.println("----------ERFME----------"+bean.getUom());
		    	}
		    	if(bean.getPatientId()!=null && bean.getPatientId().startsWith("EXT")){
	    			patId	=	bean.getPatientId().substring(3);
	    		}else if(bean.getPatientId()!=null){
	    			patId	=	"00"+bean.getPatientId().substring(2);
	    		}
		        t1.setValue("CUSTOMER", patId);
	        }
	  
	        function.getImportParameterList().setValue("IS_MAT", st);
	        //function.getImportParameterList().setValue("T_ITEM", t1);
	        
	        try {
	        	function.execute(destination);
	        	flag=true;
	        }catch(AbapException e) {
	        	util.printStackTraceMessage(e);
				log.error(e);
	        }
	        JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
	        if(!returnStructure.isEmpty()){
	        	sapObj	=	new SapLogsTbl();
	        	if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
		        	System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
		        	sapObj.setFlag("F");
	        	}else{
	        		System.out.println("Message-----in succes---"+returnStructure.getString("MESSAGE"));
	        		sapObj.setFlag("S");
	        	}
	        	sapObj.setEpisodeId(episodeId);
	        	sapObj.setUniqueId(refNo);
	        	sapObj.setMessage(returnStructure.getString("MESSAGE"));
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				sapObj.setGeneratedDate(resultdate);
				util.save(sapObj);
	        }
	        materialNo= function.getExportParameterList().getString("MAT_DOC");
	        if(materialNo!=null){
	        	System.out.println("-----MaterialNo---"+materialNo);
	        }
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
		}
		return materialNo;
	}
	

	public String savePatientRFC(PatientDetailsTbl bean,UserProfilesTbl user,String patCatCode,String titDesc,String ctyCode,String stCode,int patCatGlAccCode){
		SapLogsTbl sapObj =	null;
		boolean flag=true;
		String message="";
		
		
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
	        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PAT_CREAT_BEND");
	        if(function == null)
	            throw new RuntimeException("ZNR_FM_PAT_CREAT_BEND not found in SAP.");
	        JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        if(bean.getMasterPatientcategoryTbl().getPatientCategoryId()==1009){
	        	st.setValue("KUNNR",bean.getPatientId().substring(3));
	        }else{
	        	st.setValue("KUNNR",bean.getPatientId().substring(2));
	        }
	        st.setValue("BUKRS",user.getMasterServiceEntityTbl().getServiceEntityCode());
	        st.setValue("KTOKD",patCatCode);
	        st.setValue("TITLE_MEDI", titDesc);
	        st.setValue("NAME1", bean.getFirstName());
	        st.setValue("NAME2", bean.getMiddleName());
	        st.setValue("NAME3", bean.getLastName());
	    	st.setValue("STR_SUPPL1", bean.getCorrHsno());
	    	st.setValue("STR_SUPPL2", bean.getCorrStreet());
	    	st.setValue("HOME_CITY", bean.getCorrCity());
	    	st.setValue("POST_CODE1", bean.getCorrPincode());
	    	st.setValue("COUNTRY", ctyCode);
	    	st.setValue("REGION", stCode);
	    	st.setValue("LANGU", "EN");
	    	st.setValue("MOB_NUMBER", bean.getMobile());
	    	st.setValue("AKONT", patCatGlAccCode);
	    	st.setValue("ZUAWA", "031");
	    	st.setValue("ZTERM", "0001");
	    	function.getImportParameterList().setValue("IS_PAT", st);
	        try {
	        	function.execute(destination);
	        }catch(AbapException e) {
	        	util.printStackTraceMessage(e);
				log.error(e);
	        	message="Exception in execution of Customer creation RFC";
	        	flag=false;
	        }
	        JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
	        
	        if(!returnStructure.isEmpty()){
	        	sapObj = new SapLogsTbl();
	        	if ( (!returnStructure.getString("TYPE").equals("") && returnStructure.getString("TYPE").equals("E"))  ) {
	        		message=returnStructure.getString("MESSAGE");
		        	System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
		            //throw new RuntimeException(returnStructure.getString("MESSAGE"));
		        	sapObj.setFlag("F");
		         }else{
		        	 message=returnStructure.getString("MESSAGE");
		        	 System.out.println("Message-----in succes---"+returnStructure.getString("MESSAGE"));
		        	 sapObj.setFlag("S");
		         }
	        	if(!message.equalsIgnoreCase("")){
		        	flag=false;
		        }
	        	//sapObj.setEpisodeId(episodeId);
	        	//sapObj.setUniqueId(refNo);
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				sapObj.setUniqueId(bean.getPatientId());
				sapObj.setGeneratedDate(resultdate);
				util.save(sapObj);
	        }
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			flag=false;
			message="Exception in execution of Customer creation RFC";
		}
		return message;
	}
	
	public EntityWithMessage savePatientInvoiceandPaymentRFC(UserProfilesTbl user,String patientId,double amount,Date date,String invOrPay,int glAcc,String refNo){
		SapLogsTbl sapObj	=	null;
		boolean flag=false;
		String billNo=null; 
		EntityWithMessage entity=new EntityWithMessage();
		try{
			String userBy="";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				userBy				=	user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				userBy				=	userBy+" "+user.getEmpDetailsTbl().getLastName();
			}	
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
	        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PATREG_INVOICE");
	        if(function == null)
	            throw new RuntimeException("ZNR_FM_PATREG_INVOICE not found in SAP.");
	        JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        System.out.println("pat Id-----"+patientId);
	        System.out.println("ref No-----"+refNo);
	        st.setValue("KUNNR",patientId);
	        //st.setValue("KUNNR","35");
	        st.setValue("BUKRS",user.getMasterServiceEntityTbl().getServiceEntityCode());
	        st.setValue("AMT_DOCCUR",amount);
	        st.setValue("DOC_DATE",date);
	        st.setValue("PSTNG_DATE",date);
	        st.setValue("GL_ACCOUNT","00"+glAcc);
	        st.setValue("UNIQUE_ID",refNo);
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
	        function.getImportParameterList().setValue("IS_REF_CUST",patientId);
			function.getImportParameterList().setValue("IS_JAVA_USER",userBy);
			function.getImportParameterList().setValue("IS_ENCTR_ID",patientId);
	        try {
	        	function.execute(destination);
	        	flag=true;
	        }catch(AbapException e) {
	        	flag=false;	
	        	util.printStackTraceMessage(e);
				log.error(e);
	        }
	        JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
	        for (int i = 0; i < returnStructure.getNumRows(); i++){
	        	returnStructure.setRow(i);
	        	sapObj	=	new SapLogsTbl();
	        	 if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
	 	        	System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
	 	        	entity.setMessage(returnStructure.getString("MESSAGE"));
	 	        	flag=false;
	 	        	sapObj.setFlag("F");
	 	         }else{
	 	        	 System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
	 	        	entity.setMessage(returnStructure.getString("MESSAGE"));
	 	        	sapObj.setFlag("S");
	 	         }
	        	//sapObj.setEpisodeId(episodeId);
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(refNo);
				sapObj.setGeneratedDate(date);
				util.save(sapObj);
            }
	       
	        billNo= function.getExportParameterList().getString("OBJ_KEY");
	        if(billNo!=null){
	        	System.out.println("-----billNo---"+billNo);
	        	entity.setBillNo(billNo);
	        }
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
		}
		return entity;
	}
	

	
	
	public String savePharmacyInvoiceandPaymentRFC(UserProfilesTbl user,String patientId,double amount,double discAmt,Date date,String invOrPay,int glAcc,int discGLAccount){
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	"";
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PHRCY_INVOICE");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PHRCY_INVOICE not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
			JCoStructure st= userChangeInput.getStructure("IS_PAT");
			if(patientId!=null && !patientId.equals("")){
				st.setValue("KUNNR",patientId);
			}
			//st.setValue("KUNNR","35");
			if(user!=null && user.getMasterServiceEntityTbl()!=null && user.getMasterServiceEntityTbl().getServiceEntityCode()!=null && !user.getMasterServiceEntityTbl().getServiceEntityCode().equals("") ){
				st.setValue("BUKRS",user.getMasterServiceEntityTbl().getServiceEntityCode());
			}
			System.out.println("..................."+amount);
			st.setValue("AMT_DOCCUR",amount);
			System.out.println("/////discount"+discAmt);
			st.setValue("DISCOUNT",discAmt);
			st.setValue("DISGL_ACCOUNT","00"+discGLAccount);
			if(date!=null){
				st.setValue("DOC_DATE",date);
				st.setValue("PSTNG_DATE",date);
			}
			st.setValue("GL_ACCOUNT","00"+glAcc);// add 00 for GLAccount
			function.getImportParameterList().setValue("IS_PAT", st);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}
			
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePharmacyInvoiceandPaymentRFC-----");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return concatBillNoClearNo;
//		return billNo;
	}
	
//RFC for payment with lineitem wise vat amt and discount
	public String savePharmacyInvoiceandPaymentForOPD(ArrayList list,ArrayList paymentModeList,Double totalBillAmount,Double netAmount,Double totalDiscAmt,Double totalVat,String invOrPay,String glAccount,String glDisAccount,String VATGlAccount,String roundOffGlAccount,String refNo){
		SapLogsTbl sapObj			=	null;
		long serverTime 			=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 	=	new java.util.Date(serverTime);
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------savePharmacyInvoiceandPaymentForOPD-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PHRCY_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PHRCY_INVOICE_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        DrugsVo	drugsVO 	=null;
	        PaymentInvoiceVO multi	=	null;
	        String patId	=	"";
	        String episodeId	=	"";
	        String genBy		=	"";
	        if(invOrPay.equalsIgnoreCase("DR")){
	        	System.out.println("============================start of DR======================");
	        	for(int i=0;i<list.size();i++){
	        		drugsVO	=	(DrugsVo)list.get(i);
		    		if(drugsVO.getPatientId().startsWith("EXT")){
		    			patId	=	drugsVO.getPatientId().substring(3);
		    		}else{
		    			patId	=	"00"+drugsVO.getPatientId().substring(2);
		    		}
		    		episodeId	=	drugsVO.getEpisodeId();
		    		genBy		=	drugsVO.getGeneratedBy();
		    		
		    		//Double totAmount		=	netAmount+totalDiscAmt;
		    		Double totalDiscAmt1	=	totalDiscAmt;
		    		Double totalBillAmount1	=	totalBillAmount;
		    		if(i==0){
		    			Double roundOff1	=	totalBillAmount - (netAmount+totalDiscAmt);
			        	roundOff1			=	Math.round(roundOff1 * 100.0) / 100.0;
			        	if(roundOff1>0.0){
			        		totalDiscAmt1	=	totalDiscAmt1+roundOff1; // it is rounded to lower decimal and its a loss to CH13
			        	}else{
			        		totalBillAmount1 =	totalBillAmount1-roundOff1;// it is rounded to uper decimal and its a profit to CH13
			        	}
			        	
		    			System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+drugsVO.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------AMT_DOCCUR--------------"+totalBillAmount1);//totAmount
			        	System.out.println("-----------DISCOUNT--------------"+totalDiscAmt1);
			        	System.out.println("-----------UNIQUE_ID--------------"+refNo);
		        		System.out.println("---------------------End of Header----------------------");
		        		//
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",drugsVO.getCompanyCode());
		    			st.setValue("DOC_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("PSTNG_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("AMT_DOCCUR",totalBillAmount1);//send total amt+vatAmt==totAmount
		    			st.setValue("DISCOUNT",totalDiscAmt1);
		    			st.setValue("UNIQUE_ID", refNo);
		    		}
		    		
		    		st1.appendRow();
	        		System.out.println("*****************Line Item*****************----i-----"+i+"-----"+invOrPay);
	        		System.out.println("-----------PROFIT_CTR--------------"+drugsVO.getProfitCenter());
		        	System.out.println("-----------ITEM_TEXT--------------"+drugsVO.getMaterialDesc());
		        	System.out.println("-----------GL_ACCOUNT--------------00"+glAccount);
		        	System.out.println("-----------DISCOUNT--------------"+drugsVO.getDiscAmt());
		        	System.out.println("-----------DISGL_ACCOUNT--------------00"+glDisAccount);
		        	System.out.println("-----------Item Amount--------------"+drugsVO.getItemAmount());
		        	System.out.println("-----------Vat-----------------------"+drugsVO.getVatAmt());
		        	Double itemAmt=drugsVO.getItemAmount()- Double.parseDouble(drugsVO.getVatAmt());
		        	itemAmt		=	Math.round(itemAmt * 100.0) / 100.0;
		        	System.out.println("-----------AMT_DOCCUR(item-vat)----------------"+itemAmt);
		        	
		        	Double lineItemDiscAmt	=	0.0;
		        	if(drugsVO.getDiscAmt()!=null && !drugsVO.getDiscAmt().equals("")){
		        		lineItemDiscAmt	=	Double.parseDouble(drugsVO.getDiscAmt());
		        	}
		        	st1.setValue("PROFIT_CTR", drugsVO.getProfitCenter());
		        	st1.setValue("ITEM_TEXT", drugsVO.getMaterialDesc());
		        	st1.setValue("MATERIAL", drugsVO.getMaterialNo());
		        	st1.setValue("AMT_DOCCUR", itemAmt);
		        	st1.setValue("GL_ACCOUNT", "00"+glAccount);
		        	st1.setValue("DISCOUNT", lineItemDiscAmt);
		        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
		    		
		        	if(i==0){//For Rounding off earlier
			    		st1.appendRow();
		        		System.out.println("*****************Line Item*****************----i-----"+i+"-----"+invOrPay);
		        		System.out.println("-----------PROFIT_CTR--------------"+drugsVO.getProfitCenter());
			        	System.out.println("-----------ITEM_TEXT--------------"+drugsVO.getMaterialDesc());
			        	System.out.println("-----------GL_ACCOUNT--------------00"+glAccount);
			        	System.out.println("-----------DISCOUNT--------------"+totalDiscAmt);//drugsVO.getDiscAmt()
			        	System.out.println("-----------DISGL_ACCOUNT--------------00"+glDisAccount);
			        	System.out.println("-----------Item Amount--------------"+totAmount);//drugsVO.getItemAmount()
			        	System.out.println("-----------Vat-----------------------"+totalVat);//drugsVO.getVatAmt()
			        	//double itemAmt=drugsVO.getItemAmount()- Double.parseDouble(drugsVO.getVatAmt());
			        	Double itemAmt=totAmount- totalVat;
			        	itemAmt		=	Math.round(itemAmt * 100.0) / 100.0;
			        	System.out.println("-----------AMT_DOCCUR(item-vat)----------------"+itemAmt);
	//		        	double lineItemDiscAmt	=	0.0;
	//		        	if(drugsVO.getDiscAmt()!=null && !drugsVO.getDiscAmt().equals("")){
	//		        		lineItemDiscAmt	=	Double.parseDouble(drugsVO.getDiscAmt());
	//		        	}
			        	st1.setValue("PROFIT_CTR", drugsVO.getProfitCenter());
			        	st1.setValue("ITEM_TEXT", drugsVO.getMaterialDesc());
			        	st1.setValue("AMT_DOCCUR", itemAmt);
			        	st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	st1.setValue("DISCOUNT", totalDiscAmt);//lineItemDiscAmt
			        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
		    		}
	        	}
	        }
	        if(invOrPay.equalsIgnoreCase("DR")){
	        	st1.appendRow();
	        	System.out.println("*****************VAT Line***********************");
	        	String desc	=	"VAT";
	        	System.out.println("------AMT_DOCCUR----vat----------"+totalVat);//35.5
	        	System.out.println("----------ITem Text----------"+desc);
	        	System.out.println("----------VATGlAccount----------"+VATGlAccount);
	        	
	        	//for vat amt with gl acount
	        	st1.setValue("PROFIT_CTR", "ZDUMMY");
	        	st1.setValue("ITEM_TEXT", desc);
	        	st1.setValue("AMT_DOCCUR", totalVat);//send vat amt
	        	st1.setValue("GL_ACCOUNT", "00"+VATGlAccount);
	        	st1.setValue("DISCOUNT", 0);//send discount and discGLAccout as zeroes
	        	st1.setValue("DISGL_ACCOUNT",0);
	        	
	        	Double roundOff	=	totalBillAmount - (netAmount+totalDiscAmt);
	        	roundOff		=	Math.round(roundOff * 100.0) / 100.0;
	        	
	        	System.out.println("*****************Round Off Line***********************");
	        	String desc1	=	"RoundOffPharmacy";
	        	System.out.println("------AMT_DOCCUR----Round----------:"+roundOff);//35.5
	        	System.out.println("----------ITem Text----------"+desc1);
	        	System.out.println("----------RoundGlAccount----------:"+roundOffGlAccount);
	        	//for Round off values
	        	if(roundOff<0.0){
	        		st1.appendRow();
	        		st1.setValue("PROFIT_CTR", "ZDUMMY");
		        	st1.setValue("ITEM_TEXT", desc1);
		        	st1.setValue("AMT_DOCCUR", -roundOff);//If we are rounding to higher values it is a profit to company
		        	st1.setValue("GL_ACCOUNT", "00"+roundOffGlAccount);
		        	st1.setValue("DISCOUNT", 0);
		        	st1.setValue("DISGL_ACCOUNT","0");
	        	}else if(roundOff>0.0){
	        		st1.appendRow();
	        		st1.setValue("PROFIT_CTR", "ZDUMMY");
		        	st1.setValue("ITEM_TEXT", desc1);
		        	st1.setValue("AMT_DOCCUR", 0);
		        	st1.setValue("GL_ACCOUNT", "0");
		        	st1.setValue("DISCOUNT", roundOff);//If we are rounding to lower values it is loss
		        	st1.setValue("DISGL_ACCOUNT","00"+roundOffGlAccount);
	        	}
	        	
	        }
	        System.out.println("============================End of DR======================");
	        if(invOrPay.equalsIgnoreCase("DZ")){
	        	for(int i=0;i<paymentModeList.size();i++){
	        		multi	=	(PaymentInvoiceVO)paymentModeList.get(i);
    				if(i==0){
    					drugsVO	=	(DrugsVo)list.get(i);
    					if(drugsVO.getPatientId().startsWith("EXT")){
    		    			patId	=	drugsVO.getPatientId().substring(3);
    		    		}else{
    		    			patId	=	"00"+drugsVO.getPatientId().substring(2);
    		    		}
    					episodeId	=	drugsVO.getEpisodeId();
    		    		genBy		=	drugsVO.getGeneratedBy();
    		    		
    	        		System.out.println("****************DZ ******************----i-----"+i+"-----"+invOrPay);
		        		
		        		System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+drugsVO.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------GL_ACCOUNT--------------00"+glAccount);
			        	System.out.println("-----------AMT_DOCCUR--------------"+netAmount);
			        	System.out.println("-----------UNIQUE_ID--------------"+refNo);
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",drugsVO.getCompanyCode());
		    			st.setValue("DOC_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("PSTNG_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("AMT_DOCCUR",netAmount);
		    			st.setValue("DISCOUNT",0);
		    			st.setValue("UNIQUE_ID", refNo);
	    			}
    				System.out.println("-----------DZ---------------i-----"+i+"-----"+invOrPay);
    				System.out.println("-----------AMT_DOCCUR -----------"+multi.getAmountByPayMode());
    				System.out.println("-----------GL_ACCOUNT-----------"+multi.getGlAccount());
    				st1.appendRow();
	        		String desc	=	"OPPharmMultPay";
		        	st1.setValue("ITEM_TEXT", desc);
		        	st1.setValue("AMT_DOCCUR", multi.getAmountByPayMode());//correct amt
		        	st1.setValue("GL_ACCOUNT", "00"+multi.getGlAccount());
		        	st1.setValue("DISCOUNT", 0);
		        	st1.setValue("DISGL_ACCOUNT",0);
	        	}
	        }
	        //Modified on 22/8/14
	        System.out.println("==============patId==================="+patId);
	        System.out.println("==============genBy==================="+genBy);
	        System.out.println("==============episodeId==================="+episodeId);
	        function.getImportParameterList().setValue("IS_REF_CUST",patId);
			function.getImportParameterList().setValue("IS_JAVA_USER",genBy);
			if(episodeId!=null && !episodeId.equals("")){
				function.getImportParameterList().setValue("IS_ENCTR_ID",episodeId);
			}else{
				function.getImportParameterList().setValue("IS_ENCTR_ID",patId);
			}
			
			
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			function.getImportParameterList().setValue("IV_BRANCH",patId);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(episodeId);
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(refNo);
				sapObj.setGeneratedDate(resultdate);
				util.save(sapObj);
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---:"+billNo+"---clearanceNo----:"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return concatBillNoClearNo;
	}
	
	public String savePharmacyInvoiceandPaymentWithVatRFC(ArrayList list,PharStockIssueHeaderTbl bean,Double totalLineItemDiscAmt,String invOrPay,String glAccount,String glDisAccount,String VATGlAccount){
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------savePharmacyInvoiceandPaymentWithVatRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PHRCY_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PHRCY_INVOICE_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        DrugsVo	drugsVO 	=null;
	        String patId	=	"";
	        if(invOrPay.equalsIgnoreCase("DR")){
	        	System.out.println("============================start of DR======================");
	        	for(int i=0;i<list.size();i++){
	        		drugsVO	=	(DrugsVo)list.get(i);
		    		patId	=	"00"+drugsVO.getPatientId().substring(2);
		    		if(i==0){
		    			System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+drugsVO.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getTotalAmount());
			        	System.out.println("-----------DISCOUNT--------------"+totalLineItemDiscAmt);
		        		System.out.println("---------------------End of Header----------------------");
		        		double totAmtWithVatAmt	=0.0;
		        		if(bean!=null && bean.getTotalAmount()!=null && !bean.getTotalAmount().equals("")){
		        			totAmtWithVatAmt	=	bean.getTotalAmount();
		        		}
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",drugsVO.getCompanyCode());
		    			st.setValue("DOC_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("PSTNG_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("AMT_DOCCUR",totAmtWithVatAmt);//send total amt+vatAmt
		    			st.setValue("DISCOUNT",totalLineItemDiscAmt);
		    		}
		    		st1.appendRow();
	        		System.out.println("*****************Line Item*****************----i-----"+i+"-----"+invOrPay);
	        		System.out.println("-----------PROFIT_CTR--------------"+drugsVO.getProfitCenter());
		        	System.out.println("-----------ITEM_TEXT--------------"+drugsVO.getMaterialDesc());
		        	System.out.println("-----------GL_ACCOUNT--------------00"+glAccount);
		        	System.out.println("-----------DISCOUNT--------------"+drugsVO.getDiscAmt());
		        	System.out.println("-----------DISGL_ACCOUNT--------------00"+glDisAccount);
		        	double itemAmt=drugsVO.getItemAmount()- Double.parseDouble(drugsVO.getVatAmt());
		        	System.out.println("--------------item amount after VAT****"+itemAmt);
		        	double lineItemDiscAmt	=	0.0;
		        	if(drugsVO.getDiscAmt()!=null && !drugsVO.getDiscAmt().equals("")){
		        		lineItemDiscAmt	=	Double.parseDouble(drugsVO.getDiscAmt());
		        	}
		        	st1.setValue("PROFIT_CTR", drugsVO.getProfitCenter());
		        	st1.setValue("ITEM_TEXT", drugsVO.getMaterialDesc());
		        	st1.setValue("AMT_DOCCUR", itemAmt);
		        	st1.setValue("GL_ACCOUNT", "00"+glAccount);
		        	st1.setValue("DISCOUNT", lineItemDiscAmt);
		        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
	        	}
	        }
	        if(invOrPay.equalsIgnoreCase("DR")){
	        	st1.appendRow();
	        	System.out.println("*****************VAT Line***********************");
	        	String desc	=	"VAT";
	        	System.out.println("------AMT_DOCCUR----vat----------"+bean.getVatAmount());//35.5
	        	System.out.println("----------ITem Text----------"+desc);
	        	System.out.println("----------VATGlAccount----------"+VATGlAccount);
	        	
	        	//for vat amt with gl acount
	        	st1.setValue("PROFIT_CTR", "ZDUMMY");
	        	st1.setValue("ITEM_TEXT", desc);
	        	st1.setValue("AMT_DOCCUR", bean.getVatAmount());//send vat amt
	        	st1.setValue("GL_ACCOUNT", "00"+VATGlAccount);
	        	st1.setValue("DISCOUNT", 0);//send discount and discGLAccout as zeroes
	        	st1.setValue("DISGL_ACCOUNT",0);
	        }
	        System.out.println("============================End of DR======================");
	        if(invOrPay.equalsIgnoreCase("DZ")){
	        	for(int i=0;i<list.size();i++){
	        		drugsVO	=	(DrugsVo)list.get(i);
    				patId	=	"";
    				patId	=	"00"+drugsVO.getPatientId().substring(2);

    				if(i==0){
		        		System.out.println("****************DZ ******************----i-----"+i+"-----"+invOrPay);
		        		
		        		System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+drugsVO.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDiscountAmount());
			        	System.out.println("-----------GL_ACCOUNT--------------00"+glAccount);
			        	double totAmtWithoutDisc=0.0;
			        	if(bean.getDiscountAmount()!=null &&!bean.getDiscountAmount().equals("") && bean.getTotalAmount()!=null &&!bean.getTotalAmount().equals("")){
			        		totAmtWithoutDisc	=	bean.getTotalAmount()-bean.getDiscountAmount();
			        	}else{
			        		totAmtWithoutDisc	=	bean.getTotalAmount();
			        	}
			        	System.out.println("---AMT_DOCCUR--------totAmtWithoutDisc--------------"+totAmtWithoutDisc);
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",drugsVO.getCompanyCode());
		    			st.setValue("DOC_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("PSTNG_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("AMT_DOCCUR",totAmtWithoutDisc);
		    			st.setValue("DISCOUNT",0);
	    				
	    				st1.appendRow();
		        		String desc	=	"VAT";
			        	st1.setValue("ITEM_TEXT", desc);
			        	st1.setValue("AMT_DOCCUR", totAmtWithoutDisc);//correct amt
			        	st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	st1.setValue("DISCOUNT", 0);
			        	st1.setValue("DISGL_ACCOUNT",0);
    				}
	        	}
	        }
	      
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			function.getImportParameterList().setValue("IV_BRANCH",patId);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---:"+billNo+"---clearanceNo----:"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return concatBillNoClearNo;
	}

	//stock return RFC with vat lineItem
	
	public String savePharmStockReturnWithVat(ArrayList list,PharStockIssueHeaderTbl bean,Double totalLineItemDiscAmt,String invOrPay,String glAccount,String glDisAccount,String VATGlAccount){
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------savePharmStockReturnWithVat-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PHRCY_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PHRCY_INVOICE_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        DrugsVo	drugsVO 	=null;
	        String patId	=	"";
	        if(invOrPay.equalsIgnoreCase("DR")){
	        	for(int i=0;i<list.size();i++){
	        		drugsVO	=	(DrugsVo)list.get(i);
	        		System.out.println("patient Id.."+drugsVO.getPatientId());
		    		if(bean.getPatientCategoryCode() == 1009){
		    			 patId	=	bean.getPatientId().substring(3);
		    		}else{
		    			 patId	=	"00"+bean.getPatientId().substring(2);
		    		}
		    		patId	=	"00"+drugsVO.getPatientId().substring(2);
		    		if(i==0){
		    			System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+drugsVO.getPatientId());
			        	System.out.println("-----------BUKRS--------------"+drugsVO.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getTotalAmount());
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDiscountAmount());
			        	System.out.println("-----------Total LineItem DISCOUNT AMT--------------"+drugsVO.getItemTotalAmount());
			        	System.out.println("-----------Total LineItem DISCOUNT AMT1--------------"+totalLineItemDiscAmt);
		        		System.out.println("-------------------------------------------");
		        		double totAmtWithVatAmt	=	bean.getTotalAmount()+bean.getVatAmount();
			        	System.out.println("-----------TotalAmtWithVAT--------------"+totAmtWithVatAmt);
		        		if(bean.getPaymentType()!=null){
		        			st.setValue("KUNNR",bean.getCorporateId());
		        		}else{
//		        			st.setValue("KUNNR",patId);
//		        		}
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",drugsVO.getCompanyCode());
		    			st.setValue("DOC_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("PSTNG_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("AMT_DOCCUR",totAmtWithVatAmt);//send total amt+vatAmt
//		    			st.setValue("AMT_DOCCUR",bean.getTotalAmount());
		    			st.setValue("DISCOUNT",totalLineItemDiscAmt);
//		    			st.setValue("DISCOUNT",bean.getDiscountAmount());
		    			
//		    			st.setValue("PRCTR",drugsVO.getProfitCenter());
		    		}
		    		st1.appendRow();
	        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
	        		System.out.println("-----------PROFIT_CTR--------------"+drugsVO.getProfitCenter());
		        	System.out.println("-----------ITEM_TEXT--------------"+drugsVO.getMaterialDesc());
		        	System.out.println("-----------AMT_DOCCUR--------------"+drugsVO.getItemAmount());
		        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        	System.out.println("-----------DISCOUNT--------------"+drugsVO.getDiscAmt());
		        	System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
		        	System.out.println("-----------VATAMOUNT--------------"+bean.getVatAmount());
		        	
		        	st1.setValue("PROFIT_CTR", drugsVO.getProfitCenter());
		        	st1.setValue("ITEM_TEXT", drugsVO.getMaterialDesc());
		        	st1.setValue("AMT_DOCCUR", drugsVO.getItemAmount());
		        	st1.setValue("GL_ACCOUNT", "00"+glAccount);
		        	st1.setValue("DISCOUNT", drugsVO.getDiscAmt());
		        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
			        	//st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	if(bean.getLuxuryTaxGlAccount()!=null){
			        		System.out.println("ServiceTaxGlAccount");
			        		st1.setValue("GL_ACCOUNT", "00"+bean.getLuxuryTaxGlAccount());
			        	}else{
			        		st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	}
//			        	st1.setValue("DISCOUNT", bean.getDiscountAmount());
	        	}
	        }
	        if(invOrPay.equalsIgnoreCase("DR")){
	        	st1.appendRow();
	        	String desc	=	"VAT";
	        	System.out.println("----------vat----------"+bean.getVatAmount());
	        	System.out.println("----------ITem Text----------"+drugsVO.getMaterialDesc());
	        	System.out.println("----------VATGlAccount----------"+VATGlAccount);
	        	
	        	//for vat amt with gl acount
	        	st1.setValue("PROFIT_CTR", "ZDUMMY");
	        	st1.setValue("ITEM_TEXT", desc);
	        	st1.setValue("AMT_DOCCUR", bean.getVatAmount());//send vat amt
	        	st1.setValue("GL_ACCOUNT", "00"+VATGlAccount);
//	        	st1.setValue("GL_ACCOUNT", "00"+"50000220");
	        	st1.setValue("DISCOUNT", 0);//send discount and discGLAccout as zeroes
	        	st1.setValue("DISGL_ACCOUNT",0);
	        }
	        
	        
	        /////////
	        
	        
	        /////////
	        
	        if(invOrPay.equalsIgnoreCase("DZ")){
	        	for(int i=0;i<list.size();i++){
	        		drugsVO	=	(DrugsVo)list.get(i);
    				patId	=	"";
    				patId	=	"00"+drugsVO.getPatientId().substring(2);
//					System.out.println("patient category code.."+bean.getPatientCategoryCode());
//					if(bean.getPatientCategoryCode() == 1009){
//						 patId	=	bean.getPatientId().substring(3);
//					}else{
//						 patId	=	"00"+bean.getPatientId().substring(2);
//					}
    				if(i==0){
		        		System.out.println("****************DZ ******************----i-----"+i+"-----"+invOrPay);
		        		
		        		System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+drugsVO.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+drugsVO.getGeneratedDate());
			        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getTotalAmount());
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDiscountAmount());
			        	System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
			        	System.out.println("-----------Total LineItem DISCOUNT AMT--------------"+drugsVO.getItemTotalAmount());
			        	System.out.println("-----------Total LineItem DISCOUNT AMT1--------------"+totalLineItemDiscAmt);
			        	double totAmtWithoutDisc	=	bean.getTotalAmount()+bean.getVatAmount();
//			        	double totAmtWithoutDisc	=	bean.getTotalAmount()+bean.getVatAmount()-bean.getDiscountAmount();
//			        	bean.getTotalAmount()+bean.getVatAmount();
			        	System.out.println("-----------totAmtWithoutDisc--------------"+totAmtWithoutDisc);
			        	
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",drugsVO.getCompanyCode());
		    			st.setValue("DOC_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("PSTNG_DATE",drugsVO.getGeneratedDate());
		    			st.setValue("AMT_DOCCUR",totAmtWithoutDisc);
//		    			st.setValue("AMT_DOCCUR",bean.getNetAmt());
//		    			st.setValue("DISCOUNT",bean.getDiscountAmount());
		    			st.setValue("DISCOUNT",0);
		    			//st.setValue("DISGL_ACCOUNT",0); 			
	    				
	    				st1.appendRow();
		        		String desc	=	"VAT";
		        		System.out.println("*************DZ*********************----i-----"+i+"-----"+invOrPay);
			        	
			        	System.out.println("-----------ITEM_TEXT--------------"+desc);
			        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getNetAmt());
			        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
			        	System.out.println("-----------DISCOUNT--------------"+drugsVO.getDiscAmt());
			        	System.out.println("-----------DISGL_ACCOUNT--------------"+"00"+glDisAccount);
			        	//st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());//it's take default value from sap
			        	double totalNetAmt=bean.getNetAmt()+bean.getVatAmount();
//			        	double totAmtWithoutDisc	=	bean.getTotalAmount()+bean.getVatAmount()-bean.getDiscountAmount();
//			        	System.out.println("-----------totAmtWithoutDisc--------------"+totAmtWithoutDisc);
			        	
			        	System.out.println("****totalNetAmt****"+totalNetAmt);
			        	
			        	st1.setValue("ITEM_TEXT", desc);
//			        	st1.setValue("AMT_DOCCUR", totalNetAmt);//sending the net amt with vat 
//			        	st1.setValue("AMT_DOCCUR", bean.getTotalAmount());
			        	st1.setValue("AMT_DOCCUR", totalNetAmt);//correct amt
//			        	st1.setValue("AMT_DOCCUR", totAmtWithoutDisc);//correct amt
//			        	st1.setValue("AMT_DOCCUR", bean.getNetAmt());//correct amt
			        	st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	st1.setValue("DISCOUNT", 0);
			        	st1.setValue("DISGL_ACCOUNT",0);
    				}
	        	}
	        }
	      
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			function.getImportParameterList().setValue("IV_BRANCH",patId);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return concatBillNoClearNo;
	}

	
	//end Stock Return RFC with vat lineItem
	
	public String savePharmacyInvoiceandPaymentWithVatRFC(UserProfilesTbl user,String patientId,double amount,double discAmt,Date date,String invOrPay,int glAcc,int discGLAccount){
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PHRCY_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PHRCY_INVOICE not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
			JCoStructure st= userChangeInput.getStructure("IS_PAT");
			st.setValue("KUNNR",patientId);
			//st.setValue("KUNNR","35");
			st.setValue("BUKRS",user.getMasterServiceEntityTbl().getServiceEntityCode());
			System.out.println("..................."+amount);
			st.setValue("AMT_DOCCUR",amount);
			System.out.println("/////discount"+discAmt);
			st.setValue("DISCOUNT",discAmt);
			st.setValue("DISGL_ACCOUNT","00"+discGLAccount);
			st.setValue("DOC_DATE",date);
			st.setValue("PSTNG_DATE",date);
			st.setValue("GL_ACCOUNT","00"+glAcc);// add 00 for GLAccount
			function.getImportParameterList().setValue("IS_PAT", st);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}
			
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePharmacyInvoiceandPaymentRFC-----");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return concatBillNoClearNo;
//		return billNo;
	}
	
	
	//
	public String saveDrugsStockReturn(ArrayList list){
		boolean flag				=	false;
		Date date					=	new Date();
		String materialNo			=	null;
		SapLogsTbl sapObj			=	null;
		long serverTime 			=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 	=	new java.util.Date(serverTime);
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
	        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_SALE_CONSM_PRCY_CANCEL");
	        if(function == null)
	            throw new RuntimeException("ZNR_FM_SALE_CONSM_PRCY_CANCEL not found in SAP.");
	        
	        JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_MAT");
	        JCoParameterList userChangeInput1=function.getTableParameterList();
	        JCoTable t1 = userChangeInput1.getTable("T_ITEM");
	        String patId		=	"";
	        String episodeId	=	"";
	        String refNo		=	"";
	        for(int i=0;i<list.size();i++){
	        	DrugsReturnVO	bean	=	(DrugsReturnVO)list.get(i);
	        	patId	=	"";
	        	if(i==0){
	        		System.out.println("-----------******PSTNG_DATE in IS_MAT******---"+bean.getDeliveryDate()+"----"+date);
	    	        st.setValue("PSTNG_DATE",date);
	    	        st.setValue("DOC_DATE",date);
	    	        st.setValue("MOVE_TYPE",252);
	    	        st.setValue("PLANT", bean.getPlant());
	    	        st.setValue("STR_LOC", bean.getStorageLoc());
	    	        st.setValue("KOSTL", bean.getCostCenter());
	    	        st.setValue("UNIQUE_ID", bean.getStockReductionRefNo());
	    	        System.out.println("----------PLANT----------------"+bean.getPlant());
	    	        System.out.println("----------STR_LOC--------------"+bean.getStorageLoc());
	    	        System.out.println("----------UNIQUE_ID------------"+bean.getStockReductionRefNo());
	    	        
	    	        episodeId	=	bean.getEpisodeId();
	    	        refNo		=	bean.getStockReductionRefNo();
	        	}
	        	t1.appendRow();
	        	System.out.println("--------*******In t_item*****-----------"+bean.getMaterialNo());
	        	System.out.println("----------MATNR----------"+bean.getMaterialDocumentId());
	        	System.out.println("----------MATNR----------"+bean.getDrugsName());
	        	System.out.println("----------BATCH----------"+bean.getBatchNo());
	        	System.out.println("----------ERFMG----------"+bean.getReturningQuantity());
		        t1.setValue("MATNR", bean.getMaterialDocumentId());
		        if(bean.getPatientId()!=null && bean.getPatientId().startsWith("EXT")){
	    			patId	=	bean.getPatientId().substring(3);
	    		}else if(bean.getPatientId()!=null){
	    			patId	=	"00"+bean.getPatientId().substring(2);
	    		}
		        t1.setValue("CUSTOMER", patId);
		    	t1.setValue("BATCH", bean.getBatchNo());
		    	t1.setValue("ERFMG", bean.getReturningQuantity());
		    	t1.setValue("ERFME", bean.getUOM());
	        }
	        function.getImportParameterList().setValue("IS_MAT", st);
	        //function.getImportParameterList().setValue("T_ITEM", t1);
	        
	        try {
	        	function.execute(destination);
	        	flag=true;
	        }catch(AbapException e) {
	        	util.printStackTraceMessage(e);
				log.error(e);
	        }
	        JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
	        if(!returnStructure.isEmpty()){
	        	sapObj		=	new SapLogsTbl();
	        	if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
	        		System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
	        		sapObj.setFlag("F");
	        		//throw new RuntimeException(returnStructure.getString("MESSAGE"));
	        	}else{
	        		System.out.println("Message-----in succes---"+returnStructure.getString("MESSAGE"));
	        		sapObj.setFlag("S");
	        	}
	        	sapObj.setEpisodeId(episodeId);
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(refNo);
				sapObj.setGeneratedDate(resultdate);
				util.save(sapObj);
	        }
	        materialNo= function.getExportParameterList().getString("MAT_DOC");
	        if(materialNo!=null){
	        	System.out.println("-----MaterialNo---"+materialNo);
	        }
	    }catch(Exception e){
	    	util.printStackTraceMessage(e);
			log.error(e);
		}
		return materialNo;
	}
	
	///
	public String saveDrugsStockReturnWithVat(ArrayList list,RetServiceDrugsItemTbl bean,Double totalLineItemDiscAmt,String invOrPay,String glAccount,String glDisAccount,String VATGlAccount,String roundOffGlAccount,String refNo){
		System.out.println("********In saveDrugsStockReturnWithVat*******");
		SapLogsTbl sapObj			=	null;
		boolean flag				=	false;
		String billNo				=	null;
		String concatBillNoClearNo	=	null;
		long serverTime 			=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 	=	new java.util.Date(serverTime);
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PHRCY_INVOICE_RET_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PHRCY_INVOICE_RET_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        DrugsReturnVO	drugsReturnVO 	=null;
	        String patId		=	"";
	        String episodeId	=	"";
	        String genBy		=	"";
	        if(invOrPay.equalsIgnoreCase("DG")){
	        	for(int i=0;i<list.size();i++){
	        		drugsReturnVO	=	(DrugsReturnVO)list.get(i);
	        		System.out.println("---------patient Id-------------"+drugsReturnVO.getPatientId());
	        		if(drugsReturnVO.getPatientId().startsWith("EXT")){
		    			patId	=	drugsReturnVO.getPatientId().substring(3);
		    		}else{
		    			patId	=	"00"+drugsReturnVO.getPatientId().substring(2);
		    			
		    		}
	        		if(drugsReturnVO.getEpisodeId()!=null && !drugsReturnVO.getEpisodeId().equals("") ){
	        			episodeId	=	drugsReturnVO.getEpisodeId();
	        		}
		    		genBy		=	drugsReturnVO.getGeneratedBy();
		    		System.out.println("---------episodeId---sub----------"+episodeId);
		    		
		    		if(i==0){
		    			System.out.println("---------patient Id---sub----i--inside----"+i);
		        		double totAmtIncludeVatAmt	=0.0;
		        		if(drugsReturnVO.getItemTotalAmount()!=null && !drugsReturnVO.getItemTotalAmount().equals("")){
		        			totAmtIncludeVatAmt	=	drugsReturnVO.getItemTotalAmount()-totalLineItemDiscAmt;
		        		}
		        		if(drugsReturnVO.getNetAmount()!=null){
		        			totAmtIncludeVatAmt	=	drugsReturnVO.getNetAmount();
		        		}
		        		Double roundOff1	=	drugsReturnVO.getItemTotalAmount()	-	(totalLineItemDiscAmt+drugsReturnVO.getNetAmount());
			        	roundOff1			=	Math.round(roundOff1 * 100.0) / 100.0;
			        	
		        		double totDiscAmt	=	totalLineItemDiscAmt;
		        		if(roundOff1>0.0){	//we have rounded to lower values and it is company profit
		        			totDiscAmt		=	totDiscAmt+roundOff1;
		        		}
		        		if(drugsReturnVO.getTotlLineItemRetDiscAmt()!=null && !drugsReturnVO.getTotlLineItemRetDiscAmt().equals("")){
		        			totalLineItemDiscAmt	=	drugsReturnVO.getTotlLineItemRetDiscAmt();
		        		}
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+drugsReturnVO.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+drugsReturnVO.getGeneratedDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+drugsReturnVO.getGeneratedDate());
			        	System.out.println("-----------AMT_DOCCUR--------------"+totAmtIncludeVatAmt);
			        	System.out.println("-----------DISCOUNT--------------"+totDiscAmt);
			        	System.out.println("-----------UNIQUE_ID--------------"+refNo);
			        	System.out.println("-------------------------------------------");
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",drugsReturnVO.getCompanyCode());
		    			st.setValue("DOC_DATE",drugsReturnVO.getGeneratedDate());
		    			st.setValue("PSTNG_DATE",drugsReturnVO.getGeneratedDate());
		    			st.setValue("AMT_DOCCUR",totAmtIncludeVatAmt);//send total amt+vatAmt//370 totlamt+vat-discat//5220
		    			st.setValue("DISCOUNT",totDiscAmt);//37 discamt 580
		    			st.setValue("UNIQUE_ID", refNo);
		    		}
		    		st1.appendRow();
	        		
		    		Double itemAmt=drugsReturnVO.getPrice()- (Double.parseDouble(drugsReturnVO.getVatAmt()));
		    		itemAmt		=	Math.round(itemAmt * 100.0) / 100.0;
		    		
		    		double lineItemDiscAmt	=	0.0;
		        	if(drugsReturnVO.getDiscAmt()!=null && !drugsReturnVO.getDiscAmt().equals("")){
		        		lineItemDiscAmt	=	Double.parseDouble(drugsReturnVO.getDiscAmt());
		        	}
		        	
		        	System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
	        		System.out.println("-----------PROFIT_CTR--------------"+drugsReturnVO.getProfitCenter());
		        	System.out.println("-----------ITEM_TEXT--------------"+drugsReturnVO.getMaterialDesc());
		        	System.out.println("-----------AMT_DOCCUR--------------"+itemAmt);
		        	System.out.println("-----------GL_ACCOUNT--------------00"+glAccount);
		        	System.out.println("-----------DISCOUNT--------------"+lineItemDiscAmt);
		        	System.out.println("-----------DISGL_ACCOUNT-------------00"+glDisAccount);
		        	
		        	st1.setValue("PROFIT_CTR", drugsReturnVO.getProfitCenter());
		        	st1.setValue("ITEM_TEXT", drugsReturnVO.getMaterialDesc());
		        	st1.setValue("MATERIAL", drugsReturnVO.getMaterialNo());
		        	st1.setValue("AMT_DOCCUR", itemAmt);//370 lineamt
		        	st1.setValue("GL_ACCOUNT", "00"+glAccount);			        	
		        	st1.setValue("DISCOUNT", lineItemDiscAmt);//580
		        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
	        	}
	        }
	        if(invOrPay.equalsIgnoreCase("DG")){
	        	st1.appendRow();
	        	String desc	=	"VAT";
	        	System.out.println("----------ITEM_TEXT----------"+desc);
	        	System.out.println("-------GL_ACCOUNT---VATGlAccount----------"+VATGlAccount);
	        	System.out.println("---------AMT_DOCCUR-Total VATAmount Total----------"+drugsReturnVO.getTotlLineItemRetVatAmt());
	        	
	        	//for vat amt with gl acount
	        	st1.setValue("PROFIT_CTR", "ZDUMMY");
	        	st1.setValue("ITEM_TEXT", desc);
	        	st1.setValue("AMT_DOCCUR", drugsReturnVO.getTotlLineItemRetVatAmt());//send vat amt290
	        	st1.setValue("GL_ACCOUNT", "00"+VATGlAccount);//
	        	st1.setValue("DISCOUNT", 0);//send discount and discGLAccout as zeroes
	        	st1.setValue("DISGL_ACCOUNT",0);
	        	
	        	
	        	Double roundOff	=	drugsReturnVO.getItemTotalAmount()	-	(totalLineItemDiscAmt+drugsReturnVO.getNetAmount());
	        	roundOff		=	Math.round(roundOff * 100.0) / 100.0;
	        	
	        	String desc1	=	"RoundOff";
	        	System.out.println("----------ITEM_TEXT----------"+desc);
	        	System.out.println("----------ROUNDGlAccount----------:"+roundOffGlAccount);
	        	System.out.println("---------ROUNDOFF----------:"+roundOff);
	        	
	        	if(roundOff>0.0){//we have rounded to lower values and it is company profit
		        	st1.appendRow();
		        	st1.setValue("PROFIT_CTR", "ZDUMMY");
		        	st1.setValue("ITEM_TEXT", desc1);
		        	st1.setValue("AMT_DOCCUR", 0);
		        	st1.setValue("GL_ACCOUNT", "0");
		        	st1.setValue("DISCOUNT", roundOff);
		        	st1.setValue("DISGL_ACCOUNT","00"+roundOffGlAccount);
	        	}else if (roundOff<0.0){//we have rounded to higher values and it is company loss
	        		st1.appendRow();
		        	st1.setValue("PROFIT_CTR", "ZDUMMY");
		        	st1.setValue("ITEM_TEXT", desc1);
		        	st1.setValue("AMT_DOCCUR", -roundOff);
		        	st1.setValue("GL_ACCOUNT", "00"+roundOffGlAccount);
		        	st1.setValue("DISCOUNT", 0);
		        	st1.setValue("DISGL_ACCOUNT",0);
	        	}
	        }
	       
	        if(invOrPay.equalsIgnoreCase("DZ")){
	        	for(int i=0;i<list.size();i++){
	        		drugsReturnVO	=	(DrugsReturnVO)list.get(i);
	        		if(drugsReturnVO.getPatientId().startsWith("EXT")){
		    			patId	=	drugsReturnVO.getPatientId().substring(3);
		    		}else{
		    			patId	=	"00"+drugsReturnVO.getPatientId().substring(2);
		    		}
	        		if(drugsReturnVO.getEpisodeId()!=null && !drugsReturnVO.getEpisodeId().equals("") ){
	        			episodeId	=	drugsReturnVO.getEpisodeId();
	        		}
		    		genBy		=	drugsReturnVO.getGeneratedBy();
		    		if(i==0){
		        		System.out.println("****************DZ ******************----i-----"+i+"-----"+invOrPay);
		        		double totAmtIncludeVatAmt	=0.0;
		        		if(drugsReturnVO.getItemTotalAmount()!=null && !drugsReturnVO.getItemTotalAmount().equals("")){
		        			totAmtIncludeVatAmt	=	drugsReturnVO.getItemTotalAmount()-totalLineItemDiscAmt;
		        		}
		        		if(drugsReturnVO.getNetAmount()!=null){
		        			totAmtIncludeVatAmt	=	drugsReturnVO.getNetAmount();
		        		}
		        		System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+drugsReturnVO.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+drugsReturnVO.getGeneratedDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+drugsReturnVO.getGeneratedDate());
			        	System.out.println("-----------AMT_DOCCUR--------------"+totAmtIncludeVatAmt);
			        	System.out.println("-----------DISCOUNT--------------"+0);
			        	System.out.println("-----------UNIQUE_ID--------------"+refNo);
			        	
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",drugsReturnVO.getCompanyCode());
		    			st.setValue("DOC_DATE",drugsReturnVO.getGeneratedDate());
		    			st.setValue("PSTNG_DATE",drugsReturnVO.getGeneratedDate());
		    			st.setValue("AMT_DOCCUR",totAmtIncludeVatAmt);
		    			st.setValue("DISCOUNT",0);
		    			st.setValue("UNIQUE_ID", refNo);
	    				
	    				st1.appendRow();
		        		String desc	=	"Pharmacy Return";
		        		System.out.println("*************DZ*********************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------ITEM_TEXT--------------"+desc);
			        	System.out.println("-----------AMT_DOCCUR--------------"+totAmtIncludeVatAmt);
			        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
			        	System.out.println("-----------DISCOUNT--------------"+0);
			        	System.out.println("-----------DISGL_ACCOUNT--------------"+0);
			        	
			        	st1.setValue("ITEM_TEXT", desc);
			        	st1.setValue("AMT_DOCCUR", totAmtIncludeVatAmt);
			        	st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	st1.setValue("DISCOUNT", 0);
			        	st1.setValue("DISGL_ACCOUNT",0);
    				}
	        	}
	        }
	        //Modified on 22/8/14
	        System.out.println("==============patId==================="+patId);
	        System.out.println("==============genBy==================="+genBy);
	        System.out.println("==============episodeId==================="+episodeId);
	        function.getImportParameterList().setValue("IS_REF_CUST",patId);
			function.getImportParameterList().setValue("IS_JAVA_USER",genBy);
			if(episodeId!=null && !episodeId.equals("")){
				function.getImportParameterList().setValue("IS_ENCTR_ID",episodeId);
			}else{
				function.getImportParameterList().setValue("IS_ENCTR_ID",patId);
			}
	      
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			function.getImportParameterList().setValue("IV_BRANCH",patId);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(episodeId);
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(refNo);
				sapObj.setGeneratedDate(resultdate);
				util.save(sapObj);
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   saveDrugsStockReturnWithVat-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return concatBillNoClearNo;
	}

	
	public String savePharmacyInvoiceReturnRFC(UserProfilesTbl user,String patientId,double amount,double discAmt,Date date,String invOrPay,int glAcc,int discGLAccount){
		boolean flag=false;
		String billNo=null; 
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PHRCY_INVOICE_RETURN1");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PHRCY_INVOICE_RETURN1 not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
			JCoStructure st= userChangeInput.getStructure("IS_PAT");
			st.setValue("KUNNR",patientId);
			//st.setValue("KUNNR","35");
			st.setValue("BUKRS",user.getMasterServiceEntityTbl().getServiceEntityCode());
			st.setValue("AMT_DOCCUR",amount);
//			st.setValue("AMT_BASE",tamamount);
			st.setValue("DISCOUNT",discAmt);
			st.setValue("DISGL_ACCOUNT","00"+discGLAccount);
			st.setValue("DOC_DATE",date);
			st.setValue("PSTNG_DATE",date);
			st.setValue("GL_ACCOUNT","00"+glAcc);// add 00 for GLAccount
			function.getImportParameterList().setValue("IS_PAT", st);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			if(billNo!=null){
				System.out.println("-----billNo---"+billNo);
			}
			System.out.println("------End   savePharmacyInvoiceandPaymentRFC-----");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return billNo;
	}
	
	public String savePharmacyInvoiceClearRFC(UserProfilesTbl user,String clearanceNo,String paymentNo){
		boolean flag=false;
		String Message=null; 
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_RESETCLEAR_ITEMS1");
			if(function == null)
				throw new RuntimeException("ZNR_FM_RESETCLEAR_ITEMS1 not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
			JCoStructure st= userChangeInput.getStructure("IS_FBRA");
			JCoParameterList userChangeInput1=function.getImportParameterList();
			JCoStructure st1= userChangeInput1.getStructure("IS_FB08");
//			st.setValue("KUNNR",patientId);
	        st.setValue("BUKRS",user.getMasterServiceEntityTbl().getServiceEntityCode());
			//st.setValue("KUNNR","35");
			st.setValue("AUGBL",clearanceNo);// Document Number of the Clearing Document "is_fbra" we can pass ie_clr_no
			st.setValue("GJAHR",2013);// generated year of date of invoice generation
			
			st1.setValue("BUKRS",user.getMasterServiceEntityTbl().getServiceEntityCode());
			st1.setValue("BELNR","00"+paymentNo);//payment no i.e pass DZ number
//			st.setValue("BELNR","00"+discGLAccount);//payment no i.e pass DZ number
			st1.setValue("GJAHR",2013);//fiscal year
			st1.setValue("STGRD",01);// static code for the "Reason for Reversal"
//			st.setValue("GL_ACCOUNT","00"+glAcc);// add 00 for GLAccount
			function.getImportParameterList().setValue("IS_FBRA",st);
			function.getImportParameterList().setValue("IS_FB08",st1);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					Message	=	"Failure";
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					Message	=	"Success";
				}
			}
			System.out.println("------End   savePharmacyInvoiceClearRFC-----");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return Message;
	}

	public  String checkAttendanceOfDoctors(Long doctorId) throws JCoException  {

		String msg	=	"";
		Date d 		= 	new Date();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_STAFF_ATTENDENCE");
        if(function == null)
        	throw new RuntimeException("ZNR_FM_STAFF_ATTENDENCE not found in SAP.");
        function.getImportParameterList().setValue("IV_ID",90000005 );
        function.getImportParameterList().setValue("IV_DATE", d);
        try {
        	function.execute(destination);
        }catch(AbapException e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
    	msg		=	function.getExportParameterList().getString("OUTPUT");
    	System.out.println("--------------------"+msg);
        return msg;
	}
	
	//public String saveOutPatientPaymentInvoiceRFC(ArrayList paymentList,String invOrPay,int glAccount,int glDisAccount){
		public String savePaymentInvoiceRFC(ArrayList paymentList,String invOrPay,String glAccount,String glDisAccount){	
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------savePaymentInvoiceRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        PaymentInvoiceVO	bean 	=null;
	        for(int i=0;i<paymentList.size();i++){
	        	bean	=	(PaymentInvoiceVO)paymentList.get(i);
	        	System.out.println("???>>>>>>>>>>>>"+bean.getPatientCategoryCode());
	        	if(i==0){
	        		String patId	=	"";
	        		if(bean.getPatientCategoryCode() == 1009){
	        			 patId	=	bean.getPatientId().substring(3);
	        		}else{
	        			 patId	=	"00"+bean.getPatientId().substring(2);
	        		}
	        		//String patId	=	"00"+bean.getPatientId().substring(2);
	        		System.out.println("**********************************----i-----"+i);
		        	System.out.println("-----------KUNNR--------------"+patId);
		        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
		        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
		        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
		        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getUnAuthAmount()+"paying amount"+bean.getPayingAmount());
		        	System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        	System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
	        		System.out.println("-------------------------------------------");
	        		st.setValue("KUNNR",patId);
	    			st.setValue("BUKRS",bean.getCompanyCode());
	    			st.setValue("DOC_DATE",bean.getGenerateDate());
	    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
	    			if(invOrPay.equalsIgnoreCase("DR")){
	    				System.out.println("...........DR");
	    				System.out.println("_________AMT_DOCCUR____DR__________"+bean.getUnAuthAmount());
	    				st.setValue("AMT_DOCCUR",bean.getUnAuthAmount());
	    				System.out.println("_________DISCOUNT____DR__________"+bean.getDisAmount());
	    				st.setValue("DISCOUNT",bean.getDisAmount());
	    				
	    				//st.setValue("PRCTR",bean.getProfitCenter());
	    			}
	    			if(invOrPay.equalsIgnoreCase("DZ")){
	    				System.out.println("_________AMT_DOCCUR__DZ__________"+bean.getPayingAmount());
	    				st.setValue("AMT_DOCCUR",bean.getPayingAmount());
	    				Double	dis	=	0.0;
	    				System.out.println("_________DISCOUNT__DZ__________"+dis);
	    				st.setValue("DISCOUNT",dis);
	    			}
	    			st.setValue("DISGL_ACCOUNT","00"+glDisAccount);
	    			
	        	}
	        	if(invOrPay.equalsIgnoreCase("DR")){
	        		st1.appendRow();
	        		System.out.println("**********************************----i-----"+i);
	        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
		        	System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
		        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
		        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
		        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
		        	st1.setValue("AMT_DOCCUR", bean.getItemAmount());
		        	st1.setValue("GL_ACCOUNT","00"+glAccount);
	        	}	
	        	
	        	if(invOrPay.equalsIgnoreCase("DR")){
	        		st1.appendRow();
	        		System.out.println("**************DR********************----i-----"+i);
	        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
		        	System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
		        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
		        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
		        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
		        	st1.setValue("AMT_DOCCUR", bean.getItemAmount());
		        	st1.setValue("GL_ACCOUNT","00"+glAccount);
	        	}
	        	if(invOrPay.equalsIgnoreCase("DZ") && i == 0){
	        		st1.appendRow();
	        		String desc	=	"OP_REVENUE";
	        		System.out.println("*************DZ*********************----i-----"+i);
		        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getPayingAmount());
		        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        	System.out.println("-----------ITEM_TEXT--------------"+desc);
		        	//st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());//it's take default value from sap
		        	st1.setValue("AMT_DOCCUR", bean.getPayingAmount());
		        	st1.setValue("GL_ACCOUNT","00"+glAccount);
		        	st1.setValue("ITEM_TEXT", desc);
	        	}
	        	
	        }
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				e.printStackTrace();
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}
			
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if((billNo!=null && !billNo.equalsIgnoreCase("$") && !billNo.equalsIgnoreCase("")) || (clearanceNo!=null && !clearanceNo.equalsIgnoreCase(""))){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");
		}catch(Exception e){
			e.printStackTrace();
		}
		return concatBillNoClearNo;
//		return billNo;
	}
	public String savePaymentInvoiceRFC(ArrayList list,String invOrPay,String glAccount,String glDisAccount){
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------savePaymentInvoiceRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        PaymentInvoiceVO	bean 	=null;
	        for(int i=0;i<list.size();i++){
	        	bean	=	(PaymentInvoiceVO)list.get(i);
	        	System.out.println("???>>>>>>>>>>>>"+bean.getPatientCategoryCode());
	        	if(i==0){
	        		String patId	=	"";
	        		if(bean.getPatientCategoryCode() == 1009){
	        			 patId	=	bean.getPatientId().substring(3);
	        		}else{
	        			 patId	=	"00"+bean.getPatientId().substring(2);
	        		}
	        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        	System.out.println("-----------KUNNR--------------"+patId);
		        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
		        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
		        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
		        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getUnAuthAmount());
		        	System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        	System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
	        		System.out.println("-------------------------------------------");
	        		st.setValue("KUNNR",patId);
	    			st.setValue("BUKRS",bean.getCompanyCode());
	    			st.setValue("DOC_DATE",bean.getGenerateDate());
	    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
	    			if(invOrPay.equalsIgnoreCase("DR")){
	    				System.out.println("...........DR");
	    				System.out.println("_________AMT_DOCCUR____DR__________"+bean.getUnAuthAmount());
	    				st.setValue("AMT_DOCCUR",bean.getUnAuthAmount());
	    				System.out.println("_________DISCOUNT____DR__________"+bean.getDisAmount());
	    				st.setValue("DISCOUNT",bean.getDisAmount());
	    				
	    				//st.setValue("PRCTR",bean.getProfitCenter());
	    			}
	    			if(invOrPay.equalsIgnoreCase("DZ")){
	    				System.out.println("_________AMT_DOCCUR__DZ__________"+bean.getPayingAmount());
	    				st.setValue("AMT_DOCCUR",bean.getPayingAmount());
	    				Double	dis	=	0.0;
	    				System.out.println("_________DISCOUNT__DZ__________"+dis);
	    				st.setValue("DISCOUNT",dis);
	    			}
	    			st.setValue("DISGL_ACCOUNT","00"+glDisAccount);
	    			
	        	}
	        	if(invOrPay.equalsIgnoreCase("DR")){
	        		st1.appendRow();
	        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
	        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
		        	System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
		        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
		        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
		        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
		        	st1.setValue("AMT_DOCCUR", bean.getItemAmount());
		        	st1.setValue("GL_ACCOUNT","00"+glAccount);
	        	}	
	        	if(invOrPay.equalsIgnoreCase("DZ") && i == 0){
	        		st1.appendRow();
	        		String desc	=	"OP_REVENUE";
	        		System.out.println("*************DZ*********************----i-----"+i+"-----"+invOrPay);
		        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getPayingAmount());
		        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        	System.out.println("-----------ITEM_TEXT--------------"+desc);
		        	//st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());//it's take default value from sap
		        	st1.setValue("AMT_DOCCUR", bean.getPayingAmount());
		        	st1.setValue("GL_ACCOUNT","00"+glAccount);
		        	st1.setValue("ITEM_TEXT", desc);
	        	}
	        	
	        }
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}
			
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return concatBillNoClearNo;
	}

	
	public String saveInPatientAdvancePaymentBillRFC(ArrayList list,String invOrPay,int glAccount,int glDisAccount){
		SapLogsTbl sapObj			=	null;
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------saveInPatientAdvancePaymentBillRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_ADVPMT_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_ADVPMT_INVOICE_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        String patId="";
	        PaymentInvoiceVO	bean 	=null;
	        for(int i=0;i<list.size();i++){
				bean	=	(PaymentInvoiceVO)list.get(i);
				//String patId	=	"";
				System.out.println("patient category code.."+bean.getPatientCategoryCode());
				if(bean.getPatientCategoryCode() == 1009){
					 patId	=	bean.getPatientId().substring(3);
				}else{
					 patId	=	"00"+bean.getPatientId().substring(2);
				}
	        	if(i==0){
	        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        	System.out.println("-----------KUNNR--------------"+patId);
		        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
		        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
		        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
		        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getPayingAmount());
		        	System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        	System.out.println("-----------UNIQUE_ID--------------"+bean.getUniqueId());
		        	
	        		System.out.println("-------------------------------------------");
	        		if(bean.getPaymentType()!=null){
	        			st.setValue("KUNNR",bean.getCorporateId());
	        			System.out.println("-----------KUNNR--------------"+bean.getCorporateId());
	        		}else{
	        			st.setValue("KUNNR",patId);
	        		}
	    			st.setValue("BUKRS",bean.getCompanyCode());
	    			st.setValue("DOC_DATE",bean.getGenerateDate());
	    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
	    			st.setValue("AMT_DOCCUR",bean.getPayingAmount());
	    			st.setValue("UNIQUE_ID",bean.getUniqueId());
	    			//st.setValue("GL_ACCOUNT",bean.getGlAccount());
	    			//st.setValue("DISCOUNT",bean.getDisAmount());
	    			//st.setValue("DISGL_ACCOUNT","00"+glDisAccount); 			
	        	}
        		st1.appendRow();
        		String desc	=	"OP_REVENUE";
        		System.out.println("*************DZ*********************----i-----"+i+"-----"+invOrPay);
	        	
	        	System.out.println("-----------ITEM_TEXT--------------"+desc);
	        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getAmountByPayMode());
	        	System.out.println("-----------GL_ACCOUNT--------------"+bean.getGlAccount());
	        	System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
	        	System.out.println("-----------DISGL_ACCOUNT--------------"+"00"+glDisAccount);
	        	//st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());//it's take default value from sap
	        	st1.setValue("ITEM_TEXT", desc);
	        	st1.setValue("AMT_DOCCUR", bean.getAmountByPayMode());
	        	st1.setValue("GL_ACCOUNT", "00"+bean.getGlAccount());
	        	//st1.setValue("DISCOUNT", bean.getDisByService());
	        	//st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
	        }
	        	
	        function.getImportParameterList().setValue("IS_PAT", st);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			function.getImportParameterList().setValue("IS_REF_CUST",patId);
			function.getImportParameterList().setValue("IS_JAVA_USER",bean.getUserName());
			function.getImportParameterList().setValue("IS_ENCTR_ID",bean.getEpisodeId());
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(bean.getEpisodeId());
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(bean.getUniqueId());
				sapObj.setGeneratedDate(bean.getGenerateDate());
				util.save(sapObj);
			}
			
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			if(billNo!=null){
				System.out.println("-----billNo---"+billNo);
				concatBillNoClearNo	=	billNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return concatBillNoClearNo;
//		return billNo;
	}
	
	public String getClearanceNumber(String patientId,String doc,Date date,String code,String invoiceNo,String paymentNo){
		boolean flag=false;
		String billNo=null;
		String ClearNo	=	"";
		System.out.println("------getClearanceNumber-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PAY_CLR");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PAY_CLR not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        //JCoParameterList userChangeInput1=function.getImportParameterList();
	        //JCoStructure st1 = userChangeInput1.getStructure("OBJ_KEY");
	        		//String patId	=	"00"+patientId.substring(2);
		        	System.out.println("-----------PAT_ID--------------"+patientId);
		        	System.out.println("-----------BUKRS--------------"+code);
		        	System.out.println("-----------DOCDAT--------------"+date);
		        	System.out.println("-----------POSDAT--------------"+date);
		        	System.out.println("-----------DOC_TYP--------------"+doc);
		        	System.out.println("-----------INV_NO--------------"+invoiceNo);
		        	System.out.println("-----------PAY_NO--------------"+paymentNo);
	        		System.out.println("-------------------------------------------");
	        		st.setValue("PAT_ID",patientId);
	    			st.setValue("BUKRS",code);
	    			st.setValue("DOCDAT",date);
	    			st.setValue("POSDAT",date);
	    			st.setValue("DOC_TYP",doc);
	    			st.setValue("INV_NO",invoiceNo);
	    			st.setValue("PAY_NO",paymentNo);
	    			//st1.setValue("PAY_NO", paymentNo);
	    				function.getImportParameterList().setValue("IS_PAT", st);
	    				function.getImportParameterList().setValue("OBJ_KEY", paymentNo);
	    				//function.getImportParameterList().setValue("OBJ_KEY", st1);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
				}
			}
			
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(clearanceNo!=null){
				System.out.println("---clearanceNo----"+clearanceNo);
				ClearNo	=clearanceNo;
			}			
			System.out.println("---ClearNo-----"+ClearNo);
			System.out.println("------End   getOutPatientClearanceNumber-----");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return ClearNo;
	}
	
	public String saveInPatientPaymentInvoiceRFC(ArrayList paymentList,String invOrPay,int glAccount,int glDisAccount){
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------saveInPatientPaymentInvoiceRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        PaymentInvoiceVO	bean 	=null;
	        for(int i=0;i<paymentList.size();i++){
	        	bean	=	(PaymentInvoiceVO)paymentList.get(i);
	        	System.out.println("???>>>>>>>>>>>>"+bean.getPatientCategoryCode());
	        	if(i==0){
	        		String patId	=	"";
	        		if(bean.getPatientCategoryCode() == 1009){
	        			 patId	=	bean.getPatientId().substring(3);
	        		}else{
	        			 patId	=	"00"+bean.getPatientId().substring(2);
	        		}
	        		//String patId	=	"00"+bean.getPatientId().substring(2);
	        		System.out.println("**********************************----i-----"+i);
		        	System.out.println("-----------KUNNR--------------"+patId);
		        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
		        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
		        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
		        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getTotalBillAmt());
		        	System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        	System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
	        		System.out.println("-------------------------------------------");
	        		st.setValue("KUNNR",patId);
	    			st.setValue("BUKRS",bean.getCompanyCode());
	    			st.setValue("DOC_DATE",bean.getGenerateDate());
	    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
	    			st.setValue("AMT_DOCCUR", bean.getTotalBillAmt());
	    			if(invOrPay.equalsIgnoreCase("DR")){
	    				System.out.println("_________DISCOUNT____DR__________"+bean.getDisAmount());
	    				st.setValue("DISCOUNT",bean.getDisAmount());
	    			}
	    			if(invOrPay.equalsIgnoreCase("DZ")){
	    				Double	dis	=	0.0;
	    				System.out.println("_________DISCOUNT__DZ__________"+dis);
	    				st.setValue("DISCOUNT",dis);
	    			}
	    			st.setValue("DISGL_ACCOUNT","00"+glDisAccount);
	    			
	        	}
	        	if(invOrPay.equalsIgnoreCase("DR")){
	        		st1.appendRow();
	        		System.out.println("**************DR********************----i-----"+i);
	        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
		        	System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
		        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
		        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
		        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
		        	st1.setValue("AMT_DOCCUR", bean.getItemAmount());
		        	st1.setValue("GL_ACCOUNT","00"+glAccount);
	        	}
	        	if(invOrPay.equalsIgnoreCase("DZ") && i == 0){
	        		st1.appendRow();
	        		String desc	=	"OP_REVENUE";
	        		System.out.println("*************DZ*********************----i-----"+i);
		        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getPayingAmount());
		        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        	System.out.println("-----------ITEM_TEXT--------------"+desc);
		        	//st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());//it's take default value from sap
		        	st1.setValue("AMT_DOCCUR", bean.getPayingAmount());
		        	st1.setValue("GL_ACCOUNT","00"+glAccount);
		        	st1.setValue("ITEM_TEXT", desc);
	        	}
	        	
	        }
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}
			
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return concatBillNoClearNo;
//		return billNo;
	}
	
	public static void main(String[] args){
		try{
	//	JCOUtility	bean	=	new JCOUtility();
	//		bean.checkAttendanceOfDoctors("90000005");
		//boolean ht = jco.getMaterialMaster();
		//	System.out.println("-------------"+ht.size());
			//step4WorkWithTable();
			//step4WorkWithTable();
			//getDietMaterials();
			//getDietMaterialName();
			//getMaterialMaster();
		
		}catch(Exception e){
			
		}
	}
	
	public String savePaymentByServiceWiseDiscountInvoiceRFC(ArrayList list,String invOrPay,String glAccount,String glDisAccount){
		SapLogsTbl sapObj			=	null;
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------savePaymentInvoiceRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        PaymentInvoiceVO	bean 	=null;
	        String patId	=	"";
    		if(invOrPay.equalsIgnoreCase("DR")){
    			 for(int i=0;i<list.size();i++){
     		        bean	=	(PaymentInvoiceVO)list.get(i);
     		       System.out.println("patient category code.."+bean.getPatientCategoryCode());
		    		if(bean.getPatientCategoryCode() == 1009){
		    			 patId	=	bean.getPatientId().substring(3);
		    		}else{
		    			 patId	=	"00"+bean.getPatientId().substring(2);
		    		}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        		System.out.println("-----------KUNNR--------------"+patId);
		        		System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
		        		System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
		        		System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
		        		System.out.println("-----------AMT_DOCCUR--------------total amount un Auth Amount.."+bean.getUnAuthAmount());
		        		System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        		System.out.println("-----------UNIQUE_ID--------------"+bean.getUniqueId());
		        		System.out.println("-------------------------------------------");
		        		if(bean.getPaymentType()!=null){
		        			st.setValue("KUNNR",bean.getCorporateId());
		        			System.out.println("-----------KUNNR--------------"+bean.getCorporateId());
		        		}else{
		        			st.setValue("KUNNR",patId);
		        		}
		        		//st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",bean.getUnAuthAmount());
		    			st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("UNIQUE_ID",bean.getUniqueId());
		    			
		    			//st.setValue("PRCTR",bean.getProfitCenter());
		    		}
		        		st1.appendRow();
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
		        		System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
		        		System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
		        		System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        		System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
		        		System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
			        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
			        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
			        	st1.setValue("AMT_DOCCUR", bean.getItemAmount());
			        	//st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	System.out.println("-----------ServiceTaxGlAccount--------------"+ bean.getLuxuryTaxGlAccount());
			        	if(bean.getLuxuryTaxGlAccount()!=null){
			        		System.out.println("ServiceTaxGlAccount");
			        		st1.setValue("GL_ACCOUNT", "00"+bean.getLuxuryTaxGlAccount());
			        	}else{
			        		st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	}
			        	st1.setValue("DISCOUNT", bean.getDisByService());
			        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
			        	//Added for new RFC 21/08/2014
			        	st1.setValue("MATERIAL", bean.getMaterialId());
			        	System.out.println("-----------materialId--------------"+ bean.getMaterialId());
    		    }
    			
    		}if(invOrPay.equalsIgnoreCase("DZ")){
    			for(int i=0;i<list.size();i++){
					bean	=	(PaymentInvoiceVO)list.get(i);
					//String patId	=	"";
					System.out.println("patient category code.."+bean.getPatientCategoryCode());
					if(bean.getPatientCategoryCode() == 1009){
						 patId	=	bean.getPatientId().substring(3);
					}else{
						 patId	=	"00"+bean.getPatientId().substring(2);
					}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        		System.out.println("-----------KUNNR--------------"+patId);
		        		System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
		        		System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
		        		System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
		        		System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getPayingAmount());
		        		System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        		System.out.println("-----------UNIQUE_ID--------------"+bean.getUniqueId());
			        	
		        		System.out.println("-------------------------------------------");
		        		if(bean.getPaymentType()!=null){
		        			st.setValue("KUNNR",bean.getCorporateId());
		        			System.out.println("-----------KUNNR--------------"+bean.getCorporateId());
		        		}else{
		        			st.setValue("KUNNR",patId);
		        		}
		        		//st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",bean.getPayingAmount());
		    			st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("UNIQUE_ID",bean.getUniqueId());
		    			//st.setValue("DISGL_ACCOUNT","00"+glDisAccount); 			
		        	}
		        		st1.appendRow();
		        		String desc	=	"OP_REVENUE";
		        		System.out.println("*************DZ*********************----i-----"+i+"-----"+invOrPay);
			        	
		        		System.out.println("-----------ITEM_TEXT--------------"+desc);
		        		System.out.println("-----------AMT_DOCCUR--------------"+bean.getAmountByPayMode());
		        		System.out.println("-----------GL_ACCOUNT--------------"+bean.getGlAccount());
		        		System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
		        		System.out.println("-----------DISGL_ACCOUNT--------------"+"00"+glDisAccount);
			        	//st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());//it's take default value from sap
			        	st1.setValue("ITEM_TEXT", desc);
			        	st1.setValue("AMT_DOCCUR", bean.getAmountByPayMode());
			        	st1.setValue("GL_ACCOUNT", "00"+bean.getGlAccount());
			        	st1.setValue("DISCOUNT", bean.getDisByService());
			        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
		        }
    		}
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			if(bean.getPaymentType()!=null){
				System.out.println(".........IV_BRANCH..........."+patId);
				function.getImportParameterList().setValue("IV_BRANCH",patId);
    		}
			System.out.println("-----------IS_REF_CUST--------------"+ patId);
			System.out.println("-----------IS_JAVA_USER--------------"+ bean.getUserName());
			System.out.println("-----------IS_ENCTR_ID--------------"+ bean.getEpisodeId());
				function.getImportParameterList().setValue("IS_REF_CUST",patId);
				function.getImportParameterList().setValue("IS_JAVA_USER",bean.getUserName());
				function.getImportParameterList().setValue("IS_ENCTR_ID",bean.getEpisodeId());
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(bean.getEpisodeId());
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(bean.getUniqueId());
				sapObj.setGeneratedDate(bean.getGenerateDate());
				util.save(sapObj);
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return concatBillNoClearNo;
	}
	
	public String saveCorporatePaymentInvoiceRFC(ArrayList list,String invOrPay,String glAccount,String glDisAccount){
		SapLogsTbl sapObj			=	null;
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------savePaymentInvoiceRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_CORPPMNT_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        PaymentInvoiceVO	bean 	=null;
	        String patId	=	"";
	        if(invOrPay.equalsIgnoreCase("DZ")){
    			for(int i=0;i<list.size();i++){
					bean	=	(PaymentInvoiceVO)list.get(i);
					//String patId	=	"";
					System.out.println("patient category code.."+bean.getPatientCategoryCode());
					if(bean.getPatientCategoryCode() == 1009){
						 patId	=	bean.getPatientId().substring(3);
					}else{
						 patId	=	"00"+bean.getPatientId().substring(2);
					}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        		System.out.println("-----------KUNNR--------------"+patId);
		        		System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
		        		System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
		        		System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
		        		System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getPayingAmount());
		        		System.out.println("-----------unauth amount--------------total amount.."+bean.getUnAuthAmount());
		        		System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        		System.out.println("-----------UNIQUE_ID--------------"+bean.getUniqueId());
			        	
		        		System.out.println("-------------------------------------------");
		        		if(bean.getPaymentType()!=null){
		        			st.setValue("KUNNR",bean.getCorporateId());
		        			System.out.println("-----------KUNNR--------------"+bean.getCorporateId());
		        		}else{
		        			st.setValue("KUNNR",patId);
		        		}
		        		//st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",bean.getUnAuthAmount());
		    			st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("UNIQUE_ID",bean.getUniqueId());
		    			st.setValue("PROFIT_CTR",bean.getProfitCenter());
		    			st.setValue("REF_DOC_NO",bean.getRefferenceNo()); 			
		        	}
		        		st1.appendRow();
		        		String desc	=	"OP_REVENUE";
		        		System.out.println("*************DZ*********************----i-----"+i+"-----"+invOrPay);
			        	
		        		System.out.println("-----------ITEM_TEXT--------------"+desc);
		        		System.out.println("-----------AMT_DOCCUR--------------"+bean.getPayingAmount());
		        		System.out.println("-----------GL_ACCOUNT--------------"+bean.getGlAccount());
		        		System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
		        		System.out.println("-----------DISGL_ACCOUNT--------------"+"00"+glDisAccount);
			        	//st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());//it's take default value from sap
			        	st1.setValue("ITEM_TEXT", desc);
			        	st1.setValue("AMT_DOCCUR", bean.getPayingAmount());
			        	st1.setValue("GL_ACCOUNT", "00"+bean.getGlAccount());
			        	st1.setValue("DISCOUNT", bean.getDisByService());
			        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
			        	st1.setValue("KOSTL", bean.getCostCenter());
			        	st1.setValue("PROFIT_CTR",bean.getProfitCenter());
		        }
    		}
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			if(bean.getPaymentType()!=null){
				System.out.println(".........IV_BRANCH..........."+patId);
				function.getImportParameterList().setValue("IV_BRANCH",patId);
    		}
			System.out.println("-----------IS_REF_CUST--------------"+ patId);
			System.out.println("-----------IS_JAVA_USER--------------"+ bean.getUserName());
			System.out.println("-----------IS_ENCTR_ID--------------"+ bean.getEpisodeId());
				function.getImportParameterList().setValue("IS_REF_CUST",patId);
				function.getImportParameterList().setValue("IS_JAVA_USER",bean.getUserName());
				function.getImportParameterList().setValue("IS_ENCTR_ID",bean.getEpisodeId());
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(bean.getEpisodeId());
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(bean.getUniqueId());
				sapObj.setGeneratedDate(bean.getGenerateDate());
				util.save(sapObj);
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return concatBillNoClearNo;
	}
	public String savePaymentByServiceWiseWithOutDiscount(ArrayList list,String invOrPay,String glAccount,String glDisAccount){
		SapLogsTbl sapObj			=	null;
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------savePaymentInvoiceRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        PaymentInvoiceVO	bean 	=null;
	        String patId	=	"";
    		if(invOrPay.equalsIgnoreCase("DR")){
    			 for(int i=0;i<list.size();i++){
     		        bean	=	(PaymentInvoiceVO)list.get(i);
		    		System.out.println("patient category code.."+bean.getPatientCategoryCode());
		    		if(bean.getPatientCategoryCode() == 1009){
		    			 patId	=	bean.getPatientId().substring(3);
		    		}else{
		    			 patId	=	"00"+bean.getPatientId().substring(2);
		    		}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getUnAuthAmount());
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
			        	System.out.println("-----------UNIQUE_ID--------------"+bean.getUniqueId());
		        		System.out.println("-------------------------------------------");
		        		if(bean.getPaymentType()!=null){
		        			st.setValue("KUNNR",bean.getCorporateId());
		        			System.out.println("-----------KUNNR--------------"+bean.getCorporateId());
		        		}else{
		        			st.setValue("KUNNR",patId);
		        		}
		        		//st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",bean.getUnAuthAmount());
		    			//st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("DISCOUNT",0.00);
		    			st.setValue("UNIQUE_ID",bean.getUniqueId());
		    			
		    			//st.setValue("PRCTR",bean.getProfitCenter());
		    		}
		        		st1.appendRow();
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
			        	System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
			        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
			        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
			        	System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
			        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
			        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
			        	st1.setValue("AMT_DOCCUR", bean.getItemAmount());
			        	//st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	System.out.println("-----------ServiceTaxGlAccount--------------"+ bean.getLuxuryTaxGlAccount());
			        	if(bean.getLuxuryTaxGlAccount()!=null){
			        		System.out.println("ServiceTaxGlAccount");
			        		st1.setValue("GL_ACCOUNT", "00"+bean.getLuxuryTaxGlAccount());
			        	}else{
			        		st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	}
			        	//st1.setValue("DISCOUNT", bean.getDisByService());
			        	st1.setValue("DISCOUNT", 0.00);
			        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
			        	//Added for new RFC 21/08/2014
			        	st1.setValue("MATERIAL", bean.getMaterialId());
			        	System.out.println("-----------materialId--------------"+ bean.getMaterialId());
    		    }
    			
    		}
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			if(bean.getPaymentType()!=null){
				System.out.println(".........IV_BRANCH..........."+patId);
				function.getImportParameterList().setValue("IV_BRANCH",patId);
    		}
			 System.out.println("-----------IS_REF_CUST--------------"+ patId);
				System.out.println("-----------IS_JAVA_USER--------------"+ bean.getUserName());
				System.out.println("-----------IS_ENCTR_ID--------------"+ bean.getEpisodeId());
				function.getImportParameterList().setValue("IS_REF_CUST",patId);
				function.getImportParameterList().setValue("IS_JAVA_USER",bean.getUserName());
				function.getImportParameterList().setValue("IS_ENCTR_ID",bean.getEpisodeId());
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(bean.getEpisodeId());
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(bean.getUniqueId());
				sapObj.setGeneratedDate(bean.getGenerateDate());
				util.save(sapObj);
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return concatBillNoClearNo;
	}

	public String savePaymentByServiceWiseOnlyDiscount(ArrayList list,String invOrPay,String glAccount,String glDisAccount){
		SapLogsTbl sapObj			=	null;
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------savePaymentInvoiceRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        PaymentInvoiceVO	bean 	=null;
	        String patId	=	"";
    		if(invOrPay.equalsIgnoreCase("DR")){
    			 for(int i=0;i<list.size();i++){
     		        bean	=	(PaymentInvoiceVO)list.get(i);
		    		System.out.println("patient category code.."+bean.getPatientCategoryCode());
		    		if(bean.getPatientCategoryCode() == 1009){
		    			 patId	=	bean.getPatientId().substring(3);
		    		}else{
		    			 patId	=	"00"+bean.getPatientId().substring(2);
		    		}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getUnAuthAmount());
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
			        	System.out.println("-----------UNIQUE_ID--------------"+bean.getUniqueId());
		        		System.out.println("-------------------------------------------");
		        		if(bean.getPaymentType()!=null){
		        			st.setValue("KUNNR",bean.getCorporateId());
		        			System.out.println("-----------KUNNR--------------"+bean.getCorporateId());
		        		}else{
		        			st.setValue("KUNNR",patId);
		        		}
		        		//st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			///st.setValue("AMT_DOCCUR",bean.getUnAuthAmount());
		    			st.setValue("AMT_DOCCUR",0.00);
		    			st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("UNIQUE_ID",bean.getUniqueId());
		    			
		    			//st.setValue("PRCTR",bean.getProfitCenter());
		    		}
		        		st1.appendRow();
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
			        	System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
			        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
			        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
			        	System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
			        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
			        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
			        	st1.setValue("AMT_DOCCUR", 0.00);
			        	//st1.setValue("AMT_DOCCUR", bean.getItemAmount());
			        	//st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	System.out.println("-----------ServiceTaxGlAccount--------------"+ bean.getLuxuryTaxGlAccount());
			        	if(bean.getLuxuryTaxGlAccount()!=null){
			        		System.out.println("ServiceTaxGlAccount");
			        		st1.setValue("GL_ACCOUNT", "00"+bean.getLuxuryTaxGlAccount());
			        	}else{
			        		st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	}
			        	st1.setValue("DISCOUNT", bean.getDisByService());
			        	//st1.setValue("DISCOUNT", 0.00);
			        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
			        	//Added for new RFC 21/08/2014
			        	st1.setValue("MATERIAL", bean.getMaterialId());
			        	System.out.println("-----------materialId--------------"+ bean.getMaterialId());
    		    }
    			
    		}
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			if(bean.getPaymentType()!=null){
				System.out.println(".........IV_BRANCH..........."+patId);
				function.getImportParameterList().setValue("IV_BRANCH",patId);
    		}
			 System.out.println("-----------IS_REF_CUST--------------"+ patId);
				System.out.println("-----------IS_JAVA_USER--------------"+ bean.getUserName());
				System.out.println("-----------IS_ENCTR_ID--------------"+ bean.getEpisodeId());
				function.getImportParameterList().setValue("IS_REF_CUST",patId);
				function.getImportParameterList().setValue("IS_JAVA_USER",bean.getUserName());
				function.getImportParameterList().setValue("IS_ENCTR_ID",bean.getEpisodeId());
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(bean.getEpisodeId());
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(bean.getUniqueId());
				sapObj.setGeneratedDate(bean.getGenerateDate());
				util.save(sapObj);
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return concatBillNoClearNo;
	}
	
	public String saveInpatientIncomingPaymentRFC(ArrayList list,String invOrPay,String glAccount,String glDisAccount){
		SapLogsTbl sapObj			=	null;
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------saveInpatientIncomingPaymentRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE_NOCLR");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE_NOCLR not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        PaymentInvoiceVO	bean 	=null;
	        String patId	=	"";
    		if(invOrPay.equalsIgnoreCase("DR")){
    			 for(int i=0;i<list.size();i++){
     		        bean	=	(PaymentInvoiceVO)list.get(i);
		    		System.out.println("patient category code.."+bean.getPatientCategoryCode());
		    		if(bean.getPatientCategoryCode() == 1009){
		    			 patId	=	bean.getPatientId().substring(3);
		    		}else{
		    			 patId	=	"00"+bean.getPatientId().substring(2);
		    		}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getUnAuthAmount());
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
			        	System.out.println("-----------UNIQUE_ID--------------"+bean.getUniqueId());
		        		System.out.println("-------------------------------------------");
		        		if(bean.getPaymentType()!=null){
		        			st.setValue("KUNNR",bean.getCorporateId());
		        			System.out.println("-----------KUNNR--------------"+bean.getCorporateId());
		        		}else{
		        			st.setValue("KUNNR",patId);
		        		}
		        		//st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",bean.getUnAuthAmount());
		    			st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("UNIQUE_ID",bean.getUniqueId());
		    			
		    			//st.setValue("PRCTR",bean.getProfitCenter());
		    		}
		        		st1.appendRow();
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
			        	System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
			        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
			        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
			        	System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
			        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
			        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
			        	st1.setValue("AMT_DOCCUR", bean.getItemAmount());
			        	//st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	System.out.println("-----------ServiceTaxGlAccount--------------"+ bean.getLuxuryTaxGlAccount());
			        	if(bean.getLuxuryTaxGlAccount()!=null){
			        		System.out.println("ServiceTaxGlAccount");
			        		st1.setValue("GL_ACCOUNT", "00"+bean.getLuxuryTaxGlAccount());
			        	}else{
			        		st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	}
			        	st1.setValue("DISCOUNT", bean.getDisByService());
			        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
    		    }
    		}if(invOrPay.equalsIgnoreCase("DZ")){
    			for(int i=0;i<list.size();i++){
					bean	=	(PaymentInvoiceVO)list.get(i);
					//String patId	=	"";
					System.out.println("patient category code.."+bean.getPatientCategoryCode());
					if(bean.getPatientCategoryCode() == 1009){
						 patId	=	bean.getPatientId().substring(3);
					}else{
						 patId	=	"00"+bean.getPatientId().substring(2);
					}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getPayingAmount());
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
			        	System.out.println("-----------UNIQUE_ID--------------"+bean.getUniqueId());
			        	
		        		System.out.println("-------------------------------------------");
		        		if(bean.getPaymentType()!=null){
		        			st.setValue("KUNNR",bean.getCorporateId());
		        			System.out.println("-----------KUNNR--------------"+bean.getCorporateId());
		        		}else{
		        			st.setValue("KUNNR",patId);
		        		}
		        		//st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",bean.getPayingAmount());
		    			st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("UNIQUE_ID",bean.getUniqueId());
		    			//st.setValue("DISGL_ACCOUNT","00"+glDisAccount); 			
		        	}
		        		st1.appendRow();
		        		String desc	=	"OP_REVENUE";
		        		System.out.println("*************DZ*********************----i-----"+i+"-----"+invOrPay);
			        	
			        	System.out.println("-----------ITEM_TEXT--------------"+desc);
			        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getAmountByPayMode());
			        	System.out.println("-----------GL_ACCOUNT--------------"+bean.getGlAccount());
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
			        	System.out.println("-----------DISGL_ACCOUNT--------------"+"00"+glDisAccount);
			        	//st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());//it's take default value from sap
			        	st1.setValue("ITEM_TEXT", desc);
			        	st1.setValue("AMT_DOCCUR", bean.getAmountByPayMode());
			        	st1.setValue("GL_ACCOUNT", "00"+bean.getGlAccount());
			        	st1.setValue("DISCOUNT", bean.getDisByService());
			        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
		        }
    		}
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			if(bean.getPaymentType()!=null){
				System.out.println(".........IV_BRANCH..........."+patId);
				function.getImportParameterList().setValue("IV_BRANCH",patId);
    		}
			function.getImportParameterList().setValue("IS_REF_CUST",patId);
			function.getImportParameterList().setValue("IS_JAVA_USER",bean.getUserName());
			function.getImportParameterList().setValue("IS_ENCTR_ID",bean.getEpisodeId());
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(bean.getEpisodeId());
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(bean.getUniqueId());
				sapObj.setGeneratedDate(bean.getGenerateDate());
				util.save(sapObj);
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return concatBillNoClearNo;
	}
	
	public String ipdPatientClearanceRfc(String patientId,String compyCode,Date date,String docType,String invoice){
		String clearanceNo ="";
		try{
			System.out.println("=-------------ipdPatientClearanceRfc------------=");
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_ADVPMT_REFUND_CLR_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_ADVPMT_REFUND_CLR_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        String  patId	=	"00"+patientId.substring(2);
    		st.setValue("PAT_ID",patId);
			st.setValue("BUKRS",compyCode);
			st.setValue("DOCDAT",date);
			st.setValue("POSDAT",date);
			st.setValue("DOC_TYP",docType);
	        function.getImportParameterList().setValue("IS_PAT", st);
			//function.getImportParameterList().setValue("IV_DOCTYPE",docType);
	        function.getImportParameterList().setValue("OBJ_KEY",invoice);
			try {
				function.execute(destination);
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}	
			clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");
			System.out.println("---------clearance no---------"+clearanceNo);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return clearanceNo;
	}
	
	//generate invoice cancelled number and bill cancelled number 
	public String OpenClearedAccount1(String CompanyCode,String ClearanceNo, String year,String payOrInvoice,String reason){
		SapLogsTbl	sapObj	=	 null;
		boolean flag = false;
		boolean status	=	false;
		String billNo	=	"";
		//reason = "03";
		System.out.println("------OpenClearedAccount-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_RESETCLEAR_ITEMS1");
			if(function == null)
				throw new RuntimeException("ZNR_FM_RESETCLEAR_ITEMS1 not found in SAP.");
			JCoStructure st	=	null;
			if(ClearanceNo!=null && !ClearanceNo.equals("")){
				JCoParameterList userChangeInput=function.getImportParameterList();
				st= userChangeInput.getStructure("IS_FBRA");
			}
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoStructure st1 = userChangeInput1.getStructure("IS_FB08");
        	System.out.println("-------------------------------------------"+ClearanceNo+">>>>>>>>"+payOrInvoice+"<<<<<<<<<<"+CompanyCode);
    		if(ClearanceNo!=null && !ClearanceNo.equals("")){
        		st.setValue("BUKRS",CompanyCode);
    			st.setValue("AUGBL",ClearanceNo);
    			st.setValue("GJAHR",year);
    		}
        	st1.setValue("BUKRS", CompanyCode);
        	st1.setValue("BELNR", payOrInvoice);
        	st1.setValue("GJAHR", year);
        	st1.setValue("STGRD",reason);//static
        	if(ClearanceNo!=null && !ClearanceNo.equals("")){
        		function.getImportParameterList().setValue("IS_FBRA", st);
        	}
	        function.getImportParameterList().setValue("IS_FB08", st1);
			//function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	 new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					status	=	true;
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					billNo	=	returnStructure.getString("MESSAGE_V1");
					System.out.println("-------------value-v1----------"+returnStructure.getString("MESSAGE_V1"));
					sapObj.setFlag("S");
				}
				//sapObj.setEpisodeId(episodeId);
				//sapObj.setUniqueId(refNo);
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				sapObj.setGeneratedDate(resultdate);
				util.save(sapObj);
			}
			System.out.println("---status-----"+status);
			System.out.println("------End   OpenClearedAccount-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return billNo;
	}
	
	public boolean OpenClearedAccount(String CompanyCode,String ClearanceNo, String year,String payOrInvoice,String reason){
		SapLogsTbl	sapObj	=	 null;
		boolean flag = false;
		boolean status	=	false;
		//reason = "03";
		System.out.println("------OpenClearedAccount-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_RESETCLEAR_ITEMS1");
			if(function == null)
				throw new RuntimeException("ZNR_FM_RESETCLEAR_ITEMS1 not found in SAP.");
			JCoStructure st	=	null;
			if(ClearanceNo!=null && !ClearanceNo.equals("")){
				JCoParameterList userChangeInput=function.getImportParameterList();
				st= userChangeInput.getStructure("IS_FBRA");
			}
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoStructure st1 = userChangeInput1.getStructure("IS_FB08");
        	System.out.println("-------------------------------------------"+ClearanceNo+">>>>>>>>"+payOrInvoice+"<<<<<<<<<<"+CompanyCode);
    		if(ClearanceNo!=null && !ClearanceNo.equals("")){
        		st.setValue("BUKRS",CompanyCode);
    			st.setValue("AUGBL",ClearanceNo);
    			st.setValue("GJAHR",year);
    		}
        	st1.setValue("BUKRS", CompanyCode);
        	st1.setValue("BELNR", payOrInvoice);
        	st1.setValue("GJAHR", year);
        	st1.setValue("STGRD",reason);//static
        	if(ClearanceNo!=null && !ClearanceNo.equals("")){
        		function.getImportParameterList().setValue("IS_FBRA", st);
        	}
	        function.getImportParameterList().setValue("IS_FB08", st1);
			//function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	 new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					status	=	true;
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					System.out.println("-------------value-v1----------"+returnStructure.getString("MESSAGE_V1"));
					sapObj.setFlag("S");
				}
				//sapObj.setEpisodeId(episodeId);
				//sapObj.setUniqueId(refNo);
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				long serverTime 					=	System.currentTimeMillis(); // Get current server time.
				java.util.Date resultdate 			=	new java.util.Date(serverTime);
				sapObj.setGeneratedDate(resultdate);
				util.save(sapObj);
			}
			System.out.println("---status-----"+status);
			System.out.println("------End   OpenClearedAccount-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return status;
	}
	public String saveRefundRFC(ArrayList list,String invOrPay,String glAccount,String glDisAccount,String invoiceNo,String refNo){
		SapLogsTbl sapObj	=	null;
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------saveRefundRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE_RET_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE_RET_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        
	        PaymentInvoiceVO	bean 	=null;
	        String patId	=	"";
    		if(invOrPay.equalsIgnoreCase("DG")){
    			 for(int i=0;i<list.size();i++){
     		        bean	=	(PaymentInvoiceVO)list.get(i);
		    		System.out.println("patient category code.."+bean.getPatientCategoryCode());
		    		if(bean.getPatientCategoryCode() == 1009){
		    			 patId	=	bean.getPatientId().substring(3);
		    		}else{
		    			 patId	=	"00"+bean.getPatientId().substring(2);
		    		}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getUnAuthAmount());
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        		System.out.println("-------------------------------------------");
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",bean.getUnAuthAmount());
		    			st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("UNIQUE_ID",refNo);
		    			
		    			//st.setValue("PRCTR",bean.getProfitCenter());
		    		}
	        		st1.appendRow();
	        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
	        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
		        	System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
		        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
		        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        	System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
		        	System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
		        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
		        	st1.setValue("MATERIAL", bean.getMaterialId());
		        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
		        	st1.setValue("AMT_DOCCUR", bean.getItemAmount());
		        	st1.setValue("GL_ACCOUNT", "00"+glAccount);
		        	st1.setValue("DISCOUNT", bean.getDisByService());
		        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
    		    }
    		}if(invOrPay.equalsIgnoreCase("DZ")){
    			for(int i=0;i<list.size();i++){
					bean	=	(PaymentInvoiceVO)list.get(i);
					System.out.println("patient category code.."+bean.getPatientCategoryCode());
					if(bean.getPatientCategoryCode() == 1009){
						 patId	=	bean.getPatientId().substring(3);
					}else{
						 patId	=	"00"+bean.getPatientId().substring(2);
					}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getPayingAmount());
			        	System.out.println("-----------DISCOUNT--------------0");
			        	
		        		System.out.println("-------------------------------------------");
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",bean.getPayingAmount());
		    			//st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("DISCOUNT","0");
		    			st.setValue("UNIQUE_ID",refNo);
		    			//st.setValue("DISGL_ACCOUNT","00"+glDisAccount); 			
		        	//}
		        		st1.appendRow();
		        		String desc	=	"OP_REVENUE";
		        		System.out.println("*************DZ*********************----i-----"+i+"-----"+invOrPay);
			        	
			        	System.out.println("-----------ITEM_TEXT--------------"+desc);
			        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getAmountByPayMode());
			        	System.out.println("-----------GL_ACCOUNT--------------"+bean.getGlAccount());
			        	System.out.println("-----------DISCOUNT--------------0");
			        	System.out.println("-----------DISGL_ACCOUNT--------------"+"00"+glDisAccount);
			        	//st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());//it's take default value from sap
			        	st1.setValue("ITEM_TEXT", desc);
			        	st1.setValue("AMT_DOCCUR", bean.getAmountByPayMode());
			        	st1.setValue("GL_ACCOUNT", "00"+bean.getGlAccount());
			        	//st1.setValue("DISCOUNT", bean.getDisByService());
			        	//st1.setValue("MATERIAL", bean.getMaterialId());
			        	st1.setValue("DISCOUNT", "0");
			        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
		        	}	
		        }
    		}
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
	        System.out.println("-----------IS_REF_CUST--------------"+ patId);
			System.out.println("-----------IS_JAVA_USER--------------"+ bean.getUserName());
			System.out.println("-----------IS_ENCTR_ID--------------"+ bean.getEpisodeId());
			function.getImportParameterList().setValue("IS_REF_CUST",patId);
			function.getImportParameterList().setValue("IS_JAVA_USER",bean.getUserName());
			function.getImportParameterList().setValue("IS_ENCTR_ID",bean.getEpisodeId());
	        System.out.println("-------------IV_DOCTYPE----------------"+invOrPay);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			if(invoiceNo!=null && !invoiceNo.equals("")){
				System.out.println("-------------IV_REFNO------------"+invoiceNo.substring(5));
				function.getImportParameterList().setValue("IV_REFNO",invoiceNo.substring(5));
			}	
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	 new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(bean.getEpisodeId());
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(refNo);
				sapObj.setGeneratedDate(bean.getGenerateDate());
				util.save(sapObj);
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return concatBillNoClearNo;
	}
	
	public String saveRefundRFCForDZ(ArrayList list,String invOrPay,String glAccount,String glDisAccount,String invoiceNo,String refNo){
		SapLogsTbl sapObj	=	null;
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------saveRefundRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE_RET_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE_RET_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        
	        PaymentInvoiceVO	bean 	=null;
	        String patId	=	"";
    		if(invOrPay.equalsIgnoreCase("DG")){
    			 for(int i=0;i<list.size();i++){
     		        bean	=	(PaymentInvoiceVO)list.get(i);
		    		System.out.println("patient category code.."+bean.getPatientCategoryCode());
		    		if(bean.getPatientCategoryCode() == 1009){
		    			 patId	=	bean.getPatientId().substring(3);
		    		}else{
		    			 patId	=	"00"+bean.getPatientId().substring(2);
		    		}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getUnAuthAmount());
			        	System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        		System.out.println("-------------------------------------------");
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",bean.getUnAuthAmount());
		    			st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("UNIQUE_ID",refNo);
		    			
		    			//st.setValue("PRCTR",bean.getProfitCenter());
		    		}
	        		st1.appendRow();
	        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
	        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
		        	System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
		        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
		        	System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        	System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
		        	System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
		        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
		        	st1.setValue("MATERIAL", bean.getMaterialId());
		        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
		        	st1.setValue("AMT_DOCCUR", bean.getItemAmount());
		        	st1.setValue("GL_ACCOUNT", "00"+glAccount);
		        	st1.setValue("DISCOUNT", bean.getDisByService());
		        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
    		    }
    		}if(invOrPay.equalsIgnoreCase("DZ")){
    			for(int i=0;i<list.size();i++){
					bean	=	(PaymentInvoiceVO)list.get(i);
					System.out.println("patient category code.."+bean.getPatientCategoryCode());
					if(bean.getPatientCategoryCode() == 1009){
						 patId	=	bean.getPatientId().substring(3);
					}else{
						 patId	=	"00"+bean.getPatientId().substring(2);
					}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
			        	System.out.println("-----------KUNNR--------------"+patId);
			        	System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
			        	System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
			        	System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getPayingAmount());
			        	System.out.println("-----------DISCOUNT--------------0");
			        	
		        		System.out.println("-------------------------------------------");
		        		st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",bean.getPayingAmount());
		    			//st.setValue("DISCOUNT",bean.getDisAmount());
		    			st.setValue("DISCOUNT","0");
		    			st.setValue("UNIQUE_ID",refNo);
		    			//st.setValue("DISGL_ACCOUNT","00"+glDisAccount); 			
		        	//}
		        	}	
	        		st1.appendRow();
	        		String desc	=	"OP_REVENUE";
	        		System.out.println("*************DZ*********************----i-----"+i+"-----"+invOrPay);
		        	
		        	System.out.println("-----------ITEM_TEXT--------------"+desc);
		        	System.out.println("-----------AMT_DOCCUR--------------"+bean.getAmountByPayMode());
		        	
		        	System.out.println("-----------GL_ACCOUNT--------------"+bean.getGlAccount());
		        	System.out.println("-----------DISCOUNT--------------0");
		        	System.out.println("-----------DISGL_ACCOUNT--------------"+"00"+glDisAccount);
		        	//st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());//it's take default value from sap
		        	st1.setValue("ITEM_TEXT", desc);
		        	st1.setValue("AMT_DOCCUR", bean.getAmountByPayMode());
		        	st1.setValue("GL_ACCOUNT", "00"+bean.getGlAccount());
		        	//st1.setValue("DISCOUNT", bean.getDisByService());
		        	//st1.setValue("MATERIAL", bean.getMaterialId());
		        	st1.setValue("DISCOUNT", "0");
		        	st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
		        }
    		}
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
	        System.out.println("-----------IS_REF_CUST--------------"+ patId);
			System.out.println("-----------IS_JAVA_USER--------------"+ bean.getUserName());
			System.out.println("-----------IS_ENCTR_ID--------------"+ bean.getEpisodeId());
			function.getImportParameterList().setValue("IS_REF_CUST",patId);
			function.getImportParameterList().setValue("IS_JAVA_USER",bean.getUserName());
			function.getImportParameterList().setValue("IS_ENCTR_ID",bean.getEpisodeId());
	        System.out.println("-------------IV_DOCTYPE----------------"+invOrPay);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			if(invoiceNo!=null && !invoiceNo.equals("")){
				System.out.println("-------------IV_REFNO------------"+invoiceNo.substring(5));
				function.getImportParameterList().setValue("IV_REFNO",invoiceNo.substring(5));
			}	
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	 new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(bean.getEpisodeId());
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(refNo);
				sapObj.setGeneratedDate(bean.getGenerateDate());
				util.save(sapObj);
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return concatBillNoClearNo;
	}
	public String saveInPatientRefundRFC(PaymentInvoiceVO bean,String invOrPay,String glAccount,int glDisAccount,String refNo){
		SapLogsTbl sapObj	=	null;
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------saveInPatientRefundRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_ADVPMT_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_ADVPMT_INVOICE_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        	String patId	=	"";
	        	patId	=	"00"+bean.getPatientId().substring(2);
		        System.out.println("-----------KUNNR--------------"+patId);
		        System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
		        System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
		        System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
		        System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getPayingAmount());
		        System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        System.out.println("-----------gl_account--------------"+glAccount);
		        
		        System.out.println("-------------------------------------------");
		        st.setValue("KUNNR",patId);
		        st.setValue("BUKRS",bean.getCompanyCode());
		        st.setValue("DOC_DATE",bean.getGenerateDate());
		        st.setValue("PSTNG_DATE",bean.getGenerateDate());
		        st.setValue("AMT_DOCCUR",bean.getPayingAmount());
		        st.setValue("GL_ACCOUNT","00"+glAccount);
		        st.setValue("UNIQUE_ID",refNo);
	        function.getImportParameterList().setValue("IS_PAT", st);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			function.getImportParameterList().setValue("IV_INDICATOR",'R');
			System.out.println("-----------IS_REF_CUST--------------"+ patId);
			System.out.println("-----------IS_JAVA_USER--------------"+ bean.getUserName());
			System.out.println("-----------IS_ENCTR_ID--------------"+ bean.getEpisodeId());
			function.getImportParameterList().setValue("IS_REF_CUST",patId);
			function.getImportParameterList().setValue("IS_JAVA_USER",bean.getUserName());
			function.getImportParameterList().setValue("IS_ENCTR_ID",bean.getEpisodeId());
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
					sapObj.setFlag("S");
				}
				sapObj.setEpisodeId(bean.getEpisodeId());
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				sapObj.setUniqueId(refNo);
				sapObj.setGeneratedDate(bean.getGenerateDate());
				util.save(sapObj);
			}
			
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			if(billNo!=null){
				System.out.println("-----billNo---"+billNo);
				concatBillNoClearNo	=	billNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return concatBillNoClearNo;
//		return billNo;
	}
	
	//giving disallowance,tds,discount in corporate payment
	public String savePaymentByServiceWiseDiscountInvoiceRFC1(ArrayList list,String invOrPay,String glAccount,String glDisAccount){
		SapLogsTbl sapObj			=	null;
		boolean flag=false;
		String billNo=null;
		String concatBillNoClearNo	=	null;
		System.out.println("------savePaymentInvoiceRFC-----");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PMNT_INVOICE_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PMNT_INVOICE_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        
	        JCoParameterList userChangeInput1=function.getImportParameterList();
	        JCoTable st1 = userChangeInput1.getTable("IT_PCTR");
	        PaymentInvoiceVO	bean 	=null;
	        String patId	=	"";
    		if(invOrPay.equalsIgnoreCase("DR")){
    			 for(int i=0;i<list.size();i++){
     		        bean	=	(PaymentInvoiceVO)list.get(i);
     		       System.out.println("patient category code.."+bean.getPatientCategoryCode());
		    		if(bean.getPatientCategoryCode() == 1009){
		    			 patId	=	bean.getPatientId().substring(3);
		    		}else{
		    			 patId	=	"00"+bean.getPatientId().substring(2);
		    		}
		        	if(i==0){
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        		System.out.println("-----------KUNNR--------------"+patId);
		        		System.out.println("-----------BUKRS--------------"+bean.getCompanyCode());
		        		System.out.println("-----------DOC_DATE--------------"+bean.getGenerateDate());
		        		System.out.println("-----------PSTNG_DATE--------------"+bean.getGenerateDate());
		        		System.out.println("-----------AMT_DOCCUR--------------total amount.."+bean.getUnAuthAmount());
		        		System.out.println("-----------DISCOUNT--------------"+bean.getDisAmount());
		        		System.out.println("-------------------------------------------");
		        		if(bean.getPaymentType()!=null){
		        			st.setValue("KUNNR",bean.getCorporateId());
		        			System.out.println("-----------KUNNR--------------1"+bean.getCorporateId());
		        		}else{
		        			st.setValue("KUNNR",patId);
		        		}
		        		double totalValue  = bean.getUnAuthAmount()+bean.getDisAmount();
		        		System.out.println("-----------totalValue--------------"+totalValue);
		        		//st.setValue("KUNNR",patId);
		    			st.setValue("BUKRS",bean.getCompanyCode());
		    			st.setValue("DOC_DATE",bean.getGenerateDate());
		    			st.setValue("PSTNG_DATE",bean.getGenerateDate());
		    			st.setValue("AMT_DOCCUR",totalValue);
		    			st.setValue("DISCOUNT",bean.getDisAmount());
		    			
		    			//st.setValue("PRCTR",bean.getProfitCenter());
		    		}
		        		st1.appendRow();
		        		System.out.println("**********************************----i-----"+i+"-----"+invOrPay);
		        		System.out.println("-----------PROFIT_CTR--------------"+bean.getProfitCenterByItem());
		        		System.out.println("-----------ITEM_TEXT--------------"+bean.getDeptDesc());
		        		System.out.println("-----------AMT_DOCCUR--------------"+bean.getItemAmount());
		        		System.out.println("-----------GL_ACCOUNT--------------"+glAccount);
		        		System.out.println("-----------DISCOUNT--------------"+bean.getDisByService());
		        		System.out.println("-----------DISGL_ACCOUNT--------------"+glDisAccount);
			        	st1.setValue("PROFIT_CTR", bean.getProfitCenterByItem());
			        	st1.setValue("ITEM_TEXT", bean.getDeptDesc());
			        	st1.setValue("AMT_DOCCUR", bean.getItemAmount());
			        	//st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	System.out.println("-----------ServiceTaxGlAccount--------------"+ bean.getLuxuryTaxGlAccount());
			        	if(i==0) {
			        		st1.setValue("GL_ACCOUNT", "00"+glAccount);
			        	}else {
			        		st1.setValue("GL_ACCOUNT", "0");
			        	}
			        	st1.setValue("DISCOUNT", bean.getDisByService());
			        	if(bean.getLuxuryTaxGlAccount()!=null){
			        		System.out.println("ServiceTaxGlAccount");
			        		st1.setValue("DISGL_ACCOUNT", "00"+bean.getLuxuryTaxGlAccount());
			        	}else{
			        		st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
			        	}
			        	//st1.setValue("DISGL_ACCOUNT","00"+glDisAccount);
    		    }
    		}
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("IT_PCTR", st1);
			function.getImportParameterList().setValue("IV_DOCTYPE",invOrPay);
			if(bean.getPaymentType()!=null){
				System.out.println(".........IV_BRANCH..........."+patId);
				function.getImportParameterList().setValue("IV_BRANCH",patId);
    		}			
			System.out.println("-----------IS_REF_CUST--------------"+ patId);
			System.out.println("-----------IS_JAVA_USER--------------"+ bean.getUserName());
			System.out.println("-----------IS_ENCTR_ID--------------"+ bean.getEpisodeId());
				function.getImportParameterList().setValue("IS_REF_CUST",patId);
				function.getImportParameterList().setValue("IS_JAVA_USER",bean.getUserName());
				function.getImportParameterList().setValue("IS_ENCTR_ID",bean.getEpisodeId());
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				sapObj	=	new SapLogsTbl();
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
					sapObj.setFlag("F");
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
					sapObj.setFlag("S");
				}
				//sapObj.setEpisodeId(episodeId);
				sapObj.setMessage(returnStructure.getString("MESSAGE"));
				//sapObj.setUniqueId(refNo);
				sapObj.setGeneratedDate(bean.getGenerateDate());
				util.save(sapObj);
			}
			billNo= function.getExportParameterList().getString("OBJ_KEY");//Invoice No
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(billNo!=null || clearanceNo!=null){
				System.out.println("-----billNo---"+billNo+"---clearanceNo----"+clearanceNo);
				concatBillNoClearNo	=	billNo +"&"+clearanceNo;
			}			
			System.out.println("---concatBillNoClearNo-----"+concatBillNoClearNo);
			System.out.println("------End   savePaymentInvoiceRFC-----");	
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
	    	return concatBillNoClearNo;
	}
	
	public String getClearanceNumberForCorporate(String patientId,String doc,Date date,String code,String invoiceNo,String invoiceNo1,String paymentNo){
		boolean flag=false;
		String billNo=null;
		String ClearNo	=	"";
		System.out.println("------getClearanceNumberForCorporate-----11");
		try{
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PAY_CLR_MUL_INV");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PAY_CLR_MUL_INV not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
	        //JCoParameterList userChangeInput1=function.getImportParameterList();
	        //JCoStructure st1 = userChangeInput1.getStructure("OBJ_KEY");
	        		//String patId	=	"00"+patientId.substring(2);
		        	System.out.println("-----------PAT_ID--------------"+patientId);
		        	System.out.println("-----------BUKRS--------------"+code);
		        	System.out.println("-----------DOCDAT--------------"+date);
		        	System.out.println("-----------POSDAT--------------"+date);
		        	System.out.println("-----------DOC_TYP--------------"+doc);
		        	System.out.println("-----------INV_NO--------------"+invoiceNo);
		        	System.out.println("-----------INV_NO1--------------"+invoiceNo1);
		        	System.out.println("-----------PAY_NO--------------"+paymentNo);
	        		System.out.println("-------------------------------------------");
	        		st.setValue("PAT_ID",patientId);
	    			st.setValue("BUKRS",code);
	    			st.setValue("DOCDAT",date);
	    			st.setValue("POSDAT",date);
	    			st.setValue("DOC_TYP",doc);
	    			st.setValue("INV_NO",invoiceNo);
	    			st.setValue("INV_NO1",invoiceNo1);
	    			st.setValue("PAY_NO",paymentNo);
	    			//st1.setValue("PAY_NO", paymentNo);
	    				function.getImportParameterList().setValue("IS_PAT", st);
	    				function.getImportParameterList().setValue("OBJ_KEY", paymentNo);
	    				//function.getImportParameterList().setValue("OBJ_KEY", st1);
			try {
				function.execute(destination);
				flag=true;
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}
			
			String clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");//cancel Invoice with this reference number(IE_CLR_NO from RFC)-PaymentNo
			if(clearanceNo!=null){
				System.out.println("---clearanceNo----"+clearanceNo);
				ClearNo	=clearanceNo;
			}			
			System.out.println("---ClearNo-----"+ClearNo);
			System.out.println("------End   getOutPatientClearanceNumber-----");
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return ClearNo;
	}
	
	//Anil
	public EntityWithMessage searchStockOverview(String materialId,String plant,String store) throws JCoException  {
		System.out.println("--------------********searchStockOverview JCO************-----------");
		ArrayList<IndentVO> list	=	new ArrayList();
		String message				=	"";
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_STOCK_REPORT");
		
		if(function == null)
			throw new RuntimeException("ZNR_FM_STOCK_REPORT not found in SAP.");
		try {
			
			
			
			if(materialId!=null && !materialId.equalsIgnoreCase("")){
				function.getImportParameterList().setValue("IV_MATNR", materialId);
        	}
            if(plant!=null && !plant.equals("")){
            	function.getImportParameterList().setValue("IV_LGORT",store);
            }
            if(store!=null && !store.equals("")){
            	function.getImportParameterList().setValue("IV_WERKS", plant);
            }
        	function.execute(destination);
        	
        	IndentVO bean	=	null;
        	JCoTable codes2 = function.getTableParameterList().getTable("T_TAB");
        	for (int i = 0; i < codes2.getNumRows(); i++){
                codes2.setRow(i);
                bean	=	new IndentVO();
                bean.setMaterialId(codes2.getString("MATNR"));
                bean.setMaterialName(codes2.getString("MAKTX"));
                bean.setPlant(codes2.getString("WERKS"));
        		bean.setStore(codes2.getString("LGORT"));
        		Double val=Double.parseDouble(codes2.getString("LABST"));
        		bean.setValueUnrestrictedUseStock(val.intValue());
        		bean.setValueofTotalValuatedStock(Double.parseDouble(codes2.getString("SALK3")));
        		bean.setUom(codes2.getString("MEINS"));
        		list.add(bean);
            }
        	JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					message=returnStructure.getString("MESSAGE");
					
				}else{
					
					message=returnStructure.getString("MESSAGE");
				}
			}
        }catch(Exception e) {
        	message="Exception in java";
        	util.printStackTraceMessage(e);
			log.error(e);
        }
		return new EntityWithMessage(list, message);	
	}
	
	public EntityWithMessage searchStockOverview(String materialId,String genericName,String plant,String store) throws JCoException  {
		System.out.println("--------------********searchStockOverview JCO************-----------");
		ArrayList<IndentVO> list	=	new ArrayList();
		String message				=	"";
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_GENERIC_STOCK");
		
		if(function == null)
			throw new RuntimeException("ZNR_FM_GENERIC_STOCK not found in SAP.");
		try {
			
			
			
			
			if(materialId!=null && !materialId.equalsIgnoreCase("")){
				function.getImportParameterList().setValue("IV_MATNR", materialId);
        	}
			if(genericName!=null && !genericName.equalsIgnoreCase("")){
				function.getImportParameterList().setValue("IV_WRKST", genericName);
        	}
            if(plant!=null && !plant.equals("")){
            	function.getImportParameterList().setValue("IV_LGORT",store);
            }
            if(store!=null && !store.equals("")){
            	function.getImportParameterList().setValue("IV_WERKS", plant);
            }
        	function.execute(destination);
        	
        	IndentVO bean	=	null;
        	JCoTable codes2 = function.getTableParameterList().getTable("T_TAB");
        	for (int i = 0; i < codes2.getNumRows(); i++){
                codes2.setRow(i);
                bean	=	new IndentVO();
                bean.setMaterialId(codes2.getString("MATNR"));
                bean.setMaterialName(codes2.getString("MAKTX"));
                bean.setPlant(plant);//codes2.getString("WERKS")
        		bean.setStore(codes2.getString("LGORT"));
        		Double val=Double.parseDouble(codes2.getString("LABST"));
        		bean.setValueUnrestrictedUseStock(val.intValue());
        		//bean.setValueofTotalValuatedStock(0.0d);//codes2.getString("SALK3")
        		bean.setUom(codes2.getString("MEINS"));
        		bean.setGenericName(codes2.getString("WRKST"));
        		list.add(bean);
            }
        	JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					message=returnStructure.getString("MESSAGE");
					
				}else{
					
					message=returnStructure.getString("MESSAGE");
				}
			}
        }catch(Exception e) {
        	message="Exception in java";
        	util.printStackTraceMessage(e);
			log.error(e);
        }
		return new EntityWithMessage(list, message);	
	}
	
	//Anil
	public EntityWithMessage getStockAccToBatch(String materialId,String batch,String plant,String store) throws JCoException  {
		System.out.println("--------------********getStockAccToBatch JCO************-----------");
		ArrayList<IndentVO> list	=	new ArrayList();
		String message				=	"";
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_STOCK_EACHQTY");
		
		if(function == null)
			throw new RuntimeException("ZNR_FM_STOCK_EACHQTY not found in SAP.");
		try {
			
			
			
			if(materialId!=null && !materialId.equalsIgnoreCase("")){
				function.getImportParameterList().setValue("IV_MATNR", materialId);
        	}
            if(plant!=null && !plant.equals("")){
            	function.getImportParameterList().setValue("IV_LGORT",store);
            }
            if(store!=null && !store.equals("")){
            	function.getImportParameterList().setValue("IV_WERKS", plant);
            }
            if(batch!=null && !batch.equals("")){
            	function.getImportParameterList().setValue("IV_CHARG", batch);
            }
        	function.execute(destination);
        	
        	IndentVO bean	=	null;
        	JCoTable codes2 = function.getTableParameterList().getTable("T_TAB");
        	for (int i = 0; i < codes2.getNumRows(); i++){
                codes2.setRow(i);
                bean	=	new IndentVO();
                bean.setMaterialId(codes2.getString("MATNR"));
                bean.setMaterialName(codes2.getString("MAKTX"));
                bean.setPlant(codes2.getString("WERKS"));
        		bean.setStore(codes2.getString("LGORT"));
        		Double val=Double.parseDouble(codes2.getString("LABST"));
        		bean.setValueUnrestrictedUseStock(val.intValue());
        		bean.setUom(codes2.getString("MEINS"));
        		list.add(bean);
            }
        	JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					message=returnStructure.getString("MESSAGE");
					
				}else{
					
					message=returnStructure.getString("MESSAGE");
				}
			}
        }catch(Exception e) {
        	message="Exception in java";
        	util.printStackTraceMessage(e);
			log.error(e);
        }
		return new EntityWithMessage(list, message);	
	}
	
	public String corporatePatientsCleranceNumber(String payerId,String companyCode,String docType,Date date,String invList){
		String clearanceNo ="";
		try{
			System.out.println("=-------------corporatePatientsCleranceNumber------------=");
			JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);//ZNR_FM_PATREG_INVOICE // ZNR_FM_PHRCY_INVOICE
			JCoFunction function = destination.getRepository().getFunction("ZNR_FM_PAY_CLR_MUL_INV_NEW");
			if(function == null)
				throw new RuntimeException("ZNR_FM_PAY_CLR_MUL_INV_NEW not found in SAP.");
			JCoParameterList userChangeInput=function.getImportParameterList();
	        JCoStructure st= userChangeInput.getStructure("IS_PAT");
    		st.setValue("PAT_ID",payerId);
			st.setValue("BUKRS",companyCode);
			st.setValue("DOCDAT",date);
			st.setValue("POSDAT",date);
			st.setValue("DOC_TYP",docType);
			String arr[]	=	invList.split("@");
			String finalBill	=	"";
			int k=5;
			for(int i=1;i<=arr.length;i++){
				if(i<=5){
					System.out.println("------IN-------"+i+"------"+arr[i-1].substring(5));
					st.setValue("INV_NO"+i,arr[i-1].substring(5));
				}else if(i>k && i<=10){
					System.out.println("------BI-------"+i+"------"+arr[i-1].substring(5));
					st.setValue("PAY_NO"+(i-k),arr[i-1].substring(5));
				}
				finalBill	=arr[i-1].substring(5);
			}
			System.out.println("-------------OBJ_KEY--------------"+finalBill);
	        function.getImportParameterList().setValue("IS_PAT", st);
	        function.getImportParameterList().setValue("OBJ_KEY", finalBill);
			try {
				function.execute(destination);
			}catch(AbapException e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
			for (int i = 0; i < returnStructure.getNumRows(); i++){
				returnStructure.setRow(i);
				if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
					System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
				}else{
					System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));	
				}
			}	
			clearanceNo = function.getExportParameterList().getString("IE_CLR_NO");
			System.out.println("---------clearance no---------"+clearanceNo);
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return clearanceNo;
	}
	

	public ArrayList<IndentVO> searchMaterialConsumption(String storeId,String fdate,String tdate) throws JCoException  {
		System.out.println("--------------********searchMaterialConsumption JCO************-----------");
		String desc	=	null;
		SimpleDateFormat sdf	=	new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
		
		ArrayList<IndentVO> listOfIds	=	new ArrayList();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
        JCoFunction function = destination.getRepository().getFunction("ZNR_FM_MATR_INDENT_RENUM");
        if(function == null)
            throw new RuntimeException("ZNR_FM_MATR_INDENT_RENUM not found in SAP.");
        
        try {
        	System.out.println("***storeId***"+storeId);
        	System.out.println("***fdate***"+fdate);
        	System.out.println("***tdate***"+tdate);
        	//if(storeId!=null && !storeId.equals("")){
        		function.getImportParameterList().setValue("IV_LGORT", storeId);
        	//}
            if(fdate!=null && !fdate.equals("")){
            	function.getImportParameterList().setValue("IV_DATE", sdf1.parse(fdate));
            }
            if(tdate!=null && !tdate.equals("")){
            	function.getImportParameterList().setValue("IV_TODATE", sdf1.parse(tdate));
            }
        	function.execute(destination);
        	String preUser="";
        	int preNo=0;
        	IndentVO bean	=	null;
        	JCoTable codes2 = function.getTableParameterList().getTable("T_RESB");
        	for (int i = 0; i < codes2.getNumRows(); i++){
                codes2.setRow(i);
                bean	=	new IndentVO();
                bean.setNoOfReservation(Integer.parseInt(codes2.getString("RSNUM")));
                bean.setMaterialId(codes2.getString("MATNR"));
                bean.setPlant(codes2.getString("WERKS"));
                bean.setStore(codes2.getString("LGORT"));
                bean.setRequirementQty(Double.parseDouble(codes2.getString("BDMNG")));
                bean.setQtyWithdrawn(Double.parseDouble(codes2.getString("ENMNG")));
                bean.setReceivingIssuingPlant(codes2.getString("UMWRK"));
                bean.setReceivingIssuingStorageLocation(codes2.getString("UMLGO"));
                bean.setNetQuantity(Double.parseDouble(codes2.getString("NET_QTY")));
                if(preNo==bean.getNoOfReservation()){
                	 bean.setIndentedBy(preUser);
                }else{
                	bean.setIndentedBy(codes2.getString("IND_NAME"));
                }
                if(!codes2.getString("IND_NAME").equalsIgnoreCase("")){
                	preUser=codes2.getString("IND_NAME");
                }
                preNo=bean.getNoOfReservation();
                //new added to display description and indent date
                bean.setIndentDate(codes2.getDate("BDTER"));
                bean.setMaterialName(codes2.getString("MAKTX"));
                bean.setPlantDesc(codes2.getString("NAME1"));
                bean.setIssuingStoreLocDesc(codes2.getString("FSTR_DES"));
                bean.setRecvngStoreLocDesc(codes2.getString("TSTR_DES"));
                
        		listOfIds.add(bean);
            }
        	System.out.println("---------End-----********searchMaterialConsumption JCO************-----------");
        }catch(Exception e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
        return listOfIds;	
	}
	
	public EntityWithMessage getSAPDocumentNoByReferenceNo(String refNo) throws JCoException  {
		System.out.println("--------------********getSAPDocumentNoByReferenceNo JCO************-----------");
		EntityWithMessage entity=new EntityWithMessage();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_BAKUP_DOCNO");
		if(function == null)
			throw new RuntimeException("ZNR_FM_BAKUP_DOCNO not found in SAP.");
		try {
			System.out.println("==============IV_UNIQUE_ID===================="+refNo);
			function.getImportParameterList().setValue("IV_UNIQUE_ID", refNo);
            function.execute(destination);
            String billNo= function.getExportParameterList().getString("IV_DOCUMENT_NO");
            entity.setBillNo(billNo);
        }catch(Exception e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
		return entity;	
	}
	public EntityWithMessage checkCustomerByReferenceNo(String custNo) throws JCoException  {
		System.out.println("--------------********getSAPDocumentNoByReferenceNo JCO************-----------");
		EntityWithMessage entity=new EntityWithMessage();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_GET_CUSTOMER");
		if(function == null)
			throw new RuntimeException("ZNR_FM_GET_CUSTOMER not found in SAP.");
		try {
			
			
			
			function.getImportParameterList().setValue("IV_CUST_ID", custNo);
            function.execute(destination);
            JCoTable returnStructure = function.getTableParameterList().getTable("RETURN");
	        for (int i = 0; i < returnStructure.getNumRows(); i++){
	        	returnStructure.setRow(i);
	        	 if (! (returnStructure.getString("TYPE").equals("")||returnStructure.getString("TYPE").equals("S"))  ) {
	 	        	System.out.println("Message-----in failure---"+returnStructure.getString("MESSAGE"));
	 	        	entity.setMessage(returnStructure.getString("MESSAGE"));
	 	         }else{
	 	        	 System.out.println("Message-----in success---"+returnStructure.getString("MESSAGE"));
	 	        	entity.setMessage(returnStructure.getString("MESSAGE"));
	 	         }
            }
            String billNo= function.getExportParameterList().getString("CUSTOMER");
            entity.setBillNo(billNo);
        }catch(Exception e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
		return entity;	
	}
	public EntityWithMessage checkStockReductionDocumentNoByReferenceNo(String refNo) throws JCoException  {
		System.out.println("--------------********checkStockReductionDocumentNoByReferenceNo JCO************-----------");
		EntityWithMessage entity=new EntityWithMessage();
		JCoDestination destination = JCoDestinationManager.getDestination(ABAP_AS_POOLED);
		JCoFunction function = destination.getRepository().getFunction("ZNR_FM_GET_MATDOC_PHARMACY");
		if(function == null)
			throw new RuntimeException("ZNR_FM_GET_MATDOC_PHARMACY not found in SAP.");
		try {
			function.getImportParameterList().setValue("IV_UNIQUE_ID", refNo);
            function.execute(destination);
            String billNo= function.getExportParameterList().getString("IV_MAT_DOC");
            entity.setBillNo(billNo);
        }catch(Exception e) {
        	util.printStackTraceMessage(e);
			log.error(e);
        }
		return entity;	
	}
}*/