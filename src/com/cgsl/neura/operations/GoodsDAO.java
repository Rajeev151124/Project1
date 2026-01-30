package com.cgsl.neura.operations;

import java.awt.Color;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;

import com.cgsl.neura.bean.GoodsInventoryReceivedInputVO;
import com.cgsl.neura.bean.GoodsIssueItemTbl;
import com.cgsl.neura.bean.GoodsReceiveHeaderTbl;
import com.cgsl.neura.bean.GoodsReceiveItemTbl;
import com.cgsl.neura.bean.InventoryBatchTbl;
import com.cgsl.neura.bean.ItemWiseReturnHeaderTbl;
import com.cgsl.neura.bean.ItemWiseReturnTbl;
import com.cgsl.neura.bean.MasterCostCenterTbl;
import com.cgsl.neura.bean.MasterLocationTbl;
import com.cgsl.neura.bean.MasterMaterialGeneralTbl;
import com.cgsl.neura.bean.MasterMaterialStoreTbl;
import com.cgsl.neura.bean.MasterMmfiIntegrationTbl;
import com.cgsl.neura.bean.MasterMovementTypeTbl;
import com.cgsl.neura.bean.MasterParameterValuesTbl;
import com.cgsl.neura.bean.MasterProfitCenterTbl;
import com.cgsl.neura.bean.MasterStockTypeTbl;
import com.cgsl.neura.bean.MasterStoreTbl;
import com.cgsl.neura.bean.MasterValuationClassTbl;
import com.cgsl.neura.bean.MasterVendorTbl;
import com.cgsl.neura.bean.MsMatServiceHeaderSpTbl;
import com.cgsl.neura.bean.PurchaseOrderItemTbl;
import com.cgsl.neura.bean.ReservationItemTbl;
import com.cgsl.neura.bean.TransferPostingItemTbl;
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
@SuppressWarnings({"unchecked","rawtypes","deprecation","unlikely-arg-type"})
public class GoodsDAO {
	org.apache.log4j.Logger log = Logger.getLogger(GoodsDBAction.class);
	Utility util = Utility.getInstance();
	DecimalFormat df = new DecimalFormat("0.00");

