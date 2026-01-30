package com.cgsl.neura.finance;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.DiscountHeaderTbl;
import com.cgsl.neura.bean.DiscountServiceDetailsTbl;
import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.EpisodeServiceRenderedTbl;
import com.cgsl.neura.bean.IpdPackageHdrPatientTbl;
import com.cgsl.neura.bean.MasterDepartmentTbl;
import com.cgsl.neura.bean.MasterGenderTbl;
import com.cgsl.neura.bean.MasterMaterialGroupSpTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PatientDetailsTbl;
import com.cgsl.neura.bean.PatientPaymentApportionmentTbl;
import com.cgsl.neura.bean.PatientPaymentHeaderTbl;
import com.cgsl.neura.login.HibernateUtil;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","unlikely-arg-type","rawtypes"})

public class DiscountTypeDao {
	Utility util = Utility.getInstance();
	org.apache.log4j.Logger log = Logger.getLogger(DiscountTypeDao.class);

	public String getEpisodeId(String patId) {
		
		String epdId = "";
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			epdId = (String) session
					.createQuery(
							"select e.episodeId from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId='"
									+ patId + "' and e.status='open'")
					.uniqueResult();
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
		return epdId;
	}
	
	//added method
	public String selectEpisodeType(String patientId,String episodeId) {
		
		String episodeType				=	"";
		Session session 				=	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			episodeType								=	(String)session.createQuery(" select e.episodeType from EpisodeDetailsTbl e where e.patientDetailsTbl.patientId	=:patId and e.episodeId	=:epiId and e.status='open'")
														.setParameter("patId", patientId)
														.setParameter("epiId", episodeId).uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return episodeType;
	}
	
