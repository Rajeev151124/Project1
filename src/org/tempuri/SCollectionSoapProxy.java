package org.tempuri;

public class SCollectionSoapProxy implements org.tempuri.SCollectionSoap {
  private String _endpoint = null;
  private org.tempuri.SCollectionSoap sCollectionSoap = null;
  
  public SCollectionSoapProxy() {
    _initSCollectionSoapProxy();
  }
  
  public SCollectionSoapProxy(String endpoint) {
    _endpoint = endpoint;
    _initSCollectionSoapProxy();
  }
  
  private void _initSCollectionSoapProxy() {
    try {
      sCollectionSoap = (new org.tempuri.SCollectionLocator()).getSCollectionSoap();
      if (sCollectionSoap != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)sCollectionSoap)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)sCollectionSoap)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (sCollectionSoap != null)
      ((javax.xml.rpc.Stub)sCollectionSoap)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public org.tempuri.SCollectionSoap getSCollectionSoap() {
    if (sCollectionSoap == null)
      _initSCollectionSoapProxy();
    return sCollectionSoap;
  }
  
  public java.lang.String setContainerDetails(java.lang.String XMLData) throws java.rmi.RemoteException{
    if (sCollectionSoap == null)
      _initSCollectionSoapProxy();
    return sCollectionSoap.setContainerDetails(XMLData);
  }
  
  public java.lang.String getContainerDetails(java.lang.String orderID, java.lang.String episodeID, java.lang.String patientID) throws java.rmi.RemoteException{
    if (sCollectionSoap == null)
      _initSCollectionSoapProxy();
    return sCollectionSoap.getContainerDetails(orderID, episodeID, patientID);
  }
  
  
}