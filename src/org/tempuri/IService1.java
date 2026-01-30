/**
 * IService1.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public interface IService1 extends java.rmi.Remote {
    public java.lang.String[] getEmployees(java.lang.String address) throws java.rmi.RemoteException;
    public java.lang.String getTickets(java.lang.String address) throws java.rmi.RemoteException;
    public java.lang.String getRelationData(java.lang.String address, java.lang.String rtype) throws java.rmi.RemoteException;
    public void createRelation(java.lang.String address, java.lang.String rtype, java.lang.String data, java.lang.String id) throws java.rmi.RemoteException;
    public void createTicket(java.lang.String address, java.lang.String data) throws java.rmi.RemoteException;
    public void updateticket(java.lang.String id, java.lang.String data) throws java.rmi.RemoteException;
    public java.lang.String getTaskData(java.lang.String id, java.lang.String type) throws java.rmi.RemoteException;
    public void createTask(java.lang.String id, java.lang.String data, java.lang.String type) throws java.rmi.RemoteException;
    public void deleteTaskData(java.lang.String id) throws java.rmi.RemoteException;
    public void updateTaskData(java.lang.String id, java.lang.String data) throws java.rmi.RemoteException;
    public void updateRelationData(java.lang.String id, java.lang.String data) throws java.rmi.RemoteException;
    public void createEntity(java.lang.String name, java.lang.String chlid, java.lang.String profile) throws java.rmi.RemoteException;
    public java.lang.String getEntity(java.lang.String chlid) throws java.rmi.RemoteException;
    public java.lang.String getEvents(java.lang.String type, java.lang.String chlid) throws java.rmi.RemoteException;
    public java.lang.String getMyTasks(java.lang.String chlid, java.lang.String tasktype) throws java.rmi.RemoteException;
    public void createEvent(java.lang.String eventType, java.lang.String data, java.lang.String chlid) throws java.rmi.RemoteException;
    public void createNewTicket(java.lang.String tasktype, java.lang.String tsk, java.lang.String chlid) throws java.rmi.RemoteException;
    public void updateEvent(java.lang.String eventid, java.lang.String events) throws java.rmi.RemoteException;
    public void updateTask(java.lang.String taskid, java.lang.String task) throws java.rmi.RemoteException;
    public void deleteevent(java.lang.String eventid) throws java.rmi.RemoteException;
    public void deleteTask(java.lang.String id) throws java.rmi.RemoteException;
    public java.lang.String[] getEntityList() throws java.rmi.RemoteException;
    public void createRelationChlapp(java.lang.String sourceaddress, java.lang.String targetaddress, java.lang.String relationtype, java.lang.String data) throws java.rmi.RemoteException;
    public java.lang.String getEventCal(java.lang.String id) throws java.rmi.RemoteException;
    public void createNewEventcal(java.lang.String title, java.lang.String newEventDate, java.lang.String newEventTime, java.lang.Integer app, java.lang.Integer chlid, java.lang.String data) throws java.rmi.RemoteException;
    public void updateDiaryEventcal(java.lang.Integer id, java.util.Calendar datetime, java.lang.Integer time) throws java.rmi.RemoteException;
    public void updateEntity(java.lang.String id, java.lang.String profile) throws java.rmi.RemoteException;
    public void deleteEventCal(java.lang.String id) throws java.rmi.RemoteException;
    public void createHrdata(java.lang.Integer empid, java.lang.String profile, java.lang.String remarks, java.lang.String type) throws java.rmi.RemoteException;
    public void updateHrdata(java.lang.Integer id, java.lang.String profile) throws java.rmi.RemoteException;
    public void deleteHrdata(java.lang.Integer id) throws java.rmi.RemoteException;
    public java.lang.String getHrData(java.lang.Integer empid, java.lang.String type) throws java.rmi.RemoteException;
    public java.lang.String getHrDataByType(java.lang.String type) throws java.rmi.RemoteException;
    public java.lang.String getHrDataByempid(java.lang.Integer empid) throws java.rmi.RemoteException;
    public void createdutyroster(java.lang.Integer empid, java.lang.String date, java.lang.String shifttype, java.lang.String depttype, java.lang.String status, java.lang.String dept) throws java.rmi.RemoteException;
    public void updatedudtyroster(java.lang.Integer dbid, java.lang.Integer empid, java.lang.String date, java.lang.String shifttype, java.lang.String depttype, java.lang.String status, java.lang.String dept) throws java.rmi.RemoteException;
    public void updatedudtyrosterstatus(java.lang.Integer dbid, java.lang.String status) throws java.rmi.RemoteException;
    public void deletedudtyroster(java.lang.Integer dbid) throws java.rmi.RemoteException;
    public java.lang.String getDutyroser() throws java.rmi.RemoteException;
    public java.lang.String createDoctorLeave(java.lang.String doctorid, java.lang.String date, java.lang.String starttime, java.lang.String endtime, java.lang.String leavetype, java.lang.String leaveprofile) throws java.rmi.RemoteException;
    public java.lang.String updatedoctorsleave(java.lang.Integer id, java.lang.String doctorid, java.lang.String date, java.lang.String starttime, java.lang.String endtime, java.lang.String leavetype, java.lang.String leaveprofile) throws java.rmi.RemoteException;
    public java.lang.String deleteDoctorleave(java.lang.Integer id) throws java.rmi.RemoteException;
    public java.lang.String getEmpstatus(java.lang.Integer empid, java.util.Calendar dt) throws java.rmi.RemoteException;
    public java.lang.String getDoctorStatus(java.lang.String doctorsid, java.lang.String date) throws java.rmi.RemoteException;
    public java.lang.String getDoctorStatuswithdate(java.lang.String doctorsid, java.util.Calendar startdatetime, java.util.Calendar enddatetime) throws java.rmi.RemoteException;
    public java.lang.String getDoctorStatuswithdatestring(java.lang.String doctorsid, java.lang.String startdatetime, java.lang.String enddatetime) throws java.rmi.RemoteException;
    public java.lang.String getDoctorleaves() throws java.rmi.RemoteException;
}