	//added method for billHeadWiseDiscount
	public Hashtable<String, ArrayList<String>> getDiscountList(String patientId , String episodeId,String payer)
	{
		log.info("-----------------getDiscountList--------------------");
		ArrayList 		list		=	null;
		String 			query 		= 	"";
		Hashtable<String, ArrayList<String>> ht  = new  Hashtable<String,ArrayList<String>>();
		Session 			session 			 =	HibernateUtil.getSessionFactory().openSession();
		try{
			session.beginTransaction();
			// changed by anilkumar .. 
			query =	"select * from table(fun_billHead_discount('"+patientId+"','"+episodeId+"')) as tab(v_service_rendered_id,v_material_service_sp_id,v_material_group_sp_id,v_service_alias,v_patient_id,v_episode_id,v_service_group_description,v_sub_head_description,v_gross_amt,v_bill_heads_id ) order by v_sub_head_description";
			
			list	=	(ArrayList)session.createSQLQuery(query).list();
			if(list!= null && list.size()>0){
				Iterator itr = list.iterator();
				while(itr.hasNext()){
					Object[] obj = (Object[])itr.next();
					if(obj[6]!= null && obj[7]!= null & !payer.equals("0110000006")) {
						if( "1".equals(obj[10].toString())){
							if(ht.containsKey(obj[7].toString())){
								ArrayList<String> al = ht.get(obj[7].toString());
								al.add(obj[0].toString()+"&&"+obj[1].toString()+"&&"+obj[2].toString()+"&&"+obj[6].toString()+"&&"+obj[7].toString()+"&&"+obj[8].toString()+"&&"+obj[9].toString());
								ht.put(obj[7].toString(), al);
							}else{
								ArrayList<String> al =  new ArrayList<String>();
								al.add(obj[0].toString()+"&&"+obj[1].toString()+"&&"+obj[2].toString()+"&&"+obj[6].toString()+"&&"+obj[7].toString()+"&&"+obj[8].toString()+"&&"+obj[9].toString());
								ht.put(obj[7].toString(),al);
							}
					    }
					}else if(obj[6]!= null && obj[7]!= null){
						if(ht.containsKey(obj[7].toString())){
							ArrayList<String> al = ht.get(obj[7].toString());
							al.add(obj[0].toString()+"&&"+obj[1].toString()+"&&"+obj[2].toString()+"&&"+obj[6].toString()+"&&"+obj[7].toString()+"&&"+obj[8].toString()+"&&"+obj[9].toString());
							ht.put(obj[7].toString(), al);
						}else{
							ArrayList<String> al =  new ArrayList<String>();
							al.add(obj[0].toString()+"&&"+obj[1].toString()+"&&"+obj[2].toString()+"&&"+obj[6].toString()+"&&"+obj[7].toString()+"&&"+obj[8].toString()+"&&"+obj[9].toString());
							ht.put(obj[7].toString(),al);
						}	
					}
				}
			}
			
			session.getTransaction().commit();
		}catch(Exception e){
			session.getTransaction().rollback();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return ht;
		
	}
	public ArrayList selectFromDb(String patId, String epiId) {
		
		ArrayList list = new ArrayList();
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			
			long condoctor = 0;
			String conname = "";
			String eid = "";
			String pid = "";
			double count7 = 0;
			double totAmt = 0;
			StringBuffer sql = new StringBuffer(
					"from EpisodeServiceRenderedTbl e where e.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId "
							+ "from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"
							+ patId
							+ "' and p.episodeDetailsTbl.episodeId='"
							+ epiId
							+ "') "
							+ " and e.patientDetailsTbl.patientId='"
							+ patId
							+ "' and e.episodeDetailsTbl.episodeId='"
							+ epiId
							+ "' and e.discountFlag=0 and e.deleteFlag=1");
			if (epiId.startsWith("IP") || epiId.startsWith("DC")) {
				sql.append("and e.serviceAvail=1");
			}else{
				sql.append("and e.paymentFlag=0");
			}
			List newlist = session.createQuery(sql.toString()).list();
			Iterator it = newlist.iterator();
			while (it.hasNext()) {
				
				EpisodeServiceRenderedTbl eps = (EpisodeServiceRenderedTbl) it.next();
				pid = eps.getPatientDetailsTbl().getPatientId();
				eid = eps.getEpisodeDetailsTbl().getEpisodeId();
				if (eps.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {
					condoctor = eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId();
					EmpDetailsTbl emp = (EmpDetailsTbl) session.createQuery("from EmpDetailsTbl e where e.employeeId="+ condoctor + "").uniqueResult();
					String firstName 	= "";
					String middleName 	= "";
					String lastName 	= "";
					if (emp.getFirstName() != null && !emp.getFirstName().equals("")) {
						firstName = emp.getFirstName();
					}
					if (emp.getMiddleName() != null && !emp.getMiddleName().equals("")) {
						middleName = emp.getMiddleName();
					}
					if (emp.getLastName() != null && !emp.getLastName().equals("")) {
						lastName = emp.getLastName();
					}
					conname = firstName + ' ' + middleName + ' ' + lastName;
				}
				String payersqry = "select sum(serviceAmount*quantity),sum(minAmount*quantity) from DietServicePlanMaterialTbl d where d.dietPlanTbl.dietPlanId in (select dietPlanId from DietPlanTbl l where l.patientDetailsTbl.patientId='"
						+ pid
						+ "' and l.episodeDetailsTbl.episodeId='"
						+ eid
						+ "') and d.isServiceGiven=1";
				ArrayList dlist = (ArrayList) session.createQuery(payersqry)
						.list();
				
				Iterator dit = dlist.iterator();
				while (dit.hasNext()) {
					Object[] obj = (Object[]) dit.next();
					if (obj[0] != null) {
						count7 = Double.parseDouble((String.valueOf(obj[0])));
					}
				}
				DiscountServiceDetailsTbl pbill = new DiscountServiceDetailsTbl();
				PatientDetailsTbl pat = new PatientDetailsTbl();
				EpisodeDetailsTbl epi = new EpisodeDetailsTbl();
				DiscountHeaderTbl head = new DiscountHeaderTbl();
				EmpDetailsTbl empDetail = new EmpDetailsTbl();
				MasterGenderTbl gender = new MasterGenderTbl();
				MasterMaterialGroupSpTbl maGroup = new MasterMaterialGroupSpTbl();
				MsMatServiceHeaderSpTbl maService = new MsMatServiceHeaderSpTbl();
				MasterDepartmentTbl dept = new MasterDepartmentTbl();
				pat.setPatientId(pid);
				epi.setRefDoctor(eps.getEpisodeDetailsTbl().getRefDoctor());
				epi.setRefHospital(eps.getEpisodeDetailsTbl().getRefHospital());
				empDetail.setFirstName(conname);
				epi.setEmpDetailsTbl(empDetail);
				gender.setGenderDesc(eps.getPatientDetailsTbl()
						.getMasterGenderTbl().getGenderDesc());
				pat.setMasterGenderTbl(gender);
				SimpleDateFormat sdf = new SimpleDateFormat(
						util.getDateFormat());
				if (eps.getPatientDetailsTbl().getDob() != null) {
					String age = util.convertDatetoAge(sdf.format(eps
							.getPatientDetailsTbl().getDob()));
					pbill.setAge(age);
				}
				pat.setCorrHsno(eps.getPatientDetailsTbl().getCorrHsno());
				pat.setCorrStreet(eps.getPatientDetailsTbl().getCorrStreet());
				pat.setCorrCity(eps.getPatientDetailsTbl().getCorrCity());
				String fName = "";
				String mName = "";
				String lName = "";
				if (eps.getPatientDetailsTbl().getFirstName() != null
						&& !eps.getPatientDetailsTbl().getFirstName()
								.equals("")) {
					fName = eps.getPatientDetailsTbl().getFirstName();
				}
				if (eps.getPatientDetailsTbl().getMiddleName() != null
						&& !eps.getPatientDetailsTbl().getMiddleName()
								.equals("")) {
					mName = eps.getPatientDetailsTbl().getMiddleName();
				}
				if (eps.getPatientDetailsTbl().getLastName() != null
						&& !eps.getPatientDetailsTbl().getLastName().equals("")) {
					lName = eps.getPatientDetailsTbl().getLastName();
				}
				pat.setFirstName(fName + " " + mName + " " + lName);
				if (eps.getMsMatServiceHeaderSpTbl() != null) {
					maService.setMaterialServiceSpId(eps
							.getMsMatServiceHeaderSpTbl()
							.getMaterialServiceSpId());
					maService.setMaterialDesc(eps.getMsMatServiceHeaderSpTbl()
							.getMaterialDesc());
					pbill.setMsMatServiceHeaderSpTbl(maService);
				}
				if (eps.getMasterMaterialGroupSpTbl() != null) {
					maGroup.setMaterialGroupSpId(eps
							.getMasterMaterialGroupSpTbl()
							.getMaterialGroupSpId());
					maGroup.setMaterialGroupSpDesc(eps
							.getMasterMaterialGroupSpTbl()
							.getMaterialGroupSpDesc());
					pbill.setMasterMaterialGroupSpTbl(maGroup);
				}
				pbill.setEpisodeServiceRenderedTbl(eps);
				if (eps.getMasterDepartmentTbl() != null) {
					dept.setDeptId(Integer.parseInt(eps
							.getMasterDepartmentTbl().getDeptId().toString()));
					pbill.setMasterDepartmentTbl(dept);
				}
				if (count7 != 0) {
					pbill.setDietBillAmount(count7);
				} else {
					pbill.setDietBillAmount(0.00);
				}
				if (epiId.startsWith("IP") || epiId.startsWith("DC")) {
						pbill.setServicePrice(eps.getServicePrice() * eps.getConfirmedQty());
						totAmt = totAmt + (eps.getServicePrice() * eps.getConfirmedQty());
				}else{
					pbill.setServicePrice(eps.getServicePrice() * eps.getQuantity());
					totAmt = totAmt + (eps.getServicePrice() * eps.getQuantity());
				}
				pbill.setMsMatServiceHeaderSpTbl(maService);
				pbill.setBillAmount(totAmt);
				head.setPatientDetailsTbl(pat);
				pbill.setDiscountHeaderTbl(head);
				epi.setEpisodeId(eid);
				head.setEpisodeDetailsTbl(epi);
				list.add(pbill);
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
		return list;
	}

	public ArrayList fetchDataFromDB(String discId) {
		
		ArrayList list = new ArrayList();
		ArrayList disList = new ArrayList();
		ArrayList billList = new ArrayList();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			disList = (ArrayList) session.createQuery("from DiscountServiceDetailsTbl d where d.discountHeaderTbl.discountId='"+ discId + "'").list();
			Iterator it = disList.iterator();
			while (it.hasNext()) {
				DiscountServiceDetailsTbl dis = (DiscountServiceDetailsTbl) it.next();
				String billNo = "";
				billList = (ArrayList) session.createQuery("select p.receiptId from PaymentDetailsTbl p where p.discountHeaderTbl.discountId='"+ dis.getDiscountHeaderTbl().getDiscountId() + "'").list();
				if (billList != null && billList.size() > 0) {
					Iterator pit = billList.iterator();
					while (pit.hasNext()) {
						billNo = (String) pit.next();
						if (dis.getBillNo() != null && !dis.getBillNo().equals("")) {
							dis.setBillNo(billNo);
						}
					}
				}
				dis.setBillNo(billNo);
				list.add(dis);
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
		return list;
	}

	public boolean insertintoDischeader(DiscountHeaderTbl discvo) {
		
		boolean flag = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			session.save(discvo);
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

	public void insertintodiscService(DiscountServiceDetailsTbl divo) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			
			session.beginTransaction();
			session.save(divo);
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
	}

	public void updateServiceRenderedTable(Integer serID,
			EpisodeServiceRenderedTbl desrVO) {
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Query ss = session
					.createQuery("update EpisodeServiceRenderedTbl t set t.discountFlag = '"
							+ desrVO.getDiscountFlag()
							+ "',t.discountHeaderTbl.discountId ='"
							+ desrVO.getDiscountHeaderTbl().getDiscountId()
							+ "' where serviceRenderedId = " + serID + "");
			ss.executeUpdate();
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
	}

	public boolean updateServRenderedTable(ArrayList serList,
			EpisodeServiceRenderedTbl desrVO) {
		
		boolean flagBool = false;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			for (int jj = 0; jj < serList.size(); jj++) {
				session.beginTransaction();
				EpisodeServiceRenderedTbl bean = (EpisodeServiceRenderedTbl) serList
						.get(jj);
				Query ss = session
						.createQuery("update EpisodeServiceRenderedTbl t SET t.discountFlag ="
								+ desrVO.getDiscountFlag()
								+ ",t.discountHeaderTbl.discountId ='"
								+ desrVO.getDiscountHeaderTbl().getDiscountId()
								+ "' where t.serviceRenderedId = "
								+ bean.getServiceRenderedId() + "");
				int row = ss.executeUpdate();

				if (row > 0) {
					flagBool = true;
				}
				session.getTransaction().commit();
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return flagBool;
	}

	public boolean insertIntoDb(ArrayList a2) {
		
		boolean flag = false;
		Iterator it = a2.iterator();
		Session session1 = HibernateUtil.getSessionFactory().openSession();
		try {
			session1.beginTransaction();
			while (it.hasNext()) {
				DiscountServiceDetailsTbl pab = (DiscountServiceDetailsTbl) it.next();
				session1.save(pab);
				flag = true;
			}
			session1.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session1.getTransaction().rollback();
		} finally {
			if (session1.isOpen()) {
				session1.close();
			}
		}
		return flag;
	}

	public ArrayList getTotalServiceList(String patientId, String episodeId) {
		
		ArrayList list = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String sql = "from EpisodeServiceRenderedTbl e where e.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId "
					+ "from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"
					+ patientId
					+ "' and p.episodeDetailsTbl.episodeId='"
					+ episodeId
					+ "') "
					+ " and e.patientDetailsTbl.patientId='"
					+ patientId
					+ "' and e.episodeDetailsTbl.episodeId='"
					+ episodeId
					+ "' and e.discountFlag=0 and e.deleteFlag=1";
			list = (ArrayList) session.createQuery(sql).list();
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
	
	/*
	 * @author : uday
	 * @input String : patientId, EpisodeId
	 * @return: PatientPaymentApportionmentTbl
	 * */
	public ArrayList<PatientPaymentApportionmentTbl> getPatientApportionmentList(String patientId, String episodeId){
		
		ArrayList<PatientPaymentApportionmentTbl> list = new ArrayList<PatientPaymentApportionmentTbl>();
		Session session = HibernateUtil.getSessionFactory().openSession();
		
		try{
			session.beginTransaction();
			String query ="from PatientPaymentApportionmentTbl p where p.patientDetailsTbl.patientId='"+patientId+"' and p.episodeDetailsTbl.episodeId='"+episodeId+"' and p.episodeServiceRenderedTbl.serviceRenderedId in (select e.serviceRenderedId from EpisodeServiceRenderedTbl e where e.patientDetailsTbl.patientId='"+patientId+"' and e.episodeDetailsTbl.episodeId='"+episodeId+"' and e.discountFlag=0 and (e.paymentFlag=0 or (e.paymentFlag=1 and e.partialFlag=1))) ";
			list = (ArrayList<PatientPaymentApportionmentTbl>)session.createQuery(query).list();
			session.getTransaction().commit();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}

	public ArrayList getDataFromEpisodeServiceList(ArrayList<EpisodeServiceRenderedTbl> epList) {
		
		ArrayList<DiscountServiceDetailsTbl> list = new ArrayList();
		double totAmt = 0;
		try {
			for (EpisodeServiceRenderedTbl bean : epList) {
				DiscountServiceDetailsTbl pbill = new DiscountServiceDetailsTbl();
				PatientDetailsTbl pat = new PatientDetailsTbl();
				EpisodeDetailsTbl epi = new EpisodeDetailsTbl();
				DiscountHeaderTbl head = new DiscountHeaderTbl();
				EmpDetailsTbl empDetail = new EmpDetailsTbl();
				MasterGenderTbl gender = new MasterGenderTbl();
				MasterMaterialGroupSpTbl maGroup = new MasterMaterialGroupSpTbl();
				MsMatServiceHeaderSpTbl maService = new MsMatServiceHeaderSpTbl();
				MasterDepartmentTbl dept = new MasterDepartmentTbl();
				if (bean.getDiscountFlag() == 0 && bean.getServiceAvail() == 1) {
					if (bean.getPatientDetailsTbl() != null) {
						String fName = "";
						String mName = "";
						String lName = "";
						pat.setPatientId(bean.getPatientDetailsTbl().getPatientId());
						if (bean.getPatientDetailsTbl().getFirstName() != null && !bean.getPatientDetailsTbl().getFirstName().equals("")) {
							fName = bean.getPatientDetailsTbl().getFirstName();
						}
						if (bean.getPatientDetailsTbl().getMiddleName() != null && !bean.getPatientDetailsTbl().getMiddleName().equals("")) {
							mName = bean.getPatientDetailsTbl().getMiddleName();
						}
						if (bean.getPatientDetailsTbl().getLastName() != null && !bean.getPatientDetailsTbl().getLastName().equals("")) {
							lName = bean.getPatientDetailsTbl().getLastName();
						}
						pat.setFirstName(fName + " " + mName + " " + lName);
						pat.setCorrHsno(bean.getPatientDetailsTbl().getCorrHsno());
						pat.setCorrStreet(bean.getPatientDetailsTbl().getCorrStreet());
						pat.setCorrCity(bean.getPatientDetailsTbl().getCorrCity());
						if (bean.getPatientDetailsTbl().getMasterGenderTbl() != null) {
							gender.setGenderDesc(bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
						}
						pat.setMasterGenderTbl(gender);
					}
					head.setPatientDetailsTbl(pat);
					if (bean.getEpisodeDetailsTbl() != null) {
						epi.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
						if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {
							String firstName = "";
							String middleName = "";
							String lastName = "";
							if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("")) {
								firstName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
							}
							if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")) {
								lastName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
							if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName().equals("")) {
								middleName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
							}
							String conname = firstName + ' ' + middleName + ' '	+ lastName;
							empDetail.setFirstName(conname);
							epi.setEmpDetailsTbl(empDetail);
							epi.setRefDoctor(bean.getEpisodeDetailsTbl().getRefDoctor());
							epi.setRefHospital(bean.getEpisodeDetailsTbl().getRefHospital());
						}
						head.setEpisodeDetailsTbl(epi);
					}
					if (bean.getMsMatServiceHeaderSpTbl() != null) {
						maService.setMaterialServiceSpId(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
						maService.setMaterialDesc(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						pbill.setMsMatServiceHeaderSpTbl(maService);
					}
					if (bean.getMasterMaterialGroupSpTbl() != null) {
						maGroup.setMaterialGroupSpId(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
						maGroup.setMaterialGroupSpDesc(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						pbill.setMasterMaterialGroupSpTbl(maGroup);
					}
					pbill.setEpisodeServiceRenderedTbl(bean);
					if (bean.getMasterDepartmentTbl() != null) {
						dept.setDeptId(Integer.parseInt(bean.getMasterDepartmentTbl().getDeptId().toString()));
						pbill.setMasterDepartmentTbl(dept);
					}
					pbill.setDietBillAmount(0.00);
					pbill.setServicePrice(bean.getServicePrice()* bean.getQuantity());
					totAmt = totAmt+(bean.getServicePrice() * bean.getQuantity());
					pbill.setBillAmount(totAmt);
					pbill.setDiscountHeaderTbl(head);
					list.add(pbill);
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}

	public ArrayList<DiscountServiceDetailsTbl> getDataFromApportionmentTbl(ArrayList<PatientPaymentApportionmentTbl> appList, String episodeType) {
		
		ArrayList<DiscountServiceDetailsTbl> list = new ArrayList<DiscountServiceDetailsTbl>();
		double totAmt = 0;
		
		try {
			Iterator appIt = appList.iterator();
			//for OP related episodeType
			if(episodeType.equalsIgnoreCase("opd")|| episodeType.equalsIgnoreCase("proc")||episodeType.equalsIgnoreCase("diag")||episodeType.equalsIgnoreCase("hlck")){
				while (appIt.hasNext()) {
					PatientPaymentApportionmentTbl appBean = (PatientPaymentApportionmentTbl)appIt.next();
					EpisodeServiceRenderedTbl bean 	= appBean.getEpisodeServiceRenderedTbl();
					DiscountServiceDetailsTbl pbill = new DiscountServiceDetailsTbl();
					PatientDetailsTbl pat 	= new PatientDetailsTbl();
					EpisodeDetailsTbl epi 	= new EpisodeDetailsTbl();
					DiscountHeaderTbl head 	= new DiscountHeaderTbl();
					EmpDetailsTbl empDetail = new EmpDetailsTbl();
					MasterGenderTbl gender 	= new MasterGenderTbl();
					MasterMaterialGroupSpTbl maGroup = new MasterMaterialGroupSpTbl();
					MsMatServiceHeaderSpTbl maService = new MsMatServiceHeaderSpTbl();
					MasterDepartmentTbl dept = new MasterDepartmentTbl();
						if(bean.getPatientDetailsTbl() != null) {
							String fName = "";
							String mName = "";
							String lName = "";
							pat.setPatientId(bean.getPatientDetailsTbl().getPatientId());
							if(bean.getPatientDetailsTbl().getFirstName() != null && !bean.getPatientDetailsTbl().getFirstName().equals("")) {
								fName = bean.getPatientDetailsTbl().getFirstName();
							}
							if (bean.getPatientDetailsTbl().getMiddleName() != null && !bean.getPatientDetailsTbl().getMiddleName().equals("")) {
								mName = bean.getPatientDetailsTbl().getMiddleName();
							}
							if (bean.getPatientDetailsTbl().getLastName() != null && !bean.getPatientDetailsTbl().getLastName().equals("")) {
								lName = bean.getPatientDetailsTbl().getLastName();
							}
							pat.setFirstName(fName + " " + mName + " " + lName);
							pat.setCorrHsno(bean.getPatientDetailsTbl().getCorrHsno());
							pat.setCorrStreet(bean.getPatientDetailsTbl().getCorrStreet());
							pat.setCorrCity(bean.getPatientDetailsTbl().getCorrCity());
							if (bean.getPatientDetailsTbl().getMasterGenderTbl() != null) {
								gender.setGenderDesc(bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
							}
							pat.setMasterGenderTbl(gender);
						}
						head.setPatientDetailsTbl(pat);
						if (bean.getEpisodeDetailsTbl() != null) {
							epi.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
							if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {
								String firstName 	= "";
								String middleName 	= "";
								String lastName 	= "";
								if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("")) {
									firstName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
								}
								if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")) {
									lastName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
								}
								if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName().equals("")) {
									middleName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
								}
								String conname = firstName + ' ' + middleName + ' '	+ lastName;
								empDetail.setFirstName(conname);
								epi.setEmpDetailsTbl(empDetail);
								epi.setRefDoctor(bean.getEpisodeDetailsTbl().getRefDoctor());
								epi.setRefHospital(bean.getEpisodeDetailsTbl().getRefHospital());
							}
							head.setEpisodeDetailsTbl(epi);
						}
						if (bean.getMsMatServiceHeaderSpTbl() != null) {
							maService.setMaterialServiceSpId(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
							maService.setMaterialDesc(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
							pbill.setMsMatServiceHeaderSpTbl(maService);
						}
						if (bean.getMasterMaterialGroupSpTbl() != null) {
							maGroup.setMaterialGroupSpId(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
							maGroup.setMaterialGroupSpDesc(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
							pbill.setMasterMaterialGroupSpTbl(maGroup);
						}
						pbill.setEpisodeServiceRenderedTbl(bean);
						if (bean.getMasterDepartmentTbl() != null) {
							dept.setDeptId(Integer.parseInt(bean.getMasterDepartmentTbl().getDeptId().toString()));
							pbill.setMasterDepartmentTbl(dept);
						}
						pbill.setDietBillAmount(0.00);
						pbill.setServicePrice(appBean.getPatientContribution());
						totAmt = totAmt + (appBean.getPatientContribution());
						pbill.setBillAmount(totAmt);
						pbill.setDiscountHeaderTbl(head);
						list.add(pbill);
				}
			}else{//for IP related episodeTypes
				while (appIt.hasNext()) {
					PatientPaymentApportionmentTbl appBean = (PatientPaymentApportionmentTbl)appIt.next();
					EpisodeServiceRenderedTbl bean 	= appBean.getEpisodeServiceRenderedTbl();
					DiscountServiceDetailsTbl pbill = new DiscountServiceDetailsTbl();
					PatientDetailsTbl pat 	= new PatientDetailsTbl();
					EpisodeDetailsTbl epi 	= new EpisodeDetailsTbl();
					DiscountHeaderTbl head 	= new DiscountHeaderTbl();
					EmpDetailsTbl empDetail = new EmpDetailsTbl();
					MasterGenderTbl gender 	= new MasterGenderTbl();
					MasterMaterialGroupSpTbl maGroup = new MasterMaterialGroupSpTbl();
					MsMatServiceHeaderSpTbl maService = new MsMatServiceHeaderSpTbl();
					MasterDepartmentTbl dept = new MasterDepartmentTbl();
					if(bean.getDiscountFlag() == 0 && bean.getServiceAvail() == 1) {
						if(bean.getPatientDetailsTbl() != null) {
							String fName = "";
							String mName = "";
							String lName = "";
							pat.setPatientId(bean.getPatientDetailsTbl().getPatientId());
							if(bean.getPatientDetailsTbl().getFirstName() != null && !bean.getPatientDetailsTbl().getFirstName().equals("")) {
								fName = bean.getPatientDetailsTbl().getFirstName();
							}
							if (bean.getPatientDetailsTbl().getMiddleName() != null && !bean.getPatientDetailsTbl().getMiddleName().equals("")) {
								mName = bean.getPatientDetailsTbl().getMiddleName();
							}
							if (bean.getPatientDetailsTbl().getLastName() != null && !bean.getPatientDetailsTbl().getLastName().equals("")) {
								lName = bean.getPatientDetailsTbl().getLastName();
							}
							pat.setFirstName(fName + " " + mName + " " + lName);
							pat.setCorrHsno(bean.getPatientDetailsTbl().getCorrHsno());
							pat.setCorrStreet(bean.getPatientDetailsTbl().getCorrStreet());
							pat.setCorrCity(bean.getPatientDetailsTbl().getCorrCity());
							if (bean.getPatientDetailsTbl().getMasterGenderTbl() != null) {
								gender.setGenderDesc(bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
							}
							pat.setMasterGenderTbl(gender);
						}
						head.setPatientDetailsTbl(pat);
						if (bean.getEpisodeDetailsTbl() != null) {
							epi.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
							if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {
								String firstName 	= "";
								String middleName 	= "";
								String lastName 	= "";
								if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("")) {
									firstName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
								}
								if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")) {
									lastName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
								}
								if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName().equals("")) {
									middleName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
								}
								String conname = firstName + ' ' + middleName + ' '	+ lastName;
								empDetail.setFirstName(conname);
								epi.setEmpDetailsTbl(empDetail);
								epi.setRefDoctor(bean.getEpisodeDetailsTbl().getRefDoctor());
								epi.setRefHospital(bean.getEpisodeDetailsTbl().getRefHospital());
							}
							head.setEpisodeDetailsTbl(epi);
						}
						if (bean.getMsMatServiceHeaderSpTbl() != null) {
							maService.setMaterialServiceSpId(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
							maService.setMaterialDesc(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
							pbill.setMsMatServiceHeaderSpTbl(maService);
						}
						if (bean.getMasterMaterialGroupSpTbl() != null) {
							maGroup.setMaterialGroupSpId(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
							maGroup.setMaterialGroupSpDesc(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
							pbill.setMasterMaterialGroupSpTbl(maGroup);
						}
						pbill.setEpisodeServiceRenderedTbl(bean);
						if (bean.getMasterDepartmentTbl() != null) {
							dept.setDeptId(Integer.parseInt(bean.getMasterDepartmentTbl().getDeptId().toString()));
							pbill.setMasterDepartmentTbl(dept);
						}
						pbill.setDietBillAmount(0.00);
						pbill.setServicePrice(appBean.getPatientContribution());
						totAmt = totAmt + (appBean.getPatientContribution());
						pbill.setBillAmount(totAmt);
						pbill.setDiscountHeaderTbl(head);
						list.add(pbill);
					}
				
				}
			}
		} catch(Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
	
	public boolean save(Object bean) {
		
		boolean flag 					= 	false;
		Session session 	 		= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();	
			session.save(bean);
			session.getTransaction().commit();
			flag 						= 	true;
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
            session.getTransaction().rollback();			
		}
		finally{
			 if(session.isOpen()){session.close();}
		}
		return flag;
	}
	
	//added method: 
	/*
	 * author: uday
	 * Dt: 04-07-2015
	 * For fetching the paid amount of closed encounters 
	 * 
	 * */
	public ArrayList getClosedBillAmount(PatientPaymentHeaderTbl pbean){
		
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList list= null;
		
		try{
			
			session.beginTransaction();
			String patientId	=	"";
			String episodeId 	=	"";
				
			if(pbean!= null && pbean.getEpisodeDetailsTbl()!= null){
				episodeId= pbean.getEpisodeDetailsTbl().getEpisodeId();
			}
			if(pbean!= null && pbean.getPatientDetailsTbl()!= null){
				patientId = pbean.getPatientDetailsTbl().getPatientId();
			}
		
			String query="from PatientPaymentHeaderTbl pay where pay.patientDetailsTbl.patientId='"+patientId+"' and pay.episodeDetailsTbl.episodeId='"+episodeId+"' and pay.episodeDetailsTbl.status='close' ";// and pay.fullPayment=1 
			list = (ArrayList) session.createQuery(query).list();
			session.getTransaction().commit();
		
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){session.close();}
		}
		
		return list;
	}
	
	public Integer  getPatientType(String patId) {
	
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		Integer patientTypeid=0;
		try {
			session.beginTransaction();
			patientTypeid        					= 	(Integer)session.createQuery("select p.masterPatientcategoryTbl.patientCategoryId from PatientDetailsTbl p where p.patientId='"+patId+"'").uniqueResult();
			
			
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}	
		
		return patientTypeid;
	}
	public String  getepType(String eid) {
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String episodeType="";
		try {
			session.beginTransaction();
			episodeType        					= 	(String)session.createQuery("select  p.episodeType  from EpisodeDetailsTbl p where p.episodeId='"+eid+"'").uniqueResult();
			
			
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}	
		
		return episodeType;
	}
	public String  getCardTypeId(String patId) {
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		String cardTypeId="";
		ArrayList cardList = null;
		
		try {
			session.beginTransaction();
			cardList = 	(ArrayList)session.createQuery("select p.masterIdCardTbl.idCardId from PatientDocumentUploadTbl p where p.patientDetailsTbl.patientId='"+patId+"'").list();
			if(cardList.contains(1007)){
				cardTypeId="1007";
			}
			else{
				cardTypeId="";
			}
			
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}	
		
		return cardTypeId;
	}
	public ArrayList<IpdPackageHdrPatientTbl> getIpdPackageHdrList(String episodeId) {
		
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<IpdPackageHdrPatientTbl>	list = null;
		try {
			session.beginTransaction();
			list =	(ArrayList<IpdPackageHdrPatientTbl>)session.createQuery("from IpdPackageHdrPatientTbl where episodeDetailsTbl.episodeId='"+episodeId+"' and cancelPackageFlag=0 ").list();
			session.getTransaction().commit();
		} catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
	
	public ArrayList getrtDataFromEpisodeServiceList(ArrayList<EpisodeServiceRenderedTbl> epList) {
		
		ArrayList<DiscountServiceDetailsTbl> list = new ArrayList();
		double totAmt = 0;
		try {
			for (EpisodeServiceRenderedTbl bean : epList) {
				DiscountServiceDetailsTbl pbill = new DiscountServiceDetailsTbl();
				PatientDetailsTbl pat = new PatientDetailsTbl();
				EpisodeDetailsTbl epi = new EpisodeDetailsTbl();
				DiscountHeaderTbl head = new DiscountHeaderTbl();
				EmpDetailsTbl empDetail = new EmpDetailsTbl();
				MasterGenderTbl gender = new MasterGenderTbl();
				MasterMaterialGroupSpTbl maGroup = new MasterMaterialGroupSpTbl();
				MsMatServiceHeaderSpTbl maService = new MsMatServiceHeaderSpTbl();
				MasterDepartmentTbl dept = new MasterDepartmentTbl();
				if (bean.getDeleteFlag() == 1 && bean.getServicePrice()>0) {
					if (bean.getPatientDetailsTbl() != null) {
						String fName = "";
						String mName = "";
						String lName = "";
						pat.setPatientId(bean.getPatientDetailsTbl().getPatientId());
						if (bean.getPatientDetailsTbl().getFirstName() != null && !bean.getPatientDetailsTbl().getFirstName().equals("")) {
							fName = bean.getPatientDetailsTbl().getFirstName();
						}
						if (bean.getPatientDetailsTbl().getMiddleName() != null && !bean.getPatientDetailsTbl().getMiddleName().equals("")) {
							mName = bean.getPatientDetailsTbl().getMiddleName();
						}
						if (bean.getPatientDetailsTbl().getLastName() != null && !bean.getPatientDetailsTbl().getLastName().equals("")) {
							lName = bean.getPatientDetailsTbl().getLastName();
						}
						pat.setFirstName(fName + " " + mName + " " + lName);
						pat.setCorrHsno(bean.getPatientDetailsTbl().getCorrHsno());
						pat.setCorrStreet(bean.getPatientDetailsTbl().getCorrStreet());
						pat.setCorrCity(bean.getPatientDetailsTbl().getCorrCity());
						if (bean.getPatientDetailsTbl().getMasterGenderTbl() != null) {
							gender.setGenderDesc(bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc());
						}
						pat.setMasterGenderTbl(gender);
					}
					head.setPatientDetailsTbl(pat);
					if (bean.getEpisodeDetailsTbl() != null) {
						epi.setEpisodeId(bean.getEpisodeDetailsTbl().getEpisodeId());
						if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {
							String firstName = "";
							String middleName = "";
							String lastName = "";
							if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName().equals("")) {
								firstName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getFirstName();
							}
							if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName().equals("")) {
								lastName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getLastName();
							}
							if (bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName() != null && bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName().equals("")) {
								middleName = bean.getEpisodeDetailsTbl().getEmpDetailsTbl().getMiddleName();
							}
							String conname = firstName + ' ' + middleName + ' '	+ lastName;
							empDetail.setFirstName(conname);
							epi.setEmpDetailsTbl(empDetail);
							epi.setRefDoctor(bean.getEpisodeDetailsTbl().getRefDoctor());
							epi.setRefHospital(bean.getEpisodeDetailsTbl().getRefHospital());
						}
						head.setEpisodeDetailsTbl(epi);
					}
					if (bean.getMsMatServiceHeaderSpTbl() != null) {
						maService.setMaterialServiceSpId(bean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId());
						maService.setMaterialDesc(bean.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						pbill.setMsMatServiceHeaderSpTbl(maService);
					}
					if (bean.getMasterMaterialGroupSpTbl() != null) {
						maGroup.setMaterialGroupSpId(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId());
						maGroup.setMaterialGroupSpDesc(bean.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
						pbill.setMasterMaterialGroupSpTbl(maGroup);
					}
					pbill.setEpisodeServiceRenderedTbl(bean);
					if (bean.getMasterDepartmentTbl() != null) {
						dept.setDeptId(Integer.parseInt(bean.getMasterDepartmentTbl().getDeptId().toString()));
						pbill.setMasterDepartmentTbl(dept);
					}
					pbill.setDietBillAmount(0.00);
					pbill.setServicePrice(bean.getServicePrice()* bean.getQuantity());
					totAmt = totAmt+(bean.getServicePrice() * bean.getQuantity());
					pbill.setBillAmount(totAmt);
					pbill.setDiscountHeaderTbl(head);
					pbill.setMsMatServiceHeaderSpTbl(maService);
					pbill.setQuantity(bean.getQuantity());
					pbill.setConfirmQuantity(bean.getConfirmedQty());
					head.setPatientDetailsTbl(pat);
					pbill.setDiscountHeaderTbl(head);
					head.setEpisodeDetailsTbl(epi);
					Double discAmt=getRtDiscAmount(bean.getServiceRenderedId());
					pbill.setPrevDiscAmount(discAmt);
					list.add(pbill);
				}
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return list;
	}
	
	public ArrayList rtselectFromDb(String patId, String epiId) {
		
		ArrayList list = new ArrayList();
		
		Session session 			= 	HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			
			
			long condoctor = 0;
			String conname = "";
			String eid = "";
			String pid = "";
			double count7 = 0;
			double totAmt = 0;
			StringBuffer sql = new StringBuffer(
					"from EpisodeServiceRenderedTbl e where e.serviceRenderedId not in (select p.episodeServiceRenderedTbl.serviceRenderedId "
							+ "from PaymentServiceDetailsTbl p where p.patientDetailsTbl.patientId='"
							+ patId
							+ "' and p.episodeDetailsTbl.episodeId='"
							+ epiId
							+ "') "
							+ " and e.patientDetailsTbl.patientId='"
							+ patId
							+ "' and e.episodeDetailsTbl.episodeId='"
							+ epiId
							+ "'");
			
			List newlist = session.createQuery(sql.toString()).list();
			Iterator it = newlist.iterator();
			while (it.hasNext()) {
				
				EpisodeServiceRenderedTbl eps = (EpisodeServiceRenderedTbl) it.next();
				pid = eps.getPatientDetailsTbl().getPatientId();
				eid = eps.getEpisodeDetailsTbl().getEpisodeId();
				if (eps.getEpisodeDetailsTbl().getEmpDetailsTbl() != null) {
					condoctor = eps.getEpisodeDetailsTbl().getEmpDetailsTbl().getEmployeeId();
					EmpDetailsTbl emp = (EmpDetailsTbl) session.createQuery("from EmpDetailsTbl e where e.employeeId="+ condoctor + "").setMaxResults(1).uniqueResult();
					String firstName 	= "";
					String middleName 	= "";
					String lastName 	= "";
					if (emp.getFirstName() != null && !emp.getFirstName().equals("")) {
						firstName = emp.getFirstName();
					}
					if (emp.getMiddleName() != null && !emp.getMiddleName().equals("")) {
						middleName = emp.getMiddleName();
					}
					if (emp.getLastName() != null && !emp.getLastName().equals("")) {
						lastName = emp.getLastName();
					}
					conname = firstName + ' ' + middleName + ' ' + lastName;
				}
				String payersqry = "select sum(serviceAmount*quantity),sum(minAmount*quantity) from DietServicePlanMaterialTbl d where d.dietPlanTbl.dietPlanId in (select dietPlanId from DietPlanTbl l where l.patientDetailsTbl.patientId='"
						+ pid
						+ "' and l.episodeDetailsTbl.episodeId='"
						+ eid
						+ "') and d.isServiceGiven=1";
				ArrayList dlist = (ArrayList) session.createQuery(payersqry)
						.list();
				
				Iterator dit = dlist.iterator();
				while (dit.hasNext()) {
					Object[] obj = (Object[]) dit.next();
					if (obj[0] != null) {
						count7 = Double.parseDouble((String.valueOf(obj[0])));
					}
					
				}
				DiscountServiceDetailsTbl pbill = new DiscountServiceDetailsTbl();
				PatientDetailsTbl pat = new PatientDetailsTbl();
				EpisodeDetailsTbl epi = new EpisodeDetailsTbl();
				DiscountHeaderTbl head = new DiscountHeaderTbl();
				EmpDetailsTbl empDetail = new EmpDetailsTbl();
				MasterGenderTbl gender = new MasterGenderTbl();
				MasterMaterialGroupSpTbl maGroup = new MasterMaterialGroupSpTbl();
				MsMatServiceHeaderSpTbl maService = new MsMatServiceHeaderSpTbl();
				MasterDepartmentTbl dept = new MasterDepartmentTbl();
				pat.setPatientId(pid);
				epi.setRefDoctor(eps.getEpisodeDetailsTbl().getRefDoctor());
				epi.setRefHospital(eps.getEpisodeDetailsTbl().getRefHospital());
				empDetail.setFirstName(conname);
				epi.setEmpDetailsTbl(empDetail);
				gender.setGenderDesc(eps.getPatientDetailsTbl()
						.getMasterGenderTbl().getGenderDesc());
				pat.setMasterGenderTbl(gender);
				SimpleDateFormat sdf = new SimpleDateFormat(
						util.getDateFormat());
				if (eps.getPatientDetailsTbl().getDob() != null) {
					String age = util.convertDatetoAge(sdf.format(eps
							.getPatientDetailsTbl().getDob()));
					pbill.setAge(age);
				}
				pat.setCorrHsno(eps.getPatientDetailsTbl().getCorrHsno());
				pat.setCorrStreet(eps.getPatientDetailsTbl().getCorrStreet());
				pat.setCorrCity(eps.getPatientDetailsTbl().getCorrCity());
				String fName = "";
				String mName = "";
				String lName = "";
				if (eps.getPatientDetailsTbl().getFirstName() != null
						&& !eps.getPatientDetailsTbl().getFirstName()
								.equals("")) {
					fName = eps.getPatientDetailsTbl().getFirstName();
				}
				if (eps.getPatientDetailsTbl().getMiddleName() != null
						&& !eps.getPatientDetailsTbl().getMiddleName()
								.equals("")) {
					mName = eps.getPatientDetailsTbl().getMiddleName();
				}
				if (eps.getPatientDetailsTbl().getLastName() != null
						&& !eps.getPatientDetailsTbl().getLastName().equals("")) {
					lName = eps.getPatientDetailsTbl().getLastName();
				}
				pat.setFirstName(fName + " " + mName + " " + lName);
				if (eps.getMsMatServiceHeaderSpTbl() != null) {
					maService.setMaterialServiceSpId(eps
							.getMsMatServiceHeaderSpTbl()
							.getMaterialServiceSpId());
					maService.setMaterialDesc(eps.getMsMatServiceHeaderSpTbl()
							.getMaterialDesc());
					pbill.setMsMatServiceHeaderSpTbl(maService);
				}
				Double discAmt=getRtDiscAmount(eps.getServiceRenderedId());
				pbill.setPrevDiscAmount(discAmt);
				if (eps.getMasterMaterialGroupSpTbl() != null) {
					maGroup.setMaterialGroupSpId(eps
							.getMasterMaterialGroupSpTbl()
							.getMaterialGroupSpId());
					maGroup.setMaterialGroupSpDesc(eps
							.getMasterMaterialGroupSpTbl()
							.getMaterialGroupSpDesc());
					pbill.setMasterMaterialGroupSpTbl(maGroup);
				}
				pbill.setEpisodeServiceRenderedTbl(eps);
				if (eps.getMasterDepartmentTbl() != null) {
					dept.setDeptId(Integer.parseInt(eps
							.getMasterDepartmentTbl().getDeptId().toString()));
					pbill.setMasterDepartmentTbl(dept);
				}
				if (count7 != 0) {
					pbill.setDietBillAmount(count7);
				} else {
					pbill.setDietBillAmount(0.00);
				}
				if (epiId.startsWith("RT")) {
					pbill.setServicePrice(eps.getServicePrice() * eps.getQuantity());
					totAmt = totAmt + (eps.getServicePrice() * eps.getQuantity());
				}
				pbill.setMsMatServiceHeaderSpTbl(maService);
				pbill.setBillAmount(totAmt);
				pbill.setQuantity(eps.getQuantity());
				pbill.setConfirmQuantity(eps.getConfirmedQty());
				head.setPatientDetailsTbl(pat);
				pbill.setDiscountHeaderTbl(head);
				epi.setEpisodeId(eid);
				head.setEpisodeDetailsTbl(epi);
				list.add(pbill);
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.clear();session.close();
			}
		}
		return list;
	}
public Double  getRtDiscAmount(Integer patId) {
		
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
		Double discAmt=0.00;
		try {
			session.beginTransaction();
			discAmt = 	(Double)session.createQuery("select p.discountAmount from DiscountServiceDetailsTbl  p where p.episodeServiceRenderedTbl.serviceRenderedId='"+patId+"'").setMaxResults(1).uniqueResult();
			if(discAmt==null || discAmt.equals("")){
				discAmt=0.00;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			session.getTransaction().rollback();
		}finally{
			if(session.isOpen()){
				session.clear();session.close();
			}
		}	
		return discAmt;
	}
public Double  getRtDiscAmounts(String patId) {
	
	Session session 				=	HibernateUtil.getSessionFactory().openSession();
	
	Double discAmt=0.00;
	try {
		session.beginTransaction();
		discAmt = 	(Double)session.createQuery("select sum(p.totalDiscountAmount) from DiscountHeaderTbl  p where p.episodeDetailsTbl.episodeId='"+patId+"'").setMaxResults(1).uniqueResult();
		if(discAmt==null || discAmt.equals("")){
			discAmt=0.00;
		}
		session.getTransaction().commit();
	} catch (Exception e) {
		util.printStackTraceMessage(e);
		log.error(e);
		session.getTransaction().rollback();
	}finally{
		if(session.isOpen()){
			session.clear();session.close();
		}
	}	
	return discAmt;
}

}
