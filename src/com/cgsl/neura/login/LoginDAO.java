package com.cgsl.neura.login;

import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.KeyGenTbl;
import com.cgsl.neura.bean.LoginScrollTbl;
import com.cgsl.neura.bean.MasterRoleAssignmentTbl;
import com.cgsl.neura.bean.PasswordHistoryTbl;
import com.cgsl.neura.bean.RoleAssignmentItemsTbl;
import com.cgsl.neura.bean.UserProfileRolesTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.utility.Utility;

@SuppressWarnings({"unchecked","rawtypes"})
public class LoginDAO {
	Logger log						=	Logger.getLogger(LoginDAO.class);
	Utility util					=	Utility.getInstance();
	/**
	 * @return
	 */
	public List getkeygenInfo() {
		List<KeyGenTbl> li			=	null;
		Session session				=	null;
		session					=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry				=	"from KeyGenTbl";
			Query query				=	session.createQuery(qry);
			query.setMaxResults(1);
			li						=	query.list();
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return li;
	}
	
	/**
	 * @return
	 */
	public ArrayList<KeyGenTbl> getIPAddress() {
		ArrayList<KeyGenTbl> list	=	null;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list					=	(ArrayList)session.createQuery("from KeyGenTbl").list();
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}

	/**
	 * @param ul
	 * @return
	 */
	public ArrayList getUserDetails(UserProfilesTbl ul) {
		ArrayList list 				=	null;
		Session session				=	null;
		session					=	HibernateUtil.getSessionFactory().openSession();	
		try {  
			session.beginTransaction();
			String hql = "FROM UserProfilesTbl WHERE userName = :username";
			Query query = session.createQuery(hql);
			query.setParameter("username", ul.getUserName());
			//query.setParameter("password", password);
		//	List result = query.list();
		//	String qry				=	"from UserProfilesTbl where userName='"+ul.getUserName()+"'";
		//	Query queryobj			=	session.createQuery(qry);			
			list					=	(ArrayList) query.list();
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList getAnswer(UserProfilesTbl ul) {
		ArrayList list1 				=	null;
		Session session				=	null;
		session					=	HibernateUtil.getSessionFactory().openSession();	
		try {  
			session.beginTransaction();
			String qry				=	"from UserProfilesTbl where answer='"+ul.getAnswer()+"'";
			Query queryobj			=	session.createQuery(qry);			
			list1					=	(ArrayList) queryobj.list();
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list1;
	}
	
	/**
	 * @return
	 */
	public boolean updateEmployeeFlag() {
		boolean flag				=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String qry				=	"update UserProfilesTbl set expiry=1";
			Query queryobj			=	session.createQuery(qry);
			queryobj.executeUpdate();
			session.getTransaction().commit();
			flag					=	true;
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 * @param bean
	 * @return
	 */
	public boolean updateInvalidAttempts(UserProfilesTbl bean) {
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		boolean flag				=	false;
		try {
			session.beginTransaction();	
			String qry				=	"update UserProfilesTbl set invalidAttempts='"+bean.getInvalidAttempts()+"' where userId='"+bean.getUserId()+"'";
			Query queryobj			=	session.createQuery(qry);
			queryobj.executeUpdate();
			session.getTransaction().commit();
			flag					=	true;
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 * @param ul
	 * @return
	 */
	public ArrayList getRightList(UserProfilesTbl ul) {
		
		ArrayList list 				=	null;
		Session session 			=	null;
		session  				=	HibernateUtil.getSessionFactory().openSession();	
		try {
			session.beginTransaction();
			list=(ArrayList)session.createQuery("from MasterRoleAssignmentTbl where userName='"+ul.getUserName()+"'").list();
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param user
	 * @return
	 */
	public ArrayList getProcess(UserProfilesTbl user) {
		
		ArrayList list				=	null;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			String query			=	"select mr from MasterRoleAssignmentTbl mr where mr.roleAssignmentHeaderTbl.masterRoleTbl.roleId='"+user.getEmpDetailsTbl().getMasterRoleTbl().getRoleId()+"' order by priority,moduleDescription,processDescription";
			Query queryObject	 	=	session.createQuery(query);		
			list					=	(ArrayList)queryObject.list();
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}

	/**
	 * @param bean
	 * @return
	 */
	public ArrayList selectFromDb1(UserProfilesTbl bean) {
		
		ArrayList list				=	null;
		Session session  		=	HibernateUtil.getSessionFactory().openSession();	
		try {
			session.beginTransaction();
			String qry				=	"from UserProfilesTbl where status= 'Active' and userName = '"+bean.getUserName()+"'" ;
			list					=	(ArrayList)session.createQuery(qry).list();
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param bean
	 * @return
	 */
	public boolean updatePasswordDetails(UserProfilesTbl bean) {
		
		boolean flag				=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.merge(bean);
			session.getTransaction().commit();
			flag					= 	true;
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 * @param pht
	 * @return
	 */
	public boolean savaHistoryTabl(PasswordHistoryTbl pht) {
		
		boolean flag				=	false;
		Session session 	 	=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.save(pht);
			session.getTransaction().commit();
			flag 					=	true;
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	
	/**
	 * @param userID
	 * @return
	 */
	public ArrayList getPasswordHistoryDetails(Integer userID) {
		
		ArrayList list				=	null;
		Session session			=	HibernateUtil.getSessionFactory().openSession();	
		try {
			session.beginTransaction();
			String qry				=	"from PasswordHistoryTbl where userProfilesTblByUserId = '"+userID+"'" + "order by historyId desc ";
			Query qryObject			=	session.createQuery(qry).setMaxResults(3);
			list					=	(ArrayList) qryObject.list();	
			session.getTransaction().commit();
		}catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	/**
	 * @param user
	 * @return
	 */
	public ArrayList getProcessForLogin(UserProfilesTbl user,String serverDate) {
		
		ArrayList assignedList		=	new ArrayList();
		ArrayList roleList			=	new ArrayList();
		ArrayList userRoleList		=	new ArrayList();
		ArrayList finList			=	new ArrayList();
		ArrayList mainList			=	new ArrayList();
		SimpleDateFormat sdf 	= 		new SimpleDateFormat(util.getDateFormat());
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			if(user.getUserId() != 1001) {
				userRoleList		=	(ArrayList)session.createQuery(" from UserProfileRolesTbl where userProfilesTbl.userId="+user.getUserId()+" and '"+serverDate+"'>="+util.getDateFunction()+"(validFrom)").list();
				Iterator it 		=	userRoleList.iterator();
				while(it.hasNext()){
					UserProfileRolesTbl userRole=(UserProfileRolesTbl)it.next();
					if(userRole.getValidTo()==null){
						roleList.add(userRole.getMasterRoleTbl().getRoleId());
					}else{
						if(userRole.getValidTo().after(new Date(System.currentTimeMillis())) || sdf.format(userRole.getValidTo()).equals(util.getCurrentServerDate())){
							roleList.add(userRole.getMasterRoleTbl().getRoleId());
						}
					}
				}
			} else {
				roleList			=	(ArrayList)session.createQuery("select masterRoleTbl.roleId from UserProfileRolesTbl where userProfilesTbl.userId="+user.getUserId()+"").list();
			}
			
			Iterator roleIt			=	roleList.iterator();
			ArrayList transactionList	=	null;
			RoleAssignmentItemsTbl rait	=	null;
			while(roleIt.hasNext()) {
				Integer role		=	(Integer)roleIt.next();
				transactionList		=	new ArrayList();
				
				transactionList		=	(ArrayList)session.createQuery("from RoleAssignmentItemsTbl where roleAssignmentHeaderTbl.masterRoleTbl.roleId="+role+"").list();
				Iterator testIt		= 	transactionList.iterator();
				while(testIt.hasNext()) {
					rait	=	(RoleAssignmentItemsTbl)testIt.next();
					assignedList.add(rait);
				}
			}
			
			Hashtable ht			=	new Hashtable();
			Iterator tit			=	assignedList.iterator();
			RoleAssignmentItemsTbl t	=	null;
			RoleAssignmentItemsTbl r	=   null; 
			RoleAssignmentItemsTbl rnew	=	null;
			while(tit.hasNext()) {
				t		=	(RoleAssignmentItemsTbl)tit.next();
				if(ht.containsKey(t.getMasterTransactionTypesTbl().getTransactionTypeId())){
					r	=	(RoleAssignmentItemsTbl)ht.get(t.getMasterTransactionTypesTbl().getTransactionTypeId()); 
					rnew	=	new RoleAssignmentItemsTbl();
					if(r.getCreatePremission()==1 || t.getCreatePremission()==1) {
						rnew.setCreatePremission((byte)1);
					} else {
						rnew.setCreatePremission((byte)0);
					}
					if(r.getUpdatePermission()==1 || t.getUpdatePermission()==1) {
						rnew.setUpdatePermission((byte)1);
					} else {
						rnew.setUpdatePermission((byte)0);
					}
					if(r.getDisplayPremission()==1 || t.getDisplayPremission()==1) {
						rnew.setDisplayPremission((byte)1);
					} else {
						rnew.setDisplayPremission((byte)0);
					}
					rnew.setMasterTransactionTypesTbl(t.getMasterTransactionTypesTbl());
					ht.remove(r.getMasterTransactionTypesTbl().getTransactionTypeId());
					ht.put(rnew.getMasterTransactionTypesTbl().getTransactionTypeId(),rnew);
				} else {
					ht.put(t.getMasterTransactionTypesTbl().getTransactionTypeId(),t);
				}
			}
			Collection c 			= 	ht.values();
			Iterator weIt			= 	c.iterator();
			while(weIt.hasNext()){
				rait		=	(RoleAssignmentItemsTbl)weIt.next();
				MasterRoleAssignmentTbl mra		=	(MasterRoleAssignmentTbl)session.createQuery("select mr from MasterRoleAssignmentTbl mr  where mr.masterTransactionTypesTbl.transactionTypeId='"+rait.getMasterTransactionTypesTbl().getTransactionTypeId()+"' and mr.isScreenDisplay=1 order by mr.priority,mr.subPriority ").uniqueResult();
				
				
				if(mra != null) {
					finList.add(mra);
				}	
			}
			
			Enumeration en			=	ht.keys();
			String transId			=	"";
			while(en.hasMoreElements()) {
				if(!transId.equals("")) {
					transId			=	transId+","+en.nextElement().toString();
				} else {
					transId			=	en.nextElement().toString();
				}
			}
			Iterator mstrIt			=	finList.iterator();
			ArrayList parentList	=	null;
			ArrayList fList			=	new ArrayList();
			MasterRoleAssignmentTbl mainRole	=	null;
			MasterRoleAssignmentTbl mstr		=	null;
			MasterRoleAssignmentTbl subRole	    =	null;
			MasterRoleAssignmentTbl mar 		=	null;
			MasterRoleAssignmentTbl chRole 		=	null;
			ArrayList finalList	=	null;
			ArrayList childList	=	null;
			
				while(mstrIt.hasNext()) {
				mainRole	=	new MasterRoleAssignmentTbl();
				mstr		=	(MasterRoleAssignmentTbl)mstrIt.next();
				
				if(!fList.contains(mstr.getModuleDescription())) {
					fList.add(mstr.getModuleDescription());
					mainRole.setModuleDescription(mstr.getModuleDescription());
					parentList			=	(ArrayList)session.createQuery("select mr.processDescription,mr.subPriority, mr.priority from MasterRoleAssignmentTbl mr where mr.masterTransactionTypesTbl.transactionTypeId in ("+transId+") and mr.moduleDescription='"+mstr.getModuleDescription()+"'  and  mr.isScreenDisplay=1  group by mr.priority, mr.processDescription,mr.subPriority having mr.subPriority>0 order by mr.priority, mr.subPriority ").list();
				   
					  
					
					Iterator prntIt		=	parentList.iterator();
					finalList	=	new ArrayList();
					childList	=	new ArrayList();
					while(prntIt.hasNext()) {
						subRole	=	new MasterRoleAssignmentTbl();
						Object[] prnt	=	(Object[])prntIt.next();
						
						subRole.setProcessDescription(prnt[0].toString()); // mr.masterTransactionTypesTbl.transactionTypeId in ("+transId+") and mr.processDescription='"+prnt[0].toString()+"'
						childList		=	(ArrayList)session.createQuery("from MasterRoleAssignmentTbl mr where  mr.masterTransactionTypesTbl.transactionTypeId in ("+transId+") and mr.processDescription='"+prnt[0].toString()+"'  and  mr.isScreenDisplay=1 order by  mr.priority ,mr.subPriority , mr.subPriorityInner ").list();					
						
						ArrayList chList = new ArrayList();
						Iterator chIt	=	childList.iterator();
						while(chIt.hasNext()){
							mar = new MasterRoleAssignmentTbl();
							chRole = (MasterRoleAssignmentTbl)chIt.next();
							RoleAssignmentItemsTbl car	=	(RoleAssignmentItemsTbl)ht.get(chRole.getMasterTransactionTypesTbl().getTransactionTypeId());
							
							mar.setMasterTransactionTypesTbl(chRole.getMasterTransactionTypesTbl());
							mar.setPriority(chRole.getPriority());
							mar.setSubPriority(chRole.getSubPriority());
							mar.setSubPriorityInner(chRole.getSubPriorityInner());
							mar.setModuleDescription(chRole.getModuleDescription());
							mar.setProcessDescription(chRole.getProcessDescription());
							if(car.getCreatePremission()==0){
								mar.setCreateDesc("");
								mar.setCreateUrl("");
							} else {
								mar.setCreateDesc(chRole.getCreateDesc());
								mar.setCreateUrl(chRole.getCreateUrl());
							}
							if(car.getDisplayPremission()==0){
								mar.setDisplayDesc("");
								mar.setDisplayUrl("");
							} else{
								mar.setDisplayDesc(chRole.getDisplayDesc());
								mar.setDisplayUrl(chRole.getDisplayUrl());
							}
							if(car.getUpdatePermission()==0){
								mar.setUpdateDesc("");
								mar.setUpdateUrl("");
							} else {
								mar.setUpdateDesc(chRole.getUpdateDesc());
								mar.setUpdateUrl(chRole.getUpdateUrl());
							}
							chList.add(mar);
							
						}
						
						Vector bSetOne	=  	new Vector(chList);
						subRole.setRole(bSetOne);
						finalList.add(subRole);
					}
					Vector aSetOne		= 	new Vector(finalList);
					mainRole.setRole(aSetOne);
					 
					mainList.add(mainRole);
				}	
			}
			
			session.getTransaction().commit();
			
			roleList.clear();
			assignedList.clear();
			finList.clear();
			userRoleList.clear();
			fList.clear();
			ht.clear();
			
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return mainList;
	}
	
	/**
	 * @param user
	 * @return
	 */
	public Hashtable getPermissionsForLogin(UserProfilesTbl user,String serverDate) {
		
		ArrayList assignedList		=	new ArrayList();
		ArrayList roleList			=	new ArrayList();
		ArrayList userRoleList		=	new ArrayList();
		Hashtable ht				=	new Hashtable();
		SimpleDateFormat sdf 		= 		new SimpleDateFormat(util.getDateFormat());
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			UserProfileRolesTbl userRole	=	null;
			if(user.getUserId() != 1001) {
				userRoleList		=	(ArrayList)session.createQuery(" from UserProfileRolesTbl where userProfilesTbl.userId="+user.getUserId()+" and '"+serverDate+"'>="+util.getDateFunction()+"(validFrom)").list();
				Iterator it 		=	userRoleList.iterator();
				while(it.hasNext()){
					userRole	=	(UserProfileRolesTbl)it.next();
					if(userRole.getValidTo()==null){
						roleList.add(userRole.getMasterRoleTbl().getRoleId());
					}else{
						if(userRole.getValidTo().after(new Date(System.currentTimeMillis())) || sdf.format(userRole.getValidTo()).equals(util.getCurrentServerDate())){
							roleList.add(userRole.getMasterRoleTbl().getRoleId());
						}
					}
				}
			} else {
				roleList			=	(ArrayList)session.createQuery("select masterRoleTbl.roleId from UserProfileRolesTbl where userProfilesTbl.userId="+user.getUserId()+"").list();
			}
			
			Iterator roleIt			=	roleList.iterator();
			ArrayList transactionList	=	null;
			RoleAssignmentItemsTbl rait	=   null;
			while(roleIt.hasNext()) {
				Integer role		=	(Integer)roleIt.next();
				transactionList		=	new ArrayList();
				
				transactionList		=	(ArrayList)session.createQuery("from RoleAssignmentItemsTbl where roleAssignmentHeaderTbl.masterRoleTbl.roleId="+role+"").list();
				
				Iterator testIt		= 	transactionList.iterator();
				while(testIt.hasNext()) {
					rait	=	(RoleAssignmentItemsTbl)testIt.next();
					assignedList.add(rait);
				}
			}
			
			
			Iterator tit					=	assignedList.iterator();
			RoleAssignmentItemsTbl t		=	null;
			RoleAssignmentItemsTbl r		=	null;
			RoleAssignmentItemsTbl rnew		=	null;
			while(tit.hasNext()) {
				t		=	(RoleAssignmentItemsTbl)tit.next();
				if(ht !=null && t!=null && t.getMasterTransactionTypesTbl()!=null && ht.containsKey(t.getMasterTransactionTypesTbl().getTransactionTypeId())){
					r	=	(RoleAssignmentItemsTbl)ht.get(t.getMasterTransactionTypesTbl().getTransactionTypeId()); 
					rnew	=	new RoleAssignmentItemsTbl();
					if(r.getCreatePremission()==1 || t.getCreatePremission()==1) {
						rnew.setCreatePremission((byte)1);
					} else {
						rnew.setCreatePremission((byte)0);
					}
					if(r.getUpdatePermission()==1 || t.getUpdatePermission()==1) {
						rnew.setUpdatePermission((byte)1);
					} else {
						rnew.setUpdatePermission((byte)0);
					}
					if(r.getDisplayPremission()==1 || t.getDisplayPremission()==1) {
						rnew.setDisplayPremission((byte)1);
					} else {
						rnew.setDisplayPremission((byte)0);
					}
					if(r.getMasterPermission()==1 || t.getMasterPermission()==1) {
						rnew.setMasterPermission((byte)1);
					} else {
						rnew.setMasterPermission((byte)0);
					}
					if(r.getBusinessMaskingPermission()==1 || t.getBusinessMaskingPermission()==1) {
						rnew.setBusinessMaskingPermission((byte)1);
					} else {
						rnew.setBusinessMaskingPermission((byte)0);
					}
					rnew.setMasterTransactionTypesTbl(t.getMasterTransactionTypesTbl());
					ht.remove(r.getMasterTransactionTypesTbl().getTransactionTypeId());
					ht.put(rnew.getMasterTransactionTypesTbl().getTransactionTypeId(),rnew);
				} else {
					ht.put(t.getMasterTransactionTypesTbl().getTransactionTypeId(),t);
				}
			}
			session.getTransaction().commit();
			roleList.clear();
			assignedList.clear();
			userRoleList.clear();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
	}
	
	
	public boolean saveScrollForUser(UserProfilesTbl user,HttpServletRequest request){
		boolean flag			=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			Date sysDate=new Date(System.currentTimeMillis());
			Calendar cal=Calendar.getInstance();
			cal.setTime(sysDate);
			cal.add(Calendar.SECOND, -1);
			session.beginTransaction();
			List<LoginScrollTbl> list=session.createQuery("from LoginScrollTbl where userProfilesTbl.userId='"+user.getUserId()+"' and checkOut is null").list();
			for(LoginScrollTbl l:list){
				l.setCheckOut(cal.getTime());
				session.update(l);
			}
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			 InetAddress addr = java.net.InetAddress.getLocalHost();
			 String username1 = System.getProperty("user.name");
			String ipUsername = addr+"-"+username1;
			LoginScrollTbl userLogin=new LoginScrollTbl();
			userLogin.setUserProfilesTbl(user);
			userLogin.setCheckIn(sysDate);
			userLogin.setGeneratedDate(sysDate);
			userLogin.setGeneratedBy(genBy);
			userLogin.setIpUsername(ipUsername);
			userLogin.setIpAddress(Utility.getClientIpAddress(request));
			session.save(userLogin);
			flag=true;
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}	
	
	public boolean upadteScrollCheckOut(UserProfilesTbl user){
		boolean flag			=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			Date sysDate=new Date(System.currentTimeMillis());
			Calendar cal=Calendar.getInstance();
			cal.setTime(sysDate);
			cal.add(Calendar.SECOND, -1);
			session.beginTransaction();
			List<LoginScrollTbl> list=session.createQuery("from LoginScrollTbl where userProfilesTbl.userId='"+user.getUserId()+"' and checkOut is null").list();
			for(LoginScrollTbl l:list){
				l.setCheckOut(cal.getTime());
				session.update(l);
				flag=true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}	
	public boolean checkOutForUser(UserProfilesTbl user){
		boolean flag			=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			Date sysDate=new Date(System.currentTimeMillis());
			Calendar cal=Calendar.getInstance();
			cal.setTime(sysDate);
			cal.add(Calendar.SECOND, -1);
			session.beginTransaction();
			List<LoginScrollTbl> list=session.createQuery("from LoginScrollTbl where userProfilesTbl.userId='"+user.getUserId()+"' and checkOut is null").list();
			
			if(list.size()>0){
				flag=true;
			}
			for(LoginScrollTbl lgn:list){
				lgn.setCheckOut(sysDate);
				util.update(lgn);
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;}
	public LoginScrollTbl getAlreadyLoginDetails(int user) {
		
		Session session 					= 	null;
		LoginScrollTbl	bean				=	null;
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			bean=(LoginScrollTbl)session.createQuery("from LoginScrollTbl where userProfilesTbl.userId='"+user+"' and checkOut is null").uniqueResult();
			session.getTransaction().commit();
		}catch (Exception e) {	
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return bean;
	}
	public boolean withSameIpForUser(UserProfilesTbl user,String ipUsername,String ipAddress){
		boolean flag			=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			Date sysDate=new Date(System.currentTimeMillis());
			Calendar cal=Calendar.getInstance();
			cal.setTime(sysDate);
			cal.add(Calendar.SECOND, -1);
			session.beginTransaction();
			List<LoginScrollTbl> list=session.createQuery("from LoginScrollTbl where userProfilesTbl.userId='"+user.getUserId()+"'  and ipUsername='"+ipUsername+"' and ipAddress='"+ipAddress+"' and checkOut is null").list();
			
			if(list.size()>0){
				flag=true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public boolean getReLoginDetails(UserProfilesTbl user,String ipUsername) {
		boolean flag			=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			Date sysDate=new Date(System.currentTimeMillis());
			Calendar cal=Calendar.getInstance();
			cal.setTime(sysDate);
			cal.add(Calendar.SECOND, -1);
			session.beginTransaction();
			List<LoginScrollTbl> list=session.createQuery("from LoginScrollTbl where userProfilesTbl.userId='"+user.getUserId()+"' and ipUsername='"+ipUsername+"' and checkOut is null").list();
			for(LoginScrollTbl l:list){
				l.setCheckOut(cal.getTime());
				session.update(l);
			}
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			 InetAddress addr = java.net.InetAddress.getLocalHost();
			 String username1 = System.getProperty("user.name");
			String ipUsername1 = addr+"-"+username1;
			//Saving Scroll
			LoginScrollTbl userLogin=new LoginScrollTbl();
			userLogin.setUserProfilesTbl(user);
			userLogin.setCheckIn(sysDate);
			userLogin.setGeneratedDate(sysDate);
			userLogin.setGeneratedBy(genBy);
			userLogin.setIpUsername(ipUsername1);
			session.save(userLogin);
			flag=true;
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}	
	public boolean withSameIpForUser(UserProfilesTbl user,String ipUsername){
		boolean flag			=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			Date sysDate=new Date(System.currentTimeMillis());
			Calendar cal=Calendar.getInstance();
			cal.setTime(sysDate);
			cal.add(Calendar.SECOND, -1);
			session.beginTransaction();
			List<LoginScrollTbl> list=session.createQuery("from LoginScrollTbl where userProfilesTbl.userId='"+user.getUserId()+"'  and ipUsername='"+ipUsername+"'  and checkOut is null").list();
			
			if(list.size()>0){
				flag=true;
			}
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public boolean saveScrollForUser(UserProfilesTbl user){
		boolean flag			=	false;
		Session session			=	HibernateUtil.getSessionFactory().openSession();
		try{
			Date sysDate=new Date(System.currentTimeMillis());
			Calendar cal=Calendar.getInstance();
			cal.setTime(sysDate);
			cal.add(Calendar.SECOND, -1);
			session.beginTransaction();
			List<LoginScrollTbl> list=session.createQuery("from LoginScrollTbl where userProfilesTbl.userId='"+user.getUserId()+"' and checkOut is null").list();
			for(LoginScrollTbl l:list){
				l.setCheckOut(cal.getTime());
				session.update(l);
			}
			String genBy				=	user.getUserName()+"-";
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl()!=null){
				genBy				=	genBy+user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getFirstName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMiddleName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getMiddleName();
			}
			if(user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
				genBy				=	genBy+" "+user.getEmpDetailsTbl().getLastName();
			}
			//Saving Scroll
			LoginScrollTbl userLogin=new LoginScrollTbl();
			userLogin.setUserProfilesTbl(user);
			userLogin.setCheckIn(sysDate);
			userLogin.setGeneratedDate(sysDate);
			userLogin.setGeneratedBy(genBy);
			session.save(userLogin);
			flag=true;
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}	
	
}