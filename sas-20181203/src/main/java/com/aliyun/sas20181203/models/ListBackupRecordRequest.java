// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListBackupRecordRequest extends TeaModel {
    /**
     * <p>The end time of the backup. The time is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1699600611000</p>
     */
    @NameInMap("BackupEndTime")
    public Long backupEndTime;

    /**
     * <p>The start time of the backup. The time is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1699514211000</p>
     */
    @NameInMap("BackupStartTime")
    public Long backupStartTime;

    /**
     * <p>The page number of the returned page. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The identification information of the server protected by the anti-ransomware policy that you want to query. You can enter the IP address or instance ID of the server.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.XX.XX</p>
     */
    @NameInMap("MachineRemark")
    public String machineRemark;

    /**
     * <p>The maximum number of entries to return on each page in a paging query. Default value: 20. If you leave this parameter empty, 20 entries are returned by default.</p>
     * <blockquote>
     * <p>Do not leave the PageSize parameter empty.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of backup task statuses. Valid values:</p>
     * <ul>
     * <li><strong>BACKUP_COMPLETE</strong>: Backup succeeded.</li>
     * <li><strong>BACKUP_FAILED</strong>: Backup failed.</li>
     * <li><strong>PARTIAL_COMPLETE</strong>: Backup partially succeeded.</li>
     * </ul>
     */
    @NameInMap("StatusList")
    public java.util.List<String> statusList;

    public static ListBackupRecordRequest build(java.util.Map<String, ?> map) throws Exception {
        ListBackupRecordRequest self = new ListBackupRecordRequest();
        return TeaModel.build(map, self);
    }

    public ListBackupRecordRequest setBackupEndTime(Long backupEndTime) {
        this.backupEndTime = backupEndTime;
        return this;
    }
    public Long getBackupEndTime() {
        return this.backupEndTime;
    }

    public ListBackupRecordRequest setBackupStartTime(Long backupStartTime) {
        this.backupStartTime = backupStartTime;
        return this;
    }
    public Long getBackupStartTime() {
        return this.backupStartTime;
    }

    public ListBackupRecordRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListBackupRecordRequest setMachineRemark(String machineRemark) {
        this.machineRemark = machineRemark;
        return this;
    }
    public String getMachineRemark() {
        return this.machineRemark;
    }

    public ListBackupRecordRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListBackupRecordRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListBackupRecordRequest setStatusList(java.util.List<String> statusList) {
        this.statusList = statusList;
        return this;
    }
    public java.util.List<String> getStatusList() {
        return this.statusList;
    }

}
