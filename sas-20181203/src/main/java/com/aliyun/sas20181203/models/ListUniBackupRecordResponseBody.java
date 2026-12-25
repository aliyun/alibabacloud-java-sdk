// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListUniBackupRecordResponseBody extends TeaModel {
    /**
     * <p>The page information during paging in a paged query.</p>
     */
    @NameInMap("PageInfo")
    public ListUniBackupRecordResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>09969D2C-4FAD-429E-BFBF-9A60DEF8****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of database backup records.</p>
     * <blockquote>
     * <p>If the list is empty, it indicates that the current account has no anti-ransomware database backup records. Backup records are queried by Security Center from the Hybrid Backup Recovery (HBR) service. If the anti-ransomware feature is not activated or no database backups are created for the server, this field returns an empty array.</p>
     * </blockquote>
     */
    @NameInMap("UniBackupRecordList")
    public java.util.List<ListUniBackupRecordResponseBodyUniBackupRecordList> uniBackupRecordList;

    public static ListUniBackupRecordResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListUniBackupRecordResponseBody self = new ListUniBackupRecordResponseBody();
        return TeaModel.build(map, self);
    }

    public ListUniBackupRecordResponseBody setPageInfo(ListUniBackupRecordResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListUniBackupRecordResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListUniBackupRecordResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListUniBackupRecordResponseBody setUniBackupRecordList(java.util.List<ListUniBackupRecordResponseBodyUniBackupRecordList> uniBackupRecordList) {
        this.uniBackupRecordList = uniBackupRecordList;
        return this;
    }
    public java.util.List<ListUniBackupRecordResponseBodyUniBackupRecordList> getUniBackupRecordList() {
        return this.uniBackupRecordList;
    }

    public static class ListUniBackupRecordResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries displayed on the current page during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The page number of the current page displayed during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The amount of statistics information displayed per page during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of returned entries.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListUniBackupRecordResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListUniBackupRecordResponseBodyPageInfo self = new ListUniBackupRecordResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListUniBackupRecordResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListUniBackupRecordResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListUniBackupRecordResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListUniBackupRecordResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class ListUniBackupRecordResponseBodyUniBackupRecordList extends TeaModel {
        /**
         * <p>The end time of the backup. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1729071307</p>
         */
        @NameInMap("BackupEndTime")
        public Long backupEndTime;

        /**
         * <p>The start time of the backup. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1729071306</p>
         */
        @NameInMap("BackupStartTime")
        public Long backupStartTime;

        /**
         * <p>The name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>test_MySQL11</p>
         */
        @NameInMap("DatabaseName")
        public String databaseName;

        /**
         * <p>The database type. Valid values:</p>
         * <ul>
         * <li><strong>MYSQL</strong></li>
         * <li><strong>ORACLE</strong></li>
         * <li><strong>MSSQL</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MYSQL</p>
         */
        @NameInMap("DatabaseType")
        public String databaseType;

        /**
         * <p>The list of backup error messages.</p>
         */
        @NameInMap("ErrorMessageList")
        public java.util.List<String> errorMessageList;

        /**
         * <p>The instance ID of the server.</p>
         * 
         * <strong>example:</strong>
         * <p>i-2zee6ru2t8xbzix6****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The name of the server.</p>
         * 
         * <strong>example:</strong>
         * <p>launch-advisor-20190410</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The unique ID of the database instance on the server.</p>
         * 
         * <strong>example:</strong>
         * <p>18d04f2a496811ef800000163e13****</p>
         */
        @NameInMap("InstanceUuid")
        public String instanceUuid;

        /**
         * <p>The public IP address of the server.</p>
         * 
         * <strong>example:</strong>
         * <p>1.1.1.1</p>
         */
        @NameInMap("InternetIp")
        public String internetIp;

        /**
         * <p>The private IP address of the server.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.1.1</p>
         */
        @NameInMap("IntranetIp")
        public String intranetIp;

        /**
         * <p>The IP address of the server.</p>
         * <blockquote>
         * <p>If a public IP address exists, this value is the public IP address. If no public IP address exists but a private IP address exists, this value is the private IP address.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1.1.1.1</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The region ID of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The backup status. Valid values:</p>
         * <ul>
         * <li><strong>completed</strong>: Successful.</li>
         * <li><strong>error</strong>: Failed.</li>
         * <li><strong>canceled</strong>: Canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
         */
        @NameInMap("State")
        public String state;

        /**
         * <p>The backup type. Valid values:</p>
         * <ul>
         * <li><em>full</em>: Full backup.</li>
         * <li><em>incremental</em>: Incremental backup.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>full</p>
         */
        @NameInMap("Subtype")
        public String subtype;

        /**
         * <p>The UUID of the server.</p>
         * 
         * <strong>example:</strong>
         * <p>5d13e7cf-8074-4ffe-ab3b-1046565a****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        public static ListUniBackupRecordResponseBodyUniBackupRecordList build(java.util.Map<String, ?> map) throws Exception {
            ListUniBackupRecordResponseBodyUniBackupRecordList self = new ListUniBackupRecordResponseBodyUniBackupRecordList();
            return TeaModel.build(map, self);
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setBackupEndTime(Long backupEndTime) {
            this.backupEndTime = backupEndTime;
            return this;
        }
        public Long getBackupEndTime() {
            return this.backupEndTime;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setBackupStartTime(Long backupStartTime) {
            this.backupStartTime = backupStartTime;
            return this;
        }
        public Long getBackupStartTime() {
            return this.backupStartTime;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setDatabaseType(String databaseType) {
            this.databaseType = databaseType;
            return this;
        }
        public String getDatabaseType() {
            return this.databaseType;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setErrorMessageList(java.util.List<String> errorMessageList) {
            this.errorMessageList = errorMessageList;
            return this;
        }
        public java.util.List<String> getErrorMessageList() {
            return this.errorMessageList;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setInstanceUuid(String instanceUuid) {
            this.instanceUuid = instanceUuid;
            return this;
        }
        public String getInstanceUuid() {
            return this.instanceUuid;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setInternetIp(String internetIp) {
            this.internetIp = internetIp;
            return this;
        }
        public String getInternetIp() {
            return this.internetIp;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setIntranetIp(String intranetIp) {
            this.intranetIp = intranetIp;
            return this;
        }
        public String getIntranetIp() {
            return this.intranetIp;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setSubtype(String subtype) {
            this.subtype = subtype;
            return this;
        }
        public String getSubtype() {
            return this.subtype;
        }

        public ListUniBackupRecordResponseBodyUniBackupRecordList setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

    }

}
