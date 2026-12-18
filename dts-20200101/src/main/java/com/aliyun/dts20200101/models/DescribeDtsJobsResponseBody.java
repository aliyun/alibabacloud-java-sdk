// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dts20200101.models;

import com.aliyun.tea.*;

public class DescribeDtsJobsResponseBody extends TeaModel {
    /**
     * <p>The list of tasks and the execution details of each task.</p>
     */
    @NameInMap("DtsJobList")
    public java.util.List<DescribeDtsJobsResponseBodyDtsJobList> dtsJobList;

    /**
     * <p>The dynamic error code. This parameter is being deprecated.</p>
     * 
     * <strong>example:</strong>
     * <p>403</p>
     */
    @NameInMap("DynamicCode")
    public String dynamicCode;

    /**
     * <p>The dynamic error message, which is used to replace the <strong>%s</strong> variable in the <strong>ErrMessage</strong> parameter.</p>
     * <blockquote>
     * <p>If <strong>ErrMessage</strong> returns <strong>The Value of Input Parameter %s is not valid</strong> and <strong>DynamicMessage</strong> returns <strong>Type</strong>, the specified request parameter <strong>Type</strong> is invalid.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Type</p>
     */
    @NameInMap("DynamicMessage")
    public String dynamicMessage;

    /**
     * <p>The error code returned if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InternalError</p>
     */
    @NameInMap("ErrCode")
    public String errCode;

    /**
     * <p>The error message returned if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The Value of Input Parameter %s is not valid.</p>
     */
    @NameInMap("ErrMessage")
    public String errMessage;

    /**
     * <p>The list of tasks and the execution details of each task.</p>
     */
    @NameInMap("EtlDemoList")
    public java.util.List<DescribeDtsJobsResponseBodyEtlDemoList> etlDemoList;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The maximum number of records that can be displayed on the current page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageRecordCount")
    public Integer pageRecordCount;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>621BB4F8-3016-4FAA-8D5A-5D3163CC****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of DTS instances that meet the specified conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>15</p>
     */
    @NameInMap("TotalRecordCount")
    public Integer totalRecordCount;

    public static DescribeDtsJobsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDtsJobsResponseBody self = new DescribeDtsJobsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDtsJobsResponseBody setDtsJobList(java.util.List<DescribeDtsJobsResponseBodyDtsJobList> dtsJobList) {
        this.dtsJobList = dtsJobList;
        return this;
    }
    public java.util.List<DescribeDtsJobsResponseBodyDtsJobList> getDtsJobList() {
        return this.dtsJobList;
    }

    public DescribeDtsJobsResponseBody setDynamicCode(String dynamicCode) {
        this.dynamicCode = dynamicCode;
        return this;
    }
    public String getDynamicCode() {
        return this.dynamicCode;
    }

    public DescribeDtsJobsResponseBody setDynamicMessage(String dynamicMessage) {
        this.dynamicMessage = dynamicMessage;
        return this;
    }
    public String getDynamicMessage() {
        return this.dynamicMessage;
    }

    public DescribeDtsJobsResponseBody setErrCode(String errCode) {
        this.errCode = errCode;
        return this;
    }
    public String getErrCode() {
        return this.errCode;
    }

    public DescribeDtsJobsResponseBody setErrMessage(String errMessage) {
        this.errMessage = errMessage;
        return this;
    }
    public String getErrMessage() {
        return this.errMessage;
    }

    public DescribeDtsJobsResponseBody setEtlDemoList(java.util.List<DescribeDtsJobsResponseBodyEtlDemoList> etlDemoList) {
        this.etlDemoList = etlDemoList;
        return this;
    }
    public java.util.List<DescribeDtsJobsResponseBodyEtlDemoList> getEtlDemoList() {
        return this.etlDemoList;
    }

    public DescribeDtsJobsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DescribeDtsJobsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDtsJobsResponseBody setPageRecordCount(Integer pageRecordCount) {
        this.pageRecordCount = pageRecordCount;
        return this;
    }
    public Integer getPageRecordCount() {
        return this.pageRecordCount;
    }

    public DescribeDtsJobsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeDtsJobsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeDtsJobsResponseBody setTotalRecordCount(Integer totalRecordCount) {
        this.totalRecordCount = totalRecordCount;
        return this;
    }
    public Integer getTotalRecordCount() {
        return this.totalRecordCount;
    }

    public static class DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus extends TeaModel {
        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>framework: DTS-31009: In process of processing data ****</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>Specifies whether the instance specifications need to be upgraded. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("NeedUpgrade")
        public Boolean needUpgrade;

        /**
         * <p>The progress of the task, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>85</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of tables that have been migrated.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of the task. For more information, see the description of the <strong>Status</strong> request parameter in this operation.</p>
         * 
         * <strong>example:</strong>
         * <p>Migrating</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus self = new DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus setNeedUpgrade(Boolean needUpgrade) {
            this.needUpgrade = needUpgrade;
            return this;
        }
        public Boolean getNeedUpgrade() {
            return this.needUpgrade;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus extends TeaModel {
        /**
         * <p>The error message returned when the ETL task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The task has failed for too long and cannot be recovered</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of the ETL task. Unit: %.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of records that have been processed by the ETL task.</p>
         * 
         * <strong>example:</strong>
         * <p>0/0</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of the ETL task. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Migrating</strong>: Running.</li>
         * <li><strong>Failed</strong>: Execution failed.</li>
         * <li><strong>Finished</strong>: Completed.</li>
         * <li><strong>Catched</strong>: No latency.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus self = new DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus extends TeaModel {
        /**
         * <p>The error message returned when full data migration or initial full data synchronization fails.</p>
         * 
         * <strong>example:</strong>
         * <p>java.lang.NumberFormatException: For input string: &quot;&quot;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of full data migration or initial full data synchronization. Unit: %.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of records that have been migrated or initialized during full data migration or initial full data synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>44755</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of full data migration or initial full data synchronization. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Migrating</strong>: Migrating or initializing.</li>
         * <li><strong>Failed</strong>: Migration or initialization failed.</li>
         * <li><strong>Finished</strong>: Migration or initialization completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus self = new DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus extends TeaModel {
        /**
         * <p>The error message returned when incremental data migration or synchronization fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The task has failed for too long and cannot be recovered</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>Indicates whether the instance specifications need to be upgraded. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * <blockquote>
         * <p>To upgrade the instance specifications, call the <a href="https://help.aliyun.com/document_detail/281093.html">TransferInstanceClass</a> operation.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedUpgrade")
        public Boolean needUpgrade;

        /**
         * <p>The progress of incremental data migration or synchronization. Unit: %.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of records that have been migrated or synchronized during incremental data migration or synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>0/0</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of incremental data migration or synchronization. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Migrating</strong>: Migrating or synchronizing.</li>
         * <li><strong>Failed</strong>: Migration or synchronization failed.</li>
         * <li><strong>Finished</strong>: Migration or synchronization completed.</li>
         * <li><strong>Catched</strong>: No latency.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Catched</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus self = new DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus setNeedUpgrade(Boolean needUpgrade) {
            this.needUpgrade = needUpgrade;
            return this;
        }
        public Boolean getNeedUpgrade() {
            return this.needUpgrade;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint extends TeaModel {
        /**
         * <p>The name of the database to which the migrated objects belong in the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstestdata</p>
         */
        @NameInMap("DatabaseName")
        public String databaseName;

        /**
         * <p>The database engine of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("EngineName")
        public String engineName;

        /**
         * <p>The instance ID of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1imrtn6fq7h****</p>
         */
        @NameInMap("InstanceID")
        public String instanceID;

        /**
         * <p>The destination instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The endpoint of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.88.***</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The SID of the Oracle database.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>EngineName</strong> parameter of the destination instance is set to <strong>Oracle</strong> and the Oracle database is a non-RAC instance.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testsid</p>
         */
        @NameInMap("OracleSID")
        public String oracleSID;

        /**
         * <p>The database service port of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        @NameInMap("Port")
        public String port;

        /**
         * <p>The region where the destination instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>Indicates whether to use an SSL-encrypted connection. Valid values:</p>
         * <ul>
         * <li><strong>DISABLE</strong>: Do not use an SSL-encrypted connection.</li>
         * <li><strong>ENABLE_WITH_CERTIFICATE</strong>: Use an SSL-encrypted connection and upload a CA certificate.</li>
         * <li><strong>ENABLE_ONLY_4_MONGODB_ALTAS</strong>: Use an SSL-encrypted connection to connect to AWS MongoDB Atlas.</li>
         * <li><strong>ENABLE_ONLY_4_KAFKA_SCRAM_SHA_256</strong>: Use SCRAM-SHA-256 to connect to Kafka.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DISABLE</p>
         */
        @NameInMap("SslSolutionEnum")
        public String sslSolutionEnum;

        /**
         * <p>The database account of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstest</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint self = new DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint setEngineName(String engineName) {
            this.engineName = engineName;
            return this;
        }
        public String getEngineName() {
            return this.engineName;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint setInstanceID(String instanceID) {
            this.instanceID = instanceID;
            return this;
        }
        public String getInstanceID() {
            return this.instanceID;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint setOracleSID(String oracleSID) {
            this.oracleSID = oracleSID;
            return this;
        }
        public String getOracleSID() {
            return this.oracleSID;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint setPort(String port) {
            this.port = port;
            return this;
        }
        public String getPort() {
            return this.port;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint setSslSolutionEnum(String sslSolutionEnum) {
            this.sslSolutionEnum = sslSolutionEnum;
            return this;
        }
        public String getSslSolutionEnum() {
            return this.sslSolutionEnum;
        }

        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListErrorDetails extends TeaModel {
        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-31009</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The URL of the help document.</p>
         * 
         * <strong>example:</strong>
         * <p>https://<strong>.ali</strong>.com/**</p>
         */
        @NameInMap("HelpUrl")
        public String helpUrl;