	public ArrayList fetGoods(String poId) {
		Session session = null;
		ArrayList list1 = null;
		ArrayList list = new ArrayList();
		GoodsInventoryReceivedInputVO bean1 = null;
		long serverTime = System.currentTimeMillis(); // Get current server
														// time.
		java.util.Date resultdate = new java.util.Date(serverTime);
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = " from PurchaseOrderItemTbl p where p.isDelete=0 and p.purchaseOrderTbl.poId='"+ poId + "' and p.isGrReceived=false";
			list1 = (ArrayList) session.createQuery(hql).list();
			if (list1 != null & list1.size() > 0) {
				Iterator it = list1.iterator();
				while (it.hasNext()) {
					PurchaseOrderItemTbl pot = (PurchaseOrderItemTbl) it.next();
					bean1 = new GoodsInventoryReceivedInputVO();
					if (pot.getPurchaseOrderTbl() != null) {
						bean1.setPoid(pot.getPurchaseOrderTbl().getPoId());
					}
					if(pot.getLineItemNo()!=null){
					bean1.setLineId(pot.getLineItemNo());
					}
					if(pot.getPack()!=null){
					bean1.setPack(pot.getPack());
					}
					if(pot.getFreeQuantity()!=null){
					bean1.setFreeQty(pot.getFreeQuantity());
					}
					if (pot.getMsMatServiceHeaderSpTbl() != null) {
						bean1.setMaterialId(pot.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId() + "");
						bean1.setMaterialDesc(pot.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						if (pot.getMsMatServiceHeaderSpTbl().getMasterProfitCenterTbl() != null) {
							bean1.setProfitCenter(pot.getMsMatServiceHeaderSpTbl().getMasterProfitCenterTbl().getProfitCenterId()+ "");
							bean1.setProfitCenterDesc(pot.getMsMatServiceHeaderSpTbl().getMasterProfitCenterTbl().getProfitCenterLongDesc()+ "");
						}
						if (pot.getMsMatServiceHeaderSpTbl().getMasterValuationClassTbl() != null) {
							bean1.setValuationClassId(pot.getMsMatServiceHeaderSpTbl().getMasterValuationClassTbl().getValuationClassId());
						}
					}
					bean1.setQuantityOrdered(pot.getQuantity());
					String qry = "select sum(g.qtyReceived) from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId in(select p.materialDocumentId from GoodsReceiveHeaderTbl p where p.documentId='"+ poId+ "' and p.transactionId='PO') and g.lineItemNo="+ pot.getLineItemNo() + "";
					Double qtyRec = (Double) session.createQuery(qry).uniqueResult();
					if (qtyRec != null) {
						bean1.setQtyReceived(qtyRec);
					} else {
						bean1.setQtyReceived(0.00);
					}
					if (pot.getMasterUomTbl() != null) {
						bean1.setUom(pot.getMasterUomTbl().getUomId() + "");
						bean1.setUomdesc(pot.getMasterUomTbl().getUomDesc());
					}
					if (pot.getMasterMaterialGroupSpTbl() != null) {
						bean1.setMaterialGroupDesc(pot.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
					} else {
						bean1.setMaterialGroupDesc(" ");
					}
					if (pot.getMasterLocationTbl() != null) {
						bean1.setLocation(pot.getMasterLocationTbl().getLocationDesc());
					}
					if (pot.getMasterStoreTbl() != null) {
						bean1.setStoreid(pot.getMasterStoreTbl().getStoreId()+ "");
						bean1.setStore(pot.getMasterStoreTbl().getStoreDesc());
					}
					if (pot.getPurchaseOrderTbl().getMasterVendorTbl() != null) {
						bean1.setVendor(pot.getPurchaseOrderTbl().getMasterVendorTbl().getVendorDesc());
						bean1.setVendorid(pot.getPurchaseOrderTbl().getMasterVendorTbl().getVendorId());
					}
					if (pot.getMasterLocationTbl() != null) {
						bean1.setLocationid(pot.getMasterLocationTbl().getLocationId() + "");
					}
					if (pot.getMasterMaterialGroupSpTbl() != null) {
						bean1.setMaterialGroup(pot.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()+ "");
					} else {
						bean1.setMaterialGroup(" ");
					}
					// Discount
					if (pot.getDiscountPercentage() != null) {
						bean1.setDiscountPercentage(pot.getDiscountPercentage());
					} else {
						bean1.setDiscountPercentage(0d);
					}
					bean1.setDiscountAmt(pot.getDiscountAmount());
					// VAT
					if (pot.getMasterTaxTbl() != null) {
						bean1.setVatPercentage(pot.getMasterTaxTbl().getTaxRate());
					}
					if (pot.getPoAmount() != null) {
						bean1.setPoAmount(pot.getPoAmount());
					}
					bean1.setVatPrice(pot.getVatPrice());
					// Amount
					bean1.setAmount(pot.getAmount());
					// serviceTax
					if (pot.getMasterServiceTaxTbl() != null) {
						bean1.setServiceTaxPercentage(pot.getMasterServiceTaxTbl().getServiceTaxRate());
					}
					bean1.setServiceTaxAmt(pot.getServiceVatPrice());
					// added for GRN
					if (pot.getSgstTaxId() != null) {
						bean1.setSgstpercentage(pot.getSgstTaxId().getTaxRate());
					}
					if (pot.getSgstServiceAmt() != null) {
						bean1.setSgstamount(pot.getSgstServiceAmt());
					}
					if (pot.getCgstTaxId() != null) {
						bean1.setCgstpercentage(pot.getCgstTaxId().getTaxRate());
					}
					if (pot.getCgstServiceAmt() != null) {
						bean1.setCgstamount(pot.getCgstServiceAmt());
					}
					if (pot.getIgstTaxId() != null) {
						bean1.setIgstpercentage(pot.getIgstTaxId().getTaxRate());
					}
					if (pot.getIgstServiceAmt() != null) {
						bean1.setIgstamount(pot.getIgstServiceAmt());
					}
					if (pot.getMsMatServiceHeaderSpTbl() != null
							&& pot.getMsMatServiceHeaderSpTbl().getHsnCode() != null
							&& !pot.getMsMatServiceHeaderSpTbl().getHsnCode()
									.equals("")) {
						bean1.setHsnCode(pot.getMsMatServiceHeaderSpTbl()
								.getHsnCode());
					} else {
						bean1.setHsnCode("");
					}
					if (pot.getSgstTaxId() != null) {
						bean1.setSgstid(pot.getSgstTaxId().getGstTaxId());
					}
					if (pot.getCgstTaxId() != null) {
						bean1.setCgstid(pot.getCgstTaxId().getGstTaxId());
					}
					if (pot.getIgstTaxId() != null) {
						bean1.setIgstid(pot.getIgstTaxId().getGstTaxId());
					}

					bean1.setDateOfProduction(resultdate);
					bean1.setPurchasePrice(pot.getPrice());
					list.add(bean1);
				}
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}

	public ArrayList getStokeTypeList() {
		ArrayList<MasterStockTypeTbl> list = new ArrayList<MasterStockTypeTbl>();
		ArrayList stokeTypeList = new ArrayList();
		try {
			list = util.search("MasterStockTypeTbl"); // getTableListbyTable("stockTypeId","stockTypeDesc","MasterStockTypeTbl");
			Iterator it = list.iterator();
			while (it.hasNext()) {
				MasterStockTypeTbl mst = (MasterStockTypeTbl) it.next();
				GoodsInventoryReceivedInputVO bean = new GoodsInventoryReceivedInputVO();
				bean.setStocktype(mst.getStockTypeId() + "");
				bean.setStocktypeDesc(mst.getStockTypeDesc());
				stokeTypeList.add(bean);
			}
		} catch (Exception e) {
			log.error(e);
		}
		return stokeTypeList;
	}

	public ArrayList getmovementTypeList(String movementType) {
		ArrayList<MasterMovementTypeTbl> list = new ArrayList<MasterMovementTypeTbl>();
		ArrayList movementTypeList = new ArrayList();
		if ((movementType.equals("Return Delivery"))
				|| (movementType == "Return Delivery")) {
			movementType = "Goods return";
		}
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			/*String hql = "from MasterMovementTypeTbl where movementTypeDesc like  '"
					+ movementType
					+ "%' and movementTypeDesc not like '%revers%' and blocked!=1 ";*/
			String hql = "from MasterMovementTypeTbl where blocked!=1 ";
			list = (ArrayList<MasterMovementTypeTbl>) session.createQuery(hql)
					.list();
			session.getTransaction().commit();
			Iterator it = list.iterator();
			while (it.hasNext()) {
				MasterMovementTypeTbl mmt = (MasterMovementTypeTbl) it.next();
				GoodsInventoryReceivedInputVO bean = new GoodsInventoryReceivedInputVO();
				bean.setMovementTypeId(mmt.getMovementTypeId() + "");
				bean.setMovementTypeDesc(mmt.getMovementTypeDesc());
				movementTypeList.add(bean);
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return movementTypeList;
	}

	public ArrayList getTableListbyTable(String id, String desc,
			String tableName) {
		ArrayList list = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "select c." + id + ", c." + desc + " from "
					+ tableName + " c";
			list = (ArrayList) session.createQuery(hql).list();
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

	public ArrayList getPurchaseOrderItem(String poid, long lineItemNo) {
		ArrayList list = new ArrayList<PurchaseOrderItemTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "from PurchaseOrderItemTbl where purchaseOrderTbl.poId='"
					+ poid + "' and lineItemNo=" + lineItemNo;
			list = (ArrayList<PurchaseOrderItemTbl>) session.createQuery(hql)
					.list();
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

	public boolean getCenterStore(String storeId) {
		ArrayList list = new ArrayList<MasterStoreTbl>();
		Session session = null;
		boolean flag = false;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "from MasterStoreTbl where storeId='" + storeId
					+ "' and centeralStore=1";
			list = (ArrayList<MasterStoreTbl>) session.createQuery(hql).list();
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

	public ArrayList<MasterMaterialStoreTbl> getMaterialStore(
			String materialId, String locationID, String storeID) {
		ArrayList list = new ArrayList<MasterMaterialStoreTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "from MasterMaterialStoreTbl where masterLocationTbl.locationId="
					+ locationID
					+ " and masterStoreTbl.storeId="
					+ storeID
					+ " and msMatServiceHeaderSpTbl.materialServiceSpId='"
					+ materialId + "'";
			list = (ArrayList<MasterMaterialStoreTbl>) session.createQuery(hql)
					.list();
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

	public ArrayList<MasterMaterialStoreTbl> getMasterMaterialGeneral(
			int materialId, String locationID) {
		ArrayList list = new ArrayList<MasterMaterialGeneralTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "from MasterMaterialGeneralTbl where masterLocationTbl.locationId="
					+ locationID
					+ "  and msMatServiceHeaderSpTbl.materialServiceSpId="
					+ materialId;
			list = (ArrayList<MasterMaterialGeneralTbl>) session.createQuery(
					hql).list();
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

	public ArrayList<MsMatServiceHeaderSpTbl> getMasterMaterialServiceHeader(
			int materialId) {
		ArrayList list = new ArrayList<MsMatServiceHeaderSpTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "from msMatServiceHeaderSpTbl t where t.materialServiceSpId='"
					+ materialId + "'";
			list = (ArrayList<MsMatServiceHeaderSpTbl>) session
					.createQuery(hql).list();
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

	public int getUpdateMaterialServiceHeader(double movprice, double stprice,
			int matserviceid, String locationId) {
		int i = 0;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry = session
					.createQuery("update msMatServiceHeaderSpTbl  n set n.movingPrice ="
							+ movprice
							+ " ,n.standaredPrice="
							+ stprice
							+ "  where n.materialServiceSpId ='"
							+ matserviceid
							+ "' and n.masterLocationTbl.locationId="
							+ locationId);
			i = qry.executeUpdate();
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

	public ArrayList<MsMatServiceHeaderSpTbl> getValuation(String materialId) {
		ArrayList list = new ArrayList<MsMatServiceHeaderSpTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "from MsMatServiceHeaderSpTbl t where t.materialServiceSpId='"
					+ materialId + "'";
			list = (ArrayList<MsMatServiceHeaderSpTbl>) session
					.createQuery(hql).list();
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

	public int getUpdateMasterMaterialStore(int totStock, int unres, int qly,
			int con_unres, int con_qly, double totprice, String matserviceid,
			String storeId) {
		int i = 0;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry = session
					.createQuery(" update MasterMaterialStoreTbl  n set n.storeStockInUnrestricted ="
							+ unres
							+ " , n.storeStockInQuality="
							+ qly
							+ " , n.storeStockInConsignmentUnrestricted="
							+ con_unres
							+ " , n.storeStockInConsignmentQuality="
							+ con_qly
							+ " , n.totalStock="
							+ totStock
							+ " , n.totalPrice="
							+ totprice
							+ "  where n.msMatServiceHeaderSpTbl.materialServiceSpId ='"
							+ matserviceid
							+ "' and n.masterStoreTbl.storeId="
							+ Integer.parseInt(storeId));
			i = qry.executeUpdate();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return i;
	}

	public int getUpdateMasterMaterialGeneral(int unres, int qly,
			int con_unres, int con_qly, double totprice, String matserviceid,
			String locationId) {
		int i = 0;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry = session
					.createQuery(" update MasterMaterialGeneralTbl  n set n.storeStockInUnrestricted ="
							+ unres
							+ " , n.storeStockInQuality="
							+ qly
							+ " , n.storeStockInConsignmentUnrestricted="
							+ con_unres
							+ " , n.storeStockInConsignmentQuality="
							+ con_qly
							+ " , n.totalStock="
							+ unres
							+ " , n.totalPrice="
							+ totprice
							+ "  where n.msMatServiceHeaderSpTbl.materialServiceSpId ='"
							+ matserviceid
							+ "' and n. masterLocationTbl.locationId='"
							+ locationId + "'");
			i = qry.executeUpdate();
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

	/*** ------------- fetchGROthers methods ----------------- */
	public ArrayList getMasterValuationList() {
		ArrayList<MasterValuationClassTbl> list = new ArrayList<MasterValuationClassTbl>();
		ArrayList valuationClassList = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<MasterValuationClassTbl>) session.createQuery(
					"from MasterValuationClassTbl ").list();
			session.getTransaction().commit();
			Iterator it = list.iterator();
			if (list.size() > 0) {
				while (it.hasNext()) {
					MasterValuationClassTbl mvc = (MasterValuationClassTbl) it
							.next();
					GoodsInventoryReceivedInputVO bean = new GoodsInventoryReceivedInputVO();
					bean.setValuationClass(mvc.getValuationClassId() + "");
					bean.setValuationClassDesc(mvc.getValuationClassDesc());
					valuationClassList.add(bean);
				}
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return valuationClassList;
	}

	public ArrayList getProfitCenterList() {
		ArrayList<MasterProfitCenterTbl> list = new ArrayList<MasterProfitCenterTbl>();
		ArrayList profitCenterList = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<MasterProfitCenterTbl>) session.createQuery(
					"from MasterProfitCenterTbl ").list();
			session.getTransaction().commit();
			Iterator it = list.iterator();
			if (list.size() > 0) {
				while (it.hasNext()) {
					MasterProfitCenterTbl mpc = (MasterProfitCenterTbl) it
							.next();
					GoodsInventoryReceivedInputVO bean = new GoodsInventoryReceivedInputVO();
					bean.setProfitCenter(mpc.getProfitCenterId() + "");
					bean.setProfitCenterDesc(mpc.getProfitCenterShortDesc());
					profitCenterList.add(bean);
				}
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return profitCenterList;
	}

	public ArrayList getCostCenterList() {
		ArrayList<MasterCostCenterTbl> list = new ArrayList<MasterCostCenterTbl>();
		ArrayList costCenterList = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<MasterCostCenterTbl>) session.createQuery(
					"from MasterCostCenterTbl ").list();
			session.getTransaction().commit();
			Iterator it = list.iterator();
			if (list.size() > 0) {
				while (it.hasNext()) {
					MasterCostCenterTbl mcc = (MasterCostCenterTbl) it.next();
					GoodsInventoryReceivedInputVO bean = new GoodsInventoryReceivedInputVO();
					bean.setCostcenterid(mcc.getCostCenterId() + "");
					bean.setCostcenterdesc(mcc.getCostCenterShortDesc());
					costCenterList.add(bean);
				}
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return costCenterList;
	}

	public ArrayList getGlAccountList() {
		ArrayList<MasterCostCenterTbl> list = new ArrayList<MasterCostCenterTbl>();
		ArrayList costCenterList = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<MasterCostCenterTbl>) session.createQuery(
					"from MasterCostCenterTbl ").list();
			session.getTransaction().commit();
			Iterator it = list.iterator();
			if (list.size() > 0) {
				while (it.hasNext()) {
					MasterCostCenterTbl mcc = (MasterCostCenterTbl) it.next();
					GoodsInventoryReceivedInputVO bean = new GoodsInventoryReceivedInputVO();
					bean.setCostcenterid(mcc.getCostCenterId() + "");
					bean.setCostcenterdesc(mcc.getCostCenterShortDesc());
					costCenterList.add(bean);
				}
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return costCenterList;
	}

	public ArrayList getStoreList() {
		ArrayList<MasterStoreTbl> list = new ArrayList<MasterStoreTbl>();
		ArrayList storeList = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<MasterStoreTbl>) session.createQuery(
					"from MasterStoreTbl ").list();
			session.getTransaction().commit();
			Iterator it = list.iterator();
			if (list.size() > 0) {
				while (it.hasNext()) {
					MasterStoreTbl mst = (MasterStoreTbl) it.next();
					GoodsInventoryReceivedInputVO bean = new GoodsInventoryReceivedInputVO();
					bean.setStoreid(mst.getStoreId() + "");
					bean.setStore(mst.getStoreDesc());
					storeList.add(bean);
				}
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return storeList;
	}

	public ArrayList getLocationList() {
		ArrayList<MasterLocationTbl> list = new ArrayList<MasterLocationTbl>();
		ArrayList locationTbl = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<MasterLocationTbl>) session.createQuery(
					"from MasterLocationTbl ").list();
			session.getTransaction().commit();
			Iterator it = list.iterator();
			if (list.size() > 0) {
				while (it.hasNext()) {
					MasterLocationTbl mlt = (MasterLocationTbl) it.next();
					GoodsInventoryReceivedInputVO bean = new GoodsInventoryReceivedInputVO();
					bean.setLocationid(mlt.getLocationId() + "");
					bean.setLocation(mlt.getLocationDesc());
					locationTbl.add(bean);
				}
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return locationTbl;
	}

	public ArrayList getVendorList() {
		ArrayList<MasterVendorTbl> list = new ArrayList<MasterVendorTbl>();
		ArrayList masterVendorList = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<MasterVendorTbl>) session.createQuery(
					"from MasterVendorTbl ").list();
			session.getTransaction().commit();
			Iterator it = list.iterator();
			if (list.size() > 0) {
				while (it.hasNext()) {
					MasterVendorTbl mvt = (MasterVendorTbl) it.next();
					GoodsInventoryReceivedInputVO bean = new GoodsInventoryReceivedInputVO();
					bean.setVendorid(mvt.getVendorId());
					bean.setVendor(mvt.getVendorDesc());
					masterVendorList.add(bean);
				}
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return masterVendorList;
	}

	public Integer getValuationClassID(String matserviceid) {
		Session session = null;
		MsMatServiceHeaderSpTbl bean = null;
		Integer valuationID = 0;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean = (MsMatServiceHeaderSpTbl) session.createQuery(
					"from MsMatServiceHeaderSpTbl e where e.materialServiceSpId='"
							+ matserviceid + "'").uniqueResult();
			if (bean != null && bean.getMasterValuationClassTbl() != null) {
				valuationID = bean.getMasterValuationClassTbl()
						.getValuationClassId();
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
		return valuationID;
	}

	public MasterMmfiIntegrationTbl getMasterMmfi(String locationID,
			Integer movementTypeID, Integer valuationID, String trancationID) {
		Session session = null;
		MasterMmfiIntegrationTbl bean = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean = (MasterMmfiIntegrationTbl) session
					.createQuery(
							"from MasterMmfiIntegrationTbl e where e.masterLocationTbl.locationId ="
									+ Integer.parseInt(locationID)
									+ " and  e.masterMovementTypeTbl.movementTypeId="
									+ movementTypeID
									+ " and e.masterTransactionTypesTbl.transactionTypeId="
									+ Integer.parseInt(trancationID)
									+ " and e.masterValuationClassTbl.valuationClassId="
									+ valuationID).uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return bean;
	}

	public MasterMmfiIntegrationTbl getMasterMmfiObject(String locationID,
			String movementTypeID, Integer valuationID) {
		Session session = null;
		MasterMmfiIntegrationTbl bean = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean = (MasterMmfiIntegrationTbl) session
					.createQuery(
							"from MasterMmfiIntegrationTbl e where e.masterLocationTbl.locationId ="
									+ Integer.parseInt(locationID)
									+ " and  e.masterMovementTypeTbl.movementTypeId="
									+ Integer.parseInt(movementTypeID + "")
									+ " and e.masterValuationClassTbl.valuationClassId="
									+ valuationID
									+ " and e.masterTransactionTypesTbl.transactionTypeId=1075")
					.uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			log.error(e);
		}finally {
			   if(session.isOpen()){
				   session.close();
			   }
			}
		return bean;
	}

	public MasterMmfiIntegrationTbl getMasterMmfiObjectForReceive(
			String locationID, String movementTypeID, Integer valuationID) {
		Session session = null;
		MasterMmfiIntegrationTbl bean = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			bean = (MasterMmfiIntegrationTbl) session
					.createQuery(
							"from MasterMmfiIntegrationTbl e where e.masterLocationTbl.locationId ="
									+ Integer.parseInt(locationID)
									+ " and  e.masterMovementTypeTbl.movementTypeId="
									+ Integer.parseInt(movementTypeID + "")
									+ " and e.masterValuationClassTbl.valuationClassId="
									+ valuationID
									+ " and e.masterTransactionTypesTbl.transactionTypeId=1065")
					.uniqueResult();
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

	/***
	 * -------------- Goods Issue method start -------------------------
	 */
	public ArrayList fetchGoodswrtReservation(String poId) {
		ArrayList list = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList) session.createQuery(
					" from ReservationItemTbl t where t.reservationHeaderTbl.reservationId= '"
							+ poId + "'").list();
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

	public int getTotalDeliveryFromGoodsIssue(String poId, int lineItemNo) {
		Session session = null;
		int qtyDelivery = 0;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String str = " select sum(t.qtyDeliverd) from GoodsIssueItemTbl t where t.goodsIssueHeaderTbl.documentId= '"
					+ poId
					+ "' and  t.goodsIssueHeaderTbl.transactionId='RESERVATION' and t.lineItemNo ="
					+ lineItemNo;
			Long qty = (Long) session.createQuery(str).uniqueResult();
			if (qty != null) {
				qtyDelivery = qty.intValue();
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
		return qtyDelivery;
	}

	public ArrayList getInventoryList(String materialServiceId, int storeid) {
		ArrayList list = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList) session
					.createQuery(
							"  from InventoryBatchTbl t  where t.msMatServiceHeaderSpTbl.materialServiceSpId = "
									+ materialServiceId
									+ " and t.quantity-t.issueQuantity > 0  and t.masterStoreTbl.storeId="
									+ storeid).setMaxResults(1).list();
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

	public ArrayList getInventoryList2(String materialServiceId,
			int locationId, int storeID) {
		ArrayList list = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList) session
					.createQuery(
							"  from InventoryBatchTbl t  where t.msMatServiceHeaderSpTbl.materialServiceSpId = '"
									+ materialServiceId
									+ "' and t.quantity-t.issueQuantity > 0  and t.masterStoreTbl.storeId="
									+ storeID
									+ " and t.masterLocationTbl.locationId="
									+ locationId).list();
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

	/*** ------ methods for Goods Issue ------------- */
	public InventoryBatchTbl getQuantityFromInventory(String matserviceid,
			String batchNo, String storeid, int qty) {
		Session session = null;
		InventoryBatchTbl bean = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			List list = session
					.createQuery(
							"from InventoryBatchTbl e where e.msMatServiceHeaderSpTbl.materialServiceSpId= "
									+ matserviceid
									+ " and e.batchNo='"
									+ batchNo
									+ "' and (e.quantity-e.issueQuantity)>="
									+ qty
									+ "  and e.masterStoreTbl.storeId="
									+ Integer.parseInt(storeid))
					.setMaxResults(1).list();
			Iterator it = list.iterator();
			while (it.hasNext()) {
				bean = (InventoryBatchTbl) it.next();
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

	public boolean getUpdateIssueQuantiy(int qtyreceived1, String materialId,
			String batchNo, String matDocId) {
		Session session = null;
		int i = 0;
		boolean flag = false;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String sql = " update InventoryBatchTbl t set t.issueQuantity=t.issueQuantity+"
					+ qtyreceived1
					+ " where t.msMatServiceHeaderSpTbl.materialServiceSpId ="
					+ materialId
					+ " and t.batchNo='"
					+ batchNo
					+ "' and t.materialDocumentId='" + matDocId + "'";
			Query qry = session.createQuery(sql);
			i = qry.executeUpdate();
			if (i > 0) {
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

	public ArrayList<ReservationItemTbl> getReservationList(String poid,
			int lineId) {
		Session session = null;
		ArrayList<ReservationItemTbl> list = new ArrayList<ReservationItemTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String qry = "from  ReservationItemTbl t where t.reservationHeaderTbl.reservationId='"
					+ poid + "' and t.lineItemId=" + lineId + "";
			list = (ArrayList<ReservationItemTbl>) session.createQuery(qry)
					.list();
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

	public int getUpdateMasterMaterialStoreFromGoodsIssue(int totQty,
			int unres, int qly, int con_unres, int con_qly, double totprice,
			String matserviceid, int locId, int storeId) {
		int i = 0;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry = session
					.createQuery(" update MasterMaterialStoreTbl  n set n.storeStockInUnrestricted ="
							+ unres
							+ " , n.storeStockInQuality="
							+ qly
							+ " , n.storeStockInConsignmentUnrestricted="
							+ con_unres
							+ " , n.storeStockInConsignmentQuality="
							+ con_qly
							+ " , n.totalStock="
							+ totQty
							+ " , n.totalPrice="
							+ totprice
							+ "  where n.msMatServiceHeaderSpTbl.materialServiceSpId='"
							+ matserviceid
							+ "' and n.masterLocationTbl.locationId="
							+ locId
							+ " and n.masterStoreTbl.storeId=" + storeId + "");
			i = qry.executeUpdate();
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

	public int getUpdateMasterMaterialGeneralFromissue(int unres, int qly,
			int con_unres, int con_qly, double totprice, int matserviceid) {
		int i = 0;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry = session
					.createQuery(" update MasterMaterialGeneralTbl  n set n.storeStockInUnrestricted ="
							+ unres
							+ " , n.storeStockInQuality="
							+ qly
							+ " , n.storeStockInConsignmentUnrestricted="
							+ con_unres
							+ " , n.storeStockInConsignmentQuality="
							+ con_qly
							+ " , n.totalStock="
							+ unres
							+ " , n.totalPrice="
							+ totprice
							+ "  where n.msMatServiceHeaderSpTbl.materialServiceSpId ='"
							+ matserviceid + "'");
			i = qry.executeUpdate();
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

	public ArrayList getValuationList() {
		ArrayList<MasterValuationClassTbl> list = new ArrayList<MasterValuationClassTbl>();
		ArrayList valuationClassList = new ArrayList();
		try {
			list = util.search("MasterValuationClassTbl"); // getTableListbyTable("stockTypeId","stockTypeDesc","MasterStockTypeTbl");
			Iterator it = list.iterator();
			while (it.hasNext()) {
				MasterValuationClassTbl mvc = (MasterValuationClassTbl) it
						.next();
				GoodsInventoryReceivedInputVO bean = new GoodsInventoryReceivedInputVO();
				bean.setStocktype(mvc.getValuationClassId() + "");
				bean.setStocktypeDesc(mvc.getValuationClassDesc());
				valuationClassList.add(bean);
			}
		} catch (Exception e) {
			log.error(e);
		}
		return valuationClassList;
	}

	/*** --------------- methods for Goods issue other saving ---------- */

	public int getUpdateInventory(Integer issueQuantity, String materialId,
			String batchNO, int locId, int storeId, String matDocId) {
		int i = 0;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Query qry = session
					.createQuery("update InventoryBatchTbl  n set n.issueQuantity =n.issueQuantity+"
							+ issueQuantity
							+ "  where n.msMatServiceHeaderSpTbl.materialServiceSpId ='"
							+ materialId
							+ "' and n.batchNo='"
							+ batchNO
							+ "' and n.masterLocationTbl.locationId="
							+ locId
							+ " and n.masterStoreTbl.storeId="
							+ storeId
							+ " and n.materialDocumentId='" + matDocId + "'");
			i = qry.executeUpdate();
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

	public ArrayList getReversionListForOther(String reversionId, int lineNo) {
		Session session = null;
		ArrayList list = new ArrayList();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList) session.createQuery(
					"from ReservationItemTbl e where e.reservationHeaderTbl.reservationId = '"
							+ reversionId + "' and e.lineItemId=" + lineNo)
					.list();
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

	public ArrayList getInverntoryList(String matDocId, String materialId,
			String batchNo, String storeId) {
		Session session = null;
		ArrayList<InventoryBatchTbl> list = new ArrayList<InventoryBatchTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<InventoryBatchTbl>) session
					.createQuery(
							"from  InventoryBatchTbl t where t.msMatServiceHeaderSpTbl.materialServiceSpId= '"
									+ materialId
									+ "' and t.batchNo='"
									+ batchNo
									+ "' and t.masterStoreTbl.storeId="
									+ storeId).list();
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

	public ArrayList getInverntoryListByMaterial(String materialId,
			String batchNo, String storeId, String materialDoc) {
		Session session = null;
		ArrayList<InventoryBatchTbl> list = new ArrayList<InventoryBatchTbl>();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<InventoryBatchTbl>) session
					.createQuery(
							"from  InventoryBatchTbl t where t.msMatServiceHeaderSpTbl.materialServiceSpId= '"
									+ materialId
									+ "' and t.batchNo='"
									+ batchNo
									+ "' and t.masterStoreTbl.storeId="
									+ storeId
									+ "and t.materialDocumentId='"
									+ materialDoc + "'").list();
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

	public int updaeInventoryBatch(Integer issueqty, String materialId,
			String batchNo, String storeId) {
		Session session = null;
		int i = 0;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "update InventoryBatchTbl n set n.issueQuantity="
					+ issueqty
					+ " where n.msMatServiceHeaderSpTbl.materialServiceSpId= '"
					+ materialId + "' and n.batchNo='" + batchNo
					+ "' and n.masterStoreTbl.storeId=" + storeId;
			Query queryobj = session.createQuery(hql);
			i = queryobj.executeUpdate();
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

	public int updaeInventoryBatchByMaterial(Integer issueqty,
			String materialId, String batchNo, String storeId,
			String materialDoc) {
		Session session = null;
		int i = 0;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "update InventoryBatchTbl n set n.issueQuantity="
					+ issueqty
					+ " where n.msMatServiceHeaderSpTbl.materialServiceSpId= '"
					+ materialId + "' and n.batchNo='" + batchNo
					+ "' and n.masterStoreTbl.storeId=" + storeId
					+ "and n.materialDocumentId='" + materialDoc + "'";
			Query queryobj = session.createQuery(hql);
			i = queryobj.executeUpdate();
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

	public ArrayList<InventoryBatchTbl> getInverntoryList(String materialId,
			String batchNo) {
		Session session = null;
		ArrayList<InventoryBatchTbl> list = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<InventoryBatchTbl>) session
					.createQuery(
							"from  InventoryBatchTbl t where t.msMatServiceHeaderSpTbl.materialServiceSpId= '"
									+ materialId
									+ "' and t.batchNo='"
									+ batchNo + "'").list();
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

	public ArrayList getGoodsReceiveList(String grnId) {
		Session session = null;
		ArrayList<GoodsReceiveItemTbl> list1 = null;
		GoodsInventoryReceivedInputVO bean1 = null;
		ArrayList<GoodsInventoryReceivedInputVO> list = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list1 = (ArrayList<GoodsReceiveItemTbl>) session
					.createQuery(
							"from GoodsReceiveItemTbl t where t.goodsReceiveHeaderTbl.materialDocumentId = '"
									+ grnId + "'").list();
			session.getTransaction().commit();
			Iterator<GoodsReceiveItemTbl> it = list1.iterator();
			if (list1 != null && list1.size() > 0) {
				list = new ArrayList<GoodsInventoryReceivedInputVO>();
				while (it.hasNext()) {
					GoodsReceiveItemTbl bean = (GoodsReceiveItemTbl) it.next();
					bean1 = new GoodsInventoryReceivedInputVO();
					if (bean.getGoodsReceiveHeaderTbl() != null
							&& bean.getGoodsReceiveHeaderTbl()
									.getMaterialDocumentId() != null) {
						bean1.setPoid(bean.getGoodsReceiveHeaderTbl()
								.getMaterialDocumentId());
					}
					if (bean.getLineItemNo() != null) {
						bean1.setLineId(bean.getLineItemNo());
					}
					if (bean.getMsMatServiceHeaderSpTbl() != null
							&& bean.getMsMatServiceHeaderSpTbl()
									.getMaterialServiceSpId() != null) {
						bean1.setMaterialId(bean.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId() + "");
					}
					if (bean.getMaterialServiceDesc() != null) {
						bean1.setMaterialDesc(bean.getMaterialServiceDesc());
					}
					if (bean.getPoQuantity() != null) {
						bean1.setQuantityOrdered(bean.getPoQuantity());
					}
					if (bean.getQtyReceived() != null) {
						bean1.setQtyReceived(bean.getQtyReceived());
					}
					if (bean.getQtyUEntrySkuDeliver() != null) {
						bean1.setQtyUoE(bean.getQtyUEntrySkuDeliver());
					}
					if (bean.getQtyDeliverd() != null) {
						bean1.setQtyDelivered(bean.getQtyDeliverd());
					}
					if (bean.getMasterStockTypeTbl() != null
							&& bean.getMasterStockTypeTbl().getStockTypeId() != null) {
						bean1.setStocktype(bean.getMasterStockTypeTbl()
								.getStockTypeId() + "");
					}
					if (bean.getBatchNo() != null) {
						bean1.setBatchNo(bean.getBatchNo());
					}
					if (bean.getMasterProfitCenterTbl() != null
							&& bean.getMasterProfitCenterTbl()
									.getProfitCenterShortDesc() != null) {
						bean1.setProfitCenterDesc(bean
								.getMasterProfitCenterTbl()
								.getProfitCenterShortDesc());
					}
					if (bean.getMasterUomTbl() != null
							&& bean.getMasterUomTbl().getUomDesc() != null) {
						bean1.setUomdesc(bean.getMasterUomTbl().getUomDesc());
					}
					if (bean.getMasterMaterialGroupSpTbl() != null
							&& bean.getMasterMaterialGroupSpTbl()
									.getMaterialGroupSpDesc() != null) {
						bean1.setMaterialGroupDesc(bean
								.getMasterMaterialGroupSpTbl()
								.getMaterialGroupSpDesc());
					}
					if (bean.getMasterLocationTbl() != null
							&& bean.getMasterLocationTbl().getLocationDesc() != null) {
						bean1.setLocation(bean.getMasterLocationTbl()
								.getLocationDesc());
					}
					if (bean.getMasterStockTypeTbl() != null
							&& bean.getMasterStockTypeTbl().getStockTypeDesc() != null) {
						bean1.setStocktypeDesc(bean.getMasterStockTypeTbl()
								.getStockTypeDesc());
					}
					if (bean.getMasterStoreTbl() != null
							&& bean.getMasterStoreTbl().getStoreDesc() != null) {
						bean1.setStore(bean.getMasterStoreTbl().getStoreDesc());
					}
					if (bean.getMasterVendorTbl() != null
							&& bean.getMasterVendorTbl().getVendorDesc() != null) {
						bean1.setVendor(bean.getMasterVendorTbl()
								.getVendorDesc());
					}
					if (bean.getMasterLocationTbl() != null
							&& bean.getMasterLocationTbl().getLocationId() != null) {
						bean1.setLocationid(bean.getMasterLocationTbl()
								.getLocationId() + "");
					}
					if (bean.getMasterStoreTbl() != null
							&& bean.getMasterStoreTbl().getStoreId() != null) {
						bean1.setStoreid(bean.getMasterStoreTbl().getStoreId()
								+ "");
					}
					if (bean.getGoodsReceiveHeaderTbl() != null
							&& bean.getGoodsReceiveHeaderTbl()
									.getMasterMovementTypeTbl() != null) {
						bean1.setMovementTypeDesc(bean
								.getGoodsReceiveHeaderTbl()
								.getMasterMovementTypeTbl()
								.getMovementTypeDesc());
					}
					if (bean.getPack() != null) {
						bean1.setPack(bean.getPack());
					}
					list.add(bean1);
				}
			}
			list1.clear();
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

	public ArrayList getGoodsReceiveList1(String poId) {
		Session session = null;
		ArrayList<GoodsReceiveItemTbl> list1 = new ArrayList<GoodsReceiveItemTbl>();
		ArrayList list = new ArrayList();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list1 = (ArrayList<GoodsReceiveItemTbl>) session
					.createQuery(
							"from GoodsReceiveItemTbl t where t.goodsReceiveHeaderTbl.materialDocumentId = '"
									+ poId + "' and t.status!='cancelled' ")
					.list();
			Iterator it = list1.iterator();
			while (it.hasNext()) {
				GoodsReceiveItemTbl bean = (GoodsReceiveItemTbl) it.next();
				GoodsInventoryReceivedInputVO bean1 = new GoodsInventoryReceivedInputVO();
				if (bean.getGoodsReceiveHeaderTbl() != null
						&& bean.getGoodsReceiveHeaderTbl()
								.getMaterialDocumentId() != null) {
					bean1.setPoid(bean.getGoodsReceiveHeaderTbl()
							.getMaterialDocumentId());
				}
				if (bean.getLineItemNo() != null) {
					bean1.setLineId(bean.getLineItemNo());
				}
				if (bean.getMsMatServiceHeaderSpTbl() != null
						&& bean.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId() != null) {
					bean1.setMaterialId(bean.getMsMatServiceHeaderSpTbl()
							.getMaterialServiceSpId() + "");
				}
				if (bean.getMaterialServiceDesc() != null) {
					bean1.setMaterialDesc(bean.getMaterialServiceDesc());
				}
				if (bean.getPoQuantity() != null) {
					bean1.setQuantityOrdered(bean.getPoQuantity());
				}// newly added
				if (bean.getFreeQuantity() != null) {
					bean1.setFreeQuantity(bean.getFreeQuantity());
				}
				if (bean.getExpiryDate() != null) {
					bean1.setExpDate(sdf.format(bean.getExpiryDate()));
					;
				}// end
				if (bean.getQtyReceived() != null) {
					bean1.setQtyReceived(bean.getQtyReceived());
				}
				if (bean.getQtyUEntrySkuDeliver() != null) {
					bean1.setQtyUoE(bean.getQtyUEntrySkuDeliver());
				}
				if (bean.getQtyDeliverd() != null) {
					bean1.setQtyDelivered(bean.getQtyDeliverd());
				}
				if (bean.getMasterStockTypeTbl() != null
						&& bean.getMasterStockTypeTbl().getStockTypeId() != null) {
					bean1.setStocktype(bean.getMasterStockTypeTbl()
							.getStockTypeId() + "");
				}
				if (bean.getBatchNo() != null) {
					bean1.setBatchNo(bean.getBatchNo());
				}
				if (bean.getMasterProfitCenterTbl() != null
						&& bean.getMasterProfitCenterTbl()
								.getProfitCenterShortDesc() != null) {
					bean1.setProfitCenterDesc(bean.getMasterProfitCenterTbl()
							.getProfitCenterShortDesc());
				}
				if (bean.getMasterUomTbl() != null
						&& bean.getMasterUomTbl().getUomDesc() != null) {
					bean1.setUomdesc(bean.getMasterUomTbl().getUomDesc());
				}
				if (bean.getMasterMaterialGroupSpTbl() != null
						&& bean.getMasterMaterialGroupSpTbl()
								.getMaterialGroupSpDesc() != null) {
					bean1.setMaterialGroupDesc(bean
							.getMasterMaterialGroupSpTbl()
							.getMaterialGroupSpDesc());
				}
				if (bean.getMasterLocationTbl() != null
						&& bean.getMasterLocationTbl().getLocationDesc() != null) {
					bean1.setLocation(bean.getMasterLocationTbl()
							.getLocationDesc());
				}
				if (bean.getMasterStockTypeTbl() != null
						&& bean.getMasterStockTypeTbl().getStockTypeDesc() != null) {
					bean1.setStocktypeDesc(bean.getMasterStockTypeTbl()
							.getStockTypeDesc());
				}
				if (bean.getMasterStoreTbl() != null
						&& bean.getMasterStoreTbl().getStoreDesc() != null) {
					bean1.setStore(bean.getMasterStoreTbl().getStoreDesc());
				}
				if (bean.getMasterVendorTbl() != null
						&& bean.getMasterVendorTbl().getVendorDesc() != null) {
					bean1.setVendor(bean.getMasterVendorTbl().getVendorDesc());
				}
				if (bean.getMasterLocationTbl() != null
						&& bean.getMasterLocationTbl().getLocationId() != null) {
					bean1.setLocationid(bean.getMasterLocationTbl()
							.getLocationId() + "");
				}
				if (bean.getMasterStoreTbl() != null
						&& bean.getMasterStoreTbl().getStoreId() != null) {
					bean1.setStoreid(bean.getMasterStoreTbl().getStoreId() + ""); // setLocationid(bean.getMasterStoreTbl().get)
				}
				if (bean.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl() != null) {
					bean1.setMovementTypeDesc(bean.getGoodsReceiveHeaderTbl()
							.getMasterMovementTypeTbl().getMovementTypeDesc());
				}
				if (bean.getQtyDeliverd() != null) {
					Integer qty = (Integer) session
							.createQuery(
									"select i.issueQuantity from InventoryBatchTbl i where i.materialDocumentId='"
											+ bean1.getPoid()
											+ "'and i.batchNo='"
											+ bean1.getBatchNo()
											+ "' and i.msMatServiceHeaderSpTbl.materialServiceSpId='"
											+ bean1.getMaterialId()
											+ "' and i.masterStoreTbl.storeId="
											+ bean1.getStoreid())
							.uniqueResult();
					if (qty != null && qty != 0) {
						bean1.setQtyDelivered(Double.parseDouble(qty.toString()));
					} else {
						bean1.setQtyDelivered(bean.getQtyDeliverd());
					}
				}
				if (bean != null && bean.getMasterVendorTbl() != null) {
					bean1.setVendorid(bean.getMasterVendorTbl().getVendorId());
				} else {
					bean1.setVendorid("");
				}
				if (bean != null && bean.getGoodsReceiveHeaderTbl() != null) {
					bean1.setChallanNo(bean.getGoodsReceiveHeaderTbl().getChallanNo());
				} else {
					bean1.setChallanNo("");
				}

				;
				;
				;
				// Integer
				Long availStock = (Long) session
						.createQuery(
								"select sum(i.quantity) from InventoryBatchTbl i where i.batchNo='"
										+ bean1.getBatchNo()
										+ "' and i.msMatServiceHeaderSpTbl.materialServiceSpId='"
										+ bean1.getMaterialId()
										+ "' and i.expDate='"
										+ df.format(bean.getExpiryDate())
										+ "' and i.masterStoreTbl.storeId="
										+ bean1.getStoreid()).uniqueResult();
				;
				if (availStock != null && !availStock.equals("")) {
					// Integer
					bean1.setCurrentAvailStock(availStock);
				} else {
					bean1.setCurrentAvailStock(0l);
				}
				if (bean.getPack() != null) {
					bean1.setPack(bean.getPack());
				}
				if (bean.getReturnQty() != null) {
					bean1.setAlreadyReturnQty(bean.getReturnQty());
				} else {
					bean1.setAlreadyReturnQty(0.00);
				}
				list.add(bean1);
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}

	public ArrayList getGoodIssue(String poId) {
		Session session = null;
		ArrayList<GoodsIssueItemTbl> list1 = new ArrayList<GoodsIssueItemTbl>();
		ArrayList list = new ArrayList();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list1 = (ArrayList<GoodsIssueItemTbl>) session.createQuery(
					"from GoodsIssueItemTbl t where t.goodsIssueHeaderTbl.materialDocumentId = '"
							+ poId + "'").list();
			session.getTransaction().commit();
			Iterator it = list1.iterator();
			while (it.hasNext()) {
				GoodsIssueItemTbl bean = (GoodsIssueItemTbl) it.next();
				GoodsInventoryReceivedInputVO bean1 = new GoodsInventoryReceivedInputVO();
				if (bean.getGoodsIssueHeaderTbl() != null
						&& bean.getGoodsIssueHeaderTbl()
								.getMaterialDocumentId() != null) {
					bean1.setPoid(bean.getGoodsIssueHeaderTbl()
							.getMaterialDocumentId());
				}
				if (bean.getLineItemNo() != null) {
					bean1.setLineId(bean.getLineItemNo());
				}
				if (bean.getMsMatServiceHeaderSpTbl() != null
						&& bean.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId() != null) {
					bean1.setMaterialId(bean.getMsMatServiceHeaderSpTbl()
							.getMaterialServiceSpId() + "");
				}
				if (bean.getMsMatServiceHeaderSpTbl() != null) {
					bean1.setMaterialDesc(bean.getMsMatServiceHeaderSpTbl()
							.getMaterialDesc());
				}
				if (bean.getQuantity() != null) {
					bean1.setQuantityOrdered(bean.getQuantity());
				}
				if (bean.getQtyReceived() != null) {
					bean1.setQtyReceived(Double.parseDouble(bean
							.getQtyReceived().toString()));
				}
				if (bean.getQtyUEntrySkuDeliver() != null) {
					bean1.setQtyUoE(Double.parseDouble(bean
							.getQtyUEntrySkuDeliver().toString()));
				}
				if (bean.getQtyDeliverd() != null) {
					bean1.setQtyDelivered(Double.parseDouble(bean
							.getQtyDeliverd().toString()));
				}
				if (bean.getMasterStockTypeTbl() != null
						&& bean.getMasterStockTypeTbl().getStockTypeId() != null) {
					bean1.setStocktype(bean.getMasterStockTypeTbl()
							.getStockTypeId() + "");
				}
				if (bean.getBatchNo() != null) {
					bean1.setBatchNo(bean.getBatchNo());
				}
				if (bean.getMasterUomTbl() != null
						&& bean.getMasterUomTbl().getUomDesc() != null) {
					bean1.setUomdesc(bean.getMasterUomTbl().getUomDesc());
				}
				if (bean.getMasterProfitCenterTbl() != null
						&& bean.getMasterProfitCenterTbl()
								.getProfitCenterShortDesc() != null) {
					bean1.setProfitCenterDesc(bean.getMasterProfitCenterTbl()
							.getProfitCenterShortDesc());
				}
				if (bean.getMasterLocationTbl() != null
						&& bean.getMasterLocationTbl().getLocationDesc() != null) {
					bean1.setLocation(bean.getMasterLocationTbl()
							.getLocationDesc());
				}
				if (bean.getMasterLocationTbl() != null
						&& bean.getMasterLocationTbl().getLocationDesc() != null) {
					bean1.setLocationid(bean.getMasterLocationTbl()
							.getLocationId().toString());
				}
				if (bean.getMasterStockTypeTbl() != null
						&& bean.getMasterStockTypeTbl().getStockTypeDesc() != null) {
					bean1.setStocktypeDesc(bean.getMasterStockTypeTbl()
							.getStockTypeDesc());
				}
				if (bean.getMasterStoreTbl() != null
						&& bean.getMasterStoreTbl().getStoreDesc() != null) {
					bean1.setStore(bean.getMasterStoreTbl().getStoreDesc());
				}
				if (bean.getMasterStoreTbl() != null) {
					bean1.setStoreid(bean.getMasterStoreTbl().getStoreId()
							.toString());
				}
				if (bean.getMasterCostCenterTbl() != null
						&& bean.getMasterCostCenterTbl()
								.getCostCenterShortDesc() != null) {
					bean1.setCostcenterdesc(bean.getMasterCostCenterTbl()
							.getCostCenterShortDesc());
				}
				if (bean.getMasterGlAccountTbl() != null
						&& bean.getMasterGlAccountTbl().getGlAccountShortDesc() != null) {
					bean1.setGlaccoungdesc(bean.getMasterGlAccountTbl()
							.getGlAccountShortDesc());
				}
				if (bean.getGoodsIssueHeaderTbl().getMasterMovementTypeTbl() != null) {
					bean1.setMovementTypeDesc(bean.getGoodsIssueHeaderTbl()
							.getMasterMovementTypeTbl().getMovementTypeDesc());
				}
				list.add(bean1);
			}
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

	public ArrayList getGoodTransfer(String poId) {
		Session session = null;
		ArrayList<TransferPostingItemTbl> list1 = new ArrayList<TransferPostingItemTbl>();
		ArrayList list = new ArrayList();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list1 = (ArrayList<TransferPostingItemTbl>) session
					.createQuery(
							"from TransferPostingItemTbl t where t.transferPostingHeaderTbl.materialDocumentId = '"
									+ poId + "'").list();
			session.getTransaction().commit();
			Iterator it = list1.iterator();
			while (it.hasNext()) {
				TransferPostingItemTbl bean = (TransferPostingItemTbl) it
						.next();
				GoodsInventoryReceivedInputVO bean1 = new GoodsInventoryReceivedInputVO();
				if (bean.getTransferPostingHeaderTbl() != null
						&& bean.getTransferPostingHeaderTbl()
								.getMaterialDocumentId() != null) {
					bean1.setPoid(bean.getTransferPostingHeaderTbl()
							.getMaterialDocumentId());
				}
				if (bean.getLineItemNo() != null) {
					bean1.setLineId(bean.getLineItemNo());
				}
				if (bean.getMsMatServiceHeaderSpTbl() != null
						&& bean.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId() != null) {
					bean1.setMaterialId(bean.getMsMatServiceHeaderSpTbl()
							.getMaterialServiceSpId() + "");
				}
				if (bean.getMaterialServiceDesc() != null) {
					bean1.setMaterialDesc(bean.getMaterialServiceDesc());
				}
				if (bean.getQuantity() != null) {
					bean1.setQtyDelivered(Double.parseDouble(bean.getQuantity()
							.toString()));
				}
				if (bean.getMasterUomTbl() != null
						&& bean.getMasterUomTbl().getUomDesc() != null) {
					bean1.setUomdesc(bean.getMasterUomTbl().getUomDesc());
				}
				if (bean.getMasterLocationTblByFromLocationId() != null
						&& bean.getMasterLocationTblByFromLocationId()
								.getLocationDesc() != null) {
					bean1.setLocation(bean
							.getMasterLocationTblByFromLocationId()
							.getLocationDesc());
				}
				if (bean.getMasterStoreTblByFromStoreId() != null
						&& bean.getMasterStoreTblByFromStoreId().getStoreDesc() != null) {
					bean1.setStore(bean.getMasterStoreTblByFromStoreId()
							.getStoreDesc());
				}
				if (bean.getMasterStoreTblByToStoreId() != null
						&& bean.getMasterStoreTblByToStoreId().getStoreDesc() != null) {
					bean1.setRec_store(bean.getMasterStoreTblByToStoreId()
							.getStoreDesc());
				}
				if (bean.getMasterLocationTblByToLocationId() != null
						&& bean.getMasterLocationTblByToLocationId()
								.getLocationDesc() != null) {
					bean1.setRec_location(bean
							.getMasterLocationTblByToLocationId()
							.getLocationDesc());
				}
				if (bean.getBatchNo() != null) {
					bean1.setBatchNo(bean.getBatchNo());
				}
				if (bean.getMasterStoreTblByFromStoreId() != null
						&& bean.getMasterStoreTblByFromStoreId().getStoreDesc() != null) {
					bean1.setStoreid(bean.getMasterStoreTblByFromStoreId()
							.getStoreId() + "");
				}
				if (bean.getMasterStockTypeTbl() != null
						&& bean.getMasterStockTypeTbl().getStockTypeId() != null) {
					bean1.setStoreid(bean.getMasterStockTypeTbl()
							.getStockTypeId() + "");
				}
				list.add(bean1);
			}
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

	public int updaeInventoryBatch(Integer bat_qty, String materialId,
			String batchNo) {
		Session session = null;
		int i = 0;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "update InventoryBatchTbl n set n.quantity=" + bat_qty
					+ " where n.msMatServiceHeaderSpTbl.materialServiceSpId= '"
					+ materialId + "' and n.batchNo='" + batchNo + "'";
			Query queryobj = session.createQuery(hql);
			i = queryobj.executeUpdate();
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

	public int upDateGoodsReceive(int rec_qty, String materialId,
			Integer lineNo, String batchNo) {
		Session session = null;
		int i = 0;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "update GoodsReceiveItemTbl n set n.qtyUEntrySkuDeliver="
					+ rec_qty
					+ " , n.qtyDeliverd="
					+ rec_qty
					+ "  where n.msMatServiceHeaderSpTbl.materialServiceSpId= '"
					+ materialId
					+ "' and n.batchNo='"
					+ batchNo
					+ "' and n.lineItemNo=" + lineNo;
			Query queryobj = session.createQuery(hql);
			i = queryobj.executeUpdate();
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

	public ArrayList getGoodsHeader(String materialDocumentID,
			String materialService) {
		ArrayList list = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList) session
					.createQuery(
							" from GoodsReceiveItemTbl  t  where t.goodsReceiveHeaderTbl.materialDocumentId = '"
									+ materialDocumentID
									+ "' and t.msMatServiceHeaderSpTbl.materialServiceSpId ='"
									+ materialService + "'").list();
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

	public ArrayList<MasterMaterialStoreTbl> getMaterialStore1(
			String materialId, String locationID, String storeId) {
		ArrayList list = new ArrayList<MasterMaterialStoreTbl>();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "from MasterMaterialStoreTbl where masterLocationTbl.locationId="
					+ locationID
					+ " and msMatServiceHeaderSpTbl.materialServiceSpId='"
					+ materialId
					+ "' and masterStoreTbl.storeId="
					+ storeId
					+ "";
			list = (ArrayList<MasterMaterialStoreTbl>) session.createQuery(hql)
					.list();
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

	public void updatePurchaseOrderFlag(long lineId, String poId) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery(
					"update PurchaseOrderItemTbl p set p.isGrReceived=true where p.lineItemNo="
							+ lineId + " and p.purchaseOrderTbl.poId='" + poId
							+ "'").executeUpdate();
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

	public InventoryBatchTbl getInventoryBatchDetails(String matSerId,
			String batchNo, String materialDocumentID) {
		InventoryBatchTbl inv = null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			inv = (InventoryBatchTbl) session
					.createQuery(
							"from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"
									+ matSerId
									+ "' and i.batchNo='"
									+ batchNo
									+ "' and i.materialDocumentId = '"
									+ materialDocumentID + "'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return inv;
	}

	public void updateInventoryBatch(long qty, String matSerId, String batchNo,
			String storeId, String documentID) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery(
					"update InventoryBatchTbl p set p.quantity="
							+ qty
							+ " where p.msMatServiceHeaderSpTbl.materialServiceSpId='"
							+ matSerId + "' and p.batchNo='" + batchNo
							+ "' and p.masterStoreTbl.storeId=" + storeId
							+ " and p.materialDocumentId='" + documentID + "'")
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

	public void updateGoodsReceiveItem(long qty, String matDocId, long lineId,
			String batchNo) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery(
					"update GoodsReceiveItemTbl p set p.qtyUEntrySkuDeliver="
							+ qty
							+ ", p.qtyReceived="
							+ qty
							+ " where p.goodsReceiveHeaderTbl.materialDocumentId='"
							+ matDocId + "' and p.lineItemNo=" + lineId
							+ " and  p.batchNo='" + batchNo + "'")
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

	public String getPoIdFromMaterialDocId(String matSerId) {
		String str = null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			str = (String) session.createQuery(
					"select i.documentId from GoodsReceiveHeaderTbl i where i.materialDocumentId='"
							+ matSerId + "'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return str;
	}

	public PurchaseOrderItemTbl getPurchaseOrderItemObject(String poid,
			long lineItemNo) {
		PurchaseOrderItemTbl item = null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "from PurchaseOrderItemTbl where purchaseOrderTbl.poId='"
					+ poid + "' and lineItemNo=" + lineItemNo;
			item = (PurchaseOrderItemTbl) session.createQuery(hql)
					.uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return item;
	}

	public void updateGoodsReceiveItemStatus(String matDocId, long lineId) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery(
					"update GoodsReceiveItemTbl p set p.status='cancelled' where p.goodsReceiveHeaderTbl.materialDocumentId='"
							+ matDocId + "' and p.lineItemNo=" + lineId + "")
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

	public void updateInventoryBatchForTransferPosting(long qty,
			String matSerId, String batchNo, String storeId) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery(
					"update InventoryBatchTbl p set p.quantity="
							+ qty
							+ " where p.msMatServiceHeaderSpTbl.materialServiceSpId='"
							+ matSerId + "' and p.batchNo='" + batchNo
							+ "' and p.masterStoreTbl.storeId=" + storeId + "")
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

	public void updateTransferPostingItemStatus(String matDocId, long lineId) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery(
					"update TransferPostingItemTbl p set p.status='cancelled' where p.transferPostingHeaderTbl.materialDocumentId='"
							+ matDocId + "' and p.lineItemNo=" + lineId + "")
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

	public void updateGoodsIssueItemStatus(String matDocId, long lineId) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery(
					"update GoodsIssueItemTbl p set p.status='cancelled' where p.goodsReceiveHeaderTbl.materialDocumentId="
							+ matDocId + " and p.lineItemNo=" + lineId + "")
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

	public int updateMaterialMaster(Integer totqty, String materialId,
			String locationId, String storeId) {
		Session session = null;
		int i = 0;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "update MasterMaterialStoreTbl n set n.totalStock="
					+ totqty
					+ " where n.msMatServiceHeaderSpTbl.materialServiceSpId= '"
					+ materialId + "' and n.masterLocationTbl.locationId="
					+ locationId + " and n.masterStoreTbl.storeId=" + storeId;
			Query queryobj = session.createQuery(hql);
			i = queryobj.executeUpdate();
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

	public MasterMaterialStoreTbl getMasterMaterialStore(String matSerId,
			Integer locationID, Integer storeId) {
		MasterMaterialStoreTbl mms = null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			mms = (MasterMaterialStoreTbl) session
					.createQuery(
							"from MasterMaterialStoreTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"
									+ matSerId
									+ "' and i.masterLocationTbl.locationId="
									+ locationID
									+ " and i.masterStoreTbl.storeId = "
									+ storeId + "").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return mms;
	}

	public MasterMaterialGeneralTbl getMasterMaterialGeneral(String matSerId) {
		MasterMaterialGeneralTbl inv = null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			inv = (MasterMaterialGeneralTbl) session
					.createQuery(
							"from MasterMaterialGeneralTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"
									+ matSerId + "'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return inv;
	}

	public ArrayList<MsMatServiceHeaderSpTbl> getMasterMaterialServiceHeader(
			String matSerId) {
		ArrayList<MsMatServiceHeaderSpTbl> list = null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList<MsMatServiceHeaderSpTbl>) session.createQuery(
					"from MsMatServiceHeaderSpTbl i where i.materialServiceSpId='"
							+ matSerId + "'").list();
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

	public MsMatServiceHeaderSpTbl getMasterMaterialServiceHeaderTbl(
			String matSerId) {
		MsMatServiceHeaderSpTbl inv = null;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			inv = (MsMatServiceHeaderSpTbl) session.createQuery(
					"from MsMatServiceHeaderSpTbl i where i.materialServiceSpId='"
							+ matSerId + "'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return inv;
	}

	public ArrayList getGoodTransfer1(String poId) {
		Session session = null;
		ArrayList<TransferPostingItemTbl> list1 = new ArrayList<TransferPostingItemTbl>();
		ArrayList list = new ArrayList();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list1 = (ArrayList<TransferPostingItemTbl>) session
					.createQuery(
							"from TransferPostingItemTbl t where t.transferPostingHeaderTbl.materialDocumentId = '"
									+ poId + "' and t.status!='cancelled' ")
					.list();
			session.getTransaction().commit();
			Iterator it = list1.iterator();
			while (it.hasNext()) {
				TransferPostingItemTbl bean = (TransferPostingItemTbl) it
						.next();
				GoodsInventoryReceivedInputVO bean1 = new GoodsInventoryReceivedInputVO();
				if (bean.getTransferPostingHeaderTbl() != null
						&& bean.getTransferPostingHeaderTbl()
								.getMaterialDocumentId() != null) {
					bean1.setPoid(bean.getTransferPostingHeaderTbl()
							.getMaterialDocumentId());
				}
				if (bean.getLineItemNo() != null) {
					bean1.setLineId(bean.getLineItemNo());
				}
				if (bean.getMsMatServiceHeaderSpTbl() != null
						&& bean.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId() != null) {
					bean1.setMaterialId(bean.getMsMatServiceHeaderSpTbl()
							.getMaterialServiceSpId() + "");
				}
				if (bean.getMaterialServiceDesc() != null) {
					bean1.setMaterialDesc(bean.getMaterialServiceDesc());
				}
				if (bean.getQuantity() != null) {
					bean1.setQtyDelivered(Double.parseDouble(bean.getQuantity()
							.toString()));
				}
				if (bean.getMasterUomTbl() != null
						&& bean.getMasterUomTbl().getUomDesc() != null) {
					bean1.setUomdesc(bean.getMasterUomTbl().getUomDesc());
				}
				if (bean.getMasterLocationTblByFromLocationId() != null
						&& bean.getMasterLocationTblByFromLocationId()
								.getLocationDesc() != null) {
					bean1.setLocation(bean
							.getMasterLocationTblByFromLocationId()
							.getLocationDesc());
				}
				if (bean.getMasterStoreTblByFromStoreId() != null
						&& bean.getMasterStoreTblByFromStoreId().getStoreDesc() != null) {
					bean1.setStore(bean.getMasterStoreTblByFromStoreId()
							.getStoreDesc());
				}
				if (bean.getMasterStoreTblByToStoreId() != null
						&& bean.getMasterStoreTblByToStoreId().getStoreDesc() != null) {
					bean1.setRec_store(bean.getMasterStoreTblByToStoreId()
							.getStoreDesc());
				}
				if (bean.getMasterLocationTblByToLocationId() != null
						&& bean.getMasterLocationTblByToLocationId()
								.getLocationDesc() != null) {
					bean1.setRec_location(bean
							.getMasterLocationTblByToLocationId()
							.getLocationDesc());
				}
				if (bean.getBatchNo() != null) {
					bean1.setBatchNo(bean.getBatchNo());
				}
				if (bean.getMasterStoreTblByFromStoreId() != null
						&& bean.getMasterStoreTblByFromStoreId().getStoreDesc() != null) {
					bean1.setStoreid(bean.getMasterStoreTblByFromStoreId()
							.getStoreId() + "");
				}
				if (bean.getMasterStockTypeTbl() != null
						&& bean.getMasterStockTypeTbl().getStockTypeId() != null) {
					bean1.setStoreid(bean.getMasterStockTypeTbl()
							.getStockTypeId() + "");
				}
				if (bean.getRefDocumentId() != null) {
					bean1.setRefDocumentId(bean.getRefDocumentId());
				}
				list.add(bean1);
			}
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

	public boolean getSumInventoryList(String materialDocumentId) {
		boolean inventory = false;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Long sum = (Long) session
					.createQuery(
							"select sum(t.issueQuantity) from InventoryBatchTbl t  where t.materialDocumentId = '"
									+ materialDocumentId + "' ").uniqueResult();
			session.getTransaction().commit();
			if (sum != null && sum.intValue() == 0) {
				inventory = true;
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return inventory;
	}

	public void updateInventoryBatchForTransferPostingQty(long qty,
			String materialDocumentID, String batchNo, String storeId) {
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			session.createQuery(
					"update InventoryBatchTbl p set p.quantity=" + qty
							+ " where p.materialDocumentId='"
							+ materialDocumentID + "' and p.batchNo='"
							+ batchNo + "' and p.masterStoreTbl.storeId="
							+ storeId + "").executeUpdate();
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

	public int getUpdateGoodsItem(String materialId, String materialDoucmentId,
			Double qtyReceivefromGoos) {
		int i = 0;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			// Query qry =
			// session.createQuery("update GoodsReceiveItemTbl  n set n.qtyReceived ="+qtyReceivefromGoos+"  where n.msMatServiceHeaderSpTbl.materialServiceSpId ='"+materialId+"' and n.goodsReceiveHeaderTbl.materialDocumentId='"+materialDoucmentId+"'");
			Query qry = session
					.createQuery("update GoodsReceiveItemTbl  n set n.returnFlag =1,returnQty="
							+ qtyReceivefromGoos
							+ "  where n.msMatServiceHeaderSpTbl.materialServiceSpId ='"
							+ materialId
							+ "' and n.goodsReceiveHeaderTbl.materialDocumentId='"
							+ materialDoucmentId + "'");
			i = qry.executeUpdate();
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

	public Double getGoodsItemList(String materialServiceID,
			String materialDocumentId) {
		Session session = null;
		Double quentityReceice = 0.00;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			quentityReceice = (Double) session
					.createQuery(
							"select t.qtyReceived from  GoodsReceiveItemTbl t  where t.goodsReceiveHeaderTbl.materialDocumentId = '"
									+ materialDocumentId
									+ "' and t.msMatServiceHeaderSpTbl.materialServiceSpId='"
									+ materialServiceID + "'").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return quentityReceice;
	}

	public long getInventoryBatchRemainingQuantity(String matId,
			String batchNo, String locId, String storeId) {
		long qty = 0;
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			Long remQty = (Long) session
					.createQuery(
							"select i.quantity-i.issueQuantity from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId="
									+ matId
									+ " and i.batchNo='"
									+ batchNo
									+ "' and i.masterLocationTbl.locationId="
									+ locId
									+ " and i.masterStoreTbl.storeId="
									+ storeId + "").uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return qty;
	}

	public ArrayList getInventoryStockList(String matId, String batchNo,
			String locId, String storeId) {
		ArrayList list = new ArrayList();
		Session session = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			list = (ArrayList) session.createQuery(
					"from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId="
							+ matId + " and i.batchNo='" + batchNo
							+ "' and i.masterLocationTbl.locationId=" + locId
							+ " and i.masterStoreTbl.storeId=" + storeId + "")
					.list();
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

	// Added by rajababu check inventory batch
	public InventoryBatchTbl isRecordInventoryBatch(String matId,
			String batchNo, String locId, String storeId, String expDate) {
		Session session = null;
		InventoryBatchTbl inventoryBatch = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			StringBuffer query = new StringBuffer(
					"from InventoryBatchTbl i where i.msMatServiceHeaderSpTbl.materialServiceSpId='"
							+ matId
							+ "' and i.batchNo='"
							+ batchNo
							+ "' and i.masterLocationTbl.locationId="
							+ locId
							+ " ");
			if (storeId != null && !storeId.equals("")) {
				query.append(" and i.masterStoreTbl.storeId=" + storeId + " ");
			}
			query.append(" and i.expDate='" + expDate
					+ "' order by i.generatedTime desc ");
			inventoryBatch = (InventoryBatchTbl) session
					.createQuery(query.toString()).setMaxResults(1)
					.uniqueResult();
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return inventoryBatch;
	}

	public MsMatServiceHeaderSpTbl updateStandardPrice(String matId) {
		Session session = null;
		MsMatServiceHeaderSpTbl msmatSerice = new MsMatServiceHeaderSpTbl();
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			msmatSerice = (MsMatServiceHeaderSpTbl) session
					.createQuery(
							"from MsMatServiceHeaderSpTbl i where i.materialServiceSpId='"
									+ matId + "'").setMaxResults(1)
					.uniqueResult();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return msmatSerice;
	}

	public String getCurrentRunningAndUpdateNumberGrnOthers(int transactionId,
			int year, int serviceEntity, String currentNumber) {
		String nextNumber = null;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			SimpleDateFormat date = new SimpleDateFormat("yy");
			java.util.Date resultdate = new java.util.Date(
					System.currentTimeMillis());
			String curYear = date.format(resultdate);
			session.beginTransaction();
			Object[] nrange = (Object[]) session
					.createQuery(
							"select n.currentNo,n.prefix,n.fromNo,n.toNo from NumberRangesTbl n where n.masterServiceEntityTbl.serviceEntityId="
									+ serviceEntity
									+ " and year="
									+ year
									+ " and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="
									+ transactionId + ")").uniqueResult();
			if (nrange != null) {
				if (String.valueOf(nrange[0]).equals("1000000")) {
					nextNumber = nrange[1].toString() + curYear
							+ Long.parseLong(nrange[2].toString());
				} else if (Long.parseLong(nrange[0].toString()) < Long
						.parseLong(nrange[3].toString())) {
					nextNumber = nrange[1].toString()
							+ curYear
							+ String.valueOf(
									Long.parseLong(nrange[0].toString()) + 1)
									.substring(1);
				}
			}
			currentNumber = nextNumber;
			String currentRunNo = currentNumber.substring(6);
			currentRunNo = 1 + currentRunNo;
			if (nextNumber != null && !nextNumber.equals("")) {
				Query qry = session
						.createQuery("update NumberRangesTbl n set n.currentNo='"
								+ currentRunNo
								+ "' where n.masterServiceEntityTbl.serviceEntityId="
								+ serviceEntity
								+ " and year="
								+ year
								+ " and n.masterDocumentTypeTbl.documentTypeId=(select d.masterDocumentTypeTbl.documentTypeId from DocumentTransactionTbl d where d.masterTransactionTypesTbl.transactionTypeId="
								+ transactionId + ")");
				 qry.executeUpdate();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return nextNumber;
	}

	public String printForGoodsReceiveWithPR(String id,HttpServletRequest request,String EmpCode) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		DecimalFormat df = new DecimalFormat("0.00");
		SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		   SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MM-yyyy");
		Calendar cal = Calendar.getInstance();
		cal.getTime();
		ArrayList list = new ArrayList();
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;
		try {
			session.beginTransaction();
			String invoiceNo = "";
			String vendor = "";
			String reportName = "";
			String paymentMode = "";
			String genDate = "";
			Integer storeId = 0;
			double grossAmt = 0.00;
			double totDis = 0.00;
			double totVat = 0.00;
			double totServiceAmt = 0.00;
			double freight = 0.00;
			double netAmt = 0.00;
			double cgstAmt = 0.00;
			double igstAmt = 0.00;
			double sgstAmt = 0.00;
			String vendortin = "";
			int sNo = 0;
			String poNo = "";
			String remarks = "";
			double handlingCharges = 0.00;
			String storeName = "";
			String invoiceDate      =   "";

			try {
				Session session1 = HibernateUtil.getSessionFactory()
						.openSession();
				try {
					session1.beginTransaction();
					Query query = session1
							.createSQLQuery("select * from table(grn_material_id_sort_report('"
									+ id + "'))");
					list = (ArrayList) query.list();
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

				Iterator itr = list.iterator();
				if (list != null && list.size() > 0) {
					while (itr.hasNext()) {
						Object obj[] = (Object[]) itr.next();

						if (obj != null) {
							if (obj.length > 1 && obj[0] != null) {
								invoiceNo = obj[0].toString();
							}
							if (obj.length > 1 && obj[1] != null) {
							}

							/*if (obj.length > 2 && obj[2] != null) {
								genDate = sdf.format(obj[2].toString());
							}*/
							if (obj.length > 2 && obj[2] != null) {
								genDate = obj[2].toString();
							}

							if (obj.length > 3 && obj[3] != null) {
								reportName = obj[3].toString();
							}
							if (obj.length > 4 && obj[4] != null) {
								storeId = Integer.parseInt(obj[4].toString());
							}
							if (obj.length > 5 && obj[5] != null) {
								paymentMode = obj[5].toString();
							}

							if (obj.length > 6 && obj[6] != null) {
								vendor = obj[6].toString();
							}

							if (obj.length > 7 && obj[7] != null) {
								grossAmt = Double
										.parseDouble(obj[7].toString());
							}

							if (obj.length > 8 && obj[8] != null) {
								poNo = obj[8].toString();
							}
							if (obj.length > 9 && obj[9] != null) {
								totDis = Double.parseDouble(obj[9].toString());
							}
							if (obj.length > 10 && obj[10] != null) {
								totVat = Double.parseDouble(obj[10].toString());
							}
							if (obj.length > 11 && obj[11] != null) {
								totServiceAmt = Double.parseDouble(obj[11]
										.toString());
							}
							if (obj.length > 12 && obj[12] != null) {
								freight = Double
										.parseDouble(obj[12].toString());
							}
							if (obj.length > 13 && obj[13] != null) {
								netAmt = Double.parseDouble(obj[13].toString());
							}
							if (obj.length > 14 && obj[14] != null) {
								handlingCharges = Double.parseDouble(obj[14]
										.toString());
							}
							if (obj.length > 15 && obj[15] != null) {
								remarks = obj[15].toString();
							}
							if (obj.length > 20 && obj[20] != null) {
								storeName = obj[20].toString();
							}
							if (obj.length > 34 && obj[34] != null) {
								cgstAmt = cgstAmt
										+ Double.parseDouble(obj[34].toString());
							}
							if (obj.length > 35 && obj[35] != null) {
								sgstAmt = sgstAmt
										+ Double.parseDouble(obj[35].toString());
							}
							if (obj.length > 36 && obj[36] != null) {
								igstAmt = igstAmt
										+ Double.parseDouble(obj[36].toString());
							}
							if (obj.length > 37 && obj[31] != null) {
							}
							if (obj.length > 38 && obj[38] != null) {
							}
							if (obj.length > 39 && obj[39] != null) {
							}
							if (obj.length > 41 && obj[41] != null) {
								vendortin = obj[41].toString();
							}
							if (obj.length > 42 && obj[42] != null) {
								//invoiceDate = sdf.format(obj[42].toString());
								 String invString = (String) obj[2];
								  Date invdate = sdf1.parse(invString); 
								invoiceDate = sdf.format(invdate);
							}
						}
					}

				}
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			// pdf code
			com.lowagie.text.Document document = new com.lowagie.text.Document(
					PageSize.A4, 50, 50, 30, 30);
			String path = request.getRealPath("/");
			String str = path;
			//str = str + "/Prints/GRPurchaseOrder" + id + ".pdf";
			str = str + "/Prints/"+random4Digits+"GRPurchaseOrder" + id + ".pdf";
			PdfWriter.getInstance(document, new FileOutputStream(str));
			document.open();

			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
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

			Paragraph pa = new Paragraph(util.getHospitalFullName(),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 16, Font.BOLD,
							Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);

			Paragraph pa1 = new Paragraph(util.getStreetAddress(),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
							Font.NORMAL, Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);

			Paragraph pa11 = new Paragraph(util.getMainAddress(),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
							Font.NORMAL, Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);

			Paragraph pa13 = new Paragraph("GSTIN :36AAJCV1075C1ZG",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.BOLD,
							Color.BLACK));
			pa13.setAlignment(Element.ALIGN_CENTER);

			PdfPCell n1M1 = new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);
			n1M1.addElement(pa1);
			n1M1.addElement(pa11);
			//n1M1.addElement(pa12);
			n1M1.addElement(pa13);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
			n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			document.add(tableH);

			document.add(new Paragraph("\n"));
			Paragraph pForm3 = new Paragraph(reportName, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm3);
			document.add(new Paragraph("\n"));

			float[] widths1 = { 0.25f, 0.55f, 0.25f, 0.25f };
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);

			Paragraph a1 = new Paragraph("GRN No  ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a2 = new Paragraph(": " + id, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			Paragraph a3 = new Paragraph("Invoice No ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a4 = new Paragraph(": " + invoiceNo, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			table1.addCell(a1);
			table1.addCell(a2);
			table1.addCell(a3);
			table1.addCell(a4);

			Paragraph a5 = new Paragraph("Vendor  ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a6 = new Paragraph(": " + vendor, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			Paragraph a7 = new Paragraph("Date  ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a8 = new Paragraph(": " + genDate, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			table1.addCell(a5);
			table1.addCell(a6);
			table1.addCell(a7);
			table1.addCell(a8);

			Paragraph a9 = new Paragraph("GSTIN ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a10 = new Paragraph(": " + vendortin,
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11,
							Font.NORMAL, Color.BLACK));
			Paragraph a11 = new Paragraph("Payment Mode ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a12 = new Paragraph(": " + paymentMode,
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11,
							Font.NORMAL, Color.BLACK));
			table1.addCell(a9);
			table1.addCell(a10);
			table1.addCell(a11);
			table1.addCell(a12);

			Paragraph a13 = new Paragraph("Store  ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a14 = new Paragraph(": " + storeName,
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11,
							Font.NORMAL, Color.BLACK));
			Paragraph a15 = new Paragraph("PO No ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a16 = new Paragraph(": " + poNo, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			table1.addCell(a13);
			table1.addCell(a14);
			table1.addCell(a15);
			table1.addCell(a16);
			
			Paragraph a17 =	new Paragraph("Invoice Date  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a18 =	new Paragraph(": "+invoiceDate ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a19 =	new  Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a20 =	new  Paragraph(" ",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a17);
			table1.addCell(a18);
			table1.addCell(a19);
			table1.addCell(a20);

			document.add(table1);

			document.add(new Paragraph("\n"));
			PdfPTable table2 = null;
			;
			if (storeId != 1002) {// pharmacy 1002-general main store,1004 -- ip
									// pharmacy
				float[] widths11 = { 0.25f, 0.75f, 1.20f, 0.50f, 0.50f, 0.50f,
						0.50f, 0.30f, 0.30f, 0.30f, 0.50f, 0.50f, 0.45f };
				table2 = new PdfPTable(widths11);
				table2.setWidthPercentage(100);

				PdfPCell b1 = new PdfPCell(new Paragraph("S.No",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6,
								Font.BOLD, Color.BLACK)));
				// PdfPCell b2 = new PdfPCell(new Paragraph("Mat Id"
				// ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
				PdfPCell b3 = new PdfPCell(new Paragraph("Mat Desc",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b4 = new PdfPCell(new Paragraph("Batch No",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b5 = new PdfPCell(new Paragraph("Exp Date",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b7 = new PdfPCell(new Paragraph("PO Qty",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b8 = new PdfPCell(new Paragraph("Rec Qty",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b9 = new PdfPCell(new Paragraph("Free Qty",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b10 = new PdfPCell(new Paragraph("Pack",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b11 = new PdfPCell(new Paragraph("TotQty Recv",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));

				PdfPCell b12 = new PdfPCell(new Paragraph("costing price(Rs)",

						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b13 = new PdfPCell(new Paragraph("MRP(Rs)",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b2 = new PdfPCell(new Paragraph("CGST PER",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b21 = new PdfPCell(new Paragraph("SGST PER",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				b1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b21.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);

				table2.addCell(b1);
				table2.addCell(b3);
				table2.addCell(b4);
				table2.addCell(b5);
				// table2.addCell(b6);
				table2.addCell(b7);
				table2.addCell(b8);
				table2.addCell(b9);
				table2.addCell(b10);
				table2.addCell(b11);
				table2.addCell(b12);
				table2.addCell(b13);
				table2.addCell(b2);
				table2.addCell(b21);

				Iterator itr1 = list.iterator();
				if (list != null && list.size() > 0) {
					while (itr1.hasNext()) {
						String matDesc = "";
						String batchNo = "";
						Double poQuantity = 0.00;
						Double quantReceive = 0.00;
						Double purcRate = 0.00;
						Double mrp = 0.00;
						Double freeQty = 0.00;
						Double actualQty = 0.00;
						Integer pack = 0;
						String expiryDate = "";
						Double cgstperc = 0.00;
						Double sgstperc = 0.00;
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr1.next();
						PdfPCell e10 = new PdfPCell(new Paragraph("" + sNo,
								FontFactory.getFont(FontFactory.TIMES_ROMAN,
										10, Font.NORMAL, Color.BLACK)));
						if (obj.length > 16 && obj[16] != null) {
						}
						
						if (obj.length > 17 && obj[17] != null) {
							matDesc = obj[17].toString();
						}
						PdfPCell e11 = new PdfPCell(new Paragraph("" + matDesc,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						
						if (obj.length > 18 && obj[18] != null) {
							batchNo = obj[18].toString();
						}
						if (obj.length > 40 && obj[40] != null) {
						}

						PdfPCell e13 = new PdfPCell(new Paragraph("" + batchNo,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						if (obj.length > 19 && obj[19] != null) {
							expiryDate = obj[19].toString();
						}
						PdfPCell e14 = new PdfPCell(new Paragraph(""
								+ expiryDate, FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));
						if (obj.length > 21 && obj[21] != null) {
							poQuantity = Double.parseDouble(obj[21].toString());
						}
						PdfPCell e16 = new PdfPCell(new Paragraph(""
								+ poQuantity, FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));
						if (obj.length > 22 && obj[22] != null) {
							actualQty = Double.parseDouble(obj[22].toString());
						}
						PdfPCell e17 = new PdfPCell(new Paragraph(""
								+ actualQty, FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));
						if (obj.length > 23 && obj[23] != null) {
							freeQty = Double.parseDouble(obj[23].toString());
						}
						// free qty
						PdfPCell e18 = new PdfPCell(new Paragraph("" + freeQty,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						// pack
						if (obj.length > 24 && obj[24] != null) {
							pack = Integer.parseInt(obj[24].toString());
						}
						PdfPCell e19 = new PdfPCell(new Paragraph("" + pack,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						if (obj.length > 25 && obj[25] != null) {
							quantReceive = Double.parseDouble(obj[25]
									.toString());
						}
						PdfPCell e110 = new PdfPCell(new Paragraph(""
								+ quantReceive, FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));

						if (obj.length > 26 && obj[26] != null) {
							purcRate = Double.parseDouble(obj[26].toString());
						}
						PdfPCell e111 = new PdfPCell(new Paragraph(""
								+ df.format(purcRate), FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));
						if (obj.length > 27 && obj[27] != null) {
							mrp = Double.parseDouble(obj[27].toString());
						}
						PdfPCell e112 = new PdfPCell(new Paragraph(""
								+ df.format(mrp), FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));

						if (obj.length > 37 && obj[37] != null) {
							cgstperc = Double.parseDouble(obj[37].toString());
						}

						PdfPCell e12 = new PdfPCell(new Paragraph(
								"" + cgstperc, FontFactory.getFont(
										FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));

						if (obj.length > 38 && obj[38] != null) {
							sgstperc = Double.parseDouble(obj[38].toString());
						}
						PdfPCell e114 = new PdfPCell(new Paragraph(""
								+ sgstperc, FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));
						e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);

						e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e17.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e18.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e19.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e110.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e111.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e112.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e114.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);

						table2.addCell(e10);
						table2.addCell(e11);

						table2.addCell(e13);
						table2.addCell(e14);
						table2.addCell(e16);
						table2.addCell(e17);
						table2.addCell(e18);
						table2.addCell(e19);
						table2.addCell(e110);
						table2.addCell(e111);
						table2.addCell(e112);
						table2.addCell(e12);
						table2.addCell(e114);

					}
				}
			} else {
				;
				float[] widths11 = { 0.25f, 0.80f, 0.90f, 0.50f, 0.5f, 0.60f,
						0.50f, 0.50f, 0.35f, 0.60f, 0.60f, 0.35f, 0.50f, 0.35f,
						0.50f, 0.70f };
				table2 = new PdfPTable(widths11);
				table2.setWidthPercentage(100);
				PdfPCell b1 = new PdfPCell(new Paragraph("S.No",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 6,
								Font.BOLD, Color.BLACK)));
				PdfPCell b3 = new PdfPCell(new Paragraph("Mat Desc",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b4 = new PdfPCell(new Paragraph("Batch No",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b5 = new PdfPCell(new Paragraph("Store",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b6 = new PdfPCell(new Paragraph("Qty",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b7 = new PdfPCell(new Paragraph("Free Qty",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b8 = new PdfPCell(new Paragraph("Packs",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b9 = new PdfPCell(new Paragraph("Sale Rate",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b10 = new PdfPCell(new Paragraph("Purc Rate",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
								Font.BOLD, Color.BLACK)));
				PdfPCell b11 = new PdfPCell(new Paragraph("Tax(%)",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b12 = new PdfPCell(new Paragraph("Tax Value",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b13 = new PdfPCell(new Paragraph("Dis(%)",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b14 = new PdfPCell(new Paragraph("Dis Amt",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b15 = new PdfPCell(new Paragraph("Value",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b2 = new PdfPCell(new Paragraph("CGST PER",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				PdfPCell b21 = new PdfPCell(new Paragraph("SGST PER",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				b1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);

				b3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);

				b4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b21.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);

				table2.addCell(b1);

				table2.addCell(b3);

				table2.addCell(b4);
				table2.addCell(b5);
				table2.addCell(b6);
				table2.addCell(b7);
				table2.addCell(b8);
				table2.addCell(b9);
				table2.addCell(b10);
				table2.addCell(b11);
				table2.addCell(b12);
				table2.addCell(b13);
				table2.addCell(b14);
				table2.addCell(b15);
				table2.addCell(b2);
				table2.addCell(b21);

				Iterator itr1 = list.iterator();
				if (list != null && list.size() > 0) {
					while (itr1.hasNext()) {
						String matDesc = "";
						String store = "";
						String batchNo = "";
						Double quantReceive = 0.00;
						Double freeQty = 0.00;
						Integer pack = 0;
						Double saleRate = 0.00;
						Double purcRate = 0.00;
						Double vatTax = 0.00;
						Double VarPrice = 0.00;
						Double disPercentage = 0.00;
						Double disAmount = 0.00;
						Double cgstperc = 0.00;
						Double sgstperc = 0.00;
						sNo = sNo + 1;
						Object obj[] = (Object[]) itr1.next();
						PdfPCell e1 = new PdfPCell(new Paragraph("" + sNo,
								FontFactory.getFont(FontFactory.TIMES_ROMAN,
										10, Font.NORMAL, Color.BLACK)));
						if (obj.length > 16 && obj[16] != null) {
						}
						if (obj.length > 17 && obj[17] != null) {
							matDesc = obj[17].toString();
						}
						PdfPCell e3 = new PdfPCell(new Paragraph("" + matDesc,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						if (obj.length > 18 && obj[18] != null) {
							batchNo = obj[18].toString();
						}
						if (obj.length > 40 && obj[40] != null) {

						}
						PdfPCell e4 = new PdfPCell(new Paragraph("" + batchNo,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						if (obj.length > 20 && obj[20] != null) {
							store = obj[20].toString();
						}

						PdfPCell e5 = new PdfPCell(new Paragraph("" + store,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						if (obj.length > 22 && obj[22] != null) {
							quantReceive = Double.parseDouble(obj[22]
									.toString());
						}
						
						PdfPCell e6 = new PdfPCell(new Paragraph(""
								+ quantReceive, FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));
						if (obj.length > 23 && obj[23] != null) {
							freeQty = Double.parseDouble(obj[23].toString());
						}
						PdfPCell e7 = new PdfPCell(new Paragraph("" + freeQty,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						// pack
						if (obj.length > 24 && obj[24] != null) {
							pack = Integer.parseInt(obj[24].toString());
						}
						PdfPCell e8 = new PdfPCell(new Paragraph("" + pack,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						if (obj.length > 28 && obj[28] != null) {
							saleRate = Double.parseDouble(obj[28].toString());
						}
						PdfPCell e9 = new PdfPCell(new Paragraph(""
								+ df.format(saleRate), FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));
						if (obj.length > 29 && obj[29] != null) {
							purcRate = Double.parseDouble(obj[29].toString());
						}
						PdfPCell e10 = new PdfPCell(new Paragraph(""
								+ df.format(purcRate), FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));
						if (obj.length > 30 && obj[30] != null) {
							vatTax = Double.parseDouble(obj[30].toString());
						}
						PdfPCell e11 = new PdfPCell(new Paragraph("" + vatTax,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						if (obj.length > 31 && obj[31] != null) {
							VarPrice = Double.parseDouble(obj[31].toString());
						}
						PdfPCell e12 = new PdfPCell(new Paragraph(
								"" + VarPrice, FontFactory.getFont(
										FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						if (obj.length > 32 && obj[32] != null) {
							disPercentage = Double.parseDouble(obj[32]
									.toString());
						}
						PdfPCell e13 = new PdfPCell(new Paragraph(""
								+ disPercentage, FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));
						if (obj.length > 33 && obj[33] != null) {
							disAmount = Double.parseDouble(obj[33].toString());
						}
						PdfPCell e14 = new PdfPCell(new Paragraph(""
								+ disAmount, FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));
						Double value = purcRate;
						PdfPCell e15 = new PdfPCell(new Paragraph("" + value,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						if (obj.length > 37 && obj[37] != null) {
							cgstperc = Double.parseDouble(obj[37].toString());

						}
						PdfPCell e2 = new PdfPCell(new Paragraph("" + cgstperc,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						if (obj.length > 38 && obj[38] != null) {
							sgstperc = Double.parseDouble(obj[38].toString());

						}
						PdfPCell e114 = new PdfPCell(new Paragraph(""
								+ sgstperc, FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
								Color.BLACK)));

						e1.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);

						e3.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);

						e4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e4.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e2.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
						e114.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);

						table2.addCell(e1);

						table2.addCell(e3);

						table2.addCell(e4);
						table2.addCell(e5);
						table2.addCell(e6);
						table2.addCell(e7);
						table2.addCell(e8);
						table2.addCell(e9);
						table2.addCell(e10);
						table2.addCell(e11);
						table2.addCell(e12);
						table2.addCell(e13);
						table2.addCell(e14);
						table2.addCell(e15);
						table2.addCell(e2);
						table2.addCell(e114);

					}
				}
			}
			document.add(table2);
			document.add(new Paragraph("\n"));

			float[] widthsab = { 0.80f, 0.40f };
			PdfPTable nestedCell = new PdfPTable(widthsab);
			nestedCell.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

			PdfPTable table3 = new PdfPTable(2);
			PdfPCell m11 = null;
			PdfPCell m12 = new PdfPCell();

			if (remarks != null && !remarks.equals("")) {
				m11 = new PdfPCell(new Paragraph("Remarks :" + remarks,
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.NORMAL, Color.BLACK)));
			} else {
				m11 = new PdfPCell(new Paragraph("", FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK)));
			}

			PdfPCell ma1 = new PdfPCell(new Paragraph("Total Amount(Rs)",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell ma2 = new PdfPCell(new Paragraph("" + df.format(grossAmt),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.BOLD,
							Color.BLACK)));
			ma1.disableBorderSide(Rectangle.BOX);
			ma2.disableBorderSide(Rectangle.BOX);
			ma2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);

			nestedCell.addCell(ma1);
			nestedCell.addCell(ma2);

			PdfPCell mb1 = new PdfPCell(new Paragraph("Handling Charges(Rs)",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell mb2 = new PdfPCell(new Paragraph(""
					+ df.format(handlingCharges), FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
			mb1.disableBorderSide(Rectangle.BOX);
			mb2.disableBorderSide(Rectangle.BOX);
			mb2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(mb1);
			nestedCell.addCell(mb2);

			PdfPCell mc1 = new PdfPCell(new Paragraph("DiscountAmount(Rs) ",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell mc2 = new PdfPCell(new Paragraph("" + df.format(totDis),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.BOLD,
							Color.BLACK)));
			mc1.disableBorderSide(Rectangle.BOX);
			mc2.disableBorderSide(Rectangle.BOX);
			mc2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(mc1);
			nestedCell.addCell(mc2);

			if (totVat > 0 || totServiceAmt > 0) {
				PdfPCell n1 = new PdfPCell(new Paragraph("",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.NORMAL, Color.BLACK)));
				PdfPCell md1 = new PdfPCell(new Paragraph("VAT Amount(Rs) ",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.BOLD, Color.BLACK)));
				PdfPCell md2 = new PdfPCell(new Paragraph(""
						+ df.format(totVat), FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				md1.disableBorderSide(Rectangle.BOX);
				md2.disableBorderSide(Rectangle.BOX);
				md2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				nestedCell.addCell(md1);
				nestedCell.addCell(md2);

				PdfPCell me1 = new PdfPCell(new Paragraph(
						"Service Tax Amount(Rs)", FontFactory.getFont(
								FontFactory.TIMES_ROMAN, 10, Font.BOLD,
								Color.BLACK)));
				PdfPCell me2 = new PdfPCell(new Paragraph(""
						+ df.format(totServiceAmt), FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				me1.disableBorderSide(Rectangle.BOX);
				me2.disableBorderSide(Rectangle.BOX);
				me2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				nestedCell.addCell(me1);
				nestedCell.addCell(me2);
			} else {
				PdfPCell n1 = new PdfPCell(new Paragraph("",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.NORMAL, Color.BLACK)));
				PdfPCell md1 = new PdfPCell(new Paragraph("CGST  Amount(Rs) ",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.BOLD, Color.BLACK)));
				PdfPCell md2 = new PdfPCell(new Paragraph(""
						+ df.format(cgstAmt), FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				md1.disableBorderSide(Rectangle.BOX);
				md2.disableBorderSide(Rectangle.BOX);
				md2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				nestedCell.addCell(md1);
				nestedCell.addCell(md2);

				PdfPCell me1 = new PdfPCell(new Paragraph("SGST Amount(Rs)",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.BOLD, Color.BLACK)));
				PdfPCell me2 = new PdfPCell(new Paragraph(""
						+ df.format(sgstAmt), FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				me1.disableBorderSide(Rectangle.BOX);
				me2.disableBorderSide(Rectangle.BOX);
				me2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				nestedCell.addCell(me1);
				nestedCell.addCell(me2);

				PdfPCell md4 = new PdfPCell(new Paragraph("IGST Amount(Rs)",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.BOLD, Color.BLACK)));
				PdfPCell md3 = new PdfPCell(new Paragraph(""
						+ df.format(igstAmt), FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				md4.disableBorderSide(Rectangle.BOX);
				md3.disableBorderSide(Rectangle.BOX);
				md3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
				nestedCell.addCell(md4);
				nestedCell.addCell(md3);
			}

			PdfPCell mf1 = new PdfPCell(new Paragraph("Frieght",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell mf2 = new PdfPCell(new Paragraph("" + df.format(freight),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.BOLD,
							Color.BLACK)));
			mf1.disableBorderSide(Rectangle.BOX);
			mf2.disableBorderSide(Rectangle.BOX);
			mf2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(mf1);
			nestedCell.addCell(mf2);

			PdfPCell m21 = new PdfPCell(new Paragraph("Net Amount",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell m22 = new PdfPCell(new Paragraph("" + df.format(netAmt),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, Font.BOLD,
							Color.BLACK)));
			m21.disableBorderSide(Rectangle.BOX);
			m22.disableBorderSide(Rectangle.BOX);
			m22.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(m21);
			nestedCell.addCell(m22);

			m11.disableBorderSide(Rectangle.BOX);
			m21.disableBorderSide(Rectangle.BOX);
			table3.addCell(m11);
			m12.addElement(nestedCell);
			m12.disableBorderSide(Rectangle.BOX);
			table3.addCell(m12);
			document.add(table3);
			document.add(new Paragraph("\n"));
			float[] widthsDR12 = { 0.40f, 0.30f, 0.15f };
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			Paragraph r1 = new Paragraph("", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK));
			Paragraph r2 = new Paragraph("", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK));
			Paragraph r3 = new Paragraph("" + EmpCode, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.add(new Paragraph("\n"));
			document.close();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		} finally {
			if (session.isOpen()) {
				list.clear();
				session.close();
			}
		}
		return random4Digits+"GRPurchaseOrder"+id;
	}

	public String printForGoodsReceiveWithOthers(String id,HttpServletRequest request) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<GoodsReceiveItemTbl> goodsReceiveItemList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		try {
			session.beginTransaction();
			String matDesc = "";
			Double stockQuantity = 0.00;
			Date dateOfProduction = null;
			Date expiryDate = null;
			String batchNo = "";
			Double mrp = 0.00;
			String invoiceNo = "";
			int sNo = 0;
			String vendor = "";
			String store = "";
			String genBy = "";
			String genDate = "";
			String reportName = "";
			
			try {
				goodsReceiveItemList = (ArrayList<GoodsReceiveItemTbl>) session
						.createQuery("from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId=:ID ").setParameter("ID", id).list();
				for (int i = 0; i < goodsReceiveItemList.size(); i++) {
					GoodsReceiveItemTbl goodsItem = goodsReceiveItemList.get(i);
					if (goodsItem.getGoodsReceiveHeaderTbl() != null) {
						if (goodsItem.getGoodsReceiveHeaderTbl().getChallanNo() != null) {
							invoiceNo = goodsItem.getGoodsReceiveHeaderTbl()
									.getChallanNo();
						}
						if (goodsItem.getGoodsReceiveHeaderTbl().getGeneratedBy() != null&& !goodsItem.getGoodsReceiveHeaderTbl().getGeneratedBy().equals("")) {
							genBy = goodsItem.getGoodsReceiveHeaderTbl().getGeneratedBy();
						}
						if (goodsItem.getGoodsReceiveHeaderTbl()
								.getMasterMovementTypeTbl() != null) {
							reportName = goodsItem.getGoodsReceiveHeaderTbl()
									.getMasterMovementTypeTbl()
									.getMovementTypeDesc();
						}
						if (goodsItem.getGoodsReceiveHeaderTbl()
								.getGeneratedDate() != null) {
							genDate = sdf.format(goodsItem
									.getGoodsReceiveHeaderTbl()
									.getGeneratedDate());
						}

					}
					if (goodsItem.getMasterVendorTbl() != null) {
						vendor = goodsItem.getMasterVendorTbl().getVendorDesc();
					}
					break;
				}
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			// pdf code
			com.lowagie.text.Document document = new com.lowagie.text.Document(
					PageSize.A4, 50, 50, 30, 30);
			String path = request.getRealPath("/");
			String str = path;
			str = str + "/Prints/GROthers" + id + ".pdf";
			PdfWriter.getInstance(document, new FileOutputStream(str));
			document.open();

			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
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

			Paragraph pa = new Paragraph(util.getHospitalFullName(),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 16, Font.BOLD,
							Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);

			Paragraph pa1 = new Paragraph(util.getStreetAddress(),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
							Font.NORMAL, Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);

			Paragraph pa11 = new Paragraph(util.getMainAddress(),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
							Font.NORMAL, Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);

			PdfPCell n1M1 = new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);
			n1M1.addElement(pa1);
			n1M1.addElement(pa11);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
			n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			document.add(tableH);
			document.add(new Paragraph("\n"));
			Paragraph pForm3 = new Paragraph(reportName, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm3);
			document.add(new Paragraph("\n"));

			float[] widths1 = { 0.25f, 0.55f, 0.25f, 0.25f };
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);

			Paragraph a1 = new Paragraph("GRN No : ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			Paragraph a2 = new Paragraph("" + id, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			Paragraph a3 = new Paragraph("Invoice No :", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			Paragraph a4 = new Paragraph("" + invoiceNo, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			table1.addCell(a1);
			table1.addCell(a2);
			table1.addCell(a3);
			table1.addCell(a4);

			Paragraph a5 = new Paragraph("Vendor : ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			Paragraph a6 = new Paragraph("" + vendor, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			Paragraph a7 = new Paragraph("Date : ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			Paragraph a8 = new Paragraph("" + genDate, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.NORMAL, Color.BLACK));
			table1.addCell(a5);
			table1.addCell(a6);
			table1.addCell(a7);
			table1.addCell(a8);
			document.add(table1);

			document.add(new Paragraph("\n"));

			float[] widths11 = { 0.35f, 0.90f, 0.70f, 0.30f, 0.50f, 0.50f,
					0.30f, 0.55f };
			PdfPTable table2 = new PdfPTable(widths11);
			table2.setWidthPercentage(100);

			PdfPCell e1 = new PdfPCell(new Paragraph("S.No",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell e2 = new PdfPCell(new Paragraph("Material Desc",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell e3 = new PdfPCell(new Paragraph("Store",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell e4 = new PdfPCell(new Paragraph("Stock Qty",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell e5 = new PdfPCell(new Paragraph("Date Of Production",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell e6 = new PdfPCell(new Paragraph("Expiry Date",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell e7 = new PdfPCell(new Paragraph("Batch No",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			PdfPCell e8 = new PdfPCell(new Paragraph("MRP(Rs)",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK)));
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			table2.addCell(e1);
			table2.addCell(e2);
			table2.addCell(e3);
			table2.addCell(e4);
			table2.addCell(e5);
			table2.addCell(e6);
			table2.addCell(e7);
			table2.addCell(e8);

			if (goodsReceiveItemList != null && goodsReceiveItemList.size() > 0) {
				for (int i = 0; i < goodsReceiveItemList.size(); i++) {
					GoodsReceiveItemTbl goodsItem = goodsReceiveItemList.get(i);
					sNo = sNo + 1;
					PdfPCell e10 = new PdfPCell(new Paragraph("" + sNo,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
									Font.NORMAL, Color.BLACK)));
					if (goodsItem.getMaterialServiceDesc() != null
							&& !goodsItem.getMaterialServiceDesc().equals("")) {
						matDesc = goodsItem.getMaterialServiceDesc();
					}
					PdfPCell e11 = new PdfPCell(new Paragraph("" + matDesc,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
									Font.NORMAL, Color.BLACK)));
					if (goodsItem.getMasterStoreTbl() != null
							&& goodsItem.getMasterStoreTbl().getStoreDesc() != null
							&& !goodsItem.getMasterStoreTbl().getStoreDesc()
									.equals("")) {
						store = goodsItem.getMasterStoreTbl().getStoreDesc();
					}
					PdfPCell e12 = new PdfPCell(new Paragraph("" + store,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
									Font.NORMAL, Color.BLACK)));
					if (goodsItem.getQtyDeliverd() != null) {
						stockQuantity = goodsItem.getQtyReceived();
					}
					PdfPCell e13 = new PdfPCell(new Paragraph(""
							+ stockQuantity, FontFactory.getFont(
							FontFactory.TIMES_ROMAN, 10, Font.NORMAL,
							Color.BLACK)));
					if (goodsItem.getDateOfProduction() != null) {
						dateOfProduction = goodsItem.getDateOfProduction();
					}
					PdfPCell e14 = new PdfPCell(new Paragraph(""
							+ sdf.format(dateOfProduction),
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
									Font.NORMAL, Color.BLACK)));
					if (goodsItem.getExpiryDate() != null) {
						expiryDate = goodsItem.getExpiryDate();
					}
					PdfPCell e15 = new PdfPCell(new Paragraph(""
							+ sdf.format(expiryDate), FontFactory.getFont(
							FontFactory.TIMES_ROMAN, 10, Font.NORMAL,
							Color.BLACK)));
					batchNo = "";
					if (goodsItem.getBatchNo() != null
							&& !goodsItem.getBatchNo().equals("")) {
						batchNo = goodsItem.getBatchNo();
					}
					PdfPCell e16 = new PdfPCell(new Paragraph("" + batchNo,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
									Font.NORMAL, Color.BLACK)));
					if (goodsItem.getMrp() != null) {
						mrp = goodsItem.getMrp();
					}
					PdfPCell e17 = new PdfPCell(new Paragraph("" + mrp,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
									Font.NORMAL, Color.BLACK)));
					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e17.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
					table2.addCell(e10);
					table2.addCell(e11);
					table2.addCell(e12);
					table2.addCell(e13);
					table2.addCell(e14);
					table2.addCell(e15);
					table2.addCell(e16);
					table2.addCell(e17);
				}
			}
			document.add(table2);
			document.add(new Paragraph("\n"));
			float[] widthsDR12 = { 0.40f, 0.30f, 0.15f };
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			Paragraph r1 = new Paragraph("", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK));
			Paragraph r2 = new Paragraph("", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK));
			Paragraph r3 = new Paragraph("" + genBy, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 12, Font.NORMAL, Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.add(new Paragraph("\n"));
			document.close();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		} finally {
			if (session.isOpen()) {
				goodsReceiveItemList.clear();
				session.close();
			}
		}
		return id;
	}

	public EntityWithPageCount grnReprintSearch(Date fromDate, Date toDate,
			Long pageNo, int pageSize, String searchString, int sortColumn,
			String sortDirection, String count) {

		List<Object[]> screeningList = null;
		boolean firstClause = true;
		int size = 0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String S1 = "";
			String S2 = "";
			if (fromDate != null && toDate != null) {
				S1 = sdf.format(fromDate);
				S2 = sdf.format(toDate);
				// For this We are using function If any change u want jst
				// contact DB Person
				StringBuffer queryBuf = new StringBuffer(
						"select GRN_NO, PO_ID, VENDOR_NAME, STORE_DESC, INVOICE_NO, NET_AMOUNT, GENERATED_DATE, GENERATED_BY,APPROVE_FLAG from table(grn_reprint_report('"
								+ S1 + "','" + S2 + "')) ");
				queryBuf.append(" tab (grn_no, po_id, vendor_name, store_desc, invoice_no, net_amount, generated_date, generated_by,approve_flag ) ");

				if (searchString != null && !searchString.equals("")) {
						double netAmt = 0.00;
						
						try{
							netAmt = Double.parseDouble(searchString);
							
						}catch(Exception exception){
							System.out.println(exception.getMessage());
						}
						queryBuf.append(firstClause ? " where " : " and ");
						if(netAmt>0.00){
							//queryBuf.append(" and ( (e.netAmt='"+netAmt+"') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
							queryBuf.append(" ( (NET_AMOUNT='"+netAmt+"') or (UPPER(GRN_NO) like '%" + searchString
									+ "%') or (UPPER(PO_ID) like '%" + searchString
									+ "%') or   (UPPER(VENDOR_NAME) like '%"+ searchString
									+ "%') or   (UPPER(STORE_DESC) like '%"+ searchString
									+ "%') or   (UPPER(INVOICE_NO) like '%"+ searchString
									+ "%')  )   ");
						}else{
							if(searchString!=null && !searchString.equals("") && ("0.00".equalsIgnoreCase(searchString) || "0".equalsIgnoreCase(searchString))){
								//queryBuf.append(" and ( (e.netAmt='0.00') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
								queryBuf.append(" ( (NET_AMOUNT='0.00') or (UPPER(GRN_NO) like '%" + searchString
										+ "%') or (UPPER(PO_ID) like '%" + searchString
										+ "%') or   (UPPER(VENDOR_NAME) like '%"+ searchString
										+ "%') or   (UPPER(STORE_DESC) like '%"+ searchString
										+ "%') or   (UPPER(INVOICE_NO) like '%"+ searchString
										+ "%')  )  ");
							}else{
							   // queryBuf.append(" and ( (e.netAmt='') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
								queryBuf.append(" ( (NET_AMOUNT='') or (UPPER(GRN_NO) like '%" + searchString
										+ "%') or (UPPER(PO_ID) like '%" + searchString
										+ "%') or   (UPPER(VENDOR_NAME) like '%"+ searchString
										+ "%') or   (UPPER(STORE_DESC) like '%"+ searchString
										+ "%') or   (UPPER(INVOICE_NO) like '%"+ searchString
										+ "%')  )   ");
							}
						}
						
				}
				switch (sortColumn) {
				case 0:
					queryBuf.append(" order by GRN_NO " + sortDirection + "");
					break;
				case 1:
					queryBuf.append(" order by PO_ID " + sortDirection + "");
					break;
				case 2:
					queryBuf.append(" order by VENDOR_NAME " + sortDirection
							+ "");
					break;
				case 4:
					queryBuf.append(" order by STORE_DESC " + sortDirection
							+ "");
					break;
				case 5:
					queryBuf.append(" order by INVOICE_NO " + sortDirection
							+ "");
					break;
				case 6:
					queryBuf.append(" order by NET_AMOUNT " + sortDirection
							+ "");
					break;
				case 7:
					queryBuf.append(" order by GENERATED_DATE " + sortDirection
							+ "");
					break;
				case 8:
					queryBuf.append(" order by GENERATED_BY " + sortDirection
							+ "");
					break;
				}
				StringBuffer queryBuf1 = new StringBuffer(
						"select count(GRN_NO) from table(grn_reprint_report('"
								+ S1 + "','" + S2 + "'))");
				queryBuf1
						.append(" tab (GRN_NO, PO_ID, VENDOR_NAME, STORE_DESC, INVOICE_NO, NET_AMOUNT, GENERATED_DATE, GENERATED_BY,APPROVAL_FLAG) ");

				if (searchString != null && !searchString.equals("")) {
					double netAmt = 0.00;
					
					try{
						netAmt = Double.parseDouble(searchString);
						
					}catch(Exception exception){
						System.out.println(exception.getMessage());
					}
					queryBuf1.append(firstClause ? " where " : " and ");
					if(netAmt>0.00){
						//queryBuf.append(" and ( (e.netAmt='"+netAmt+"') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
						queryBuf1.append(" ( (NET_AMOUNT='"+netAmt+"') or (UPPER(GRN_NO) like '%" + searchString
								+ "%') or (UPPER(PO_ID) like '%" + searchString
								+ "%') or   (UPPER(VENDOR_NAME) like '%"+ searchString
								+ "%') or   (UPPER(STORE_DESC) like '%"+ searchString
								+ "%') or   (UPPER(INVOICE_NO) like '%"+ searchString
								+ "%')  )   ");
					}else{
						if(searchString!=null && !searchString.equals("") && ("0.00".equalsIgnoreCase(searchString) || "0".equalsIgnoreCase(searchString))){
							//queryBuf.append(" and ( (e.netAmt='0.00') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
							queryBuf1.append(" ( (NET_AMOUNT='0.00') or (UPPER(GRN_NO) like '%" + searchString
									+ "%') or (UPPER(PO_ID) like '%" + searchString
									+ "%') or   (UPPER(VENDOR_NAME) like '%"+ searchString
									+ "%') or   (UPPER(STORE_DESC) like '%"+ searchString
									+ "%') or   (UPPER(INVOICE_NO) like '%"+ searchString
									+ "%')  )   ");
						}else{
						   // queryBuf.append(" and ( (e.netAmt='') or (UPPER(e.patientDetailsTbl.firstName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.lastName) like '%"+searchString+"%') or (UPPER(e.patientDetailsTbl.patientId) like '%"+searchString+"%') or (UPPER(e.authorizeHeaderTbl.authorizeHeaderId) like '%"+searchString+"%') or (UPPER(e.stockIssueId) like '%"+searchString+"%') or (e.netAmt='"+searchString+"'))");
							queryBuf1.append(" ( (NET_AMOUNT='') or (UPPER(GRN_NO) like '%" + searchString
									+ "%') or (UPPER(PO_ID) like '%" + searchString
									+ "%') or   (UPPER(VENDOR_NAME) like '%"+ searchString
									+ "%') or   (UPPER(STORE_DESC) like '%"+ searchString
									+ "%') or   (UPPER(INVOICE_NO) like '%"+ searchString
									+ "%')  )   ");
						}
					}
				}
				Query query = session.createSQLQuery(queryBuf1.toString());
				BigDecimal listSize = (BigDecimal) query.uniqueResult();
				if (listSize != null) {
					size = listSize.intValue();
				}
				Query qry = session.createSQLQuery(queryBuf.toString())
						.setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				screeningList = (List<Object[]>) qry.list();
				session.getTransaction().commit();
			}
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			e.printStackTrace();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}

	public EntityWithPageCount vendorReturnReprintSearch(Date fromDate,
			Date toDate, Integer storeId, Long pageNo, int pageSize,
			String searchString, int sortColumn, String sortDirection,
			String count) {
		SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
		List<ItemWiseReturnHeaderTbl> epdListList = null;
		Long rowCount = 0L;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String query = " from ItemWiseReturnHeaderTbl i ";
			if (fromDate != null && !fromDate.equals("") && toDate != null
					&& !toDate.equals("")) {
				query = query + " where " + util.getDateFunction()
						+ "(i.generatedDate) between '" + sdf.format(fromDate)
						+ "' and '" + sdf.format(toDate) + "' ";
			}
			if (searchString != null && !searchString.equals("")) {
				query = query
						+ " and ((UPPER(i.returnHeaderId) like '%"
						+ searchString
						+ "%') or  (UPPER(i.masterVendorTbl.vendorDesc) like '%"
						+ searchString
						+ "%') or  (UPPER(i.generatedBy) like '%"
						+ searchString + "%')  or (" + util.getTimeFunction()
						+ "(i.totalReturnAmount) like '%" + searchString
						+ "%'))";
			}
			switch (sortColumn) {
			case 0:
				String sortD = sortDirection.equals("asc") ? "desc" : "asc";
				query = query + " order by i.returnHeaderId " + sortD + "";
				break;
			case 1:
				query = query + " order by i.masterVendorTbl.vendorDesc "
						+ sortDirection + "";
				break;
			case 2:
				query = query + " order by i.totalReturnAmount "
						+ sortDirection + "";
				break;
			case 3:
				query = query + " order by i.generatedBy " + sortDirection + "";
				break;
			}

			String query1 = "select  count(irh.returnHeaderId) from ItemWiseReturnHeaderTbl irh where ";
			if (fromDate != null && !fromDate.equals("") && toDate != null
					&& !toDate.equals("")) {
				query1 = query1 + "  " + util.getDateFunction()
						+ "(irh.generatedDate) between '"
						+ sdf.format(fromDate) + "' and '" + sdf.format(toDate)
						+ "' ";
			}
			if (searchString != null && !searchString.equals("")) {
				query1 = query1
						+ " and ((UPPER(irh.returnHeaderId) like '%"
						+ searchString
						+ "%') or  (UPPER(irh.masterVendorTbl.vendorDesc) like '%"
						+ searchString
						+ "%') or  (UPPER(irh.generatedBy) like '%"
						+ searchString + "%')  or (" + util.getTimeFunction()
						+ "(irh.totalReturnAmount) like '%" + searchString
						+ "%'))";
			}

			rowCount = (Long) session.createQuery(query1).uniqueResult();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			epdListList = (List<ItemWiseReturnHeaderTbl>) qry.list();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(epdListList, rowCount.intValue());
	}
	public long checkIsInvoiceNoExist(String id, String vendorId) {
		long count = 0;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Long count1 = (Long) session
					.createQuery(
							"select count(g.materialDocumentId) from GoodsReceiveHeaderTbl g where g.challanNo='"
									+ id
									+ "' and g.masterVendorTbl.vendorId='"
									+ vendorId + "' and g.approvalFlag='1' ")
					.uniqueResult();
			if (count1 != null) {
				count = count1;
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			e.printStackTrace();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return count;
	}

	public String getVendorAndStore(String documentId, String materialDocumentId) {
		String vendoreAndStore = "";
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			Object obj[] = (Object[]) session
					.createQuery(
							"select p.purchaseOrderTbl.masterVendorTbl.vendorDesc,p.masterStoreTbl.storeDesc from  PurchaseOrderItemTbl p where p.purchaseOrderTbl.poId='"
									+ documentId
									+ "' group by p.purchaseOrderTbl.masterVendorTbl.vendorDesc,p.masterStoreTbl.storeDesc ")
					.setMaxResults(1).uniqueResult();
			if (obj != null && obj[0] != null) {
				vendoreAndStore = obj[0].toString();
			}
			if (obj != null && obj[1] != null) {
				vendoreAndStore = vendoreAndStore + "@-" + obj[1].toString();
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			e.printStackTrace();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return vendoreAndStore;
	}

	// added by varshini
	public int updateInventoryBatchWithExpiryDate(Integer bal_qty,
			Integer storeId, String materialId, String batchNo, String expDate) {
		Session session = null;
		int i = 0;
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = "update InventoryBatchTbl n set n.quantity=" + bal_qty
					+ " where n.masterStoreTbl.storeId='" + storeId
					+ "' and n.msMatServiceHeaderSpTbl.materialServiceSpId= '"
					+ materialId + "' and n.batchNo='" + batchNo
					+ "' and n.expDate='" + sdf1.format(sdf2.parse(expDate))
					+ "'";
			Query queryobj = session.createQuery(hql);
			i = queryobj.executeUpdate();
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

	// added by varshini
	public String printForGoodsItemWiseReturns(String id,
			HttpServletRequest request) {
		;
		Session session = HibernateUtil.getSessionFactory().openSession();
		ArrayList<ItemWiseReturnTbl> itemWiseList = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		DecimalFormat df = new DecimalFormat("0.00");
		Calendar cal = Calendar.getInstance();
		cal.getTime();
		try {
			session.beginTransaction();
			String vendor = "";
			Date docDate = null;
			Date postDate = null;
			String paymentMode = "";
			String reason = "";
			String genBy = "";
			int sNo = 0;
			Double totalAmt = 0.0;
			Double totalVatAmt = 0.0;
			Double totalReturnAmount = 0.0;
			String flag = "";
			Double gstTotAmt = 0.0;

			try {
				itemWiseList = (ArrayList<ItemWiseReturnTbl>) session
						.createQuery(
								"from ItemWiseReturnTbl i where i.itemWiseReturnHeaderTbl.returnHeaderId='"
										+ id + "' ").list();

				for (int i = 0; i < itemWiseList.size(); i++) {
					ItemWiseReturnTbl itemWise = itemWiseList.get(i);
					if (itemWise.getItemWiseReturnHeaderTbl() != null) {
						if (itemWise.getItemWiseReturnHeaderTbl()
								.getMasterVendorTbl() != null
								&& itemWise.getItemWiseReturnHeaderTbl()
										.getMasterVendorTbl().getVendorDesc() != null) {
							vendor = itemWise.getItemWiseReturnHeaderTbl()
									.getMasterVendorTbl().getVendorDesc();
						}
						if (itemWise.getItemWiseReturnHeaderTbl()
								.getDocumentDate() != null
								&& !itemWise.getItemWiseReturnHeaderTbl()
										.getDocumentDate().equals("")) {
							docDate = itemWise.getItemWiseReturnHeaderTbl()
									.getDocumentDate();
						}
						if (itemWise.getItemWiseReturnHeaderTbl()
								.getPostingDate() != null
								&& !itemWise.getItemWiseReturnHeaderTbl()
										.getPostingDate().equals("")) {
							postDate = itemWise.getItemWiseReturnHeaderTbl()
									.getPostingDate();
						}
						if (itemWise.getItemWiseReturnHeaderTbl()
								.getPaymentMode() != null
								&& !itemWise.getItemWiseReturnHeaderTbl()
										.getPaymentMode().equals("")) {
							paymentMode = itemWise.getItemWiseReturnHeaderTbl()
									.getPaymentMode();
						}
						if (itemWise.getItemWiseReturnHeaderTbl()
								.getReasonForReturn() != null
								&& !itemWise.getItemWiseReturnHeaderTbl()
										.getReasonForReturn().equals("")) {
							reason = itemWise.getItemWiseReturnHeaderTbl()
									.getReasonForReturn();
						}
						if (itemWise.getItemWiseReturnHeaderTbl()
								.getGeneratedBy() != null
								&& !itemWise.getItemWiseReturnHeaderTbl()
										.getGeneratedBy().equals("")) {
							genBy = itemWise.getItemWiseReturnHeaderTbl()
									.getGeneratedBy();
						}
						if (itemWise.getItemWiseReturnHeaderTbl().getTotalAmt() != null) {
							totalAmt = itemWise.getItemWiseReturnHeaderTbl()
									.getTotalAmt();
						}
						if (itemWise.getItemWiseReturnHeaderTbl()
								.getTotalVatAmt() != null) {
							totalVatAmt = itemWise.getItemWiseReturnHeaderTbl()
									.getTotalVatAmt();
						}
						if (itemWise.getItemWiseReturnHeaderTbl()
								.getTotalReturnAmount() != null) {
							totalReturnAmount = itemWise
									.getItemWiseReturnHeaderTbl()
									.getTotalReturnAmount();
						}
						if (itemWise.getItemWiseReturnHeaderTbl()
								.getGeneratedDate() != null
								&& !itemWise.getItemWiseReturnHeaderTbl()
										.getGeneratedDate().equals("")) {
						}
						if (itemWise.getItemWiseReturnHeaderTbl().getGstFlag() != null
								&& !itemWise.getItemWiseReturnHeaderTbl()
										.getGstFlag().equals("")) {
							flag = itemWise.getItemWiseReturnHeaderTbl()
									.getGstFlag().toString();
						}
						if (itemWise.getItemWiseReturnHeaderTbl()
								.getGstTotAmt() != null) {
							gstTotAmt = itemWise.getItemWiseReturnHeaderTbl()
									.getGstTotAmt();
						}
					}
					break;
				}
			} catch (Exception e) {
				util.printStackTraceMessage(e);
				log.error(e);
			}
			// pdf code
			com.lowagie.text.Document document = new com.lowagie.text.Document(
					PageSize.A4, 50, 50, 30, 30);
			String path = request.getRealPath("/");
			String str = path;
			str = str + "/Prints/GRReturn" + id + ".pdf";
			PdfWriter.getInstance(document, new FileOutputStream(str));
			document.open();

			// logo and address by Rahiman 
			 float[] widthsH={1f};
       	        PdfPTable tableH = new PdfPTable(widthsH);
       	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
       	        tableH.setWidthPercentage(105);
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

			Paragraph pa = new Paragraph(util.getHospitalFullName(),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 16, Font.BOLD,
							Color.BLACK));
			pa.setAlignment(Element.ALIGN_CENTER);

			Paragraph pa1 = new Paragraph(util.getStreetAddress(),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
							Font.NORMAL, Color.BLACK));
			pa1.setAlignment(Element.ALIGN_CENTER);

			Paragraph pa11 = new Paragraph(util.getMainAddress(),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
							Font.NORMAL, Color.BLACK));
			pa11.setAlignment(Element.ALIGN_CENTER);

			Paragraph pa12 = new Paragraph("CIN:" + util.getCinNo(),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
							Font.NORMAL, Color.BLACK));
			pa12.setAlignment(Element.ALIGN_CENTER);

			PdfPCell n1M1 = new PdfPCell();
			n1M1.setBorder(PdfPCell.NO_BORDER);
			n1M1.addElement(pa);
			n1M1.addElement(pa1);
			n1M1.addElement(pa11);
			n1M1.addElement(pa12);
			//tableH.addCell(n1M1);
			PdfPCell n11HHImg1 = new PdfPCell();
			n11HHImg1.setBorder(PdfPCell.NO_BORDER);
			tableH.addCell(n11HHImg1);
			document.add(tableH);

			String reportName = "Item Wise Goods Return";
			document.add(new Paragraph("\n"));
			Paragraph pForm3 = new Paragraph(reportName, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 12, Font.BOLD, Color.BLACK));
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm3);
			document.add(new Paragraph("\n"));

			// float[] widths1={0.25f,0.25f,0.25f,0.75f};
			float[] widths1 = { 0.25f, 0.25f, 0.25f, 0.55f };
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);

			Paragraph a1 = new Paragraph("Return Id  ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a2 = new Paragraph("" + ":" + " " + id,
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11,
							Font.NORMAL, Color.BLACK));
			Paragraph a3 = new Paragraph("Vendor ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a4 = new Paragraph("" + ":" + " " + vendor,
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11,
							Font.NORMAL, Color.BLACK));
			table1.addCell(a1);
			table1.addCell(a2);
			table1.addCell(a3);
			table1.addCell(a4);

			Paragraph a5 = new Paragraph("Document Date  ",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11, Font.BOLD,
							Color.BLACK));
			Paragraph a6 = new Paragraph("" + ":" + " " + sdf.format(docDate),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11,
							Font.NORMAL, Color.BLACK));
			Paragraph a7 = new Paragraph("Posting Date ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a8 = new Paragraph("" + ":" + " " + sdf.format(postDate),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11,
							Font.NORMAL, Color.BLACK));
			table1.addCell(a5);
			table1.addCell(a6);
			table1.addCell(a7);
			table1.addCell(a8);

			Paragraph a9 = new Paragraph("Payment Mode  ", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 11, Font.BOLD, Color.BLACK));
			Paragraph a10 = new Paragraph("" + ":" + " " + paymentMode,
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11,
							Font.NORMAL, Color.BLACK));
			Paragraph a11 = new Paragraph("Reason For Return",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11, Font.BOLD,
							Color.BLACK));
			Paragraph a12 = new Paragraph("" + ":" + " " + reason,
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 11,
							Font.NORMAL, Color.BLACK));
			table1.addCell(a9);
			table1.addCell(a10);
			table1.addCell(a11);
			table1.addCell(a12);

			document.add(table1);

			document.add(new Paragraph("\n"));
			PdfPTable table2 = null;
			PdfPTable tableEmpty = null;
			if (flag.equals("1")) {
				float[] widths111 = { 0.10f, 0.50f, 0.80f, 0.20f, 0.30f, 0.35f,
						0.30f, 0.20f, 0.20f, 0.20f, 0.20f, 0.20f, 0.20f, 0.30f,
						0.40f, 0.50f, 0.40f };
				float[] emptyWidths = { 0.10f, 0.50f, 0.80f, 0.20f, 0.30f,
						0.35f, 0.30f, 0.40f, 0.40f, 0.40f, 0.30f, 0.40f, 0.50f,
						0.40f };
				table2 = new PdfPTable(widths111);
				table2.setWidthPercentage(100);
				tableEmpty = new PdfPTable(emptyWidths);
				tableEmpty.setWidthPercentage(100);
			} else {
				float[] widths11 = { 0.10f, 0.50f, 0.80f, 0.20f, 0.30f, 0.35f,
						0.30f, 0.20f, 0.25f, 0.30f, 0.40f, 0.50f, 0.40f };
				table2 = new PdfPTable(widths11);
				table2.setWidthPercentage(100);
			}

			PdfPCell b1 = new PdfPCell(new Paragraph("S.No",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD,
							Color.BLACK)));
			PdfPCell b2 = new PdfPCell(new Paragraph("Mat Id",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD,
							Color.BLACK)));
			PdfPCell b3 = new PdfPCell(new Paragraph("Mat Desc",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD,
							Color.BLACK)));
			PdfPCell b4 = new PdfPCell(new Paragraph("Qty",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD,
							Color.BLACK)));
			PdfPCell b5 = new PdfPCell(new Paragraph("Return Qty",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD,
							Color.BLACK)));
			PdfPCell b6 = new PdfPCell(new Paragraph("Purchase Rate",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD,
							Color.BLACK)));
			PdfPCell b7 = new PdfPCell(new Paragraph("MRP",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD,
							Color.BLACK)));
			PdfPCell b10 = new PdfPCell(new Paragraph("Invoice No",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD,
							Color.BLACK)));
			PdfPCell b11 = new PdfPCell(new Paragraph("Batch No",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD,
							Color.BLACK)));
			PdfPCell b12 = new PdfPCell(new Paragraph("Store",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD,
							Color.BLACK)));
			PdfPCell b13 = new PdfPCell(new Paragraph("Expiry Date",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 8, Font.BOLD,
							Color.BLACK)));
			PdfPCell b8, b9, s12 = null, s13 = null, s14 = null, s15 = null;
			if (flag.equals("1")) {
				b8 = new PdfPCell(new Paragraph("%", FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				b9 = new PdfPCell(new Paragraph("Amt", FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				s12 = new PdfPCell(new Paragraph("(%)", FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				s13 = new PdfPCell(new Paragraph("Amt", FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				s14 = new PdfPCell(new Paragraph("(%)", FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				s15 = new PdfPCell(new Paragraph("Amt", FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 9, Font.BOLD, Color.BLACK)));
				b1.disableBorderSide(Rectangle.TOP);
				b2.disableBorderSide(Rectangle.TOP);
				b3.disableBorderSide(Rectangle.TOP);
				b4.disableBorderSide(Rectangle.TOP);
				b5.disableBorderSide(Rectangle.TOP);
				b6.disableBorderSide(Rectangle.TOP);
				b7.disableBorderSide(Rectangle.TOP);
				b10.disableBorderSide(Rectangle.TOP);
				b11.disableBorderSide(Rectangle.TOP);
				b12.disableBorderSide(Rectangle.TOP);
				b13.disableBorderSide(Rectangle.TOP);
			} else {
				b8 = new PdfPCell(new Paragraph("VAT Tax(%)",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
				b9 = new PdfPCell(new Paragraph("VAT Amount",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
								Font.BOLD, Color.BLACK)));
			}
			b1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			if (flag.equals("1")) {
				b8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				s12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				s13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				s14.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				s15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			} else {
				b8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				b9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			}
			b10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			table2.addCell(b1);
			table2.addCell(b2);
			table2.addCell(b3);
			table2.addCell(b4);
			table2.addCell(b5);
			table2.addCell(b6);
			table2.addCell(b7);
			if (flag.equals("1")) {
				table2.addCell(b8);
				table2.addCell(b9);
				table2.addCell(s12);
				table2.addCell(s13);
				table2.addCell(s14);
				table2.addCell(s15);
			} else {
				table2.addCell(b8);
				table2.addCell(b9);
			}
			table2.addCell(b10);
			table2.addCell(b11);
			table2.addCell(b12);
			table2.addCell(b13);

			if (itemWiseList != null && itemWiseList.size() > 0) {
				for (int i = 0; i < itemWiseList.size(); i++) {
					String matId = "";
					String matDesc = "";
					double qty = 0.00;
					double retQty = 0.00;
					double purcRate = 0.00;
					double mrp = 0.00;
					double vatPerc = 0.00;
					double vatAmt = 0.00;
					String invoiceNo = "";
					String batchNo = "";
					String storeDesc = "";
					Date expDate = null;
					double cgst = 0.0;
					double sgst = 0.0;
					double igst = 0.0;
					double cgstAmt = 0.0;
					double sgstAmt = 0.0;
					double igstAmt = 0.0;
					ItemWiseReturnTbl itemWise = itemWiseList.get(i);
					sNo = sNo + 1;
					PdfPCell e10 = new PdfPCell(new Paragraph("" + sNo,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
									Font.NORMAL, Color.BLACK)));
					// matId

					if (itemWise.getMsMatServiceHeaderSpTbl() != null
							&& itemWise.getMsMatServiceHeaderSpTbl()
									.getMaterialServiceSpId() != null) {
						matId = itemWise.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId();
					}
					PdfPCell e11 = new PdfPCell(new Paragraph("" + matId,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
									Font.NORMAL, Color.BLACK)));
					// matDesc
					if (itemWise.getMsMatServiceHeaderSpTbl() != null
							&& itemWise.getMsMatServiceHeaderSpTbl()
									.getMaterialDesc() != null) {
						matDesc = itemWise.getMsMatServiceHeaderSpTbl()
								.getMaterialDesc();
					}
					PdfPCell e12 = new PdfPCell(new Paragraph("" + matDesc,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
									Font.NORMAL, Color.BLACK)));
					// Quantity
					if (itemWise.getAcctualQty() != null) {
						qty = itemWise.getAcctualQty();
					}
					PdfPCell e13 = new PdfPCell(new Paragraph("" + qty,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
									Font.NORMAL, Color.BLACK)));
					// return Qty
					if (itemWise.getReturnedQty() != null) {
						retQty = itemWise.getReturnedQty();
					}
					PdfPCell e14 = new PdfPCell(new Paragraph("" + retQty,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
									Font.NORMAL, Color.BLACK)));
					// purcRate
					if (itemWise.getPurchaseRate() != null) {
						purcRate = itemWise.getPurchaseRate();
					}
					PdfPCell e15 = new PdfPCell(new Paragraph("" + purcRate,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
									Font.NORMAL, Color.BLACK)));
					// mrp
					if (itemWise.getMrp() != null) {
						mrp = itemWise.getMrp();
					}
					PdfPCell e16 = new PdfPCell(new Paragraph("" + mrp,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
									Font.NORMAL, Color.BLACK)));
					// vat tax %
					if (itemWise.getVatPerc() != null
							&& !itemWise.getVatPerc().equals("")) {
						vatPerc = itemWise.getVatPerc();
					}
					// PdfPCell e17 = new PdfPCell(new Paragraph(""+vatPerc
					// ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.NORMAL,Color.BLACK)));
					// vat amt
					if (itemWise.getVatAmount() != null
							&& !itemWise.getVatAmount().equals("")) {
						vatAmt = itemWise.getVatAmount();
					}
					// cgstId
					if (itemWise.getCgstTaxId() != null) {
						cgst = itemWise.getCgstTaxId().getTaxRate();
					}
					// sgstId
					if (itemWise.getSgstTaxId() != null) {
						sgst = itemWise.getSgstTaxId().getTaxRate();
					}
					// igstId
					if (itemWise.getIgstTaxId() != null) {
						igst = itemWise.getIgstTaxId().getTaxRate();
					}
					// cgst amt
					if (itemWise.getCgstItemAmt() != null
							&& !itemWise.getCgstItemAmt().equals("")) {
						cgstAmt = itemWise.getCgstItemAmt();
					}
					// sgst amt
					if (itemWise.getSgstItemAmt() != null
							&& !itemWise.getSgstItemAmt().equals("")) {
						sgstAmt = itemWise.getSgstItemAmt();
					}
					// igst amt
					if (itemWise.getIgstItemAmt() != null
							&& !itemWise.getIgstItemAmt().equals("")) {
						igstAmt = itemWise.getIgstItemAmt();
					}
					PdfPCell e17, e18, s18 = null, s19 = null, s20 = null, s17 = null;
					if (flag.equals("1")) {
						e17 = new PdfPCell(new Paragraph("" + cgst,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						e18 = new PdfPCell(new Paragraph("" + cgstAmt,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						s17 = new PdfPCell(new Paragraph("" + sgst,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						s18 = new PdfPCell(new Paragraph("" + sgstAmt,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						s19 = new PdfPCell(new Paragraph("" + igst,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						s20 = new PdfPCell(new Paragraph("" + igstAmt,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
					} else {
						e17 = new PdfPCell(new Paragraph("" + vatPerc,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
						e18 = new PdfPCell(new Paragraph("" + vatAmt,
								FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
										Font.NORMAL, Color.BLACK)));
					}

					// invoice no
					if (itemWise.getInvoiceNo() != null
							&& !itemWise.getInvoiceNo().equals("")) {
						invoiceNo = itemWise.getInvoiceNo();
					}
					PdfPCell e19 = new PdfPCell(new Paragraph("" + invoiceNo,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
									Font.NORMAL, Color.BLACK)));
					// Batch No
					if (itemWise.getBatchNo() != null
							&& !itemWise.getBatchNo().equals("")) {
						batchNo = itemWise.getBatchNo();
					}
					PdfPCell e20 = new PdfPCell(new Paragraph("" + batchNo,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
									Font.NORMAL, Color.BLACK)));

					// storeDesc
					if (itemWise.getMasterStoreTbl() != null
							&& itemWise.getMasterStoreTbl().getStoreDesc() != null
							&& !itemWise.getMasterStoreTbl().getStoreDesc()
									.equals("")) {
						storeDesc = itemWise.getMasterStoreTbl().getStoreDesc();
					}
					PdfPCell e21 = new PdfPCell(new Paragraph("" + storeDesc,
							FontFactory.getFont(FontFactory.TIMES_ROMAN, 8,
									Font.NORMAL, Color.BLACK)));
					// expiry date
					if (itemWise.getExpiryDate() != null
							&& !itemWise.getExpiryDate().equals("")) {
						expDate = itemWise.getExpiryDate();
					}
					PdfPCell e22 = new PdfPCell(new Paragraph(""
							+ sdf.format(expDate), FontFactory.getFont(
							FontFactory.TIMES_ROMAN, 8, Font.NORMAL,
							Color.BLACK)));

					e10.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e12.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e13.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e14.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					e15.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e16.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					if (flag.equals("1")) {
						e17.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e18.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						s17.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						s18.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						s19.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e20.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					} else {
						e17.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
						e18.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					}
					e19.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e20.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e21.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					e22.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);

					table2.addCell(e10);
					table2.addCell(e11);
					table2.addCell(e12);
					table2.addCell(e13);
					table2.addCell(e14);
					table2.addCell(e15);
					table2.addCell(e16);
					if (flag.equals("1")) {
						table2.addCell(e17);
						table2.addCell(e18);
						table2.addCell(s17);
						table2.addCell(s18);
						table2.addCell(s19);
						table2.addCell(s20);
					} else {
						table2.addCell(e17);
						table2.addCell(e18);
					}
					table2.addCell(e19);
					table2.addCell(e20);
					table2.addCell(e21);
					table2.addCell(e22);

				}
			}
			if (flag.equals("1")) {
				PdfPCell d1 = new PdfPCell(new Paragraph(" ",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
								Font.BOLD, Color.BLACK)));
				PdfPCell cg = new PdfPCell(new Paragraph("CGST",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
								Font.BOLD, Color.BLACK)));
				PdfPCell sg = new PdfPCell(new Paragraph("SGST",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
								Font.BOLD, Color.BLACK)));
				PdfPCell ig = new PdfPCell(new Paragraph("IGST",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 9,
								Font.BOLD, Color.BLACK)));
				d1.disableBorderSide(Rectangle.BOTTOM);
				cg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				sg.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				ig.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(cg);
				tableEmpty.addCell(sg);
				tableEmpty.addCell(ig);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);
				tableEmpty.addCell(d1);

				document.add(tableEmpty);
			}
			document.add(table2);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));

			float[] widthsDR11 = { 0.40f, 0.30f, 0.15f };
			PdfPTable table21 = new PdfPTable(widthsDR11);
			table21.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table21.setWidthPercentage(100);
			Paragraph r1 = new Paragraph("", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 10, Font.BOLD, Color.BLACK));
			Paragraph r2 = new Paragraph("Total Amount(Rs)",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK));
			Paragraph r3 = new Paragraph("" + df.format(totalAmt),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK));

			table21.addCell(r1);
			table21.addCell(r2);
			table21.addCell(r3);

			if (flag.equals("1")) {
				Paragraph r11 = new Paragraph("", FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 10, Font.BOLD, Color.BLACK));
				Paragraph r21 = new Paragraph("Total GST AMount(Rs)",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.BOLD, Color.BLACK));
				Paragraph r31 = new Paragraph("" + df.format(gstTotAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.BOLD, Color.BLACK));

				table21.addCell(r11);
				table21.addCell(r21);
				table21.addCell(r31);

			} else {
				Paragraph r11 = new Paragraph("", FontFactory.getFont(
						FontFactory.TIMES_ROMAN, 10, Font.BOLD, Color.BLACK));
				Paragraph r21 = new Paragraph("Total VAT AMount(Rs)",
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.BOLD, Color.BLACK));
				Paragraph r31 = new Paragraph("" + df.format(totalVatAmt),
						FontFactory.getFont(FontFactory.TIMES_ROMAN, 10,
								Font.BOLD, Color.BLACK));

				table21.addCell(r11);
				table21.addCell(r21);
				table21.addCell(r31);

			}

			Paragraph r22 = new Paragraph("", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 10, Font.BOLD, Color.BLACK));
			Paragraph r23 = new Paragraph("Total Returned Amount(Rs)",
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK));
			Paragraph r24 = new Paragraph("" + df.format(totalReturnAmount),
					FontFactory.getFont(FontFactory.TIMES_ROMAN, 10, Font.BOLD,
							Color.BLACK));

			table21.addCell(r22);
			table21.addCell(r23);
			table21.addCell(r24);

			document.add(table21);

			document.add(new Paragraph("\n"));
			float[] widthsDR12 = { 0.40f, 0.30f, 0.15f };
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			Paragraph r33 = new Paragraph("", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK));
			Paragraph r34 = new Paragraph("", FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK));
			Paragraph r35 = new Paragraph("" + genBy, FontFactory.getFont(
					FontFactory.TIMES_ROMAN, 10, Font.NORMAL, Color.BLACK));
			table22.addCell(r33);
			table22.addCell(r34);
			table22.addCell(r35);
			document.add(table22);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.close();
		} catch (Exception e) {
			util.printStackTraceMessage(e);
			log.error(e);
		} finally {
			if (session.isOpen()) {
				itemWiseList.clear();
				session.close();
			}
		}
		return id;
	}

	public EntityWithPageCount searchSFS(Integer storeId, Long pageNo,
			int pageSize, String searchString, int sortColumn,
			String sortDirection, String count) {
		List<Object[]> screeningList = null;
		boolean firstClause = true;
		int size = 0;

		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			// For this We are using function If any change u want jst contact
			// DB Person
			StringBuffer queryBuf = new StringBuffer(
					"select MAT_DOC_ID, MAT_ID, MAT_DESC, QUANTITY, BATCH_NO, EXP_DATE, STORE_DESC, PRICE, MRP, TAX_ID, TAX_AMOUNT from table(item_wise_vendor_return_report('"
							+ storeId + "')) ");
			queryBuf.append(" tab (MAT_DOC_ID, MAT_ID, MAT_DESC, QUANTITY, BATCH_NO, EXP_DATE, STORE_DESC, PRICE, MRP,TAX_ID, TAX_AMOUNT  ) ");

			if (searchString != null && !searchString.equals("")) {
				queryBuf.append(firstClause ? " where " : " and ");
				queryBuf.append(" ( (UPPER(MAT_ID) like '%" + searchString
						+ "%') or (UPPER(MAT_DESC) like '%" + searchString
						+ "%') or   (UPPER(BATCH_NO) like '%" + searchString
						+ "%')  ) ");
			}
			switch (sortColumn) {
			case 0:
				queryBuf.append(" order by MAT_DOC_ID " + sortDirection + "");
				break;
			case 1:
				queryBuf.append(" order by MAT_ID " + sortDirection + "");
				break;
			case 2:
				queryBuf.append(" order by MAT_DESC " + sortDirection + "");
				break;
			case 4:
				queryBuf.append(" order by QUANTITY " + sortDirection + "");
				break;
			case 5:
				queryBuf.append(" order by BATCH_NO " + sortDirection + "");
				break;
			case 6:
				queryBuf.append(" order by EXP_DATE " + sortDirection + "");
				break;
			case 7:
				queryBuf.append(" order by STORE_DESC " + sortDirection + "");
				break;
			case 8:
				queryBuf.append(" order by PRICE " + sortDirection + "");
				break;
			case 9:
				queryBuf.append(" order by MRP " + sortDirection + "");
				break;
			}
			StringBuffer queryBuf1 = new StringBuffer(
					"select count(MAT_ID) from table(item_wise_vendor_return_report('"
							+ storeId + "'))");
			queryBuf1.append(" tab (MAT_DOC_ID, MAT_ID, MAT_DESC, QUANTITY, BATCH_NO, EXP_DATE, STORE_DESC, PRICE, MRP, TAX_ID, TAX_AMOUNT) ");
			
			if (searchString != null && !searchString.equals("")) {
				queryBuf1.append(firstClause ? " where " : " and ");
				queryBuf1.append(" ( (UPPER(MAT_ID) like '%" + searchString
						+ "%') or (UPPER(MAT_DESC) like '%" + searchString
						+ "%') or   (UPPER(BATCH_NO) like '%" + searchString
						+ "%')  ) ");
			}
			Query query = session.createSQLQuery(queryBuf1.toString());
			BigDecimal listSize = (BigDecimal) query.uniqueResult();
			if (listSize != null) {
				size = listSize.intValue();
			}
			Query qry = session.createSQLQuery(queryBuf.toString())
					.setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			screeningList = (List<Object[]>) qry.list();
			session.getTransaction().commit();

		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error(e);
			e.printStackTrace();
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(screeningList, size);
	}

	/* -------Start of GRN Update by Varshini ------- */

	public GoodsReceiveHeaderTbl searchGoodsReceiveHeader(String grnId) {
		GoodsReceiveHeaderTbl bean = new GoodsReceiveHeaderTbl();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			bean = (GoodsReceiveHeaderTbl) session.createQuery(
					"from GoodsReceiveHeaderTbl g where g.materialDocumentId='"
							+ grnId + "'").uniqueResult();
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

	public ArrayList searchGoodsReceiveItemList(String grnId) {
		ArrayList list = new ArrayList();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list = (ArrayList) session
					.createQuery(
							"from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId='"
									+ grnId
									+ "' order by  g.msMatServiceHeaderSpTbl.materialServiceSpId, g.lineItemNo")
					.list();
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

	
	public EntityWithPageCount searchGoods(Long pageNo, int pageSize,
			String searchString, int sortColumn, String sortDirection,
			String count) {
		List<GoodsReceiveHeaderTbl> grnList = null;
		Long rowCount = 0L;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String query = " from GoodsReceiveHeaderTbl g where  g.disApprovalFlag!=1 and g.transactionId not in ('WithOutPO','ExcelUpload') ";
			if (searchString != null && !searchString.equals("")) {
				query = query + " and  ((UPPER(g.materialDocumentId) like '%"
						+ searchString + "%')  or  (UPPER(g.challanNo) like '%"
						+ searchString + "%')) ";
				query = query + "order by g.generatedTime desc";
			}
			switch (sortColumn) {
			case 0:
				String sortD = sortDirection.equals("asc") ? "desc" : "asc";
				query = query + " order by g.materialDocumentId " + sortD + "";
				break;
			case 1:
				query = query + " order by g.generatedDate " + sortDirection
						+ "";
				break;
			case 2:
				query = query + " order by g.challanNo " + sortDirection + "";
				break;

			}

			String query1 = "select  count(grh.materialDocumentId) from GoodsReceiveHeaderTbl grh where  grh.disApprovalFlag!=1 and grh.approvalFlag!=1 ";
			if (searchString != null && !searchString.equals("")) {
				query1 = query1
						+ " and  ((UPPER(grh.materialDocumentId) like '%"
						+ searchString
						+ "%')  or  (UPPER(grh.challanNo) like '%"
						+ searchString + "%')  )";
				query = query + "order by g.generatedTime desc";
			}

			rowCount = (Long) session.createQuery(query1).uniqueResult();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			grnList = (List<GoodsReceiveHeaderTbl>) qry.list();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(grnList, rowCount.intValue());
	}

	public boolean inventoryUpdate(String materialId, String batchNo,
			String expDate, Double mrp, Double origMrp, String origBatchNo,
			String origExpDate) {
		Session session = null;
		int i = 0;
		boolean flag = false;

		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String sql = " update InventoryBatchTbl i set i.batchNo='"
					+ batchNo
					+ "' , i.mrp='"
					+ mrp
					+ "', i.expDate='"
					+ expDate
					+ "'  where  i.msMatServiceHeaderSpTbl.materialServiceSpId='"
					+ materialId + "' and i.mrp='" + origMrp
					+ "' and i.batchNo='" + origBatchNo + "' and i.expDate='"
					+ origExpDate + "'";
			Query qry = session.createQuery(sql);
			i = qry.executeUpdate();
			if (i > 0) {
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

	// End of GRN update
	// for goods approval by ramu
	public ArrayList searchGoodsApprovalWL(Date fromDate, Date toDate) {
		ArrayList list = new ArrayList();
		SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
		Session session = HibernateUtil.getSessionFactory().openSession();
		Date tDate = null;
		try {
			if (fromDate != null && !fromDate.equals("") && toDate != null
					&& !toDate.equals("")) {
				Calendar cal2 = Calendar.getInstance();
				cal2.setTime(toDate);
				cal2.add(Calendar.DAY_OF_YEAR, 1);
				tDate = cal2.getTime();
			}
			StringBuffer queryBuf = new StringBuffer(
					"select g.materialDocumentId,"
							+ "g.documentId,"
							+ "(select p.purchaseOrderTbl.masterVendorTbl.vendorDesc from  PurchaseOrderItemTbl p where p.purchaseOrderTbl.poId=g.documentId group by p.purchaseOrderTbl.masterVendorTbl.vendorDesc),"
							+ "(select p.masterStoreTbl.storeDesc from  PurchaseOrderItemTbl p where p.purchaseOrderTbl.poId=g.documentId group by p.masterStoreTbl.storeDesc),"
							+ "g.challanNo,g.netAmt,g.generatedBy,g.generatedTime from GoodsReceiveHeaderTbl g where ");
			
			
			if (fromDate != null && !fromDate.equals("") && toDate != null
					&& !toDate.equals("")) {
				queryBuf.append("  g.generatedDate >= '" + sdf.format(fromDate)
						+ "' and g.generatedDate <= '" + sdf.format(tDate)
						+ "'");
			}
			queryBuf.append(" order by g.materialDocumentId desc");

			Query qry = session.createQuery(queryBuf.toString());
			list = (ArrayList) qry.list();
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
	
	/*public EntityWithPageCount searchGoodsApprovalWL(Date fromDate,
			Date toDate, Long pageNo, Integer storeId, int pageSize,
			String searchString, int sortColumn, String sortDirection,
			String count) {
		SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
		ArrayList epdListList = null;
		ArrayList finalList = new ArrayList();;
		List<String> searchStrings = new ArrayList();
		if(searchString != null){
			if(sortColumn != 9){
				String[] searchValues = searchString.split("@");
				if(searchValues.length >0 ){
					for(String searchValue: searchValues){
						if(!"".equalsIgnoreCase(searchValue) && !searchStrings.contains(searchValue)){
							searchStrings.add(searchValue);
						}	
					}
					
				}else{
					searchStrings.add(searchString);
				}
			}else{
				searchStrings.add(searchString);
			}
			
			
		}
		if(searchStrings.size() == 0){
			searchStrings.add("");
		}
		
		for(String seaarchValue: searchStrings){
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				
				session.beginTransaction();
				StringBuffer queryBuf = new StringBuffer(
//						"select g.materialDocumentId,"
//								+ "g.documentId,g.masterVendorTbl.vendorDesc,"
//								//+ "(select g.masterVendorTbl.vendorDesc from  PurchaseOrderItemTbl p where p.purchaseOrderTbl.poId=g.documentId group by g.masterVendorTbl.vendorDesc),"
//								+ "(select p.masterStoreTbl.storeDesc from  PurchaseOrderItemTbl p where p.purchaseOrderTbl.poId=g.documentId group by p.masterStoreTbl.storeDesc),"
//								+ "g.challanNo,g.netAmt,g.generatedBy,g.generatedTime,g.invoiceDate from GoodsReceiveHeaderTbl g where (g.approvalFlag!=1 or g.approvalFlag is null) and (g.disApprovalFlag!=1 or g.disApprovalFlag is null) and g.transactionId is not null");
						"  SELECT distinct " + 
						"  g.materialDocumentId," + 
						"  g.documentId," + 
						"  g.masterVendorTbl.vendorDesc," + 
						"  grit.masterStoreTbl.storeDesc," + 
						"  g.challanNo, " + 
						"  g.netAmt," + 
						"  g.generatedBy," + 
						"  g.generatedTime" + 
						"  FROM " + 
						"  GoodsReceiveHeaderTbl g," + 
						"  GoodsReceiveItemTbl grit," +
						"  MasterVendorTbl mvt " + 
						"  WHERE " + 
						"  grit.goodsReceiveHeaderTbl.materialDocumentId = g.materialDocumentId " + 
						//"  and grit.masterStoreTbl.storeId =g.masterVendorTbl.masterStoreTbl.storeId "+
						"  and g.masterVendorTbl.vendorId=mvt.vendorId "+
						"  and (g.approvalFlag!=1 or g.approvalFlag is null) and (g.disApprovalFlag!=1 or g.disApprovalFlag is null) and g.transactionId is not null");
				if (fromDate != null && !fromDate.equals("") && toDate != null
						&& !toDate.equals("")) {
					queryBuf = queryBuf.append(" and " + util.getDateFunction()
							+ "(g.generatedDate) between '" + sdf.format(fromDate)
							+ "' and '" + sdf.format(toDate) + "' ");
				}
//				if (storeId != null && !storeId.equals("")) {
//					queryBuf = queryBuf
//							.append(" and '"
//									+ storeId
//									+ "' in (select masterStoreTbl.storeId from GoodsReceiveItemTbl where goodsReceiveHeaderTbl.materialDocumentId=g.materialDocumentId	group by masterStoreTbl.storeId)");
//				}
				if (seaarchValue != null && !seaarchValue.equals("")) {
					String generatedTime = "";
					String netAmount = "";
					try{
						seaarchValue = seaarchValue.replace("\\","");
						double netAmount1  = Double.parseDouble(seaarchValue);
						netAmount = String.valueOf(netAmount1);
					}catch(Exception ex){
						 System.out.println(ex);
					}
					try{					
						SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss.SSS");
						System.out.println("===>!!"+ sdf1.parse(seaarchValue));
						SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
						generatedTime = sdf2.format(sdf1.parse(seaarchValue));
					 }catch(Exception ex){
						 System.out.println(ex);
					 }
					if(sortColumn !=9){
						queryBuf = queryBuf
								.append(" and ((UPPER(g.materialDocumentId) like '%"
										+ seaarchValue
										+ "%') or  (UPPER(g.documentId) like '%"
										+ seaarchValue
										+ "%') or  g.generatedBy like '%"
										+ seaarchValue
										+ "%' or  g.netAmt='"
										+ netAmount
										+ "' or  (g.masterVendorTbl.vendorDesc like '%"
										+ seaarchValue
										+ "%') or  g.generatedTime='"
										+ generatedTime
										+ "'  or g.challanNo = '"
										+ seaarchValue + "'))");
					}else{
						String[] multiColumns = seaarchValue.split("@");
						seaarchValue = multiColumns[2];
						
						try{
							seaarchValue = seaarchValue.replace("\\","");
							double netAmount1  = Double.parseDouble(seaarchValue);
							netAmount = String.valueOf(netAmount1);
						}catch(Exception ex){
							 System.out.println(ex);
						}
						try{					
							SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss.SSS");
							SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
							generatedTime = sdf2.format(sdf1.parse(seaarchValue));
						 }catch(Exception ex){
							 System.out.println(ex);
						 }
						queryBuf = queryBuf
								.append(" and ((UPPER(g.materialDocumentId) like '%"
										+ seaarchValue
										+ "%') or  (UPPER(g.documentId) like '%"
										+ seaarchValue
										+ "%') or  ((g.generatedBy like '%"
										+ multiColumns[2]
										+ "%' and (UPPER(g.masterVendorTbl.vendorDesc) like '%"
										+ multiColumns[1]
										+ "%'))) or  ((g.masterVendorTbl.vendorDesc like '%"
										+ multiColumns[1]
										+ "%') and g.netAmt='"
										+ netAmount
										+ "') or  ((g.masterVendorTbl.vendorDesc like '%"
										+ multiColumns[1]
										+ "%') and g.generatedTime='"
										+ generatedTime
										+ "')  or ((g.masterVendorTbl.vendorDesc like '%"
										+ multiColumns[1]
										+ "%') and g.challanNo = '"
										+ multiColumns[2] + "'))");
					}
					
				}
				String query = queryBuf.toString();
				switch (sortColumn) {
				case 0:
					String sortD = sortDirection.equals("asc") ? "desc" : "asc";
					query = query + " order by g.materialDocumentId " + sortD + "";
					break;
				
				case 1:
					query = query + " order by g.documentId " + sortDirection + "";
					break;
				case 2:
					query = query + " order by g.masterVendorTbl.vendorDesc " + sortDirection + "";
					break;
				case 3:
					query = query + " order by grit.masterStoreTbl.storeDesc " + sortDirection + "";
					break;
				case 4:
					query = query + " order by g.challanNo " + sortDirection + "";
					break;
				case 5:
					query = query + " order by g.netAmt " + sortDirection + "";
					break;
				case 6:
					query = query + " order by g.generatedTime " + sortDirection+ "";
					break;
				case 7:
					query = query + " order by g.generatedBy " + sortDirection + "";
					break;
				}
			
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				epdListList = (ArrayList) qry.list();
				
				Iterator it = epdListList.iterator();
				while (it.hasNext()) {
					GoodsReceiveHeaderTbl grht = null;
					Object[] obj = (Object[]) it.next();
					if (obj != null) {
						grht = new GoodsReceiveHeaderTbl();
						// Material document id
						if (obj.length > 0 && obj[0] != null) {
							grht.setMaterialDocumentId(obj[0].toString());
						}
						if (obj.length > 1 && obj[1] != null) {
							grht.setDocumentId(obj[1].toString());
						}
						if (obj.length > 2 && obj[2] != null) {
							grht.setVendorDesc(obj[2].toString());
						}
						if (obj.length > 3 && obj[3] != null) {
							grht.setStoreDesc(obj[3].toString());
						}
						if (obj.length > 4 && obj[4] != null) {
							grht.setChallanNo(obj[4].toString());
						}
						if (obj.length > 5 && obj[5] != null) {
							grht.setNetAmt((Double) obj[5]);
						}
						if (obj.length > 6 && obj[6] != null) {
							grht.setGeneratedBy(obj[6].toString());
						}
						if (obj.length > 7 && obj[7] != null) {
							grht.setGeneratedTime((Date) obj[7]);
						}
						if (obj.length > 8 && obj[8] != null) {
							grht.setInvoiceDate((Date) obj[8]);
						}
						finalList.add(grht);
					}
				}
				epdListList.clear();
			} catch (Exception e) {
				e.printStackTrace();
				log.error(e);
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			
		}
		
		return new EntityWithPageCount(finalList, finalList.size());
	}*/

	public EntityWithPageCount searchGoodsApprovalWL(Date fromDate,
			Date toDate, Long pageNo, Integer storeId, int pageSize,
			String searchString, int sortColumn, String sortDirection,
			String count) {
		SimpleDateFormat sdf = new SimpleDateFormat(util.getDateFormat());
		ArrayList epdListList = null;
		ArrayList finalList = new ArrayList();;
		List<String> searchStrings = new ArrayList();
		if(searchString != null){
			if(sortColumn != 9){
				String[] searchValues = searchString.split("@");
				if(searchValues.length >0 ){
					for(String searchValue: searchValues){
						if(!"".equalsIgnoreCase(searchValue) && !searchStrings.contains(searchValue)){
							searchStrings.add(searchValue);
						}	
					}
					
				}else{
					searchStrings.add(searchString);
				}
			}else{
				searchStrings.add(searchString);
			}
			
			
		}
		if(searchStrings.size() == 0){
			searchStrings.add("");
		}
		
		for(String seaarchValue: searchStrings){
			Session session = HibernateUtil.getSessionFactory().openSession();
			try {
				
				session.beginTransaction();
				StringBuffer queryBuf = new StringBuffer(
						"select g.materialDocumentId,"
								+ "g.documentId,g.masterVendorTbl.vendorDesc,"
								//+ "(select g.masterVendorTbl.vendorDesc from  PurchaseOrderItemTbl p where p.purchaseOrderTbl.poId=g.documentId group by g.masterVendorTbl.vendorDesc),"
								+ "(select p.masterStoreTbl.storeDesc from  PurchaseOrderItemTbl p where p.purchaseOrderTbl.poId=g.documentId group by p.masterStoreTbl.storeDesc),"
								+ "g.challanNo,g.netAmt,g.generatedBy,g.generatedTime from GoodsReceiveHeaderTbl g where (g.approvalFlag!=1 or g.approvalFlag is null) and (g.disApprovalFlag!=1 or g.disApprovalFlag is null) and g.transactionId is not null");
				if (fromDate != null && !fromDate.equals("") && toDate != null
						&& !toDate.equals("")) {
					queryBuf = queryBuf.append(" and " + util.getDateFunction()
							+ "(g.generatedDate) between '" + sdf.format(fromDate)
							+ "' and '" + sdf.format(toDate) + "' ");
				}
				/*if (storeId != null && !storeId.equals("")) {
					queryBuf = queryBuf
							.append(" and '"
									+ storeId
									+ "' in (select masterStoreTbl.storeId from GoodsReceiveItemTbl where goodsReceiveHeaderTbl.materialDocumentId=g.materialDocumentId	group by masterStoreTbl.storeId)");
				}*/
				if (seaarchValue != null && !seaarchValue.equals("")) {
					String generatedTime = "";
					String netAmount = "";
					try{
						seaarchValue = seaarchValue.replace("\\","");
						double netAmount1  = Double.parseDouble(seaarchValue);
						netAmount = String.valueOf(netAmount1);
					}catch(Exception ex){
						 System.out.println(ex);
					}
					try{					
						SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss.SSS");
						System.out.println("===>!!"+ sdf1.parse(seaarchValue));
						SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
						generatedTime = sdf2.format(sdf1.parse(seaarchValue));
					 }catch(Exception ex){
						 System.out.println(ex);
					 }
					if(sortColumn !=9){
						queryBuf = queryBuf
								.append(" and ((UPPER(g.materialDocumentId) like '%"
										+ seaarchValue
										+ "%') or  (UPPER(g.documentId) like '%"
										+ seaarchValue
										+ "%') or  g.generatedBy like '%"
										+ seaarchValue
										+ "%' or  g.netAmt='"
										+ netAmount
										+ "' or  (g.masterVendorTbl.vendorDesc like '%"
										+ seaarchValue
										+ "%') or  g.generatedTime='"
										+ generatedTime
										+ "'  or g.challanNo = '"
										+ seaarchValue + "'))");
					}else{
						String[] multiColumns = seaarchValue.split("@");
						seaarchValue = multiColumns[2];
						
						try{
							seaarchValue = seaarchValue.replace("\\","");
							double netAmount1  = Double.parseDouble(seaarchValue);
							netAmount = String.valueOf(netAmount1);
						}catch(Exception ex){
							 System.out.println(ex);
						}
						try{					
							SimpleDateFormat sdf1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss.SSS");
							SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
							generatedTime = sdf2.format(sdf1.parse(seaarchValue));
						 }catch(Exception ex){
							 System.out.println(ex);
						 }
						queryBuf = queryBuf
								.append(" and ((UPPER(g.materialDocumentId) like '%"
										+ seaarchValue
										+ "%') or  (UPPER(g.documentId) like '%"
										+ seaarchValue
										+ "%') or  ((g.generatedBy like '%"
										+ multiColumns[2]
										+ "%' and (UPPER(g.masterVendorTbl.vendorDesc) like '%"
										+ multiColumns[1]
										+ "%'))) or  ((g.masterVendorTbl.vendorDesc like '%"
										+ multiColumns[1]
										+ "%') and g.netAmt='"
										+ netAmount
										+ "') or  ((g.masterVendorTbl.vendorDesc like '%"
										+ multiColumns[1]
										+ "%') and g.generatedTime='"
										+ generatedTime
										+ "')  or ((g.masterVendorTbl.vendorDesc like '%"
										+ multiColumns[1]
										+ "%') and g.challanNo = '"
										+ multiColumns[2] + "'))");
					}
					
				}
				String query = queryBuf.toString();
				switch (sortColumn) {
				case 0:
					String sortD = sortDirection.equals("asc") ? "desc" : "asc";
					query = query + " order by g.materialDocumentId " + sortD + "";
					break;
				case 1:
					query = query + " order by g.documentId " + sortDirection + "";
					break;
				case 2:
					query = query + " order by g.challanNo " + sortDirection + "";
					break;
				case 3:
					query = query + " order by g.netAmt " + sortDirection + "";
					break;
				case 4:
					query = query + " order by g.generatedTime " + sortDirection
							+ "";
					break;
				case 5:
					query = query + " order by g.generatedBy " + sortDirection + "";
					break;
				}
				Query qry = session.createQuery(query).setMaxResults(pageSize);
				qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
				epdListList = (ArrayList) qry.list();
				
				Iterator it = epdListList.iterator();
				while (it.hasNext()) {
					GoodsReceiveHeaderTbl grht = null;
					Object[] obj = (Object[]) it.next();
					if (obj != null) {
						grht = new GoodsReceiveHeaderTbl();
						// Material document id
						if (obj.length > 0 && obj[0] != null) {
							grht.setMaterialDocumentId(obj[0].toString());
						}
						if (obj.length > 1 && obj[1] != null) {
							grht.setDocumentId(obj[1].toString());
						}
						if (obj.length > 2 && obj[2] != null) {
							grht.setVendorDesc(obj[2].toString());
						}
						if (obj.length > 3 && obj[3] != null) {
							grht.setStoreDesc(obj[3].toString());
						}
						if (obj.length > 4 && obj[4] != null) {
							grht.setChallanNo(obj[4].toString());
						}
						if (obj.length > 5 && obj[5] != null) {
							grht.setNetAmt((Double) obj[5]);
						}
						if (obj.length > 6 && obj[6] != null) {
							grht.setGeneratedBy(obj[6].toString());
						}
						if (obj.length > 7 && obj[7] != null) {
							grht.setGeneratedTime((Date) obj[7]);
						}
						finalList.add(grht);
					}
				}
				epdListList.clear();
			} catch (Exception e) {
				e.printStackTrace();
				log.error(e);
			} finally {
				if (session.isOpen()) {
					session.close();
				}
			}
			
		}
		
		return new EntityWithPageCount(finalList, finalList.size());
	}

	// displayGRN
	public ArrayList displayGRN(String grnId) {
		Session session = null;
		ArrayList list1 = null;
		ArrayList list = new ArrayList();
		GoodsInventoryReceivedInputVO bean1 = null;
		try {
			session = HibernateUtil.getSessionFactory().openSession();
			session.beginTransaction();
			String hql = " from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId='"
					+ grnId
					+ "' order by  g.msMatServiceHeaderSpTbl.materialServiceSpId, g.lineItemNo ";
			list1 = (ArrayList) session.createQuery(hql).list();
			if (list1 != null & list1.size() > 0) {
				Iterator it = list1.iterator();
				while (it.hasNext()) {
					GoodsReceiveItemTbl grit = (GoodsReceiveItemTbl) it.next();
					bean1 = new GoodsInventoryReceivedInputVO();
					if (grit.getGoodsReceiveHeaderTbl() != null) {
						bean1.setGrnId(grit.getGoodsReceiveHeaderTbl()
								.getMaterialDocumentId());
						if (grit.getGoodsReceiveHeaderTbl()
								.getMasterVendorTbl() != null) {
							bean1.setVendor(grit.getGoodsReceiveHeaderTbl()
									.getMasterVendorTbl().getVendorDesc());
							bean1.setVendorid(grit.getGoodsReceiveHeaderTbl()
									.getMasterVendorTbl().getVendorId());
						}
						bean1.setRefDocumentId(grit.getGoodsReceiveHeaderTbl()
								.getRefDocType());
						if (grit.getGoodsReceiveHeaderTbl()
								.getMasterMovementTypeTbl() != null) {
							bean1.setMovementTypeId(grit.getGoodsReceiveHeaderTbl()
									.getMasterMovementTypeTbl()
									.getMovementTypeId().toString());
						}
						if(grit.getGoodsReceiveHeaderTbl().getTransactionId()!=null) {
							bean1.setTransaction(grit.getGoodsReceiveHeaderTbl().getTransactionId());
						}
						bean1.setDocumentDate(grit.getGoodsReceiveHeaderTbl()
								.getDocumentDate());
						bean1.setInvoiceNo(grit.getGoodsReceiveHeaderTbl()
								.getChallanNo());
						bean1.setRemarks(grit.getGoodsReceiveHeaderTbl()
								.getRemarks());
						bean1.setModeOfPayment(grit.getGoodsReceiveHeaderTbl()
								.getPaymentMode());
						bean1.setGeneratedBy(grit.getGoodsReceiveHeaderTbl()
								.getGeneratedBy());
						bean1.setGeneratedDate(grit.getGoodsReceiveHeaderTbl()
								.getGeneratedDate());
						bean1.setGeneratedTime(grit.getGoodsReceiveHeaderTbl()
								.getGeneratedTime());
						bean1.setInvoiceDate(util.convertDateFormat(grit.getGoodsReceiveHeaderTbl().getInvoiceDate()));//added by sai priya
					}
					bean1.setLineId(grit.getLineItemNo());
					if (grit.getMsMatServiceHeaderSpTbl() != null) {
						bean1.setMaterialId(grit.getMsMatServiceHeaderSpTbl()
								.getMaterialServiceSpId() + "");
						bean1.setMaterialDesc(grit.getMsMatServiceHeaderSpTbl()
								.getMaterialDesc());
						if (grit.getMsMatServiceHeaderSpTbl()
								.getMasterProfitCenterTbl() != null) {
							bean1.setProfitCenter(grit
									.getMsMatServiceHeaderSpTbl()
									.getMasterProfitCenterTbl()
									.getProfitCenterId()
									+ "");
							bean1.setProfitCenterDesc(grit
									.getMsMatServiceHeaderSpTbl()
									.getMasterProfitCenterTbl()
									.getProfitCenterLongDesc()
									+ "");
						}
						if (grit.getMsMatServiceHeaderSpTbl()
								.getMasterValuationClassTbl() != null) {
							bean1.setValuationClassId(grit
									.getMsMatServiceHeaderSpTbl()
									.getMasterValuationClassTbl()
									.getValuationClassId());
						}
					}
					if (grit.getMasterUomTbl() != null) {
						bean1.setUom(grit.getMasterUomTbl().getUomId() + "");
						bean1.setUomdesc(grit.getMasterUomTbl().getUomDesc());
					}
					if (grit.getMasterMaterialGroupSpTbl() != null) {
						bean1.setMaterialGroup(grit
								.getMasterMaterialGroupSpTbl()
								.getMaterialGroupSpId().toString());
					} else {
						bean1.setMaterialGroup(" ");
					}
					if (grit.getMasterMaterialGroupSpTbl() != null) {
						bean1.setMaterialGroupDesc(grit
								.getMasterMaterialGroupSpTbl()
								.getMaterialGroupSpDesc());
					} else {
						bean1.setMaterialGroupDesc(" ");
					}
					if (grit.getMasterLocationTbl() != null) {
						bean1.setLocationid(grit.getMasterLocationTbl()
								.getLocationId().toString());
						bean1.setLocation(grit.getMasterLocationTbl()
								.getLocationDesc());
					}
					if (grit.getMasterStoreTbl() != null) {
						bean1.setStoreid(grit.getMasterStoreTbl().getStoreId()
								+ "");
						bean1.setStore(grit.getMasterStoreTbl().getStoreDesc());
					}
					if (grit.getPoQuantity() != null) {
						bean1.setQuantityOrdered(grit.getPoQuantity());
					}
					bean1.setQtyReceived(grit.getAcctualQty());
					bean1.setFreeQty(grit.getFreeQuantity());
					bean1.setPack(grit.getPack());
					if(grit.getTotQtyReceived()!=null)
						bean1.setTotalQtyRec(grit.getTotQtyReceived().intValue());
					else
						bean1.setTotalQtyRec(0);
					
					bean1.setPurcRate(grit.getPurcRate());
					bean1.setSaleRate(grit.getSaleRate());
					bean1.setPoAmount(grit.getPoAmount());
					bean1.setSalePrice(grit.getAmount());
					bean1.setSaleMrp(grit.getMrp());
					bean1.setGrnExpireDate(grit.getExpiryDate());
					bean1.setBatchNo(grit.getBatchNo());
					bean1.setDateOfProduction(grit.getDateOfProduction());
					// Discount
					if (grit.getDiscountPercentage() != null) {
						bean1.setDiscountPercentage(grit
								.getDiscountPercentage());
					} else {
						bean1.setDiscountPercentage(0d);
					}
					if (grit.getDiscountAmt() != null) {
						bean1.setDiscountAmt(grit.getDiscountAmt());
					} else {
						bean1.setDiscountAmt(0d);
					}
					// VAT
					if (grit.getVatPercentage() != null) {
						bean1.setVatPercentage(grit.getVatPercentage());
					} else {
						bean1.setVatPercentage(0d);
					}
					if (grit.getVatPrice() != null) {
						bean1.setVatPrice(grit.getVatPrice());
					} else {
						bean1.setVatPrice(0d);
					}
					// serviceTax
					if (grit.getServiceTaxPercentage() != null) {
						bean1.setServiceTaxPercentage(grit
								.getServiceTaxPercentage());
					} else {
						bean1.setServiceTaxPercentage(0d);
					}
					if (grit.getServiceTaxAmt() != null) {
						bean1.setServiceTaxAmt(grit.getServiceTaxAmt());
					} else {
						bean1.setServiceTaxAmt(0d);
					}
					if (grit.getSgstpercentage() != null) {
						bean1.setSgstpercentage(grit.getSgstpercentage()
								.getTaxRate());
					}

					if (grit.getCgstpercentage() != null) {
						bean1.setCgstpercentage(grit.getCgstpercentage()
								.getTaxRate());
					}
					if (grit.getIgstpercentage() != null) {
						bean1.setIgstpercentage(grit.getIgstpercentage()
								.getTaxRate());
					}
					if (grit.getSgstamount() != null) {
						bean1.setSgstamount(grit.getSgstamount());
					}
					if (grit.getCgstamount() != null) {
						bean1.setCgstamount(grit.getCgstamount());
					}
					if (grit.getIgstamount() != null) {
						bean1.setIgstamount(grit.getIgstamount());
					}
					if (grit.getSgstpercentage() != null) {
						bean1.setSgstid(grit.getSgstpercentage().getGstTaxId());
					}
					if (grit.getCgstpercentage() != null) {
						bean1.setCgstid(grit.getCgstpercentage().getGstTaxId());
					}
					if (grit.getIgstpercentage() != null) {
						bean1.setIgstid(grit.getIgstpercentage().getGstTaxId());
					}
					if (grit.getMsMatServiceHeaderSpTbl() != null
							&& grit.getMsMatServiceHeaderSpTbl().getHsnCode() != null
							&& !grit.getMsMatServiceHeaderSpTbl().getHsnCode()
									.equals("")) {
						bean1.setHsnCode(grit.getMsMatServiceHeaderSpTbl()
								.getHsnCode());
					} else {
						bean1.setHsnCode("");
					}
					list.add(bean1);
				}
			}
			;
			list1.clear();
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return list;
	}
	// added Anil kumar 
	public ArrayList getGoodsListByApproveFlag() {
		ArrayList list						=	 null;
		Session session 	= 	HibernateUtil.getSessionFactory().openSession();
		try {
			list						=	 new ArrayList();
			session.beginTransaction();	
			list 						=    (ArrayList)session.createQuery("from GoodsReceiveHeaderTbl g where g.approvalFlag='1'" ).list();
			session.getTransaction().commit();
		}catch(Exception e){
			e.printStackTrace();
			log.error(e);
			session.getTransaction().rollback();
		}
		finally {
			 if(session.isOpen()){session.close();}
		}
		return list;
	}
	public void saveGoodsReveiveOthers(GoodsReceiveHeaderTbl goodsHeader, List<GoodsReceiveItemTbl> goodsItems) {
		Session session = null;
		try{
			session = HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			session.save(goodsHeader);
			for (GoodsReceiveItemTbl item : goodsItems) {
				item.setGoodsReceiveHeaderTbl(goodsHeader);
				session.save(item);
			}
			session.getTransaction().commit();
		}catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}	
	
	public void updateGRHdrApprovedFlag(String grnId,Date approvedDate) {
		log.info("======updateGRHdrApprovedFlag======="+grnId);
		Session session = null;
		SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
		try{
			if(grnId!=null){
				session = HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				session.createQuery("update GoodsReceiveHeaderTbl e set e.approvalFlag=1 , e.approvedDate='"+sdf.format(approvedDate)+"' where e.materialDocumentId='"+grnId+"'  ").executeUpdate();
				session.getTransaction().commit();
			}
		}catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		
	}
	public Long getTotalItemsCount(String grnId) {
		log.info("======getTotalItemsCount======="+grnId);
		Session session = null;
		Long count=0l;
		try{
			if(grnId!=null){
				session = HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				count = (long) session.createQuery("select count(*) from GoodsReceiveItemTbl e where e.goodsReceiveHeaderTbl.materialDocumentId='"+grnId+"' and  e.isDeleted=0 ").uniqueResult();
				session.getTransaction().commit();
			}
		}catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return count;
	}
	public GoodsReceiveItemTbl getGRItemByDocumentIdAndLineItem(GoodsReceiveHeaderTbl goodsHeader, int i) {
		log.info("======getGRItemByDocumentIdAndLineItem======="+goodsHeader.getMaterialDocumentId()+"=====itemNo==="+i);
		Session session = null;
		GoodsReceiveItemTbl item = null;
		try{
			if(goodsHeader!=null && goodsHeader.getMaterialDocumentId()!=null){
				session = HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				item = (GoodsReceiveItemTbl)session.createQuery("from GoodsReceiveItemTbl e where e.goodsReceiveHeaderTbl.materialDocumentId='"+goodsHeader.getMaterialDocumentId()+"' and e.lineItemNo="+i+" ").uniqueResult();
				session.getTransaction().commit();
			}
		}catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return item;
	}
	//searchDirectGoods
	public EntityWithPageCount searchDirectGoods(Long pageNo, int pageSize,String searchString, int sortColumn, String sortDirection,String count) {
		List<GoodsReceiveHeaderTbl> grnList = null;
		Long rowCount = 0L;
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			String query = " from GoodsReceiveHeaderTbl g where   g.documentId='0' and g.transactionId in('WithOutPO','ExcelUpload')";
			if (searchString != null && !searchString.equals("")) {
				query = query + " and  ((UPPER(g.materialDocumentId) like '%"
						+ searchString + "%')  or  (UPPER(g.challanNo) like '%"
						+ searchString + "%')) ";
				query = query + "order by g.generatedTime desc";
			}
			switch (sortColumn) {
			case 0:
				String sortD = sortDirection.equals("asc") ? "desc" : "asc";
				query = query + " order by g.materialDocumentId " + sortD + "";
				break;
			case 1:
				query = query + " order by g.generatedDate " + sortDirection
						+ "";
				break;
			case 2:
				query = query + " order by g.challanNo " + sortDirection + "";
				break;

			}

			String query1 = "select  count(grh.materialDocumentId) from GoodsReceiveHeaderTbl grh where  grh.documentId='0' and grh.transactionId in('WithOutPO','ExcelUpload')";
			if (searchString != null && !searchString.equals("")) {
				query1 = query1
						+ " and  ((UPPER(grh.materialDocumentId) like '%"
						+ searchString
						+ "%')  or  (UPPER(grh.challanNo) like '%"
						+ searchString + "%')  )";
				query = query + "order by g.generatedTime desc";
			}

			rowCount = (Long) session.createQuery(query1).uniqueResult();
			Query qry = session.createQuery(query).setMaxResults(pageSize);
			qry.setFirstResult(pageSize * (pageNo.intValue() - 1));
			grnList = (List<GoodsReceiveHeaderTbl>) qry.list();

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e);
		} finally {
			if (session.isOpen()) {
				session.close();
			}
		}
		return new EntityWithPageCount(grnList, rowCount.intValue());
	}
	public ArrayList searchDirectGoodsReceiveItemList(String grnId) {
		ArrayList list = new ArrayList();
		Session session = HibernateUtil.getSessionFactory().openSession();
		try {
			session.beginTransaction();
			list = (ArrayList) session
					.createQuery(
							"from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId='"+ grnId+ "' and isDeleted=0  order by  g.lineItemNo asc")
					.list();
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
	public ArrayList displayOthersGRN(String grnId) {
		
		Session session 					= 	null;
		ArrayList list1             		=   null;
		ArrayList list                      =   new ArrayList();
		GoodsInventoryReceivedInputVO bean1 =	null;
		long serverTime 					=	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		try {
			session  						=	HibernateUtil.getSessionFactory().openSession();			
			session.beginTransaction();
			String hql   					=	" from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId='"+grnId+"' and g.isDeleted=0 and g.isApproved!=1 and g.isDisApproved!=1  order by  g.msMatServiceHeaderSpTbl.materialServiceSpId, g.lineItemNo ";//and g.isApproved!=1 and g.isDisApproved!=1
			list1							=	(ArrayList)session.createQuery(hql).list();
			
			if(list1!=null & list1.size()>0){
				Iterator it            			=   list1.iterator();
				while(it.hasNext()){
					GoodsReceiveItemTbl grit 	=	(GoodsReceiveItemTbl) it.next();
					bean1 =	new GoodsInventoryReceivedInputVO();
					if(grit.getGoodsReceiveHeaderTbl()!=null){
						
						bean1.setGrnId(grit.getGoodsReceiveHeaderTbl().getMaterialDocumentId());
						if(grit.getGoodsReceiveHeaderTbl().getMasterVendorTbl()!=null){
							bean1.setVendor(grit.getGoodsReceiveHeaderTbl().getMasterVendorTbl().getVendorDesc());
						    bean1.setVendorid(grit.getGoodsReceiveHeaderTbl().getMasterVendorTbl().getVendorId());
						}
						bean1.setRefDocumentId(grit.getGoodsReceiveHeaderTbl().getRefDocType());
						if(grit.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl()!=null){
							bean1.setMovementTypeId(grit.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl().getMovementTypeId().toString());
						}
						if(grit.getGoodsReceiveHeaderTbl().getTransactionId()!=null) {
							bean1.setTransactionId(grit.getGoodsReceiveHeaderTbl().getTransactionId());
						}
						bean1.setDocumentDate(grit.getGoodsReceiveHeaderTbl().getDocumentDate());
						bean1.setInvoiceNo(grit.getGoodsReceiveHeaderTbl().getChallanNo());
						bean1.setRemarks(grit.getGoodsReceiveHeaderTbl().getRemarks());
						bean1.setModeOfPayment(grit.getGoodsReceiveHeaderTbl().getPaymentMode());
						bean1.setGeneratedBy(grit.getGoodsReceiveHeaderTbl().getGeneratedBy());
						bean1.setGeneratedDate(grit.getGoodsReceiveHeaderTbl().getGeneratedDate());
						bean1.setGeneratedTime(grit.getGoodsReceiveHeaderTbl().getGeneratedTime());
					}
					bean1.setLineId(grit.getLineItemNo());
					if(grit.getMsMatServiceHeaderSpTbl()!=null){
						bean1.setMaterialId(grit.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()+"");
						bean1.setMaterialDesc(grit.getMsMatServiceHeaderSpTbl().getMaterialDesc());
						if(grit.getMsMatServiceHeaderSpTbl().getMasterProfitCenterTbl()!=null){
							//bean1.setProfitCenterDesc(pot.getMsMatServiceHeaderSpTbl().getMsProfitCenterSpTbl().getProfitCenterSpDesc());
							bean1.setProfitCenter(grit.getMsMatServiceHeaderSpTbl().getMasterProfitCenterTbl().getProfitCenterId()+"");
							bean1.setProfitCenterDesc(grit.getMsMatServiceHeaderSpTbl().getMasterProfitCenterTbl().getProfitCenterLongDesc()+"");
						}
						if(grit.getMsMatServiceHeaderSpTbl().getMasterValuationClassTbl()!=null){
							bean1.setValuationClassId(grit.getMsMatServiceHeaderSpTbl().getMasterValuationClassTbl().getValuationClassId());
						}
					}
					if(grit.getMasterUomTbl()!=null){
						bean1.setUom(grit.getMasterUomTbl().getUomId()+"");
						bean1.setUomdesc(grit.getMasterUomTbl().getUomDesc());
					}
					if(grit.getMasterMaterialGroupSpTbl()!=null){
						bean1.setMaterialGroup(grit.getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString());
					}else{
						bean1.setMaterialGroup(" ");
					}
					if(grit.getMasterMaterialGroupSpTbl()!=null){
						bean1.setMaterialGroupDesc(grit.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc());
					}else{
						bean1.setMaterialGroupDesc(" ");
					}
					if(grit.getMasterLocationTbl()!=null){
						bean1.setLocationid(grit.getMasterLocationTbl().getLocationId().toString());
						bean1.setLocation(grit.getMasterLocationTbl().getLocationDesc());
					}
					if(grit.getMasterStoreTbl()!=null){
						bean1.setStoreid(grit.getMasterStoreTbl().getStoreId()+"");
						bean1.setStore(grit.getMasterStoreTbl().getStoreDesc());
					}
					if(grit.getPoQuantity()!=null){
						bean1.setQuantityOrdered(grit.getPoQuantity());
					}
					if(grit.getAcctualQty()!=null){
					 bean1.setQtyReceived(grit.getAcctualQty());
					}
					if(grit.getFreeQuantity()!=null){
						bean1.setFreeQty(grit.getFreeQuantity());
					}
					if(grit.getPack()!=null){
						bean1.setPack(grit.getPack());
					}
					if(grit.getTotQtyReceived()!=null){
						bean1.setTotalQtyRec(grit.getTotQtyReceived().intValue());
					}
					
					bean1.setPurcRate(grit.getPurcRate());
					bean1.setSaleRate(grit.getSaleRate());
					bean1.setPoAmount(grit.getPoAmount());
					bean1.setSalePrice(grit.getAmount());
					bean1.setSaleMrp(grit.getMrp());
					bean1.setGrnExpireDate(grit.getExpiryDate());
					bean1.setBatchNo(grit.getBatchNo());
					bean1.setDateOfProduction(grit.getDateOfProduction());
					//Discount
					if(grit.getDiscountPercentage()!=null){
				    	bean1.setDiscountPercentage(grit.getDiscountPercentage());
				    }else{
				    	bean1.setDiscountPercentage(0d);
				    }
					if(grit.getDiscountAmt()!=null){
						bean1.setDiscountAmt(grit.getDiscountAmt());
					}else{
						bean1.setDiscountAmt(0d);
					}
					//VAT
					if(grit.getVatPercentage()!=null){
					   bean1.setVatPercentage(grit.getVatPercentage());
					}else{
						 bean1.setVatPercentage(0d);
					}
					if(grit.getVatPrice()!=null){
						bean1.setVatPrice(grit.getVatPrice());
					}else{
						bean1.setVatPrice(0d);
					}
					//serviceTax
					if(grit.getServiceTaxPercentage()!=null){
						bean1.setServiceTaxPercentage(grit.getServiceTaxPercentage());
					}else{
						bean1.setServiceTaxPercentage(0d);
					}
					if(grit.getServiceTaxAmt()!=null){
						bean1.setServiceTaxAmt(grit.getServiceTaxAmt());
					}else{
						bean1.setServiceTaxAmt(0d);
					}
					
					if(grit.getSgstpercentage()!=null){
						bean1.setSgstpercentage(grit.getSgstpercentage().getTaxRate());
					}
				
					if(grit.getCgstpercentage()!=null){
						bean1.setCgstpercentage(grit.getCgstpercentage().getTaxRate());
					}
					if(grit.getIgstpercentage()!=null){
						bean1.setIgstpercentage(grit.getIgstpercentage().getTaxRate());
					}
					if(grit.getSgstamount()!=null){
						bean1.setSgstamount(grit.getSgstamount());
					}
					if(grit.getCgstamount()!=null){
						bean1.setCgstamount(grit.getCgstamount());
					}
					if(grit.getIgstamount()!=null){
						bean1.setIgstamount(grit.getIgstamount());
					}
					if(grit.getSgstpercentage()!=null){
						bean1.setSgstid(grit.getSgstpercentage().getGstTaxId());
					}
					if(grit.getCgstpercentage()!=null){
						bean1.setCgstid(grit.getCgstpercentage().getGstTaxId());
					}
					if(grit.getIgstpercentage()!=null){
						bean1.setIgstid(grit.getIgstpercentage().getGstTaxId());
					}
					if(grit.getMsMatServiceHeaderSpTbl()!=null && grit.getMsMatServiceHeaderSpTbl().getHsnCode()!=null && !grit.getMsMatServiceHeaderSpTbl().getHsnCode().equals("")){
						bean1.setHsnCode(grit.getMsMatServiceHeaderSpTbl().getHsnCode());
					}else{
						bean1.setHsnCode("");
					}
					
					list.add(bean1);
				}
			}
			
			list1.clear();
			session.getTransaction().commit();	
		}catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return list;
	}
  //varshini
	public String printForDirectGoodsReceive(String id,HttpServletRequest request){
		log.info("-------------printForGoodsReceiveWithOthers-----------");
		Session session  = HibernateUtil.getSessionFactory().openSession();
		ArrayList<GoodsReceiveItemTbl> goodsReceiveItemList = null;
		ArrayList<MasterParameterValuesTbl> paramValueTbl = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		DecimalFormat df     	= 	new DecimalFormat("#0.00");
		Random random = new Random();
		int random4Digits = random.nextInt(9000)+1000;

		try{
			session.beginTransaction();
			String matId			=	"";
			String matDesc			=	"";
			Double stockQuantity	=	0.00;
			Date dateOfProduction 	= 	null;
			Date expiryDate			=	null;
			String batchNo 			=	"";
			Double mrp 				=	0.00;
			String invoiceNo		=	"";
			int sNo					=	0;
			String vendor			=	"";
			String store			=	"";
			String genBy			=	"";
			String genDate			=	"";
			String reportName		=	"";
			String locForHeader		= 	"";
			Integer locIdForHeader		= 	0;
			String storeForHeader		= 	"";
			String paymentModeForHeader		= 	"";
			String hsnCode = "";
			Double freeQty = 0.00;
			Integer pack = 0;
			Double totalQty = 0.00;
			Double purcRate = 0.00;
			String remarks = "";
			Double grossAmt = 0.00;
			Double handlingCharges = 0.00;
			Double totDis = 0.00;
			Double cgstAmt = 0.00;
			Double sgstAmt = 0.00;
			Double igstAmt = 0.00;
			Double freight = 0.00;
			Double netAmt = 0.00;
			String aprrovedFlag = "";
			String gstTin ="";
			
			
			try{
				//goodsReceiveItemList = (ArrayList<GoodsReceiveItemTbl>) session.createQuery("from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId=:ID").setParameter("ID", id).list();
				//goodsReceiveItemList =	(ArrayList<GoodsReceiveItemTbl>)session.createQuery("from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId='"+id+"' and isDeleted=0 ").list();
				goodsReceiveItemList =	(ArrayList<GoodsReceiveItemTbl>)session.createQuery("from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId='"+id+"' and g.isDeleted=0 and g.isDisApproved=0 ").list();
				for (int i = 0; i < goodsReceiveItemList.size(); i++) {
					GoodsReceiveItemTbl goodsItem = goodsReceiveItemList.get(i);
					if(goodsItem.getGoodsReceiveHeaderTbl()!=null){
						if(goodsItem.getGoodsReceiveHeaderTbl().getChallanNo()!=null){ 
								invoiceNo = goodsItem.getGoodsReceiveHeaderTbl().getChallanNo();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getGeneratedBy()!=null && !goodsItem.getGoodsReceiveHeaderTbl().getGeneratedBy().equals("")){
							genBy	=	goodsItem.getGoodsReceiveHeaderTbl().getGeneratedBy();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl()!=null){
							reportName	=	goodsItem.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl().getMovementTypeDesc();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getGeneratedDate()!=null ){
							genDate	=	sdf.format(goodsItem.getGoodsReceiveHeaderTbl().getGeneratedDate());
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getPaymentMode()!=null){
							paymentModeForHeader = goodsItem.getGoodsReceiveHeaderTbl().getPaymentMode();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getRemarks()!=null){
							remarks = goodsItem.getGoodsReceiveHeaderTbl().getRemarks();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getGrossAmount()!=null){
							grossAmt = goodsItem.getGoodsReceiveHeaderTbl().getGrossAmount();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getHandlingCharges()!=null){
							handlingCharges = goodsItem.getGoodsReceiveHeaderTbl().getHandlingCharges();
						}
						
						if(goodsItem.getGoodsReceiveHeaderTbl().getTotdisAmt()!=null){
							totDis = goodsItem.getGoodsReceiveHeaderTbl().getTotdisAmt();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getTotalCgstAmt()!=null){
							cgstAmt = goodsItem.getGoodsReceiveHeaderTbl().getTotalCgstAmt();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getTotalSgstAmt()!=null){
							sgstAmt = goodsItem.getGoodsReceiveHeaderTbl().getTotalSgstAmt();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getTotalIgstAmt()!=null){
							igstAmt = goodsItem.getGoodsReceiveHeaderTbl().getTotalIgstAmt();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getFreight()!=null){
							freight = goodsItem.getGoodsReceiveHeaderTbl().getFreight();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getNetAmt()!=null){
							netAmt = goodsItem.getGoodsReceiveHeaderTbl().getNetAmt();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getApprovalFlag()!=null){
							aprrovedFlag = goodsItem.getGoodsReceiveHeaderTbl().getApprovalFlag().toString();
						}
						if(goodsItem.getGoodsReceiveHeaderTbl().getMasterVendorTbl()!=null){
							vendor	= goodsItem.getGoodsReceiveHeaderTbl().getMasterVendorTbl().getVendorDesc();
						}
					}
					
					if(goodsItem.getMasterLocationTbl()!=null){
						locForHeader = goodsItem.getMasterLocationTbl().getLocationDesc();
					}
					if(goodsItem.getMasterStoreTbl()!=null){
						storeForHeader = goodsItem.getMasterStoreTbl().getStoreDesc();
					}	
					break;
				}
				Session session1  = HibernateUtil.getSessionFactory().openSession();
				HttpSession session2						=	request.getSession(false);
				UserProfilesTbl user2					=	(UserProfilesTbl)session2.getAttribute("LoginDetails");
				
				Integer locId=0;String dt="";
				if(user2!=null && user2.getMasterLocationTbl()!=null && user2.getMasterLocationTbl().getLocationId()!=null){
				locId=user2.getMasterLocationTbl().getLocationId();
				}
				session1.beginTransaction();
				/*paramValueTbl = (ArrayList<MasterParameterValuesTbl>) session1.createQuery("from MasterParameterValuesTbl p where p.parameterStatus='Active' and p.masterLocationTbl.locationId='"+locId+"'  and p.tinNo is not null ").setMaxResults(1).list();
				if(paramValueTbl!=null && paramValueTbl.size()>0){
					for (int i = 0; i < paramValueTbl.size(); i++) {
						MasterParameterValuesTbl param = paramValueTbl.get(i);
						if(param.getGeneratedDate()!=null){
						   dt=sdf.format(param.getGeneratedDate());
						}
						if(genDate.compareTo(dt) > 0 || genDate.compareTo(dt) == 0){
							if(param.getTinNo()!=null){
					          gstTin= param.getTinNo();
					     	}
					      }else{
					    	  ArrayList l = (ArrayList) session1.createQuery("select tinNo from MasterParameterValuesTbl p where p.parameterStatus='InActive' and p.masterLocationTbl.locationId='"+locId+"'  and p.tinNo is not null").setMaxResults(1).list();
								if(l!=null && l.get(0)!=null){
								    gstTin= l.get(0).toString();
					        	}
					      }
				    }
				}*/
				
			}catch(Exception e){
				util.printStackTraceMessage(e);
				log.error(e);
			}
			//pdf code
			com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 4, 30);
			String path 			=	request.getRealPath("/");
			String str 				=	 path;
			String	str1             =  path;
			log.info("real path"+str);
			/*if(updateMethod!=null && !"".equals(updateMethod) && updateMethod.equalsIgnoreCase("updateMethod")) {
				str 					=	 str+"/Prints/GRUOthers"+id+".pdf";
			}else {
				str 					=	 str+"/Prints/GROthers"+id+".pdf";
			}*/
			str1 = str+"/Prints/"+random4Digits+"GROthers"+id+".pdf";
			//String	str1 	 					=	  request.getRealPath("/")+"/Prints/"+random4Digits+"Payment"+bean.getPatientId()+""+bean.getEpisodeId()+"Detail.pdf";
			PdfWriter.getInstance(document,new FileOutputStream(str1));
			document.open();
			
			//Rahiman heder Start here
			float[] headerWidths={1f};
			PdfPTable taHead = new PdfPTable(headerWidths);
			taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			taHead.setWidthPercentage(100);
			//Paragraph r1 =new  Paragraph("E&OE",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			PdfPCell cellHeader = new PdfPCell();
			PdfPTable taHeader = new PdfPTable(1); 
			
			Image qrimgHead;
			//Rahiman code start here
			HttpSession sessionA 	=	request.getSession(false);
			UserProfilesTbl user	=	(UserProfilesTbl)sessionA.getAttribute("LoginDetails");
			
			qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
			//Rahiman code end here
			//qrimgF.scaleToFit(50, 50);
			qrimgHead.scaleToFit(500,500);
			qrimgHead.setAlignment(Image.MIDDLE);
			PdfPCell n11HeadImg = new PdfPCell();
			n11HeadImg.setBorder(PdfPCell.NO_BORDER);
			n11HeadImg.setFixedHeight(70f);
			n11HeadImg.addElement(qrimgHead);
			taHeader.addCell(n11HeadImg);
			n11HeadImg.setPadding(0);
			n11HeadImg.setPaddingLeft(0);
			n11HeadImg.setPaddingTop(15);
	    	cellHeader.addElement(taHeader);
	    	cellHeader.setPadding(0);
	    	cellHeader.setPaddingLeft(0);
	    	cellHeader.setBorder(PdfPCell.NO_BORDER);
	    	taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	    	taHead.addCell(cellHeader);
			document.add(taHead);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			// Rahiman  header  end here
			
//			float[] widthsH={0.15f,0.35f,0.1f};
//	        PdfPTable tableH = new PdfPTable(widthsH);
//	        tableH.getDefaultCell().setBorder(Rectangle.BOX);
//	        tableH.setWidthPercentage(100);
//	    	Image qrimgH;
//			qrimgH = Image.getInstance(request.getRealPath("/")+"/images/idcard_logo.png");
//			qrimgH.scaleToFit(70, 60);
//			qrimgH.setAlignment(Image.RIGHT);
//			PdfPCell n11HHImg = new PdfPCell();
//	    	n11HHImg.setBorder(PdfPCell.NO_BORDER);
//	    	n11HHImg.setFixedHeight(70f);
//	    	n11HHImg.addElement(qrimgH);
//	    	tableH.addCell(n11HHImg);
//			
//			Paragraph pa = new Paragraph(util.getHospitalFullName(),FontFactory.getFont(FontFactory.TIMES_ROMAN,16,Font.BOLD,Color.BLACK));
//			pa.setAlignment(Element.ALIGN_CENTER);
//			
//			pa1.setAlignment(Element.ALIGN_CENTER);
//			
///*				Paragraph pa11 = new Paragraph("SY.No-360, NO-5-4/12-16,NH-65,",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
//			pa11.setAlignment(Element.ALIGN_CENTER);*/
//			
//			Paragraph pa12 = new Paragraph("KUTHETHOOR, MANGALORE-575030, INDIA",FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.NORMAL,Color.BLACK));
//			pa12.setAlignment(Element.ALIGN_CENTER);
//			
//			PdfPCell n1M1 	= 	new PdfPCell();
//			n1M1.setBorder(PdfPCell.NO_BORDER);
//			n1M1.addElement(pa);	
//			n1M1.addElement(pa1);	
//			//n1M1.addElement(pa11);	
//			n1M1.addElement(pa12);
//			tableH.addCell(n1M1);
//			PdfPCell n11HHImg1 = new PdfPCell();
//	    	n11HHImg1.setBorder(PdfPCell.NO_BORDER);
//			tableH.addCell(n11HHImg1);
//		    document.add(tableH);
//			document.add(new Paragraph("\n"));
//			Paragraph pForm3			=	new Paragraph(reportName ,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
//			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
//			document.add(pForm3);
//			document.add(new Paragraph("\n"));
			
			Paragraph pForm3			=	new Paragraph();
			Paragraph pForm333			=	new Paragraph();
			if(aprrovedFlag!=null && !aprrovedFlag.equalsIgnoreCase("") && aprrovedFlag.equals("1")){
				pForm3			=	new Paragraph(reportName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				pForm333			=	new Paragraph("Approved",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			}else{
				pForm3			=	new Paragraph(reportName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
				pForm333			=	new Paragraph("Not Approved",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			}
			
			pForm3.setAlignment(Paragraph.ALIGN_CENTER);
			pForm333.setAlignment(Paragraph.ALIGN_CENTER);
			document.add(pForm3);
			document.add(pForm333);
			document.add(new Paragraph("\n"));
			
			float[] widths1={0.25f,0.55f,0.25f,0.25f};
			PdfPTable table1 = new PdfPTable(widths1);
			table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table1.setWidthPercentage(100);
			
			Paragraph a1 =	new Paragraph("GRN No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a2 =	new  Paragraph(": "+id,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a3 =	new Paragraph("Invoice No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a4=	new Paragraph(": "+invoiceNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a1);
			table1.addCell(a2);
			table1.addCell(a3);
			table1.addCell(a4);
			
			Paragraph a5 =	new Paragraph("Vendor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a6 =	new Paragraph(": "+vendor ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a7 =	new  Paragraph("Date  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a8 =	new  Paragraph(": "+genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a5);
			table1.addCell(a6);
			table1.addCell(a7);
			table1.addCell(a8);
			
			Paragraph a9 =	new Paragraph("GSTIN " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a10 =	new Paragraph(": "+gstTin ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			Paragraph a11 =	new Paragraph("Payment Mode " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a12 =	new Paragraph(": "+paymentModeForHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a9);
			table1.addCell(a10);
			table1.addCell(a11);
			table1.addCell(a12);
			
			Paragraph a13 =	new Paragraph("Location  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			Paragraph a14 =	new Paragraph(": "+locForHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			//Paragraph a15 =	new  Paragraph("Store ",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
			//Paragraph a16 =	new  Paragraph(": "+storeForHeader,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
			table1.addCell(a13);
			table1.addCell(a14);
			//table1.addCell(a15);
			//table1.addCell(a16);
			
			document.add(table1);
			
			document.add(new Paragraph("\n"));
		
			//float[] widths11={0.30f,0.90f,0.70f,0.30f,0.50f,0.50f,0.30f,0.55f};
			float[] widths11={0.25f,0.90f,1.20f,0.50f,0.90f,0.50f,0.30f,0.30f,0.30f,0.50f,0.50f,0.45f};
			PdfPTable table2 = new PdfPTable(widths11);
			table2.setWidthPercentage(100);
			
			PdfPCell  b1 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
			PdfPCell  b2 = new PdfPCell(new Paragraph("Mat Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b3 = new PdfPCell(new Paragraph("Mat Desc" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b21 = new PdfPCell(new Paragraph("HSN CODE" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b4 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b5 = new PdfPCell(new Paragraph("Exp Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b7 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b9 = new PdfPCell(new Paragraph("Free Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b10 = new PdfPCell(new Paragraph("Pack" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b11 = new PdfPCell(new Paragraph("TotQty Recv" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b12 = new PdfPCell(new Paragraph("Purchase Rate(Rs)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			PdfPCell  b13= new PdfPCell(new Paragraph("MRP(Rs)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
			b1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b21.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			b13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			
			table2.addCell(b1);
			table2.addCell(b2);
			table2.addCell(b3);
			table2.addCell(b21);
			table2.addCell(b4);
			table2.addCell(b5);
			table2.addCell(b7);
			 table2.addCell(b9);
			table2.addCell(b10);
			table2.addCell(b11);
			table2.addCell(b12);
			table2.addCell(b13);
			
			/*PdfPCell  e1 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e2 = new PdfPCell(new Paragraph("Material Desc" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e3 = new PdfPCell(new Paragraph("Store" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e4 = new PdfPCell(new Paragraph("Stock Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e5 = new PdfPCell(new Paragraph("Date Of Production" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e6 = new PdfPCell(new Paragraph("Expiry Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e7 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell  e8 = new PdfPCell(new Paragraph("MRP(Rs)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
			table2.addCell(e1);
			table2.addCell(e2);
			table2.addCell(e3);
			table2.addCell(e4);
			table2.addCell(e5);
			table2.addCell(e6);
			table2.addCell(e7);
			table2.addCell(e8);*/
			
			if(goodsReceiveItemList!=null && goodsReceiveItemList.size()>0){
				
				for (int i = 0; i < goodsReceiveItemList.size(); i++) {
					GoodsReceiveItemTbl goodsItem = goodsReceiveItemList.get(i);
					sNo = sNo+1;
					//S.No.
					PdfPCell  sNoCell = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					//Material Id
					if(goodsItem.getMsMatServiceHeaderSpTbl()!=null && !goodsItem.getMsMatServiceHeaderSpTbl().equals("")){
				    	matId	 	=	goodsItem.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
				    }
					PdfPCell  matIdCell = new PdfPCell(new Paragraph(""+matId ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
					//Materail Desc
					if(goodsItem.getMaterialServiceDesc()!=null && !goodsItem.getMaterialServiceDesc().equals("")){
				    	matDesc	 	=	goodsItem.getMaterialServiceDesc();
				    }
					PdfPCell  matDescCell = new PdfPCell(new Paragraph(""+matDesc ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				    //HSN Code
					hsnCode = "";
					if(goodsItem.getMsMatServiceHeaderSpTbl()!=null && goodsItem.getMsMatServiceHeaderSpTbl().getHsnCode()!=null){
						hsnCode = goodsItem.getMsMatServiceHeaderSpTbl().getHsnCode();
				    }
				    PdfPCell  hsnCodeCell = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				    //Batch Number
				    batchNo	=	"";
				    if(goodsItem.getBatchNo()!=null && !goodsItem.getBatchNo().equals("")){
				    	batchNo	 	=	goodsItem.getBatchNo();
				    }
				    PdfPCell  batchNoCell = new PdfPCell(new Paragraph(""+batchNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				    //Expiry Date
				    if(goodsItem.getExpiryDate()!=null){
				    	expiryDate			=	goodsItem.getExpiryDate();
				    }
				    PdfPCell  expDateCell = new PdfPCell(new Paragraph(""+sdf.format(expiryDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				    //Quantity
				    if(goodsItem.getAcctualQty()!=null){
				    	stockQuantity	=	goodsItem.getAcctualQty();
				    }
				    PdfPCell  qtyCell = new PdfPCell(new Paragraph(""+stockQuantity ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				    //Free Quantity
				    if(goodsItem.getFreeQuantity()!=null){
				    	freeQty	=	goodsItem.getFreeQuantity();
				    }
				    PdfPCell  freeQtyCell = new PdfPCell(new Paragraph(""+freeQty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				    //pack
				    if(goodsItem.getPack()!=null){
				    	pack	=	goodsItem.getPack();
				    }
				    PdfPCell  packCell = new PdfPCell(new Paragraph(""+pack ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				    //Total Qty
				    if(goodsItem.getQtyReceived()!=null){
				    	totalQty	=	goodsItem.getQtyReceived();
				    }
				    PdfPCell  totalQtyCell = new PdfPCell(new Paragraph(""+totalQty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				   //Purchase rate
				    if(goodsItem.getPurcRate()!=null && goodsItem.getPack()!=null){
				    	purcRate	=	goodsItem.getPurcRate()/goodsItem.getPack();
				    }
				    PdfPCell  purcRateCell = new PdfPCell(new Paragraph(""+df.format(purcRate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				    //MRP
				    if(goodsItem.getMrp()!=null){
				    	mrp	=	goodsItem.getMrp();
				    }
				    PdfPCell  mrpCell = new PdfPCell(new Paragraph(""+df.format(mrp) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				    
				    sNoCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					matIdCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					matDescCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					hsnCodeCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					batchNoCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					expDateCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					qtyCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					freeQtyCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					packCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					totalQtyCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
					purcRateCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					mrpCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
					
					table2.addCell(sNoCell);
					table2.addCell(matIdCell);
					table2.addCell(matDescCell);
					table2.addCell(hsnCodeCell);
					table2.addCell(batchNoCell);
					table2.addCell(expDateCell);
					table2.addCell(qtyCell);
					table2.addCell(freeQtyCell);
					table2.addCell(packCell);
					table2.addCell(totalQtyCell);
					table2.addCell(purcRateCell);
					table2.addCell(mrpCell);
				}
			 }
			document.add(table2);
			document.add(new Paragraph("\n"));
			/*float[] widthsDR12={0.40f,0.30f,0.15f};
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.add(new Paragraph("\n"));*/
			
			float[] widthsab={0.80f,0.40f};
			PdfPTable nestedCell = new PdfPTable(widthsab);
			nestedCell.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			
			PdfPTable table3 = new PdfPTable(2);
			table3.setWidthPercentage(100);
			PdfPCell m11 = null;
			PdfPCell m12 = new PdfPCell();
		
			
			if(remarks != null && !remarks.equals("") ) {
				m11	= new PdfPCell(new Paragraph("Remarks :"+remarks,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				m11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
			}else {
				m11	= new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			}

			PdfPCell	ma1	= new PdfPCell(new Paragraph("Total Amount(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell ma2	= new PdfPCell(new Paragraph(""+df.format(grossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			ma1.disableBorderSide(Rectangle.BOX);
			ma2.disableBorderSide(Rectangle.BOX);
			ma2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			
			nestedCell.addCell(ma1);
			nestedCell.addCell(ma2);
		
			PdfPCell mb1	= new PdfPCell(new Paragraph("Handling Charges(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell mb2	= new PdfPCell(new Paragraph(""+df.format(handlingCharges),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			mb1.disableBorderSide(Rectangle.BOX);
			mb2.disableBorderSide(Rectangle.BOX);
			mb2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(mb1);
			nestedCell.addCell(mb2);
			
			PdfPCell	mc1	= new PdfPCell(new Paragraph("DiscountAmount(Rs) ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell mc2	= new PdfPCell(new Paragraph(""+df.format(totDis),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			mc1.disableBorderSide(Rectangle.BOX);
			mc2.disableBorderSide(Rectangle.BOX);
			mc2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(mc1);
			nestedCell.addCell(mc2);
			
			PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			PdfPCell md1	= new PdfPCell(new Paragraph("CGST  Amount(Rs) ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell md2	= new PdfPCell(new Paragraph(""+df.format(cgstAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			md1.disableBorderSide(Rectangle.BOX);
			md2.disableBorderSide(Rectangle.BOX);
			md2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(md1);
			nestedCell.addCell(md2);
			
			PdfPCell me1	= new PdfPCell(new Paragraph("SGST Amount(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell me2	= new PdfPCell(new Paragraph(""+df.format(sgstAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			me1.disableBorderSide(Rectangle.BOX);
			me2.disableBorderSide(Rectangle.BOX);
			me2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(me1);
			nestedCell.addCell(me2);
			
			PdfPCell md4	= new PdfPCell(new Paragraph("IGST Amount(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell md3	= new PdfPCell(new Paragraph(""+df.format(igstAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			md4.disableBorderSide(Rectangle.BOX);
			md3.disableBorderSide(Rectangle.BOX);
			md3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(md4);
			nestedCell.addCell(md3);
			
			PdfPCell mf1	= new PdfPCell(new Paragraph("Frieght",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell mf2	= new PdfPCell(new Paragraph(""+df.format(freight),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			mf1.disableBorderSide(Rectangle.BOX);
			mf2.disableBorderSide(Rectangle.BOX);
			mf2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(mf1);
			nestedCell.addCell(mf2);
			
			PdfPCell m21	= new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
			PdfPCell m22	= new PdfPCell(new Paragraph(""+df.format(netAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
			m21.disableBorderSide(Rectangle.BOX);
			m22.disableBorderSide(Rectangle.BOX);
			m22.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
			nestedCell.addCell(m21);
			nestedCell.addCell(m22);
			
			m11.disableBorderSide(Rectangle.BOX);
			m21.disableBorderSide(Rectangle.BOX);
			table3.addCell(m11);
			m12.addElement(nestedCell);
			m12.disableBorderSide(Rectangle.BOX);
			table3.addCell(m12);
			document.add(table3);
			document.add(new Paragraph("\n"));
			
			float[] widthsDR12={0.40f,0.30f,0.15f};
			PdfPTable table22 = new PdfPTable(widthsDR12);
			table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
			table22.setWidthPercentage(100);
			Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			Paragraph r3 =new  Paragraph(""+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
			table22.addCell(r1);
			table22.addCell(r2);
			table22.addCell(r3);
			document.add(table22);
			document.add(new Paragraph("\n"));
			document.close();
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session.isOpen()){
				goodsReceiveItemList.clear();
				session.close();
			}
		}
		String grnId = random4Digits+"-"+id;
		return grnId;
	}
   //direct GRN approve print	
	public String printForDirectGRNApprove(String id,HttpServletRequest request,Integer randomAppvlNo){
	log.info("-------------printForDirectGRNApprove-----------");
	Session session  = HibernateUtil.getSessionFactory().openSession();
	Session session1  = HibernateUtil.getSessionFactory().openSession();
	ArrayList<GoodsReceiveItemTbl> goodsReceiveItemList = null;
	ArrayList<MasterParameterValuesTbl> paramValueTbl = null;
	SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	Random random = new Random();
	int random4Digits = random.nextInt(9000)+1000;

	try{
		session.beginTransaction();
		String matId			=	"";
		String matDesc			=	"";
		Double stockQuantity	=	0.00;
		Date dateOfProduction 	= 	null;
		Date expiryDate			=	null;
		String batchNo 			=	"";
		Double mrp 				=	0.00;
		String invoiceNo		=	"";
		int sNo					=	0;
		String vendor			=	"";
		String store			=	"";
		String genBy			=	"";
		String genDate			=	"";
		String reportName		=	"";
		String locForHeader		= 	"";
		Integer locIdForHeader		= 	0;
		String storeForHeader		= 	"";
		String paymentModeForHeader		= 	"";
		String hsnCode = "";
		Double freeQty = 0.00;
		Integer pack = 0;
		Double totalQty = 0.00;
		Double purcRate = 0.00;
		String remarks = "";
		Double grossAmt = 0.00;
		Double handlingCharges = 0.00;
		Double totDis = 0.00;
		Double cgstAmt = 0.00;
		Double sgstAmt = 0.00;
		Double igstAmt = 0.00;
		Double freight = 0.00;
		Double netAmt = 0.00;
		String aprrovedFlag = "";
		String gstTin ="";
		
		try{
			//goodsReceiveItemList = (ArrayList<GoodsReceiveItemTbl>) session.createQuery("from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId=:ID").setParameter("ID", id).list();
			//goodsReceiveItemList =	(ArrayList<GoodsReceiveItemTbl>)session.createQuery("from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId='"+id+"' and isDeleted=0 ").list();
			if(randomAppvlNo!=null && randomAppvlNo!=0) {
			 goodsReceiveItemList =	(ArrayList<GoodsReceiveItemTbl>)session.createQuery("from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId='"+id+"' and g.isApproved=1 and g.isDeleted=0 and g.isDisApproved=0 and g.randomApprovedNo='"+randomAppvlNo+"' ").list();
			}else {
				goodsReceiveItemList =	(ArrayList<GoodsReceiveItemTbl>)session.createQuery("from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId='"+id+"' and g.isApproved=1 and g.isDeleted=0 and g.isDisApproved=0  ").list();
			}
			for (int i = 0; i < goodsReceiveItemList.size(); i++) {
				GoodsReceiveItemTbl goodsItem = goodsReceiveItemList.get(i);
				if(goodsItem.getGoodsReceiveHeaderTbl()!=null){
					if(goodsItem.getGoodsReceiveHeaderTbl().getChallanNo()!=null){ 
							invoiceNo = goodsItem.getGoodsReceiveHeaderTbl().getChallanNo();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getGeneratedBy()!=null && !goodsItem.getGoodsReceiveHeaderTbl().getGeneratedBy().equals("")){
						genBy	=	goodsItem.getGoodsReceiveHeaderTbl().getGeneratedBy();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl()!=null){
						reportName	=	goodsItem.getGoodsReceiveHeaderTbl().getMasterMovementTypeTbl().getMovementTypeDesc();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getGeneratedDate()!=null ){
						genDate	=	sdf.format(goodsItem.getGoodsReceiveHeaderTbl().getGeneratedDate());
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getPaymentMode()!=null){
						paymentModeForHeader = goodsItem.getGoodsReceiveHeaderTbl().getPaymentMode();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getRemarks()!=null){
						remarks = goodsItem.getGoodsReceiveHeaderTbl().getRemarks();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getGrossAmount()!=null){
						grossAmt = goodsItem.getGoodsReceiveHeaderTbl().getGrossAmount();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getHandlingCharges()!=null){
						handlingCharges = goodsItem.getGoodsReceiveHeaderTbl().getHandlingCharges();
					}
					
					if(goodsItem.getGoodsReceiveHeaderTbl().getTotdisAmt()!=null){
						totDis = goodsItem.getGoodsReceiveHeaderTbl().getTotdisAmt();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getTotalCgstAmt()!=null){
						cgstAmt = goodsItem.getGoodsReceiveHeaderTbl().getTotalCgstAmt();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getTotalSgstAmt()!=null){
						sgstAmt = goodsItem.getGoodsReceiveHeaderTbl().getTotalSgstAmt();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getTotalIgstAmt()!=null){
						igstAmt = goodsItem.getGoodsReceiveHeaderTbl().getTotalIgstAmt();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getFreight()!=null){
						freight = goodsItem.getGoodsReceiveHeaderTbl().getFreight();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getNetAmt()!=null){
						netAmt = goodsItem.getGoodsReceiveHeaderTbl().getNetAmt();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getApprovalFlag()!=null){
						aprrovedFlag = goodsItem.getGoodsReceiveHeaderTbl().getApprovalFlag().toString();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getMasterVendorTbl()!=null){
						vendor	= goodsItem.getGoodsReceiveHeaderTbl().getMasterVendorTbl().getVendorDesc();
					}
					if(goodsItem.getGoodsReceiveHeaderTbl().getMasterVendorTbl()!=null && goodsItem.getGoodsReceiveHeaderTbl().getMasterVendorTbl().getTinNo()!=null){
						gstTin	= goodsItem.getGoodsReceiveHeaderTbl().getMasterVendorTbl().getTinNo();
					}
					
				}
				
				if(goodsItem.getMasterLocationTbl()!=null){
					locForHeader = goodsItem.getMasterLocationTbl().getLocationDesc();
				}
				if(goodsItem.getMasterStoreTbl()!=null){
					storeForHeader = goodsItem.getMasterStoreTbl().getStoreDesc();
				}	
				break;
			}
			
			HttpSession session2						=	request.getSession(false);
			UserProfilesTbl user2					=	(UserProfilesTbl)session2.getAttribute("LoginDetails");
			
			Integer locId=0;String dt="";
			if(user2!=null && user2.getMasterLocationTbl()!=null && user2.getMasterLocationTbl().getLocationId()!=null){
			locId=user2.getMasterLocationTbl().getLocationId();
			}
			session1.beginTransaction();
			/*paramValueTbl = (ArrayList<MasterParameterValuesTbl>) session1.createQuery("from MasterParameterValuesTbl p where p.parameterStatus='Active' and p.masterLocationTbl.locationId='"+locId+"'  and p.tinNo is not null ").setMaxResults(1).list();
			if(paramValueTbl!=null && paramValueTbl.size()>0){
				for (int i = 0; i < paramValueTbl.size(); i++) {
					MasterParameterValuesTbl param = paramValueTbl.get(i);
					if(param.getGeneratedDate()!=null){
					   dt=sdf.format(param.getGeneratedDate());
					}
					if(genDate.compareTo(dt) > 0 || genDate.compareTo(dt) == 0){
						if(param.getTinNo()!=null){
				          gstTin= param.getTinNo();
				     	}
				      }else{
				    	  ArrayList l = (ArrayList) session1.createQuery("select tinNo from MasterParameterValuesTbl p where p.parameterStatus='InActive' and p.masterLocationTbl.locationId='"+locId+"'  and p.tinNo is not null").setMaxResults(1).list();
							if(l!=null && l.get(0)!=null){
							    gstTin= l.get(0).toString();
				        	}
				      }
			    }
			}*/
			
		}catch(Exception e){
			util.printStackTraceMessage(e);
			log.error(e);
		}finally{
			if(session1.isOpen()){
				session1.close();
			}
		}
		//pdf code
		com.lowagie.text.Document document 		=	 new com.lowagie.text.Document(PageSize.A4, 50, 50, 4, 30);
		String path 			=	request.getRealPath("/");
		String str 				=	 path;
		log.info("real path"+str);
		str 					=	 str+"/Prints/"+random4Digits+"GROthers"+id+".pdf";
		PdfWriter.getInstance(document,new FileOutputStream(str));
		document.open();
		
		//Rahiman heder Start here
		float[] headerWidths={1f};
		PdfPTable taHead = new PdfPTable(headerWidths);
		taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		taHead.setWidthPercentage(100);
		//Paragraph r1 =new  Paragraph("E&OE",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		PdfPCell cellHeader = new PdfPCell();
		PdfPTable taHeader = new PdfPTable(1); 
		
		Image qrimgHead;
		//Rahiman code start here
		HttpSession sessionA 	=	request.getSession(false);
		UserProfilesTbl user	=	(UserProfilesTbl)sessionA.getAttribute("LoginDetails");
		
		qrimgHead = Image.getInstance(request.getRealPath("/")+"/images/Print_logos/logoAndAddress.png");
		//Rahiman code end here
		//qrimgF.scaleToFit(50, 50);
		qrimgHead.scaleToFit(500,500);
		qrimgHead.setAlignment(Image.MIDDLE);
		PdfPCell n11HeadImg = new PdfPCell();
		n11HeadImg.setBorder(PdfPCell.NO_BORDER);
		n11HeadImg.setFixedHeight(70f);
		n11HeadImg.addElement(qrimgHead);
		taHeader.addCell(n11HeadImg);
		n11HeadImg.setPadding(0);
		n11HeadImg.setPaddingLeft(0);
		n11HeadImg.setPaddingTop(15);
    	cellHeader.addElement(taHeader);
    	cellHeader.setPadding(0);
    	cellHeader.setPaddingLeft(0);
    	cellHeader.setBorder(PdfPCell.NO_BORDER);
    	taHead.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
    	taHead.addCell(cellHeader);
		document.add(taHead);
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
	
		Paragraph pForm3			=	new Paragraph();
		Paragraph pForm333			=	new Paragraph();
		if(aprrovedFlag!=null && !aprrovedFlag.equalsIgnoreCase("") && aprrovedFlag.equals("1")){
			pForm3			=	new Paragraph(reportName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm333			=	new Paragraph("Approved",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		}else {
			pForm3			=	new Paragraph(reportName,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
			pForm333			=	new Paragraph("Partially Approved",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.BOLD,Color.BLACK));
		}
		
		pForm3.setAlignment(Paragraph.ALIGN_CENTER);
		pForm333.setAlignment(Paragraph.ALIGN_CENTER);
		document.add(pForm3);
		document.add(pForm333);
		document.add(new Paragraph("\n"));
		
		float[] widths1={0.25f,0.55f,0.25f,0.25f};
		PdfPTable table1 = new PdfPTable(widths1);
		table1.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table1.setWidthPercentage(100);
		
		Paragraph a1 =	new Paragraph("GRN No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
		Paragraph a2 =	new  Paragraph(": "+id,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
		Paragraph a3 =	new Paragraph("Invoice No " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
		Paragraph a4=	new Paragraph(": "+invoiceNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
		table1.addCell(a1);
		table1.addCell(a2);
		table1.addCell(a3);
		table1.addCell(a4);
		
		Paragraph a5 =	new Paragraph("Vendor  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
		Paragraph a6 =	new Paragraph(": "+vendor ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
		Paragraph a7 =	new  Paragraph("Date  ",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
		Paragraph a8 =	new  Paragraph(": "+genDate,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
		table1.addCell(a5);
		table1.addCell(a6);
		table1.addCell(a7);
		table1.addCell(a8);
		
		Paragraph a9 =	new Paragraph("GSTIN " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
		Paragraph a10 =	new Paragraph(": "+gstTin ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
		Paragraph a11 =	new Paragraph("Payment Mode " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
		Paragraph a12 =	new Paragraph(": "+paymentModeForHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
		table1.addCell(a9);
		table1.addCell(a10);
		table1.addCell(a11);
		table1.addCell(a12);
		
		Paragraph a13 =	new Paragraph("Location  " ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
		Paragraph a14 =	new Paragraph(": "+locForHeader ,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
		//Paragraph a15 =	new  Paragraph("Store ",FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.BOLD,Color.BLACK));
		//Paragraph a16 =	new  Paragraph(": "+storeForHeader,FontFactory.getFont(FontFactory.TIMES_ROMAN,11,Font.NORMAL,Color.BLACK));
		table1.addCell(a13);
		table1.addCell(a14);
		//table1.addCell(a15);
		//table1.addCell(a16);
		
		document.add(table1);
		
		document.add(new Paragraph("\n"));
	
		//float[] widths11={0.30f,0.90f,0.70f,0.30f,0.50f,0.50f,0.30f,0.55f};
		float[] widths11={0.25f,0.90f,1.20f,0.50f,0.90f,0.50f,0.30f,0.30f,0.30f,0.50f,0.50f,0.45f};
		PdfPTable table2 = new PdfPTable(widths11);
		table2.setWidthPercentage(100);
		
		PdfPCell  b1 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,6,Font.BOLD,Color.BLACK)));
		PdfPCell  b2 = new PdfPCell(new Paragraph("Mat Id" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  b3 = new PdfPCell(new Paragraph("Mat Desc" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  b21 = new PdfPCell(new Paragraph("HSN CODE" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  b4 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  b5 = new PdfPCell(new Paragraph("Exp Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  b7 = new PdfPCell(new Paragraph("Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  b9 = new PdfPCell(new Paragraph("Free Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  b10 = new PdfPCell(new Paragraph("Pack" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  b11 = new PdfPCell(new Paragraph("TotQty Recv" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  b12 = new PdfPCell(new Paragraph("Purchase Rate(Rs)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		PdfPCell  b13= new PdfPCell(new Paragraph("MRP(Rs)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,8,Font.BOLD,Color.BLACK)));
		b1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b21.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b9.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b10.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b11.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b12.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		b13.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		
		table2.addCell(b1);
		table2.addCell(b2);
		table2.addCell(b3);
		table2.addCell(b21);
		table2.addCell(b4);
		table2.addCell(b5);
		table2.addCell(b7);
		 table2.addCell(b9);
		table2.addCell(b10);
		table2.addCell(b11);
		table2.addCell(b12);
		table2.addCell(b13);
		
		/*PdfPCell  e1 = new PdfPCell(new Paragraph("S.No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  e2 = new PdfPCell(new Paragraph("Material Desc" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  e3 = new PdfPCell(new Paragraph("Store" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  e4 = new PdfPCell(new Paragraph("Stock Qty" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  e5 = new PdfPCell(new Paragraph("Date Of Production" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  e6 = new PdfPCell(new Paragraph("Expiry Date" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  e7 = new PdfPCell(new Paragraph("Batch No" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell  e8 = new PdfPCell(new Paragraph("MRP(Rs)" ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		e1.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e2.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e3.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e4.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e5.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e6.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e7.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		e8.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
		table2.addCell(e1);
		table2.addCell(e2);
		table2.addCell(e3);
		table2.addCell(e4);
		table2.addCell(e5);
		table2.addCell(e6);
		table2.addCell(e7);
		table2.addCell(e8);*/
		
		if(goodsReceiveItemList!=null && goodsReceiveItemList.size()>0){
			
			for (int i = 0; i < goodsReceiveItemList.size(); i++) {
				GoodsReceiveItemTbl goodsItem = goodsReceiveItemList.get(i);
				sNo = sNo+1;
				//S.No.
				PdfPCell  sNoCell = new PdfPCell(new Paragraph(""+sNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				//Material Id
				if(goodsItem.getMsMatServiceHeaderSpTbl()!=null && !goodsItem.getMsMatServiceHeaderSpTbl().equals("")){
			    	matId	 	=	goodsItem.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
			    }
				PdfPCell  matIdCell = new PdfPCell(new Paragraph(""+matId ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
				//Materail Desc
				if(goodsItem.getMaterialServiceDesc()!=null && !goodsItem.getMaterialServiceDesc().equals("")){
			    	matDesc	 	=	goodsItem.getMaterialServiceDesc();
			    }
				PdfPCell  matDescCell = new PdfPCell(new Paragraph(""+matDesc ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			    //HSN Code
				hsnCode = "";
				if(goodsItem.getMsMatServiceHeaderSpTbl()!=null && goodsItem.getMsMatServiceHeaderSpTbl().getHsnCode()!=null){
					hsnCode = goodsItem.getMsMatServiceHeaderSpTbl().getHsnCode();
			    }
			    PdfPCell  hsnCodeCell = new PdfPCell(new Paragraph(""+hsnCode ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			    //Batch Number
			    batchNo	=	"";
			    if(goodsItem.getBatchNo()!=null && !goodsItem.getBatchNo().equals("")){
			    	batchNo	 	=	goodsItem.getBatchNo();
			    }
			    PdfPCell  batchNoCell = new PdfPCell(new Paragraph(""+batchNo ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			    //Expiry Date
			    if(goodsItem.getExpiryDate()!=null){
			    	expiryDate			=	goodsItem.getExpiryDate();
			    }
			    PdfPCell  expDateCell = new PdfPCell(new Paragraph(""+sdf.format(expiryDate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			    //Quantity
			    if(goodsItem.getAcctualQty()!=null){
			    	stockQuantity	=	goodsItem.getAcctualQty();
			    }
			    PdfPCell  qtyCell = new PdfPCell(new Paragraph(""+stockQuantity ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			    //Free Quantity
			    if(goodsItem.getFreeQuantity()!=null){
			    	freeQty	=	goodsItem.getFreeQuantity();
			    }
			    PdfPCell  freeQtyCell = new PdfPCell(new Paragraph(""+freeQty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			    //pack
			    if(goodsItem.getPack()!=null){
			    	pack	=	goodsItem.getPack();
			    }
			    PdfPCell  packCell = new PdfPCell(new Paragraph(""+pack ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			    //Total Qty
			    if(goodsItem.getQtyReceived()!=null){
			    	totalQty	=	goodsItem.getQtyReceived();
			    }
			    PdfPCell  totalQtyCell = new PdfPCell(new Paragraph(""+totalQty ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			   //Purchase rate
			    if(goodsItem.getPurcRate()!=null && goodsItem.getPack()!=null){
			    	purcRate	=	goodsItem.getPurcRate()/goodsItem.getPack();
			    }
			    PdfPCell  purcRateCell = new PdfPCell(new Paragraph(""+df.format(purcRate) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			    //MRP
			    if(goodsItem.getMrp()!=null){
			    	mrp	=	goodsItem.getMrp();
			    }
			    PdfPCell  mrpCell = new PdfPCell(new Paragraph(""+df.format(mrp) ,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			    
			    sNoCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				matIdCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				matDescCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				hsnCodeCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				batchNoCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				expDateCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				qtyCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				freeQtyCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				packCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				totalQtyCell.setHorizontalAlignment(PdfPCell.ALIGN_CENTER);
				purcRateCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				mrpCell.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
				
				table2.addCell(sNoCell);
				table2.addCell(matIdCell);
				table2.addCell(matDescCell);
				table2.addCell(hsnCodeCell);
				table2.addCell(batchNoCell);
				table2.addCell(expDateCell);
				table2.addCell(qtyCell);
				table2.addCell(freeQtyCell);
				table2.addCell(packCell);
				table2.addCell(totalQtyCell);
				table2.addCell(purcRateCell);
				table2.addCell(mrpCell);
			}
		 }
		document.add(table2);
		document.add(new Paragraph("\n"));
		/*float[] widthsDR12={0.40f,0.30f,0.15f};
		PdfPTable table22 = new PdfPTable(widthsDR12);
		table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table22.setWidthPercentage(100);
		Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		Paragraph r3 =new  Paragraph(""+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,12,Font.NORMAL,Color.BLACK));
		table22.addCell(r1);
		table22.addCell(r2);
		table22.addCell(r3);
		document.add(table22);
		document.add(new Paragraph("\n"));*/
		
		float[] widthsab={0.80f,0.40f};
		PdfPTable nestedCell = new PdfPTable(widthsab);
		nestedCell.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		
		PdfPTable table3 = new PdfPTable(2);
		table3.setWidthPercentage(100);
		PdfPCell m11 = null;
		PdfPCell m12 = new PdfPCell();
	
		
		if(remarks != null && !remarks.equals("") ) {
			m11	= new PdfPCell(new Paragraph("Remarks :"+remarks,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
			m11.setHorizontalAlignment(PdfPCell.ALIGN_LEFT);
		}else {
			m11	= new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
		}

		PdfPCell	ma1	= new PdfPCell(new Paragraph("Total Amount(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell ma2	= new PdfPCell(new Paragraph(""+df.format(grossAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
		ma1.disableBorderSide(Rectangle.BOX);
		ma2.disableBorderSide(Rectangle.BOX);
		ma2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		
		nestedCell.addCell(ma1);
		nestedCell.addCell(ma2);
	
		PdfPCell mb1	= new PdfPCell(new Paragraph("Handling Charges(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell mb2	= new PdfPCell(new Paragraph(""+df.format(handlingCharges),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
		mb1.disableBorderSide(Rectangle.BOX);
		mb2.disableBorderSide(Rectangle.BOX);
		mb2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		nestedCell.addCell(mb1);
		nestedCell.addCell(mb2);
		
		PdfPCell	mc1	= new PdfPCell(new Paragraph("DiscountAmount(Rs) ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell mc2	= new PdfPCell(new Paragraph(""+df.format(totDis),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
		mc1.disableBorderSide(Rectangle.BOX);
		mc2.disableBorderSide(Rectangle.BOX);
		mc2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		nestedCell.addCell(mc1);
		nestedCell.addCell(mc2);
		
		PdfPCell  n1 =new PdfPCell(new Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK)));
		PdfPCell md1	= new PdfPCell(new Paragraph("CGST  Amount(Rs) ",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell md2	= new PdfPCell(new Paragraph(""+df.format(cgstAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
		md1.disableBorderSide(Rectangle.BOX);
		md2.disableBorderSide(Rectangle.BOX);
		md2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		nestedCell.addCell(md1);
		nestedCell.addCell(md2);
		
		PdfPCell me1	= new PdfPCell(new Paragraph("SGST Amount(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell me2	= new PdfPCell(new Paragraph(""+df.format(sgstAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
		me1.disableBorderSide(Rectangle.BOX);
		me2.disableBorderSide(Rectangle.BOX);
		me2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		nestedCell.addCell(me1);
		nestedCell.addCell(me2);
		
		PdfPCell md4	= new PdfPCell(new Paragraph("IGST Amount(Rs)",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell md3	= new PdfPCell(new Paragraph(""+df.format(igstAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
		md4.disableBorderSide(Rectangle.BOX);
		md3.disableBorderSide(Rectangle.BOX);
		md3.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		nestedCell.addCell(md4);
		nestedCell.addCell(md3);
		
		PdfPCell mf1	= new PdfPCell(new Paragraph("Frieght",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell mf2	= new PdfPCell(new Paragraph(""+df.format(freight),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
		mf1.disableBorderSide(Rectangle.BOX);
		mf2.disableBorderSide(Rectangle.BOX);
		mf2.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		nestedCell.addCell(mf1);
		nestedCell.addCell(mf2);
		
		PdfPCell m21	= new PdfPCell(new Paragraph("Net Amount",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.BOLD,Color.BLACK)));
		PdfPCell m22	= new PdfPCell(new Paragraph(""+df.format(netAmt),FontFactory.getFont(FontFactory.TIMES_ROMAN,9,Font.BOLD,Color.BLACK)));
		m21.disableBorderSide(Rectangle.BOX);
		m22.disableBorderSide(Rectangle.BOX);
		m22.setHorizontalAlignment(PdfPCell.ALIGN_RIGHT);
		nestedCell.addCell(m21);
		nestedCell.addCell(m22);
		
		m11.disableBorderSide(Rectangle.BOX);
		m21.disableBorderSide(Rectangle.BOX);
		table3.addCell(m11);
		m12.addElement(nestedCell);
		m12.disableBorderSide(Rectangle.BOX);
		table3.addCell(m12);
		document.add(table3);
		document.add(new Paragraph("\n"));
		
		float[] widthsDR12={0.40f,0.30f,0.15f};
		PdfPTable table22 = new PdfPTable(widthsDR12);
		table22.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
		table22.setWidthPercentage(100);
		Paragraph r1 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		Paragraph r2 =new  Paragraph("",FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		Paragraph r3 =new  Paragraph(""+genBy,FontFactory.getFont(FontFactory.TIMES_ROMAN,10,Font.NORMAL,Color.BLACK));
		table22.addCell(r1);
		table22.addCell(r2);
		table22.addCell(r3);
		document.add(table22);
		document.add(new Paragraph("\n"));
		document.close();
	}catch(Exception e){
		util.printStackTraceMessage(e);
		log.error(e);
	}finally{
		if(session.isOpen()){
			goodsReceiveItemList.clear();
			session.close();
		}
		
	}
	return random4Digits+"-"+id;
}
	public boolean checkIsAnyItemApproved(String grnId) {
		log.info("======checkIsAnyItemApproved======="+grnId);
		Session session = null;
		boolean flag = false;
		try{
			if(grnId!=null){
				session = HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				Long count = (long) session.createQuery("select count(*) from GoodsReceiveItemTbl e where e.goodsReceiveHeaderTbl.materialDocumentId='"+grnId+"' and  e.isApproved=1  ").uniqueResult();
				if(count!=null && count>0)
					flag = true;
				session.getTransaction().commit();
			}
		}catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
		return flag;
	}
	public void updateDisApprovedFlag(String grnId, String genBy, GoodsInventoryReceivedInputVO vo,Integer lineItemNo) {
		log.info("======updateDisApprovedFlag======="+grnId);
		Session session = null;
		SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		//SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-yy hh:mm:ss aaa");
		long serverTime =	System.currentTimeMillis(); // Get current server time.
		java.util.Date resultdate 			=	new java.util.Date(serverTime);
		String todayTime = sdf2.format(resultdate);
		try{
			if(vo!=null){
				session = HibernateUtil.getSessionFactory().openSession();			
				session.beginTransaction();
				session.createQuery("update GoodsReceiveItemTbl e set e.isDisApproved=1, e.disApprovedDateTime='"+todayTime+"', e.disApprovedBy='"+genBy+"' where e.lineItemNo='"+lineItemNo+"' and e.goodsReceiveHeaderTbl.materialDocumentId='"+grnId+"' and e.msMatServiceHeaderSpTbl.materialServiceSpId='"+vo.getMaterialId()+"' ").executeUpdate();
				session.getTransaction().commit();
			}
		}catch (Exception e) {
			session.getTransaction().rollback();
			e.printStackTrace();
			log.error(e);
		}finally{
			if(session.isOpen()){
				session.close();
			}
		}
	}
		public ArrayList searchGoodsReceiveItemList(String grnId,Integer locId) {
			log.info("------: searchGoodsReceiveItemList :------");
			ArrayList list 				= 	new ArrayList();
			Session session 		=	HibernateUtil.getSessionFactory().openSession();
			try {
				session.beginTransaction();
				list					=	(ArrayList)session.createQuery("from GoodsReceiveItemTbl g where g.goodsReceiveHeaderTbl.materialDocumentId='"+grnId+"' and isDeleted=0 and g.masterLocationTbl.locationId="+locId+" order by  g.lineItemNo asc").list();
				session.getTransaction().commit();
			}catch(Exception e){
				session.getTransaction().rollback();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			return list;
		}
		public void updateGRHdrDisApprovedFlag(String grnId,Date disApprovedDate) {
			log.info("======updateGRHdrDisApprovedFlag======="+grnId);
			Session session = null;
			SimpleDateFormat sdf  = new SimpleDateFormat("yyyy-MM-dd");
			try{
				if(grnId!=null){
					session = HibernateUtil.getSessionFactory().openSession();			
					session.beginTransaction();
					session.createQuery("update GoodsReceiveHeaderTbl e set e.disApprovalFlag=1 , e.disApprovedDate='"+sdf.format(disApprovedDate)+"' where e.materialDocumentId='"+grnId+"'  ").executeUpdate();
					session.getTransaction().commit();
				}
			}catch (Exception e) {
				session.getTransaction().rollback();
				e.printStackTrace();
				log.error(e);
			}finally{
				if(session.isOpen()){
					session.close();
				}
			}
			
		}
}