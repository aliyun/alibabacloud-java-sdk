// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetDataStorageResponseBody extends TeaModel {
    /**
     * <p>The detailed content of the response.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;DataStorageRegionId&quot;:&quot;cn-shanghai&quot;,&quot;DataStorageTotalCapacity&quot;:1000,&quot;DataStorageUsedCapacity&quot;:41.2,&quot;LogProject&quot;:&quot;aliyun-cloudsiem-data-1234567890123456-cn-shanghai&quot;,&quot;SasLogStores&quot;:[{&quot;LogName&quot;:&quot;Client events&quot;,&quot;LogStoreName&quot;:&quot;aegis-log-client&quot;,&quot;LogDeliveryStatus&quot;:&quot;enable&quot;,&quot;LogStoreTtl&quot;:180,&quot;LogDeliveryUpdateTime&quot;:&quot;2026-10-19T14:00:00&quot;,&quot;LogDeliveryPermission&quot;:&quot;allow&quot;,&quot;LogDeliveryGroup&quot;:&quot;host&quot;,&quot;LogSearchConditions&quot;:&quot;[{&quot;<strong>topic</strong>&quot;:&quot;aegis-log-client&quot;}]&quot;,&quot;LogCode&quot;:&quot;aegis-log-client&quot;,&quot;LogStoreExisted&quot;:true,&quot;UsedCapacity&quot;:10.3}],&quot;NormalizationLogStores&quot;:[{&quot;LogStoreName&quot;:&quot;host-activity&quot;,&quot;LogStoreTtl&quot;:180,&quot;UsedCapacity&quot;:10.3}],&quot;UnusedLogStores&quot;:[{&quot;LogStoreName&quot;:&quot;cloud-siem&quot;,&quot;LogStoreTtl&quot;:180,&quot;UsedCapacity&quot;:10.3}],&quot;RecordLogStores&quot;:[{&quot;LogStoreName&quot;:&quot;alert-record&quot;,&quot;LogStoreTtl&quot;:180,&quot;UsedCapacity&quot;:10.3}],&quot;NormalizationLogViews&quot;:[{&quot;CategoryName&quot;:&quot;Endpoint security&quot;,&quot;ActivityName&quot;:&quot;Host activity&quot;,&quot;LogViewName&quot;:&quot;host_activity&quot;,&quot;LogStoreName&quot;:&quot;host-activity&quot;,&quot;DetectionRuleReferenceCount&quot;:1,&quot;DetectionRuleReferenceProductIds&quot;:[&quot;sas&quot;],&quot;LogSearchConditions&quot;:&quot;[{&quot;SCHEMA&quot;:&quot;host-activity&quot;}]&quot;,&quot;LogViewExisted&quot;:true}],&quot;ColdStorageUsedCapacity&quot;:0,&quot;DataStorageUsedCapacityDetail&quot;:&quot;{&quot;purchasedHotStorageCapacity&quot;:1000,&quot;usedHotStorageCapacity&quot;:41.2,&quot;usedColdStorageCapacity&quot;:0.0,&quot;usedHotStorageCapacityDetail&quot;:{&quot;cn-shanghai&quot;:41.2},&quot;usedColdStorageCapacityDetail&quot;:{&quot;cn-shanghai&quot;:0.0}}&quot;,&quot;DataStorageRegionPermission&quot;:&quot;allow&quot;,&quot;LogServiceDisabled&quot;:false,&quot;LogProjectStateChangeAllowed&quot;:true,&quot;LogProjectState&quot;:&quot;ACTIVE&quot;,&quot;DeliverySettings&quot;:{&quot;PrerequisiteEnabled&quot;:true,&quot;CanConfigure&quot;:true,&quot;Enabled&quot;:true,&quot;Initialized&quot;:true,&quot;DaAccountId&quot;:&quot;1234567890123456&quot;,&quot;TargetProject&quot;:&quot;aliyun-cloudsiem-data-1234567890123456-cn-shanghai&quot;,&quot;TargetRegion&quot;:&quot;cn-shanghai&quot;,&quot;ConfigurationVersion&quot;:1,&quot;Accounts&quot;:[{&quot;AccountId&quot;:&quot;1234567890123456&quot;,&quot;AccountName&quot;:&quot;1234567890123456&quot;,&quot;DaAccount&quot;:true,&quot;Authorized&quot;:true}],&quot;Types&quot;:[{&quot;LogCode&quot;:&quot;aegis-log-client&quot;,&quot;SelectedAccountIds&quot;:[&quot;1234567890123456&quot;],&quot;AutoIncludeNewAccounts&quot;:true,&quot;Executions&quot;:[]}]}}</p>
     */
    @NameInMap("Data")
    public GetDataStorageResponseBodyData data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>81FB0DEA-52C1-55A0-8631-8E1B9A9D****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetDataStorageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDataStorageResponseBody self = new GetDataStorageResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDataStorageResponseBody setData(GetDataStorageResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetDataStorageResponseBodyData getData() {
        return this.data;
    }

    public GetDataStorageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetDataStorageResponseBodyDataDeliverySettingsAccounts extends TeaModel {
        /**
         * <p>The Alibaba Cloud account ID of the account.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("AccountId")
        public String accountId;

        /**
         * <p>The name of the account.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("AccountName")
        public String accountName;

        /**
         * <p>Indicates whether the account is authorized.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Authorized")
        public Boolean authorized;

        /**
         * <p>Indicates whether the account is a management account.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("DaAccount")
        public Boolean daAccount;

        public static GetDataStorageResponseBodyDataDeliverySettingsAccounts build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyDataDeliverySettingsAccounts self = new GetDataStorageResponseBodyDataDeliverySettingsAccounts();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyDataDeliverySettingsAccounts setAccountId(String accountId) {
            this.accountId = accountId;
            return this;
        }
        public String getAccountId() {
            return this.accountId;
        }

        public GetDataStorageResponseBodyDataDeliverySettingsAccounts setAccountName(String accountName) {
            this.accountName = accountName;
            return this;
        }
        public String getAccountName() {
            return this.accountName;
        }

        public GetDataStorageResponseBodyDataDeliverySettingsAccounts setAuthorized(Boolean authorized) {
            this.authorized = authorized;
            return this;
        }
        public Boolean getAuthorized() {
            return this.authorized;
        }

        public GetDataStorageResponseBodyDataDeliverySettingsAccounts setDaAccount(Boolean daAccount) {
            this.daAccount = daAccount;
            return this;
        }
        public Boolean getDaAccount() {
            return this.daAccount;
        }

    }

    public static class GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions extends TeaModel {
        /**
         * <p>The Alibaba Cloud account ID of the source account.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123457</p>
         */
        @NameInMap("AccountId")
        public String accountId;

        /**
         * <p>A reserved field. The cause of historical delivery failures is not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The last successfully saved log delivery status of the source account. RUNNING indicates that the delivery is running, and STOPPED indicates that the delivery is stopped. This status does not represent the real-time arrival of current logs.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The update time of the last successfully saved delivery status for the source account. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1792399200000</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        public static GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions self = new GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions setAccountId(String accountId) {
            this.accountId = accountId;
            return this;
        }
        public String getAccountId() {
            return this.accountId;
        }

        public GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

    }

    public static class GetDataStorageResponseBodyDataDeliverySettingsTypes extends TeaModel {
        /**
         * <p>Specifies whether to automatically include newly managed accounts in the delivery scope for this log type.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("AutoIncludeNewAccounts")
        public Boolean autoIncludeNewAccounts;

        /**
         * <p>The list of delivery statuses returned by source account for this log type.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("Executions")
        public java.util.List<GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions> executions;

        /**
         * <p>The code of the Security Center native log type.</p>
         * 
         * <strong>example:</strong>
         * <p>aegis-log-client</p>
         */
        @NameInMap("LogCode")
        public String logCode;

        /**
         * <p>The list of account IDs selected for delivery of this log type.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;1234567890123456&quot;]</p>
         */
        @NameInMap("SelectedAccountIds")
        public java.util.List<String> selectedAccountIds;

        public static GetDataStorageResponseBodyDataDeliverySettingsTypes build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyDataDeliverySettingsTypes self = new GetDataStorageResponseBodyDataDeliverySettingsTypes();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyDataDeliverySettingsTypes setAutoIncludeNewAccounts(Boolean autoIncludeNewAccounts) {
            this.autoIncludeNewAccounts = autoIncludeNewAccounts;
            return this;
        }
        public Boolean getAutoIncludeNewAccounts() {
            return this.autoIncludeNewAccounts;
        }

        public GetDataStorageResponseBodyDataDeliverySettingsTypes setExecutions(java.util.List<GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions> executions) {
            this.executions = executions;
            return this;
        }
        public java.util.List<GetDataStorageResponseBodyDataDeliverySettingsTypesExecutions> getExecutions() {
            return this.executions;
        }

        public GetDataStorageResponseBodyDataDeliverySettingsTypes setLogCode(String logCode) {
            this.logCode = logCode;
            return this;
        }
        public String getLogCode() {
            return this.logCode;
        }

        public GetDataStorageResponseBodyDataDeliverySettingsTypes setSelectedAccountIds(java.util.List<String> selectedAccountIds) {
            this.selectedAccountIds = selectedAccountIds;
            return this;
        }
        public java.util.List<String> getSelectedAccountIds() {
            return this.selectedAccountIds;
        }

    }

    public static class GetDataStorageResponseBodyDataDeliverySettings extends TeaModel {
        /**
         * <p>The list of accounts available for multi-account log delivery.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;AccountId&quot;:&quot;1234567890123456&quot;,&quot;AccountName&quot;:&quot;1234567890123456&quot;,&quot;DaAccount&quot;:true,&quot;Authorized&quot;:true}]</p>
         */
        @NameInMap("Accounts")
        public java.util.List<GetDataStorageResponseBodyDataDeliverySettingsAccounts> accounts;

        /**
         * <p>Indicates whether the current account can configure multi-account log delivery.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("CanConfigure")
        public Boolean canConfigure;

        /**
         * <p>The configuration version of the multi-account delivery settings.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ConfigurationVersion")
        public Long configurationVersion;

        /**
         * <p>The Alibaba Cloud account ID of the management account.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("DaAccountId")
        public String daAccountId;

        /**
         * <p>Indicates whether the master switch for multi-account log delivery is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>Indicates whether the multi-account log delivery settings are initialized.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Initialized")
        public Boolean initialized;

        /**
         * <p>Indicates whether the prerequisite for account management required for multi-account delivery is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PrerequisiteEnabled")
        public Boolean prerequisiteEnabled;

        /**
         * <p>The target Simple Log Service project for multi-account log delivery.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun-cloudsiem-data-1234567890123456-cn-shanghai</p>
         */
        @NameInMap("TargetProject")
        public String targetProject;

        /**
         * <p>The target region ID for multi-account log delivery.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("TargetRegion")
        public String targetRegion;

        /**
         * <p>The list of delivery scopes and delivery statuses configured by log type.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;LogCode&quot;:&quot;aegis-log-client&quot;,&quot;SelectedAccountIds&quot;:[&quot;1234567890123456&quot;],&quot;AutoIncludeNewAccounts&quot;:true,&quot;Executions&quot;:[]}]</p>
         */
        @NameInMap("Types")
        public java.util.List<GetDataStorageResponseBodyDataDeliverySettingsTypes> types;

        /**
         * <p>The reason why multi-account log delivery cannot be configured.</p>
         * 
         * <strong>example:</strong>
         * <p>DA_UNAUTHORIZED</p>
         */
        @NameInMap("UnavailableReason")
        public String unavailableReason;

        public static GetDataStorageResponseBodyDataDeliverySettings build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyDataDeliverySettings self = new GetDataStorageResponseBodyDataDeliverySettings();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyDataDeliverySettings setAccounts(java.util.List<GetDataStorageResponseBodyDataDeliverySettingsAccounts> accounts) {
            this.accounts = accounts;
            return this;
        }
        public java.util.List<GetDataStorageResponseBodyDataDeliverySettingsAccounts> getAccounts() {
            return this.accounts;
        }

        public GetDataStorageResponseBodyDataDeliverySettings setCanConfigure(Boolean canConfigure) {
            this.canConfigure = canConfigure;
            return this;
        }
        public Boolean getCanConfigure() {
            return this.canConfigure;
        }

        public GetDataStorageResponseBodyDataDeliverySettings setConfigurationVersion(Long configurationVersion) {
            this.configurationVersion = configurationVersion;
            return this;
        }
        public Long getConfigurationVersion() {
            return this.configurationVersion;
        }

        public GetDataStorageResponseBodyDataDeliverySettings setDaAccountId(String daAccountId) {
            this.daAccountId = daAccountId;
            return this;
        }
        public String getDaAccountId() {
            return this.daAccountId;
        }

        public GetDataStorageResponseBodyDataDeliverySettings setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetDataStorageResponseBodyDataDeliverySettings setInitialized(Boolean initialized) {
            this.initialized = initialized;
            return this;
        }
        public Boolean getInitialized() {
            return this.initialized;
        }

        public GetDataStorageResponseBodyDataDeliverySettings setPrerequisiteEnabled(Boolean prerequisiteEnabled) {
            this.prerequisiteEnabled = prerequisiteEnabled;
            return this;
        }
        public Boolean getPrerequisiteEnabled() {
            return this.prerequisiteEnabled;
        }

        public GetDataStorageResponseBodyDataDeliverySettings setTargetProject(String targetProject) {
            this.targetProject = targetProject;
            return this;
        }
        public String getTargetProject() {
            return this.targetProject;
        }

        public GetDataStorageResponseBodyDataDeliverySettings setTargetRegion(String targetRegion) {
            this.targetRegion = targetRegion;
            return this;
        }
        public String getTargetRegion() {
            return this.targetRegion;
        }

        public GetDataStorageResponseBodyDataDeliverySettings setTypes(java.util.List<GetDataStorageResponseBodyDataDeliverySettingsTypes> types) {
            this.types = types;
            return this;
        }
        public java.util.List<GetDataStorageResponseBodyDataDeliverySettingsTypes> getTypes() {
            return this.types;
        }

        public GetDataStorageResponseBodyDataDeliverySettings setUnavailableReason(String unavailableReason) {
            this.unavailableReason = unavailableReason;
            return this;
        }
        public String getUnavailableReason() {
            return this.unavailableReason;
        }

    }

    public static class GetDataStorageResponseBodyDataNormalizationLogStores extends TeaModel {
        /**
         * <p>The status of the automatic index discovery switch for the Logstore. This parameter is queried only when the WithAutoKeyDetect request parameter is set to true. If the value cannot be read, null is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("AutoKeyDetect")
        public Boolean autoKeyDetect;

        /**
         * <p>Indicates whether the normalized Logstore exists.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogStoreExisted")
        public Boolean logStoreExisted;

        /**
         * <p>The name of the Logstore that stores normalized data.</p>
         * 
         * <strong>example:</strong>
         * <p>vulnerability-activity</p>
         */
        @NameInMap("LogStoreName")
        public String logStoreName;

        /**
         * <p>The storage duration of normalized data.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        @NameInMap("LogStoreTtl")
        public Integer logStoreTtl;

        /**
         * <p>The used capacity of hot storage.</p>
         * 
         * <strong>example:</strong>
         * <p>10.333</p>
         */
        @NameInMap("UsedCapacity")
        public Double usedCapacity;

        public static GetDataStorageResponseBodyDataNormalizationLogStores build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyDataNormalizationLogStores self = new GetDataStorageResponseBodyDataNormalizationLogStores();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyDataNormalizationLogStores setAutoKeyDetect(Boolean autoKeyDetect) {
            this.autoKeyDetect = autoKeyDetect;
            return this;
        }
        public Boolean getAutoKeyDetect() {
            return this.autoKeyDetect;
        }

        public GetDataStorageResponseBodyDataNormalizationLogStores setLogStoreExisted(Boolean logStoreExisted) {
            this.logStoreExisted = logStoreExisted;
            return this;
        }
        public Boolean getLogStoreExisted() {
            return this.logStoreExisted;
        }

        public GetDataStorageResponseBodyDataNormalizationLogStores setLogStoreName(String logStoreName) {
            this.logStoreName = logStoreName;
            return this;
        }
        public String getLogStoreName() {
            return this.logStoreName;
        }

        public GetDataStorageResponseBodyDataNormalizationLogStores setLogStoreTtl(Integer logStoreTtl) {
            this.logStoreTtl = logStoreTtl;
            return this;
        }
        public Integer getLogStoreTtl() {
            return this.logStoreTtl;
        }

        public GetDataStorageResponseBodyDataNormalizationLogStores setUsedCapacity(Double usedCapacity) {
            this.usedCapacity = usedCapacity;
            return this;
        }
        public Double getUsedCapacity() {
            return this.usedCapacity;
        }

    }

    public static class GetDataStorageResponseBodyDataNormalizationLogViews extends TeaModel {
        /**
         * <p>The log type of the normalized log.</p>
         * 
         * <strong>example:</strong>
         * <p>API security risk log</p>
         */
        @NameInMap("ActivityName")
        public String activityName;

        /**
         * <p>The category of the normalized log.</p>
         * 
         * <strong>example:</strong>
         * <p>Security Category</p>
         */
        @NameInMap("CategoryName")
        public String categoryName;

        /**
         * <p>The number of times the normalized dataset is referenced in the Threat Analysis integration center.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("DetectionRuleReferenceCount")
        public Integer detectionRuleReferenceCount;

        /**
         * <p>The list of products that reference the normalized dataset in the Threat Analysis integration center.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sas&quot;]</p>
         */
        @NameInMap("DetectionRuleReferenceProductIds")
        public java.util.List<String> detectionRuleReferenceProductIds;

        /**
         * <p>The query statement for querying log types in the normalized dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;SCHEMA&quot;:&quot;AZURE_ACTIVE_DIRECTORY_AUDIT_ACTIVITY&quot;}]</p>
         */
        @NameInMap("LogSearchConditions")
        public String logSearchConditions;

        /**
         * <p>The Logstore in Threat Analysis that stores normalized logs.</p>
         * 
         * <strong>example:</strong>
         * <p>risk-activity</p>
         */
        @NameInMap("LogStoreName")
        public String logStoreName;

        /**
         * <p>Indicates whether the normalized dataset exists. Valid values:</p>
         * <ul>
         * <li>true: The dataset exists.</li>
         * <li>false: The dataset does not exist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogViewExisted")
        public Boolean logViewExisted;

        /**
         * <p>The name of the normalized dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>risk_activity</p>
         */
        @NameInMap("LogViewName")
        public String logViewName;

        public static GetDataStorageResponseBodyDataNormalizationLogViews build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyDataNormalizationLogViews self = new GetDataStorageResponseBodyDataNormalizationLogViews();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyDataNormalizationLogViews setActivityName(String activityName) {
            this.activityName = activityName;
            return this;
        }
        public String getActivityName() {
            return this.activityName;
        }

        public GetDataStorageResponseBodyDataNormalizationLogViews setCategoryName(String categoryName) {
            this.categoryName = categoryName;
            return this;
        }
        public String getCategoryName() {
            return this.categoryName;
        }

        public GetDataStorageResponseBodyDataNormalizationLogViews setDetectionRuleReferenceCount(Integer detectionRuleReferenceCount) {
            this.detectionRuleReferenceCount = detectionRuleReferenceCount;
            return this;
        }
        public Integer getDetectionRuleReferenceCount() {
            return this.detectionRuleReferenceCount;
        }

        public GetDataStorageResponseBodyDataNormalizationLogViews setDetectionRuleReferenceProductIds(java.util.List<String> detectionRuleReferenceProductIds) {
            this.detectionRuleReferenceProductIds = detectionRuleReferenceProductIds;
            return this;
        }
        public java.util.List<String> getDetectionRuleReferenceProductIds() {
            return this.detectionRuleReferenceProductIds;
        }

        public GetDataStorageResponseBodyDataNormalizationLogViews setLogSearchConditions(String logSearchConditions) {
            this.logSearchConditions = logSearchConditions;
            return this;
        }
        public String getLogSearchConditions() {
            return this.logSearchConditions;
        }

        public GetDataStorageResponseBodyDataNormalizationLogViews setLogStoreName(String logStoreName) {
            this.logStoreName = logStoreName;
            return this;
        }
        public String getLogStoreName() {
            return this.logStoreName;
        }

        public GetDataStorageResponseBodyDataNormalizationLogViews setLogViewExisted(Boolean logViewExisted) {
            this.logViewExisted = logViewExisted;
            return this;
        }
        public Boolean getLogViewExisted() {
            return this.logViewExisted;
        }

        public GetDataStorageResponseBodyDataNormalizationLogViews setLogViewName(String logViewName) {
            this.logViewName = logViewName;
            return this;
        }
        public String getLogViewName() {
            return this.logViewName;
        }

    }

    public static class GetDataStorageResponseBodyDataRecordLogStores extends TeaModel {
        /**
         * <p>The name of the Logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>alert-record</p>
         */
        @NameInMap("LogStoreName")
        public String logStoreName;

        /**
         * <p>The TTL of the Logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("LogStoreTtl")
        public Integer logStoreTtl;

        /**
         * <p>The used capacity of the Logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>11.111</p>
         */
        @NameInMap("UsedCapacity")
        public Double usedCapacity;

        public static GetDataStorageResponseBodyDataRecordLogStores build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyDataRecordLogStores self = new GetDataStorageResponseBodyDataRecordLogStores();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyDataRecordLogStores setLogStoreName(String logStoreName) {
            this.logStoreName = logStoreName;
            return this;
        }
        public String getLogStoreName() {
            return this.logStoreName;
        }

        public GetDataStorageResponseBodyDataRecordLogStores setLogStoreTtl(Integer logStoreTtl) {
            this.logStoreTtl = logStoreTtl;
            return this;
        }
        public Integer getLogStoreTtl() {
            return this.logStoreTtl;
        }

        public GetDataStorageResponseBodyDataRecordLogStores setUsedCapacity(Double usedCapacity) {
            this.usedCapacity = usedCapacity;
            return this;
        }
        public Double getUsedCapacity() {
            return this.usedCapacity;
        }

    }

    public static class GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries extends TeaModel {
        /**
         * <p>The UID of the log source account.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("AccountId")
        public Long accountId;

        /**
         * <p>The name of the member accounts.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("AccountName")
        public String accountName;

        /**
         * <p>Indicates whether the account is a delegated administrator (DA) or the primary account.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsDaAccount")
        public Boolean isDaAccount;

        /**
         * <p>The status of the delivery switch: enable or disable.</p>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        @NameInMap("LogDeliveryStatus")
        public String logDeliveryStatus;

        /**
         * <p>The time when the account delivery status was last updated. The time is in ISO 8601 format. For example, the Z in 2026-10-19T14:00:00Z indicates UTC.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-19T14:00:00Z</p>
         */
        @NameInMap("LogDeliveryUpdateTime")
        public String logDeliveryUpdateTime;

        public static GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries self = new GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries setAccountId(Long accountId) {
            this.accountId = accountId;
            return this;
        }
        public Long getAccountId() {
            return this.accountId;
        }

        public GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries setAccountName(String accountName) {
            this.accountName = accountName;
            return this;
        }
        public String getAccountName() {
            return this.accountName;
        }

        public GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries setIsDaAccount(Boolean isDaAccount) {
            this.isDaAccount = isDaAccount;
            return this;
        }
        public Boolean getIsDaAccount() {
            return this.isDaAccount;
        }

        public GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries setLogDeliveryStatus(String logDeliveryStatus) {
            this.logDeliveryStatus = logDeliveryStatus;
            return this;
        }
        public String getLogDeliveryStatus() {
            return this.logDeliveryStatus;
        }

        public GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries setLogDeliveryUpdateTime(String logDeliveryUpdateTime) {
            this.logDeliveryUpdateTime = logDeliveryUpdateTime;
            return this;
        }
        public String getLogDeliveryUpdateTime() {
            return this.logDeliveryUpdateTime;
        }

    }

    public static class GetDataStorageResponseBodyDataSasLogStores extends TeaModel {
        /**
         * <p>The details of multi-account Security Center log delivery.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;AccountId&quot;:1234567890123456,&quot;AccountName&quot;:&quot;1234567890123456&quot;,&quot;LogDeliveryStatus&quot;:&quot;enable&quot;,&quot;LogDeliveryUpdateTime&quot;:&quot;2026-10-19T14:00:00Z&quot;,&quot;IsDaAccount&quot;:true}]</p>
         */
        @NameInMap("AccountDeliveries")
        public java.util.List<GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries> accountDeliveries;

        /**
         * <p>The status of the automatic index discovery switch for the Logstore. This parameter is queried only when the WithAutoKeyDetect request parameter is set to true. If the value cannot be read, null is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("AutoKeyDetect")
        public Boolean autoKeyDetect;

        /**
         * <p>The log code.</p>
         * 
         * <strong>example:</strong>
         * <p>sas-net-block</p>
         */
        @NameInMap("LogCode")
        public String logCode;

        /**
         * <p>The group to which the log belongs. Valid values:</p>
         * <ul>
         * <li>host: Host logs.</li>
         * <li>security: Security logs.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>host</p>
         */
        @NameInMap("LogDeliveryGroup")
        public String logDeliveryGroup;

        /**
         * <p>Specifies whether you are allowed to operate the log delivery switch. Log delivery is unavailable if the service is not purchased. Valid values:</p>
         * <ul>
         * <li>allow: Allowed.</li>
         * <li>deny: Not allowed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>deny</p>
         */
        @NameInMap("LogDeliveryPermission")
        public String logDeliveryPermission;

        /**
         * <p>The log delivery status. Valid values:</p>
         * <ul>
         * <li>enable: Log delivery is enabled.</li>
         * <li>disable: Log delivery is disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        @NameInMap("LogDeliveryStatus")
        public String logDeliveryStatus;

        /**
         * <p>The time of the last log delivery operation. The format is YYYY-MM-DDTHH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-07-16T15:10:29</p>
         */
        @NameInMap("LogDeliveryUpdateTime")
        public String logDeliveryUpdateTime;

        /**
         * <p>The name of the log.</p>
         * 
         * <strong>example:</strong>
         * <p>Process Snapshot</p>
         */
        @NameInMap("LogName")
        public String logName;

        /**
         * <p>The default log query conditions. When multiple logs are stored in the same Logstore, you must use query conditions to perform a single log query.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;<strong>topic</strong>&quot;:&quot;sas-net-block&quot;}]</p>
         */
        @NameInMap("LogSearchConditions")
        public String logSearchConditions;

        /**
         * <p>Indicates whether the Logstore where the log is stored exists. Valid values:</p>
         * <ul>
         * <li>true: Exists.</li>
         * <li>false: Does not exist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogStoreExisted")
        public Boolean logStoreExisted;

        /**
         * <p>The name of the Logstore where the log is stored.</p>
         * 
         * <strong>example:</strong>
         * <p>sas-security-log</p>
         */
        @NameInMap("LogStoreName")
        public String logStoreName;

        /**
         * <p>The storage duration of the Logstore where the log is stored. The minimum storage duration is 30 days.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        @NameInMap("LogStoreTtl")
        public Integer logStoreTtl;

        /**
         * <p>The used capacity of hot storage.</p>
         * 
         * <strong>example:</strong>
         * <p>10.333</p>
         */
        @NameInMap("UsedCapacity")
        public Double usedCapacity;

        public static GetDataStorageResponseBodyDataSasLogStores build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyDataSasLogStores self = new GetDataStorageResponseBodyDataSasLogStores();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyDataSasLogStores setAccountDeliveries(java.util.List<GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries> accountDeliveries) {
            this.accountDeliveries = accountDeliveries;
            return this;
        }
        public java.util.List<GetDataStorageResponseBodyDataSasLogStoresAccountDeliveries> getAccountDeliveries() {
            return this.accountDeliveries;
        }

        public GetDataStorageResponseBodyDataSasLogStores setAutoKeyDetect(Boolean autoKeyDetect) {
            this.autoKeyDetect = autoKeyDetect;
            return this;
        }
        public Boolean getAutoKeyDetect() {
            return this.autoKeyDetect;
        }

        public GetDataStorageResponseBodyDataSasLogStores setLogCode(String logCode) {
            this.logCode = logCode;
            return this;
        }
        public String getLogCode() {
            return this.logCode;
        }

        public GetDataStorageResponseBodyDataSasLogStores setLogDeliveryGroup(String logDeliveryGroup) {
            this.logDeliveryGroup = logDeliveryGroup;
            return this;
        }
        public String getLogDeliveryGroup() {
            return this.logDeliveryGroup;
        }

        public GetDataStorageResponseBodyDataSasLogStores setLogDeliveryPermission(String logDeliveryPermission) {
            this.logDeliveryPermission = logDeliveryPermission;
            return this;
        }
        public String getLogDeliveryPermission() {
            return this.logDeliveryPermission;
        }

        public GetDataStorageResponseBodyDataSasLogStores setLogDeliveryStatus(String logDeliveryStatus) {
            this.logDeliveryStatus = logDeliveryStatus;
            return this;
        }
        public String getLogDeliveryStatus() {
            return this.logDeliveryStatus;
        }

        public GetDataStorageResponseBodyDataSasLogStores setLogDeliveryUpdateTime(String logDeliveryUpdateTime) {
            this.logDeliveryUpdateTime = logDeliveryUpdateTime;
            return this;
        }
        public String getLogDeliveryUpdateTime() {
            return this.logDeliveryUpdateTime;
        }

        public GetDataStorageResponseBodyDataSasLogStores setLogName(String logName) {
            this.logName = logName;
            return this;
        }
        public String getLogName() {
            return this.logName;
        }

        public GetDataStorageResponseBodyDataSasLogStores setLogSearchConditions(String logSearchConditions) {
            this.logSearchConditions = logSearchConditions;
            return this;
        }
        public String getLogSearchConditions() {
            return this.logSearchConditions;
        }

        public GetDataStorageResponseBodyDataSasLogStores setLogStoreExisted(Boolean logStoreExisted) {
            this.logStoreExisted = logStoreExisted;
            return this;
        }
        public Boolean getLogStoreExisted() {
            return this.logStoreExisted;
        }

        public GetDataStorageResponseBodyDataSasLogStores setLogStoreName(String logStoreName) {
            this.logStoreName = logStoreName;
            return this;
        }
        public String getLogStoreName() {
            return this.logStoreName;
        }

        public GetDataStorageResponseBodyDataSasLogStores setLogStoreTtl(Integer logStoreTtl) {
            this.logStoreTtl = logStoreTtl;
            return this;
        }
        public Integer getLogStoreTtl() {
            return this.logStoreTtl;
        }

        public GetDataStorageResponseBodyDataSasLogStores setUsedCapacity(Double usedCapacity) {
            this.usedCapacity = usedCapacity;
            return this;
        }
        public Double getUsedCapacity() {
            return this.usedCapacity;
        }

    }

    public static class GetDataStorageResponseBodyDataUnusedLogStores extends TeaModel {
        /**
         * <p>The name of the Logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud-siem</p>
         */
        @NameInMap("LogStoreName")
        public String logStoreName;

        /**
         * <p>The data retention period.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        @NameInMap("LogStoreTtl")
        public Integer logStoreTtl;

        /**
         * <p>The used capacity of hot storage.</p>
         * 
         * <strong>example:</strong>
         * <p>10.333</p>
         */
        @NameInMap("UsedCapacity")
        public Double usedCapacity;

        public static GetDataStorageResponseBodyDataUnusedLogStores build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyDataUnusedLogStores self = new GetDataStorageResponseBodyDataUnusedLogStores();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyDataUnusedLogStores setLogStoreName(String logStoreName) {
            this.logStoreName = logStoreName;
            return this;
        }
        public String getLogStoreName() {
            return this.logStoreName;
        }

        public GetDataStorageResponseBodyDataUnusedLogStores setLogStoreTtl(Integer logStoreTtl) {
            this.logStoreTtl = logStoreTtl;
            return this;
        }
        public Integer getLogStoreTtl() {
            return this.logStoreTtl;
        }

        public GetDataStorageResponseBodyDataUnusedLogStores setUsedCapacity(Double usedCapacity) {
            this.usedCapacity = usedCapacity;
            return this;
        }
        public Double getUsedCapacity() {
            return this.usedCapacity;
        }

    }

    public static class GetDataStorageResponseBodyData extends TeaModel {
        /**
         * <p>The amount of cold storage used for user logs.</p>
         * 
         * <strong>example:</strong>
         * <p>100.0</p>
         */
        @NameInMap("ColdStorageUsedCapacity")
        public Double coldStorageUsedCapacity;

        /**
         * <p>The storage region of user-side logs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("DataStorageRegionId")
        public String dataStorageRegionId;

        /**
         * <p>Specifies whether the storage region can be modified. By default, the region cannot be modified. Contact the product manager to reset the region. The region can be reset only once. Valid values:</p>
         * <ul>
         * <li>allow: The region can be modified.</li>
         * <li>deny: The region cannot be modified.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>deny</p>
         */
        @NameInMap("DataStorageRegionPermission")
        public String dataStorageRegionPermission;

        /**
         * <p>The purchased storage capacity in subscription scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("DataStorageTotalCapacity")
        public Long dataStorageTotalCapacity;

        /**
         * <p>The storage capacity used in user log management.</p>
         * 
         * <strong>example:</strong>
         * <p>100.0</p>
         */
        @NameInMap("DataStorageUsedCapacity")
        public Double dataStorageUsedCapacity;

        /**
         * <p>The details of storage used by the log management user.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;purchasedHotStorageCapacity&quot;:1000,&quot;usedHotStorageCapacity&quot;:4.2,&quot;usedHotStorageCapacityDetail&quot;:{&quot;ap-southeast-1&quot;:4.2,&quot;cn-shenzhen&quot;:0.0,&quot;cn-shanghai&quot;:0.0}}</p>
         */
        @NameInMap("DataStorageUsedCapacityDetail")
        public String dataStorageUsedCapacityDetail;

        /**
         * <p>The multi-account delivery settings for Security Center native logs and the delivery status of each source account.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;PrerequisiteEnabled&quot;:true,&quot;CanConfigure&quot;:true,&quot;Enabled&quot;:true,&quot;Initialized&quot;:true,&quot;DaAccountId&quot;:&quot;1234567890123456&quot;,&quot;TargetProject&quot;:&quot;aliyun-cloudsiem-data-1234567890123456-cn-shanghai&quot;,&quot;TargetRegion&quot;:&quot;cn-shanghai&quot;,&quot;ConfigurationVersion&quot;:1,&quot;Accounts&quot;:[{&quot;AccountId&quot;:&quot;1234567890123456&quot;,&quot;AccountName&quot;:&quot;1234567890123456&quot;,&quot;DaAccount&quot;:true,&quot;Authorized&quot;:true}],&quot;Types&quot;:[{&quot;LogCode&quot;:&quot;aegis-log-client&quot;,&quot;SelectedAccountIds&quot;:[&quot;1234567890123456&quot;],&quot;AutoIncludeNewAccounts&quot;:true,&quot;Executions&quot;:[]}]}</p>
         */
        @NameInMap("DeliverySettings")
        public GetDataStorageResponseBodyDataDeliverySettings deliverySettings;

        /**
         * <p>The reason why the multi-account delivery settings failed to be read.</p>
         * 
         * <strong>example:</strong>
         * <p>DELIVERY_SETTINGS_UNAVAILABLE</p>
         */
        @NameInMap("DeliverySettingsError")
        public String deliverySettingsError;

        /**
         * <p>The name of the Simple Log Service project that stores user logs.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun-cloudsiem-data-171835723111****-cn-shanghai</p>
         */
        @NameInMap("LogProject")
        public String logProject;

        /**
         * <p>The status of the log project.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("LogProjectState")
        public String logProjectState;

        /**
         * <p>Specifies whether the log project status can be changed.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("LogProjectStateChangeAllowed")
        public Boolean logProjectStateChangeAllowed;

        /**
         * <p>Indicates whether Simple Log Service is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("LogServiceDisabled")
        public Boolean logServiceDisabled;

        /**
         * <p>The Logstore details of normalized data.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;LogStoreName&quot;:&quot;host-activity&quot;,&quot;LogStoreTtl&quot;:180,&quot;UsedCapacity&quot;:10.3}]</p>
         */
        @NameInMap("NormalizationLogStores")
        public java.util.List<GetDataStorageResponseBodyDataNormalizationLogStores> normalizationLogStores;

        /**
         * <p>The details of normalized datasets.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;CategoryName&quot;:&quot;Endpoint security&quot;,&quot;ActivityName&quot;:&quot;Host activity&quot;,&quot;LogViewName&quot;:&quot;host_activity&quot;,&quot;LogStoreName&quot;:&quot;host-activity&quot;,&quot;DetectionRuleReferenceCount&quot;:1,&quot;DetectionRuleReferenceProductIds&quot;:[&quot;sas&quot;],&quot;LogSearchConditions&quot;:&quot;[{&quot;SCHEMA&quot;:&quot;host-activity&quot;}]&quot;,&quot;LogViewExisted&quot;:true}]</p>
         */
        @NameInMap("NormalizationLogViews")
        public java.util.List<GetDataStorageResponseBodyDataNormalizationLogViews> normalizationLogViews;

        /**
         * <p>The list of record Logstores.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;LogStoreName&quot;:&quot;alert-record&quot;,&quot;LogStoreTtl&quot;:180,&quot;UsedCapacity&quot;:10.3}]</p>
         */
        @NameInMap("RecordLogStores")
        public java.util.List<GetDataStorageResponseBodyDataRecordLogStores> recordLogStores;

        /**
         * <p>The storage details of raw logs from Security Center.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;LogName&quot;:&quot;Client events&quot;,&quot;LogStoreName&quot;:&quot;aegis-log-client&quot;,&quot;LogDeliveryStatus&quot;:&quot;enable&quot;,&quot;LogStoreTtl&quot;:180,&quot;LogDeliveryUpdateTime&quot;:&quot;2026-10-19T14:00:00&quot;,&quot;LogDeliveryPermission&quot;:&quot;allow&quot;,&quot;LogDeliveryGroup&quot;:&quot;host&quot;,&quot;LogSearchConditions&quot;:&quot;[{&quot;<strong>topic</strong>&quot;:&quot;aegis-log-client&quot;}]&quot;,&quot;LogCode&quot;:&quot;aegis-log-client&quot;,&quot;LogStoreExisted&quot;:true,&quot;UsedCapacity&quot;:10.3}]</p>
         */
        @NameInMap("SasLogStores")
        public java.util.List<GetDataStorageResponseBodyDataSasLogStores> sasLogStores;

        /**
         * <p>The list of legacy SIEM V1 Logstores.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;LogStoreName&quot;:&quot;cloud-siem&quot;,&quot;LogStoreTtl&quot;:180,&quot;UsedCapacity&quot;:10.3}]</p>
         */
        @NameInMap("UnusedLogStores")
        public java.util.List<GetDataStorageResponseBodyDataUnusedLogStores> unusedLogStores;

        public static GetDataStorageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetDataStorageResponseBodyData self = new GetDataStorageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetDataStorageResponseBodyData setColdStorageUsedCapacity(Double coldStorageUsedCapacity) {
            this.coldStorageUsedCapacity = coldStorageUsedCapacity;
            return this;
        }
        public Double getColdStorageUsedCapacity() {
            return this.coldStorageUsedCapacity;
        }

        public GetDataStorageResponseBodyData setDataStorageRegionId(String dataStorageRegionId) {
            this.dataStorageRegionId = dataStorageRegionId;
            return this;
        }
        public String getDataStorageRegionId() {
            return this.dataStorageRegionId;
        }

        public GetDataStorageResponseBodyData setDataStorageRegionPermission(String dataStorageRegionPermission) {
            this.dataStorageRegionPermission = dataStorageRegionPermission;
            return this;
        }
        public String getDataStorageRegionPermission() {
            return this.dataStorageRegionPermission;
        }

        public GetDataStorageResponseBodyData setDataStorageTotalCapacity(Long dataStorageTotalCapacity) {
            this.dataStorageTotalCapacity = dataStorageTotalCapacity;
            return this;
        }
        public Long getDataStorageTotalCapacity() {
            return this.dataStorageTotalCapacity;
        }

        public GetDataStorageResponseBodyData setDataStorageUsedCapacity(Double dataStorageUsedCapacity) {
            this.dataStorageUsedCapacity = dataStorageUsedCapacity;
            return this;
        }
        public Double getDataStorageUsedCapacity() {
            return this.dataStorageUsedCapacity;
        }

        public GetDataStorageResponseBodyData setDataStorageUsedCapacityDetail(String dataStorageUsedCapacityDetail) {
            this.dataStorageUsedCapacityDetail = dataStorageUsedCapacityDetail;
            return this;
        }
        public String getDataStorageUsedCapacityDetail() {
            return this.dataStorageUsedCapacityDetail;
        }

        public GetDataStorageResponseBodyData setDeliverySettings(GetDataStorageResponseBodyDataDeliverySettings deliverySettings) {
            this.deliverySettings = deliverySettings;
            return this;
        }
        public GetDataStorageResponseBodyDataDeliverySettings getDeliverySettings() {
            return this.deliverySettings;
        }

        public GetDataStorageResponseBodyData setDeliverySettingsError(String deliverySettingsError) {
            this.deliverySettingsError = deliverySettingsError;
            return this;
        }
        public String getDeliverySettingsError() {
            return this.deliverySettingsError;
        }

        public GetDataStorageResponseBodyData setLogProject(String logProject) {
            this.logProject = logProject;
            return this;
        }
        public String getLogProject() {
            return this.logProject;
        }

        public GetDataStorageResponseBodyData setLogProjectState(String logProjectState) {
            this.logProjectState = logProjectState;
            return this;
        }
        public String getLogProjectState() {
            return this.logProjectState;
        }

        public GetDataStorageResponseBodyData setLogProjectStateChangeAllowed(Boolean logProjectStateChangeAllowed) {
            this.logProjectStateChangeAllowed = logProjectStateChangeAllowed;
            return this;
        }
        public Boolean getLogProjectStateChangeAllowed() {
            return this.logProjectStateChangeAllowed;
        }

        public GetDataStorageResponseBodyData setLogServiceDisabled(Boolean logServiceDisabled) {
            this.logServiceDisabled = logServiceDisabled;
            return this;
        }
        public Boolean getLogServiceDisabled() {
            return this.logServiceDisabled;
        }

        public GetDataStorageResponseBodyData setNormalizationLogStores(java.util.List<GetDataStorageResponseBodyDataNormalizationLogStores> normalizationLogStores) {
            this.normalizationLogStores = normalizationLogStores;
            return this;
        }
        public java.util.List<GetDataStorageResponseBodyDataNormalizationLogStores> getNormalizationLogStores() {
            return this.normalizationLogStores;
        }

        public GetDataStorageResponseBodyData setNormalizationLogViews(java.util.List<GetDataStorageResponseBodyDataNormalizationLogViews> normalizationLogViews) {
            this.normalizationLogViews = normalizationLogViews;
            return this;
        }
        public java.util.List<GetDataStorageResponseBodyDataNormalizationLogViews> getNormalizationLogViews() {
            return this.normalizationLogViews;
        }

        public GetDataStorageResponseBodyData setRecordLogStores(java.util.List<GetDataStorageResponseBodyDataRecordLogStores> recordLogStores) {
            this.recordLogStores = recordLogStores;
            return this;
        }
        public java.util.List<GetDataStorageResponseBodyDataRecordLogStores> getRecordLogStores() {
            return this.recordLogStores;
        }

        public GetDataStorageResponseBodyData setSasLogStores(java.util.List<GetDataStorageResponseBodyDataSasLogStores> sasLogStores) {
            this.sasLogStores = sasLogStores;
            return this;
        }
        public java.util.List<GetDataStorageResponseBodyDataSasLogStores> getSasLogStores() {
            return this.sasLogStores;
        }

        public GetDataStorageResponseBodyData setUnusedLogStores(java.util.List<GetDataStorageResponseBodyDataUnusedLogStores> unusedLogStores) {
            this.unusedLogStores = unusedLogStores;
            return this;
        }
        public java.util.List<GetDataStorageResponseBodyDataUnusedLogStores> getUnusedLogStores() {
            return this.unusedLogStores;
        }

    }

}