        public static DescribeDtsJobsResponseBodyDtsJobListErrorDetails build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListErrorDetails self = new DescribeDtsJobsResponseBodyDtsJobListErrorDetails();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListErrorDetails setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public DescribeDtsJobsResponseBodyDtsJobListErrorDetails setHelpUrl(String helpUrl) {
            this.helpUrl = helpUrl;
            return this;
        }
        public String getHelpUrl() {
            return this.helpUrl;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus extends TeaModel {
        /**
         * <p>Specifies whether migration switchover can be performed. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is used by the one-click upgrade feature of PolarDB.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("CanSwitch")
        public Boolean canSwitch;

        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>java.lang.NumberFormatException: For input string: &quot;&quot;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of the full data verification task, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The progress details of the full data verification task.</p>
         * 
         * <strong>example:</strong>
         * <p>1 rows/s (row: 5/5, table: 1/1)</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of the full data check task. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Failed</strong>: Failed.</li>
         * <li><strong>Finished</strong>: Finished.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Checking</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus self = new DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus setCanSwitch(Boolean canSwitch) {
            this.canSwitch = canSwitch;
            return this;
        }
        public Boolean getCanSwitch() {
            return this.canSwitch;
        }

        public DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus extends TeaModel {
        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>java.lang.NumberFormatException: For input string: &quot;&quot;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of the incremental data verification task, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The progress details of the incremental data verification task.</p>
         * 
         * <strong>example:</strong>
         * <p>1 rows/s (row: 5/5, table: 1/1)</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of the incremental data check task. Valid values:</p>
         * <ul>
         * <li><strong>Catched</strong>: No latency.</li>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Failed</strong>: Failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Checking</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus self = new DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListMigrationMode extends TeaModel {
        /**
         * <p>Indicates whether to perform full data migration or initial full data synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DataInitialization")
        public Boolean dataInitialization;

        /**
         * <p>Indicates whether to perform incremental data migration or synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DataSynchronization")
        public Boolean dataSynchronization;

        /**
         * <p>Specifies whether full data validation is performed. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("FullDataCheck")
        public Boolean fullDataCheck;

        /**
         * <p>Specifies whether incremental data validation is performed. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IncDataCheck")
        public Boolean incDataCheck;

        /**
         * <p>Indicates whether to perform schema verification. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("StructureDataCheck")
        public Boolean structureDataCheck;

        /**
         * <p>Indicates whether to perform schema migration or initial schema synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("StructureInitialization")
        public Boolean structureInitialization;

        /**
         * <p>Indicates whether the time window verification module is available.</p>
         */
        @NameInMap("TimeWindowCheck")
        public Boolean timeWindowCheck;

        public static DescribeDtsJobsResponseBodyDtsJobListMigrationMode build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListMigrationMode self = new DescribeDtsJobsResponseBodyDtsJobListMigrationMode();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListMigrationMode setDataInitialization(Boolean dataInitialization) {
            this.dataInitialization = dataInitialization;
            return this;
        }
        public Boolean getDataInitialization() {
            return this.dataInitialization;
        }

        public DescribeDtsJobsResponseBodyDtsJobListMigrationMode setDataSynchronization(Boolean dataSynchronization) {
            this.dataSynchronization = dataSynchronization;
            return this;
        }
        public Boolean getDataSynchronization() {
            return this.dataSynchronization;
        }

        public DescribeDtsJobsResponseBodyDtsJobListMigrationMode setFullDataCheck(Boolean fullDataCheck) {
            this.fullDataCheck = fullDataCheck;
            return this;
        }
        public Boolean getFullDataCheck() {
            return this.fullDataCheck;
        }

        public DescribeDtsJobsResponseBodyDtsJobListMigrationMode setIncDataCheck(Boolean incDataCheck) {
            this.incDataCheck = incDataCheck;
            return this;
        }
        public Boolean getIncDataCheck() {
            return this.incDataCheck;
        }

        public DescribeDtsJobsResponseBodyDtsJobListMigrationMode setStructureDataCheck(Boolean structureDataCheck) {
            this.structureDataCheck = structureDataCheck;
            return this;
        }
        public Boolean getStructureDataCheck() {
            return this.structureDataCheck;
        }

        public DescribeDtsJobsResponseBodyDtsJobListMigrationMode setStructureInitialization(Boolean structureInitialization) {
            this.structureInitialization = structureInitialization;
            return this;
        }
        public Boolean getStructureInitialization() {
            return this.structureInitialization;
        }

        public DescribeDtsJobsResponseBodyDtsJobListMigrationMode setTimeWindowCheck(Boolean timeWindowCheck) {
            this.timeWindowCheck = timeWindowCheck;
            return this;
        }
        public Boolean getTimeWindowCheck() {
            return this.timeWindowCheck;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListPerformance extends TeaModel {
        /**
         * <p>The amount of data migrated or synchronized per second. Unit: MB/s.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Flow")
        public String flow;

        /**
         * <p>The number of SQL statements migrated or synchronized per second, including BEGIN, COMMIT, DML (INSERT, DELETE, and UPDATE), and DDL statements.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Rps")
        public String rps;

        public static DescribeDtsJobsResponseBodyDtsJobListPerformance build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListPerformance self = new DescribeDtsJobsResponseBodyDtsJobListPerformance();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListPerformance setFlow(String flow) {
            this.flow = flow;
            return this;
        }
        public String getFlow() {
            return this.flow;
        }

        public DescribeDtsJobsResponseBodyDtsJobListPerformance setRps(String rps) {
            this.rps = rps;
            return this;
        }
        public String getRps() {
            return this.rps;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail extends TeaModel {
        /**
         * <p>The precheck item.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK_CONN_SRC</p>
         */
        @NameInMap("CheckItem")
        public String checkItem;

        /**
         * <p>The description of the precheck item.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK_CONN_SRC_DETAIL</p>
         */
        @NameInMap("CheckItemDescription")
        public String checkItemDescription;

        /**
         * <p>The check result. Valid values:</p>
         * <ul>
         * <li><strong>Success</strong>: The item passed the check.</li>
         * <li><strong>Failed</strong>: The item failed the check.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("CheckResult")
        public String checkResult;

        /**
         * <p>The error message returned when the precheck fails.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>CheckResult</strong> parameter is set to <strong>Failed</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Original error: Access denied for user &quot;dtstest&quot;@&quot;100.104.***.**&quot; (using password: YES)</p>
         */
        @NameInMap("FailedReason")
        public String failedReason;

        /**
         * <p>The repair method used when the precheck fails.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>CheckResult</strong> parameter is set to <strong>Failed</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>CHECK_ERROR_DEST_CONN_REPAIR2</p>
         */
        @NameInMap("RepairMethod")
        public String repairMethod;

        public static DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail self = new DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail setCheckItem(String checkItem) {
            this.checkItem = checkItem;
            return this;
        }
        public String getCheckItem() {
            return this.checkItem;
        }

        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail setCheckItemDescription(String checkItemDescription) {
            this.checkItemDescription = checkItemDescription;
            return this;
        }
        public String getCheckItemDescription() {
            return this.checkItemDescription;
        }

        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail setCheckResult(String checkResult) {
            this.checkResult = checkResult;
            return this;
        }
        public String getCheckResult() {
            return this.checkResult;
        }

        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail setFailedReason(String failedReason) {
            this.failedReason = failedReason;
            return this;
        }
        public String getFailedReason() {
            return this.failedReason;
        }

        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail setRepairMethod(String repairMethod) {
            this.repairMethod = repairMethod;
            return this;
        }
        public String getRepairMethod() {
            return this.repairMethod;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus extends TeaModel {
        /**
         * <p>The execution status of each precheck item.</p>
         */
        @NameInMap("Detail")
        public java.util.List<DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail> detail;

        /**
         * <p>The error message returned when the precheck fails.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK__ERROR_SAME_OBJ.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The overall progress of the precheck. Unit: %.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The precheck status. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Suspending</strong>: Suspending.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Failed</strong>: Precheck failed.</li>
         * <li><strong>Finished</strong>: Precheck completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus self = new DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus setDetail(java.util.List<DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail> detail) {
            this.detail = detail;
            return this;
        }
        public java.util.List<DescribeDtsJobsResponseBodyDtsJobListPrecheckStatusDetail> getDetail() {
            return this.detail;
        }

        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListRetryState extends TeaModel {
        /**
         * <p>The error message returned when a retry fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Unexpected error</p>
         */
        @NameInMap("ErrMessage")
        public String errMessage;

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>bi6e22ay243****</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The maximum retry time, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>7200</p>
         */
        @NameInMap("MaxRetryTime")
        public Integer maxRetryTime;

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>dts.retry.err.0046</p>
         */
        @NameInMap("MigrationErrCode")
        public String migrationErrCode;

        /**
         * <p>The ID of the help document for the error code.</p>
         * 
         * <strong>example:</strong>
         * <p>462133</p>
         */
        @NameInMap("MigrationErrHelpDocId")
        public String migrationErrHelpDocId;

        /**
         * <p>The key of the help document for the error code.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-RETRY-ERR-0046</p>
         */
        @NameInMap("MigrationErrHelpDocKey")
        public String migrationErrHelpDocKey;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>dts.retry.err.0046.msg</p>
         */
        @NameInMap("MigrationErrMsg")
        public String migrationErrMsg;

        /**
         * <p>The type of the error code.</p>
         * 
         * <strong>example:</strong>
         * <p>ForeignKey</p>
         */
        @NameInMap("MigrationErrType")
        public String migrationErrType;

        /**
         * <p>The solution to the error.</p>
         * 
         * <strong>example:</strong>
         * <p>dts.retry.err.0046.workaround</p>
         */
        @NameInMap("MigrationErrWorkaround")
        public String migrationErrWorkaround;

        /**
         * <p>The instance progress.</p>
         * 
         * <strong>example:</strong>
         * <p>03</p>
         */
        @NameInMap("Module")
        public String module;

        /**
         * <p>The number of retries.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("RetryCount")
        public Integer retryCount;

        /**
         * <p>The retry target. Valid values:</p>
         * <ul>
         * <li><strong>srcDB</strong>: Source database.</li>
         * <li><strong>destDB</strong>: Destination database.</li>
         * <li><strong>inner_module</strong>: DTS internal module.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>srcDB</p>
         */
        @NameInMap("RetryTarget")
        public String retryTarget;

        /**
         * <p>The elapsed retry time, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("RetryTime")
        public Integer retryTime;

        /**
         * <p>Specifies whether the task is being retried. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Retrying")
        public Boolean retrying;

        public static DescribeDtsJobsResponseBodyDtsJobListRetryState build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListRetryState self = new DescribeDtsJobsResponseBodyDtsJobListRetryState();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setErrMessage(String errMessage) {
            this.errMessage = errMessage;
            return this;
        }
        public String getErrMessage() {
            return this.errMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setMaxRetryTime(Integer maxRetryTime) {
            this.maxRetryTime = maxRetryTime;
            return this;
        }
        public Integer getMaxRetryTime() {
            return this.maxRetryTime;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setMigrationErrCode(String migrationErrCode) {
            this.migrationErrCode = migrationErrCode;
            return this;
        }
        public String getMigrationErrCode() {
            return this.migrationErrCode;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setMigrationErrHelpDocId(String migrationErrHelpDocId) {
            this.migrationErrHelpDocId = migrationErrHelpDocId;
            return this;
        }
        public String getMigrationErrHelpDocId() {
            return this.migrationErrHelpDocId;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setMigrationErrHelpDocKey(String migrationErrHelpDocKey) {
            this.migrationErrHelpDocKey = migrationErrHelpDocKey;
            return this;
        }
        public String getMigrationErrHelpDocKey() {
            return this.migrationErrHelpDocKey;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setMigrationErrMsg(String migrationErrMsg) {
            this.migrationErrMsg = migrationErrMsg;
            return this;
        }
        public String getMigrationErrMsg() {
            return this.migrationErrMsg;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setMigrationErrType(String migrationErrType) {
            this.migrationErrType = migrationErrType;
            return this;
        }
        public String getMigrationErrType() {
            return this.migrationErrType;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setMigrationErrWorkaround(String migrationErrWorkaround) {
            this.migrationErrWorkaround = migrationErrWorkaround;
            return this;
        }
        public String getMigrationErrWorkaround() {
            return this.migrationErrWorkaround;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setModule(String module) {
            this.module = module;
            return this;
        }
        public String getModule() {
            return this.module;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setRetryCount(Integer retryCount) {
            this.retryCount = retryCount;
            return this;
        }
        public Integer getRetryCount() {
            return this.retryCount;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setRetryTarget(String retryTarget) {
            this.retryTarget = retryTarget;
            return this;
        }
        public String getRetryTarget() {
            return this.retryTarget;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setRetryTime(Integer retryTime) {
            this.retryTime = retryTime;
            return this;
        }
        public Integer getRetryTime() {
            return this.retryTime;
        }

        public DescribeDtsJobsResponseBodyDtsJobListRetryState setRetrying(Boolean retrying) {
            this.retrying = retrying;
            return this;
        }
        public Boolean getRetrying() {
            return this.retrying;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus extends TeaModel {
        /**
         * <p>The error message returned when initial full data synchronization fails.</p>
         * 
         * <strong>example:</strong>
         * <p>java.lang.NumberFormatException: For input string: &quot;&quot;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of initial full data synchronization, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of records that have been synchronized during initial full data synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>43071</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of initial full data synchronization. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: The task is not started.</li>
         * <li><strong>Migrating</strong>: Initial synchronization is in progress.</li>
         * <li><strong>Failed</strong>: Initial synchronization failed.</li>
         * <li><strong>Finished</strong>: Initial synchronization is completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus extends TeaModel {
        /**
         * <p>The error message returned when incremental data synchronization fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The task has failed for too long and cannot be recovered</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>Indicates whether the instance specifications need to be upgraded. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * <blockquote>
         * <p>To upgrade the instance specifications, call the <a href="https://help.aliyun.com/document_detail/281093.html">TransferInstanceClass</a> operation.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedUpgrade")
        public Boolean needUpgrade;

        /**
         * <p>The progress of incremental data synchronization, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of records that have been migrated or synchronized during incremental data migration or synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>20001</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of incremental data synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>Migrating</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus setNeedUpgrade(Boolean needUpgrade) {
            this.needUpgrade = needUpgrade;
            return this;
        }
        public Boolean getNeedUpgrade() {
            return this.needUpgrade;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint extends TeaModel {
        /**
         * <p>The name of the database to which the synchronized objects belong in the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstestdata</p>
         */
        @NameInMap("DatabaseName")
        public String databaseName;

        /**
         * <p>The database engine of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("EngineName")
        public String engineName;

        /**
         * <p>The instance ID of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1162kryivb8****</p>
         */
        @NameInMap("InstanceID")
        public String instanceID;

        /**
         * <p>The destination instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The endpoint of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.88.***</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The SID of the Oracle database.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>EngineName</strong> parameter of the destination instance is set to <strong>Oracle</strong> and the Oracle database is a non-RAC instance.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testsid</p>
         */
        @NameInMap("OracleSID")
        public String oracleSID;

        /**
         * <p>The database service port of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        @NameInMap("Port")
        public String port;

        /**
         * <p>The region where the destination instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>Indicates whether to use an SSL-encrypted connection. Valid values:</p>
         * <ul>
         * <li><strong>DISABLE</strong>: Do not use an SSL-encrypted connection.</li>
         * <li><strong>ENABLE_WITH_CERTIFICATE</strong>: Use an SSL-encrypted connection and upload a CA certificate.</li>
         * <li><strong>ENABLE_ONLY_4_MONGODB_ALTAS</strong>: Use an SSL-encrypted connection to connect to AWS MongoDB Atlas.</li>
         * <li><strong>ENABLE_ONLY_4_KAFKA_SCRAM_SHA_256</strong>: Use SCRAM-SHA-256 to connect to Kafka.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DISABLE</p>
         */
        @NameInMap("SslSolutionEnum")
        public String sslSolutionEnum;

        /**
         * <p>The database account of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstest</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint setEngineName(String engineName) {
            this.engineName = engineName;
            return this;
        }
        public String getEngineName() {
            return this.engineName;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint setInstanceID(String instanceID) {
            this.instanceID = instanceID;
            return this;
        }
        public String getInstanceID() {
            return this.instanceID;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint setOracleSID(String oracleSID) {
            this.oracleSID = oracleSID;
            return this;
        }
        public String getOracleSID() {
            return this.oracleSID;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint setPort(String port) {
            this.port = port;
            return this;
        }
        public String getPort() {
            return this.port;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint setSslSolutionEnum(String sslSolutionEnum) {
            this.sslSolutionEnum = sslSolutionEnum;
            return this;
        }
        public String getSslSolutionEnum() {
            return this.sslSolutionEnum;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobErrorDetails extends TeaModel {
        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-31009</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The URL of the help document.</p>
         * 
         * <strong>example:</strong>
         * <p>https://<strong>.ali</strong>.com/**</p>
         */
        @NameInMap("HelpUrl")
        public String helpUrl;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobErrorDetails build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobErrorDetails self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobErrorDetails();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobErrorDetails setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobErrorDetails setHelpUrl(String helpUrl) {
            this.helpUrl = helpUrl;
            return this;
        }
        public String getHelpUrl() {
            return this.helpUrl;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus extends TeaModel {
        /**
         * <p>Specifies whether migration switchover can be performed. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is used by the one-click upgrade feature of PolarDB.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("CanSwitch")
        public Boolean canSwitch;

        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>java.lang.NumberFormatException: For input string: &quot;&quot;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of the full data verification task, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The progress details of the full data verification task.</p>
         * 
         * <strong>example:</strong>
         * <p>1 rows/s (row: 5/5, table: 1/1)</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of the full data verification task. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Failed</strong>: Verification failed.</li>
         * <li><strong>Finished</strong>: Verification completed.</li>
         * <li><strong>Inconsistency</strong>: Inconsistent data exists.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Checking</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus setCanSwitch(Boolean canSwitch) {
            this.canSwitch = canSwitch;
            return this;
        }
        public Boolean getCanSwitch() {
            return this.canSwitch;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus extends TeaModel {
        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>java.lang.NumberFormatException: For input string: &quot;&quot;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of the incremental data verification task, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The progress details of the incremental data verification task.</p>
         * 
         * <strong>example:</strong>
         * <p>1 rows/s (row: 5/5, table: 1/1)</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of the incremental data verification task. Valid values:</p>
         * <ul>
         * <li><strong>Catched</strong>: No latency.</li>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Failed</strong>: Verification failed.</li>
         * <li><strong>Inconsistency</strong>: Inconsistent data exists.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Checking</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode extends TeaModel {
        /**
         * <p>Specifies whether to perform initial full data synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DataInitialization")
        public Boolean dataInitialization;

        /**
         * <p>Specifies whether to perform incremental data synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DataSynchronization")
        public Boolean dataSynchronization;

        /**
         * <p>Specifies whether full data validation is performed. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("FullDataCheck")
        public Boolean fullDataCheck;

        /**
         * <p>Specifies whether incremental data validation is performed. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IncDataCheck")
        public Boolean incDataCheck;

        /**
         * <p>Indicates whether to perform schema verification. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("StructureDataCheck")
        public Boolean structureDataCheck;

        /**
         * <p>Specifies whether to perform initial schema synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("StructureInitialization")
        public Boolean structureInitialization;

        /**
         * <p>Specifies whether a time window check step is included.</p>
         */
        @NameInMap("TimeWindowCheck")
        public Boolean timeWindowCheck;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode setDataInitialization(Boolean dataInitialization) {
            this.dataInitialization = dataInitialization;
            return this;
        }
        public Boolean getDataInitialization() {
            return this.dataInitialization;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode setDataSynchronization(Boolean dataSynchronization) {
            this.dataSynchronization = dataSynchronization;
            return this;
        }
        public Boolean getDataSynchronization() {
            return this.dataSynchronization;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode setFullDataCheck(Boolean fullDataCheck) {
            this.fullDataCheck = fullDataCheck;
            return this;
        }
        public Boolean getFullDataCheck() {
            return this.fullDataCheck;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode setIncDataCheck(Boolean incDataCheck) {
            this.incDataCheck = incDataCheck;
            return this;
        }
        public Boolean getIncDataCheck() {
            return this.incDataCheck;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode setStructureDataCheck(Boolean structureDataCheck) {
            this.structureDataCheck = structureDataCheck;
            return this;
        }
        public Boolean getStructureDataCheck() {
            return this.structureDataCheck;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode setStructureInitialization(Boolean structureInitialization) {
            this.structureInitialization = structureInitialization;
            return this;
        }
        public Boolean getStructureInitialization() {
            return this.structureInitialization;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode setTimeWindowCheck(Boolean timeWindowCheck) {
            this.timeWindowCheck = timeWindowCheck;
            return this;
        }
        public Boolean getTimeWindowCheck() {
            return this.timeWindowCheck;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobPerformance extends TeaModel {
        /**
         * <p>The amount of data synchronized per second, in MB/s.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Flow")
        public String flow;

        /**
         * <p>The number of SQL statements synchronized per second, including BEGIN, COMMIT, DML statements (INSERT, DELETE, and UPDATE), and DDL statements.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Rps")
        public String rps;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobPerformance build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobPerformance self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobPerformance();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPerformance setFlow(String flow) {
            this.flow = flow;
            return this;
        }
        public String getFlow() {
            return this.flow;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPerformance setRps(String rps) {
            this.rps = rps;
            return this;
        }
        public String getRps() {
            return this.rps;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail extends TeaModel {
        /**
         * <p>The precheck item.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK_CONN_SRC</p>
         */
        @NameInMap("CheckItem")
        public String checkItem;

        /**
         * <p>The description of the precheck item.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK_CONN_SRC_DETAIL</p>
         */
        @NameInMap("CheckItemDescription")
        public String checkItemDescription;

        /**
         * <p>The check result. Valid values:</p>
         * <ul>
         * <li><strong>Success</strong>: The item passed the check.</li>
         * <li><strong>Failed</strong>: The item failed the check.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("CheckResult")
        public String checkResult;

        /**
         * <p>The error message returned when the precheck fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Original error: Access denied for user &quot;dtstest&quot;@&quot;100.104.***.**&quot; (using password: YES)</p>
         */
        @NameInMap("FailedReason")
        public String failedReason;

        /**
         * <p>The repair method used when the precheck fails.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK_ERROR_DEST_CONN_REPAIR2</p>
         */
        @NameInMap("RepairMethod")
        public String repairMethod;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail setCheckItem(String checkItem) {
            this.checkItem = checkItem;
            return this;
        }
        public String getCheckItem() {
            return this.checkItem;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail setCheckItemDescription(String checkItemDescription) {
            this.checkItemDescription = checkItemDescription;
            return this;
        }
        public String getCheckItemDescription() {
            return this.checkItemDescription;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail setCheckResult(String checkResult) {
            this.checkResult = checkResult;
            return this;
        }
        public String getCheckResult() {
            return this.checkResult;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail setFailedReason(String failedReason) {
            this.failedReason = failedReason;
            return this;
        }
        public String getFailedReason() {
            return this.failedReason;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail setRepairMethod(String repairMethod) {
            this.repairMethod = repairMethod;
            return this;
        }
        public String getRepairMethod() {
            return this.repairMethod;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus extends TeaModel {
        /**
         * <p>The execution status of each precheck item.</p>
         */
        @NameInMap("Detail")
        public java.util.List<DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail> detail;

        /**
         * <p>The error message returned when the precheck fails.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK__ERROR_SAME_OBJ.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The overall progress of the precheck. Unit: %.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The precheck status. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Suspending</strong>: Suspending.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Failed</strong>: Precheck failed.</li>
         * <li><strong>Finished</strong>: Precheck completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus setDetail(java.util.List<DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail> detail) {
            this.detail = detail;
            return this;
        }
        public java.util.List<DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatusDetail> getDetail() {
            return this.detail;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint extends TeaModel {
        /**
         * <p>The name of the database to which the migrated objects belong in the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstestdata</p>
         */
        @NameInMap("DatabaseName")
        public String databaseName;

        /**
         * <p>The database engine of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("EngineName")
        public String engineName;

        /**
         * <p>The instance ID of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1imrtn6fq7h****</p>
         */
        @NameInMap("InstanceID")
        public String instanceID;

        /**
         * <p>The type of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The endpoint of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.88.***</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The SID of the Oracle database.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>EngineName</strong> parameter of the source instance is set to <strong>Oracle</strong> and the Oracle database is a non-Real Application Cluster instance.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testsid</p>
         */
        @NameInMap("OracleSID")
        public String oracleSID;

        /**
         * <p>The database service port of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        @NameInMap("Port")
        public String port;

        /**
         * <p>The region where the source instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>Indicates whether to use an SSL-encrypted connection. Valid values:</p>
         * <ul>
         * <li><strong>DISABLE</strong>: Do not use an SSL-encrypted connection.</li>
         * <li><strong>ENABLE_WITH_CERTIFICATE</strong>: Use an SSL-encrypted connection and upload a CA certificate.</li>
         * <li><strong>ENABLE_ONLY_4_MONGODB_ALTAS</strong>: Use an SSL-encrypted connection to connect to AWS MongoDB Atlas.</li>
         * <li><strong>ENABLE_ONLY_4_KAFKA_SCRAM_SHA_256</strong>: Use SCRAM-SHA-256 to connect to Kafka.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DISABLE</p>
         */
        @NameInMap("SslSolutionEnum")
        public String sslSolutionEnum;

        /**
         * <p>The database account of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstest</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint setEngineName(String engineName) {
            this.engineName = engineName;
            return this;
        }
        public String getEngineName() {
            return this.engineName;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint setInstanceID(String instanceID) {
            this.instanceID = instanceID;
            return this;
        }
        public String getInstanceID() {
            return this.instanceID;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint setOracleSID(String oracleSID) {
            this.oracleSID = oracleSID;
            return this;
        }
        public String getOracleSID() {
            return this.oracleSID;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint setPort(String port) {
            this.port = port;
            return this;
        }
        public String getPort() {
            return this.port;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint setSslSolutionEnum(String sslSolutionEnum) {
            this.sslSolutionEnum = sslSolutionEnum;
            return this;
        }
        public String getSslSolutionEnum() {
            return this.sslSolutionEnum;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus extends TeaModel {
        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The connection to the source database failed.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of the schema verification task, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of objects for which schema verification is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of the schema verification task. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Failed</strong>: Verification failed.</li>
         * <li><strong>Finished</strong>: Verification completed.</li>
         * <li><strong>Inconsistency</strong>: Inconsistent data exists.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus extends TeaModel {
        /**
         * <p>The error message returned when initial schema synchronization for databases and tables fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-1020042 Execute sql error sql: ERROR: type &quot;geometry&quot; does not exist;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of initial schema synchronization for databases and tables, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of tables for which initial schema synchronization is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of initial schema synchronization for databases and tables. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Migrating</strong>: Initializing.</li>
         * <li><strong>Failed</strong>: Initialization failed.</li>
         * <li><strong>Finished</strong>: Initialization completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus self = new DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListReverseJob extends TeaModel {
        /**
         * <p>The checkpoint of incremental data synchronization. The value is a UNIX timestamp, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1616980369</p>
         */
        @NameInMap("Checkpoint")
        public String checkpoint;

        /**
         * <p>The current CPU utilization of the instance, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("CpuUsage")
        public String cpuUsage;

        /**
         * <p>The time when the task was created. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-03-16T08:01:19Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The status of initial full data synchronization.</p>
         */
        @NameInMap("DataInitializationStatus")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus dataInitializationStatus;

        /**
         * <p>The status of incremental data synchronization.</p>
         */
        @NameInMap("DataSynchronizationStatus")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus dataSynchronizationStatus;

        /**
         * <p>The schema definition of the synchronized objects. The value is a JSON string and supports specific regular expressions. For more information and examples, see the configuration guide for migration, synchronization, or change tracking objects.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;dtstestdata&quot;: { &quot;name&quot;: &quot;dtstestdata&quot;, &quot;all&quot;: true }}</p>
         */
        @NameInMap("DbObject")
        public String dbObject;

        /**
         * <p>The ID of the DTS dedicated cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>dtscluster_dpwl3**********</p>
         */
        @NameInMap("DedicatedClusterId")
        public String dedicatedClusterId;

        /**
         * <p>The latency of incremental data synchronization, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Delay")
        public Long delay;

        /**
         * <p>The connection information of the destination instance.</p>
         */
        @NameInMap("DestinationEndpoint")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint destinationEndpoint;

        /**
         * <p>The instance ID of the synchronization instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtsi03e3zty16i****</p>
         */
        @NameInMap("DtsInstanceID")
        public String dtsInstanceID;

        /**
         * <p>The link specification.</p>
         * <blockquote>
         * <p>For more information about link specifications and performance test results, see <a href="https://help.aliyun.com/document_detail/26605.html">Data synchronization link specifications</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>large</p>
         */
        @NameInMap("DtsJobClass")
        public String dtsJobClass;

        /**
         * <p>The synchronization direction. The value is fixed as <strong>Reverse</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>Reverse</p>
         */
        @NameInMap("DtsJobDirection")
        public String dtsJobDirection;

        /**
         * <p>The ID of the synchronization task.</p>
         * 
         * <strong>example:</strong>
         * <p>i03e3zty16i****</p>
         */
        @NameInMap("DtsJobId")
        public String dtsJobId;

        /**
         * <p>The name of the synchronization task.</p>
         * 
         * <strong>example:</strong>
         * <p>Migration between RDS instances</p>
         */
        @NameInMap("DtsJobName")
        public String dtsJobName;

        /**
         * <p>The amount of DTS dedicated cluster resources used, in DUs.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("DuUsage")
        public Long duUsage;

        /**
         * <p>The error details.</p>
         */
        @NameInMap("ErrorDetails")
        public java.util.List<DescribeDtsJobsResponseBodyDtsJobListReverseJobErrorDetails> errorDetails;

        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-070211: Connect Source DB failed. cause by [com.mysql.jdbc.exceptions.jdbc4.MySQLNonTransientConnectionException:Could not create connection to database server. Attempted reconnect 3 times. Giving up.][com.mysql.jdbc.exceptions.jdbc4.CommunicationsException:Communications link failure\n\nThe last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.][java.net.ConnectException:Connection timed out (Connection timed out)] About more information in [<a href="https://yq.aliyun.com/articles/499178%5D">https://yq.aliyun.com/articles/499178]</a>.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The safe checkpoint of the ETL task.</p>
         * 
         * <strong>example:</strong>
         * <p>1610540493</p>
         */
        @NameInMap("EtlSafeCheckpoint")
        public String etlSafeCheckpoint;

        /**
         * <p>The expiration time of the instance. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>PayType</strong> parameter is set to <strong>PrePaid</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2023-03-16T08:01:19Z</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The status information of full data verification.</p>
         */
        @NameInMap("FullDataCheckStatus")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus fullDataCheckStatus;

        /**
         * <p>The status information of incremental data verification.</p>
         */
        @NameInMap("IncDataCheckStatus")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus incDataCheckStatus;

        /**
         * <p>The maximum number of DUs for the serverless instance.</p>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        @NameInMap("MaxDu")
        public Double maxDu;

        /**
         * <p>The amount of memory used, in MB.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("MemUsage")
        public String memUsage;

        /**
         * <p>The type of initial synchronization.</p>
         */
        @NameInMap("MigrationMode")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode migrationMode;

        /**
         * <p>The minimum number of DUs for the serverless instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MinDu")
        public Double minDu;

        /**
         * <p>The billing method of the instance. Valid values:</p>
         * <ul>
         * <li><strong>PrePaid</strong>: subscription.</li>
         * <li><strong>PostPaid</strong>: pay-as-you-go.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PostPaid</p>
         */
        @NameInMap("PayType")
        public String payType;

        /**
         * <p>The performance information of the synchronization link.</p>
         */
        @NameInMap("Performance")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPerformance performance;

        /**
         * <p>The precheck status.</p>
         */
        @NameInMap("PrecheckStatus")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus precheckStatus;

        /**
         * <p>The reserved parameter of DTS. The value is a JSON string. You can set this parameter to meet special requirements, such as specifying whether to automatically start the precheck. For more information, see <a href="https://help.aliyun.com/document_detail/176470.html">MigrationReserved parameter description</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;srcHostPorts&quot;:&quot;&quot;,&quot;whitelist.dms.online.ddl.enable&quot;:false,&quot;filterDDL&quot;:false,&quot;sqlparser.dms.original.ddl&quot;:true,&quot;srcOracleType&quot;:&quot;sid&quot;,&quot;maxRetryTime&quot;:43200,&quot;destSSL&quot;:&quot;0&quot;,&quot;destOracleType&quot;:&quot;sid&quot;,&quot;srcSSL&quot;:&quot;0&quot;,&quot;dbListCaseChangeMode&quot;:&quot;default&quot;,&quot;SourceEngineVersion&quot;:&quot;8.0.18&quot;,&quot;srcNetType&quot;:&quot;VPC&quot;,&quot;destNetType&quot;:&quot;VPC&quot;,&quot;srcVpcNetMappingInst&quot;:&quot;172.16.1**.<strong>:10803&quot;,&quot;destVpcNetMappingInst&quot;:&quot;172.16.1</strong>.**:11077&quot;,&quot;useJobTask&quot;:&quot;1&quot;}</p>
         */
        @NameInMap("Reserved")
        public String reserved;

        /**
         * <p>The connection information of the source instance.</p>
         */
        @NameInMap("SourceEndpoint")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint sourceEndpoint;

        /**
         * <p>The status of the reverse synchronization task. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: The task is not started.</li>
         * <li><strong>Prechecking</strong>: The task is being prechecked.</li>
         * <li><strong>PrecheckFailed</strong>: The precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: The precheck passed.</li>
         * <li><strong>NotConfigured</strong>: The task is not configured.</li>
         * <li><strong>Initializing</strong>: Initial synchronization is in progress.</li>
         * <li><strong>InitializeFailed</strong>: Initial synchronization failed.</li>
         * <li><strong>Synchronizing</strong>: The task is being synchronized.</li>
         * <li><strong>Failed</strong>: The synchronization failed.</li>
         * <li><strong>Suspending</strong>: The task is being suspended.</li>
         * <li><strong>Modifying</strong>: The synchronization objects are being modified.</li>
         * <li><strong>ModifyFailed</strong>: The synchronization objects failed to be modified.</li>
         * <li><strong>Finished</strong>: The task is completed.</li>
         * <li><strong>Retrying</strong>: The task is being retried.</li>
         * <li><strong>Upgrade</strong>: The task is being upgraded.</li>
         * <li><strong>Locked</strong>: The task is locked.</li>
         * <li><strong>Downgrade</strong>: The task is being downgraded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Synchronizing</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The status information of schema verification.</p>
         */
        @NameInMap("StructureDataCheckStatus")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus structureDataCheckStatus;

        /**
         * <p>The status of initial schema synchronization.</p>
         */
        @NameInMap("StructureInitializationStatus")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus structureInitializationStatus;

        public static DescribeDtsJobsResponseBodyDtsJobListReverseJob build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListReverseJob self = new DescribeDtsJobsResponseBodyDtsJobListReverseJob();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setCheckpoint(String checkpoint) {
            this.checkpoint = checkpoint;
            return this;
        }
        public String getCheckpoint() {
            return this.checkpoint;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setCpuUsage(String cpuUsage) {
            this.cpuUsage = cpuUsage;
            return this;
        }
        public String getCpuUsage() {
            return this.cpuUsage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDataInitializationStatus(DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus dataInitializationStatus) {
            this.dataInitializationStatus = dataInitializationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataInitializationStatus getDataInitializationStatus() {
            return this.dataInitializationStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDataSynchronizationStatus(DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus dataSynchronizationStatus) {
            this.dataSynchronizationStatus = dataSynchronizationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDataSynchronizationStatus getDataSynchronizationStatus() {
            return this.dataSynchronizationStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDbObject(String dbObject) {
            this.dbObject = dbObject;
            return this;
        }
        public String getDbObject() {
            return this.dbObject;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDedicatedClusterId(String dedicatedClusterId) {
            this.dedicatedClusterId = dedicatedClusterId;
            return this;
        }
        public String getDedicatedClusterId() {
            return this.dedicatedClusterId;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDelay(Long delay) {
            this.delay = delay;
            return this;
        }
        public Long getDelay() {
            return this.delay;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDestinationEndpoint(DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint destinationEndpoint) {
            this.destinationEndpoint = destinationEndpoint;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobDestinationEndpoint getDestinationEndpoint() {
            return this.destinationEndpoint;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDtsInstanceID(String dtsInstanceID) {
            this.dtsInstanceID = dtsInstanceID;
            return this;
        }
        public String getDtsInstanceID() {
            return this.dtsInstanceID;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDtsJobClass(String dtsJobClass) {
            this.dtsJobClass = dtsJobClass;
            return this;
        }
        public String getDtsJobClass() {
            return this.dtsJobClass;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDtsJobDirection(String dtsJobDirection) {
            this.dtsJobDirection = dtsJobDirection;
            return this;
        }
        public String getDtsJobDirection() {
            return this.dtsJobDirection;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDtsJobId(String dtsJobId) {
            this.dtsJobId = dtsJobId;
            return this;
        }
        public String getDtsJobId() {
            return this.dtsJobId;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDtsJobName(String dtsJobName) {
            this.dtsJobName = dtsJobName;
            return this;
        }
        public String getDtsJobName() {
            return this.dtsJobName;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setDuUsage(Long duUsage) {
            this.duUsage = duUsage;
            return this;
        }
        public Long getDuUsage() {
            return this.duUsage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setErrorDetails(java.util.List<DescribeDtsJobsResponseBodyDtsJobListReverseJobErrorDetails> errorDetails) {
            this.errorDetails = errorDetails;
            return this;
        }
        public java.util.List<DescribeDtsJobsResponseBodyDtsJobListReverseJobErrorDetails> getErrorDetails() {
            return this.errorDetails;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setEtlSafeCheckpoint(String etlSafeCheckpoint) {
            this.etlSafeCheckpoint = etlSafeCheckpoint;
            return this;
        }
        public String getEtlSafeCheckpoint() {
            return this.etlSafeCheckpoint;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setFullDataCheckStatus(DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus fullDataCheckStatus) {
            this.fullDataCheckStatus = fullDataCheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobFullDataCheckStatus getFullDataCheckStatus() {
            return this.fullDataCheckStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setIncDataCheckStatus(DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus incDataCheckStatus) {
            this.incDataCheckStatus = incDataCheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobIncDataCheckStatus getIncDataCheckStatus() {
            return this.incDataCheckStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setMaxDu(Double maxDu) {
            this.maxDu = maxDu;
            return this;
        }
        public Double getMaxDu() {
            return this.maxDu;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setMemUsage(String memUsage) {
            this.memUsage = memUsage;
            return this;
        }
        public String getMemUsage() {
            return this.memUsage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setMigrationMode(DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode migrationMode) {
            this.migrationMode = migrationMode;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobMigrationMode getMigrationMode() {
            return this.migrationMode;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setMinDu(Double minDu) {
            this.minDu = minDu;
            return this;
        }
        public Double getMinDu() {
            return this.minDu;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setPayType(String payType) {
            this.payType = payType;
            return this;
        }
        public String getPayType() {
            return this.payType;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setPerformance(DescribeDtsJobsResponseBodyDtsJobListReverseJobPerformance performance) {
            this.performance = performance;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPerformance getPerformance() {
            return this.performance;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setPrecheckStatus(DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus precheckStatus) {
            this.precheckStatus = precheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobPrecheckStatus getPrecheckStatus() {
            return this.precheckStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setReserved(String reserved) {
            this.reserved = reserved;
            return this;
        }
        public String getReserved() {
            return this.reserved;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setSourceEndpoint(DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint sourceEndpoint) {
            this.sourceEndpoint = sourceEndpoint;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobSourceEndpoint getSourceEndpoint() {
            return this.sourceEndpoint;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setStructureDataCheckStatus(DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus structureDataCheckStatus) {
            this.structureDataCheckStatus = structureDataCheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureDataCheckStatus getStructureDataCheckStatus() {
            return this.structureDataCheckStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobListReverseJob setStructureInitializationStatus(DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus structureInitializationStatus) {
            this.structureInitializationStatus = structureInitializationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJobStructureInitializationStatus getStructureInitializationStatus() {
            return this.structureInitializationStatus;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint extends TeaModel {
        /**
         * <p>The name of the database to which the migrated objects belong in the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstestdata</p>
         */
        @NameInMap("DatabaseName")
        public String databaseName;

        /**
         * <p>The database engine of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("EngineName")
        public String engineName;

        /**
         * <p>The instance ID of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1162kryivb8****</p>
         */
        @NameInMap("InstanceID")
        public String instanceID;

        /**
         * <p>The type of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The endpoint of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.88.***</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The SID of the Oracle database.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>EngineName</strong> parameter of the source instance is set to <strong>Oracle</strong> and the Oracle database is a non-Real Application Cluster instance.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testsid</p>
         */
        @NameInMap("OracleSID")
        public String oracleSID;

        /**
         * <p>The database service port of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        @NameInMap("Port")
        public String port;

        /**
         * <p>The region where the source instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>Indicates whether to use an SSL-encrypted connection. Valid values:</p>
         * <ul>
         * <li><strong>DISABLE</strong>: Do not use an SSL-encrypted connection.</li>
         * <li><strong>ENABLE_WITH_CERTIFICATE</strong>: Use an SSL-encrypted connection and upload a CA certificate.</li>
         * <li><strong>ENABLE_ONLY_4_MONGODB_ALTAS</strong>: Use an SSL-encrypted connection to connect to AWS MongoDB Atlas.</li>
         * <li><strong>ENABLE_ONLY_4_KAFKA_SCRAM_SHA_256</strong>: Use SCRAM-SHA-256 to connect to Kafka.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DISABLE</p>
         */
        @NameInMap("SslSolutionEnum")
        public String sslSolutionEnum;

        /**
         * <p>The database account of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstest</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint self = new DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint setEngineName(String engineName) {
            this.engineName = engineName;
            return this;
        }
        public String getEngineName() {
            return this.engineName;
        }

        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint setInstanceID(String instanceID) {
            this.instanceID = instanceID;
            return this;
        }
        public String getInstanceID() {
            return this.instanceID;
        }

        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint setOracleSID(String oracleSID) {
            this.oracleSID = oracleSID;
            return this;
        }
        public String getOracleSID() {
            return this.oracleSID;
        }

        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint setPort(String port) {
            this.port = port;
            return this;
        }
        public String getPort() {
            return this.port;
        }

        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint setSslSolutionEnum(String sslSolutionEnum) {
            this.sslSolutionEnum = sslSolutionEnum;
            return this;
        }
        public String getSslSolutionEnum() {
            return this.sslSolutionEnum;
        }

        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus extends TeaModel {
        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The connection to the source database failed.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of the schema verification task, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of objects for which schema verification is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of the schema verification task. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Failed</strong>: Verification failed.</li>
         * <li><strong>Finished</strong>: Verification completed.</li>
         * <li><strong>Inconsistency</strong>: Inconsistent data exists.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus self = new DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus extends TeaModel {
        /**
         * <p>The error message returned when schema migration or initial schema synchronization for databases and tables fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-1020042 Execute sql error sql: ERROR: type &quot;geometry&quot; does not exist;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of schema migration or initial schema synchronization for databases and tables, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of tables for which schema migration or initial schema synchronization is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of schema migration or initial schema synchronization for databases and tables. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Migrating</strong>: Migrating or initializing.</li>
         * <li><strong>Failed</strong>: Migration or initialization failed.</li>
         * <li><strong>Finished</strong>: Migration or initialization completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus self = new DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListTagList extends TeaModel {
        /**
         * <p>The key of the tag.</p>
         * 
         * <strong>example:</strong>
         * <p>testkey</p>
         */
        @NameInMap("TagKey")
        public String tagKey;

        /**
         * <p>The value of the tag.</p>
         * 
         * <strong>example:</strong>
         * <p>testvalue</p>
         */
        @NameInMap("TagValue")
        public String tagValue;

        public static DescribeDtsJobsResponseBodyDtsJobListTagList build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListTagList self = new DescribeDtsJobsResponseBodyDtsJobListTagList();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListTagList setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public DescribeDtsJobsResponseBodyDtsJobListTagList setTagValue(String tagValue) {
            this.tagValue = tagValue;
            return this;
        }
        public String getTagValue() {
            return this.tagValue;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus extends TeaModel {
        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>face user not exist</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of the task, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The current progress.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The task status. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Suspending</strong>: Suspending.</li>
         * <li><strong>Failed</strong>: Failed.</li>
         * <li><strong>Finished</strong>: Finished, with no inconsistencies.</li>
         * <li><strong>Inconsistency</strong>: Data inconsistency.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Checking</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus self = new DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyDtsJobList extends TeaModel {
        /**
         * <p>Indicates whether the change tracking instance is of the new version. A value of <strong>new</strong> indicates a new-version change tracking instance.</p>
         * <blockquote>
         * <p>This parameter is returned only for new-version change tracking instances.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>new</p>
         */
        @NameInMap("AppName")
        public String appName;

        /**
         * <p>The start time of the timestamp range for the data stored in the change tracking instance. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-15T08:25:34Z</p>
         */
        @NameInMap("BeginTimestamp")
        public String beginTimestamp;

        /**
         * <p>The start offset or synchronization offset for incremental data migration. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1616899019</p>
         */
        @NameInMap("Checkpoint")
        public String checkpoint;

        /**
         * <p>The consumption checkpoint of the downstream consumer for the change tracking instance. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-23T07:30:31Z</p>
         */
        @NameInMap("ConsumptionCheckpoint")
        public String consumptionCheckpoint;

        /**
         * <p>The information about the downstream consumer client, which consists of the IP address and a random number generated by DTS.</p>
         * 
         * <strong>example:</strong>
         * <p>114...:dts******</p>
         */
        @NameInMap("ConsumptionClient")
        public String consumptionClient;

        /**
         * <p>The current CPU utilization of the instance, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CpuUsage")
        public String cpuUsage;

        /**
         * <p>The time when the task was created. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-16T08:01:19Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The task process status of physical migration to the cloud.</p>
         */
        @NameInMap("DataCloudStatus")
        public DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus dataCloudStatus;

        /**
         * <p>The status of the ETL task.</p>
         * <blockquote>
         * <p>This parameter is returned only after an ETL task is configured.</p>
         * </blockquote>
         */
        @NameInMap("DataEtlStatus")
        public DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus dataEtlStatus;

        /**
         * <p>The status of full data migration or initial full data synchronization.</p>
         */
        @NameInMap("DataInitializationStatus")
        public DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus dataInitializationStatus;

        /**
         * <p>The status of incremental data migration or synchronization.</p>
         */
        @NameInMap("DataSynchronizationStatus")
        public DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus dataSynchronizationStatus;

        /**
         * <p>The objects to be migrated, synchronized, or tracked. For more information, see <a href="https://help.aliyun.com/document_detail/209545.html">Objects to be migrated, synchronized, or tracked</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;dtstestdata&quot;: { &quot;name&quot;: &quot;dtstestdata&quot;, &quot;all&quot;: true }}</p>
         */
        @NameInMap("DbObject")
        public String dbObject;

        /**
         * <p>The ID of the DTS dedicated cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>dtscluster_ft7y3**********</p>
         */
        @NameInMap("DedicatedClusterId")
        public String dedicatedClusterId;

        /**
         * <p>The latency of incremental data migration or synchronization.</p>
         * <blockquote>
         * <p>If you query a data migration task, the unit of this parameter is milliseconds. If you query a data synchronization task, the unit of this parameter is seconds.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Delay")
        public Long delay;

        /**
         * <p>The connection information of the destination instance.</p>
         */
        @NameInMap("DestinationEndpoint")
        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint destinationEndpoint;

        /**
         * <p>The environment label of the DTS instance. Valid values:</p>
         * <ul>
         * <li><strong>normal</strong>: <strong>Normal</strong></li>
         * <li><strong>online</strong>: <strong>Online</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>normal</p>
         */
        @NameInMap("DtsBisLabel")
        public String dtsBisLabel;

        /**
         * <p>The instance ID of the data migration, data synchronization, or change tracking instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtsi03e3zty16i****</p>
         */
        @NameInMap("DtsInstanceID")
        public String dtsInstanceID;

        /**
         * <p>The link specifications.</p>
         * <blockquote>
         * <p>For more information about the specifications and performance test results of each link, see <a href="https://help.aliyun.com/document_detail/26606.html">Data migration link specifications</a> and <a href="https://help.aliyun.com/document_detail/26605.html">Data synchronization link specifications</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>large</p>
         */
        @NameInMap("DtsJobClass")
        public String dtsJobClass;

        /**
         * <p>The synchronization direction. Valid values:</p>
         * <ul>
         * <li><strong>Forward</strong>: forward.</li>
         * <li><strong>Reverse</strong>: reverse.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when the synchronization topology of the data synchronization instance is two-way.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Forward</p>
         */
        @NameInMap("DtsJobDirection")
        public String dtsJobDirection;

        /**
         * <p>The ID of the data migration, data synchronization, or change tracking task.</p>
         * 
         * <strong>example:</strong>
         * <p>i03e3zty16i****</p>
         */
        @NameInMap("DtsJobId")
        public String dtsJobId;

        /**
         * <p>The name of the data migration, data synchronization, or change tracking task.</p>
         * 
         * <strong>example:</strong>
         * <p>Migration between RDS instances</p>
         */
        @NameInMap("DtsJobName")
        public String dtsJobName;

        /**
         * <p>The DU usage of the dedicated cluster task.</p>
         * 
         * <strong>example:</strong>
         * <p>12.0%</p>
         */
        @NameInMap("DuRealUsage")
        public String duRealUsage;

        /**
         * <p>The amount of DTS dedicated cluster resources used, in DUs.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("DuUsage")
        public Long duUsage;

        /**
         * <p>The end time of the timestamp range for the data stored in the change tracking instance. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-26T14:03:21Z</p>
         */
        @NameInMap("EndTimestamp")
        public String endTimestamp;

        /**
         * <p>The error details.</p>
         */
        @NameInMap("ErrorDetails")
        public java.util.List<DescribeDtsJobsResponseBodyDtsJobListErrorDetails> errorDetails;

        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-070211: Connect Source DB failed. cause by [com.mysql.jdbc.exceptions.jdbc4.MySQLNonTransientConnectionException:Could not create connection to database server. Attempted reconnect 3 times. Giving up.][com.mysql.jdbc.exceptions.jdbc4.CommunicationsException:Communications link failure\n\nThe last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.][java.net.ConnectException:Connection timed out (Connection timed out)] About more information in [<a href="https://yq.aliyun.com/articles/499178%5D">https://yq.aliyun.com/articles/499178]</a>.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The safe checkpoint of the ETL task.</p>
         * 
         * <strong>example:</strong>
         * <p>1610540493</p>
         */
        @NameInMap("EtlSafeCheckpoint")
        public String etlSafeCheckpoint;

        /**
         * <p>The expiration time of the instance. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>PayType</strong> parameter is set to <strong>PrePaid</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2022-03-16T08:01:19Z</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The status information of full data verification.</p>
         */
        @NameInMap("FullDataCheckStatus")
        public DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus fullDataCheckStatus;

        /**
         * <p>The status information of incremental data verification.</p>
         */
        @NameInMap("IncDataCheckStatus")
        public DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus incDataCheckStatus;

        /**
         * <p>The information about the DTS Insight intelligent O&amp;M assistant.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("InsightModule")
        public Boolean insightModule;

        /**
         * <p>The type of the DTS task. Valid values:</p>
         * <ul>
         * <li><strong>online</strong>: Migration.</li>
         * <li><strong>sync</strong>: Synchronization.</li>
         * <li><strong>subscribe</strong>: Change tracking.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>online</p>
         */
        @NameInMap("JobType")
        public String jobType;

        /**
         * <p>The maximum number of DUs for the serverless instance.</p>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        @NameInMap("MaxDu")
        public Double maxDu;

        /**
         * <p>The amount of memory used, in MB.</p>
         * 
         * <strong>example:</strong>
         * <p>500</p>
         */
        @NameInMap("MemUsage")
        public String memUsage;

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>dts.retry.err.0046</p>
         */
        @NameInMap("MigrationErrCode")
        public String migrationErrCode;

        /**
         * <p>The ID of the help document for the error code.</p>
         * 
         * <strong>example:</strong>
         * <p>462133</p>
         */
        @NameInMap("MigrationErrHelpDocId")
        public String migrationErrHelpDocId;

        /**
         * <p>The key of the help document for the error code.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-RETRY-ERR-0046</p>
         */
        @NameInMap("MigrationErrHelpDocKey")
        public String migrationErrHelpDocKey;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>dts.retry.err.0046.msg</p>
         */
        @NameInMap("MigrationErrMsg")
        public String migrationErrMsg;

        /**
         * <p>The type of the error code.</p>
         * 
         * <strong>example:</strong>
         * <p>ForeignKey</p>
         */
        @NameInMap("MigrationErrType")
        public String migrationErrType;

        /**
         * <p>The solution to the error.</p>
         * 
         * <strong>example:</strong>
         * <p>dts.retry.err.0046.workaround</p>
         */
        @NameInMap("MigrationErrWorkaround")
        public String migrationErrWorkaround;

        /**
         * <p>The migration type or initialization type.</p>
         */
        @NameInMap("MigrationMode")
        public DescribeDtsJobsResponseBodyDtsJobListMigrationMode migrationMode;

        /**
         * <p>The minimum number of DUs for the serverless instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MinDu")
        public Double minDu;

        /**
         * <p>The source of the task. Valid values:</p>
         * <ul>
         * <li><strong>PTS task</strong></li>
         * <li><strong>DMS task</strong></li>
         * <li><strong>DTS task</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DTS task</p>
         */
        @NameInMap("OriginType")
        public String originType;

        /**
         * <p>The billing method of the instance. Valid values:</p>
         * <ul>
         * <li><strong>PrePaid</strong>: subscription.</li>
         * <li><strong>PostPaid</strong>: pay-as-you-go.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PrePaid</p>
         */
        @NameInMap("PayType")
        public String payType;

        /**
         * <p>The performance information of the data migration or synchronization link.</p>
         */
        @NameInMap("Performance")
        public DescribeDtsJobsResponseBodyDtsJobListPerformance performance;

        /**
         * <p>The precheck status.</p>
         */
        @NameInMap("PrecheckStatus")
        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus precheckStatus;

        /**
         * <p>The reserved parameters of DTS. The value is a JSON string. You can specify this parameter to meet special requirements, such as specifying whether to automatically start a precheck. For more information, see <a href="https://help.aliyun.com/document_detail/176470.html">MigrationReserved parameter description</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;srcHostPorts&quot;:&quot;&quot;,&quot;whitelist.dms.online.ddl.enable&quot;:false,&quot;filterDDL&quot;:false,&quot;sqlparser.dms.original.ddl&quot;:true,&quot;srcOracleType&quot;:&quot;sid&quot;,&quot;maxRetryTime&quot;:43200,&quot;destSSL&quot;:&quot;0&quot;,&quot;destOracleType&quot;:&quot;sid&quot;,&quot;srcSSL&quot;:&quot;0&quot;,&quot;dbListCaseChangeMode&quot;:&quot;default&quot;,&quot;SourceEngineVersion&quot;:&quot;8.0.18&quot;,&quot;srcNetType&quot;:&quot;VPC&quot;,&quot;destNetType&quot;:&quot;VPC&quot;,&quot;srcVpcNetMappingInst&quot;:&quot;172.16.1**.<strong>:10803&quot;,&quot;destVpcNetMappingInst&quot;:&quot;172.16.1</strong>.**:11077&quot;,&quot;useJobTask&quot;:&quot;1&quot;}</p>
         */
        @NameInMap("Reserved")
        public String reserved;

        /**
         * <p>The name of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>default resource group</p>
         */
        @NameInMap("ResourceGroupDisplayName")
        public String resourceGroupDisplayName;

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmzawhxxc****</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The retry state of DTS due to a task exception.</p>
         */
        @NameInMap("RetryState")
        public DescribeDtsJobsResponseBodyDtsJobListRetryState retryState;

        /**
         * <p>The execution details of the reverse synchronization task.</p>
         * <blockquote>
         * <p>This parameter collection is returned only when the task is a data synchronization task and the topology type is two-way.</p>
         * </blockquote>
         */
        @NameInMap("ReverseJob")
        public DescribeDtsJobsResponseBodyDtsJobListReverseJob reverseJob;

        /**
         * <p>The connection information of the source instance.</p>
         */
        @NameInMap("SourceEndpoint")
        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint sourceEndpoint;

        /**
         * <p>The status of the DTS instance. Valid values:</p>
         * <p>Migration task statuses:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Prechecking</strong>: Prechecking.</li>
         * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
         * <li><strong>NotConfigured</strong>: Not configured.</li>
         * <li><strong>Migrating</strong>: Migrating.</li>
         * <li><strong>Suspending</strong>: Pausing.</li>
         * <li><strong>MigrationFailed</strong>: Migration failed.</li>
         * <li><strong>Finished</strong>: Completed.</li>
         * <li><strong>Retrying</strong>: Retrying.</li>
         * <li><strong>Upgrade</strong>: Upgrading.</li>
         * <li><strong>Locked</strong>: Locked.</li>
         * <li><strong>Downgrade</strong>: Downgrading.</li>
         * </ul>
         * <p>Synchronization task statuses:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Prechecking</strong>: Prechecking.</li>
         * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
         * <li><strong>NotConfigured</strong>: Not configured.</li>
         * <li><strong>Initializing</strong>: Initializing.</li>
         * <li><strong>InitializeFailed</strong>: Initialization failed.</li>
         * <li><strong>Synchronizing</strong>: Synchronizing.</li>
         * <li><strong>Failed</strong>: Failed.</li>
         * <li><strong>Suspending</strong>: Pausing.</li>
         * <li><strong>Modifying</strong>: Modifying synchronization objects.</li>
         * <li><strong>ModifyFailed</strong>: Failed to modify synchronization objects.</li>
         * <li><strong>Finished</strong>: Completed.</li>
         * <li><strong>Retrying</strong>: Retrying.</li>
         * <li><strong>Upgrade</strong>: Upgrading.</li>
         * <li><strong>Locked</strong>: Locked.</li>
         * <li><strong>Downgrade</strong>: Downgrading.</li>
         * </ul>
         * <p>Change tracking task statuses:</p>
         * <ul>
         * <li><strong>NotConfigured</strong>: Not configured.</li>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Prechecking</strong>: Prechecking.</li>
         * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
         * <li><strong>Starting</strong>: Starting.</li>
         * <li><strong>Normal</strong>: Normal.</li>
         * <li><strong>Retrying</strong>: Retrying.</li>
         * <li><strong>Abnormal</strong>: Abnormal.</li>
         * <li><strong>Upgrade</strong>: Upgrading.</li>
         * <li><strong>Locked</strong>: Locked.</li>
         * <li><strong>Downgrade</strong>: Downgrading.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Migrating</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The status information of schema verification.</p>
         */
        @NameInMap("StructureDataCheckStatus")
        public DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus structureDataCheckStatus;

        /**
         * <p>The status of schema migration or initial schema synchronization for databases and tables.</p>
         */
        @NameInMap("StructureInitializationStatus")
        public DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus structureInitializationStatus;

        /**
         * <p>The list of tags.</p>
         */
        @NameInMap("TagList")
        public java.util.List<DescribeDtsJobsResponseBodyDtsJobListTagList> tagList;

        /**
         * <p>The time window data check.</p>
         */
        @NameInMap("TimeWindowDataCheckStatus")
        public DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus timeWindowDataCheckStatus;

        public static DescribeDtsJobsResponseBodyDtsJobList build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyDtsJobList self = new DescribeDtsJobsResponseBodyDtsJobList();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyDtsJobList setAppName(String appName) {
            this.appName = appName;
            return this;
        }
        public String getAppName() {
            return this.appName;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setBeginTimestamp(String beginTimestamp) {
            this.beginTimestamp = beginTimestamp;
            return this;
        }
        public String getBeginTimestamp() {
            return this.beginTimestamp;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setCheckpoint(String checkpoint) {
            this.checkpoint = checkpoint;
            return this;
        }
        public String getCheckpoint() {
            return this.checkpoint;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setConsumptionCheckpoint(String consumptionCheckpoint) {
            this.consumptionCheckpoint = consumptionCheckpoint;
            return this;
        }
        public String getConsumptionCheckpoint() {
            return this.consumptionCheckpoint;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setConsumptionClient(String consumptionClient) {
            this.consumptionClient = consumptionClient;
            return this;
        }
        public String getConsumptionClient() {
            return this.consumptionClient;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setCpuUsage(String cpuUsage) {
            this.cpuUsage = cpuUsage;
            return this;
        }
        public String getCpuUsage() {
            return this.cpuUsage;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDataCloudStatus(DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus dataCloudStatus) {
            this.dataCloudStatus = dataCloudStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListDataCloudStatus getDataCloudStatus() {
            return this.dataCloudStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDataEtlStatus(DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus dataEtlStatus) {
            this.dataEtlStatus = dataEtlStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListDataEtlStatus getDataEtlStatus() {
            return this.dataEtlStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDataInitializationStatus(DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus dataInitializationStatus) {
            this.dataInitializationStatus = dataInitializationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListDataInitializationStatus getDataInitializationStatus() {
            return this.dataInitializationStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDataSynchronizationStatus(DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus dataSynchronizationStatus) {
            this.dataSynchronizationStatus = dataSynchronizationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListDataSynchronizationStatus getDataSynchronizationStatus() {
            return this.dataSynchronizationStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDbObject(String dbObject) {
            this.dbObject = dbObject;
            return this;
        }
        public String getDbObject() {
            return this.dbObject;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDedicatedClusterId(String dedicatedClusterId) {
            this.dedicatedClusterId = dedicatedClusterId;
            return this;
        }
        public String getDedicatedClusterId() {
            return this.dedicatedClusterId;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDelay(Long delay) {
            this.delay = delay;
            return this;
        }
        public Long getDelay() {
            return this.delay;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDestinationEndpoint(DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint destinationEndpoint) {
            this.destinationEndpoint = destinationEndpoint;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListDestinationEndpoint getDestinationEndpoint() {
            return this.destinationEndpoint;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDtsBisLabel(String dtsBisLabel) {
            this.dtsBisLabel = dtsBisLabel;
            return this;
        }
        public String getDtsBisLabel() {
            return this.dtsBisLabel;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDtsInstanceID(String dtsInstanceID) {
            this.dtsInstanceID = dtsInstanceID;
            return this;
        }
        public String getDtsInstanceID() {
            return this.dtsInstanceID;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDtsJobClass(String dtsJobClass) {
            this.dtsJobClass = dtsJobClass;
            return this;
        }
        public String getDtsJobClass() {
            return this.dtsJobClass;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDtsJobDirection(String dtsJobDirection) {
            this.dtsJobDirection = dtsJobDirection;
            return this;
        }
        public String getDtsJobDirection() {
            return this.dtsJobDirection;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDtsJobId(String dtsJobId) {
            this.dtsJobId = dtsJobId;
            return this;
        }
        public String getDtsJobId() {
            return this.dtsJobId;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDtsJobName(String dtsJobName) {
            this.dtsJobName = dtsJobName;
            return this;
        }
        public String getDtsJobName() {
            return this.dtsJobName;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDuRealUsage(String duRealUsage) {
            this.duRealUsage = duRealUsage;
            return this;
        }
        public String getDuRealUsage() {
            return this.duRealUsage;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setDuUsage(Long duUsage) {
            this.duUsage = duUsage;
            return this;
        }
        public Long getDuUsage() {
            return this.duUsage;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setEndTimestamp(String endTimestamp) {
            this.endTimestamp = endTimestamp;
            return this;
        }
        public String getEndTimestamp() {
            return this.endTimestamp;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setErrorDetails(java.util.List<DescribeDtsJobsResponseBodyDtsJobListErrorDetails> errorDetails) {
            this.errorDetails = errorDetails;
            return this;
        }
        public java.util.List<DescribeDtsJobsResponseBodyDtsJobListErrorDetails> getErrorDetails() {
            return this.errorDetails;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setEtlSafeCheckpoint(String etlSafeCheckpoint) {
            this.etlSafeCheckpoint = etlSafeCheckpoint;
            return this;
        }
        public String getEtlSafeCheckpoint() {
            return this.etlSafeCheckpoint;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setFullDataCheckStatus(DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus fullDataCheckStatus) {
            this.fullDataCheckStatus = fullDataCheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListFullDataCheckStatus getFullDataCheckStatus() {
            return this.fullDataCheckStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setIncDataCheckStatus(DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus incDataCheckStatus) {
            this.incDataCheckStatus = incDataCheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListIncDataCheckStatus getIncDataCheckStatus() {
            return this.incDataCheckStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setInsightModule(Boolean insightModule) {
            this.insightModule = insightModule;
            return this;
        }
        public Boolean getInsightModule() {
            return this.insightModule;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setJobType(String jobType) {
            this.jobType = jobType;
            return this;
        }
        public String getJobType() {
            return this.jobType;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setMaxDu(Double maxDu) {
            this.maxDu = maxDu;
            return this;
        }
        public Double getMaxDu() {
            return this.maxDu;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setMemUsage(String memUsage) {
            this.memUsage = memUsage;
            return this;
        }
        public String getMemUsage() {
            return this.memUsage;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setMigrationErrCode(String migrationErrCode) {
            this.migrationErrCode = migrationErrCode;
            return this;
        }
        public String getMigrationErrCode() {
            return this.migrationErrCode;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setMigrationErrHelpDocId(String migrationErrHelpDocId) {
            this.migrationErrHelpDocId = migrationErrHelpDocId;
            return this;
        }
        public String getMigrationErrHelpDocId() {
            return this.migrationErrHelpDocId;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setMigrationErrHelpDocKey(String migrationErrHelpDocKey) {
            this.migrationErrHelpDocKey = migrationErrHelpDocKey;
            return this;
        }
        public String getMigrationErrHelpDocKey() {
            return this.migrationErrHelpDocKey;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setMigrationErrMsg(String migrationErrMsg) {
            this.migrationErrMsg = migrationErrMsg;
            return this;
        }
        public String getMigrationErrMsg() {
            return this.migrationErrMsg;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setMigrationErrType(String migrationErrType) {
            this.migrationErrType = migrationErrType;
            return this;
        }
        public String getMigrationErrType() {
            return this.migrationErrType;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setMigrationErrWorkaround(String migrationErrWorkaround) {
            this.migrationErrWorkaround = migrationErrWorkaround;
            return this;
        }
        public String getMigrationErrWorkaround() {
            return this.migrationErrWorkaround;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setMigrationMode(DescribeDtsJobsResponseBodyDtsJobListMigrationMode migrationMode) {
            this.migrationMode = migrationMode;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListMigrationMode getMigrationMode() {
            return this.migrationMode;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setMinDu(Double minDu) {
            this.minDu = minDu;
            return this;
        }
        public Double getMinDu() {
            return this.minDu;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setOriginType(String originType) {
            this.originType = originType;
            return this;
        }
        public String getOriginType() {
            return this.originType;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setPayType(String payType) {
            this.payType = payType;
            return this;
        }
        public String getPayType() {
            return this.payType;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setPerformance(DescribeDtsJobsResponseBodyDtsJobListPerformance performance) {
            this.performance = performance;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListPerformance getPerformance() {
            return this.performance;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setPrecheckStatus(DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus precheckStatus) {
            this.precheckStatus = precheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListPrecheckStatus getPrecheckStatus() {
            return this.precheckStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setReserved(String reserved) {
            this.reserved = reserved;
            return this;
        }
        public String getReserved() {
            return this.reserved;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setResourceGroupDisplayName(String resourceGroupDisplayName) {
            this.resourceGroupDisplayName = resourceGroupDisplayName;
            return this;
        }
        public String getResourceGroupDisplayName() {
            return this.resourceGroupDisplayName;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setRetryState(DescribeDtsJobsResponseBodyDtsJobListRetryState retryState) {
            this.retryState = retryState;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListRetryState getRetryState() {
            return this.retryState;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setReverseJob(DescribeDtsJobsResponseBodyDtsJobListReverseJob reverseJob) {
            this.reverseJob = reverseJob;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListReverseJob getReverseJob() {
            return this.reverseJob;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setSourceEndpoint(DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint sourceEndpoint) {
            this.sourceEndpoint = sourceEndpoint;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListSourceEndpoint getSourceEndpoint() {
            return this.sourceEndpoint;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setStructureDataCheckStatus(DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus structureDataCheckStatus) {
            this.structureDataCheckStatus = structureDataCheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListStructureDataCheckStatus getStructureDataCheckStatus() {
            return this.structureDataCheckStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setStructureInitializationStatus(DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus structureInitializationStatus) {
            this.structureInitializationStatus = structureInitializationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListStructureInitializationStatus getStructureInitializationStatus() {
            return this.structureInitializationStatus;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setTagList(java.util.List<DescribeDtsJobsResponseBodyDtsJobListTagList> tagList) {
            this.tagList = tagList;
            return this;
        }
        public java.util.List<DescribeDtsJobsResponseBodyDtsJobListTagList> getTagList() {
            return this.tagList;
        }

        public DescribeDtsJobsResponseBodyDtsJobList setTimeWindowDataCheckStatus(DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus timeWindowDataCheckStatus) {
            this.timeWindowDataCheckStatus = timeWindowDataCheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyDtsJobListTimeWindowDataCheckStatus getTimeWindowDataCheckStatus() {
            return this.timeWindowDataCheckStatus;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus extends TeaModel {
        /**
         * <p>The error message returned when the ETL task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The task has failed for too long and cannot be recovered</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of the ETL task. Unit: %.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of records that have been processed by the ETL task.</p>
         * 
         * <strong>example:</strong>
         * <p>0/0</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of the ETL task. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Migrating</strong>: Running.</li>
         * <li><strong>Failed</strong>: Execution failed.</li>
         * <li><strong>Finished</strong>: Completed.</li>
         * <li><strong>Catched</strong>: No latency.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus self = new DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus extends TeaModel {
        /**
         * <p>The error message returned when full data migration or initial full data synchronization fails.</p>
         * 
         * <strong>example:</strong>
         * <p>java.lang.NumberFormatException: For input string: &quot;&quot;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of full data migration or initial full data synchronization. Unit: %.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of records that have been migrated or initialized during full data migration or initial full data synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>44755</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of full data migration or initial full data synchronization. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Migrating</strong>: Migrating or initializing.</li>
         * <li><strong>Failed</strong>: Migration or initialization failed.</li>
         * <li><strong>Finished</strong>: Migration or initialization completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus self = new DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus extends TeaModel {
        /**
         * <p>The error message returned when incremental data migration or synchronization fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The task has failed for too long and cannot be recovered</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>Indicates whether the instance specifications need to be upgraded. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * <blockquote>
         * <p>To upgrade the instance specifications, call the <a href="https://help.aliyun.com/document_detail/281093.html">TransferInstanceClass</a> operation.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedUpgrade")
        public Boolean needUpgrade;

        /**
         * <p>The progress of incremental data migration or synchronization. Unit: %.</p>
         * 
         * <strong>example:</strong>
         * <p>95</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of records that have been migrated or synchronized during incremental data migration or synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>0/0</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of incremental data migration or synchronization. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Migrating</strong>: Migrating or synchronizing.</li>
         * <li><strong>Failed</strong>: Migration or synchronization failed.</li>
         * <li><strong>Finished</strong>: Migration or synchronization completed.</li>
         * <li><strong>Catched</strong>: No latency.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Catched</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus self = new DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus setNeedUpgrade(Boolean needUpgrade) {
            this.needUpgrade = needUpgrade;
            return this;
        }
        public Boolean getNeedUpgrade() {
            return this.needUpgrade;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint extends TeaModel {
        /**
         * <p>The name of the database to which the migrated objects belong in the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstestdata</p>
         */
        @NameInMap("DatabaseName")
        public String databaseName;

        /**
         * <p>The database engine of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("EngineName")
        public String engineName;

        /**
         * <p>The instance ID of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1imrtn6fq7h****</p>
         */
        @NameInMap("InstanceID")
        public String instanceID;

        /**
         * <p>The destination instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The endpoint of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.88.***</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The SID of the Oracle database.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>EngineName</strong> parameter of the destination instance is set to <strong>Oracle</strong> and the Oracle database is a non-RAC instance.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testsid</p>
         */
        @NameInMap("OracleSID")
        public String oracleSID;

        /**
         * <p>The database service port of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        @NameInMap("Port")
        public String port;

        /**
         * <p>The region where the destination instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>Indicates whether to use an SSL-encrypted connection. Valid values:</p>
         * <ul>
         * <li><strong>DISABLE</strong>: Do not use an SSL-encrypted connection.</li>
         * <li><strong>ENABLE_WITH_CERTIFICATE</strong>: Use an SSL-encrypted connection and upload a CA certificate.</li>
         * <li><strong>ENABLE_ONLY_4_MONGODB_ALTAS</strong>: Use an SSL-encrypted connection to connect to AWS MongoDB Atlas.</li>
         * <li><strong>ENABLE_ONLY_4_KAFKA_SCRAM_SHA_256</strong>: Use SCRAM-SHA-256 to connect to Kafka.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DISABLE</p>
         */
        @NameInMap("SslSolutionEnum")
        public String sslSolutionEnum;

        /**
         * <p>The database account of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstest</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint self = new DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint setEngineName(String engineName) {
            this.engineName = engineName;
            return this;
        }
        public String getEngineName() {
            return this.engineName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint setInstanceID(String instanceID) {
            this.instanceID = instanceID;
            return this;
        }
        public String getInstanceID() {
            return this.instanceID;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint setOracleSID(String oracleSID) {
            this.oracleSID = oracleSID;
            return this;
        }
        public String getOracleSID() {
            return this.oracleSID;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint setPort(String port) {
            this.port = port;
            return this;
        }
        public String getPort() {
            return this.port;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint setSslSolutionEnum(String sslSolutionEnum) {
            this.sslSolutionEnum = sslSolutionEnum;
            return this;
        }
        public String getSslSolutionEnum() {
            return this.sslSolutionEnum;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListMigrationMode extends TeaModel {
        /**
         * <p>Indicates whether to perform full data migration or initial full data synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DataInitialization")
        public Boolean dataInitialization;

        /**
         * <p>Indicates whether to perform incremental data migration or synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DataSynchronization")
        public Boolean dataSynchronization;

        /**
         * <p>Indicates whether to perform schema migration or initial schema synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("StructureInitialization")
        public Boolean structureInitialization;

        public static DescribeDtsJobsResponseBodyEtlDemoListMigrationMode build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListMigrationMode self = new DescribeDtsJobsResponseBodyEtlDemoListMigrationMode();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListMigrationMode setDataInitialization(Boolean dataInitialization) {
            this.dataInitialization = dataInitialization;
            return this;
        }
        public Boolean getDataInitialization() {
            return this.dataInitialization;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListMigrationMode setDataSynchronization(Boolean dataSynchronization) {
            this.dataSynchronization = dataSynchronization;
            return this;
        }
        public Boolean getDataSynchronization() {
            return this.dataSynchronization;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListMigrationMode setStructureInitialization(Boolean structureInitialization) {
            this.structureInitialization = structureInitialization;
            return this;
        }
        public Boolean getStructureInitialization() {
            return this.structureInitialization;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListPerformance extends TeaModel {
        /**
         * <p>The amount of data migrated or synchronized per second. Unit: MB/s.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Flow")
        public String flow;

        /**
         * <p>The number of SQL statements migrated or synchronized per second, including BEGIN, COMMIT, DML (INSERT, DELETE, and UPDATE), and DDL statements.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Rps")
        public String rps;

        public static DescribeDtsJobsResponseBodyEtlDemoListPerformance build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListPerformance self = new DescribeDtsJobsResponseBodyEtlDemoListPerformance();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPerformance setFlow(String flow) {
            this.flow = flow;
            return this;
        }
        public String getFlow() {
            return this.flow;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPerformance setRps(String rps) {
            this.rps = rps;
            return this;
        }
        public String getRps() {
            return this.rps;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail extends TeaModel {
        /**
         * <p>The precheck item.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK_CONN_SRC</p>
         */
        @NameInMap("CheckItem")
        public String checkItem;

        /**
         * <p>The description of the precheck item.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK_CONN_SRC_DETAIL</p>
         */
        @NameInMap("CheckItemDescription")
        public String checkItemDescription;

        /**
         * <p>The check result. Valid values:</p>
         * <ul>
         * <li><strong>Success</strong>: The item passed the check.</li>
         * <li><strong>Failed</strong>: The item failed the check.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("CheckResult")
        public String checkResult;

        /**
         * <p>The error message returned when the precheck fails.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>CheckResult</strong> parameter is set to <strong>Failed</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Original error: Access denied for user &quot;dtstest&quot;@&quot;100.104.***.**&quot; (using password: YES)</p>
         */
        @NameInMap("FailedReason")
        public String failedReason;

        /**
         * <p>The repair method used when the precheck fails.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>CheckResult</strong> parameter is set to <strong>Failed</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>CHECK_ERROR_DEST_CONN_REPAIR2</p>
         */
        @NameInMap("RepairMethod")
        public String repairMethod;

        public static DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail self = new DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail setCheckItem(String checkItem) {
            this.checkItem = checkItem;
            return this;
        }
        public String getCheckItem() {
            return this.checkItem;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail setCheckItemDescription(String checkItemDescription) {
            this.checkItemDescription = checkItemDescription;
            return this;
        }
        public String getCheckItemDescription() {
            return this.checkItemDescription;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail setCheckResult(String checkResult) {
            this.checkResult = checkResult;
            return this;
        }
        public String getCheckResult() {
            return this.checkResult;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail setFailedReason(String failedReason) {
            this.failedReason = failedReason;
            return this;
        }
        public String getFailedReason() {
            return this.failedReason;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail setRepairMethod(String repairMethod) {
            this.repairMethod = repairMethod;
            return this;
        }
        public String getRepairMethod() {
            return this.repairMethod;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus extends TeaModel {
        /**
         * <p>The execution status of each precheck item.</p>
         */
        @NameInMap("Detail")
        public java.util.List<DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail> detail;

        /**
         * <p>The error message returned when the precheck fails.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK__ERROR_SAME_OBJ.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The overall progress of the precheck. Unit: %.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The precheck status. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Suspending</strong>: Suspending.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Failed</strong>: Precheck failed.</li>
         * <li><strong>Finished</strong>: Precheck completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus self = new DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus setDetail(java.util.List<DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail> detail) {
            this.detail = detail;
            return this;
        }
        public java.util.List<DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatusDetail> getDetail() {
            return this.detail;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListRetryState extends TeaModel {
        /**
         * <p>The error message returned when a retry fails.</p>
         * 
         * <strong>example:</strong>
         * <p>Unexpected error</p>
         */
        @NameInMap("ErrMessage")
        public String errMessage;

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>bi6e22ay243****</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The maximum retry time, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>7200</p>
         */
        @NameInMap("MaxRetryTime")
        public Integer maxRetryTime;

        /**
         * <p>The instance progress.</p>
         * 
         * <strong>example:</strong>
         * <p>03</p>
         */
        @NameInMap("Module")
        public String module;

        /**
         * <p>The number of retries.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("RetryCount")
        public Integer retryCount;

        /**
         * <p>The retry target. Valid values:</p>
         * <ul>
         * <li><strong>srcDB</strong>: Source database.</li>
         * <li><strong>destDB</strong>: Destination database.</li>
         * <li><strong>inner_module</strong>: DTS internal module.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>srcDB</p>
         */
        @NameInMap("RetryTarget")
        public String retryTarget;

        /**
         * <p>The elapsed retry time, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("RetryTime")
        public Integer retryTime;

        /**
         * <p>Specifies whether the task is being retried. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Retrying")
        public Boolean retrying;

        public static DescribeDtsJobsResponseBodyEtlDemoListRetryState build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListRetryState self = new DescribeDtsJobsResponseBodyEtlDemoListRetryState();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListRetryState setErrMessage(String errMessage) {
            this.errMessage = errMessage;
            return this;
        }
        public String getErrMessage() {
            return this.errMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListRetryState setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListRetryState setMaxRetryTime(Integer maxRetryTime) {
            this.maxRetryTime = maxRetryTime;
            return this;
        }
        public Integer getMaxRetryTime() {
            return this.maxRetryTime;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListRetryState setModule(String module) {
            this.module = module;
            return this;
        }
        public String getModule() {
            return this.module;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListRetryState setRetryCount(Integer retryCount) {
            this.retryCount = retryCount;
            return this;
        }
        public Integer getRetryCount() {
            return this.retryCount;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListRetryState setRetryTarget(String retryTarget) {
            this.retryTarget = retryTarget;
            return this;
        }
        public String getRetryTarget() {
            return this.retryTarget;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListRetryState setRetryTime(Integer retryTime) {
            this.retryTime = retryTime;
            return this;
        }
        public Integer getRetryTime() {
            return this.retryTime;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListRetryState setRetrying(Boolean retrying) {
            this.retrying = retrying;
            return this;
        }
        public Boolean getRetrying() {
            return this.retrying;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus extends TeaModel {
        /**
         * <p>The error message returned when initial full data synchronization fails.</p>
         * 
         * <strong>example:</strong>
         * <p>java.lang.NumberFormatException: For input string: &quot;&quot;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of initial full data synchronization, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of records that have been synchronized during initial full data synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>43071</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of initial full data synchronization. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: The task is not started.</li>
         * <li><strong>Migrating</strong>: Initial synchronization is in progress.</li>
         * <li><strong>Failed</strong>: Initial synchronization failed.</li>
         * <li><strong>Finished</strong>: Initial synchronization is completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus self = new DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus extends TeaModel {
        /**
         * <p>The error message returned when incremental data synchronization fails.</p>
         * 
         * <strong>example:</strong>
         * <p>The task has failed for too long and cannot be recovered</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>Indicates whether the instance specifications need to be upgraded. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * <blockquote>
         * <p>To upgrade the instance specifications, call the <a href="https://help.aliyun.com/document_detail/281093.html">TransferInstanceClass</a> operation.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedUpgrade")
        public Boolean needUpgrade;

        /**
         * <p>The progress of incremental data synchronization, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of records that have been migrated or synchronized during incremental data migration or synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>20001</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of incremental data synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>Migrating</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus self = new DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus setNeedUpgrade(Boolean needUpgrade) {
            this.needUpgrade = needUpgrade;
            return this;
        }
        public Boolean getNeedUpgrade() {
            return this.needUpgrade;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint extends TeaModel {
        /**
         * <p>The name of the database to which the synchronized objects belong in the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstestdata</p>
         */
        @NameInMap("DatabaseName")
        public String databaseName;

        /**
         * <p>The database engine of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("EngineName")
        public String engineName;

        /**
         * <p>The instance ID of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1162kryivb8****</p>
         */
        @NameInMap("InstanceID")
        public String instanceID;

        /**
         * <p>The destination instance type.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The endpoint of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.88.***</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The SID of the Oracle database.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>EngineName</strong> parameter of the destination instance is set to <strong>Oracle</strong> and the Oracle database is a non-RAC instance.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testsid</p>
         */
        @NameInMap("OracleSID")
        public String oracleSID;

        /**
         * <p>The database service port of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        @NameInMap("Port")
        public String port;

        /**
         * <p>The region where the destination instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>Indicates whether to use an SSL-encrypted connection. Valid values:</p>
         * <ul>
         * <li><strong>DISABLE</strong>: Do not use an SSL-encrypted connection.</li>
         * <li><strong>ENABLE_WITH_CERTIFICATE</strong>: Use an SSL-encrypted connection and upload a CA certificate.</li>
         * <li><strong>ENABLE_ONLY_4_MONGODB_ALTAS</strong>: Use an SSL-encrypted connection to connect to AWS MongoDB Atlas.</li>
         * <li><strong>ENABLE_ONLY_4_KAFKA_SCRAM_SHA_256</strong>: Use SCRAM-SHA-256 to connect to Kafka.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DISABLE</p>
         */
        @NameInMap("SslSolutionEnum")
        public String sslSolutionEnum;

        /**
         * <p>The database account of the destination instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstest</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint self = new DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint setEngineName(String engineName) {
            this.engineName = engineName;
            return this;
        }
        public String getEngineName() {
            return this.engineName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint setInstanceID(String instanceID) {
            this.instanceID = instanceID;
            return this;
        }
        public String getInstanceID() {
            return this.instanceID;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint setOracleSID(String oracleSID) {
            this.oracleSID = oracleSID;
            return this;
        }
        public String getOracleSID() {
            return this.oracleSID;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint setPort(String port) {
            this.port = port;
            return this;
        }
        public String getPort() {
            return this.port;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint setSslSolutionEnum(String sslSolutionEnum) {
            this.sslSolutionEnum = sslSolutionEnum;
            return this;
        }
        public String getSslSolutionEnum() {
            return this.sslSolutionEnum;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListReverseJobMigrationMode extends TeaModel {
        /**
         * <p>Indicates whether to perform full data migration or initial full data synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DataInitialization")
        public Boolean dataInitialization;

        /**
         * <p>Indicates whether to perform incremental data migration or synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DataSynchronization")
        public Boolean dataSynchronization;

        /**
         * <p>Indicates whether to perform schema migration or initial schema synchronization. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("StructureInitialization")
        public Boolean structureInitialization;

        public static DescribeDtsJobsResponseBodyEtlDemoListReverseJobMigrationMode build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListReverseJobMigrationMode self = new DescribeDtsJobsResponseBodyEtlDemoListReverseJobMigrationMode();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobMigrationMode setDataInitialization(Boolean dataInitialization) {
            this.dataInitialization = dataInitialization;
            return this;
        }
        public Boolean getDataInitialization() {
            return this.dataInitialization;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobMigrationMode setDataSynchronization(Boolean dataSynchronization) {
            this.dataSynchronization = dataSynchronization;
            return this;
        }
        public Boolean getDataSynchronization() {
            return this.dataSynchronization;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobMigrationMode setStructureInitialization(Boolean structureInitialization) {
            this.structureInitialization = structureInitialization;
            return this;
        }
        public Boolean getStructureInitialization() {
            return this.structureInitialization;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListReverseJobPerformance extends TeaModel {
        /**
         * <p>The amount of data migrated or synchronized per second. Unit: MB/s.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Flow")
        public String flow;

        /**
         * <p>The number of SQL statements migrated or synchronized per second, including BEGIN, COMMIT, DML (INSERT, DELETE, and UPDATE), and DDL statements.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Rps")
        public String rps;

        public static DescribeDtsJobsResponseBodyEtlDemoListReverseJobPerformance build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListReverseJobPerformance self = new DescribeDtsJobsResponseBodyEtlDemoListReverseJobPerformance();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPerformance setFlow(String flow) {
            this.flow = flow;
            return this;
        }
        public String getFlow() {
            return this.flow;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPerformance setRps(String rps) {
            this.rps = rps;
            return this;
        }
        public String getRps() {
            return this.rps;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail extends TeaModel {
        /**
         * <p>The precheck item.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK_CONN_SRC</p>
         */
        @NameInMap("CheckItem")
        public String checkItem;

        /**
         * <p>The description of the precheck item.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK_CONN_SRC_DETAIL</p>
         */
        @NameInMap("CheckItemDescription")
        public String checkItemDescription;

        /**
         * <p>The check result. Valid values:</p>
         * <ul>
         * <li><strong>Success</strong>: The item passed the check.</li>
         * <li><strong>Failed</strong>: The item failed the check.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("CheckResult")
        public String checkResult;

        /**
         * <p>The error message returned when the precheck fails.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>CheckResult</strong> parameter is set to <strong>Failed</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Original error: Access denied for user &quot;dtstest&quot;@&quot;100.104.XXX.XX&quot; (using password: YES)</p>
         */
        @NameInMap("FailedReason")
        public String failedReason;

        /**
         * <p>The repair method used when the precheck fails.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>CheckResult</strong> parameter is set to <strong>Failed</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>CHECK_ERROR_DEST_CONN_REPAIR2</p>
         */
        @NameInMap("RepairMethod")
        public String repairMethod;

        public static DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail self = new DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail setCheckItem(String checkItem) {
            this.checkItem = checkItem;
            return this;
        }
        public String getCheckItem() {
            return this.checkItem;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail setCheckItemDescription(String checkItemDescription) {
            this.checkItemDescription = checkItemDescription;
            return this;
        }
        public String getCheckItemDescription() {
            return this.checkItemDescription;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail setCheckResult(String checkResult) {
            this.checkResult = checkResult;
            return this;
        }
        public String getCheckResult() {
            return this.checkResult;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail setFailedReason(String failedReason) {
            this.failedReason = failedReason;
            return this;
        }
        public String getFailedReason() {
            return this.failedReason;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail setRepairMethod(String repairMethod) {
            this.repairMethod = repairMethod;
            return this;
        }
        public String getRepairMethod() {
            return this.repairMethod;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus extends TeaModel {
        /**
         * <p>The execution status of each precheck item.</p>
         */
        @NameInMap("Detail")
        public java.util.List<DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail> detail;

        /**
         * <p>The error message returned when the precheck fails.</p>
         * 
         * <strong>example:</strong>
         * <p>CHECK__ERROR_SAME_OBJ</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The overall progress of the precheck. Unit: %.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The precheck status. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Suspending</strong>: Suspending.</li>
         * <li><strong>Checking</strong>: Checking.</li>
         * <li><strong>Failed</strong>: Precheck failed.</li>
         * <li><strong>Finished</strong>: Precheck completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus self = new DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus setDetail(java.util.List<DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail> detail) {
            this.detail = detail;
            return this;
        }
        public java.util.List<DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatusDetail> getDetail() {
            return this.detail;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint extends TeaModel {
        /**
         * <p>The name of the database to which the migrated objects belong in the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstestdata</p>
         */
        @NameInMap("DatabaseName")
        public String databaseName;

        /**
         * <p>The database engine of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("EngineName")
        public String engineName;

        /**
         * <p>The source instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1imrtn6fq7h****</p>
         */
        @NameInMap("InstanceID")
        public String instanceID;

        /**
         * <p>The type of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The endpoint of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.XX.XX</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The SID of the Oracle database.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>EngineName</strong> parameter of the source instance is set to <strong>Oracle</strong> and the Oracle database is a non-Real Application Cluster instance.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testsid</p>
         */
        @NameInMap("OracleSID")
        public String oracleSID;

        /**
         * <p>The database service port of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        @NameInMap("Port")
        public String port;

        /**
         * <p>The region where the source instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>Indicates whether to use an SSL-encrypted connection. Valid values:</p>
         * <ul>
         * <li><strong>DISABLE</strong>: Do not use an SSL-encrypted connection.</li>
         * <li><strong>ENABLE_WITH_CERTIFICATE</strong>: Use an SSL-encrypted connection and upload a CA certificate.</li>
         * <li><strong>ENABLE_ONLY_4_MONGODB_ALTAS</strong>: Use an SSL-encrypted connection to connect to AWS MongoDB Atlas.</li>
         * <li><strong>ENABLE_ONLY_4_KAFKA_SCRAM_SHA_256</strong>: Use SCRAM-SHA-256 to connect to Kafka.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DISABLE</p>
         */
        @NameInMap("SslSolutionEnum")
        public String sslSolutionEnum;

        /**
         * <p>The database account of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstest</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint self = new DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint setEngineName(String engineName) {
            this.engineName = engineName;
            return this;
        }
        public String getEngineName() {
            return this.engineName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint setInstanceID(String instanceID) {
            this.instanceID = instanceID;
            return this;
        }
        public String getInstanceID() {
            return this.instanceID;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint setOracleSID(String oracleSID) {
            this.oracleSID = oracleSID;
            return this;
        }
        public String getOracleSID() {
            return this.oracleSID;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint setPort(String port) {
            this.port = port;
            return this;
        }
        public String getPort() {
            return this.port;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint setSslSolutionEnum(String sslSolutionEnum) {
            this.sslSolutionEnum = sslSolutionEnum;
            return this;
        }
        public String getSslSolutionEnum() {
            return this.sslSolutionEnum;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus extends TeaModel {
        /**
         * <p>The error message returned when initial schema synchronization for databases and tables fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-1020042 Execute sql error sql: ERROR: type &quot;geometry&quot; does not exist;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of initial schema synchronization for databases and tables, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of tables for which initial schema synchronization is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of initial schema synchronization for databases and tables. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Migrating</strong>: Initializing.</li>
         * <li><strong>Failed</strong>: Initialization failed.</li>
         * <li><strong>Finished</strong>: Initialization completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus self = new DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListReverseJob extends TeaModel {
        /**
         * <p>The checkpoint of incremental data synchronization. The value is a UNIX timestamp, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1616980369</p>
         */
        @NameInMap("Checkpoint")
        public String checkpoint;

        /**
         * <p>The time when the task was created. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-16T08:01:19Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The status of initial full data synchronization.</p>
         */
        @NameInMap("DataInitializationStatus")
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus dataInitializationStatus;

        /**
         * <p>The status of incremental data synchronization.</p>
         */
        @NameInMap("DataSynchronizationStatus")
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus dataSynchronizationStatus;

        /**
         * <p>The schema definition of the synchronization objects. The value is a JSON string and supports certain regular expressions. For more information and examples, see <a href="https://help.aliyun.com/document_detail/209545.html">Configure objects for data migration, synchronization, or change tracking</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;dtstestdata&quot;: { &quot;name&quot;: &quot;dtstestdata&quot;, &quot;all&quot;: true }}</p>
         */
        @NameInMap("DbObject")
        public String dbObject;

        /**
         * <p>The latency of incremental data synchronization, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Delay")
        public Long delay;

        /**
         * <p>The connection information of the destination instance.</p>
         */
        @NameInMap("DestinationEndpoint")
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint destinationEndpoint;

        /**
         * <p>The instance ID of the data synchronization instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtsi03e3zty16i****</p>
         */
        @NameInMap("DtsInstanceID")
        public String dtsInstanceID;

        /**
         * <p>The link specification.</p>
         * <blockquote>
         * <p>For more information about link specifications and performance test results, see <a href="https://help.aliyun.com/document_detail/26605.html">Data synchronization link specifications</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>large</p>
         */
        @NameInMap("DtsJobClass")
        public String dtsJobClass;

        /**
         * <p>The synchronization direction. The value is fixed as <strong>Reverse</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>Reverse</p>
         */
        @NameInMap("DtsJobDirection")
        public String dtsJobDirection;

        /**
         * <p>The ID of the synchronization task.</p>
         * 
         * <strong>example:</strong>
         * <p>i03e3zty16i****</p>
         */
        @NameInMap("DtsJobId")
        public String dtsJobId;

        /**
         * <p>The name of the synchronization task.</p>
         * 
         * <strong>example:</strong>
         * <p>Migration between RDS instances</p>
         */
        @NameInMap("DtsJobName")
        public String dtsJobName;

        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-070211: Connect Source DB failed. cause by [com.mysql.jdbc.exceptions.jdbc4.MySQLNonTransientConnectionException:Could not create connection to database server. Attempted reconnect 3 times. Giving up.][com.mysql.jdbc.exceptions.jdbc4.CommunicationsException:Communications link failure\n\nThe last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.][java.net.ConnectException:Connection timed out (Connection timed out)] About more information in [<a href="https://yq.aliyun.com/articles/499178%5D">https://yq.aliyun.com/articles/499178]</a>.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The safe checkpoint of the ETL task.</p>
         * 
         * <strong>example:</strong>
         * <p>161054****</p>
         */
        @NameInMap("EtlSafeCheckpoint")
        public String etlSafeCheckpoint;

        /**
         * <p>The expiration time of the instance. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>PayType</strong> parameter is set to <strong>PrePaid</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2022-03-16T08:01:19Z</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The migration type or initial synchronization type.</p>
         */
        @NameInMap("MigrationMode")
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobMigrationMode migrationMode;

        /**
         * <p>The billing method of the instance. Valid values:</p>
         * <ul>
         * <li><strong>PrePaid</strong>: subscription.</li>
         * <li><strong>PostPaid</strong>: pay-as-you-go.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PostPaid</p>
         */
        @NameInMap("PayType")
        public String payType;

        /**
         * <p>The performance information of the data migration or synchronization link.</p>
         */
        @NameInMap("Performance")
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPerformance performance;

        /**
         * <p>The precheck status.</p>
         */
        @NameInMap("PrecheckStatus")
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus precheckStatus;

        /**
         * <p>The reserved parameter for DTS. The value is a JSON string. You can specify this parameter to meet special requirements, such as whether to automatically start a precheck. For more information, see <a href="https://help.aliyun.com/document_detail/176470.html">MigrationReserved metric description</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;srcHostPorts&quot;:&quot;&quot;,&quot;whitelist.dms.online.ddl.enable&quot;:false,&quot;filterDDL&quot;:false,&quot;sqlparser.dms.original.ddl&quot;:true,&quot;srcOracleType&quot;:&quot;sid&quot;,&quot;maxRetryTime&quot;:43200,&quot;destSSL&quot;:&quot;0&quot;,&quot;destOracleType&quot;:&quot;sid&quot;,&quot;srcSSL&quot;:&quot;0&quot;,&quot;dbListCaseChangeMode&quot;:&quot;default&quot;,&quot;SourceEngineVersion&quot;:&quot;8.0.18&quot;,&quot;srcNetType&quot;:&quot;VPC&quot;,&quot;destNetType&quot;:&quot;VPC&quot;,&quot;srcVpcNetMappingInst&quot;:&quot;172.16.1**.<strong>:10803&quot;,&quot;destVpcNetMappingInst&quot;:&quot;172.16.1</strong>.**:11077&quot;,&quot;useJobTask&quot;:&quot;1&quot;}</p>
         */
        @NameInMap("Reserved")
        public String reserved;

        /**
         * <p>The connection information of the source instance.</p>
         */
        @NameInMap("SourceEndpoint")
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint sourceEndpoint;

        /**
         * <p>The status of the reverse synchronization task. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: The task is not started.</li>
         * <li><strong>Prechecking</strong>: The task is being prechecked.</li>
         * <li><strong>PrecheckFailed</strong>: The precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: The precheck passed.</li>
         * <li><strong>NotConfigured</strong>: The task is not configured.</li>
         * <li><strong>Initializing</strong>: Initial synchronization is in progress.</li>
         * <li><strong>InitializeFailed</strong>: Initial synchronization failed.</li>
         * <li><strong>Synchronizing</strong>: The task is being synchronized.</li>
         * <li><strong>Failed</strong>: The synchronization failed.</li>
         * <li><strong>Suspending</strong>: The task is being suspended.</li>
         * <li><strong>Modifying</strong>: The synchronization objects are being modified.</li>
         * <li><strong>ModifyFailed</strong>: The synchronization objects failed to be modified.</li>
         * <li><strong>Finished</strong>: The task is completed.</li>
         * <li><strong>Retrying</strong>: The task is being retried.</li>
         * <li><strong>Upgrade</strong>: The task is being upgraded.</li>
         * <li><strong>Locked</strong>: The task is locked.</li>
         * <li><strong>Downgrade</strong>: The task is being downgraded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Synchronizing</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The status of initial schema synchronization.</p>
         */
        @NameInMap("StructureInitializationStatus")
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus structureInitializationStatus;

        public static DescribeDtsJobsResponseBodyEtlDemoListReverseJob build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListReverseJob self = new DescribeDtsJobsResponseBodyEtlDemoListReverseJob();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setCheckpoint(String checkpoint) {
            this.checkpoint = checkpoint;
            return this;
        }
        public String getCheckpoint() {
            return this.checkpoint;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setDataInitializationStatus(DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus dataInitializationStatus) {
            this.dataInitializationStatus = dataInitializationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataInitializationStatus getDataInitializationStatus() {
            return this.dataInitializationStatus;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setDataSynchronizationStatus(DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus dataSynchronizationStatus) {
            this.dataSynchronizationStatus = dataSynchronizationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDataSynchronizationStatus getDataSynchronizationStatus() {
            return this.dataSynchronizationStatus;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setDbObject(String dbObject) {
            this.dbObject = dbObject;
            return this;
        }
        public String getDbObject() {
            return this.dbObject;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setDelay(Long delay) {
            this.delay = delay;
            return this;
        }
        public Long getDelay() {
            return this.delay;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setDestinationEndpoint(DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint destinationEndpoint) {
            this.destinationEndpoint = destinationEndpoint;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobDestinationEndpoint getDestinationEndpoint() {
            return this.destinationEndpoint;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setDtsInstanceID(String dtsInstanceID) {
            this.dtsInstanceID = dtsInstanceID;
            return this;
        }
        public String getDtsInstanceID() {
            return this.dtsInstanceID;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setDtsJobClass(String dtsJobClass) {
            this.dtsJobClass = dtsJobClass;
            return this;
        }
        public String getDtsJobClass() {
            return this.dtsJobClass;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setDtsJobDirection(String dtsJobDirection) {
            this.dtsJobDirection = dtsJobDirection;
            return this;
        }
        public String getDtsJobDirection() {
            return this.dtsJobDirection;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setDtsJobId(String dtsJobId) {
            this.dtsJobId = dtsJobId;
            return this;
        }
        public String getDtsJobId() {
            return this.dtsJobId;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setDtsJobName(String dtsJobName) {
            this.dtsJobName = dtsJobName;
            return this;
        }
        public String getDtsJobName() {
            return this.dtsJobName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setEtlSafeCheckpoint(String etlSafeCheckpoint) {
            this.etlSafeCheckpoint = etlSafeCheckpoint;
            return this;
        }
        public String getEtlSafeCheckpoint() {
            return this.etlSafeCheckpoint;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setMigrationMode(DescribeDtsJobsResponseBodyEtlDemoListReverseJobMigrationMode migrationMode) {
            this.migrationMode = migrationMode;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobMigrationMode getMigrationMode() {
            return this.migrationMode;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setPayType(String payType) {
            this.payType = payType;
            return this;
        }
        public String getPayType() {
            return this.payType;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setPerformance(DescribeDtsJobsResponseBodyEtlDemoListReverseJobPerformance performance) {
            this.performance = performance;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPerformance getPerformance() {
            return this.performance;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setPrecheckStatus(DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus precheckStatus) {
            this.precheckStatus = precheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobPrecheckStatus getPrecheckStatus() {
            return this.precheckStatus;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setReserved(String reserved) {
            this.reserved = reserved;
            return this;
        }
        public String getReserved() {
            return this.reserved;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setSourceEndpoint(DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint sourceEndpoint) {
            this.sourceEndpoint = sourceEndpoint;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobSourceEndpoint getSourceEndpoint() {
            return this.sourceEndpoint;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob setStructureInitializationStatus(DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus structureInitializationStatus) {
            this.structureInitializationStatus = structureInitializationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJobStructureInitializationStatus getStructureInitializationStatus() {
            return this.structureInitializationStatus;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint extends TeaModel {
        /**
         * <p>The name of the database to which the migrated objects belong in the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstestdata</p>
         */
        @NameInMap("DatabaseName")
        public String databaseName;

        /**
         * <p>The database engine of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("EngineName")
        public String engineName;

        /**
         * <p>The source instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-bp1162kryivb8****</p>
         */
        @NameInMap("InstanceID")
        public String instanceID;

        /**
         * <p>The type of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The endpoint of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>172.16.88.***</p>
         */
        @NameInMap("Ip")
        public String ip;

        /**
         * <p>The SID of the Oracle database.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>EngineName</strong> parameter of the source instance is set to <strong>Oracle</strong> and the Oracle database is a non-Real Application Cluster instance.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>testsid</p>
         */
        @NameInMap("OracleSID")
        public String oracleSID;

        /**
         * <p>The database service port of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>3306</p>
         */
        @NameInMap("Port")
        public String port;

        /**
         * <p>The region where the source instance resides. For more information, see <a href="https://help.aliyun.com/document_detail/141033.html">Supported regions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>Indicates whether to use an SSL-encrypted connection. Valid values:</p>
         * <ul>
         * <li><strong>DISABLE</strong>: Do not use an SSL-encrypted connection.</li>
         * <li><strong>ENABLE_WITH_CERTIFICATE</strong>: Use an SSL-encrypted connection and upload a CA certificate.</li>
         * <li><strong>ENABLE_ONLY_4_MONGODB_ALTAS</strong>: Use an SSL-encrypted connection to connect to AWS MongoDB Atlas.</li>
         * <li><strong>ENABLE_ONLY_4_KAFKA_SCRAM_SHA_256</strong>: Use SCRAM-SHA-256 to connect to Kafka.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DISABLE</p>
         */
        @NameInMap("SslSolutionEnum")
        public String sslSolutionEnum;

        /**
         * <p>The database account of the source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtstest</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint self = new DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint setDatabaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }
        public String getDatabaseName() {
            return this.databaseName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint setEngineName(String engineName) {
            this.engineName = engineName;
            return this;
        }
        public String getEngineName() {
            return this.engineName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint setInstanceID(String instanceID) {
            this.instanceID = instanceID;
            return this;
        }
        public String getInstanceID() {
            return this.instanceID;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint setIp(String ip) {
            this.ip = ip;
            return this;
        }
        public String getIp() {
            return this.ip;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint setOracleSID(String oracleSID) {
            this.oracleSID = oracleSID;
            return this;
        }
        public String getOracleSID() {
            return this.oracleSID;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint setPort(String port) {
            this.port = port;
            return this;
        }
        public String getPort() {
            return this.port;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint setSslSolutionEnum(String sslSolutionEnum) {
            this.sslSolutionEnum = sslSolutionEnum;
            return this;
        }
        public String getSslSolutionEnum() {
            return this.sslSolutionEnum;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus extends TeaModel {
        /**
         * <p>The error message returned when schema migration or initial schema synchronization for databases and tables fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-1020042 Execute sql error sql: ERROR: type &quot;geometry&quot; does not exist;</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The progress of schema migration or initial schema synchronization for databases and tables, in percentage.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Percent")
        public String percent;

        /**
         * <p>The number of tables for which schema migration or initial schema synchronization is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Progress")
        public String progress;

        /**
         * <p>The status of schema migration or initial schema synchronization for databases and tables. Valid values:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Migrating</strong>: Migrating or initializing.</li>
         * <li><strong>Failed</strong>: Migration or initialization failed.</li>
         * <li><strong>Finished</strong>: Migration or initialization completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Finished</p>
         */
        @NameInMap("Status")
        public String status;

        public static DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus self = new DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus setPercent(String percent) {
            this.percent = percent;
            return this;
        }
        public String getPercent() {
            return this.percent;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus setProgress(String progress) {
            this.progress = progress;
            return this;
        }
        public String getProgress() {
            return this.progress;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoListTagList extends TeaModel {
        /**
         * <p>The key of the tag.</p>
         * 
         * <strong>example:</strong>
         * <p>testkey</p>
         */
        @NameInMap("TagKey")
        public String tagKey;

        /**
         * <p>The value of the tag.</p>
         * 
         * <strong>example:</strong>
         * <p>testvalue</p>
         */
        @NameInMap("TagValue")
        public String tagValue;

        public static DescribeDtsJobsResponseBodyEtlDemoListTagList build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoListTagList self = new DescribeDtsJobsResponseBodyEtlDemoListTagList();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoListTagList setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public DescribeDtsJobsResponseBodyEtlDemoListTagList setTagValue(String tagValue) {
            this.tagValue = tagValue;
            return this;
        }
        public String getTagValue() {
            return this.tagValue;
        }

    }

    public static class DescribeDtsJobsResponseBodyEtlDemoList extends TeaModel {
        /**
         * <p>Indicates whether the change tracking instance is of the new version. A value of <strong>new</strong> indicates a new-version change tracking instance.</p>
         * <blockquote>
         * <p>This parameter is returned only for new-version change tracking instances.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>new</p>
         */
        @NameInMap("AppName")
        public String appName;

        /**
         * <p>The start time of the timestamp range for the data stored in the change tracking instance. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-15T08:25:34Z</p>
         */
        @NameInMap("BeginTimestamp")
        public String beginTimestamp;

        /**
         * <p>The start offset or synchronization offset for incremental data migration. The value is a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1616899019</p>
         */
        @NameInMap("Checkpoint")
        public String checkpoint;

        /**
         * <p>The consumption checkpoint of the downstream consumer for the change tracking instance. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-23T07:30:31Z</p>
         */
        @NameInMap("ConsumptionCheckpoint")
        public String consumptionCheckpoint;

        /**
         * <p>The information about the downstream consumer client, which consists of the IP address and a random number generated by DTS.</p>
         * 
         * <strong>example:</strong>
         * <p>114...:dts******</p>
         */
        @NameInMap("ConsumptionClient")
        public String consumptionClient;

        /**
         * <p>The time when the task was created. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-16T08:01:19Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The status of the ETL task.</p>
         * <blockquote>
         * <p>This parameter is returned only after an ETL task is configured.</p>
         * </blockquote>
         */
        @NameInMap("DataEtlStatus")
        public DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus dataEtlStatus;

        /**
         * <p>The status of full data migration or initial full data synchronization.</p>
         */
        @NameInMap("DataInitializationStatus")
        public DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus dataInitializationStatus;

        /**
         * <p>The status of incremental data migration or synchronization.</p>
         */
        @NameInMap("DataSynchronizationStatus")
        public DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus dataSynchronizationStatus;

        /**
         * <p>The objects to be migrated, synchronized, or tracked. For more information, see <a href="https://help.aliyun.com/document_detail/209545.html">Objects to be migrated, synchronized, or tracked</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;dtstestdata&quot;: { &quot;name&quot;: &quot;dtstestdata&quot;, &quot;all&quot;: true }}</p>
         */
        @NameInMap("DbObject")
        public String dbObject;

        /**
         * <p>The latency of incremental data migration or synchronization.</p>
         * <blockquote>
         * <p>If you query a data migration task, the unit of this parameter is milliseconds. If you query a data synchronization task, the unit of this parameter is seconds.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Delay")
        public Long delay;

        /**
         * <p>The connection information of the destination instance.</p>
         */
        @NameInMap("DestinationEndpoint")
        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint destinationEndpoint;

        /**
         * <p>The instance ID of the data migration, data synchronization, or change tracking instance.</p>
         * 
         * <strong>example:</strong>
         * <p>dtsi03e3zty16i****</p>
         */
        @NameInMap("DtsInstanceID")
        public String dtsInstanceID;

        /**
         * <p>The link specifications.</p>
         * <blockquote>
         * <p>For more information about the specifications and performance test results of each link, see <a href="https://help.aliyun.com/document_detail/26606.html">Data migration link specifications</a> and <a href="https://help.aliyun.com/document_detail/26605.html">Data synchronization link specifications</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>large</p>
         */
        @NameInMap("DtsJobClass")
        public String dtsJobClass;

        /**
         * <p>The synchronization direction. Valid values:</p>
         * <ul>
         * <li><strong>Forward</strong>: forward.</li>
         * <li><strong>Reverse</strong>: reverse.</li>
         * </ul>
         * <blockquote>
         * <p>This parameter is returned only when the synchronization topology of the data synchronization instance is two-way.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Forward</p>
         */
        @NameInMap("DtsJobDirection")
        public String dtsJobDirection;

        /**
         * <p>The ID of the data migration, data synchronization, or change tracking task.</p>
         * 
         * <strong>example:</strong>
         * <p>i03e3zty16i****</p>
         */
        @NameInMap("DtsJobId")
        public String dtsJobId;

        /**
         * <p>The name of the data migration, data synchronization, or change tracking task.</p>
         * 
         * <strong>example:</strong>
         * <p>Migration between RDS instances</p>
         */
        @NameInMap("DtsJobName")
        public String dtsJobName;

        /**
         * <p>The end time of the timestamp range for the data stored in the change tracking instance. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-03-26T14:03:21Z</p>
         */
        @NameInMap("EndTimestamp")
        public String endTimestamp;

        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>DTS-070211: Connect Source DB failed. cause by [com.mysql.jdbc.exceptions.jdbc4.MySQLNonTransientConnectionException:Could not create connection to database server. Attempted reconnect 3 times. Giving up.][com.mysql.jdbc.exceptions.jdbc4.CommunicationsException:Communications link failure\n\nThe last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.][java.net.ConnectException:Connection timed out (Connection timed out)] About more information in [<a href="https://yq.aliyun.com/articles/499178%5D">https://yq.aliyun.com/articles/499178]</a>.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The safe checkpoint of the ETL task.</p>
         * 
         * <strong>example:</strong>
         * <p>161054****</p>
         */
        @NameInMap("EtlSafeCheckpoint")
        public String etlSafeCheckpoint;

        /**
         * <p>The expiration time of the instance. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format in UTC.</p>
         * <blockquote>
         * <p>This parameter is returned only when the <strong>PayType</strong> parameter is set to <strong>PrePaid</strong>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2022-03-16T08:01:19Z</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The task type of the DTS instance. Valid values:</p>
         * <ul>
         * <li><strong>online</strong>: Migration.</li>
         * <li><strong>sync</strong>: Synchronization.</li>
         * <li><strong>subscribe</strong>: Change tracking.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>online</p>
         */
        @NameInMap("JobType")
        public String jobType;

        /**
         * <p>The migration type or initial synchronization type.</p>
         */
        @NameInMap("MigrationMode")
        public DescribeDtsJobsResponseBodyEtlDemoListMigrationMode migrationMode;

        /**
         * <p>The source of the task. Valid values:</p>
         * <ul>
         * <li><strong>PTS task</strong></li>
         * <li><strong>DMS task</strong></li>
         * <li><strong>DTS task</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DTS task</p>
         */
        @NameInMap("OriginType")
        public String originType;

        /**
         * <p>The billing method of the instance. Valid values:</p>
         * <ul>
         * <li><strong>PrePaid</strong>: subscription.</li>
         * <li><strong>PostPaid</strong>: pay-as-you-go.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PrePaid</p>
         */
        @NameInMap("PayType")
        public String payType;

        /**
         * <p>The performance information of the data migration or synchronization link.</p>
         */
        @NameInMap("Performance")
        public DescribeDtsJobsResponseBodyEtlDemoListPerformance performance;

        /**
         * <p>The precheck status.</p>
         */
        @NameInMap("PrecheckStatus")
        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus precheckStatus;

        /**
         * <p>The reserved parameter of DTS. The value is a JSON string. You can specify this parameter to meet special requirements, such as specifying whether to automatically start the precheck. For more information, see <a href="https://help.aliyun.com/document_detail/176470.html">MigrationReserved parameter description</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;srcHostPorts&quot;:&quot;&quot;,&quot;whitelist.dms.online.ddl.enable&quot;:false,&quot;filterDDL&quot;:false,&quot;sqlparser.dms.original.ddl&quot;:true,&quot;srcOracleType&quot;:&quot;sid&quot;,&quot;maxRetryTime&quot;:43200,&quot;destSSL&quot;:&quot;0&quot;,&quot;destOracleType&quot;:&quot;sid&quot;,&quot;srcSSL&quot;:&quot;0&quot;,&quot;dbListCaseChangeMode&quot;:&quot;default&quot;,&quot;SourceEngineVersion&quot;:&quot;8.0.18&quot;,&quot;srcNetType&quot;:&quot;VPC&quot;,&quot;destNetType&quot;:&quot;VPC&quot;,&quot;srcVpcNetMappingInst&quot;:&quot;172.16.1**.<strong>:10803&quot;,&quot;destVpcNetMappingInst&quot;:&quot;172.16.1</strong>.**:11077&quot;,&quot;useJobTask&quot;:&quot;1&quot;}</p>
         */
        @NameInMap("Reserved")
        public String reserved;

        /**
         * <p>The name of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>default resource group</p>
         */
        @NameInMap("ResourceGroupDisplayName")
        public String resourceGroupDisplayName;

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmzawhxxc****</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The retry state of DTS due to a task exception.</p>
         */
        @NameInMap("RetryState")
        public DescribeDtsJobsResponseBodyEtlDemoListRetryState retryState;

        /**
         * <p>The execution details of the reverse synchronization task.</p>
         * <blockquote>
         * <p>This parameter collection is returned only when the task is a data synchronization task and the topology type is two-way.</p>
         * </blockquote>
         */
        @NameInMap("ReverseJob")
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob reverseJob;

        /**
         * <p>The connection information of the source instance.</p>
         */
        @NameInMap("SourceEndpoint")
        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint sourceEndpoint;

        /**
         * <p>The DTS instance status. Valid values:</p>
         * <p>Data migration task statuses:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Prechecking</strong>: Prechecking.</li>
         * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
         * <li><strong>NotConfigured</strong>: Not configured.</li>
         * <li><strong>Migrating</strong>: Migrating.</li>
         * <li><strong>Suspending</strong>: Pause in progress.</li>
         * <li><strong>MigrationFailed</strong>: Migration failed.</li>
         * <li><strong>Finished</strong>: Finished.</li>
         * <li><strong>Retrying</strong>: Retrying.</li>
         * <li><strong>Upgrade</strong>: Upgrading.</li>
         * <li><strong>Locked</strong>: Locked.</li>
         * <li><strong>Downgrade</strong>: Downgrading.</li>
         * </ul>
         * <p>Data synchronization task statuses:</p>
         * <ul>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Prechecking</strong>: Prechecking.</li>
         * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
         * <li><strong>NotConfigured</strong>: Not configured.</li>
         * <li><strong>Initializing</strong>: Initial synchronization in progress.</li>
         * <li><strong>InitializeFailed</strong>: Initial synchronization failed.</li>
         * <li><strong>Synchronizing</strong>: Synchronizing.</li>
         * <li><strong>Failed</strong>: Failed.</li>
         * <li><strong>Suspending</strong>: Pause in progress.</li>
         * <li><strong>Modifying</strong>: Modifying synchronization objects.</li>
         * <li><strong>ModifyFailed</strong>: Failed to modify synchronization objects.</li>
         * <li><strong>Finished</strong>: Finished.</li>
         * <li><strong>Retrying</strong>: Retrying.</li>
         * <li><strong>Upgrade</strong>: Upgrading.</li>
         * <li><strong>Locked</strong>: Locked.</li>
         * <li><strong>Downgrade</strong>: Downgrading.</li>
         * </ul>
         * <p>Change tracking task statuses:</p>
         * <ul>
         * <li><strong>NotConfigured</strong>: Not configured.</li>
         * <li><strong>NotStarted</strong>: Not started.</li>
         * <li><strong>Prechecking</strong>: Prechecking.</li>
         * <li><strong>PrecheckFailed</strong>: Precheck failed.</li>
         * <li><strong>PreCheckPass</strong>: Precheck passed.</li>
         * <li><strong>Starting</strong>: Starting.</li>
         * <li><strong>Normal</strong>: Normal.</li>
         * <li><strong>Retrying</strong>: Retrying.</li>
         * <li><strong>Abnormal</strong>: Abnormal.</li>
         * <li><strong>Upgrade</strong>: Upgrading.</li>
         * <li><strong>Locked</strong>: Locked.</li>
         * <li><strong>Downgrade</strong>: Downgrading.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Migrating</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The status of schema migration or initial schema synchronization for databases and tables.</p>
         */
        @NameInMap("StructureInitializationStatus")
        public DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus structureInitializationStatus;

        /**
         * <p>The list of tags.</p>
         */
        @NameInMap("TagList")
        public java.util.List<DescribeDtsJobsResponseBodyEtlDemoListTagList> tagList;

        public static DescribeDtsJobsResponseBodyEtlDemoList build(java.util.Map<String, ?> map) throws Exception {
            DescribeDtsJobsResponseBodyEtlDemoList self = new DescribeDtsJobsResponseBodyEtlDemoList();
            return TeaModel.build(map, self);
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setAppName(String appName) {
            this.appName = appName;
            return this;
        }
        public String getAppName() {
            return this.appName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setBeginTimestamp(String beginTimestamp) {
            this.beginTimestamp = beginTimestamp;
            return this;
        }
        public String getBeginTimestamp() {
            return this.beginTimestamp;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setCheckpoint(String checkpoint) {
            this.checkpoint = checkpoint;
            return this;
        }
        public String getCheckpoint() {
            return this.checkpoint;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setConsumptionCheckpoint(String consumptionCheckpoint) {
            this.consumptionCheckpoint = consumptionCheckpoint;
            return this;
        }
        public String getConsumptionCheckpoint() {
            return this.consumptionCheckpoint;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setConsumptionClient(String consumptionClient) {
            this.consumptionClient = consumptionClient;
            return this;
        }
        public String getConsumptionClient() {
            return this.consumptionClient;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDataEtlStatus(DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus dataEtlStatus) {
            this.dataEtlStatus = dataEtlStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListDataEtlStatus getDataEtlStatus() {
            return this.dataEtlStatus;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDataInitializationStatus(DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus dataInitializationStatus) {
            this.dataInitializationStatus = dataInitializationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListDataInitializationStatus getDataInitializationStatus() {
            return this.dataInitializationStatus;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDataSynchronizationStatus(DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus dataSynchronizationStatus) {
            this.dataSynchronizationStatus = dataSynchronizationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListDataSynchronizationStatus getDataSynchronizationStatus() {
            return this.dataSynchronizationStatus;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDbObject(String dbObject) {
            this.dbObject = dbObject;
            return this;
        }
        public String getDbObject() {
            return this.dbObject;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDelay(Long delay) {
            this.delay = delay;
            return this;
        }
        public Long getDelay() {
            return this.delay;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDestinationEndpoint(DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint destinationEndpoint) {
            this.destinationEndpoint = destinationEndpoint;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListDestinationEndpoint getDestinationEndpoint() {
            return this.destinationEndpoint;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDtsInstanceID(String dtsInstanceID) {
            this.dtsInstanceID = dtsInstanceID;
            return this;
        }
        public String getDtsInstanceID() {
            return this.dtsInstanceID;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDtsJobClass(String dtsJobClass) {
            this.dtsJobClass = dtsJobClass;
            return this;
        }
        public String getDtsJobClass() {
            return this.dtsJobClass;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDtsJobDirection(String dtsJobDirection) {
            this.dtsJobDirection = dtsJobDirection;
            return this;
        }
        public String getDtsJobDirection() {
            return this.dtsJobDirection;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDtsJobId(String dtsJobId) {
            this.dtsJobId = dtsJobId;
            return this;
        }
        public String getDtsJobId() {
            return this.dtsJobId;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setDtsJobName(String dtsJobName) {
            this.dtsJobName = dtsJobName;
            return this;
        }
        public String getDtsJobName() {
            return this.dtsJobName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setEndTimestamp(String endTimestamp) {
            this.endTimestamp = endTimestamp;
            return this;
        }
        public String getEndTimestamp() {
            return this.endTimestamp;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setEtlSafeCheckpoint(String etlSafeCheckpoint) {
            this.etlSafeCheckpoint = etlSafeCheckpoint;
            return this;
        }
        public String getEtlSafeCheckpoint() {
            return this.etlSafeCheckpoint;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setJobType(String jobType) {
            this.jobType = jobType;
            return this;
        }
        public String getJobType() {
            return this.jobType;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setMigrationMode(DescribeDtsJobsResponseBodyEtlDemoListMigrationMode migrationMode) {
            this.migrationMode = migrationMode;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListMigrationMode getMigrationMode() {
            return this.migrationMode;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setOriginType(String originType) {
            this.originType = originType;
            return this;
        }
        public String getOriginType() {
            return this.originType;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setPayType(String payType) {
            this.payType = payType;
            return this;
        }
        public String getPayType() {
            return this.payType;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setPerformance(DescribeDtsJobsResponseBodyEtlDemoListPerformance performance) {
            this.performance = performance;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListPerformance getPerformance() {
            return this.performance;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setPrecheckStatus(DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus precheckStatus) {
            this.precheckStatus = precheckStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListPrecheckStatus getPrecheckStatus() {
            return this.precheckStatus;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setReserved(String reserved) {
            this.reserved = reserved;
            return this;
        }
        public String getReserved() {
            return this.reserved;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setResourceGroupDisplayName(String resourceGroupDisplayName) {
            this.resourceGroupDisplayName = resourceGroupDisplayName;
            return this;
        }
        public String getResourceGroupDisplayName() {
            return this.resourceGroupDisplayName;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setRetryState(DescribeDtsJobsResponseBodyEtlDemoListRetryState retryState) {
            this.retryState = retryState;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListRetryState getRetryState() {
            return this.retryState;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setReverseJob(DescribeDtsJobsResponseBodyEtlDemoListReverseJob reverseJob) {
            this.reverseJob = reverseJob;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListReverseJob getReverseJob() {
            return this.reverseJob;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setSourceEndpoint(DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint sourceEndpoint) {
            this.sourceEndpoint = sourceEndpoint;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListSourceEndpoint getSourceEndpoint() {
            return this.sourceEndpoint;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setStructureInitializationStatus(DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus structureInitializationStatus) {
            this.structureInitializationStatus = structureInitializationStatus;
            return this;
        }
        public DescribeDtsJobsResponseBodyEtlDemoListStructureInitializationStatus getStructureInitializationStatus() {
            return this.structureInitializationStatus;
        }

        public DescribeDtsJobsResponseBodyEtlDemoList setTagList(java.util.List<DescribeDtsJobsResponseBodyEtlDemoListTagList> tagList) {
            this.tagList = tagList;
            return this;
        }
        public java.util.List<DescribeDtsJobsResponseBodyEtlDemoListTagList> getTagList() {
            return this.tagList;
        }

    }

}
