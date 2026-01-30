package com.cgsl.neura.configuration;

import java.awt.Color;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.AssignParametersTbl;
import com.cgsl.neura.bean.BookBedTbl;
import com.cgsl.neura.bean.DischSumNewMedicaTbl;
import com.cgsl.neura.bean.DischSummServListTbl;
import com.cgsl.neura.bean.DischargeSummaryNewTbl;
import com.cgsl.neura.bean.DischargeSummaryTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IPDWorkListVO;
import com.cgsl.neura.bean.LabResultMcTbl;
import com.cgsl.neura.bean.MasterDischargeSummaryTbl;
import com.cgsl.neura.bean.MasterManufactureTbl;
import com.cgsl.neura.bean.MasterTestParametersTbl;
import com.cgsl.neura.bean.MasterTestTbl;
import com.cgsl.neura.bean.MedicalDischargeDetailsTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.SecTriageDtlsErTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;
import com.cgsl.neura.utility.Utility;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

/**
 * @author Anil Kumar.T
 *
 *         To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@SuppressWarnings({"unchecked","rawtypes","unlikely-arg-type","deprecation"})
public class TestParameterDAO {
	Utility util = Utility.getInstance();

	/**
	 * To check test parameter details with test parameter description
	 * 
	 * @param code
	 *            object .
	 * @return boolean.
	 */
	org.apache.log4j.Logger log = Logger.getLogger(TransactionTypeDAO.class);

	public boolean checkRecordAvailability(MasterTestParametersTbl bean) {
		
		ArrayList list = new ArrayList();
		boolean flag = false;
		Utility util = Utility.getInstance();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();

			String description = bean.getParameterLongDesc().toUpperCase();
			String sdescription = bean.getParamShortDesc().toUpperCase();
			StringBuffer qry = new StringBuffer();

			if (bean.getTestParamId() != null) {
				
				qry.append("select testParamId from MasterTestParametersTbl e where ((UPPER(e.parameterLongDesc)='"
						+ description
						+ "') or (UPPER(e.paramShortDesc)='"
						+ sdescription
						+ "')) and testParamId !="
						+ bean.getTestParamId() + "");
			} else {
				
				qry.append("select testParamId from MasterTestParametersTbl e where (UPPER(e.parameterLongDesc)='"
						+ description
						+ "') or (UPPER(e.paramShortDesc)='"
						+ sdescription + "') ");
			}
			Query objqry = session.createQuery(qry.toString());
			list = (ArrayList) objqry.list();
			if (list != null && list.size() > 0) {
				flag = false;
			} else {
				flag = true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			flag = false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			session.getTransaction().commit();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return flag;
	}

	/**
	 * To check Discharge Summary details with Discharge Summary description
	 * 
	 * @param code
	 *            object .
	 * @return boolean.
	 */

	public boolean checkRecordAvailability1(MasterDischargeSummaryTbl bean) {
		
		ArrayList list = new ArrayList();
		boolean flag = false;
		Utility util = Utility.getInstance();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();

			String description = bean.getDiscDesc().toUpperCase();
			StringBuffer qry = new StringBuffer();

			if (bean.getDisSummaryId() != null) {
				
				qry.append("select disSummaryId from MasterDischargeSummaryTbl e where ((UPPER(e.discDesc)='"
						+ description
						+ "')) and disSummaryId !="
						+ bean.getDisSummaryId() + "");
			} else {
				
				qry.append("select disSummaryId from MasterDischargeSummaryTbl e where (UPPER(e.discDesc)='"
						+ description + "')");
			}
			Query objqry = session.createQuery(qry.toString());
			list = (ArrayList) objqry.list();
			if (list != null && list.size() > 0) {
				flag = false;
			} else {
				flag = true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			flag = false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			session.getTransaction().commit();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return flag;
	}

	// added by vijaykumar.t

	public boolean checkRecordAvailability2(MasterManufactureTbl bean) {
		
		ArrayList list = new ArrayList();
		boolean flag = false;
		Utility util = Utility.getInstance();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			
			String code 	 	= 	bean.getManufactureCode().toUpperCase();
			String description  =   bean.getManufactureDesc().toUpperCase();
			StringBuffer qry = new StringBuffer();

			if (bean.getManufactureId() != null) {
				
				qry.append("select manufactureId from MasterManufactureTbl e where ((UPPER(e.manufactureCode)='"+ code+"') or (UPPER(e.manufactureDesc)='"+ description+ "')) and manufactureId !="+ bean.getManufactureId() + "");
			} else {
				
				qry.append("select manufactureId from MasterManufactureTbl e where (UPPER(e.manufactureCode)='"+ code+"') or(UPPER(e.manufactureDesc)='"+ description + "')");
			}
			Query objqry = session.createQuery(qry.toString());
			list = (ArrayList) objqry.list();
			if (list != null && list.size() > 0) {
				flag = false;
			} else {
				flag = true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			flag = false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			session.getTransaction().commit();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return flag;
	}

	/**
	 * To check Discharge Summary details with Discharge Summary description
	 * 
	 * @param code
	 *            object .
	 * @return boolean.
	 */

	public boolean checkRecordAvailability2(DischargeSummaryTbl bean) {
		
		ArrayList list = new ArrayList();
		boolean flag = false;
		Utility util = Utility.getInstance();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();

			String description = bean.getDiscdesc().toUpperCase();
			StringBuffer qry = new StringBuffer();

			if (bean.getDisSummaryId() != null) {
				
				qry.append("select disSummaryId from DischargeSummaryTbl e where ((UPPER(e.discDesc)='"
						+ description
						+ "')) and disSummaryId !="
						+ bean.getDisSummaryId() + "");
			} else {
				
				qry.append("select disSummaryId from DischargeSummaryTbl e where (UPPER(e.disSummaryDesc)='"
						+ description + "')");
			}
			Query objqry = session.createQuery(qry.toString());
			list = (ArrayList) objqry.list();
			if (list != null && list.size() > 0) {
				flag = false;
			} else {
				flag = true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			flag = false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			session.getTransaction().commit();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return flag;
	}

	/**
	 * To check test parameter details with test parameter description
	 * 
	 * @param code
	 *            object .
	 * @return boolean.
	 */
	public boolean checkUpdateRecordAvailability(MasterTestParametersTbl bean) {
		boolean flag = false;
		ArrayList<MasterTestParametersTbl> list = null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<MasterTestParametersTbl>) session.createQuery(
					"from  MasterTestParametersTbl m where ( (UPPER(m.parameterLongDesc)='"
							+ bean.getParameterLongDesc().toUpperCase()
							+ "') or (UPPER(m.paramShortDesc)='"
							+ bean.getParamShortDesc().toUpperCase()
							+ "') ) and m.testParamId!='"
							+ bean.getTestParamId() + "'").list();
			if (list.size() > 0) {
				flag = true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return flag;
	}

	/**
	 * To get testparameter details with testparameter id
	 * 
	 * @param code
	 *            object .
	 * @return MasterTestTbl.
	 */
	public MasterTestParametersTbl display(MasterTestParametersTbl bean) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean = (MasterTestParametersTbl) session.createQuery(
					"from MasterTestParametersTbl m where m.testParamId='"
							+ bean.getTestParamId() + "' ").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return bean;
	}

	/**
	 * To get MasterManufactureTbl details
	 * 
	 * @param code
	 *            object .
	 * @return MasterManufactureTbl.
	 */
	public MasterManufactureTbl displayManufacturerName(
			MasterManufactureTbl bean) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean = (MasterManufactureTbl) session.createQuery(
					"from MasterManufactureTbl m where m.manufactureId='"
							+ bean.getManufactureId() + "' ").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return bean;
	}

	/**
	 * To get DischargeSummary details with DischargeSummary id
	 * 
	 * @param code
	 *            object .
	 * @return MasterDischargeSummaryTbl.
	 */
	public MasterDischargeSummaryTbl display(MasterDischargeSummaryTbl bean) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean = (MasterDischargeSummaryTbl) session.createQuery(
					"from MasterDischargeSummaryTbl m where m.disSummaryId='"
							+ bean.getDisSummaryId() + "' ").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return bean;
	}

	public MasterDischargeSummaryTbl display1(MasterDischargeSummaryTbl bean) {
		
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean = (MasterDischargeSummaryTbl) session.createQuery(
					"from MasterDischargeSummaryTbl m where m.disSummaryId='"
							+ bean.getDisSummaryId() + "' ").uniqueResult();

			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return bean;
	}

	/**
	 * To get Test details from Audit using test id
	 * 
	 * @param code
	 *            String .
	 * @return Object.
	 */
	public Object[] getTestParametersDetailsAudit(Integer id) {
		
		ArrayList<MasterTestTbl> li = null;
		Object[] bean = null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry = "select d.masterUomLabTbl.uomId,d.parameterLongDesc,d.isQuantitative,d.isQualitative,d.lowerLimit,"
					+ "d.upperLimit,d.qualitativeResult,d.paramShortDesc,d.isText,d.testParamId "
					+ " from MasterTestParametersTbl d where d.testParamId="
					+ id + "";
			Query query = session.createQuery(qry);
			query.uniqueResult();
			li = (ArrayList) query.list();
			Iterator it = li.iterator();
			if (it.hasNext()) {
				bean = (Object[]) it.next();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return bean;
	}

	/* Test parameters assign to test methods */
	/**
	 * To check test parameter details with test
	 * 
	 * @param code
	 *            object .
	 * @return boolean.
	 */
	public boolean checkAssignRecordAvailability(AssignParametersTbl bean) {
		ArrayList list = null;
		Session session = null;
		boolean isexist = false;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList) session.createQuery(
					"from  AssignParametersTbl a where a.masterTestTbl.testId="
							+ bean.getMasterTestTbl().getTestId() + " ").list();
			if (list.size() > 0)
				isexist = true;
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return isexist;
	}

	/**
	 * To get test parameter list by test id
	 * 
	 * @param code
	 *            object .
	 * @return String.
	 */
	public String search(AssignParametersTbl bean) {
		ArrayList list = null;
		Session session = null;
		String listOfParameters = "";
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList) session
					.createQuery(
							"select a.masterTestParametersTbl.testParamId from AssignParametersTbl a where a.masterTestTbl.testId='"
									+ bean.getMasterTestTbl().getTestId() + "'")
					.list();
			if (list.size() > 0) {
				for (int i = 0; i < list.size(); i++) {
					if (i == 0)
						listOfParameters = list.get(i).toString();
					else
						listOfParameters = listOfParameters + ","
								+ list.get(i).toString();
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return listOfParameters;
	}

	/**
	 * To delete test parameter list by test id
	 * 
	 * @param code
	 *            object .
	 * @return .
	 */
	public void delete(AssignParametersTbl bean) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery(
					"delete from AssignParametersTbl a where a.masterTestTbl.testId='"
							+ bean.getMasterTestTbl().getTestId() + "'")
					.executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
	}

	/**
	 * To delete test parameter list by test id
	 * 
	 * @param code
	 *            object .
	 * @return .
	 */
	public void deleteParamsValues(Integer id) {
		Session session = null;
		try {
			
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery(
					"delete from ParametersValueTbl a where a.masterTestParametersTbl.testParamId='"
							+ id + "'").executeUpdate();
			session.getTransaction().commit();
			
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
	}

	public EntityWithPageCount search(Long pageNo, int pageSize,
			String searchString, int sortColumn, String sortDirection,
			String count) {
		
		
		List<MasterTestParametersTbl> screeningList = null;
		int size = 0;
		Session session = null;
		try {
			boolean firstClause = true;
			boolean firstClause1 = true;
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			
			StringBuffer queryBuf = new StringBuffer(
					"from MasterTestParametersTbl e");
			if (searchString != null && !searchString.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append("(UPPER(e.parameterLongDesc) like '%"
						+ searchString
						+ "%') or (UPPER(e.paramShortDesc) like '%"
						+ searchString + "%') or (UPPER(e.generatedBy) like '%"
						+ searchString + "%') or(UPPER(e.updatedBy) like '%"
						+ searchString + "%'))");
				firstClause = false;
			}
			switch (sortColumn) {
			case 1:
			    queryBuf.append(" order by UPPER(e.parameterLongDesc) " + sortDirection);
			    break;
			case 2:
				queryBuf.append(" order by e.paramShortDesc " + sortDirection
						+ "");
				break;
			case 4:
				queryBuf.append(" order by e.qualitativeResult " + sortDirection + "");
				break;
			case 5:
				queryBuf.append(" order by e.generatedBy " + sortDirection + "");
				break;
			case 6:
				queryBuf.append(" order by e.updatedBy " + sortDirection + "");
				break;
			case 7:
				queryBuf.append(" order by e.generatedDate " + sortDirection
						+ "");
				break;
			case 8:
				queryBuf.append(" order by e.updatedDatetime " + sortDirection
						+ "");
				break;
			default:
				queryBuf.append(" order by e.generatedTime desc");
				break;
				
			}
			StringBuffer queryBuf1 = new StringBuffer(
					" select count(e.testParamId) from MasterTestParametersTbl e ");
			if (searchString != null && !searchString.equals("")) {
				queryBuf1.append(firstClause1 ? " where " : " and ");
				queryBuf1.append(" ((UPPER(e.paramShortDesc) like '%"
						+ searchString
						+ "%') or (UPPER(e.parameterLongDesc) like '%"
						+ searchString + "%'))");
				firstClause1 = false;
			}
			Long listSize = (Long) session.createQuery(queryBuf1.toString())
					.uniqueResult();
			if (listSize != null) {
				size = listSize.intValue();
			}
			String query = queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterTestParametersTbl>) qry.list();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}
	public boolean checkRecordAvailability3(DischargeSummaryTbl bean) {
		
		ArrayList list = new ArrayList();
		boolean flag = false;
		Utility util = Utility.getInstance();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();

			int description = bean.getDisSummaryId();
			StringBuffer qry = new StringBuffer();

			if (bean.getDisSummaryId() != null) {
				
				qry.append("select disSummaryId from DischargeSummaryTbl e where ((e.discdesc)='"
						+ description
						+ "') and e.disSummaryId !="
						+ bean.getDisSummaryId() + "");
			} else {
				
				qry.append("select disSummaryId from DischargeSummaryTbl e where ((e.discdesc)='"
						+ description + "')");
			}
			Query objqry = session.createQuery(qry.toString());
			list = (ArrayList) objqry.list();
			if (list != null && list.size() > 0) {
				flag = false;
			} else {
				flag = true;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			flag = false;
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			session.getTransaction().commit();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return flag;
	}

	public EntityWithPageCount searchManufacturerName(Long pageNo,
			int pageSize, String searchString, int sortColumn,
			String sortDirection, String count) {
		
		
		List<MasterDischargeSummaryTbl> screeningList = null;
		int size = 0;
		Session session = null;
		try {
			boolean firstClause = true;
			boolean firstClause1 = true;
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			
			StringBuffer queryBuf = new StringBuffer(
				    "from MasterManufactureTbl e");

				if (searchString != null && !searchString.equals("")) {
				    queryBuf.append(firstClause ? " where " : " and ");
				    queryBuf.append("(");
				    queryBuf.append("UPPER(e.manufactureDesc) like '%" + searchString.toUpperCase() + "%' ");
				    queryBuf.append("or UPPER(e.manufactureCode) like '%" + searchString.toUpperCase() + "%' ");
				    queryBuf.append("or UPPER(e.generatedBy) like '%" + searchString.toUpperCase() + "%' ");
				    queryBuf.append("or UPPER(e.generatedDate) like '%" + searchString.toUpperCase() + "%' ");
				    queryBuf.append("or UPPER(e.updatedBy) like '%" + searchString.toUpperCase() + "%' ");
				    queryBuf.append("or str(e.updatedDate) like '%" + searchString + "%'"); 
				    queryBuf.append(")");
				    firstClause = false;
				}
			switch (sortColumn) {
			case 1:
				queryBuf.append(" order by e.manufactureCode " + sortDirection	+ "");
				break;
			case 2:
				queryBuf.append(" order by e.manufactureDesc " + sortDirection + "");
				break;				
			case 3:
				queryBuf.append(" order by e.generatedBy " + sortDirection + "");
				break;
			case 4:
				queryBuf.append(" order by e.generatedDate " + sortDirection + "");
				break;
			case 5:
				queryBuf.append(" order by e.updatedBy " + sortDirection + "");
				break;
			case 6:
				queryBuf.append(" order by e.updatedDate " + sortDirection + "");
				break;	
			default:
				queryBuf.append(" order by e.manufactureId " + sortDirection+ "");
				break;				
			}
			StringBuffer queryBuf1 = new StringBuffer(
					" select count(e.manufactureId) from MasterManufactureTbl e ");
			if (searchString != null && !searchString.equals("")) {
			    queryBuf.append(firstClause ? " where " : " and ");
			    queryBuf.append("(");
			    queryBuf.append("UPPER(e.manufactureDesc) like '%" + searchString.toUpperCase() + "%' ");
			    queryBuf.append("or UPPER(e.manufactureCode) like '%" + searchString.toUpperCase() + "%' ");
			    queryBuf.append("or UPPER(e.generatedBy) like '%" + searchString.toUpperCase() + "%' ");
			    queryBuf.append("or UPPER(e.generatedDate) like '%" + searchString.toUpperCase() + "%' ");
			    queryBuf.append("or UPPER(e.updatedBy) like '%" + searchString.toUpperCase() + "%' ");
			    queryBuf.append("or str(e.updatedDate) like '%" + searchString + "%'"); 
			    queryBuf.append(")");
				firstClause1 = false;
			}
			Long listSize = (Long) session.createQuery(queryBuf1.toString())
					.uniqueResult();
			if (listSize != null) {
				size = listSize.intValue();
			}
			String query = queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<MasterDischargeSummaryTbl>) qry.list();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}

	// for multiple encounters
	public EpisodeDetailsTbl getEpisodeIdForMd(String patientId,
			String episodeId) {
		
		EpisodeDetailsTbl epd = new EpisodeDetailsTbl();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			epd = (EpisodeDetailsTbl) session.createQuery(
					"from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"
							+ patientId + "' and e.episodeId='" + episodeId
							+ "' and e.status='open' ").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return epd;
	}

	public ArrayList checkAndGetUnConfirmedServices(String pid, String epid) {
		
		ArrayList finalList = new ArrayList();
		String serviceDesc = "";
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			ArrayList list = (ArrayList) session
					.createSQLQuery(
							"select mdt.department_desc, mmsht.material_desc from episode_service_rendered_tbl esrt, master_department_tbl mdt, ms_mat_service_header_sp_tbl mmsht where esrt.dept_id=mdt.dept_id and esrt.material_service_sp_id =mmsht.material_service_sp_id and esrt.episode_id='"
									+ epid
									+ "' and esrt.patient_id='"
									+ pid
									+ "' and esrt.service_avail=0 and esrt.delete_flag=1 union all select 'Pharmacy',mmsht.material_desc from pharmacy_stock_issue_item_tbl psitt,phar_stock_issue_header_tbl psiht,ms_mat_service_header_sp_tbl mmsht,episode_details_tbl edt where psiht.stock_issue_id = psitt.stock_issue_id and psitt.material_service_sp_id = mmsht.material_service_sp_id and psiht.episode_id = edt.episode_id and mmsht.material_group_sp_id = 166 and psitt.return_flag = 0 and psitt.returned_quantity !=0 and edt.episode_Type in ('ipd','dac','emg') and edt.status = 'open' and edt.episode_id='"
									+ epid
									+ "' and edt.patient_id='"
									+ pid
									+ "'").list();
			if (list != null && list.size() > 0) {
				Iterator it = list.iterator();
				while (it.hasNext()) {
					Object obj[] = (Object[]) it.next();
					if (obj.length > 1 && obj[0] != null) {
						serviceDesc = obj[0].toString();
					}
					if (obj.length >= 2 && obj[1] != null) {
						serviceDesc = serviceDesc + "-->" + obj[1].toString();
					}
					finalList.add(serviceDesc);
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return finalList;
	}

	public ArrayList selectFromDb1(String pid, String epid) {
		
		ArrayList list1 = new ArrayList();

		MedicalDischargeDetailsTbl medicaVo = new MedicalDischargeDetailsTbl();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			Object[] obj = (Object[]) session
					.createQuery(
							"select e.patientDetailsTbl.patientId,"
									+ "e.generatedDate,"
									+ "e.episodeId,"
									+ "e.empDetailsTbl.employeeId,"
									+ "e.empDetailsTbl.firstName from EpisodeDetailsTbl e  "
									+ " where  e.patientDetailsTbl.patientId='"
									+ pid + "' and e.episodeId='" + epid + "'")
					.uniqueResult();

			PatientDetailsTbl patient = new PatientDetailsTbl();
			EpisodeDetailsTbl episode = new EpisodeDetailsTbl();
			EmpDetailsTbl consul = new EmpDetailsTbl();
			for (int i = 0; i < obj.length; i++) {
				patient.setPatientId(obj[0].toString());
				medicaVo.setAdmissionDate((Date) obj[1]);
				episode.setEpisodeId(obj[2].toString());
				consul.setEmployeeId(Long.parseLong(obj[3].toString()));
				consul.setFirstName(obj[4].toString());
				medicaVo.setEmpDetailsTblByPrimaryConsultantId(consul);
				medicaVo.setPatientDetailsTbl(patient);
				medicaVo.setEpisodeDetailsTbl(episode);
			}
			list1.add(medicaVo);
			session.getTransaction().commit();

		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list1;
	}

	public MedicalDischargeDetailsTbl getMedicalDischareDetails(
			String medicalDischargeId) {
		
		MedicalDischargeDetailsTbl epd = new MedicalDischargeDetailsTbl();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			epd = (MedicalDischargeDetailsTbl) session.createQuery(
					"from MedicalDischargeDetailsTbl e where e.dischargeId='"
							+ medicalDischargeId + "'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return epd;
	}

	public EntityWithPageCount searchInitiatePatientsDischargeSummary(
			UserProfilesTbl user, Long pageNo, int pageSize,
			String searchString, int sortColumn, String sortDirection,
			String count, Date fromDate, Date toDate,String patientID) {

		
		List screeningList = null;
		ArrayList finalList = null;
		int size = 0;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();

			String sql = " SELECT  pat.patientId,pat.firstName,"
					+ "pat.lastName,epdtbl.episodeId,mgt.genderDesc,"
					+ "empdt.firstName,empdt.lastName, mdt.departmentDesc,"
					+ "mbt.bedName, mnst.nursingStationDesc,"
					+ " mrtt.rateTypeDesc, "
					+ "(select d.dischargeId from MedicalDischargeDetailsTbl d where d.episodeDetailsTbl.episodeId=epdtbl.episodeId and d.cancelFlag='0'),"
					+ "(select d.generatedTime from MedicalDischargeDetailsTbl d where d.episodeDetailsTbl.episodeId=epdtbl.episodeId and d.cancelFlag='0'),"
					
					+ "(select d.newDischargeSummaryId from DischargeSummaryNewTbl d where d.episodeDetailsTbl.episodeId=epdtbl.episodeId),"
					+ "(select e.generatedTime from DischargeSummaryNewTbl e where e.episodeDetailsTbl.episodeId=epdtbl.episodeId),"
					+ "(select d.dischargeType from MedicalDischargeDetailsTbl d where d.episodeDetailsTbl.episodeId=epdtbl.episodeId and d.cancelFlag='0')"
					+ " FROM  EpisodeDetailsTbl epdtbl ,  BookBedTbl bbt "
					+ "inner join epdtbl.patientDetailsTbl pat  "
					+ "inner join pat.masterGenderTbl mgt "
					+ "inner join epdtbl.primaryEmpDetailsTbl empdt "
					+ "inner join epdtbl.masterDepartmentTbl mdt "
					+ "inner join bbt.masterBedTbl mbt  "
					+ "inner join mbt.nursingCategoryTbl ncat  "
					+ "inner join ncat.masterNursingStationTbl mnst "
					+ "inner join ncat.masterRateTypeTbl mrtt  where epdtbl.status='open' and bbt.turnAroundNurseTbl.status in('Arrived and Occupied','Prepare Discharge Advices') and ";

			String countSql = " SELECT count(*) "
					+ "FROM  EpisodeDetailsTbl epdtbl,  BookBedTbl bbt "
					+ "inner join epdtbl.patientDetailsTbl pat  "
					+ "inner join pat.masterGenderTbl mgt "
					+ "inner join epdtbl.primaryEmpDetailsTbl empdt "
					+ "inner join epdtbl.masterDepartmentTbl mdt "
					+ "inner join bbt.masterBedTbl mbt  "
					+ "inner join mbt.nursingCategoryTbl ncat  "
					+ "inner join ncat.masterNursingStationTbl mnst "
					+ "inner join ncat.masterRateTypeTbl mrtt  where epdtbl.status='open' and bbt.turnAroundNurseTbl.status in('Arrived and Occupied','Prepare Discharge Advices') and ";

			StringBuffer queryBuf = new StringBuffer(sql);
			StringBuffer countQueryBuf = new StringBuffer(countSql);

			String fromDateToDateCondition = "";
			if(fromDate!=null && toDate!=null){
			fromDateToDateCondition = "  epdtbl.generatedDate >= '"
					+ sdf.format(fromDate) + "' and  epdtbl.generatedDate <= '"
					+ sdf.format(toDate) + "' and epdtbl.patientDetailsTbl.patientId =pat.patientId and ";

			queryBuf.append(fromDateToDateCondition);
			countQueryBuf.append(fromDateToDateCondition);
			}
			String patientCondition = " bbt.patientDetailsTbl.patientId=pat.patientId ";
			String episodeCondition = " and bbt.episodeDetailsTbl.episodeId=epdtbl.episodeId ";
			queryBuf.append(patientCondition);
			queryBuf.append(episodeCondition);
			countQueryBuf.append(patientCondition);
			countQueryBuf.append(episodeCondition);
			String patIdCondition="";
			if(patientID!=null && !patientID.equals("") && !patientID.equals(" ")){
				patIdCondition="  and bbt.patientDetailsTbl.patientId='"+patientID+"' ";
				queryBuf.append(patIdCondition);
				countQueryBuf.append(patIdCondition);
			}
			
			if (searchString != null && !searchString.equals("")) {
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(pat.firstName) like '%"
						+ searchString + "%') or (UPPER(pat.lastName) like '%"
						+ searchString
						+ "%') or (UPPER(empdt.firstName) like '%"
						+ searchString
						+ "%') or (UPPER(mdt.departmentDesc) like '%"
						+ searchString
						+ "%') or (UPPER(mrtt.rateTypeDesc) like '%"
						+ searchString
						+ "%') or (UPPER(mgt.genderDesc) like '%"
						+ searchString
						+ "%') or (UPPER(mnst.nursingStationDesc) like '%"
						+ searchString + "%') or (UPPER(mbt.bedName) like '%"
						+ searchString
						+ "%') or (UPPER(epdtbl.episodeId) like '%"
						+ searchString
						+ "%')  or (UPPER(pat.patientId) like '%"
						+ searchString + "%'))");

				countQueryBuf.append(" and ");
				countQueryBuf.append(" ((UPPER(pat.firstName) like '%"
						+ searchString + "%') or (UPPER(pat.lastName) like '%"
						+ searchString
						+ "%') or (UPPER(empdt.firstName) like '%"
						+ searchString
						+ "%') or (UPPER(mdt.departmentDesc) like '%"
						+ searchString
						+ "%') or (UPPER(mrtt.rateTypeDesc) like '%"
						+ searchString
						+ "%') or (UPPER(mgt.genderDesc) like '%"
						+ searchString
						+ "%') or (UPPER(mnst.nursingStationDesc) like '%"
						+ searchString + "%') or (UPPER(mbt.bedName) like '%"
						+ searchString
						+ "%') or (UPPER(epdtbl.episodeId) like '%"
						+ searchString
						+ "%')  or (UPPER(pat.patientId) like '%"
						+ searchString + "%'))");
			}

			switch (sortColumn) {
			case 0:
				String sortD = sortDirection.equals("asc") ? "desc" : "asc";
				queryBuf.append(" order by epdtbl.generatedDate " + sortD + "");
				break;
			case 1:
				queryBuf.append(" order by epdtbl.episodeId " + sortDirection
						+ "");
				break;
			case 2:
				queryBuf.append(" order by pat.patientId " + sortDirection + "");
				break;
			case 3:
				queryBuf.append(" order by pat.firstName " + sortDirection + "");
				break;
			case 4:
				queryBuf.append(" order by mgt.genderDesc " + sortDirection
						+ "");
				break;
			case 5:
				queryBuf.append(" order by empdt.firstName " + sortDirection
						+ "");
				break;
			case 6:
				queryBuf.append(" order by mdt.departmentDesc " + sortDirection
						+ "");
				break;
			case 7:
				queryBuf.append(" order by mnst.nursingStationDesc "
						+ sortDirection + "");
				break;
			case 8:
				queryBuf.append(" order by mrtt.rateTypeDesc " + sortDirection
						+ "");
				break;
			case 9:
				queryBuf.append(" order by mbt.bedName " + sortDirection + "");
				break;

			}

			String query = queryBuf.toString();
			Query createQuery = session.createQuery(query);
			Query qry = createQuery.setMaxResults(pageSize).setFirstResult(
					pageSize * (pageNo.intValue() - 1));

			Long initiatePatient = (Long) session.createQuery(
					countQueryBuf.toString()).uniqueResult();
			if(initiatePatient!=null){
				size = initiatePatient.intValue();
			}
			screeningList = (List) qry.list();

			Iterator it = screeningList.iterator();
			finalList = new ArrayList();
			IPDWorkListVO workVo = null;
			while (it.hasNext()) {
				Object[] obj = (Object[]) it.next();
				workVo = new IPDWorkListVO();
				if (obj[0] != null) {
					workVo.setPatientId(obj[0].toString());
				}
				if (obj[1] != null) {
					workVo.setFirstName(obj[1].toString());
				}
				if (obj[2] != null) {
					workVo.setLastName(obj[2].toString());
				}

				if (obj[3] != null) {
					workVo.setEpisodeId(obj[3].toString());
				}

				if (obj[4] != null) {
					workVo.setGender(obj[4].toString());
				}

				if (obj[5] != null) {
					workVo.setDoctorFirstName(obj[5].toString());
				}
				if (obj[6] != null) {
					workVo.setDoctorLastName(obj[6].toString());
				}

				if (obj[7] != null) {
					workVo.setDepartmentDesc(obj[7].toString());
				}

				if (obj[8] != null) {
					workVo.setRoomName(obj[8].toString());
				}

				if (obj[9] != null) {
					workVo.setBedName(obj[9].toString());
				}
				if (obj[10] != null) {
					workVo.setNursinStationName(obj[10].toString());
				}

				if (obj[11] != null) {
					workVo.setMedicalDischargeId(obj[11].toString());
				}
				if (obj[12] != null) {
					Date date = (Date) obj[12];
					workVo.setDischargeDate(date);
				}
				if (obj[13] != null) {
					workVo.setNewDischargeSummaryId(obj[13].toString());
				}
				if (obj[14] != null) {
					Date date = (Date) obj[14];
					workVo.setDischargeSumDate(date);
				}
				
				if (obj[15] != null) {
					workVo.setDischargeType(obj[15].toString());
				}
				
				
				finalList.add(workVo);
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(finalList, size);
	}

	public EntityWithPageCount dischargeSummarySearch(Date fromDate,
			Date toDate, Long pageNo, int pageSize, String searchString,
			int sortColumn, String sortDirection, String count, String datFormat) {
		
		SimpleDateFormat sdf = new SimpleDateFormat(datFormat);
		List<Object[]> screeningList = null;
		int size = 0;
		Date tDate = null;
		if (fromDate != null && !fromDate.equals("") && toDate != null
				&& !toDate.equals("")) {
			Calendar cal2 = Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate = cal2.getTime();
		}
		Session session = HibernateUtil.getSessionFactory().openSession();

		try {
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer(
					"select b.patientDetailsTbl.patientId,"
							+ "b.episodeDetailsTbl.episodeId,"
							+ "concat(b.patientDetailsTbl.firstName,concat(b.patientDetailsTbl.middleName),concat(b.patientDetailsTbl.lastName)),"
							+ "b.patientDetailsTbl.masterGenderTbl.genderDesc,"
							+ "concat(b.episodeDetailsTbl.empDetailsTbl.firstName,concat(b.episodeDetailsTbl.empDetailsTbl.lastName)),"
							+ "b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc,"
							+ "b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,"
							+ "b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,"
							+ "b.masterBedTbl.bedName,"
							+ "(select m.dischargeId from MedicalDischargeDetailsTbl m where m.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and m.cancelFlag=0),"
							+ "(select md.generatedTime from MedicalDischargeDetailsTbl md where md.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and md.cancelFlag=0),"
							+
							"(select d.disSummaryId from DischargeSummaryTbl d where d.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId),"
							+ "(select gd.generatedDate from DischargeSummaryTbl gd where gd.episodeDetailsTbl.episodeId = b.episodeDetailsTbl.episodeId)"
							+ " from BookBedTbl b where b.turnAroundNurseTbl.status in('Arrived and Occupied','Prepare Discharge Advices') and   b.episodeDetailsTbl.status='open' and b.episodeDetailsTbl.episodeType in ('ipd','dac') and b.episodeDetailsTbl.episodeId not in (select episodeDetailsTbl.episodeId from FinancialDischargeTbl)");
			if (fromDate != null && !fromDate.equals("") && toDate != null
					&& !toDate.equals("")) {
				queryBuf.append(" and b.generatedDate >= '"
						+ sdf.format(fromDate) + "' and b.generatedDate < '"
						+ sdf.format(tDate) + "'");
			}
			if (searchString != null && !searchString.equals("")) {
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(b.patientDetailsTbl.patientId) like '%"
						+ searchString
						+ "%') or (UPPER(b.patientDetailsTbl.firstName) like '%"
						+ searchString
						+ "%') or (UPPER(b.patientDetailsTbl.lastName) like '%"
						+ searchString
						+ "%')  or (UPPER(b.episodeId) like '%"
						+ searchString
						+ "%') or (UPPER(b.episodeType) like '%"
						+ searchString
						+ "%') or (UPPER(b.status) like '%"
						+ searchString
						+ "%') or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"
						+ searchString + "%'))");
			}
			switch (sortColumn) {
			case 0:
				queryBuf.append(" order by b.patientDetailsTbl.patientId "
						+ sortDirection + "");
				break;
			case 1:
				queryBuf.append(" order by b.episodeId " + sortDirection + "");
				break;
			case 2:
				queryBuf.append(" order by b.patientDetailsTbl.firstName "
						+ sortDirection + "");
				break;
			case 3:
				queryBuf.append(" order by b.patientDetailsTbl.masterGenderTbl.genderDesc "
						+ sortDirection + "");
				break;
			case 4:
				queryBuf.append(" order by b.episodeDetailsTbl.empDetailsTbl.firstName "
						+ sortDirection + "");
				break;
			case 5:
				queryBuf.append(" order by b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "
						+ sortDirection + "");
				break;
			case 6:
				queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "
						+ sortDirection + "");
				break;
			case 7:
				queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "
						+ sortDirection + "");
				break;
			case 8:
				queryBuf.append(" order by b.masterBedTbl.bedName "
						+ sortDirection + "");
				break;
			case 9:
				queryBuf.append(" order by m.dischargeId " + sortDirection + "");
				break;
			case 10:
				queryBuf.append(" order by b.episodeDetailsTbl.generatedDate "
						+ sortDirection + "");
				break;
			
			}
			String query = queryBuf.toString();
			StringBuffer queryBuf1 = new StringBuffer(
					"select count(e.episodeId) from EpisodeDetailsTbl e where e.episodeType not in ('retail') ");
			if (fromDate != null && !fromDate.equals("") && toDate != null
					&& !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"
						+ sdf.format(fromDate) + "' and e.generatedDate < '"
						+ sdf.format(tDate) + "'");
			}
			if (searchString != null && !searchString.equals("")) {
				queryBuf1.append(" and ");
				queryBuf1
						.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"
								+ searchString
								+ "%') or (UPPER(e.patientDetailsTbl.firstName) like '%"
								+ searchString
								+ "%') or (UPPER(e.patientDetailsTbl.lastName) like '%"
								+ searchString
								+ "%')  or (UPPER(e.episodeId) like '%"
								+ searchString
								+ "%') or (UPPER(e.episodeType) like '%"
								+ searchString
								+ "%') or (UPPER(e.status) like '%"
								+ searchString
								+ "%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"
								+ searchString + "%'))");
			}
			Long listSize = (Long) session.createQuery(queryBuf1.toString())
					.uniqueResult();
			if (listSize != null) {
				size = listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}

	// for Save logic checkMedicalDischarge with epid & Pid
	public boolean checkMedicalDischarge(String pid, String epid) {
		
		boolean flag = true;
		Session ses = null;
		List list = null;

		try {
			ses = HibernateUtil.getSessionFactory().openSession();
			ses.beginTransaction();
			list = ses.createQuery(
					"from MedicalDischargeDetailsTbl a where a.episodeDetailsTbl.episodeId ='"
							+ epid + "' and a.patientDetailsTbl.patientId='"
							+ pid + "' and cancelFlag=0").list();
			if (list != null && list.size() > 0) {
				flag = false;
			}
			ses.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			ses.getTransaction().rollback();
			// log.error(e);
		} finally {
			if (ses.isOpen()) {
				ses.close();
			}
		}
		return flag;
	}

	// Added By Bimal For Discharge Perpose
	public boolean checkDischargeSummary(String pid, String epid) {
		
		boolean flag = true;
		Session ses = null;
		List list = null;

		try {
			ses = HibernateUtil.getSessionFactory().openSession();
			ses.beginTransaction();
			list = ses.createQuery(
					"from DischargeSummaryNewTbl a where a.episodeDetailsTbl.episodeId ='"
							+ epid + "' and a.patientDetailsTbl.patientId='"
							+ pid + "' ").list();
			if (list != null && list.size() > 0) {
				flag = false;
			}
			ses.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			ses.getTransaction().rollback();
			// log.error(e);
		} finally {
			if (ses.isOpen()) {
				ses.close();
			}
		}
		return flag;
	}

	// Save Logic for checkServiceCofirmation
	public Vector checkServiceCofirmation(String pid, String epid) {
		
		Vector vecDept = new Vector();
		Integer deptId = null;
		List list = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list = session
					.createQuery(
							"select distinct e.masterDepartmentTbl.deptId from EpisodeServiceRenderedTbl e where e.episodeDetailsTbl.episodeId ='"
									+ epid
									+ "' and e.patientDetailsTbl.patientId='"
									+ pid
									+ "' and e.serviceAvail=0 and e.deleteFlag=1")
					.list();
			if (list != null && list.size() > 0) {
				for (int i = 0; i < list.size(); i++) {
					deptId = Integer.parseInt(list.get(i).toString());
					vecDept.add(deptId);
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			// log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return vecDept;
	}

	// Save
	public boolean save(Object bean) {
		
		boolean flag = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			session.save(bean);
			session.getTransaction().commit();
			flag = true;
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return flag;
	}

	// hari update

	public boolean update(Object bean) {
		boolean flag = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			session.merge(bean);
			session.getTransaction().commit();
			flag = true;
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return flag;
	}

	// update Status
	public int updateBedStatus(int bedID, String status) {
		
		int i = 0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			i = (int) session.createQuery(
					"update MasterBedTbl  b set b.currentStatus='" + status
							+ "' where b.bedId=" + bedID + "").executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return i;
	}

	// list
	public ArrayList getDischargeServiceList(String patientId, String episodeId) {
		
		ArrayList<EpisodeServiceRenderedTbl> list = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list = (ArrayList<EpisodeServiceRenderedTbl>) session
					.createQuery(
							"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"
									+ patientId
									+ "' and e.episodeDetailsTbl.episodeId='"
									+ episodeId
									+ "' and e.deleteFlag=1 and e.serviceAvail=1 and e.masterDepartmentTbl.deptId != '1105' and e.masterDepartmentTbl.deptId !='1260' and e.miniAmount=null order by e.masterMaterialGroupSpTbl.materialGroupSpId")
					.list();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}

	public ArrayList getDischargeServiceList1(String patientId, String episodeId) {
		
		ArrayList<EpisodeServiceRenderedTbl> list = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list = (ArrayList<EpisodeServiceRenderedTbl>) session
					.createQuery(
							"from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"
									+ patientId
									+ "' and e.episodeDetailsTbl.episodeId='"
									+ episodeId
									+ "' and e.deleteFlag=1 and e.serviceAvail=1 and e.masterDepartmentTbl.deptId != '1105' and e.masterDepartmentTbl.deptId !='1260' and miniAmount =null order by e.masterMaterialGroupSpTbl.materialGroupSpId")
					.list();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}

	public ArrayList getMedicList(String dismcId) {
		ArrayList arList = new ArrayList();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			arList = (ArrayList) session
					.createQuery(
							"from DischSumNewMedicaTbl dm where dm.dischargeSummaryNewTbl.newDischargeSummaryId='"
									+ dismcId + "' ").list();

		} catch (Exception e) {
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return arList;

	}

	public ArrayList getServiceList(String discId) {
		ArrayList aList = new ArrayList();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			aList = (ArrayList) session
					.createQuery(
							"from DischSummServListTbl d where d.dischargeSummaryNewTbl.newDischargeSummaryId='"
									+ discId + "' ").list();

		} catch (Exception e) {
			session.getTransaction().rollback();
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return aList;

	}

	//Added By Bimal for DischargeSummary PDF
			public String dischargeSummaryPrint(String patientId,String episodeId,String newDischargeSummaryId,String dischargeDesc,HttpServletRequest request,String logoStatus,String dischSummServListId,String dischSumNewMedicaId) {
				
				try{
				DischargeSummaryNewTbl		bean	=	null;
				DischSummServListTbl bean2 = null;
				PatientDetailsTbl	pat		=	null;
				EpisodeDetailsTbl   epi     =   null;
				Session session 	       =	HibernateUtil.getSessionFactory().openSession();
					String	patientName	    =	"";
					String	age				=	"";
					String	gender			=	"";
					String  department 		=	"";
					String	consultingDr	=	"";
					String 	mobile		    =	"";
					String	beds			=	"";
					String	bed1			=	"";
					String	mlcType			=	"";
					String medSugg="";
					String serSugg="";
					byte[] secLvlAuthSig = null;
					Byte digitalFlag = null;
					String serOth="";
					String medOth="";
					byte[] barcode1;
		            String barCodeConvert =null;
		            int deptId2	 =  0;
					try{
						session.beginTransaction();
						TestParameterDAO 			tDao 	= 	new TestParameterDAO();
						epi							=	(EpisodeDetailsTbl)tDao.getPatientDetails("EpisodeDetailsTbl", "episodeId", episodeId);
						if(epi!=null){
							pat		=	epi.getPatientDetailsTbl();
							pat		=	epi.getPatientDetailsTbl();
							if(pat.getFirstName()!=null && !pat.getFirstName().equals("")){
								patientName		=	util.getPatientFullName(pat);
							}
							if(pat.getDob()!=null){
								SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
								age						=	util.convertDatetoAge(sdf1.format(pat.getDob()));
							}
							if(pat.getMasterGenderTbl().getGenderDesc()!=null && !pat.getMasterGenderTbl().getGenderDesc().equals("")){
								gender			=		pat.getMasterGenderTbl().getGenderDesc();
							}
						}
						
						bean		=	(DischargeSummaryNewTbl)session.createQuery("from DischargeSummaryNewTbl disId where disId.newDischargeSummaryId='"+newDischargeSummaryId+"'").setMaxResults(1).uniqueResult();
						
						if(bean!=null){
						bean2       =   (DischSummServListTbl)session.createQuery("from DischSummServListTbl dissl where dissl.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"' and dissl.deleteFlag=0 ").setMaxResults(1).uniqueResult();
						}
						List<DischSumNewMedicaTbl>       listOfSuggMedi=session.createQuery("from DischSumNewMedicaTbl disNMId where disNMId.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"' and disNMId.deleteFlag=0 ").list();
						List<DischSummServListTbl>       listOfSuggServic=session.createQuery("from DischSummServListTbl dissl where dissl.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"' and dissl.deleteFlag=0 ").list();
						//For Others
						
						List<DischSumNewMedicaTbl>       listOfSuggMediOthers=session.createQuery("from DischSumNewMedicaTbl disNMId where disNMId.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"' and disNMId.others!='' and disNMId.others!=null ").list();
						List<DischSummServListTbl>       listOfSuggServicOtherts=session.createQuery("from DischSummServListTbl dissl where dissl.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"' and dissl.others!='' and dissl.others!=null ").list();
						int sno1=1;
						for(DischSumNewMedicaTbl dischSumNewMedicaTbl:listOfSuggMedi){
							if(dischSumNewMedicaTbl!=null && !dischSumNewMedicaTbl.equals("")){
								if(medSugg!=null && !medSugg.equals("")){
									medSugg=medSugg+"\n"+sno1+")"+dischSumNewMedicaTbl.getDrugs()+"("+dischSumNewMedicaTbl.getDosageQuantity()+" Dose "+dischSumNewMedicaTbl.getDuration()+" Time(s) in a day for 1 "+dischSumNewMedicaTbl.getDurationUom()+")";
								}else{
									medSugg=sno1+")"+dischSumNewMedicaTbl.getDrugs()+"("+dischSumNewMedicaTbl.getDosageQuantity()+" Dose "+dischSumNewMedicaTbl.getDuration()+" Time(s) in a day for 1 "+dischSumNewMedicaTbl.getDurationUom()+")";
								}
								sno1++;
							}
						}
						int sno2=1;
						for(DischSummServListTbl dischSummServListTbl:listOfSuggServic){
							if(dischSummServListTbl!=null && !dischSummServListTbl.equals(""))
								if(serSugg!=null && !serSugg.equals("")){
									serSugg=serSugg+"\n"+sno2+")"+new SimpleDateFormat("dd.MM.yyyy").format(dischSummServListTbl.getGeneratedDate())+" - "+dischSummServListTbl.getServiceName();
								}else{
									serSugg=sno2+")"+new SimpleDateFormat("dd.MM.yyyy").format(dischSummServListTbl.getGeneratedDate())+"-"+dischSummServListTbl.getServiceName();
								}
							sno2++;
						}
						
						for(DischSumNewMedicaTbl dischSumNewMedicaTbl:listOfSuggMediOthers){
							if(dischSumNewMedicaTbl!=null && !dischSumNewMedicaTbl.equals("")){
								medOth=dischSumNewMedicaTbl.getOthers()+".";
							}
						}
						
						for(DischSummServListTbl dischSummServListTbl:listOfSuggServicOtherts){
							if(dischSummServListTbl!=null && !dischSummServListTbl.equals("")){
								serOth=dischSummServListTbl.getOthers()+".";
							}
						}
						if(medSugg!=null && !medSugg.equals("")){
							medSugg=medSugg+".";
						}
						if(serSugg!=null && !serSugg.equals("")){
							serSugg=serSugg+".";
						}
						session.getTransaction().commit();
					}catch(Exception e){
						session.getTransaction().rollback();
						util.printStackTraceMessage(e);
						log.error(e);
					}
					finally{
						if(session.isOpen()){
							session.close();
							}
						}
					EpisodeDetailsTbl ed=null;
					if(bean!=null){
						if(epi!=null && epi.getMasterDepartmentTbl()!=null ){
							department = epi.getMasterDepartmentTbl().getDepartmentDesc();
						}
						
						 BookBedTbl book=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epi.getEpisodeId(),"episodeDetailsTbl.status","open");
							if(book!=null){
								 beds = book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
								 bed1 = book.getMasterBedTbl().getBedName();
								 if(bean.getDigitalFlag()!=null && bean.getDigitalFlag()==1 &&  book.getEpisodeDetailsTbl().getEmpDetailsTbl().getDigitalSignature()!=null){
										secLvlAuthSig=book.getEpisodeDetailsTbl().getEmpDetailsTbl().getDigitalSignature();
									}
							}
							//Added MLC 
							SecTriageDtlsErTbl secTriageDtlsErTbl=null;
							String erEpisodeId="";
							
							ed = (EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "patientDetailsTbl.patientId", epi.getPatientDetailsTbl().getPatientId(),"status","close");
							if(ed!=null){
								erEpisodeId=ed.getEpisodeId();
								
							}
							
							
							if(erEpisodeId!=null && erEpisodeId.contains("ER")){
								secTriageDtlsErTbl = (SecTriageDtlsErTbl)util.getObjectWithTwoConditions("SecTriageDtlsErTbl", "episodeDetailsTbl.episodeId",erEpisodeId,"episodeDetailsTbl.status","close");
								if(secTriageDtlsErTbl!=null &&  secTriageDtlsErTbl.getMasterMlcTypeTbl()!=null && secTriageDtlsErTbl.getMasterMlcTypeTbl().getMlcTypeDesc()!=null ){
									mlcType = secTriageDtlsErTbl.getMasterMlcTypeTbl().getMlcTypeDesc();
								}
							}
							
						if(epi.getEmpDetailsTbl().getEmployeeId()==2458){
							consultingDr = "";
						}else{
							consultingDr		=	util.getDoctorFullName(epi.getEmpDetailsTbl());
						}
					}
						if (bean != null && !bean.equals("")) {
							
							if (bean.getPatientDetailsTbl().getMobile() != null) {
								mobile = bean.getPatientDetailsTbl().getMobile();
							}
			
						}
					//pdf code
					com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
					String str 				=	 request.getRealPath("/");
					
					str 					=	 str+"/Prints/DischargeSummary"+newDischargeSummaryId+".pdf";
					PdfWriter.getInstance(document,new FileOutputStream(str));
					document.open();
					//barcode code
					EpisodeDetailsTbl episodeDetailsTbl =(EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "episodeId", episodeId, "patientDetailsTbl.patientId", patientId);
					if(episodeDetailsTbl!=null){
						if(deptId2!=0){
		      				deptId2=episodeDetailsTbl.getMasterDepartmentTbl().getDeptId();
		      				}
					}
					//Added for barcode by srikar
					 //barcode start here 
		                   float[] widthBar={1f};
		                   PdfPTable tableBar = new PdfPTable(widthBar);
		                   tableBar.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		                   tableBar.setWidthPercentage(100);
		                   if(episodeDetailsTbl.getPatientDetailsTbl().getBarcode()!=null && !episodeDetailsTbl.getPatientDetailsTbl().getBarcode().equals("")){			
		       				 barcode1=Base64.encodeBase64(episodeDetailsTbl.getPatientDetailsTbl().getBarcode());
		                        barCodeConvert = new String(barcode1); 
		                    byte[] imgCodeDecode = Base64.decodeBase64(barCodeConvert.getBytes()); 
		                   Image barCodeImage =Image.getInstance(imgCodeDecode);
		                   barCodeImage.scaleToFit(150, 100);
		                   PdfPCell  tableBar1  =new PdfPCell(barCodeImage);
		                   tableBar1.setFixedHeight(25);
		   				tableBar1.setPaddingTop(2);
		   				tableBar1.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		   				tableBar1.disableBorderSide(Rectangle.BOX);
		   				tableBar.addCell(tableBar1);
		                PdfPCell  tableBar2  =new PdfPCell(new Paragraph(patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		                tableBar2.disableBorderSide(Rectangle.BOX);
		   				tableBar2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		   				tableBar2.setPaddingTop(0);
		   				tableBar2.setPaddingRight(60);
		   				tableBar.addCell(tableBar2);
		                }
		                  // document.add(tableBar);
		               //barcode end here
					
						// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
				      
				        if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")){
				        	document.add(new Paragraph("\n"));
				        	document.add(new Paragraph("\n"));
				        	document.add(new Paragraph("\n"));
				        }else{
				        	Image qrimgH;
				        	int dept=1525;
						 	if(deptId2 == dept ) {    
						 		qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
				            }else{
				            	qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
						    }
							qrimgH.scaleToFit(490, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
							PdfPCell n11HHImg = new PdfPCell();
					    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
					    	n11HHImg.setFixedHeight(95f);
					    	n11HHImg.addElement(qrimgH);
					    	
					    	
							
					    	 Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
								pa.setAlignment(Element.ALIGN_CENTER);
								
								
								Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
								pa11.setAlignment(Element.ALIGN_CENTER);
								
								Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
								pa12.setAlignment(Element.ALIGN_CENTER);
								Paragraph pa13 = new Paragraph(util.getPhoneNo(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
								pa13.setAlignment(Element.ALIGN_CENTER);
								
							
							PdfPCell n1M1 	= 	new PdfPCell();
							n1M1.setBorder(PdfPCell.NO_BORDER);
							n1M1.addElement(pa);	
							n1M1.addElement(pa11);	
							n1M1.addElement(pa12);
							n1M1.addElement(pa13);
							//tableH.addCell(n1M1);
							tableH.addCell(n11HHImg);
							
						    document.add(tableH);
						    document.add(tableBar);
				        }
						
						float[] hwidths={1f};
				        PdfPTable htable = new PdfPTable(hwidths);
				        htable.getDefaultCell().setBorder(0);
				        htable.getDefaultCell().setBorderWidth(0f);
				        htable.setWidthPercentage(100);
						
						
						float[] widths={0.28f,0.35f,0.25f,0.35f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(Rectangle.BOX);
						
						PdfPCell  a1 = new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  a2 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  a3 = new PdfPCell(new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  a4 = new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						a1.setPaddingTop(1);
						a1.disableBorderSide(Rectangle.BOX);
						a2.disableBorderSide(Rectangle.BOX);
						a3.disableBorderSide(Rectangle.BOX);
						a4.disableBorderSide(Rectangle.BOX);
						
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						
						PdfPCell  b1 = new PdfPCell(new Paragraph("Age/Gender :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  b2 = new PdfPCell(new Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  b3 = new PdfPCell(new Paragraph("Episode ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  b4 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						
						b1.disableBorderSide(Rectangle.BOX);
						b2.disableBorderSide(Rectangle.BOX);
						b3.disableBorderSide(Rectangle.BOX);
						b4.disableBorderSide(Rectangle.BOX);
						
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						
						PdfPCell  c1 = new PdfPCell(new Paragraph("Speciality :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  c2 = new PdfPCell(new Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  c3 = new PdfPCell(new Paragraph("Attending Doctor:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  c4 = new PdfPCell(new Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						
						c1.disableBorderSide(Rectangle.BOX);
						c2.disableBorderSide(Rectangle.BOX);
						c3.disableBorderSide(Rectangle.BOX);
						c4.disableBorderSide(Rectangle.BOX);
						
						table.addCell(c1);
						table.addCell(c2);
						table.addCell(c3);
						table.addCell(c4);
						
						Date generatedTime = null;
						if(bean!=null && bean.getEpisodeDetailsTbl()!=null && bean.getEpisodeDetailsTbl().getGeneratedTime()!=null){
							generatedTime = bean.getEpisodeDetailsTbl().getGeneratedTime();
							
						}
						SimpleDateFormat sdfWithAmPm = new SimpleDateFormat("dd-MM-yyyy hh.mm aa");
						
						PdfPCell  d1 = new PdfPCell(new Paragraph("Addimission Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  d2 = new PdfPCell(new Paragraph(""));
						 if(generatedTime!=null && !generatedTime.equals("")){
							 	d2 = new PdfPCell(new Paragraph(""+sdfWithAmPm.format(bean.getEpisodeDetailsTbl().getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							 	
                        }
						PdfPCell  d3 = new PdfPCell(new Paragraph("Discharge Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  d4 = new PdfPCell(new Paragraph(""));
						MedicalDischargeDetailsTbl med=(MedicalDischargeDetailsTbl)util.getObjectWithTwoConditions("MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", bean.getEpisodeDetailsTbl().getEpisodeId(), "cancelFlag", "0");
						if(med!=null){
							if(med.getGeneratedTime()!=null){
								 d4 = new PdfPCell(new Paragraph(""+sdfWithAmPm.format(med.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
							}
						}
						
						d1.disableBorderSide(Rectangle.BOX);
						d2.disableBorderSide(Rectangle.BOX);
						d3.disableBorderSide(Rectangle.BOX);
						d4.disableBorderSide(Rectangle.BOX);
						
						table.addCell(d1);
						table.addCell(d2);
						table.addCell(d3);
						table.addCell(d4);
						
						PdfPCell  e1 = new PdfPCell(new Paragraph("Bed No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph(""+beds+"/"+bed1,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("MLC No:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph(""+mlcType,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						e1.setPaddingBottom(10);
						e1.disableBorderSide(Rectangle.BOX);
						e2.disableBorderSide(Rectangle.BOX);
						e3.disableBorderSide(Rectangle.BOX);
						e4.disableBorderSide(Rectangle.BOX);
						
						table.addCell(e1);
						table.addCell(e2);
						table.addCell(e3);
						table.addCell(e4);
						
						PdfPCell  g1 = new PdfPCell(new Paragraph("Mobile No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
						PdfPCell  g2 = new PdfPCell(new Paragraph(""+mobile,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK)));
						
						g1.disableBorderSide(Rectangle.BOX);
						g2.disableBorderSide(Rectangle.BOX);
						
						table.addCell(g1);
						table.addCell(g2);
						
						
						PdfPCell p1	=	new PdfPCell(table);
						p1.setPaddingTop(10);
						p1.setPaddingBottom(10);
						p1.setBorderWidth(1f);
						p1.setLeading(0f, 0f);
						htable.addCell(p1);
						
						
						 document.add(htable);
						 if (bean != null && !bean.equals("")) {

								if (bean.getDigitalFlag() != null && !bean.getDigitalFlag().equals("")) {
									digitalFlag = bean.getDigitalFlag();
								}
	}
						 
						 if ( digitalFlag == 1) {
						 Paragraph pForm			=	new Paragraph("DISCHARGE SUMMARY" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
						 pForm.setAlignment(Paragraph.ALIGN_CENTER);
							document.add(pForm);
						 }else{
							 
							 Paragraph pForm			=	new Paragraph("DRAFT DISCHARGE SUMMARY" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,20,Font.BOLD,Color.BLACK));
							 pForm.setAlignment(Paragraph.ALIGN_CENTER);
								document.add(pForm);
						 }
							
							document.add(new Paragraph("_________________________________________________________________________"));
							 document.add(new Paragraph("\n"));
							String finaldig         	       ="";
							String icsdesc 			      	   ="";
							String complaintadmin		       ="";
							String pastHistory 			       ="";
							String historyOfAllergy		       ="";
							String physicaladmin		       ="";
							String  tempbaseresult             ="";
							String  inHospCourse               ="";
							String  procudure                  ="";
							String  refDoctors                 ="";
							String  transfusion                ="";
							String  operativeNotedetailImpl    ="";
							String  damaDischarge              ="";
							String 	dietSpecified              ="";
							String  review                     ="";
							String  serviceName                ="";
							String  generatedBy                ="";
							
						if (bean != null && !bean.equals("")) {
							if (bean.getFinalDignosisDesc() != null && !bean.getFinalDignosisDesc().equals("")) {
								finaldig = bean.getFinalDignosisDesc();
							}
							if (bean.getIcdDesc() != null && !bean.getIcdDesc().equals("")) {
								icsdesc = bean.getIcdDesc();
							}
							
							if (bean.getChiefComplaintDesc() != null
									&& !bean.getChiefComplaintDesc().equals("")) {
								complaintadmin = bean.getChiefComplaintDesc();
							}
							if (bean.getPastHistoryDesc() != null
									&& !bean.getPastHistoryDesc().equals("")) {
								pastHistory = bean.getPastHistoryDesc();
							}
							if (bean.getHisAllergyDesc() != null
									&& !bean.getHisAllergyDesc().equals("")) {
								historyOfAllergy = bean.getHisAllergyDesc();
							}
							if (bean.getPhysicaladmin() != null
									&& !bean.getPhysicaladmin().equals("")) {
								physicaladmin = bean.getPhysicaladmin();
							}
							if (bean.getTempBasedDesc() != null
									&& !bean.getTempBasedDesc().equals("")) {
								tempbaseresult = bean.getTempBasedDesc();
							}
							if (bean.getInHospCourse() != null
									&& !bean.getInHospCourse().equals("")) {
								inHospCourse = bean.getInHospCourse();
							}
							if (bean.getProcDesc() != null
									&& !bean.getProcDesc().equals("")) {
								procudure = bean.getProcDesc();
							}
							if (bean.getRefDoctors() != null
									&& !bean.getRefDoctors().equals("")) {
								refDoctors = bean.getRefDoctors();
							}
							if (bean.getTransfusion() != null
									&& !bean.getTransfusion().equals("")) {
								transfusion = bean.getTransfusion();
							}
							if (bean.getOperativeNoteDesc() != null
									&& !bean.getOperativeNoteDesc().equals("")) {
								operativeNotedetailImpl = bean.getOperativeNoteDesc();
							}
							if (bean.getDamaDischarge() != null
									&& !bean.getDamaDischarge().equals("")) {
								damaDischarge = bean.getDamaDischarge();
							}
							if (bean.getDietSpecified() != null
									&& !bean.getDietSpecified().equals("")) {
								dietSpecified = bean.getDietSpecified();
							}
							if (bean.getReview() != null && !bean.getReview().equals("")) {
								review = bean.getReview();
							}
							if (bean.getGeneratedBy() != null
									&& !bean.getGeneratedBy().equals("")) {
								generatedBy = bean.getGeneratedBy();
							}
						}
					if (bean2 != null && !bean.equals("")) {
						if (bean2.getServiceGroup() != null && !bean2.getServiceGroup().equals("")) {
						}
						if (bean2.getServiceName() != null && !bean2.getServiceName().equals("")) {
							serviceName = bean2.getServiceName();
							if(serviceName==null || serviceName.equalsIgnoreCase("null") || serviceName.equals("null")){
								serviceName="";
							}
						}
						
					}
					String ServiceData="";
                    String medicationData="";
                    List<EpisodeServiceRenderedTbl> esrtForServices                                                  = util.getListObjectWithThreeConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", episodeId, "masterMaterialGroupSpTbl.materialGroupSpId", "29","dsNoteFlag","0");
                    List<EpisodeServiceRenderedTbl>esrtForMedications                                                  = util.getListObjectWithThreeConditions("EpisodeServiceRenderedTbl", "episodeDetailsTbl.episodeId", episodeId, "masterMaterialGroupSpTbl.materialGroupSpId", "166","dsNoteFlag","0");
                    int sno3=1;
                    for(EpisodeServiceRenderedTbl episodeServiceRenderedTblServices : esrtForServices){
                            if(episodeServiceRenderedTblServices!=null && !episodeServiceRenderedTblServices.equals("")){
                            	LabResultMcTbl manualresult		=	(LabResultMcTbl)util.getObjectWithOneResult("LabResultMcTbl", "episodeServiceRenderedTbl.serviceRenderedId", episodeServiceRenderedTblServices.getServiceRenderedId().toString(),0, 0);
								String resultT="",serviceCode="",units="";
								if(manualresult!=null ){
									resultT=manualresult.getMasterTestParametersTbl().getResultType();
								}
								if(resultT!=null && resultT.equalsIgnoreCase("Value") || resultT.equalsIgnoreCase("text")){
									serviceCode= manualresult.getManualResult();
									if(manualresult.getMasterTestParametersTbl()!=null && manualresult.getMasterTestParametersTbl().getMasterUomSpTbl()!=null){
										units=" "+manualresult.getMasterTestParametersTbl().getMasterUomSpTbl().getUomSpDesc();
									}else if(manualresult.getMasterTestTbl()!=null && manualresult.getMasterTestTbl().getMasterUomSpTbl()!=null){
										units=" "+manualresult.getMasterTestTbl().getMasterUomSpTbl().getUomSpDesc();
									}
								}
                                    if(ServiceData!=null && !ServiceData.equals("")){
                                    	if(serviceCode!=null && !serviceCode.trim().equalsIgnoreCase(""))
                                    		ServiceData=ServiceData+"\n"+sno3+")"+new SimpleDateFormat("dd.MM.yyyy").format(episodeServiceRenderedTblServices.getGeneratedDate())+" - "+episodeServiceRenderedTblServices.getServiceAlias()+" - "+serviceCode+units;
                                    	else
                                    		ServiceData=ServiceData+"\n"+sno3+")"+new SimpleDateFormat("dd.MM.yyyy").format(episodeServiceRenderedTblServices.getGeneratedDate())+" - "+episodeServiceRenderedTblServices.getServiceAlias();
                                    }else{
                                    	if(serviceCode!=null && !serviceCode.trim().equalsIgnoreCase(""))
                                    		ServiceData=sno3+")"+new SimpleDateFormat("dd.MM.yyyy").format(episodeServiceRenderedTblServices.getGeneratedDate())+" - "+episodeServiceRenderedTblServices.getServiceAlias()+" - "+serviceCode+units;
                                    	else	
                                    		ServiceData=sno3+")"+new SimpleDateFormat("dd.MM.yyyy").format(episodeServiceRenderedTblServices.getGeneratedDate())+" - "+episodeServiceRenderedTblServices.getServiceAlias();
                                    }
                                  sno3++;
                            }
                    }
                    int sno4=1;
                    for(EpisodeServiceRenderedTbl episodeServiceRenderedTblMedications : esrtForMedications){
                            if(episodeServiceRenderedTblMedications!=null && !episodeServiceRenderedTblMedications.equals("")){
                            	if(medicationData!=null && !medicationData.equals("")){
                            		medicationData=medicationData+"\n"+sno4+")"+new SimpleDateFormat("dd.MM.yyyy").format(episodeServiceRenderedTblMedications.getGeneratedDate())+" - "+episodeServiceRenderedTblMedications.getMsMatServiceHeaderSpTbl().getMaterialDesc();
                            	}else{
                            		medicationData=sno4+")"+new SimpleDateFormat("dd.MM.yyyy").format(episodeServiceRenderedTblMedications.getGeneratedDate())+" - "+episodeServiceRenderedTblMedications.getMsMatServiceHeaderSpTbl().getMaterialDesc();
                            	}
                            	sno4++;
                            }
                    }
                    if(ServiceData!=null && !ServiceData.equals("")){
                    	ServiceData=ServiceData+".";
					}
					if(medicationData!=null && !medicationData.equals("")){
						medicationData=medicationData+"."; //inside dot removed
					}
		        float[] widthss={0.38f,0.05f,0.57f};
				PdfPTable table1 = new PdfPTable(widthss);
				table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				table1.setWidthPercentage(100);
				
				Paragraph dot			    =	new Paragraph(":",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
				
				if(finaldig!=null && !finaldig.trim().equals("")){
					finaldig=finaldig.toUpperCase();
				}
				
		        Paragraph pForm1			=	new Paragraph("FINAL DIAGNOSIS ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        pForm1.setAlignment(Paragraph.ALIGN_LEFT);
		        Paragraph sd1			    =	new Paragraph(""+ finaldig,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        sd1.setAlignment(Paragraph.ALIGN_RIGHT);
		        
		        
		        if(icsdesc!=null && !icsdesc.trim().equals("")){
		        	icsdesc=icsdesc.toUpperCase();
				}
		        
		        Paragraph pForm2			=	new Paragraph("ICD DESCRIPTION " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd2				=	new Paragraph(""+ icsdesc,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm2.setAlignment(Paragraph.ALIGN_LEFT);
		       
		        if(complaintadmin!=null && !complaintadmin.trim().equals("")){
		        	complaintadmin=complaintadmin.toUpperCase();
				}
		        
		        Paragraph pForm3			=	new Paragraph("COMPLAINT AT THE TIME OF ADMISSION" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd3				=	new Paragraph(""+complaintadmin ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm3.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(pastHistory!=null && !pastHistory.trim().equals("")){
		        	pastHistory=pastHistory.toUpperCase();
				}
		        
		        Paragraph pForm4			=	new Paragraph("PAST HISTORY " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd4				=	new Paragraph(""+pastHistory ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm4.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(historyOfAllergy!=null && !historyOfAllergy.trim().equals("")){
		        	historyOfAllergy=historyOfAllergy.toUpperCase();
				}
		        
		        Paragraph pForm5			=	new Paragraph("HISTORY OF ALLERGY" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd5				=	new Paragraph(""+ historyOfAllergy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm5.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(physicaladmin!=null && !physicaladmin.trim().equals("")){
		        	physicaladmin=physicaladmin.toUpperCase();
				}
		        
		        Paragraph pForm6			=	new Paragraph("PHYSICAL FINDING AT THE TIME OF ADMISSION" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd6				=	new Paragraph(""+physicaladmin ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm6.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(tempbaseresult!=null && !tempbaseresult.trim().equals("")){
		        	tempbaseresult=tempbaseresult.toUpperCase();
				}
		        
		        Paragraph pForm7			=	new Paragraph("TREATMENT AND INVESTIGATIONS DONE" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd7			=	new Paragraph(""+ tempbaseresult ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm7.setAlignment(Paragraph.ALIGN_LEFT);
		       
		        if(inHospCourse!=null && !inHospCourse.trim().equals("")){
		        	inHospCourse=inHospCourse.toUpperCase();
				}
		        
		        Paragraph pForm8			=	new Paragraph("IN HOSPITAL COURSE" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd8				=	new Paragraph(""+ inHospCourse ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm8.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(procudure!=null && !procudure.trim().equals("")){
		        	procudure=procudure.toUpperCase();
				}
		        
		        Paragraph pForm9			=	new Paragraph("PROCEDURE" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd9			=	new Paragraph(""+ procudure ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm9.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(refDoctors!=null && !refDoctors.trim().equals("")){
		        	refDoctors=refDoctors.toUpperCase();
				}
		        
		        Paragraph pForm10			=	new Paragraph("REFFERED TO DOCTOR(S)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd10				=	new Paragraph(""+ refDoctors ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm10.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(transfusion!=null && !transfusion.trim().equals("")){
		        	transfusion=transfusion.toUpperCase();
				}
		        
		        Paragraph pForm11			=	new Paragraph("TRANSFUSSION " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd11				=	new Paragraph(""+ transfusion ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm11.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(operativeNotedetailImpl!=null && !operativeNotedetailImpl.trim().equals("")){
		        	operativeNotedetailImpl=operativeNotedetailImpl.toUpperCase();
				}
		        
		        Paragraph pForm12			=	new Paragraph("OPERATIVE NOTES WITH DATE & DETAILS OF IMPLANTS:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd12				=	new Paragraph(""+ operativeNotedetailImpl ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm12.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(damaDischarge!=null && !damaDischarge.trim().equals("")){
		        	damaDischarge=damaDischarge.toUpperCase();
				}
		        
		        Paragraph pForm13			=	new Paragraph("CONDITION AT THE TIME OF DISCHARGE " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd13			    =	new Paragraph(""+ damaDischarge ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm13.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(dietSpecified!=null && !dietSpecified.trim().equals("")){
		        	dietSpecified=dietSpecified.toUpperCase();
				}
		        
		        Paragraph pForm14			=	new Paragraph("DIET SPECFIED " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd14			    =	new Paragraph(""+ dietSpecified ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm14.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(review!=null && !review.trim().equals("")){
		        	review=review.toUpperCase();
				}
		        
		        Paragraph pForm15			=	new Paragraph("REVIEW " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd15				=	new Paragraph(""+ review,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm15.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(medicationData!=null && !medicationData.trim().equals("")){
		        	medicationData=medicationData.toUpperCase();
				}
		        
		      //applied medicines
		        Paragraph pForm161			=	new Paragraph("APPLIED MEDICINES " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd161				=	new Paragraph(""+ medicationData,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm161.setAlignment(Paragraph.ALIGN_LEFT);
		       
		        if(ServiceData!=null && !ServiceData.trim().equals("")){
		        	ServiceData=ServiceData.toUpperCase();
				}
		        
		        Paragraph pForm171			=	new Paragraph("APPLIED INVESTIGATIONS " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd171				=	new Paragraph(""+ ServiceData,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm171.setAlignment(Paragraph.ALIGN_LEFT);
		       
		        if(medSugg!=null && !medSugg.trim().equals("")){
		        	medSugg=medSugg.toUpperCase();
				}
		        
		        Paragraph pForm16			=	new Paragraph("SUGGESTED MEDICINES " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd16				=	new Paragraph(""+ medSugg,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm16.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(medOth!=null && !medOth.trim().equals("")){
		        	medOth=medOth.toUpperCase();
				}
		        
		        Paragraph pForm16o			=	new Paragraph("OTHER SUGGESTED MEDICINES" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd16o				=	new Paragraph(""+ medOth,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm16o.setAlignment(Paragraph.ALIGN_LEFT);
		       
		        if(serSugg!=null && !serSugg.trim().equals("")){
		        	serSugg=serSugg.toUpperCase();
				}
		        
		        Paragraph pForm17			=	new Paragraph("SUGGESTED INVESTIGATIONS " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd17				=	new Paragraph(""+ serSugg,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm17.setAlignment(Paragraph.ALIGN_LEFT);
		        
		        if(serOth!=null && !serOth.trim().equals("")){
		        	serOth=serOth.toUpperCase();
				}
		        
		        Paragraph pForm17o			=	new Paragraph("OTHER SUGGESTED INVESTIGATIONS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd17o				=	new Paragraph(""+ serOth,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm17o.setAlignment(Paragraph.ALIGN_LEFT);
		      
		        if(generatedBy!=null && !generatedBy.trim().equals("")){
		        	generatedBy=generatedBy.toUpperCase();
				}
		        
		        Paragraph pForm18			=	new Paragraph("PREPARED BY INFO " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
		        Paragraph sd18				=	new Paragraph(""+  generatedBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
		        pForm18.setAlignment(Paragraph.ALIGN_LEFT);
		        if(finaldig!=null && !finaldig.equals("")){
							table1.addCell(pForm1); 
							table1.addCell(dot);
							table1.addCell(sd1);
		        }
		        if(icsdesc!=null && !icsdesc.equals("")){
							table1.addCell(pForm2);
							table1.addCell(dot);
							table1.addCell(sd2);
		        }
		        if(complaintadmin!=null && !complaintadmin.equals("")){
							table1.addCell(pForm3);
							table1.addCell(dot);
							table1.addCell(sd3);
		        }
		        if(pastHistory!=null && !pastHistory.equals("")){
							table1.addCell(pForm4);
							table1.addCell(dot);
							table1.addCell(sd4);
		        }
		        if(historyOfAllergy!=null && !historyOfAllergy.equals("")){
							table1.addCell(pForm5);
							table1.addCell(dot);
							table1.addCell(sd5);
		        }
		        if(physicaladmin!=null && !physicaladmin.equals("")){
							table1.addCell(pForm6);
							table1.addCell(dot);
							table1.addCell(sd6);
		        }
		        if(tempbaseresult!=null && !tempbaseresult.equals("")){
							table1.addCell(pForm7);
							table1.addCell(dot);
							table1.addCell(sd7);
		        }
		        if(inHospCourse!=null && !inHospCourse.equals("")){
							table1.addCell(pForm8);
							table1.addCell(dot);
							table1.addCell(sd8);
		        }
		        if(procudure!=null && !procudure.equals("")){
							table1.addCell(pForm9);
							table1.addCell(dot);
							table1.addCell(sd9);
		        }
		        if(refDoctors!=null && !refDoctors.equals("")){
							table1.addCell(pForm10);
							table1.addCell(dot);
							table1.addCell(sd10);
		        }
		        if(transfusion!=null && !transfusion.equals("")){
							table1.addCell(pForm11);
							table1.addCell(dot);
							table1.addCell(sd11);
		        }
		        if(operativeNotedetailImpl!=null && !operativeNotedetailImpl.equals("")){
							table1.addCell(pForm12);
							table1.addCell(dot);
							table1.addCell(sd12);
		        }
		        if(damaDischarge!=null && !damaDischarge.equals("")){
							table1.addCell(pForm13);
							table1.addCell(dot);
							table1.addCell(sd13);
		        }
		        if(dietSpecified!=null && !dietSpecified.equals("")){
							table1.addCell(pForm14);
							table1.addCell(dot);
							table1.addCell(sd14);
		        }
		        if(review!=null && !review.equals("")){
							table1.addCell(pForm15);
							table1.addCell(dot);
							table1.addCell(sd15);
		        }
		        if(medicationData!=null && !medicationData.equals("")){	
					table1.addCell(pForm161);
					table1.addCell(dot);
					table1.addCell(sd161);
		        }
		        if(ServiceData!=null && !ServiceData.equals("")){
							table1.addCell(pForm171);
							table1.addCell(dot);
							table1.addCell(sd171);
		        }
		        if(medSugg!=null && !medSugg.equals("")){
							table1.addCell(pForm16);
							table1.addCell(dot);
							table1.addCell(sd16);
		        }
		        if(medOth!=null && !medOth.equals("")){
					table1.addCell(pForm16o);
					table1.addCell(dot);
					table1.addCell(sd16o);
		        }
		        if(serSugg!=null && !serSugg.equals("")){
							table1.addCell(pForm17);
							table1.addCell(dot);
							table1.addCell(sd17);
		        }
		        if(serOth!=null && !serOth.equals("")){
					table1.addCell(pForm17o);
					table1.addCell(dot);
					table1.addCell(sd17o);
		        }
		        
		        if(generatedBy!=null && !generatedBy.equals("")){
							table1.addCell(pForm18);
							table1.addCell(dot);
							table1.addCell(sd18);
		        }
							
							document.add(table1);
							
							 float[] widthsDR3={0.25f};
							 PdfPTable table2 = new PdfPTable(widthsDR3);
								 table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								 table2.setWidthPercentage(100);
								 
								 
								 float[] widthsDR1 = { 1f};
									PdfPTable table41 = new PdfPTable(widthsDR1);
									table41.getDefaultCell().setBorder(
											PdfPCell.NO_BORDER);
									table41.setWidthPercentage(100);
									if (secLvlAuthSig != null
											&& secLvlAuthSig.length > 0) {

										Image qrimg = Image
												.getInstance(secLvlAuthSig);
										qrimg.scaleToFit(80, 70);
										qrimg.setAlignment(Image.ALIGN_LEFT);
										PdfPCell n11HHImg = new PdfPCell();
										n11HHImg.setBorder(PdfPCell.NO_BORDER);
										n11HHImg.setFixedHeight(85f);
										n11HHImg.addElement(qrimg);
										n11HHImg.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
										table41.addCell(n11HHImg);
									} else {
										table41.addCell("");
									}
								 
								 
								 
								 
								 
								 Paragraph f		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph g		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								
								 
								 document.add(new Paragraph("\n"));
								 document.add(table2);
								 table2.addCell(f);
								 table2.addCell(g);
								 Paragraph abc1			=	new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph abc2			=	new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph abc3			=	new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph abc12		=	new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph abc22		=	new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 table2.addCell(abc1);
								 table2.addCell(abc2);
								 table2.addCell(abc1);
								 table2.addCell(abc2);
								 table2.addCell(abc3);
								 table2.addCell(abc12);
								 table2.addCell(abc22);
								 
								 //Signatuer code start here 
								 float[] widthSign3={0.30f,0.30f,0.30f,0.30f,0.30f};
								 PdfPTable tableSign = new PdfPTable(widthSign3);
								 tableSign.getDefaultCell().setBorder(PdfPCell.BOX);
								 tableSign.setWidthPercentage(100);
								 PdfPCell  sign6 =	new PdfPCell(new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								 PdfPCell  sign7 =	new PdfPCell(new Paragraph("  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								 PdfPCell  sign8 =	new PdfPCell(new Paragraph("  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								 PdfPCell  sign9 =	new PdfPCell(new Paragraph("  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								 PdfPCell  sign10 =	new PdfPCell(new Paragraph("  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								 
								 sign8.addElement(table41);
								
								 PdfPCell  sign1 =	new PdfPCell(new Paragraph(" Sign of Relative/Patient",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								 PdfPCell  sign2 =	new PdfPCell(new Paragraph("  Relation with Patient",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								 PdfPCell  sign3 =	new PdfPCell(new Paragraph(" Signature of Consultant ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								 PdfPCell  sign4 =	new PdfPCell(new Paragraph("  Signature of Registar/Medical officer ",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
								 PdfPCell  sign5 =	new PdfPCell(new Paragraph("  Signature of MS/AMS",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
									 
								
									 tableSign.addCell(sign6);
									 tableSign.addCell(sign7);
									 tableSign.addCell(sign8);
									 tableSign.addCell(sign9);
									 tableSign.addCell(sign10);
									 
									 tableSign.addCell(sign1);
									 tableSign.addCell(sign2);
									 tableSign.addCell(sign3);
									 tableSign.addCell(sign4);
									 tableSign.addCell(sign5);
									 
									 document.add(tableSign);
									 
									 
								//Signatuer code end here 
								 
								Paragraph pFormaa1		=	new Paragraph("For Review and OPD Booking please contact(030)-40-500-900/9831639000 ."  ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
								Paragraph pFormaa2		=	new Paragraph("(Please report to your treating doctors or "+util.getHospitalFullName()+" Emergency at (030)-40-500-500  in case  of any  emergency/SOS/the below mentioned  situation/s)." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
								Paragraph pFormaa3		=	new Paragraph("i)Fever of 101 Degree F. ii) Onset of new pain or worsening of previous pain. iii) Vomiting. iv)Breathing difficulty. v) Altered level of consciousness. vi)Worsening of any symptoms. vii)Other significant concerns. " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
								Paragraph pFormaa4		=	new Paragraph("Notes :- OD-Once Daily,BD-Twice Daily,TID-Thrice Daily,QID- Four Times Daily, AC-Before Meals,HS- Bedtime,PC- After meals." ,FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK));
									document.add(pFormaa1);
									document.add(pFormaa2);
									document.add(pFormaa3);
									document.add(pFormaa4);
						document.close();
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return newDischargeSummaryId;
		}

	// getting for pat details tbl
	public Object getPatientDetails(String tblName, String columnName, String id) {
		Object obj = null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer(" from " + tblName + " c");
			if (columnName != null && !columnName.equals("") && id != null
					&& !id.equals("")) {
				queryBuf.append(" where c." + columnName + "='" + id + "'");
			}
			String hqlQuery = queryBuf.toString();
			obj = session.createQuery(hqlQuery).setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();// added
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return obj;
	}
			//Added By Bimal for TransferNote PDF
			public String transferNotePrint(String patientId,String episodeId,String newDischargeSummaryId,String dischargeDesc,HttpServletRequest request,String logoStatus,String dischSummServListId,String dischSumNewMedicaId) {
				
				try{
				DischargeSummaryNewTbl		bean	=	null;
				DischSumNewMedicaTbl bean3 = null;
				DischSummServListTbl bean2 = null;
				PatientDetailsTbl	pat		=	null;
				EpisodeDetailsTbl   epi     =   null;
				MedicalDischargeDetailsTbl bean4=null;
				Session session 	       =	HibernateUtil.getSessionFactory().openSession();
					String	patientName	    =	"";
					String	age				=	"";
					String	gender			=	"";
					String  department 		=	"";
					String	consultingDr	=	"";
					String 	mobile		    =	"";
					String	beds			=	"";
					String	bed1			=	"";
					String	mlcType			=	"";
					
					try{
						session.beginTransaction();
						TestParameterDAO 			tDao 	= 	new TestParameterDAO();
						epi							=	(EpisodeDetailsTbl)tDao.getPatientDetails("EpisodeDetailsTbl", "episodeId", episodeId);
						if(epi!=null){
							pat		=	epi.getPatientDetailsTbl();
							if(pat.getFirstName()!=null && !pat.getFirstName().equals("")){
								patientName		=	util.getPatientFullName(pat);
							}
							if(pat.getDob()!=null){
								SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
								age						=	util.convertDatetoAge(sdf1.format(pat.getDob()));
							}
							if(pat.getMasterGenderTbl().getGenderDesc()!=null && !pat.getMasterGenderTbl().getGenderDesc().equals("")){
								gender			=		pat.getMasterGenderTbl().getGenderDesc();
							}
							
						}
						bean		=	(DischargeSummaryNewTbl)session.createQuery("from DischargeSummaryNewTbl disId where disId.newDischargeSummaryId='"+newDischargeSummaryId+"'").setMaxResults(1).uniqueResult();
						if(bean!=null){
							bean3       =   (DischSumNewMedicaTbl)session.createQuery("from DischSumNewMedicaTbl disNMId where disNMId.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"'").setMaxResults(1).uniqueResult();
							bean2       =   (DischSummServListTbl)session.createQuery("from DischSummServListTbl dissl where dissl.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"'").setMaxResults(1).uniqueResult();
							}
						bean4       =   (MedicalDischargeDetailsTbl)session.createQuery("from MedicalDischargeDetailsTbl mdcl where mdcl.episodeDetailsTbl.episodeId='"+episodeId+"'").setMaxResults(1).uniqueResult();
						session.getTransaction().commit();
					}catch(Exception e){
						session.getTransaction().rollback();
						util.printStackTraceMessage(e);
						log.error(e);
					}
					finally{
						if(session.isOpen()){
							session.close();
							}
						}
					EpisodeDetailsTbl ed=null;
						if(epi!=null && epi.getMasterDepartmentTbl()!=null ){
							department = epi.getMasterDepartmentTbl().getDepartmentDesc();
						}
						 BookBedTbl book=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epi.getEpisodeId(),"episodeDetailsTbl.status","open");
							if(book!=null){
								 beds = book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
								bed1 = book.getMasterBedTbl().getBedName();
							}
							//Added MLC 
							SecTriageDtlsErTbl secTriageDtlsErTbl=null;
							String erEpisodeId="";
							ed = (EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "patientDetailsTbl.patientId", epi.getPatientDetailsTbl().getPatientId(),"status","close");
							if(ed!=null){
								erEpisodeId=ed.getEpisodeId();
							}
							if(erEpisodeId!=null && erEpisodeId.contains("ER")){
								secTriageDtlsErTbl = (SecTriageDtlsErTbl)util.getObjectWithTwoConditions("SecTriageDtlsErTbl", "episodeDetailsTbl.episodeId",erEpisodeId,"episodeDetailsTbl.status","close");
								if(secTriageDtlsErTbl!=null){
									mlcType = secTriageDtlsErTbl.getMasterMlcTypeTbl().getMlcTypeDesc();
								}
							}
						
					if(epi.getEmpDetailsTbl().getEmployeeId()==2458){
						consultingDr = "";
					}else{
						consultingDr		=	util.getDoctorFullName(epi.getEmpDetailsTbl());
					}
				
				if (bean != null && !bean.equals("")) {
					if (bean.getPatientDetailsTbl().getMobile() != null) {
						mobile = bean.getPatientDetailsTbl().getMobile();
					}
				}
					//pdf code
					com.lowagie.text.Document document 		=	new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
					String str 				=	 request.getRealPath("/");
					
					str 					=	 str+"/Prints/DischargeSummary"+newDischargeSummaryId+".pdf";
					PdfWriter.getInstance(document,new FileOutputStream(str));
					document.open();
					document.add(new Paragraph("\n"));
					
						// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
				        if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")){
				        	document.add(new Paragraph("\n"));
				        	document.add(new Paragraph("\n"));
				        	document.add(new Paragraph("\n"));
				        }else{
				        	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
							
							Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
							pa.setAlignment(Element.ALIGN_CENTER);
							
							Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa11.setAlignment(Element.ALIGN_CENTER);
							
							Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa12.setAlignment(Element.ALIGN_CENTER);
							
							PdfPCell n1M1 	= 	new PdfPCell();
							n1M1.setBorder(PdfPCell.NO_BORDER);
							n1M1.addElement(pa);	
							n1M1.addElement(pa11);	
							n1M1.addElement(pa12);
							//tableH.addCell(n1M1);
							PdfPCell n11HHImg1 = new PdfPCell();
					    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
							tableH.addCell(n11HHImg1);
						    document.add(tableH);
						    document.add(new Paragraph("\n"));
				        }
				        document.add(new Paragraph("\n"));
						float[] widths={0.28f,0.38f,0.25f,0.38f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table.setWidthPercentage(100);
						PdfPCell  a1 = new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  a2 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  a3 = new PdfPCell(new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  a4 = new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b1 = new PdfPCell(new Paragraph("Age/Gender :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  b2 = new PdfPCell(new Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b3 = new PdfPCell(new Paragraph("Episode ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  b4 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  c1 = new PdfPCell(new Paragraph("Speciality :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  c2 = new PdfPCell(new Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  c3 = new PdfPCell(new Paragraph("Attending Doctor:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  c4 = new PdfPCell(new Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  d1 = new PdfPCell(new Paragraph("Addimission Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						Date generatedTime = bean4.getEpisodeDetailsTbl().getGeneratedTime();
						SimpleDateFormat sdfWithAmPm = new SimpleDateFormat("dd-MM-yyyy hh.mm aa");
						PdfPCell  d2 = new PdfPCell(new Paragraph(""+sdfWithAmPm.format(generatedTime),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  d3 = new PdfPCell(new Paragraph("Discharge Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  d4 = new PdfPCell(new Paragraph(""+sdfWithAmPm.format(bean4.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  e1 = new PdfPCell(new Paragraph("BED NO :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph(""+beds+"/"+bed1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("MLC :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph(""+mlcType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  f1 = new PdfPCell(new Paragraph("DischargeSUM ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  f2 = new PdfPCell(new Paragraph(""+newDischargeSummaryId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  g1 = new PdfPCell(new Paragraph("Mobile No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  g2 = new PdfPCell(new Paragraph(""+mobile,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						table.addCell(c1);
						table.addCell(c2);
						table.addCell(c3);
						table.addCell(c4);
						table.addCell(d1);
						table.addCell(d2);
						table.addCell(d3);
						table.addCell(d4);
						table.addCell(e1);
						table.addCell(e2);
						table.addCell(e3);
						table.addCell(e4);
						table.addCell(f1);
						table.addCell(f2);
						table.addCell(g1);
						table.addCell(g2);
						document.add(table);
						Paragraph pForm			=	new Paragraph("TRANSFER NOTE" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
						pForm.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(pForm);
						document.add(new Paragraph("_________________________________________________________________________"));
						String finaldig="";
						String icsdesc  ="";
						String complaintadmin="";
						String pastHistory ="";
						String historyOfAllergy ="";
						String physicaladmin ="";
						String  tempbaseresult="";
						String  procudure="";
						String  refDoctors ="";
						String  transfusion="";
						String  operativeNotedetailImpl="";
						String  conditionTransfer="";
						String 	dietSpecified="";
						String  review="";
						String  hdrugss                      ="";
						String  molecules                    ="";
						String catgory                     ="" ;
						String frequence                   ="";
						String  serviceGroup               ="";
						String  serviceName                ="";
						String  dosdays                	   ="";
						String  resultValueUom             ="";
						Integer  quantity = null              ;
						String  generatedBy="";
						
						if (bean != null && !bean.equals("")) {
						if(bean.getFinalDignosisDesc()!=null && !bean.getFinalDignosisDesc().equals("")){
							finaldig=bean.getFinalDignosisDesc();
						}
						if(bean.getIcdDesc()!=null && ! bean.getIcdDesc().equals("")){
							icsdesc=bean.getIcdDesc();
						}
						if(bean.getChiefComplaintDesc()!=null && !bean.getChiefComplaintDesc().equals("")){
							complaintadmin=bean.getChiefComplaintDesc();
						}
						if(bean.getPastHistoryDesc()!=null && !bean.getPastHistoryDesc().equals("")){
							pastHistory =bean.getPastHistoryDesc();
						}
						if(bean.getHisAllergyDesc()!=null && !bean.getHisAllergyDesc().equals("")){
							historyOfAllergy= bean.getHisAllergyDesc();
						}
						if(bean.getPhysicaladmin()!=null && !bean.getPhysicaladmin().equals("")){
							physicaladmin=bean.getPhysicaladmin();
						}
						if(bean.getTempBasedDesc()!=null && !bean.getTempBasedDesc().equals("")){
							tempbaseresult=bean.getTempBasedDesc();
						}
						
						if(bean.getProcDesc()!=null && !bean.getProcDesc().equals("")){
							procudure=bean.getProcDesc();
						}
						if(bean.getRefDoctors()!=null && ! bean.getRefDoctors().equals("")){
							refDoctors=bean.getRefDoctors();
						}
						if(bean.getTransfusion()!=null && !bean.getTransfusion().equals("")){
							transfusion=bean.getTransfusion();
						}
						if(bean.getOperativeNoteDesc()!=null && !bean.getOperativeNoteDesc().equals("")){
							operativeNotedetailImpl=bean.getOperativeNoteDesc();
						}
						if(bean.getConditionTransfer()!=null && !bean.getConditionTransfer().equals("")){
							conditionTransfer=bean.getConditionTransfer();
						}
						if(bean.getDietSpecified()!=null && !bean.getDietSpecified().equals("")){
							dietSpecified=bean.getDietSpecified();
						}
						if(bean.getReview()!=null && !bean.getReview().equals("")){
							review=bean.getReview();
						}
						if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){
							generatedBy=bean.getGeneratedBy();
						}
				}	
							if (bean3 != null && !bean.equals("")) {
							if (bean3.getDrugs() != null && !bean3.getDrugs().equals("")) {
								hdrugss = bean3.getDrugs();
							}
							if (bean3.getGeneric() != null && !bean3.getGeneric().equals("")) {
								molecules = bean3.getGeneric();
							}
							if (bean3.getRoute() != null && !bean3.getRoute().equals("")) {
							}
							if (bean3.getDosageQuantity() != null && !bean3.getDosageQuantity().equals("")) {
							}
							if (bean3.getDuration() != null && !bean3.getDuration().equals("")) {
							}
							if (bean3.getDurationUom() != null && !bean3.getDurationUom().equals("")) {
							}
							if (bean3.getCategory() != null && !bean3.getCategory().equals("")) {
								catgory = bean3.getCategory();
							}
							if (bean3.getFrequency() != null && !bean3.getFrequency().equals("")) {
								frequence = bean3.getFrequency();
							}
							if(bean3.getQuantity()!=null && !bean3.getQuantity().equals("")){
							}
						}
							if (bean2 != null && !bean.equals("")) {
							if (bean2.getServiceGroup() != null && !bean2.getServiceGroup().equals("")) {
								serviceGroup = bean2.getServiceGroup();
							}
							if (bean2.getServiceName() != null && !bean2.getServiceName().equals("")) {
								serviceName = bean2.getServiceName();
							}
							if(bean2.getDosageDays()!=null && ! bean2.getDosageDays().equals("")){
								dosdays= bean2.getDosageDays();
							}
							if(bean2.getResultValueUom()!=null && !bean2.getResultValueUom().equals("")){
							resultValueUom=bean2.getResultValueUom();
							}
							if(bean2.getQuantity()!=null && ! bean2.getQuantity().equals("")){
								quantity =bean2.getQuantity();
							}
						}
					        document.add(new Paragraph("\n"));
					        float[] widthss={0.28f,0.40f};
							PdfPTable table1 = new PdfPTable(widthss);
							table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table1.setWidthPercentage(100);
							  document.add(new Paragraph("\n"));
							  
					        Paragraph pForm1			=	new Paragraph("FINAL DIAGNOSIS :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        pForm1.setAlignment(Paragraph.ALIGN_LEFT);
					        Paragraph sd1			    =	new Paragraph(""+ finaldig,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        sd1.setAlignment(Paragraph.ALIGN_RIGHT);
					        
					        Paragraph pForm2			=	new Paragraph("ICD DESCRIPTION:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd2				=	new Paragraph(""+ icsdesc ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm2.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm3			=	new Paragraph("COMPLAINT AT THE TIME OF ADMISSION:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd3				=	new Paragraph(""+ complaintadmin ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm3.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm4			=	new Paragraph("PAST HISTORY :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd4				=	new Paragraph(""+ pastHistory ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm4.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm5			=	new Paragraph("HISTORY OF ALLERGY:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd5				=	new Paragraph(""+ historyOfAllergy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm5.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm6			=	new Paragraph("PHYSICAL FINDING AT THE TIME OF ADMISSION:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd6				=	new Paragraph(""+ physicaladmin ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm6.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm7			=	new Paragraph("TEMPLATE BASED RESULT:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd7				=	new Paragraph("" + tempbaseresult,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm7.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm9			=	new Paragraph("PROCEDURE:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd9				=	new Paragraph("" + procudure,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm9.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm10			=	new Paragraph("REFFERED TO DOCTOR(S):" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd10				=	new Paragraph(""+ refDoctors ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm10.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm11			=	new Paragraph("TRANSFUSSION :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd11				=	new Paragraph("" +  transfusion,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm11.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm12			=	new Paragraph("OPERATIVE NOTES WITH DATE & DETAILS OF IMPLANTS:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd12				=	new Paragraph(" "+ operativeNotedetailImpl ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm12.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm13			=	new Paragraph("CONDITION AT THE TIME OF DISCHARGE:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd13				=	new Paragraph("" +  conditionTransfer,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm13.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm14			=	new Paragraph("DIET SPECFIED:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd14				=	new Paragraph(" "+ dietSpecified ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm14.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm15			=	new Paragraph("REVIEW :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd15				=	new Paragraph(" "+ review ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm15.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm16			=	new Paragraph("SUGGESTED MEDICINES :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd16				=	new Paragraph(""+ hdrugss +"     "+molecules+"   "+catgory+"         "+frequence,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm16.setAlignment(Paragraph.ALIGN_LEFT);
					       
					        Paragraph pForm17			=	new Paragraph("SUGGESTED INVESTIGATION SERVICES :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd17				=	new Paragraph(""+ serviceName+"   "+serviceGroup+"   "+dosdays+"    "+resultValueUom+"     "+quantity,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm17.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm18			=	new Paragraph("PREPARED BY INFO :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd18				=	new Paragraph(" " + generatedBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        table1.addCell(pForm1);
					        table1.addCell(sd1);
					        table1.addCell(pForm2);
					        table1.addCell(sd2);
					        table1.addCell(pForm3);
					        table1.addCell(sd3);
					        table1.addCell(pForm4);
					        table1.addCell(sd4);
					        table1.addCell(pForm5);
					        table1.addCell(sd5);
					        table1.addCell(pForm6);
					        table1.addCell(sd6);
					        table1.addCell(pForm7);
					        table1.addCell(sd7);
					        table1.addCell(pForm9);
					        table1.addCell(sd9);
					        table1.addCell(pForm10);
					        table1.addCell(sd10);
					        table1.addCell(pForm11);
					        table1.addCell(sd11);
					        table1.addCell(pForm12);
					        table1.addCell(sd12);
					        table1.addCell(pForm13);
					        table1.addCell(sd13);
					        table1.addCell(pForm14);
					        table1.addCell(sd14);
					        table1.addCell(pForm15);
					        table1.addCell(sd15);
					        table1.addCell(pForm16);
					        table1.addCell(sd16);
					        table1.addCell(pForm17);
					        table1.addCell(sd17);
					        table1.addCell(pForm18);
					        table1.addCell(sd18);
							document.add(table1);
							// PREPARED bY sIGN OF  relation with patient    sig consltant .......
							document.add(new Paragraph("\n"));
							document.add(new Paragraph("\n"));
							document.add(new Paragraph("\n"));
							document.add(new Paragraph("\n"));
							document.add(new Paragraph("\n"));
							document.add(new Paragraph("\n"));
							document.add(new Paragraph("\n"));
							 float[] widthsDR3={0.25f};
							 PdfPTable table2 = new PdfPTable(widthsDR3);
								table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table2.setWidthPercentage(100);
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								 Paragraph pForms1			=	new Paragraph(" Prepared by                                                     Sign of Relative/Patient                                                     Relation with Patient     ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph b		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph c		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph d		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph pForms2			=	new Paragraph("Signature of Consultant                                  Signature of Registar/Medical officer                                          Signature of MS/AMS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 table2.addCell(pForms1);
								 table2.addCell(b);
								 table2.addCell(c);
								 table2.addCell(d);
								 pForms1.setAlignment(Paragraph.ALIGN_CENTER);
								 table2.addCell(pForms2);
								 pForms2.setAlignment(Paragraph.ALIGN_CENTER);
								 document.add(table2);
								
									document.add(new Paragraph("\n"));
									document.add(new Paragraph("\n"));
									document.add(new Paragraph("\n"));
								Paragraph pFormaa1		=	new Paragraph("For Review and OPD Booking please contact(030)-40-500-900/9831639000" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								Paragraph pFormaa2		=	new Paragraph("(Please report to your treating doctors or <%=util.getHospitalFullName()%> Emergency at (030)-40-500-500 in case of any emergency/SOS/the below mentioned situation/s)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								Paragraph pFormaa3		=	new Paragraph("i)Fever of 101 Degree F. ii) Onset of new pain or worsening of previous pain. iii) Vomiting. iv)Breathing difficulty. v) Altered level of consciousness. vi)Worsening of any symptoms. vii)Other significant concerns " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								Paragraph pFormaa4		=	new Paragraph("Notes :- OD-Once Daily,BD-Twice Daily,TID-Thrice Daily,QID- Four Times Daily, AC-Before Meals,HS- Bedtime,PC- After meals" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								Paragraph Space1		=	new Paragraph(" " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								pForm.setAlignment(Paragraph.ALIGN_LEFT);
									document.add(Space1);
									document.add(pFormaa1);
									document.add(pFormaa2);
									document.add(pFormaa3);
									document.add(pFormaa4);
						document.close();
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return newDischargeSummaryId;
		}
			//Added By Bimal for DischargeOnMedicalPrint PDF
			public String dischargeOnMedicalPrint(String patientId,String episodeId,String newDischargeSummaryId,String dischargeDesc,HttpServletRequest request,String logoStatus,String dischSummServListId,String dischSumNewMedicaId) {
				
				try{
					DischargeSummaryNewTbl		bean	=	null;
					DischSumNewMedicaTbl bean3 = null;
					DischSummServListTbl bean2 = null;
					PatientDetailsTbl	pat		=	null;
					EpisodeDetailsTbl   epi     =   null;
					MedicalDischargeDetailsTbl bean4=null;
				
				Session session 	       =	HibernateUtil.getSessionFactory().openSession();
					String	patientName	    =	"";
					String	age				=	"";
					String	gender			=	"";
					String  department 		=	"";
					String	consultingDr	=	"";
					String 	mobile		    =	"";
					String	beds			=	"";
					String	bed1			=	"";
					String	mlcType			=	"";
		try {
			session.beginTransaction();
			TestParameterDAO tDao = new TestParameterDAO();
			epi = (EpisodeDetailsTbl) tDao.getPatientDetails("EpisodeDetailsTbl", "episodeId", episodeId);
			if (epi != null) {
				pat = epi.getPatientDetailsTbl();
				if (pat.getFirstName() != null && !pat.getFirstName().equals("")) {
					patientName = util.getPatientFullName(pat);
				}
				if (pat.getDob() != null) {
					SimpleDateFormat sdf1 = new SimpleDateFormat(util.getDateFormat());
					age = util.convertDatetoAge(sdf1.format(pat.getDob()));
				}
				if (pat.getMasterGenderTbl().getGenderDesc() != null && !pat.getMasterGenderTbl().getGenderDesc().equals("")) {
					gender = pat.getMasterGenderTbl().getGenderDesc();
				}
			}

			bean = (DischargeSummaryNewTbl) session.createQuery("from DischargeSummaryNewTbl disId where disId.newDischargeSummaryId='"+ newDischargeSummaryId + "'").setMaxResults(1).uniqueResult();
			if(bean!=null){
				bean3       =   (DischSumNewMedicaTbl)session.createQuery("from DischSumNewMedicaTbl disNMId where disNMId.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"'").setMaxResults(1).uniqueResult();
				bean2       =   (DischSummServListTbl)session.createQuery("from DischSummServListTbl dissl where dissl.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"'").setMaxResults(1).uniqueResult();
			}			
			bean4 = (MedicalDischargeDetailsTbl) session.createQuery("from MedicalDischargeDetailsTbl mdcl where mdcl.episodeDetailsTbl.episodeId='"	+ episodeId + "'").setMaxResults(1).uniqueResult();
			session.getTransaction().commit();
		}catch(Exception e){
		session.getTransaction().rollback();
		util.printStackTraceMessage(e);
		log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
	}
	EpisodeDetailsTbl ed = null;
		if (bean != null) {
			if (epi != null && epi.getMasterDepartmentTbl() != null) {
				department = epi.getMasterDepartmentTbl().getDepartmentDesc();
			}
			BookBedTbl book = (BookBedTbl) util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId",epi.getEpisodeId(), "episodeDetailsTbl.status", "open");
			if (book != null) {
				beds = book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
				bed1 = book.getMasterBedTbl().getBedName();
			}
			// Added MLC
			SecTriageDtlsErTbl secTriageDtlsErTbl = null;
			String erEpisodeId = "";
			ed = (EpisodeDetailsTbl) util.getObjectWithTwoConditions("EpisodeDetailsTbl", "patientDetailsTbl.patientId", epi.getPatientDetailsTbl().getPatientId(),	"status", "close");
			if (ed != null) {
				erEpisodeId = ed.getEpisodeId();
			}
		if (erEpisodeId != null && erEpisodeId.contains("ER")) {
			secTriageDtlsErTbl = (SecTriageDtlsErTbl) util.getObjectWithTwoConditions("SecTriageDtlsErTbl","episodeDetailsTbl.episodeId", erEpisodeId,"episodeDetailsTbl.status", "close");
			if (secTriageDtlsErTbl != null) {
				mlcType = secTriageDtlsErTbl.getMasterMlcTypeTbl().getMlcTypeDesc();
			}
		}
		if (epi.getEmpDetailsTbl().getEmployeeId() == 2458) {
			consultingDr = "";
		} else {
		consultingDr = util.getDoctorFullName(epi.getEmpDetailsTbl());
		}
  }
		if (bean != null && !bean.equals("")) {
			if (bean.getPatientDetailsTbl().getMobile() != null) {
				mobile = bean.getPatientDetailsTbl().getMobile();
			}
		}
					//pdf code
					com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
					String str 				=	 request.getRealPath("/");
					
					str 					=	 str+"/Prints/DischargeSummary"+newDischargeSummaryId+".pdf";
					PdfWriter.getInstance(document,new FileOutputStream(str));
					document.open();
					document.add(new Paragraph("\n"));
					
						// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
				        if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")){
				        	document.add(new Paragraph("\n"));
				        	document.add(new Paragraph("\n"));
				        	document.add(new Paragraph("\n"));
				        }else{
				        	Image qrimgH;
       			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
       			qrimgH.scaleToFit(520, 720);
       			qrimgH.setAbsolutePosition(10, 500); 
       			qrimgH.setLeft(0f);
       			qrimgH.setAlignment(Image.ALIGN_LEFT);
       			PdfPCell n11HHImg = new PdfPCell();
       	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
       	    	n11HHImg.setFixedHeight(85f);
       	    	n11HHImg.addElement(qrimgH);
       	    	tableH.addCell(n11HHImg);
							
							Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
							pa.setAlignment(Element.ALIGN_CENTER);
							
							
							Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa11.setAlignment(Element.ALIGN_CENTER);
							
							Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa12.setAlignment(Element.ALIGN_CENTER);
							
							PdfPCell n1M1 	= 	new PdfPCell();
							n1M1.setBorder(PdfPCell.NO_BORDER);
							n1M1.addElement(pa);	
							n1M1.addElement(pa11);	
							n1M1.addElement(pa12);
							//tableH.addCell(n1M1);
							PdfPCell n11HHImg1 = new PdfPCell();
					    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
							tableH.addCell(n11HHImg1);
						    document.add(tableH);
						    document.add(new Paragraph("\n"));
				        }
						document.add(new Paragraph("\n"));
						float[] widths={0.28f,0.38f,0.25f,0.38f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table.setWidthPercentage(100);
						PdfPCell  a1 = new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  a2 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  a3 = new PdfPCell(new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  a4 = new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b1 = new PdfPCell(new Paragraph("Age/Gender :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  b2 = new PdfPCell(new Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b3 = new PdfPCell(new Paragraph("Episode ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  b4 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  c1 = new PdfPCell(new Paragraph("Speciality :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  c2 = new PdfPCell(new Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  c3 = new PdfPCell(new Paragraph("Attending Doctor:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  c4 = new PdfPCell(new Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  d1 = new PdfPCell(new Paragraph("Addimission Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						Date generatedTime = bean4.getEpisodeDetailsTbl().getGeneratedTime();
						SimpleDateFormat sdfWithAmPm = new SimpleDateFormat("dd-MM-yyyy hh.mm aa");
						PdfPCell  d2 = new PdfPCell(new Paragraph(""+sdfWithAmPm.format(generatedTime),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  d3 = new PdfPCell(new Paragraph("Discharge Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  d4 = new PdfPCell(new Paragraph(""+sdfWithAmPm.format(bean4.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  e1 = new PdfPCell(new Paragraph("BED NO :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph(""+beds+"/"+bed1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("MLC :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph(""+mlcType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  f1 = new PdfPCell(new Paragraph("DischargeSUM ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  f2 = new PdfPCell(new Paragraph(""+newDischargeSummaryId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  g1 = new PdfPCell(new Paragraph("Mobile No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  g2 = new PdfPCell(new Paragraph(""+mobile,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						table.addCell(c1);
						table.addCell(c2);
						table.addCell(c3);
						table.addCell(c4);
						table.addCell(d1);
						table.addCell(d2);
						table.addCell(d3);
						table.addCell(d4);
						table.addCell(e1);
						table.addCell(e2);
						table.addCell(e3);
						table.addCell(e4);
						table.addCell(f1);
						table.addCell(f2);
						table.addCell(g1);
						table.addCell(g2);
						document.add(table);
						document.add(new Paragraph("\n"));
						Paragraph pForm			=	new Paragraph("DISCHARGE AGAINST MEDICAL ADVISE" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
						pForm.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(pForm);
						document.add(new Paragraph("_________________________________________________________________________"));
						document.add(new Paragraph("\n"));
						String finaldig="";
						String icsdesc  ="";
						String complaintadmin="";
						String pastHistory ="";
						String historyOfAllergy ="";
						String physicaladmin ="";
						String  tempbaseresult="";
						String  inHospCourse="";
						String  procudure="";
						String  refDoctors ="";
						String  transfusion="";
						String  operativeNotedetailImpl="";
						String  conditionDisc="";
						String 	dietSpecified="";
						String  review="";
						String  hdrugss                      ="";
						String  molecules                    ="";
						String catgory                     ="" ;
						String frequence                   ="";
						String  serviceGroup               ="";
						String  serviceName                ="";
						String  dosdays                	   ="";
						String  resultValueUom             ="";
						Integer  quantity = null              ;
						String  generatedBy="";
						if(bean!=null && !bean.equals(""))	{
						if(bean.getFinalDignosisDesc()!=null && !bean.getFinalDignosisDesc().equals("")){
							finaldig=bean.getFinalDignosisDesc();
						}
						if(bean.getIcdDesc()!=null && ! bean.getIcdDesc().equals("")){
							icsdesc=bean.getIcdDesc();
						}
						if(bean.getChiefComplaintDesc()!=null && !bean.getChiefComplaintDesc().equals("")){
							complaintadmin=bean.getChiefComplaintDesc();
						}
						if(bean.getPastHistoryDesc()!=null && !bean.getPastHistoryDesc().equals("")){
							pastHistory =bean.getPastHistoryDesc();
						}
						if(bean.getHisAllergyDesc()!=null && !bean.getHisAllergyDesc().equals("")){
							historyOfAllergy= bean.getHisAllergyDesc();
						}
						if(bean.getPhysicaladmin()!=null && !bean.getPhysicaladmin().equals("")){
							physicaladmin=bean.getPhysicaladmin();
						}
						if(bean.getTempBasedDesc()!=null && !bean.getTempBasedDesc().equals("")){
							tempbaseresult=bean.getTempBasedDesc();
						}
						if(bean.getInHospCourse()!=null && !bean.getInHospCourse().equals("")){
							inHospCourse=bean.getInHospCourse();
						}
						if(bean.getProcDesc()!=null && !bean.getProcDesc().equals("")){
							procudure=bean.getProcDesc();
						}
						if(bean.getRefDoctors()!=null && ! bean.getRefDoctors().equals("")){
							refDoctors=bean.getRefDoctors();
						}
						if(bean.getTransfusion()!=null && !bean.getTransfusion().equals("")){
							transfusion=bean.getTransfusion();
						}
						if(bean.getOperativeNoteDesc()!=null && !bean.getOperativeNoteDesc().equals("")){
							operativeNotedetailImpl=bean.getOperativeNoteDesc();
						}
						if(bean.getConditionDisc()!=null && !bean.getConditionDisc().equals("")){
							conditionDisc=bean.getConditionDisc();
						}
						if(bean.getDietSpecified()!=null && !bean.getDietSpecified().equals("")){
							dietSpecified=bean.getDietSpecified();
						}
						if(bean.getReview()!=null && !bean.getReview().equals("")){
							review=bean.getReview();
						}
						if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){
							generatedBy=bean.getGeneratedBy();
						}
						}
						if (bean3 != null && !bean.equals("")) {
							if (bean3.getDrugs() != null && !bean3.getDrugs().equals("")) {
								hdrugss = bean3.getDrugs();
							}
							if (bean3.getGeneric() != null && !bean3.getGeneric().equals("")) {
								molecules = bean3.getGeneric();
							}
							if (bean3.getRoute() != null && !bean3.getRoute().equals("")) {
							}
							if (bean3.getDosageQuantity() != null && !bean3.getDosageQuantity().equals("")) {
							}
							if (bean3.getDuration() != null && !bean3.getDuration().equals("")) {
							}
							if (bean3.getDurationUom() != null && !bean3.getDurationUom().equals("")) {
							}
							if (bean3.getCategory() != null && !bean3.getCategory().equals("")) {
								catgory = bean3.getCategory();
							}
							if (bean3.getFrequency() != null && !bean3.getFrequency().equals("")) {
								frequence = bean3.getFrequency();
							}
							if(bean3.getQuantity()!=null && !bean3.getQuantity().equals("")){
							}
						}
						if (bean2 != null && !bean.equals("")) {
							if (bean2.getServiceGroup() != null && !bean2.getServiceGroup().equals("")) {
								serviceGroup = bean2.getServiceGroup();
							}
							if (bean2.getServiceName() != null && !bean2.getServiceName().equals("")) {
								serviceName = bean2.getServiceName();
							}
							if(bean2.getDosageDays()!=null && ! bean2.getDosageDays().equals("")){
								dosdays= bean2.getDosageDays();
							}
							if(bean2.getResultValueUom()!=null && !bean2.getResultValueUom().equals("")){
							resultValueUom=bean2.getResultValueUom();
							}
							if(bean2.getQuantity()!=null && ! bean2.getQuantity().equals("")){
								quantity =bean2.getQuantity();
							}
						}
						 document.add(new Paragraph("\n"));
					        float[] widthss={0.28f,0.35f};
							PdfPTable table1 = new PdfPTable(widthss);
							table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table1.setWidthPercentage(100);
					        Paragraph pForm1			=	new Paragraph("FINAL DIAGNOSIS:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        pForm1.setAlignment(Paragraph.ALIGN_LEFT);
					        Paragraph sd1			    =	new Paragraph(""+ finaldig,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        sd1.setAlignment(Paragraph.ALIGN_RIGHT);
					        
					        Paragraph pForm2			=	new Paragraph("ICD DESCRIPTION:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd2				=	new Paragraph(""+ icsdesc ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm2.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm3			=	new Paragraph("COMPLAINT AT THE TIME OF ADMISSION:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd3				=	new Paragraph(""+ complaintadmin ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm3.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm4			=	new Paragraph("PAST HISTORY :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd4				=	new Paragraph(""+ pastHistory ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm4.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm5			=	new Paragraph("HISTORY OF ALLERGY:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd5				=	new Paragraph(""+ historyOfAllergy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm5.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm6			=	new Paragraph("PHYSICAL FINDING AT THE TIME OF ADMISSION:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd6				=	new Paragraph(""+ physicaladmin ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm6.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm7			=	new Paragraph("TEMPLATE BASED RESULT:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd7				=	new Paragraph("" + tempbaseresult,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm7.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm8			=	new Paragraph("TEMPLATE BASED RESULT:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd8				=	new Paragraph("" + inHospCourse,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm8.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm9			=	new Paragraph("PROCEDURE:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd9				=	new Paragraph("" + procudure,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm9.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm10			=	new Paragraph("REFFERED TO DOCTOR(S):" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd10				=	new Paragraph(""+ refDoctors ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm10.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm11			=	new Paragraph("TRANSFUSSION :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd11				=	new Paragraph("" +  transfusion,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					       
					        pForm11.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm12			=	new Paragraph("OPERATIVE NOTES WITH DATE & DETAILS OF IMPLANTS:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd12				=	new Paragraph(" "+ operativeNotedetailImpl ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm12.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm13			=	new Paragraph("CONDITION AT THE TIME OF DISCHARGE:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd13				=	new Paragraph("" +  conditionDisc,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm13.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm14			=	new Paragraph("DIET SPECFIED:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd14				=	new Paragraph(" "+ dietSpecified ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm14.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm15			=	new Paragraph("REVIEW :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd15				=	new Paragraph(" "+ review ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm15.setAlignment(Paragraph.ALIGN_LEFT);
					        Paragraph pForm16			=	new Paragraph("SUGGESTED MEDICINES :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd16				=	new Paragraph(""+ hdrugss +"     "+molecules+"  "+catgory+"         "+frequence,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm16.setAlignment(Paragraph.ALIGN_LEFT);
					       
					        Paragraph pForm17			=	new Paragraph("SUGGESTED INVESTIGATION SERVICES :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd17				=	new Paragraph(""+ serviceName+"   "+serviceGroup+"   "+dosdays+"    "+resultValueUom+"     "+quantity,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm17.setAlignment(Paragraph.ALIGN_LEFT);

					        Paragraph pForm18			=	new Paragraph("PREPARED BY INFO :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
					        Paragraph sd18				=	new Paragraph(" " + generatedBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
					        pForm18.setAlignment(Paragraph.ALIGN_LEFT);
							
					       
					        table1.addCell(pForm1);
					        table1.addCell(sd1);
					        table1.addCell(pForm2);
					        table1.addCell(sd2);
					        table1.addCell(pForm3);
					        table1.addCell(sd3);
					        table1.addCell(pForm4);
					        table1.addCell(sd4);
					        table1.addCell(pForm5);
					        table1.addCell(sd5);
					        table1.addCell(pForm6);
					        table1.addCell(sd6);
					        table1.addCell(pForm7);
					        table1.addCell(sd7);
					        table1.addCell(pForm8);
					        table1.addCell(sd8);
					        table1.addCell(pForm9);
					        table1.addCell(sd9);
					        table1.addCell(pForm10);
					        table1.addCell(sd10);
					        table1.addCell(pForm11);
					        table1.addCell(sd11);
					        table1.addCell(pForm12);
					        table1.addCell(sd12);
					        table1.addCell(pForm13);
					        table1.addCell(sd13);
					        table1.addCell(pForm14);
					        table1.addCell(sd14);
					        table1.addCell(pForm15);
					        table1.addCell(sd15);
					        table1.addCell(pForm16);
					        table1.addCell(sd16);
					        table1.addCell(pForm17);
					        table1.addCell(sd17);
					        table1.addCell(pForm18);
					        table1.addCell(sd18);
							document.add(table1);
						
							// PREPARED bY sIGN OF  relation with patient    sig consltant .......
							document.add(new Paragraph("\n"));
							 float[] widthsDR3={0.25f};
							 PdfPTable table2 = new PdfPTable(widthsDR3);
								table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table2.setWidthPercentage(100);
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
								 Paragraph pForms1			=	new Paragraph("Prepared by                                                     Sign of Relative/Patient                                               Relation with Patient     ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph a		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph b		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph c		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph d		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph pForms2			=	new Paragraph("Signature of Consultant                                  Signature of Registar/Medical officer                                             Signature of MS/AMS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 table2.addCell(pForms1);
								 pForms1.setAlignment(Paragraph.ALIGN_CENTER);
								 document.add(new Paragraph("\n"));
								 table2.addCell(a);
								 table2.addCell(b);
								 table2.addCell(c);
								 table2.addCell(d);
								 document.add(new Paragraph("\n"));
								 table2.addCell(pForms2);
								 pForms2.setAlignment(Paragraph.ALIGN_CENTER);
								 document.add(table2);
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));  
								Paragraph pFormaa1		=	new Paragraph("For Review and OPD Booking please contact(030)-40-500-900/9831639000" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								Paragraph pFormaa2		=	new Paragraph("(Please report to your treating doctors or <%=util.getHospitalFullName()%> Emergency at (030)-40-500-500 in case of any emergency/SOS/the below mentioned situation/s)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								Paragraph pFormaa3		=	new Paragraph("i)Fever of 101 Degree F. ii) Onset of new pain or worsening of previous pain. iii) Vomiting. iv)Breathing difficulty. v) Altered level of consciousness. vi)Worsening of any symptoms. vii)Other significant concerns " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								Paragraph pFormaa4		=	new Paragraph("Notes :- OD-Once Daily,BD-Twice Daily,TID-Thrice Daily,QID- Four Times Daily, AC-Before Meals,HS- Bedtime,PC- After meals" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 document.add(new Paragraph("\n"));
								 document.add(new Paragraph("\n"));
									document.add(pFormaa1);
									document.add(pFormaa2);
									document.add(pFormaa3);
									document.add(pFormaa4);
								
						document.close();
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return newDischargeSummaryId;
		}

	// Added By Bimal for DEATH SUMMARY PDF
			public String deathSummaryPrint(String patientId,String episodeId,String newDischargeSummaryId,String dischargeDesc,HttpServletRequest request,String logoStatus,String dischSummServListId,String dischSumNewMedicaId) {
				
				try{
					DischargeSummaryNewTbl		bean	=	null;
					DischSumNewMedicaTbl bean3 = null;
					DischSummServListTbl bean2 = null;
					PatientDetailsTbl	pat		=	null;
					EpisodeDetailsTbl   epi     =   null;
					MedicalDischargeDetailsTbl bean4=null;
				Session session 	       =	HibernateUtil.getSessionFactory().openSession();
					String	patientName	    =	"";
					String	age				=	"";
					String	gender			=	"";
					String  department 		=	"";
					String	consultingDr	=	"";
					String 	mobile		    =	"";
					String	beds			=	"";
					String	bed1			=	"";
					String	mlcType			=	"";
					try{
						session.beginTransaction();
						TestParameterDAO 			tDao 	= 	new TestParameterDAO();
						epi							=	(EpisodeDetailsTbl)tDao.getPatientDetails("EpisodeDetailsTbl", "episodeId", episodeId);
					
						if(epi!=null){
							pat		=	epi.getPatientDetailsTbl();
							if(pat.getFirstName()!=null && !pat.getFirstName().equals("")){
								patientName		=	util.getPatientFullName(pat);
							}
							if(pat.getDob()!=null){
								SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
								age						=	util.convertDatetoAge(sdf1.format(pat.getDob()));
							}
							if(pat.getMasterGenderTbl().getGenderDesc()!=null && !pat.getMasterGenderTbl().getGenderDesc().equals("")){
								gender			=		pat.getMasterGenderTbl().getGenderDesc();
							}
						}
						bean		=	(DischargeSummaryNewTbl)session.createQuery("from DischargeSummaryNewTbl disId where disId.newDischargeSummaryId='"+newDischargeSummaryId+"'").setMaxResults(1).uniqueResult();
						if(bean!=null){
							bean3       =   (DischSumNewMedicaTbl)session.createQuery("from DischSumNewMedicaTbl disNMId where disNMId.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"'").setMaxResults(1).uniqueResult();
							bean2       =   (DischSummServListTbl)session.createQuery("from DischSummServListTbl dissl where dissl.dischargeSummaryNewTbl.newDischargeSummaryId='"+bean.getNewDischargeSummaryId()+"'").setMaxResults(1).uniqueResult();
						}
						bean4       =   (MedicalDischargeDetailsTbl)session.createQuery("from MedicalDischargeDetailsTbl mdcl where mdcl.episodeDetailsTbl.episodeId='"+episodeId+"'").setMaxResults(1).uniqueResult();
						session.getTransaction().commit();
					}catch(Exception e){
						session.getTransaction().rollback();
						util.printStackTraceMessage(e);
						log.error(e);
					}
					finally{
						if(session.isOpen()){
							session.close();
							}
						}
					
					EpisodeDetailsTbl ed=null;
					if(bean!=null){
						if(epi!=null && epi.getMasterDepartmentTbl()!=null ){
							department = epi.getMasterDepartmentTbl().getDepartmentDesc();
						}
						
						 BookBedTbl book=(BookBedTbl)util.getObjectWithTwoConditions("BookBedTbl", "episodeDetailsTbl.episodeId", epi.getEpisodeId(),"episodeDetailsTbl.status","open");
							if(book!=null){
								 beds = book.getMasterBedTbl().getNursingCategoryTbl().getMasterNursingStationTbl().getNursingStationDesc();
								bed1 = book.getMasterBedTbl().getBedName();
							}
							//Added MLC 
							SecTriageDtlsErTbl secTriageDtlsErTbl=null;
							String erEpisodeId="";
							ed = (EpisodeDetailsTbl)util.getObjectWithTwoConditions("EpisodeDetailsTbl", "patientDetailsTbl.patientId", epi.getPatientDetailsTbl().getPatientId(),"status","close");
							if(ed!=null){
								erEpisodeId=ed.getEpisodeId();
							}
							if(erEpisodeId!=null && erEpisodeId.contains("ER")){
								secTriageDtlsErTbl = (SecTriageDtlsErTbl)util.getObjectWithTwoConditions("SecTriageDtlsErTbl", "episodeDetailsTbl.episodeId",erEpisodeId,"episodeDetailsTbl.status","close");
								if(secTriageDtlsErTbl!=null){
									mlcType = secTriageDtlsErTbl.getMasterMlcTypeTbl().getMlcTypeDesc();
								}
							}
							
						if(epi.getEmpDetailsTbl().getEmployeeId()==2458){
							consultingDr = "";
						}else{
							consultingDr		=	util.getDoctorFullName(epi.getEmpDetailsTbl());
						}
					}
				if (bean != null && !bean.equals("")) {

					if (bean.getPatientDetailsTbl().getMobile() != null) {
						mobile = bean.getPatientDetailsTbl().getMobile();
					}

				}
					//pdf code
					com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 30, 30);
					String str 				=	 request.getRealPath("/");
					
					str 					=	 str+"/Prints/DischargeSummary"+newDischargeSummaryId+".pdf";
					PdfWriter.getInstance(document,new FileOutputStream(str));
					document.open();
					document.add(new Paragraph("\n"));
					
						float[] widthsH={1f};
				        PdfPTable tableH = new PdfPTable(widthsH);
				        tableH.getDefaultCell().setBorder(Rectangle.BOX);
				        tableH.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
				        tableH.setWidthPercentage(100);
				        if(!logoStatus.equals("") && logoStatus.equalsIgnoreCase("withoutLogo")){
				        	document.add(new Paragraph("\n"));
				        	document.add(new Paragraph("\n"));
				        	document.add(new Paragraph("\n"));
				        }else{
				        	Image qrimgH;
				        	qrimgH = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
				        	qrimgH.scaleToFit(520, 720);
			       			qrimgH.setAbsolutePosition(10, 500); 
			       			qrimgH.setLeft(0f);
			       			qrimgH.setAlignment(Image.ALIGN_LEFT);
							PdfPCell n11HHImg = new PdfPCell();
					    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
					    	n11HHImg.setFixedHeight(85f);
					    	n11HHImg.addElement(qrimgH);
					    	tableH.addCell(n11HHImg);
							
							Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
							pa.setAlignment(Element.ALIGN_CENTER);
							
							
							Paragraph pa11 = new Paragraph(util.getStreetAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa11.setAlignment(Element.ALIGN_CENTER);
							
							Paragraph pa12 = new Paragraph(util.getMainAddress(),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
							pa12.setAlignment(Element.ALIGN_CENTER);
							
							PdfPCell n1M1 	= 	new PdfPCell();
							n1M1.setBorder(PdfPCell.NO_BORDER);
							n1M1.addElement(pa);	
							n1M1.addElement(pa11);	
							n1M1.addElement(pa12);
							//tableH.addCell(n1M1);
							PdfPCell n11HHImg1 = new PdfPCell();
					    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
							tableH.addCell(n11HHImg1);
						    document.add(tableH);
						    document.add(new Paragraph("\n"));
				        }
						document.add(new Paragraph("\n"));
						float[] widths={0.28f,0.38f,0.25f,0.38f};
						PdfPTable table = new PdfPTable(widths);
						table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
						table.setWidthPercentage(100);
						PdfPCell  a1 = new PdfPCell(new Paragraph("Patient ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  a2 = new PdfPCell(new Paragraph(""+patientId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  a3 = new PdfPCell(new Paragraph("Patient Name :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  a4 = new PdfPCell(new Paragraph(""+patientName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b1 = new PdfPCell(new Paragraph("Age/Gender :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  b2 = new PdfPCell(new Paragraph(""+age+"/"+gender,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  b3 = new PdfPCell(new Paragraph("Episode ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  b4 = new PdfPCell(new Paragraph(""+episodeId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  c1 = new PdfPCell(new Paragraph("Speciality :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  c2 = new PdfPCell(new Paragraph(""+department,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  c3 = new PdfPCell(new Paragraph("Attending Doctor:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  c4 = new PdfPCell(new Paragraph(""+consultingDr,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  d1 = new PdfPCell(new Paragraph("Addimission Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						Date generatedTime =null;
						if(bean4!=null && bean4.getEpisodeDetailsTbl()!=null && bean4.getEpisodeDetailsTbl().getGeneratedTime()!=null)
							generatedTime = bean4.getEpisodeDetailsTbl().getGeneratedTime();
						SimpleDateFormat sdfWithAmPm = new SimpleDateFormat("dd-MM-yyyy hh.mm aa");
						PdfPCell  d2 = new PdfPCell();
						if(generatedTime!=null) {
						 d2 = new PdfPCell(new Paragraph(""+sdfWithAmPm.format(generatedTime),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						}else {
						 d2 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						}						
						PdfPCell  d3 = new PdfPCell(new Paragraph("Discharge Date & Time :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  d4 = new PdfPCell();
						 if(bean4!=null && bean4.getGeneratedTime()!=null) {
						     d4 = new PdfPCell(new Paragraph(""+sdfWithAmPm.format(bean4.getGeneratedTime()),FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						 }else {
							 d4 = new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						 }						PdfPCell  e1 = new PdfPCell(new Paragraph("BED NO :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  e2 = new PdfPCell(new Paragraph(""+beds+"/"+bed1,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  e3 = new PdfPCell(new Paragraph("MLC :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  e4 = new PdfPCell(new Paragraph(""+mlcType,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  f1 = new PdfPCell(new Paragraph("DischargeSUM ID :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  f2 = new PdfPCell(new Paragraph(""+newDischargeSummaryId,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						PdfPCell  g1 = new PdfPCell(new Paragraph("Mobile No :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK)));
						PdfPCell  g2 = new PdfPCell(new Paragraph(""+mobile,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK)));
						table.addCell(a1);
						table.addCell(a2);
						table.addCell(a3);
						table.addCell(a4);
						table.addCell(b1);
						table.addCell(b2);
						table.addCell(b3);
						table.addCell(b4);
						table.addCell(c1);
						table.addCell(c2);
						table.addCell(c3);
						table.addCell(c4);
						table.addCell(d1);
						table.addCell(d2);
						table.addCell(d3);
						table.addCell(d4);
						table.addCell(e1);
						table.addCell(e2);
						table.addCell(e3);
						table.addCell(e4);
						table.addCell(f1);
						table.addCell(f2);
						table.addCell(g1);
						table.addCell(g2);
						document.add(table);
						Paragraph pForm			=	new Paragraph(" DEATH SUMMARY" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
						pForm.setAlignment(Paragraph.ALIGN_CENTER);
						document.add(pForm);
						document.add(new Paragraph("_________________________________________________________________________"));
						String icsdesc 					 ="";
						String complaintadmin			 ="";
						String  refDoctors               ="";
						String  foodDrugInteraction      ="";
						String  vitalsOnAdmission        ="";
						String  timeDateCriticalSituation="";
						String 	declaredToBeCritical     ="";
						String  furMngtAftDeclCritical   ="";
						String terminalResuscitation     ="";
						String caseSummary               ="";
						String causeOfDeathCertificate   ="";
						String  hdrugss                      ="";
						String  molecules                    ="";
						Integer duration = null               ;
						Integer qty = null                    ;
						String frequence                   ="";
						String  serviceGroup               ="";
						String  serviceName                ="";
						String  dosdays                	   ="";
						String  resultValueUom             ="";
						Integer  quantity = null              ;
						String  generatedBy              ="";
						if(bean!=null && !bean.equals(""))	{
						if(bean.getIcdDesc()!=null && ! bean.getIcdDesc().equals("")){
							icsdesc=bean.getIcdDesc();
						}
						if(bean.getChiefComplaintDesc()!=null && !bean.getChiefComplaintDesc().equals("")){
							complaintadmin=bean.getChiefComplaintDesc();
						}
						if(bean.getRefDoctors()!=null && !bean.getRefDoctors().equals("")){
							refDoctors=bean.getRefDoctors();
						}
						if(bean.getFoodDrugInteraction()!=null && !bean.getFoodDrugInteraction().equals("")){
							foodDrugInteraction=bean.getFoodDrugInteraction();
						}
						if(bean.getVitalsOnAdmission()!=null && ! bean.getVitalsOnAdmission().equals("")){
							vitalsOnAdmission=bean.getVitalsOnAdmission();
						}
						
						if(bean.getTimeDateCriticalSituation()!=null && !bean.getTimeDateCriticalSituation().equals("")){
							timeDateCriticalSituation=bean.getTimeDateCriticalSituation();
						}
						if(bean.getFurMngtAftDeclCritical()!=null && !bean.getFurMngtAftDeclCritical().equals("")){
							furMngtAftDeclCritical=bean.getFurMngtAftDeclCritical();
						}
						if(bean.getDeclaredToBeCritical()!=null && !bean.getDeclaredToBeCritical().equals("")){
							declaredToBeCritical=bean.getDeclaredToBeCritical();
						}
						if(bean.getTerminalResuscitation()!=null && !bean.getTerminalResuscitation().equals("")){
							terminalResuscitation=bean.getTempBasedDesc();
						}
						if(bean.getCaseSummary()!=null && !bean.getCaseSummary().equals("")){
							caseSummary=bean.getCaseSummary();
						}
						if(bean.getCauseOfDeathCertificate()!=null && !bean.getCauseOfDeathCertificate().equals("")){
							causeOfDeathCertificate=bean.getCauseOfDeathCertificate();
						}
						if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){
							generatedBy=bean.getGeneratedBy();
						}
						}
						if (bean3 != null && !bean.equals("")) {
							if (bean3.getDrugs() != null && !bean3.getDrugs().equals("")) {
								hdrugss = bean3.getDrugs();
							}
							if (bean3.getGeneric() != null && !bean3.getGeneric().equals("")) {
								molecules = bean3.getGeneric();
							}
							
							if (bean3.getDuration() != null && !bean3.getDuration().equals("")) {
								duration = bean3.getDuration();
							}
							
							if (bean3.getFrequency() != null && !bean3.getFrequency().equals("")) {
								frequence = bean3.getFrequency();
							}
							if(bean3.getQuantity()!=null && !bean3.getQuantity().equals("")){
								qty=bean3.getQuantity();
							}
						}
						if (bean2 != null && !bean.equals("")) {
							if (bean2.getServiceGroup() != null && !bean2.getServiceGroup().equals("")) {
								serviceGroup = bean2.getServiceGroup();
							}
							if (bean2.getServiceName() != null && !bean2.getServiceName().equals("")) {
								serviceName = bean2.getServiceName();
							}
							if(bean2.getDosageDays()!=null && ! bean2.getDosageDays().equals("")){
								dosdays= bean2.getDosageDays();
							}
							if(bean2.getResultValueUom()!=null && !bean2.getResultValueUom().equals("")){
							resultValueUom=bean2.getResultValueUom();
							}
							if(bean2.getQuantity()!=null && ! bean2.getQuantity().equals("")){
								quantity =bean2.getQuantity();
							}
						}
					        document.add(new Paragraph("\n"));
					        float[] widthss={0.28f,0.35f};
							PdfPTable table1 = new PdfPTable(widthss);
							table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
							table1.setWidthPercentage(100);
					       
					        Paragraph pForm1			=	new Paragraph("ICD DESCRIPTION:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        pForm1.setAlignment(Paragraph.ALIGN_LEFT);
					        Paragraph sd1				=	new Paragraph(""+ icsdesc ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        sd1.setAlignment(Paragraph.ALIGN_RIGHT);
					        
					        Paragraph pForm2			=	new Paragraph("COMPLAINT AT THE TIME OF ADMISSION:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd2				=	new Paragraph(""+ complaintadmin ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm2.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm3			=	new Paragraph("REFFERED TO DOCTOR(S):" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd3				=	new Paragraph(""+ refDoctors ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm3.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm4			=	new Paragraph("FOOD-DRUG INTERACTION:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd4				=	new Paragraph(""+ foodDrugInteraction ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm4.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        document.add(new Paragraph("\n"));
					        Paragraph pForm5			=	new Paragraph("VITALS ON ADMISSION:" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd5				=	new Paragraph(""+ vitalsOnAdmission ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm5.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm6			=	new Paragraph("TIME/DATE OF CRITICAL SITUATION  :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd6				=	new Paragraph(""+ timeDateCriticalSituation ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm6.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm7			=	new Paragraph("WHERE DECLARED TO BE CRITICAL :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd7				=	new Paragraph(""+ declaredToBeCritical ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm7.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm8			=	new Paragraph("FURTHER MANAGEMENT AFTER DECLARING CRITICAL :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd8				=	new Paragraph(""+ furMngtAftDeclCritical ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm8.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm9			=	new Paragraph("TERMINAL RESUSCITATION :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd9				=	new Paragraph(""+ terminalResuscitation ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm9.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm10			=	new Paragraph("CASE SUMMARY :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd10				=	new Paragraph(""+ caseSummary ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm10.setAlignment(Paragraph.ALIGN_LEFT);

					        Paragraph pForm11			=	new Paragraph("CAUSE OF DEATH AS PER DEATH CERTIFICATE :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd11			=	new Paragraph(""+ causeOfDeathCertificate ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm11.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm12			=	new Paragraph("SUGGESTED MEDICINES :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd12				=	new Paragraph(""+ hdrugss +"     "+molecules+"            "+qty+"      "+duration+"             "+frequence,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm12.setAlignment(Paragraph.ALIGN_LEFT);
					       
					        Paragraph pForm13			=	new Paragraph("SUGGESTED INVESTIGATION SERVICES :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd13				=	new Paragraph(""+ serviceName+"   "+serviceGroup+"   "+dosdays+"    "+resultValueUom+"     "+quantity,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm13.setAlignment(Paragraph.ALIGN_LEFT);
					        
					        Paragraph pForm14			=	new Paragraph("PREPARED BY INFO :" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK));
					        Paragraph sd14			=	new Paragraph(""+ generatedBy ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
					        pForm14.setAlignment(Paragraph.ALIGN_LEFT);
					        table1.addCell(pForm1); 
							table1.addCell(sd1);
							table1.addCell(pForm2);
							table1.addCell(sd2);
							table1.addCell(pForm3);
							table1.addCell(sd3);
							table1.addCell(pForm4);
							table1.addCell(sd4);
							table1.addCell(pForm5);
							table1.addCell(sd5);
							table1.addCell(pForm6);
							table1.addCell(sd6);
							table1.addCell(pForm7);
							table1.addCell(sd7);
							table1.addCell(pForm8);
							table1.addCell(sd8);
							table1.addCell(pForm9);
							table1.addCell(sd9);
							table1.addCell(pForm10);
							table1.addCell(sd10);
							table1.addCell(pForm11);
							table1.addCell(sd11);
							table1.addCell(pForm12);
							table1.addCell(sd12);
							table1.addCell(pForm13);
							table1.addCell(sd13);
							table1.addCell(pForm14);
							table1.addCell(sd14);
							document.add(table1);
							document.add(new Paragraph("\n"));
							 float[] widthsDR3={0.25f};
							 PdfPTable table2 = new PdfPTable(widthsDR3);
								table2.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
								table2.setWidthPercentage(100);
								 Paragraph pForms1			=	new Paragraph("Prepared by                                                     Sign of Relative/Patient                                               Relation with Patient     ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph pForms11			=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph pForms111		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph pForms1111		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph pForms2			=	new Paragraph("Signature of Consultant                                  Signature of Registar/Medical officer                                             Signature of MS/AMS" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph a		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph b		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph c		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph d		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 Paragraph e		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 table2.addCell(pForms1);
								 pForms1.setAlignment(Paragraph.ALIGN_CENTER);
								 Paragraph f		=	new Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								 table2.addCell(pForms11);
								 table2.addCell(pForms111);
								 table2.addCell(pForms1111);
								 table2.addCell(pForms2);
								 pForms2.setAlignment(Paragraph.ALIGN_CENTER);
								 table2.addCell(a);
								 table2.addCell(b);
								 table2.addCell(c);
								 table2.addCell(d);
								 table2.addCell(e);
								 document.add(table2);
								 table2.addCell(f);
								Paragraph pFormaa1		=	new Paragraph("For Review and OPD Booking please contact(030)-40-500-900/9831639000" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								Paragraph pFormaa2		=	new Paragraph("(Please report to your treating doctors or <%=util.getHospitalFullName()%> Emergency at (030)-40-500-500 in case of any emergency/SOS/the below mentioned situation/s)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								Paragraph pFormaa3		=	new Paragraph("i)Fever of 101 Degree F. ii) Onset of new pain or worsening of previous pain. iii) Vomiting. iv)Breathing difficulty. v) Altered level of consciousness. vi)Worsening of any symptoms. vii)Other significant concerns " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								Paragraph pFormaa4		=	new Paragraph("Notes :- OD-Once Daily,BD-Twice Daily,TID-Thrice Daily,QID- Four Times Daily, AC-Before Meals,HS- Bedtime,PC- After meals" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK));
								
								pForm.setAlignment(Paragraph.ALIGN_LEFT);
									document.add(pFormaa1);
									document.add(pFormaa2);
									document.add(pFormaa3);
									document.add(pFormaa4);
						document.close();
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			return newDischargeSummaryId;
		}
			

	// hari
	public EntityWithPageCount dischargeSummarySearch1(Date fromDate,
			Date toDate, Long pageNo, int pageSize, String searchString,
			int sortColumn, String sortDirection, String count, String datFormat) {
		
		SimpleDateFormat sdf = new SimpleDateFormat(datFormat);
		List<Object[]> screeningList = null;
		int size = 0;
		Date tDate = null;
		if (fromDate != null && !fromDate.equals("") && toDate != null
				&& !toDate.equals("")) {
			Calendar cal2 = Calendar.getInstance();
			cal2.setTime(toDate);
			cal2.add(Calendar.DAY_OF_YEAR, 1);
			tDate = cal2.getTime();
		}
		Session session = HibernateUtil.getSessionFactory().openSession();

		try {
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer(
					"select b.patientDetailsTbl.patientId,"
							+ "b.episodeDetailsTbl.episodeId,"
							+ "concat(b.patientDetailsTbl.firstName,concat(b.patientDetailsTbl.middleName),concat(b.patientDetailsTbl.lastName)),"
							+ "b.patientDetailsTbl.masterGenderTbl.genderDesc,"
							+ "concat(b.episodeDetailsTbl.empDetailsTbl.firstName,concat(b.episodeDetailsTbl.empDetailsTbl.lastName)),"
							+ "b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc,"
							+ "b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc,"
							+ "b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc,"
							+ "b.masterBedTbl.bedName,"
							+ "(select m.dischargeId from MedicalDischargeDetailsTbl m where m.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and m.cancelFlag=0),"
							+ "(select md.generatedTime from MedicalDischargeDetailsTbl md where md.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId and md.cancelFlag=0),"
							+
							// "b.episodeDetailsTbl.generatedDate," +
							"(select d.disSummaryId from DischargeSummaryTbl d where d.episodeDetailsTbl.episodeId=b.episodeDetailsTbl.episodeId),"
							+ "(select gd.generatedDate from DischargeSummaryTbl gd where gd.episodeDetailsTbl.episodeId = b.episodeDetailsTbl.episodeId)"
							+ " from BookBedTbl b where b.turnAroundNurseTbl.status in('Arrived and Occupied','Prepare Discharge Advices') and b.episodeDetailsTbl.status='open' and b.episodeDetailsTbl.episodeType in ('ipd','dac') ");

			if (fromDate != null && !fromDate.equals("") && toDate != null
					&& !toDate.equals("")) {
				queryBuf.append(" and b.generatedDate >= '"
						+ sdf.format(fromDate) + "' and b.generatedDate < '"
						+ sdf.format(tDate) + "'");
			}
			if (searchString != null && !searchString.equals("")) {
				queryBuf.append(" and ");
				queryBuf.append(" ((UPPER(b.patientDetailsTbl.patientId) like '%"
						+ searchString
						+ "%') or (UPPER(b.patientDetailsTbl.firstName) like '%"
						+ searchString
						+ "%') or (UPPER(b.patientDetailsTbl.lastName) like '%"
						+ searchString
						+ "%')  or (UPPER(b.episodeId) like '%"
						+ searchString
						+ "%') or (UPPER(b.episodeType) like '%"
						+ searchString
						+ "%') or (UPPER(b.status) like '%"
						+ searchString
						+ "%') or (UPPER(b.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"
						+ searchString + "%'))");
			}
			String sortD = sortDirection.equals("asc") ? "desc" : "asc";
			switch (sortColumn) {
			case 0:
				queryBuf.append(" order by b.patientDetailsTbl.patientId "
						+ sortDirection + "");
				break;
			case 1:
				queryBuf.append(" order by b.episodeId " + sortDirection + "");
				break;
			case 2:
				queryBuf.append(" order by b.patientDetailsTbl.firstName "
						+ sortD + "");
				break;
			case 3:
				queryBuf.append(" order by b.patientDetailsTbl.masterGenderTbl.genderDesc "
						+ sortDirection + "");
				break;
			case 4:
				queryBuf.append(" order by b.episodeDetailsTbl.empDetailsTbl.firstName "
						+ sortDirection + "");
				break;
			case 5:
				queryBuf.append(" order by b.episodeDetailsTbl.masterDepartmentTbl.departmentDesc "
						+ sortDirection + "");
				break;
			case 6:
				queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterNursingStationTbl.nursingStationDesc "
						+ sortDirection + "");
				break;
			case 7:
				queryBuf.append(" order by b.masterBedTbl.nursingCategoryTbl.masterRateTypeTbl.rateTypeDesc "
						+ sortDirection + "");
				break;
			case 8:
				queryBuf.append(" order by b.masterBedTbl.bedName "
						+ sortDirection + "");
				break;
			case 9:
				queryBuf.append(" order by m.dischargeId " + sortDirection + "");
				break;
			case 10:
				queryBuf.append(" order by b.episodeDetailsTbl.generatedDate "
						+ sortDirection + "");
				break;
			
			}
			String query = queryBuf.toString();
			StringBuffer queryBuf1 = new StringBuffer(
					"select count(e.episodeId) from EpisodeDetailsTbl e where e.episodeType not in ('retail') ");
			if (fromDate != null && !fromDate.equals("") && toDate != null
					&& !toDate.equals("")) {
				queryBuf1.append(" and e.generatedDate >= '"
						+ sdf.format(fromDate) + "' and e.generatedDate < '"
						+ sdf.format(tDate) + "'");
			}
			if (searchString != null && !searchString.equals("")) {
				queryBuf1.append(" and ");
				queryBuf1
						.append(" ((UPPER(e.patientDetailsTbl.patientId) like '%"
								+ searchString
								+ "%') or (UPPER(e.patientDetailsTbl.firstName) like '%"
								+ searchString
								+ "%') or (UPPER(e.patientDetailsTbl.lastName) like '%"
								+ searchString
								+ "%')  or (UPPER(e.episodeId) like '%"
								+ searchString
								+ "%') or (UPPER(e.episodeType) like '%"
								+ searchString
								+ "%') or (UPPER(e.status) like '%"
								+ searchString
								+ "%') or (UPPER(e.patientDetailsTbl.masterGenderTbl.genderDesc) like '%"
								+ searchString + "%'))");
			}
			Long listSize = (Long) session.createQuery(queryBuf1.toString())
					.uniqueResult();
			if (listSize != null) {
				size = listSize.intValue();
			}
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}

	public EpisodeDetailsTbl getEpisodeIdForMd1(String patientId,
			String episodeId) {
		
		EpisodeDetailsTbl epd = new EpisodeDetailsTbl();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			epd = (EpisodeDetailsTbl) session.createQuery(
					"from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"
							+ patientId + "' and e.episodeId='" + episodeId
							+ "' and e.status='close' ").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return epd;
	}

	public ArrayList checkAndGetUnConfirmedServices1(String pid, String epid) {
		
		ArrayList finalList = new ArrayList();
		String serviceDesc = "";
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			ArrayList list = (ArrayList) session
					.createSQLQuery(
							"select mdt.department_desc, mmsht.material_desc from episode_service_rendered_tbl esrt, master_department_tbl mdt, ms_mat_service_header_sp_tbl mmsht where esrt.dept_id=mdt.dept_id and esrt.material_service_sp_id =mmsht.material_service_sp_id and esrt.episode_id='"
									+ epid
									+ "' and esrt.patient_id='"
									+ pid
									+ "' and esrt.service_avail=0 and esrt.delete_flag=1 union all select 'Pharmacy',mmsht.material_desc from pharmacy_stock_issue_item_tbl psitt,phar_stock_issue_header_tbl psiht,ms_mat_service_header_sp_tbl mmsht,episode_details_tbl edt where psiht.stock_issue_id = psitt.stock_issue_id and psitt.material_service_sp_id = mmsht.material_service_sp_id and psiht.episode_id = edt.episode_id and mmsht.material_group_sp_id = 166 and psitt.return_flag = 0 and psitt.returned_quantity !=0 and edt.episode_Type in ('ipd','dac','emg') and edt.status = 'close' and edt.episode_id='"
									+ epid
									+ "' and edt.patient_id='"
									+ pid
									+ "'").list();
			if (list != null && list.size() > 0) {
				Iterator it = list.iterator();
				while (it.hasNext()) {
					Object obj[] = (Object[]) it.next();
					if (obj.length > 1 && obj[0] != null) {
						serviceDesc = obj[0].toString();
					}
					if (obj.length >= 2 && obj[1] != null) {
						serviceDesc = serviceDesc + "-->" + obj[1].toString();
					}
					finalList.add(serviceDesc);
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
			// log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return finalList;
	}

	public DischargeSummaryNewTbl getSearchDischargeSummaryDisplay(
			String newDischargeSummaryId) {
		
		DischargeSummaryNewTbl epd = new DischargeSummaryNewTbl();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			epd = (DischargeSummaryNewTbl) session.createQuery(
					"from DischargeSummaryNewTbl e where e.newDischargeSummaryId='"
							+ newDischargeSummaryId + "'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return epd;
	}

	// hari

	public boolean checkDischargeSummary1(String pid, String epid) {
		
		boolean flag = false;
		Session ses = null;
		List list = null;

		try {
			ses = HibernateUtil.getSessionFactory().openSession();
			ses.beginTransaction();
			list = ses.createQuery(
					"from DischargeSummaryNewTbl a where a.episodeDetailsTbl.episodeId ='"
							+ epid + "' and a.patientDetailsTbl.patientId='"
							+ pid + "' ").list();
			if (list != null && list.size() > 0) {
				flag = true;
			}
			ses.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			ses.getTransaction().rollback();
			// log.error(e);
		} finally {
			if (ses.isOpen()) {
				ses.close();
			}
		}
		return flag;
	}

	
	public ArrayList<DischSummServListTbl> getDischareDetailsService(
			String episodeId) {
		
		ArrayList<DischSummServListTbl> epd = new ArrayList<DischSummServListTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			epd = (ArrayList<DischSummServListTbl>) session.createQuery(
					"from DischSummServListTbl e where e.dischargeSummaryNewTbl.episodeDetailsTbl.episodeId='"
							+ episodeId + "' and deleteFlag=0 ").list();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return epd;
	}
	public ArrayList<DischSumNewMedicaTbl> getMedicalTwoDischareDetails(
			String episodeId) {
		
		ArrayList<DischSumNewMedicaTbl> epd = new ArrayList<DischSumNewMedicaTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			epd = (ArrayList<DischSumNewMedicaTbl>) session.createQuery(
					"from DischSumNewMedicaTbl e where e.dischargeSummaryNewTbl.episodeDetailsTbl.episodeId='"
							+ episodeId + "' and deleteFlag=0 ").list();
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();

		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return epd;
	}
	
	//yamini
	public MasterTestParametersTbl getTestParameterById(Integer id) {
	    Session session = null;
	    MasterTestParametersTbl parameter = null;

	    try {
	        session = HibernateUtil.getSessionFactory().openSession();
	        Query query = session.createQuery("from MasterTestParametersTbl where testParamId = :id");
	        query.setParameter("id", id);
	        parameter = (MasterTestParametersTbl) query.uniqueResult();
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        if (session != null && session.isOpen()) {
	            session.close();
	        }
	    }

	    return parameter;
	}
	
}
