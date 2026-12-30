// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeRestoreJobsResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public DescribeRestoreJobsResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>0ED92280-4363-57D3-A4D3-4D3FBC99B29F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The details of the restoration tasks.</p>
     */
    @NameInMap("RestoreJobs")
    public java.util.List<DescribeRestoreJobsResponseBodyRestoreJobs> restoreJobs;

    public static DescribeRestoreJobsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeRestoreJobsResponseBody self = new DescribeRestoreJobsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeRestoreJobsResponseBody setPageInfo(DescribeRestoreJobsResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public DescribeRestoreJobsResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public DescribeRestoreJobsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeRestoreJobsResponseBody setRestoreJobs(java.util.List<DescribeRestoreJobsResponseBodyRestoreJobs> restoreJobs) {
        this.restoreJobs = restoreJobs;
        return this;
    }
    public java.util.List<DescribeRestoreJobsResponseBodyRestoreJobs> getRestoreJobs() {
        return this.restoreJobs;
    }

    public static class DescribeRestoreJobsResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of restoration tasks returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number in a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of restoration tasks to return per page in a paging query. Default value: <strong>10</strong>, which indicates that 10 restoration tasks are displayed on each page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of restoration tasks returned.</p>
         * 
         * <strong>example:</strong>
         * <p>69</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static DescribeRestoreJobsResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeRestoreJobsResponseBodyPageInfo self = new DescribeRestoreJobsResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public DescribeRestoreJobsResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public DescribeRestoreJobsResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public DescribeRestoreJobsResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public DescribeRestoreJobsResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class DescribeRestoreJobsResponseBodyRestoreJobs extends TeaModel {
        /**
         * <p>The size of the backup file. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("ActualBytes")
        public Long actualBytes;

        /**
         * <p>The total amount of data that is successfully restored. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("BytesDone")
        public Long bytesDone;

        /**
         * <p>The total amount of data to be restored. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("BytesTotal")
        public Long bytesTotal;

        /**
         * <p>The ID of the client for the restoration task.</p>
         * 
         * <strong>example:</strong>
         * <p>c-000frxwusjauhp9ajpu6</p>
         */
        @NameInMap("ClientId")
        public String clientId;

        /**
         * <p>The timestamp when the restoration task was completed. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1583289054000</p>
         */
        @NameInMap("CompleteTime")
        public Long completeTime;

        /**
         * <p>The timestamp when the restoration task was created. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1583289052000</p>
         */
        @NameInMap("CreatedTime")
        public Long createdTime;

        /**
         * <p>The duration of the restoration task. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Duration")
        public Long duration;

        /**
         * <p>The number of restoration tasks that reported errors.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ErrorCount")
        public Long errorCount;

        /**
         * <p>The name of the CSV file that contains the list of files that failed to be restored.</p>
         * 
         * <strong>example:</strong>
         * <p>s-000f4wxm8f7gur6g2otm.csv</p>
         */
        @NameInMap("ErrorFile")
        public String errorFile;

        /**
         * <p>The URL used to download the CSV file that contains the failed restoration tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/home/user&quot;]</p>
         */
        @NameInMap("ErrorFileUrl")
        public String errorFileUrl;

        /**
         * <p>The error code of the restoration task.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        @NameInMap("ErrorType")
        public String errorType;

        /**
         * <p>The estimated completion timestamp of the ongoing restoration task. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1583299054</p>
         */
        @NameInMap("Eta")
        public Long eta;

        /**
         * <p>The directories excluded from the restored files. These directories are specified when the anti-ransomware protection policy is created and represent the directories that do not need to be protected.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/home/user&quot;]</p>
         */
        @NameInMap("Excludes")
        public String excludes;

        /**
         * <p>The exit code of the restoration task.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ExitCode")
        public String exitCode;

        /**
         * <p>The time when the restoration task was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-04-25T19:11Z</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The time when the restoration task was updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-04-25T19:11Z</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The original directory of the restored files. This directory is specified when the anti-ransomware protection policy is created and represents the directory to be protected.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/root/disk-uuid-test&quot;,&quot;/root/install.sh&quot;]</p>
         */
        @NameInMap("Includes")
        public String includes;

        /**
         * <p>The instance ID of the server whose data needs to be restored.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp12xnvdax6307gw****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The name of the server whose data needs to be restored.</p>
         * 
         * <strong>example:</strong>
         * <p>win2012-01</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The public IP address of the server whose data is restored.</p>
         * 
         * <strong>example:</strong>
         * <p>1.1.XX.XX</p>
         */
        @NameInMap("InternetIp")
        public String internetIp;

        /**
         * <p>The internal IP address of the server whose data needs to be restored.</p>
         * 
         * <strong>example:</strong>
         * <p>2.1.XX.XX</p>
         */
        @NameInMap("IntranetIp")
        public String intranetIp;

        /**
         * <p>The number of files that are successfully restored.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ItemsDone")
        public Long itemsDone;

        /**
         * <p>The total number of files to be restored.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ItemsTotal")
        public Long itemsTotal;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The progress percentage of the restoration task.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percentage")
        public Integer percentage;

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>0ED92280-4363-57D3-A4D3-4D3FBC99B29F</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <p>The ID of the restoration task.</p>
         * 
         * <strong>example:</strong>
         * <p>r-000gmcypy5dyf9ey3uv7</p>
         */
        @NameInMap("RestoreId")
        public String restoreId;

        /**
         * <p>The name of the restoration task.</p>
         * 
         * <strong>example:</strong>
         * <p>Restore</p>
         */
        @NameInMap("RestoreName")
        public String restoreName;

        /**
         * <p>The type of the restored file. Valid values:</p>
         * <ul>
         * <li><p><strong>ECS_FILE</strong>: Files from Elastic Compute Service (ECS) servers.</p>
         * </li>
         * <li><p><strong>FILE</strong>: Files from local servers.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ECS_FILE</p>
         */
        @NameInMap("RestoreType")
        public String restoreType;

        /**
         * <p>The hash value of the snapshot that stores the backup data when the server data is backed up.</p>
         * 
         * <strong>example:</strong>
         * <p>a3992de83f529b844135fe795d949181735a7d20e0ac8539485c61b7983e618f</p>
         */
        @NameInMap("SnapshotHash")
        public String snapshotHash;

        /**
         * <p>The ID of the snapshot that stores the backup data when the server data is backed up.</p>
         * 
         * <strong>example:</strong>
         * <p>s-000gmcypy5dy54e39yny</p>
         */
        @NameInMap("SnapshotId")
        public String snapshotId;

        /**
         * <p>The restoration version of the server data, which is the backup version.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-03-03 18:00</p>
         */
        @NameInMap("SnapshotVersion")
        public String snapshotVersion;

        /**
         * <p>The restored content.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;/home/admin&quot;,&quot;\\\\servername\\sharename&quot;]</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The ID of the anti-ransomware client that generated the backup data.</p>
         * 
         * <strong>example:</strong>
         * <p>c-000gmcypy5dyf9ey3uv7</p>
         */
        @NameInMap("SourceClientId")
        public String sourceClientId;

        /**
         * <p>The data restoration speed. Unit: bytes/s.</p>
         * 
         * <strong>example:</strong>
         * <p>25766558</p>
         */
        @NameInMap("Speed")
        public Long speed;

        /**
         * <p>The status of the data backup. Valid values:</p>
         * <ul>
         * <li><p><strong>RUNNING</strong>: The restoration task is running.</p>
         * </li>
         * <li><p><strong>COMPLETE</strong>: The restoration task is completed.</p>
         * </li>
         * <li><p><strong>FAILED</strong>: The restoration task failed.</p>
         * </li>
         * <li><p><strong>CANCELING</strong>: The restoration task is being canceled.</p>
         * </li>
         * <li><p><strong>CANCELED</strong>: The restoration task is canceled.</p>
         * </li>
         * <li><p><strong>PARTIAL_COMPLETE</strong>: The restoration task is partially completed.</p>
         * </li>
         * <li><p><strong>CREATED</strong>: The restoration task is created but not started.</p>
         * </li>
         * <li><p><strong>EXPIRED</strong>: The restoration task is not updated.</p>
         * </li>
         * <li><p><strong>QUEUED</strong>: The restoration task is queued for startup.</p>
         * </li>
         * <li><p><strong>CLIENT_DELETED</strong>: The anti-ransomware client is deleted, and the task failed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>COMPLETE</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The destination folder where the backup data is stored. After the restoration task is created, the backup data is restored to this folder.</p>
         * 
         * <strong>example:</strong>
         * <p>/home</p>
         */
        @NameInMap("Target")
        public String target;

        /**
         * <p>The timestamp when the backup task was last updated. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1583289054000</p>
         */
        @NameInMap("UpdatedTime")
        public Long updatedTime;

        /**
         * <p>The UUID of the server whose backup data needs to be restored.</p>
         * 
         * <strong>example:</strong>
         * <p>6E3DABB6-3F6A-40DB-9492-2C8B59C****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        /**
         * <p>The ID of the vault where the backup data is stored.</p>
         * 
         * <strong>example:</strong>
         * <p>v-000b0v0jqzmse2yz06zw</p>
         */
        @NameInMap("VaultId")
        public String vaultId;

        /**
         * <p>The region ID of the backup vault.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("VaultRegionId")
        public String vaultRegionId;

        public static DescribeRestoreJobsResponseBodyRestoreJobs build(java.util.Map<String, ?> map) throws Exception {
            DescribeRestoreJobsResponseBodyRestoreJobs self = new DescribeRestoreJobsResponseBodyRestoreJobs();
            return TeaModel.build(map, self);
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setActualBytes(Long actualBytes) {
            this.actualBytes = actualBytes;
            return this;
        }
        public Long getActualBytes() {
            return this.actualBytes;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setBytesDone(Long bytesDone) {
            this.bytesDone = bytesDone;
            return this;
        }
        public Long getBytesDone() {
            return this.bytesDone;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setBytesTotal(Long bytesTotal) {
            this.bytesTotal = bytesTotal;
            return this;
        }
        public Long getBytesTotal() {
            return this.bytesTotal;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setClientId(String clientId) {
            this.clientId = clientId;
            return this;
        }
        public String getClientId() {
            return this.clientId;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setCompleteTime(Long completeTime) {
            this.completeTime = completeTime;
            return this;
        }
        public Long getCompleteTime() {
            return this.completeTime;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setCreatedTime(Long createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public Long getCreatedTime() {
            return this.createdTime;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setDuration(Long duration) {
            this.duration = duration;
            return this;
        }
        public Long getDuration() {
            return this.duration;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setErrorCount(Long errorCount) {
            this.errorCount = errorCount;
            return this;
        }
        public Long getErrorCount() {
            return this.errorCount;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setErrorFile(String errorFile) {
            this.errorFile = errorFile;
            return this;
        }
        public String getErrorFile() {
            return this.errorFile;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setErrorFileUrl(String errorFileUrl) {
            this.errorFileUrl = errorFileUrl;
            return this;
        }
        public String getErrorFileUrl() {
            return this.errorFileUrl;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setErrorType(String errorType) {
            this.errorType = errorType;
            return this;
        }
        public String getErrorType() {
            return this.errorType;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setEta(Long eta) {
            this.eta = eta;
            return this;
        }
        public Long getEta() {
            return this.eta;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setExcludes(String excludes) {
            this.excludes = excludes;
            return this;
        }
        public String getExcludes() {
            return this.excludes;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setExitCode(String exitCode) {
            this.exitCode = exitCode;
            return this;
        }
        public String getExitCode() {
            return this.exitCode;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setIncludes(String includes) {
            this.includes = includes;
            return this;
        }
        public String getIncludes() {
            return this.includes;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setInternetIp(String internetIp) {
            this.internetIp = internetIp;
            return this;
        }
        public String getInternetIp() {
            return this.internetIp;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setIntranetIp(String intranetIp) {
            this.intranetIp = intranetIp;
            return this;
        }
        public String getIntranetIp() {
            return this.intranetIp;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setItemsDone(Long itemsDone) {
            this.itemsDone = itemsDone;
            return this;
        }
        public Long getItemsDone() {
            return this.itemsDone;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setItemsTotal(Long itemsTotal) {
            this.itemsTotal = itemsTotal;
            return this;
        }
        public Long getItemsTotal() {
            return this.itemsTotal;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setPercentage(Integer percentage) {
            this.percentage = percentage;
            return this;
        }
        public Integer getPercentage() {
            return this.percentage;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setRestoreId(String restoreId) {
            this.restoreId = restoreId;
            return this;
        }
        public String getRestoreId() {
            return this.restoreId;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setRestoreName(String restoreName) {
            this.restoreName = restoreName;
            return this;
        }
        public String getRestoreName() {
            return this.restoreName;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setRestoreType(String restoreType) {
            this.restoreType = restoreType;
            return this;
        }
        public String getRestoreType() {
            return this.restoreType;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setSnapshotHash(String snapshotHash) {
            this.snapshotHash = snapshotHash;
            return this;
        }
        public String getSnapshotHash() {
            return this.snapshotHash;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setSnapshotId(String snapshotId) {
            this.snapshotId = snapshotId;
            return this;
        }
        public String getSnapshotId() {
            return this.snapshotId;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setSnapshotVersion(String snapshotVersion) {
            this.snapshotVersion = snapshotVersion;
            return this;
        }
        public String getSnapshotVersion() {
            return this.snapshotVersion;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setSourceClientId(String sourceClientId) {
            this.sourceClientId = sourceClientId;
            return this;
        }
        public String getSourceClientId() {
            return this.sourceClientId;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setSpeed(Long speed) {
            this.speed = speed;
            return this;
        }
        public Long getSpeed() {
            return this.speed;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setTarget(String target) {
            this.target = target;
            return this;
        }
        public String getTarget() {
            return this.target;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setUpdatedTime(Long updatedTime) {
            this.updatedTime = updatedTime;
            return this;
        }
        public Long getUpdatedTime() {
            return this.updatedTime;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setVaultId(String vaultId) {
            this.vaultId = vaultId;
            return this;
        }
        public String getVaultId() {
            return this.vaultId;
        }

        public DescribeRestoreJobsResponseBodyRestoreJobs setVaultRegionId(String vaultRegionId) {
            this.vaultRegionId = vaultRegionId;
            return this;
        }
        public String getVaultRegionId() {
            return this.vaultRegionId;
        }

    }

}
