package com.cgsl.neura.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.apache.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ExcelFileCreation {
	org.apache.log4j.Logger log	=	Logger.getLogger(ExcelFileCreation.class);
	Utility util=Utility.getInstance();
	private static ExcelFileCreation instance = null;	
	// This method is used to create an single instance of ExcelFileCreation class for every calling as long as service is running ie SingleTon method
	public static ExcelFileCreation getInstance() {
		if (instance == null) {
			instance = new ExcelFileCreation();
		}
		return instance;
	}
	
	/**
	 * @param data //This data needs to be written (Object[])
	 * @param fileName
	 * @param param1
	 * @param param2
	 * @param param3
	 * @return
	 */
	//data.put("1", new Object[] {"ID", "NAME", "LASTNAME"});
	public boolean createExcel( Object[] da,String fileName,String param1,String param2,String param3){
		boolean flag=false;
		try{
			Workbook wb3=WorkbookFactory.create(new FileInputStream("D:\\"+fileName+".xls"));
		    Sheet sh=wb3.getSheet("Sheet1");  
		    int rows=sh.getLastRowNum()+1;
		    Map<String, Object[]> data = new TreeMap<String, Object[]>();
		    data.put((rows+"").toString(), da);
		      //Iterate over data and write to sheet
		      Set<String> keyset = data.keySet();
		      //int rownum = 0;
		      for (String key : keyset) {
		          Row row = sh.createRow(rows);
		          Object [] objArr = data.get(key);
		          int cellnum = 0;
		          for (Object obj : objArr){
		             Cell cell = row.createCell(cellnum++);
		             if(obj instanceof String)
		                  cell.setCellValue((String)obj);
		              else if(obj instanceof Integer)
		                  cell.setCellValue((Integer)obj);
		          }
		      }
			  try {
			      FileOutputStream out =
			              new FileOutputStream(new File("D:\\"+fileName+".xls"));
			      wb3.write(out);
			      out.close();
			  } catch (FileNotFoundException e) {
				  util.printStackTraceMessage(e);
			      log.error(e);
			  } catch (IOException e) {
				  util.printStackTraceMessage(e);
			      log.error(e);
			  }
		}catch(Exception e){
			
			e.printStackTrace();
		}
		return flag;
	}

}
