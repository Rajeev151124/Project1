package org.tempuri;

public class IService1Proxy implements org.tempuri.IService1 {
  private String _endpoint = null;
  private org.tempuri.IService1 iService1 = null;
  
  public IService1Proxy() {
    _initIService1Proxy();
  }
  
  public IService1Proxy(String endpoint) {
    _endpoint = endpoint;
    _initIService1Proxy();
  }
  
  private void _initIService1Proxy() {
    try {
      iService1 = (new org.tempuri.Service1Locator()).getBasicHttpBinding_IService1();
      if (iService1 != null) {
        if (_endpoint != null)
          ((javax.xml.rpc.Stub)iService1)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
        else
          _endpoint = (String)((javax.xml.rpc.Stub)iService1)._getProperty("javax.xml.rpc.service.endpoint.address");
      }
      
    }
    catch (javax.xml.rpc.ServiceException serviceException) {}
  }
  
  public String getEndpoint() {
    return _endpoint;
  }
  
  public void setEndpoint(String endpoint) {
    _endpoint = endpoint;
    if (iService1 != null)
      ((javax.xml.rpc.Stub)iService1)._setProperty("javax.xml.rpc.service.endpoint.address", _endpoint);
    
  }
  
  public org.tempuri.IService1 getIService1() {
    if (iService1 == null)
      _initIService1Proxy();
    return iService1;
  }
  
