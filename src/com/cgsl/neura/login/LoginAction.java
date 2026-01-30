package com.cgsl.neura.login;

import java.io.PrintWriter;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.EmpDetailsTbl;
import com.cgsl.neura.bean.EpisodeDetailsTbl;
import com.cgsl.neura.bean.KeyGenTbl;
import com.cgsl.neura.bean.MasterSecurityQuestionTbl;
import com.cgsl.neura.bean.PasswordHistoryTbl;
import com.cgsl.neura.bean.UserProfilesTbl;
import com.cgsl.neura.clinical.EpisodeDAO;
import com.cgsl.neura.configuration.DataTablesParamUtility;
import com.cgsl.neura.configuration.JQueryDataTableParamModel;
import com.cgsl.neura.utility.TextUtil;
import com.cgsl.neura.utility.Utility;
import com.google.gson.JsonArray;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

import in.healthica.wrapr.AES;

@SuppressWarnings({ "unchecked", "rawtypes","unlikely-arg-type"})
public class LoginAction extends DispatchAction {
	Logger log = Logger.getLogger(NeuraLoginAction.class);
	Utility util = Utility.getInstance();
	LoginDAO dao = new LoginDAO();
	MySessionManager sessionManager = MySessionManager.getInstance();
	SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
	
	private void displayErrorResponseMessage(HttpServletRequest request, int statusCode) {
		switch (statusCode) {
		case 400:
			request.setAttribute("Message", "Invalid_Key");
			break;
		case 401:
			request.setAttribute("Message", "Invalid_ApiName");
			break;
		case 402:
			request.setAttribute("Message", "Invalid_Ipaddress");
			break;
		case 403:
			request.setAttribute("Message", "Inactive_ApiName");
			break;
		case 404:
			request.setAttribute("Message", "Inactive_Vendor");
			break;
		case 405:
			request.setAttribute("Message", "Inactive_Ipaddress");
			break;
		case 406:
			request.setAttribute("Message", "Unauthorizeduser");
			break;
		default:
		}
	}
	
