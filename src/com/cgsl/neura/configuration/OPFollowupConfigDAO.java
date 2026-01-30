package com.cgsl.neura.configuration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DivisionLocationAssignmentTbl;
import com.cgsl.neura.bean.LocationSeAssignmentTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterServiceEntityTbl;
import com.cgsl.neura.bean.OPFollowupConfigTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.EntityWithPageCount;

@SuppressWarnings({ "unchecked", "rawtypes" })
public class OPFollowupConfigDAO {
	org.apache.log4j.Logger log = Logger.getLogger(OPFollowupConfigDAO.class);

	public ArrayList<OPFollowupConfigTbl> displayOPFollowupConfig(int opFollowupId) {

		Session session = null;
		ArrayList<OPFollowupConfigTbl> list = new ArrayList<OPFollowupConfigTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry = "from OPFollowupConfigTbl where opFollowupId='" + opFollowupId + "'";
			Query objqry = session.createQuery(qry);
			list = (ArrayList<OPFollowupConfigTbl>) objqry.list();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}

	public EntityWithPageCount search(Long pageNo, int pageSize, String searchString, int sortColumn,
			String sortDirection, String count) {

		List<OPFollowupConfigTbl> screeningList = null;
		int size = 0;
		Session session = null;
		try {
			boolean firstClause = true;
			boolean firstClause1 = true;
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			StringBuffer queryBuf = new StringBuffer("from OPFollowupConfigTbl e ");
			if (searchString != null && !searchString.equals("")) { queryBuf.append(firstClause1 ? " where " : " and "); // need to check the null condition for the Emp and Department
				//queryBuf.append(firstClause ? " where " : " and e.masterDepartmentTbl.deptId is null or  e.empDetailsTbl.employeeId is null "); 
				queryBuf.append(" ((UPPER(e.masterFollowupTypeTbl.followupTypeDesc) like '%" + searchString
						+ "%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%" + searchString
						+ "%') or (UPPER(e.masterLocationTbl.locationDesc) like '%" + searchString
						+ "%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%" + searchString
						+ "%') or (UPPER(e.empDetailsTbl.firstName) like '%" + searchString
						+ "%') or (UPPER(e.empDetailsTbl.middleName) like '%" + searchString
						+ "%') or (UPPER(e.empDetailsTbl.lastName) like '%" + searchString + "%'))");
				firstClause = false;
			}

			switch (sortColumn) {
			case 1:
				queryBuf.append(" order by e.masterFollowupTypeTbl.followupTypeDesc " + sortDirection + "");
				break;
			case 2:
				queryBuf.append(" order by e.masterDepartmentTbl.departmentDesc " + sortDirection + "");
				
				break;
			case 3:
				queryBuf.append(" order by e.empDetailsTbl.masterTitleTbl.titleDesc " + sortDirection + "");
				break;
			case 4:
				queryBuf.append(" order by e.masterLocationTbl.locationDesc " + sortDirection + "");
				break;
			case 5:
				queryBuf.append(" order by e.masterServiceEntityTbl.serviceEntityDesc " + sortDirection + "");
				break;
			case 6:
				queryBuf.append(" order by e.generatedBy " + sortDirection + "");
				break;
			case 7:
				queryBuf.append(" order by e.generatedDateTime " + sortDirection + "");

			}
			StringBuffer queryBuf1 = new StringBuffer(" select count(e.opFollowupId) from OPFollowupConfigTbl e ");
			if (searchString != null && !searchString.equals("")) {
				queryBuf1.append(firstClause1 ? " where " : " and "); // count and query should be equal 
				
				queryBuf1.append(" ((UPPER(e.masterFollowupTypeTbl.followupTypeDesc) like '%" + searchString
						+ "%') or (UPPER(e.masterDepartmentTbl.departmentDesc) like '%" + searchString
						+ "%') or (UPPER(e.masterLocationTbl.locationDesc) like '%" + searchString
						+ "%') or (UPPER(e.masterServiceEntityTbl.serviceEntityDesc) like '%" + searchString
						+ "%') or (UPPER(e.empDetailsTbl.firstName) like '%" + searchString
						+ "%') or (UPPER(e.empDetailsTbl.middleName) like '%" + searchString
						+ "%') or (UPPER(e.empDetailsTbl.lastName) like '%" + searchString + "%'))");
				firstClause1 = false;
			}
			Long listSize = (Long) session.createQuery(queryBuf1.toString()).uniqueResult();
			if (listSize != null) {
				size = listSize.intValue();
			}
			String query = queryBuf.toString();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<OPFollowupConfigTbl>) qry.list();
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

}