  public java.lang.String[] getEmployees(java.lang.String address) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getEmployees(address);
  }
  
  public java.lang.String getTickets(java.lang.String address) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getTickets(address);
  }
  
  public java.lang.String getRelationData(java.lang.String address, java.lang.String rtype) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getRelationData(address, rtype);
  }
  
  public void createRelation(java.lang.String address, java.lang.String rtype, java.lang.String data, java.lang.String id) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.createRelation(address, rtype, data, id);
  }
  
  public void createTicket(java.lang.String address, java.lang.String data) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.createTicket(address, data);
  }
  
  public void updateticket(java.lang.String id, java.lang.String data) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.updateticket(id, data);
  }
  
  public java.lang.String getTaskData(java.lang.String id, java.lang.String type) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getTaskData(id, type);
  }
  
  public void createTask(java.lang.String id, java.lang.String data, java.lang.String type) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.createTask(id, data, type);
  }
  
  public void deleteTaskData(java.lang.String id) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.deleteTaskData(id);
  }
  
  public void updateTaskData(java.lang.String id, java.lang.String data) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.updateTaskData(id, data);
  }
  
  public void updateRelationData(java.lang.String id, java.lang.String data) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.updateRelationData(id, data);
  }
  
  public void createEntity(java.lang.String name, java.lang.String chlid, java.lang.String profile) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.createEntity(name, chlid, profile);
  }
  
  public java.lang.String getEntity(java.lang.String chlid) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getEntity(chlid);
  }
  
  public java.lang.String getEvents(java.lang.String type, java.lang.String chlid) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getEvents(type, chlid);
  }
  
  public java.lang.String getMyTasks(java.lang.String chlid, java.lang.String tasktype) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getMyTasks(chlid, tasktype);
  }
  
  public void createEvent(java.lang.String eventType, java.lang.String data, java.lang.String chlid) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.createEvent(eventType, data, chlid);
  }
  
  public void createNewTicket(java.lang.String tasktype, java.lang.String tsk, java.lang.String chlid) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.createNewTicket(tasktype, tsk, chlid);
  }
  
  public void updateEvent(java.lang.String eventid, java.lang.String events) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.updateEvent(eventid, events);
  }
  
  public void updateTask(java.lang.String taskid, java.lang.String task) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.updateTask(taskid, task);
  }
  
  public void deleteevent(java.lang.String eventid) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.deleteevent(eventid);
  }
  
  public void deleteTask(java.lang.String id) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.deleteTask(id);
  }
  
  public java.lang.String[] getEntityList() throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getEntityList();
  }
  
  public void createRelationChlapp(java.lang.String sourceaddress, java.lang.String targetaddress, java.lang.String relationtype, java.lang.String data) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.createRelationChlapp(sourceaddress, targetaddress, relationtype, data);
  }
  
  public java.lang.String getEventCal(java.lang.String id) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getEventCal(id);
  }
  
  public void createNewEventcal(java.lang.String title, java.lang.String newEventDate, java.lang.String newEventTime, java.lang.Integer app, java.lang.Integer chlid, java.lang.String data) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.createNewEventcal(title, newEventDate, newEventTime, app, chlid, data);
  }
  
  public void updateDiaryEventcal(java.lang.Integer id, java.util.Calendar datetime, java.lang.Integer time) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.updateDiaryEventcal(id, datetime, time);
  }
  
  public void updateEntity(java.lang.String id, java.lang.String profile) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.updateEntity(id, profile);
  }
  
  public void deleteEventCal(java.lang.String id) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.deleteEventCal(id);
  }
  
  public void createHrdata(java.lang.Integer empid, java.lang.String profile, java.lang.String remarks, java.lang.String type) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.createHrdata(empid, profile, remarks, type);
  }
  
  public void updateHrdata(java.lang.Integer id, java.lang.String profile) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.updateHrdata(id, profile);
  }
  
  public void deleteHrdata(java.lang.Integer id) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.deleteHrdata(id);
  }
  
  public java.lang.String getHrData(java.lang.Integer empid, java.lang.String type) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getHrData(empid, type);
  }
  
  public java.lang.String getHrDataByType(java.lang.String type) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getHrDataByType(type);
  }
  
  public java.lang.String getHrDataByempid(java.lang.Integer empid) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getHrDataByempid(empid);
  }
  
  public void createdutyroster(java.lang.Integer empid, java.lang.String date, java.lang.String shifttype, java.lang.String depttype, java.lang.String status, java.lang.String dept) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.createdutyroster(empid, date, shifttype, depttype, status, dept);
  }
  
  public void updatedudtyroster(java.lang.Integer dbid, java.lang.Integer empid, java.lang.String date, java.lang.String shifttype, java.lang.String depttype, java.lang.String status, java.lang.String dept) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.updatedudtyroster(dbid, empid, date, shifttype, depttype, status, dept);
  }
  
  public void updatedudtyrosterstatus(java.lang.Integer dbid, java.lang.String status) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.updatedudtyrosterstatus(dbid, status);
  }
  
  public void deletedudtyroster(java.lang.Integer dbid) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    iService1.deletedudtyroster(dbid);
  }
  
  public java.lang.String getDutyroser() throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getDutyroser();
  }
  
  public java.lang.String createDoctorLeave(java.lang.String doctorid, java.lang.String date, java.lang.String starttime, java.lang.String endtime, java.lang.String leavetype, java.lang.String leaveprofile) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.createDoctorLeave(doctorid, date, starttime, endtime, leavetype, leaveprofile);
  }
  
  public java.lang.String updatedoctorsleave(java.lang.Integer id, java.lang.String doctorid, java.lang.String date, java.lang.String starttime, java.lang.String endtime, java.lang.String leavetype, java.lang.String leaveprofile) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.updatedoctorsleave(id, doctorid, date, starttime, endtime, leavetype, leaveprofile);
  }
  
  public java.lang.String deleteDoctorleave(java.lang.Integer id) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.deleteDoctorleave(id);
  }
  
  public java.lang.String getEmpstatus(java.lang.Integer empid, java.util.Calendar dt) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getEmpstatus(empid, dt);
  }
  
  public java.lang.String getDoctorStatus(java.lang.String doctorsid, java.lang.String date) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getDoctorStatus(doctorsid, date);
  }
  
  public java.lang.String getDoctorStatuswithdate(java.lang.String doctorsid, java.util.Calendar startdatetime, java.util.Calendar enddatetime) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getDoctorStatuswithdate(doctorsid, startdatetime, enddatetime);
  }
  
  public java.lang.String getDoctorStatuswithdatestring(java.lang.String doctorsid, java.lang.String startdatetime, java.lang.String enddatetime) throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getDoctorStatuswithdatestring(doctorsid, startdatetime, enddatetime);
  }
  
  public java.lang.String getDoctorleaves() throws java.rmi.RemoteException{
    if (iService1 == null)
      _initIService1Proxy();
    return iService1.getDoctorleaves();
  }
  
  
}