	public ActionForward login(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		try {
			// creating new seesion object for every login
			HttpSession session = request.getSession(true);
			String passPhrase = "My Pass Phrase";
			StringEncrypter desEncrypter = new StringEncrypter(passPhrase);
			UserProfilesTbl bean = (UserProfilesTbl) form;
			String username = request.getParameter("userName");
			String password = request.getParameter("intialPassword");
			String secretKey = "FOJdhTBkMgVV4YWJjUlXlPC1KLjWJLvy"; 
			String captchaEncrpyt = request.getParameter("captchaText");			
			String payloadDecrypt;
			String captchVal = request.getParameter("submit");
			bean.setUserName(username);
			bean.setIntialPassword(password);
			session.setAttribute("UserDetails", bean);
			String ipAddress = null;
			String bioserial = "BQRL434000CG";
			
			// decrypt payload
			try {
				payloadDecrypt = AES.decrypt(captchaEncrpyt, secretKey);
			} catch (Exception e) {
				request.setAttribute("Message","Something went wrong validating Captcha");
				return mapping.findForward("failure");
			}
			
			// parse payload
			String payload[] = payloadDecrypt.split(",");
			if (payload.length != 2) {
				request.setAttribute("Message","Something went wrong validating Captcha");
				return mapping.findForward("failure");
			}
			String captchaDecrypt = payload[0];
			Long captchExp = Long.parseLong(payload[1]);
			
			// validate captcha expiry
			if (System.currentTimeMillis() > captchExp) {
				request.setAttribute("Message", "Captcha Expired");
				return mapping.findForward("failure");
			}
			
			if(captchaDecrypt.equals(captchVal))	{
				ipAddress = bioserial;
				ArrayList ipList = dao.getIPAddress();
				KeyGenTbl bean5 = null;
				ArrayList userList = new ArrayList();
				
				if (ipList.size() != 0) {
					ArrayList productKeyList = new ArrayList();
					Date date;
					SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
					Iterator ipIterator = ipList.iterator();
					while (ipIterator.hasNext()) {
						KeyGenTbl ipbean = (KeyGenTbl) ipIterator.next();
						String encrypted = ipbean.getKeyId();
						String decrypted = desEncrypter.decrypt(encrypted);
						productKeyList.add(decrypted);
						if (productKeyList.contains(ipAddress)) {
							bean5 = ipbean;
						}
					}
					
					userList = dao.getUserDetails(bean);
					int a = userList.size();
					String decrypted1 = desEncrypter.decrypt(bean5.getExpiryDate());
					if (decrypted1 != null) {
						date = (Date) formatter.parse(decrypted1);
						
						if (ExpiryDateCheck.dateDifference(date) > 0) {
							
							dao.updateEmployeeFlag();
							request.setAttribute("Message","License got Expired");
							return mapping.findForward("failure");
						} else {
							if (a == 0) {
								request.setAttribute("Message","Enter Correct Username");
								return mapping.findForward("failure");
							} else {
								Iterator userIt = userList.iterator();
								while (userIt.hasNext()) {
									UserProfilesTbl loginBean = (UserProfilesTbl) userIt.next();
									if (loginBean.getStatus().equalsIgnoreCase("Active")) {
										if (loginBean.getInvalidAttempts() < 10) {
											StringEncrypter strt = new StringEncrypter(passPhrase);
											String empPass = strt.decrypt(loginBean.getIntialPassword());
											if (!password.equals(empPass)) {
												int attempts = loginBean.getInvalidAttempts();
												attempts = attempts + 1;
												loginBean.setInvalidAttempts(attempts);
												dao.updateInvalidAttempts(loginBean);
												request.setAttribute("userId",username);
												request.setAttribute("Message","Enter Correct Password");
												return mapping.findForward("failure");
											} else {
												synchronized (this) {
				
				try {
					if (sessionManager.isExist(username)) {
						
						HttpSession userSession = sessionManager.getSession(username);
						
						if (sessionManager.removeSession(username)) {
							//sessionManager.addUser(username,session);
						}
						
						if ((userSession != null)
								&& (session != userSession) && (session.getId()!=userSession.getId())) {
							request.setAttribute(
									"sessionHandling",
									"Your previous Session has been terminated");
						userSession.invalidate();
						}
					} 
				} catch (Exception e) {
					
					log.error(e);
					e.printStackTrace();
				}
			}
												int attemp = 0;
												loginBean.setInvalidAttempts(attemp);
												dao.updateInvalidAttempts(loginBean);
												if (loginBean.getEmpDetailsTbl().getEmployeeId() != null) {
													String empName = "";
													if (loginBean.getEmpDetailsTbl().getMiddleName() != null
															&& loginBean.getEmpDetailsTbl().getLastName() != null) {
														empName = loginBean.getEmpDetailsTbl().getFirstName()
																+ " "
																+ loginBean.getEmpDetailsTbl().getMiddleName()
																+ " "
																+ loginBean.getEmpDetailsTbl().getLastName();
													} else if (loginBean.getEmpDetailsTbl().getMiddleName() != null) {
														empName = loginBean.getEmpDetailsTbl().getFirstName()
																+ " "
																+ loginBean.getEmpDetailsTbl().getMiddleName();
													} else if (loginBean.getEmpDetailsTbl().getLastName() != null) {
														empName = loginBean.getEmpDetailsTbl().getFirstName()
																+ " "
																+ loginBean.getEmpDetailsTbl().getLastName();
													}
													session.setAttribute("name", empName);
													session.setAttribute("empID",loginBean.getEmpDetailsTbl().getEmployeeId());
												}
												session.setAttribute("LoginPass", empPass);
												session.setAttribute("LoginUser",loginBean.getUserName());
												session.setAttribute("LoginDetails",loginBean);
												if (loginBean.getAssignFlag() == 0) {
													return mapping.findForward("initial");
												}
												if (loginBean.getUserId() != null&& loginBean.getStatus().equalsIgnoreCase("Active")) {
													ArrayList urlList = dao.getProcessForLogin(loginBean,util.getCurrentServerDate());
													Hashtable permission = dao.getPermissionsForLogin(loginBean,util.getCurrentServerDate());
													if (urlList.size() > 0) {
														session.setAttribute("urlList",urlList);
														session.setAttribute("permission",permission);
														session.setAttribute("theme",loginBean.getMasterThemeTbl().getThemeDesc());
														
															synchronized (this) {
																
																try {
																	// If
																	// username
																	// is exist
																	// it will
																	// return
																	// true
																	if (sessionManager.isExist(username)) {
																		// This
																		// method
																		// returns
																		// particular
																		// user
																		// session
																		// obj
																		HttpSession userSession = sessionManager.getSession(username);
																		// Invalidating
																		// the
																		// session
																		// obj
																		// of
																		// particular
																		// user
																		// who
																		// is
																		// login
																		// in
																		if (sessionManager.removeSession(username)) {
																			sessionManager.addUser(username,session);
																		}
																		if ((userSession != null)
																				&& (session != userSession)) {
																			request.setAttribute(
																					"sessionHandling","Your previous Session has been terminated");
																			userSession.invalidate();
																		}
																		// Removing
																		// the
																		// username
																		// from
																		// HashMap
																		// object
																		// after
																		// session
																		// invalidating
																		// If
																		// user
																		// is
																		// successfully
																		// removed
																		// we
																		// are
																		// creating
																		// the
																		// new
																		// hashmap
																		// obj
																		// with
																		// login
																		// username
																	} else {
																		sessionManager
																				.addUser(
																						username,
																						session);
																	}
																} catch (Exception e) {
																	
																	log.error(e);
																	e.printStackTrace();
																}
															}
															
														}
														// end of mahes
												}
												boolean scrollFlag = dao
														.saveScrollForUser(loginBean);
												if (scrollFlag) {
													
												}
											}
										} else {
											request.setAttribute("Message","Your Account has Blocked");
											return mapping.findForward("failure");
										}
									} else {
										request.setAttribute("Message","Your account is InActive. Contact Admin...");
										return mapping.findForward("failure");
									}
									
									if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1090) {
										return mapping.findForward("superindentDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1080) {
										return mapping.findForward("superindentDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1083) {
										return mapping.findForward("cashierDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1049) {// Ward
																							// Nurse
										return mapping.findForward("nurseDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1192) {// Staff
																							// nurse
										return mapping.findForward("nurseDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1078) {// Scrub
																							// Nurse
										return mapping.findForward("otnWorklistDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1087) {// Surgeon
																							// Nurse
										return mapping.findForward("otSurgeonDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1001) {// Anaesthetist
																							// Nurse
										return mapping.findForward("otAnaesthetistDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1082) {
										return mapping.findForward("opPharmacyDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1042) {
										return mapping.findForward("nurseDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1098) {
										return mapping.findForward("registrationDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1099) {
										return mapping.findForward("episodeDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1102) {
										return mapping.findForward("doctorDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1103) {
										return mapping.findForward("ipPharmacyDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1104) {
										return mapping.findForward("opPharmacyDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1105) {
										return mapping.findForward("erPharmacyDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1106) {
										return mapping.findForward("doctorDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag().equalsIgnoreCase("Lab Technician")) {
										return mapping.findForward("labDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag().equalsIgnoreCase("Radiology Technician")) {
										return mapping.findForward("radiologyDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1086) {
										return mapping.findForward("doctorDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1216) {
										return mapping.findForward("indentDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1075) {
										return mapping.findForward("otDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1076) {
										return mapping.findForward("otDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1074) {
										return mapping.findForward("indentDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1070) {
										return mapping.findForward("dietDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1085) {
										return mapping.findForward("dietDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1254) {
										return mapping.findForward("saveDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1150) {
										return mapping.findForward("housekeepingDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1247) {
										return mapping.findForward("maintenanceDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1277) {
										return mapping.findForward("radiologyDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1198) {
										return mapping.findForward("nurseDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1171) {
										return mapping.findForward("otnWorklistDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1138) {
										return mapping.findForward("cssdDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1146) {
										return mapping.findForward("saveDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1033) {
										return mapping.findForward("labDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1109) {
										return mapping.findForward("pacWLDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1172) {
										return mapping.findForward("othersDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1215) {
										return mapping.findForward("fdDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId() == 1088) {
										return mapping.findForward("superindentDB");
									} else if (loginBean.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpFlag().equalsIgnoreCase("Laboratory HOD")) {
										return mapping.findForward("labHodDB");
									} else {
										return mapping.findForward("superindentDB");
									}
								}
							}
						}
					}
				} else {
					request.setAttribute("Message","Unable to Connect Database");
					return mapping.findForward("failure");
				}
				return mapping.findForward("success");
			
			}else {
				request.setAttribute("Message","Please Enter Correct Captcha");
				return mapping.findForward("failure");
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
			return mapping.findForward("failure");
		}
	}
	/**
	 * @param forgetPassword
	 *            method .
	 * @return ActionForward.
	 */
	public ActionForward forgetPassword(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		UserProfilesTbl bean = (UserProfilesTbl) form;
		String forward = "failure";
		ArrayList list = new ArrayList();
		list = dao.selectFromDb1(bean);
		if (list.size() == 0) {
			request.setAttribute("Message", "Enter Correct User Name");
			forward = "success1";
		} else {
			try {
				Iterator it = list.iterator();
				while (it.hasNext()) {
					bean = (UserProfilesTbl) it.next();
				}
				request.setAttribute("empID", bean.getEmpDetailsTbl()
						.getEmployeeId());
				request.setAttribute("userID", bean.getUserName());
				request.setAttribute("quesID", bean
						.getMasterSecurityQuestionTbl().getQuestionId());
				request.setAttribute("ansr", bean.getAnswer());
				request.setAttribute("flag", bean.getAssignFlag());
				forward = "success1";
			} catch (Exception e) {
				request.setAttribute("Message", "Please Contact Admin...");
				forward = "success1";
			}
		}
		return mapping.findForward(forward);
	}

	/**
	 * @param forgetPassword1
	 *            method .
	 * @return ActionForward.
	 */
	public ActionForward forgetPassword1(ActionMapping mapping,
			ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		UserProfilesTbl bean = (UserProfilesTbl) form;
		HttpSession userses = request.getSession(false);
		Utility util = Utility.getInstance();
		String forward = "failure";
		ArrayList list = new ArrayList();
		EmpDetailsTbl empbean = new EmpDetailsTbl();
		String empID = request.getParameter("empID");
		empbean.setEmployeeId(Long.parseLong(empID));
		String username = request.getParameter("userName");
		String ans = request.getParameter("answer");
		bean.setUserName(username);
		bean.setEmpDetailsTbl(empbean);
		list = dao.selectFromDb1(bean);
		if (list.size() == 0) {
			request.setAttribute("Message", "Enter Correct User Name");
			userses.setAttribute("Message", "Enter Correct User Name");
		}
		if (list.size() != 0) {
			Iterator it = list.iterator();
			while (it.hasNext()) {
				bean = (UserProfilesTbl) it.next();
			}
			if (bean.getInvalidAttempts() == 2) {
				request.setAttribute("Message",
						"Your Account has Blocked,Please Contact Admin...");
				userses.setAttribute("Message",
						"Your account has Blocked,Please Contact Admin...");
			}
			if (bean.getAnswer().equals(ans)) {
				// generating unique code using TextUtil method
				String defaultpassword = TextUtil.generateRandomString(8);
				// Integer Emp = Integer.parseInt(empID);
				String msg = " your New  password is: ";
				// String smsMsg = " your password has been changed";
				if (bean.getEmpDetailsTbl().getEmail() != null && !bean.getEmpDetailsTbl().getEmail().equalsIgnoreCase("")) {
					msg = msg + defaultpassword;
					// util.sendMail(bean.getEmpDetailsTbl().getEmail(), msg);
				}
				if (bean.getEmpDetailsTbl().getEmergencyContactPerson() != null
						&& !bean.getEmpDetailsTbl().getEmergencyContactPerson()
								.equalsIgnoreCase(" ")) {
					// util.smsMethod(bean.getEmpDetailsTbl().getEmergencyContactPerson(),
					// msg);
				}
				PasswordHistoryTbl pht = new PasswordHistoryTbl();
				pht.setPassword(bean.getIntialPassword()); // insterting old
															// pasword into
															// password history
				Date date = new Date();
				pht.setUpdatedDate(date);
				pht.setUserProfilesTblByUserId(bean);
				pht.setUserProfilesTblByUpdatedBy(bean);
				boolean flag = util.save(pht);
				if (flag) {
					String passPhrase = "My Pass Phrase";
					StringEncrypter strt = new StringEncrypter(passPhrase);
					String password = strt.encrypt(defaultpassword.trim()); // encryption
																		// the
																		// default
																		// password
					bean.setIntialPassword(password); // setting as initial
														// password
					bean.setRepeatPassword(password); // setting as
														// RepeatPassword
					bean.setAssignFlag((byte) 0); // changing assign Flag
					util.update(bean);
				}
				request.setAttribute("Message", "Your password is   "
						+ defaultpassword);
				userses.setAttribute("Message", "Your password is   "
						+ defaultpassword);
				forward = "success";
			} else {
				request.setAttribute("Message", "Enter Correct Answer");
				userses.setAttribute("Message", "Enter Correct Answer ");
				request.setAttribute("empID", bean.getEmpDetailsTbl()
						.getEmployeeId());
				request.setAttribute("userID", bean.getUserName());
				request.setAttribute("quesID", bean
						.getMasterSecurityQuestionTbl().getQuestionId());
				request.setAttribute("ansr", bean.getAnswer());
				request.setAttribute("flag", bean.getAssignFlag());
				forward = "success1";
			}
		}
		return mapping.findForward(forward);
	}

	public ActionForward change(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession userses = request.getSession(false);
		String forward = "failure";
		UserProfilesTbl bean = (UserProfilesTbl) form;
		String newpass = bean.getIntialPassword();
		String empID = request.getParameter("empID");
		String username = request.getParameter("userName");
		String passPhrase = "My Pass Phrase";
		StringEncrypter desEncrypter = new StringEncrypter(passPhrase);
		String encryptedpassword = desEncrypter.encrypt(newpass);
		UserProfilesTbl oldbean = new UserProfilesTbl();
		oldbean.setUserName(username);
		LoginDAO dao = new LoginDAO();
		ArrayList list = new ArrayList();
		list = dao.getUserDetails(oldbean);
		if (list.size() == 0) {
			request.setAttribute("Message", "Enter Correct User Name  ");
		}
		if (list.size() != 0) {
			Iterator it = list.iterator();
			while (it.hasNext()) {
				oldbean = (UserProfilesTbl) it.next();
			}
			if (encryptedpassword.equalsIgnoreCase(oldbean.getIntialPassword())) {
				request.setAttribute("Message",
						"Please Choose Different Password");
				return mapping.findForward("failure");
			} else {
				ArrayList phl = dao.getPasswordHistoryDetails(oldbean.getUserId());
				PasswordHistoryTbl pht = new PasswordHistoryTbl();
				Date date = new Date();
				if (phl.size() == 0) {
					pht.setPassword(oldbean.getIntialPassword()); // insterting
																	// old
																	// pasword
																	// into
																	// password
																	// history
					pht.setUpdatedDate(date);
					pht.setUserProfilesTblByUserId(oldbean);
					pht.setUserProfilesTblByUpdatedBy(oldbean);
					util.save(pht);
				} else if (phl.size() != 0) {
					Iterator it3 = phl.iterator();
					int i = 0;
					while (it3.hasNext()) {
						pht = (PasswordHistoryTbl) it3.next();
						if (encryptedpassword.equalsIgnoreCase(pht.getPassword())) {
							i++;
							request.setAttribute("Message",
									"Please do not use Old Passwords");
							return mapping.findForward("failure");
						}
					}
					if (i == 0) {
						pht.setPassword(oldbean.getIntialPassword()); // insterting
																		// old
																		// pasword
																		// into
																		// password
																		// history
						pht.setUpdatedDate(date);
						pht.setUserProfilesTblByUserId(oldbean);
						pht.setUserProfilesTblByUpdatedBy(oldbean);
						util.save(pht);
					}
				}
			}
			EmpDetailsTbl emp = new EmpDetailsTbl();
			emp.setEmployeeId(Long.parseLong(empID));
			String email = oldbean.getEmpDetailsTbl().getEmail();
			String mobile = oldbean.getEmpDetailsTbl().getEmergencyNo() + "";
			// String msg = "User password successfully changed to:-"+newpass;
			oldbean.setRepeatPassword(encryptedpassword);
			oldbean.setIntialPassword(encryptedpassword);
			oldbean.setEmpDetailsTbl(emp);
			oldbean.setAssignFlag((byte) 1);
			boolean flag = util.update(oldbean);
			if (flag) {
				if (email != null && !email.equals("")) {
					// util.sendMail(email, msg);
				}
				if (mobile != null && !mobile.equals("")) {
					// util.smsMethod( mobile,msg);
				}
				forward = "success";
				request.setAttribute("Message", "Password Successfully Changed");
				userses.setAttribute("Message", "Password Successfully Changed");
			} else {
				request.setAttribute("Message", "Error in Changing Password");
				userses.setAttribute("Message", "Error in Changing Password");
			}
		}
		return mapping.findForward(forward);
	}

		public ActionForward intialPassword(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response)throws Exception {
		HttpSession userses = request.getSession(false);
		UserProfilesTbl bean = (UserProfilesTbl) form;
		String newpass = bean.getIntialPassword();
		String passPhrase = "My Pass Phrase";
		StringEncrypter desEncrypter = new StringEncrypter(passPhrase);
		String encryptedpassword = desEncrypter.encrypt(newpass);
		UserProfilesTbl oldbean = new UserProfilesTbl();
		String forward = "failure";
		String ans = request.getParameter("answer");
		String empID = request.getParameter("empID");
		ArrayList list = new ArrayList();
		String username = request.getParameter("userName");
		oldbean.setUserName(username);
		
		LoginDAO dao = new LoginDAO();
		list = dao.getUserDetails(oldbean);
		
		if (list.size() == 0) {
			request.setAttribute("Message", "Enter Correct User Name ");
		}
		if (list.size() != 0) {
			Iterator it = list.iterator();
			while (it.hasNext()) {
				oldbean = (UserProfilesTbl) it.next();
			}
			if(oldbean.getAnswer().equals(ans)) {
			String intialPassword = oldbean.getIntialPassword().toString();
			if (encryptedpassword.trim().equals(intialPassword.trim())) {
				request.setAttribute("Message","Please Choose Different Password");
				return mapping.findForward("initial");
			} else {
				ArrayList phl = dao.getPasswordHistoryDetails(oldbean.getUserId());
				PasswordHistoryTbl pht = new PasswordHistoryTbl();
				Date date = new Date();
				if (phl.size() == 0) {
					pht.setPassword(oldbean.getIntialPassword()); // insterting
																	// old
																	// pasword
																	// into
																	// password
																	// history
					pht.setUpdatedDate(date);
					pht.setUserProfilesTblByUserId(oldbean);
					pht.setUserProfilesTblByUpdatedBy(oldbean);
					util.save(pht);
				} else {
					Iterator it3 = phl.iterator();
					int i = 0;
					while (it3.hasNext()) {
						pht = (PasswordHistoryTbl) it3.next();
						String phts = pht.getPassword().toString();
						if (encryptedpassword.trim().equals(phts.trim())) {
							i++;
							request.setAttribute("Message","Please do not use Old Passwords");
							return mapping.findForward("initial");
						}
					}
					if (i == 0) {
						pht.setPassword(oldbean.getIntialPassword()); // insterting
																		// old
																		// pasword
																		// into
																		// password
																		// history
						pht.setUpdatedDate(date);
						pht.setUserProfilesTblByUserId(oldbean);
						pht.setUserProfilesTblByUpdatedBy(oldbean);
						util.save(pht);
					}
				}
			}
			int questionID = Integer.parseInt(request
					.getParameter("questionId"));
			String answer = bean.getAnswer();
			empID = request.getParameter("empID");
			MasterSecurityQuestionTbl msq = new MasterSecurityQuestionTbl();
			msq.setQuestionId(questionID);
			EmpDetailsTbl emp = new EmpDetailsTbl();
			emp.setEmployeeId(Long.parseLong(empID));
			String email = oldbean.getEmpDetailsTbl().getEmail();
			String mobile = oldbean.getEmpDetailsTbl().getEmergencyNo() + "";
			// String msg = "User password successfully changed to:-"+newpass;
			oldbean.setRepeatPassword(encryptedpassword.trim());
			oldbean.setIntialPassword(encryptedpassword.trim());
			oldbean.setMasterSecurityQuestionTbl(msq);
			oldbean.setAnswer(answer);
			oldbean.setEmpDetailsTbl(emp);
			oldbean.setAssignFlag((byte) 1);
			boolean flag = util.update(oldbean);
			if (flag) {
				if (email != null && !email.equals("")) {
					// util.sendMail(email, msg);
				}
				if (mobile != null && !mobile.equals("")) {
					// util.smsMethod( mobile,msg);
				}
				forward = "success";
				request.setAttribute("Message", "Password Successfully Changed");
				userses.setAttribute("Message", "Password Successfully Changed");
			} else {
				forward ="initial";
				request.setAttribute("Message", "Error in changing Password");
				userses.setAttribute("Message", "Error in changing Password");
			}}else {
				forward ="initial";
				String questionId = request.getParameter("questionId");
				request.setAttribute("Message", "Please Enter Correct Answer");
				request.setAttribute("intialPassword", newpass);  
				request.setAttribute("repeatPassword", request.getParameter("repeatPassword")); 
				request.setAttribute("questionID", questionId);
				userses.setAttribute("Message", "Please Enter Correct Answer");
				
			}
		}
		return mapping.findForward(forward);
	}

	/**
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public ActionForward logout(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		try {
			HttpSession session = request.getSession(false);
			UserProfilesTbl user = (UserProfilesTbl) session
					.getAttribute("LoginDetails");
			 dao.upadteScrollCheckOut(user);
			request.getSession().invalidate();
			if (sessionManager.isExist(user.getUserName())) {
				sessionManager.removeSession(user.getUserName());
			}
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		}
		return mapping.findForward("success");
	}

	/**
	 * To Search Episode
	 * 
	 * @param mapping
	 *            ActionMapping
	 * @param form
	 *            ActionForm
	 * @param request
	 *            HttpServletRequest
	 * @param response
	 *            HttpServletResponse
	 * @return ActionForward object
	 * @throws Exception
	 */
	public ActionForward getEpisodeDetails(ActionMapping mapping,
			ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		log.info("-----: searchEpisode Method :-----");
		EpisodeDAO edao = new EpisodeDAO();
		ArrayList<EpisodeDetailsTbl> list = new ArrayList<EpisodeDetailsTbl>();
		String fromDate1 = request.getParameter("fromDate");
		String toDate1 = request.getParameter("toDate");
		Date fromDate = null;
		Date toDate = null;
		if (fromDate1 != null && !fromDate1.equals("")) {
			fromDate = util.convertStringToDateFormat(fromDate1);
		}
		if (toDate1 != null && !toDate1.equals("")) {
			toDate = util.convertStringToDateFormat(toDate1);
		}
		list = edao.searchEpisode(fromDate, toDate);
		JQueryDataTableParamModel param = DataTablesParamUtility
				.getParam(request);
		String sEcho = param.sEcho;
		int iTotalRecords; // total number of records (unfiltered)
		int iTotalDisplayRecords; // value will be set when code filters patient
									// by keyword
		JsonArray data = new JsonArray(); // data that will be shown in the
											// table
		iTotalRecords = list.size();
		List<EpisodeDetailsTbl> episode = new LinkedList<EpisodeDetailsTbl>();
		for (EpisodeDetailsTbl ed : list) {
			if ((ed.getPatientDetailsTbl() != null && ed.getPatientDetailsTbl()
					.getPatientId().toLowerCase()
					.contains(param.sSearch.toLowerCase()))
					|| (ed.getPatientDetailsTbl() != null && ed
							.getPatientDetailsTbl().getFirstName()
							.toLowerCase()
							.contains(param.sSearch.toLowerCase()))
					|| (ed.getEpisodeId().toLowerCase().contains(param.sSearch
							.toLowerCase()))
					|| (ed.getEpisodeType().toLowerCase()
							.contains(param.sSearch.toLowerCase()))
					|| (ed.getStatus().toLowerCase().contains(param.sSearch
							.toLowerCase()))
					|| (ed.getPatientDetailsTbl() != null
							&& ed.getPatientDetailsTbl().getMasterGenderTbl() != null && ed
							.getPatientDetailsTbl().getMasterGenderTbl()
							.getGenderDesc().toLowerCase()
							.contains(param.sSearch.toLowerCase()))
					|| (ed.getPatientDetailsTbl() != null
							&& ed.getPatientDetailsTbl().getDob() != null && util
							.convertDateFormat(
									ed.getPatientDetailsTbl().getDob())
							.toLowerCase()
							.contains(param.sSearch.toLowerCase()))) {
				episode.add(ed); // add episode that matches given search
									// criterion
			}
		}
		iTotalDisplayRecords = episode.size(); // number of episodes that match
												// search criterion should be
												// returned
		final int sortColumnIndex = param.iSortColumnIndex;
		final int sortDirection = param.sSortDirection.equals("asc") ? -1 : 1;
		Collections.sort(episode, new Comparator<EpisodeDetailsTbl>() {
			// @Override
			public int compare(EpisodeDetailsTbl ed1, EpisodeDetailsTbl ed2) {
				switch (sortColumnIndex) {
				case 0:
					return ed1
							.getPatientDetailsTbl()
							.getPatientId()
							.compareTo(
									ed2.getPatientDetailsTbl().getPatientId())
							* sortDirection;
				case 1:
					if (ed1.getPatientDetailsTbl().getFirstName() == null) {
						ed1.getPatientDetailsTbl().setFirstName("");
					}
					if (ed2.getPatientDetailsTbl().getFirstName() == null) {
						ed2.getPatientDetailsTbl().setFirstName("");
					}
					return ed1
							.getPatientDetailsTbl()
							.getFirstName()
							.compareTo(
									ed2.getPatientDetailsTbl().getFirstName())
							* sortDirection;
				case 2:
					return ed1.getEpisodeId().compareTo(ed2.getEpisodeId())
							* sortDirection;
				case 3:
					return ed1.getEpisodeType().compareTo(ed2.getEpisodeType())
							* sortDirection;
				case 4:
					return ed1.getGeneratedDate().compareTo(
							ed2.getGeneratedDate())
							* sortDirection;
				case 5:
					return ed1.getStatus().compareTo(ed2.getStatus())
							* sortDirection;
				case 6:
					if (ed1.getPatientDetailsTbl() != null) {
						if (ed1.getPatientDetailsTbl().getMasterGenderTbl() != null) {
							return ed1
									.getPatientDetailsTbl()
									.getMasterGenderTbl()
									.getGenderDesc()
									.compareTo(
											ed1.getPatientDetailsTbl()
													.getMasterGenderTbl()
													.getGenderDesc())
									* sortDirection;
						}
					} else {
						return 0;
					}
				}
				return 0;
			}
		});
		if (episode.size() < param.iDisplayStart + param.iDisplayLength) {
			episode = episode.subList(param.iDisplayStart, episode.size());
		} else {
			episode = episode.subList(param.iDisplayStart, param.iDisplayStart
					+ param.iDisplayLength);
		}
		try {
			JsonObject jsonResponse = new JsonObject();
			jsonResponse.addProperty("sEcho", sEcho);
			jsonResponse.addProperty("iTotalRecords", iTotalRecords);
			jsonResponse.addProperty("iTotalDisplayRecords",
					iTotalDisplayRecords);

			for (EpisodeDetailsTbl ed : episode) {
				JsonArray row = new JsonArray();
				// patient Id
				if (ed.getPatientDetailsTbl() != null
						&& ed.getPatientDetailsTbl().getPatientId() != null) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl()
							.getPatientId()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// patient Name
				if (ed.getPatientDetailsTbl() != null
						&& !ed.getPatientDetailsTbl().getFirstName().equals("")
						&& ed.getPatientDetailsTbl().getMiddleName() != null
						&& !ed.getPatientDetailsTbl().getMiddleName()
								.equals("")
						&& ed.getPatientDetailsTbl().getLastName() != null
						&& !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl()
							.getFirstName()
							+ " "
							+ ed.getPatientDetailsTbl().getMiddleName()
							+ " "
							+ ed.getPatientDetailsTbl().getLastName()));
				} else if (ed.getPatientDetailsTbl() != null
						&& !ed.getPatientDetailsTbl().getFirstName().equals("")
						&& ed.getPatientDetailsTbl().getMiddleName() != null
						&& !ed.getPatientDetailsTbl().getMiddleName()
								.equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl()
							.getFirstName()
							+ " "
							+ ed.getPatientDetailsTbl().getMiddleName()));
				} else if (ed.getPatientDetailsTbl() != null
						&& !ed.getPatientDetailsTbl().getFirstName().equals("")
						&& ed.getPatientDetailsTbl().getLastName() != null
						&& !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl()
							.getFirstName()
							+ " "
							+ ed.getPatientDetailsTbl().getLastName()));
				} else if (ed.getPatientDetailsTbl() != null
						&& !ed.getPatientDetailsTbl().getMiddleName()
								.equals("")
						&& ed.getPatientDetailsTbl().getLastName() != null
						&& !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl()
							.getMiddleName()
							+ " "
							+ ed.getPatientDetailsTbl().getLastName()));
				} else if (ed.getPatientDetailsTbl() != null
						&& !ed.getPatientDetailsTbl().getFirstName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl()
							.getFirstName()));
				} else if (ed.getPatientDetailsTbl() != null
						&& !ed.getPatientDetailsTbl().getMiddleName()
								.equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl()
							.getMiddleName()));
				} else if (ed.getPatientDetailsTbl() != null
						&& !ed.getPatientDetailsTbl().getLastName().equals("")) {
					row.add(new JsonPrimitive(ed.getPatientDetailsTbl()
							.getLastName()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Id
				row.add(new JsonPrimitive(ed.getEpisodeId()));
				// Episode Type
				if (ed.getEpisodeType() != null) {
					row.add(new JsonPrimitive(ed.getEpisodeType()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode generated date
				if (ed.getGeneratedDate() != null) {
					row.add(new JsonPrimitive(util.convertDateFormat(ed
							.getGeneratedDate())));
				} else {
					row.add(new JsonPrimitive(""));
				}
				// Episode Status
				if (ed.getStatus() != null) {
					row.add(new JsonPrimitive(ed.getStatus()));
				} else {
					row.add(new JsonPrimitive(""));
				}
				if (ed.getPatientDetailsTbl() != null) {
					if (ed.getPatientDetailsTbl().getMasterGenderTbl() != null) {
						row.add(new JsonPrimitive(ed.getPatientDetailsTbl()
								.getMasterGenderTbl().getGenderDesc()));
					} else {
						row.add(new JsonPrimitive(""));
					}
				} else {
					row.add(new JsonPrimitive(""));
				}
				if (ed.getPatientDetailsTbl() != null) {
					if (ed.getPatientDetailsTbl().getDob() != null) {
						String date = util.convertDateFormat(ed
								.getPatientDetailsTbl().getDob());
						row.add(new JsonPrimitive(date));
					} else {
						row.add(new JsonPrimitive(""));
					}
				} else {
					row.add(new JsonPrimitive(""));
				}
				data.add(row);
			}
			jsonResponse.add("aaData", data);
			response.getWriter().print(jsonResponse.toString());
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			out.flush();
			if (!response.isCommitted()) {
				return mapping.findForward("success");
			} else {
				return null;
			}
		} catch (JsonIOException e) {
			util.printStackTraceMessage(e);
			log.error(e);
			response.setContentType("text/html");
			response.getWriter().print(e.getMessage());
			return mapping.findForward("failure");
		}
	}

	// Will be called in case a person refresh it from loginAction.do having no
	// dispatch method
	protected ActionForward unspecified(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		log.info("===================================================================");
		return mapping.findForward("noDispatchMethod");
	}
	 private static final String NUMBERS = "1234567890";
	 private static final int LENGTH = 6;
	 
	public ActionForward generateOTP(ActionMapping mapping,ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
	 		log.info("-----: generateOTP Method :-----");
	 		response.setContentType("text/xml");
	 		response.setHeader("Cache-Control", "no-cache"); 
	 		String userName="";
	 		if(request.getParameter("userName")!=null && !request.getParameter("userName").equals("")){
	 			userName  	= request.getParameter("userName");
	 		}
	 		String msg="",mobileNo="",message="";
	 		try {
	 			UserProfilesTbl p = (UserProfilesTbl)util.getObject("UserProfilesTbl","userName",userName,0,0l);
	 			if(p!=null){
		 			if(p.getEmpDetailsTbl()!=null && p.getEmpDetailsTbl().getEmergencyNo()!=null && p.getEmpDetailsTbl().getEmergencyNo()!="0"){
		 				mobileNo =  p.getEmpDetailsTbl().getEmergencyNo().toString();
		 			}
	 			}
	 		if(p!=null && !p.equals("")){
	 			Calendar cal=Calendar.getInstance();
	 			cal.setTimeInMillis(System.currentTimeMillis());
	 			SecureRandom random = new SecureRandom();
	 	                char[] otpArry = new char[LENGTH];
	 	                for (int i = 0; i < LENGTH; i++)
	 	                        otpArry[i] = NUMBERS.charAt(random.nextInt(NUMBERS.length()));
	 	                String  otp = new String(otpArry);
	 	               if(mobileNo!=null && !mobileNo.equals("")){
	 	                  if(otp!=null && otp!=""){
	 	                	p.setOtpLoginId(otp);
	 	                    sdf.applyPattern("HH:mm");
	 	                    String s = sdf.format((Date)cal.getTime());
	 	                    Date d1=sdf.parse(s);	
	 	                    p.setOtpLoginTime(d1);
	 	                    util.update(p);
	 	                	message = "The OTP to verify your mobile number on HMIS-Crane Global Solutions Limited is "+otp+" -CGSL";
	 	                	util.smsMethod(mobileNo, message);
	 	                	msg = "OTP Sent Successfully to your registered mobile.";
	 	                  }
	 	                }else{
	 	                	msg="Mobile No. is not updated, Please contact Admin.";
	 	                }
	 		}else{
	 			msg="Enter Correct Username";
	 		}
	 		response.getWriter().write(msg);
	 		} catch(Exception e) {
	 			util.printStackTraceMessage(e);
	 			log.error(e);
	 		}
	 		return mapping.findForward(null);
	 	}
	
}