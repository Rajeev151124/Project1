package com.cgsl.neura.operations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import com.cgsl.neura.bean.HmsDateComparator;
import com.cgsl.neura.bean.HmsPriceComparator;
import com.cgsl.neura.bean.PricingComparisionVO;
import com.cgsl.neura.bean.QuotationVO;
import com.cgsl.neura.utility.Utility;
@SuppressWarnings({"unchecked","rawtypes"})
public class PricingComparisionDBAction extends DispatchAction {
	Utility ut = Utility.getInstance();
	org.apache.log4j.Logger log	=	Logger.getLogger(PricingComparisionDBAction.class);
	public ActionForward display(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		boolean fromprflag=false;
		boolean toprflag = false;
		boolean fromrfqflag = false;
		boolean torfqflag = false;
		ArrayList rfqlist=null;
		String coll_no = "";
		ArrayList rfq = null;
		QuotationVO qvo=new QuotationVO();
		PricingComparisionDAO pcdao = new PricingComparisionDAO();
		if(request.getParameter("fromprid")!=null && !request.getParameter("fromprid").equals("") ){
			qvo.setFromprid(request.getParameter("fromprid"));
			request.setAttribute("FROMPRID",qvo.getFromprid());
			fromprflag = true;
		}
		if(request.getParameter("toprid")!=null && !request.getParameter("toprid").equals("")){
			qvo.setToprid(request.getParameter("toprid"));
			request.setAttribute("TOPRID",qvo.getToprid());
			toprflag = true;
		}
		if(fromprflag && toprflag){
			rfqlist = pcdao.getRFQByPR(qvo);
		}else{
			if(qvo.getFromprid()!=null && !qvo.getFromprid().equals("")){
				rfqlist = pcdao.getRFQByPR(qvo);
				fromrfqflag = true;
			}
			if(qvo.getToprid()!=null && !qvo.getToprid().equals("")){
				rfqlist = pcdao.getRFQByPR(qvo);
				torfqflag = true;
			}
		}
		if(request.getParameter("collectiveNo")!=null && !request.getParameter("collectiveNo").equals("")){
			qvo.setCollectiveNo(request.getParameter("collectiveNo"));
			coll_no = qvo.getCollectiveNo();
			request.setAttribute("CollectiveNO",qvo.getCollectiveNo());
			rfq = pcdao.GetRFQListByCollectiveNo(qvo);
		}
		ArrayList rfq1 = new ArrayList();
		if(coll_no.equals("")){
			if(rfqlist!=null){
				for(int i=0;i<rfqlist.size();i++){
					rfq=pcdao.getRFQList(rfqlist.get(i).toString());
						if(rfq!=null && rfq.size()>0){
							for (int j = 0; j < rfq.size(); j++) {
								rfq1.add((QuotationVO)rfq.get(j));
							}
						}
					rfq=rfq1;
					if(i==0){
						request.setAttribute("FROM_RFQID",rfqlist.get(i).toString());
						qvo.setFromrfqid(rfqlist.get(i).toString());
					}
					if(i==(rfqlist.size()-1)){
						request.setAttribute("TO_RFQID",rfqlist.get(i).toString());
						qvo.setTorfqid(rfqlist.get(i).toString());
					}
				}
			}
		}else{
			QuotationVO q_vo = null;
			for(int i=0;i<rfq.size();i++){
				q_vo= (QuotationVO)rfq.get(i);
				if(i==0){
					request.setAttribute("FROM_RFQID",q_vo.getFromrfqid());
					qvo.setFromrfqid(q_vo.getFromrfqid());
				}
				if(i==rfq.size()-1){
					request.setAttribute("TO_RFQID",q_vo.getFromrfqid());
					qvo.setTorfqid(q_vo.getFromrfqid());
				}
			}
		}
		if(request.getParameter("fromrfqid")!=null && !request.getParameter("fromrfqid").equals("")){
				qvo.setFromrfqid(request.getParameter("fromrfqid"));
				request.setAttribute("FROMRFQID",qvo.getFromrfqid());
				fromrfqflag = true;
		}
		if(request.getParameter("torfqid")!=null && !request.getParameter("torfqid").equals("")){
				qvo.setTorfqid(request.getParameter("torfqid"));
				request.setAttribute("TORFQID",qvo.getTorfqid());
				torfqflag = true;
		}
		if(coll_no.equals("")){		
			if(fromrfqflag && torfqflag){
				rfq = pcdao.GetRF_QList(qvo);	
			}else{
				if(qvo.getFromrfqid()!=null && !qvo.getFromrfqid().equals("") && fromrfqflag){
						rfq = pcdao.getRFQList(qvo.getFromrfqid());  
				}
				if(qvo.getTorfqid()!=null && !qvo.getTorfqid().equals("") && torfqflag){
						rfq = pcdao.getRFQList(qvo.getTorfqid());
				}
			}
		}else{
			
			if(qvo.getFromrfqid()!=null && !qvo.getFromrfqid().equals("") && fromrfqflag){
					rfq = pcdao.getRFQList(qvo.getFromrfqid());  	
			}
			if(qvo.getTorfqid()!=null && !qvo.getTorfqid().equals("") && torfqflag){
					rfq = pcdao.getRFQList(qvo.getTorfqid());
			}
			if(request.getParameter("collectiveNo")!=null && !request.getParameter("collectiveNo").equals("")){
				qvo.setCollectiveNo(request.getParameter("collectiveNo"));
				coll_no = qvo.getCollectiveNo();
				request.setAttribute("CollectiveNO",qvo.getCollectiveNo());
				rfq = pcdao.GetRFQListByCollectiveNo(qvo);
			}
		}
		Map hmsMap = new HashMap();
		List hmsList = new ArrayList();
		String genKey ="";
		PricingComparisionVO pcvo = null;
		QuotationVO vo=new QuotationVO();
		SortedSet vendorID = new TreeSet();
		SortedSet MatID = new TreeSet();
		if(rfq!=null){
			for(int i=rfq.size()-1;i>=0;i--){
				vo=(QuotationVO)rfq.get(i);
				vendorID.add(vo.getVendorid());
				MatID.add(vo.getMaterialid());
			}
		}
		String matid="",vendid="";
		Iterator matit = MatID.iterator();
		int size =0;
		int k =1;
		while(matit.hasNext()){
			matid = (String)matit.next();
			Iterator vend = vendorID.iterator();
			k=1;
			size = vendorID.size();
			while(vend.hasNext()){
				vendid=(String)vend.next();
				pcvo = ut.getPriceandDeliveryDate(matid,vendid,qvo.getFromrfqid(),qvo.getTorfqid());
				if(pcvo!=null){
					if(pcvo.getPrice()>0){
						hmsList.add(pcvo);
					}
					genKey = pcvo.getMaterialID()+"-"+pcvo.getVendorID();
					hmsMap.put(genKey,pcvo);
					k++;
				}
			}
		}
		boolean bmaxRank = true;
		int maxrank = 0;
		int sublistsize = 0;
		int i_sublist = 1;
		boolean pricebool =false;
		boolean deldatebool =false;
		if(request.getParameter("price")!=null){
			if(request.getParameter("price").equals("1")){
				pricebool = true;
			}else{
				if(request.getParameter("price").equals("2")){
					deldatebool = true;
				}
			}
		}
		if(pricebool){
			Collections.sort(hmsList,new HmsPriceComparator());
		}
		if(deldatebool){
			Collections.sort(hmsList,new HmsDateComparator());
		}
		PricingComparisionVO prcvo = null;
		String material_id1="";
		for(int i=0;i<hmsList.size();i++){
			if(i==0){
				prcvo = (PricingComparisionVO)hmsList.get(i);
				material_id1 = prcvo.getMaterialID();
			}
		}
		prcvo = null;
		for(int i =0; i<hmsList.size(); i++){
			prcvo = (PricingComparisionVO)hmsList.get(i);
			if(i!=0){
				if(!material_id1.equals(prcvo.getMaterialID())){
					maxrank=0;
					material_id1=prcvo.getMaterialID();
				}
			}
			if(bmaxRank){
				if(pricebool){
					sublistsize = getNextSubListSize(hmsList,i);
				}
				if(deldatebool){
					sublistsize = getNextSubListSizeByDate(hmsList,i);
				}
				i_sublist = 1;
				if(sublistsize>1){
					bmaxRank = false;
				}else{
					bmaxRank = true;
				}
				if(prcvo.isFlag()){
					maxrank =0;
				}
				maxrank = maxrank+sublistsize;
			}else{
				i_sublist++;
				if(i_sublist == sublistsize){
					bmaxRank = true;
				}
			}
			prcvo.setRank(maxrank);
			genKey = prcvo.getMaterialID()+"-"+prcvo.getVendorID();
			hmsMap.put(genKey,prcvo);
		}
		Set keyset =hmsMap.keySet();
		Iterator keyit = keyset.iterator();
		while(keyit.hasNext()){
			prcvo = (PricingComparisionVO)hmsMap.get(keyit.next());
		}
		request.setAttribute("PList",rfq);
		request.setAttribute("HMSMAP",hmsMap);
		return mapping.findForward("success");
	}
	public static int getNextSubListSize(List hmsList, int j){
		
		List sublist = hmsList.subList(j,hmsList.size());
		double price_init = ((PricingComparisionVO)sublist.get(0)).getPrice();
		String mat_id_init = ((PricingComparisionVO)sublist.get(0)).getMaterialID();
		String mat_id ="";
		double price =0;
		List subList = new ArrayList();
		subList.add(sublist.get(0));
		for(int i=1; i<sublist.size();i++){
			mat_id= ((PricingComparisionVO)sublist.get(i)).getMaterialID();
			if(mat_id_init.equals(mat_id)){
				price =((PricingComparisionVO)sublist.get(i)).getPrice();
				if(price_init == price){
					subList.add(sublist.get(i));
				}else{
					break;
				}
			}else{
				break;
			}
		}
		return subList.size();
	}
	public static int getNextSubListSizeByDate(List hmsList, int j){
	
		List sublist = hmsList.subList(j,hmsList.size());
		String del_date_init = ((PricingComparisionVO)sublist.get(0)).getDeliveryDate();
		String mat_id_init = ((PricingComparisionVO)sublist.get(0)).getMaterialID();
		String mat_id ="";
		String del_date ="";
		List subList = new ArrayList();
		subList.add(sublist.get(0));
		for(int i=1; i<sublist.size();i++){
			mat_id= ((PricingComparisionVO)sublist.get(i)).getMaterialID();
			if(mat_id_init.equals(mat_id)){
				del_date =((PricingComparisionVO)sublist.get(i)).getDeliveryDate();
				if(del_date_init.equals(del_date)){
					subList.add(sublist.get(i));
				}else{
					break;
				}
			}else{
				break;
			}
		}
		return subList.size();
	}
	
	public ActionForward reset(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)throws Exception{
		return mapping.findForward("success");
	} 

}
