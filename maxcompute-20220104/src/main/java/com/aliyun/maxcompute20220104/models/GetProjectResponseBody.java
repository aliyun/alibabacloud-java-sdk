// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetProjectResponseBody extends TeaModel {
    /**
     * <p>The response result.</p>
     */
    @NameInMap("data")
    public GetProjectResponseBodyData data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>OBJECT_NOT_EXIST</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>This object does not exist.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code.</p>
     * <ul>
     * <li>1xx: Informational response - the request was received and is being processed.</li>
     * <li>2xx: Success - the request action was successfully received, understood, and accepted by the server.</li>
     * <li>3xx: Redirection - the request was redirected, and further action is required to complete the request.</li>
     * <li>4xx: Client error - the request contains invalid parameters or bad syntax, or specific request conditions cannot be met.</li>
     * <li>5xx: Server error - the server failed to fulfill the request due to other reasons.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0b87b7b316643495896551555e855b</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetProjectResponseBody self = new GetProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetProjectResponseBody setData(GetProjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetProjectResponseBodyData getData() {
        return this.data;
    }

    public GetProjectResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetProjectResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetProjectResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetProjectResponseBodyDataIpWhiteList extends TeaModel {
        /**
         * <p>The IP address whitelist for the Internet and Alibaba Cloud service interconnection network.</p>
         * <blockquote>
         * <p>If you configure only the IP address whitelist for the Internet and Alibaba Cloud service interconnection network, access from the Internet and Alibaba Cloud service interconnection network is restricted by the configuration, and all access from VPCs is denied.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>10.88.111.3</p>
         */
        @NameInMap("ipList")
        public String ipList;

        /**
         * <p>The IP address whitelist for VPCs.</p>
         * <blockquote>
         * <p>If you configure only the IP address whitelist for VPCs, access from VPCs is restricted by the configuration, and all access from the Internet and Alibaba Cloud service interconnection network is denied.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>10.88.111.3</p>
         */
        @NameInMap("vpcIpList")
        public String vpcIpList;

        public static GetProjectResponseBodyDataIpWhiteList build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataIpWhiteList self = new GetProjectResponseBodyDataIpWhiteList();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataIpWhiteList setIpList(String ipList) {
            this.ipList = ipList;
            return this;
        }
        public String getIpList() {
            return this.ipList;
        }

        public GetProjectResponseBodyDataIpWhiteList setVpcIpList(String vpcIpList) {
            this.vpcIpList = vpcIpList;
            return this;
        }
        public String getVpcIpList() {
            return this.vpcIpList;
        }

    }

    public static class GetProjectResponseBodyDataPropertiesEncryption extends TeaModel {
        /**
         * <p>The data encryption algorithm. Valid algorithms supported by the key include AES256, AESCTR, and RC4.</p>
         * 
         * <strong>example:</strong>
         * <p>AES256</p>
         */
        @NameInMap("algorithm")
        public String algorithm;

        /**
         * <p>Specifies whether to enable data encryption for the project. For more information about data encryption, see 
         * &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/security-and-compliance/storage-encryption">Storage encryption</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/security-and-compliance/storage-encryption">Storage encryption</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        /**
         * <p>The type of key used for data encryption. Valid values include the default key (MaxCompute Default Key) and bring your own key (BYOK). The default key is a built-in key created within MaxCompute.</p>
         * 
         * <strong>example:</strong>
         * <p>dafault</p>
         */
        @NameInMap("key")
        public String key;

        public static GetProjectResponseBodyDataPropertiesEncryption build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataPropertiesEncryption self = new GetProjectResponseBodyDataPropertiesEncryption();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataPropertiesEncryption setAlgorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        public String getAlgorithm() {
            return this.algorithm;
        }

        public GetProjectResponseBodyDataPropertiesEncryption setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public GetProjectResponseBodyDataPropertiesEncryption setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

    }

    public static class GetProjectResponseBodyDataPropertiesExternalProjectProperties extends TeaModel {
        /**
         * <p>The ID of the external data catalog.</p>
         * 
         * <strong>example:</strong>
         * <p>catalog_example</p>
         */
        @NameInMap("externalCatalogId")
        public String externalCatalogId;

        /**
         * <p>The name of the external server.</p>
         * 
         * <strong>example:</strong>
         * <p>foreign_server_example</p>
         */
        @NameInMap("foreignServerName")
        public String foreignServerName;

        /**
         * <p>The external server type.</p>
         * 
         * <strong>example:</strong>
         * <p>paimon_dlf</p>
         */
        @NameInMap("foreignServerType")
        public String foreignServerType;

        /**
         * <p>Specifies whether the project is an external project of &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/lake-warehouse-integrated-2-0-use-guide">Data Lakehouse Solution 2.0</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/lake-warehouse-integrated-2-0-use-guide">Data Lakehouse Solution 2.0</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("isExternalCatalogBound")
        public String isExternalCatalogBound;

        /**
         * <p>The table format of the external project.</p>
         * 
         * <strong>example:</strong>
         * <p>paimon</p>
         */
        @NameInMap("tableFormat")
        public String tableFormat;

        /**
         * <p>The data folder mapped to the external project. The folder format depends on the external server type.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket/iceberg/warehouse/</p>
         */
        @NameInMap("warehouse")
        public String warehouse;

        public static GetProjectResponseBodyDataPropertiesExternalProjectProperties build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataPropertiesExternalProjectProperties self = new GetProjectResponseBodyDataPropertiesExternalProjectProperties();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataPropertiesExternalProjectProperties setExternalCatalogId(String externalCatalogId) {
            this.externalCatalogId = externalCatalogId;
            return this;
        }
        public String getExternalCatalogId() {
            return this.externalCatalogId;
        }

        public GetProjectResponseBodyDataPropertiesExternalProjectProperties setForeignServerName(String foreignServerName) {
            this.foreignServerName = foreignServerName;
            return this;
        }
        public String getForeignServerName() {
            return this.foreignServerName;
        }

        public GetProjectResponseBodyDataPropertiesExternalProjectProperties setForeignServerType(String foreignServerType) {
            this.foreignServerType = foreignServerType;
            return this;
        }
        public String getForeignServerType() {
            return this.foreignServerType;
        }

        public GetProjectResponseBodyDataPropertiesExternalProjectProperties setIsExternalCatalogBound(String isExternalCatalogBound) {
            this.isExternalCatalogBound = isExternalCatalogBound;
            return this;
        }
        public String getIsExternalCatalogBound() {
            return this.isExternalCatalogBound;
        }

        public GetProjectResponseBodyDataPropertiesExternalProjectProperties setTableFormat(String tableFormat) {
            this.tableFormat = tableFormat;
            return this;
        }
        public String getTableFormat() {
            return this.tableFormat;
        }

        public GetProjectResponseBodyDataPropertiesExternalProjectProperties setWarehouse(String warehouse) {
            this.warehouse = warehouse;
            return this;
        }
        public String getWarehouse() {
            return this.warehouse;
        }

    }

    public static class GetProjectResponseBodyDataPropertiesStorageTierInfoStorageTierSize extends TeaModel {
        /**
         * <p>The long-term storage usage.</p>
         * 
         * <strong>example:</strong>
         * <p>21764917</p>
         */
        @NameInMap("longTermSize")
        public Long longTermSize;

        /**
         * <p>The low-frequency storage usage.</p>
         * 
         * <strong>example:</strong>
         * <p>767693</p>
         */
        @NameInMap("lowFrequencySize")
        public Long lowFrequencySize;

        /**
         * <p>The standard storage usage.</p>
         * 
         * <strong>example:</strong>
         * <p>27649172</p>
         */
        @NameInMap("standardSize")
        public Long standardSize;

        public static GetProjectResponseBodyDataPropertiesStorageTierInfoStorageTierSize build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataPropertiesStorageTierInfoStorageTierSize self = new GetProjectResponseBodyDataPropertiesStorageTierInfoStorageTierSize();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataPropertiesStorageTierInfoStorageTierSize setLongTermSize(Long longTermSize) {
            this.longTermSize = longTermSize;
            return this;
        }
        public Long getLongTermSize() {
            return this.longTermSize;
        }

        public GetProjectResponseBodyDataPropertiesStorageTierInfoStorageTierSize setLowFrequencySize(Long lowFrequencySize) {
            this.lowFrequencySize = lowFrequencySize;
            return this;
        }
        public Long getLowFrequencySize() {
            return this.lowFrequencySize;
        }

        public GetProjectResponseBodyDataPropertiesStorageTierInfoStorageTierSize setStandardSize(Long standardSize) {
            this.standardSize = standardSize;
            return this;
        }
        public Long getStandardSize() {
            return this.standardSize;
        }

    }

    public static class GetProjectResponseBodyDataPropertiesStorageTierInfo extends TeaModel {
        /**
         * <p>The size of backup storage.</p>
         * 
         * <strong>example:</strong>
         * <p>86672917</p>
         */
        @NameInMap("projectBackupSize")
        public Long projectBackupSize;

        /**
         * <p>The total storage usage.</p>
         * 
         * <strong>example:</strong>
         * <p>56066037</p>
         */
        @NameInMap("projectTotalSize")
        public Long projectTotalSize;

        /**
         * <p>The &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/tiered-storage">tiered storage</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/tiered-storage">tiered storage</a> information.</p>
         */
        @NameInMap("storageTierSize")
        public GetProjectResponseBodyDataPropertiesStorageTierInfoStorageTierSize storageTierSize;

        public static GetProjectResponseBodyDataPropertiesStorageTierInfo build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataPropertiesStorageTierInfo self = new GetProjectResponseBodyDataPropertiesStorageTierInfo();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataPropertiesStorageTierInfo setProjectBackupSize(Long projectBackupSize) {
            this.projectBackupSize = projectBackupSize;
            return this;
        }
        public Long getProjectBackupSize() {
            return this.projectBackupSize;
        }

        public GetProjectResponseBodyDataPropertiesStorageTierInfo setProjectTotalSize(Long projectTotalSize) {
            this.projectTotalSize = projectTotalSize;
            return this;
        }
        public Long getProjectTotalSize() {
            return this.projectTotalSize;
        }

        public GetProjectResponseBodyDataPropertiesStorageTierInfo setStorageTierSize(GetProjectResponseBodyDataPropertiesStorageTierInfoStorageTierSize storageTierSize) {
            this.storageTierSize = storageTierSize;
            return this;
        }
        public GetProjectResponseBodyDataPropertiesStorageTierInfoStorageTierSize getStorageTierSize() {
            return this.storageTierSize;
        }

    }

    public static class GetProjectResponseBodyDataPropertiesTableLifecycle extends TeaModel {
        /**
         * <p>The lifecycle type. Valid values:</p>
         * <ul>
         * <li><strong>mandatory</strong>: The LIFECYCLE clause is required. You must specify a lifecycle for the table.</li>
         * <li><strong>optional</strong>: The LIFECYCLE clause is optional when you create a table. If you do not specify a lifecycle for the table, the table remains valid permanently.</li>
         * <li><strong>inherit</strong>: If you do not specify a lifecycle for a table when you create the table, the lifecycle of the table is the value of odps.table.lifecycle.value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>optional</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The lifecycle of the table, in days. Valid values: 1 to 37231. Default value: 37231.</p>
         * 
         * <strong>example:</strong>
         * <p>37231</p>
         */
        @NameInMap("value")
        public String value;

        public static GetProjectResponseBodyDataPropertiesTableLifecycle build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataPropertiesTableLifecycle self = new GetProjectResponseBodyDataPropertiesTableLifecycle();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataPropertiesTableLifecycle setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetProjectResponseBodyDataPropertiesTableLifecycle setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLongterm extends TeaModel {
        /**
         * <p>The number of days after the last data access time before the storage type is automatically converted. This corresponds to the <code>LastAccessTime</code> of the table or partition.</p>
         * <blockquote>
         * <p>If the LastAccessTime of the table or partition is empty:</p>
         * <ul>
         * <li>For tables or partitions created before October 1, 2023, the time is calculated based on 00:00:00 on October 1, 2023 (UTC+0) by default.</li>
         * <li>For tables or partitions created after October 1, 2023, if the data has never been accessed, the time is calculated based on the CreateTime.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        @NameInMap("DaysAfterLastAccessGreaterThan")
        public Long daysAfterLastAccessGreaterThan;

        /**
         * <p>The number of days after the last data modification time before the storage type is automatically converted. This corresponds to the <code>LastModifiedTime</code> of the table or partition.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        @NameInMap("DaysAfterLastModificationGreaterThan")
        public Long daysAfterLastModificationGreaterThan;

        /**
         * <p>The number of days since the last storage type conversion.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("DaysAfterLastTierModificationGreaterThan")
        public Long daysAfterLastTierModificationGreaterThan;

        public static GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLongterm build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLongterm self = new GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLongterm();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLongterm setDaysAfterLastAccessGreaterThan(Long daysAfterLastAccessGreaterThan) {
            this.daysAfterLastAccessGreaterThan = daysAfterLastAccessGreaterThan;
            return this;
        }
        public Long getDaysAfterLastAccessGreaterThan() {
            return this.daysAfterLastAccessGreaterThan;
        }

        public GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLongterm setDaysAfterLastModificationGreaterThan(Long daysAfterLastModificationGreaterThan) {
            this.daysAfterLastModificationGreaterThan = daysAfterLastModificationGreaterThan;
            return this;
        }
        public Long getDaysAfterLastModificationGreaterThan() {
            return this.daysAfterLastModificationGreaterThan;
        }

        public GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLongterm setDaysAfterLastTierModificationGreaterThan(Long daysAfterLastTierModificationGreaterThan) {
            this.daysAfterLastTierModificationGreaterThan = daysAfterLastTierModificationGreaterThan;
            return this;
        }
        public Long getDaysAfterLastTierModificationGreaterThan() {
            return this.daysAfterLastTierModificationGreaterThan;
        }

    }

    public static class GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLowFrequency extends TeaModel {
        /**
         * <p>The number of days after the last data access time before the storage type is automatically converted. This corresponds to the <code>LastAccessTime</code> of the table or partition.</p>
         * <blockquote>
         * <p>If the LastAccessTime of the table or partition is empty:</p>
         * <ul>
         * <li>For tables or partitions created before October 1, 2023, the time is calculated based on 00:00:00 on October 1, 2023 (UTC+0) by default.</li>
         * <li>For tables or partitions created after October 1, 2023, if the data has never been accessed, the time is calculated based on the CreateTime.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("DaysAfterLastAccessGreaterThan")
        public Long daysAfterLastAccessGreaterThan;

        /**
         * <p>The number of days after the last data modification time before the storage type is automatically converted. This corresponds to the <code>LastModifiedTime</code> of the table or partition.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("DaysAfterLastModificationGreaterThan")
        public Long daysAfterLastModificationGreaterThan;

        /**
         * <p>The number of days since the last storage type conversion.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("DaysAfterLastTierModificationGreaterThan")
        public Long daysAfterLastTierModificationGreaterThan;

        public static GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLowFrequency build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLowFrequency self = new GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLowFrequency();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLowFrequency setDaysAfterLastAccessGreaterThan(Long daysAfterLastAccessGreaterThan) {
            this.daysAfterLastAccessGreaterThan = daysAfterLastAccessGreaterThan;
            return this;
        }
        public Long getDaysAfterLastAccessGreaterThan() {
            return this.daysAfterLastAccessGreaterThan;
        }

        public GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLowFrequency setDaysAfterLastModificationGreaterThan(Long daysAfterLastModificationGreaterThan) {
            this.daysAfterLastModificationGreaterThan = daysAfterLastModificationGreaterThan;
            return this;
        }
        public Long getDaysAfterLastModificationGreaterThan() {
            return this.daysAfterLastModificationGreaterThan;
        }

        public GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLowFrequency setDaysAfterLastTierModificationGreaterThan(Long daysAfterLastTierModificationGreaterThan) {
            this.daysAfterLastTierModificationGreaterThan = daysAfterLastTierModificationGreaterThan;
            return this;
        }
        public Long getDaysAfterLastTierModificationGreaterThan() {
            return this.daysAfterLastTierModificationGreaterThan;
        }

    }

    public static class GetProjectResponseBodyDataPropertiesTableLifecycleConfig extends TeaModel {
        /**
         * <p>The identifier for long-term storage.</p>
         */
        @NameInMap("TierToLongterm")
        public GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLongterm tierToLongterm;

        /**
         * <p>The identifier for low-frequency storage.</p>
         */
        @NameInMap("TierToLowFrequency")
        public GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLowFrequency tierToLowFrequency;

        public static GetProjectResponseBodyDataPropertiesTableLifecycleConfig build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataPropertiesTableLifecycleConfig self = new GetProjectResponseBodyDataPropertiesTableLifecycleConfig();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataPropertiesTableLifecycleConfig setTierToLongterm(GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLongterm tierToLongterm) {
            this.tierToLongterm = tierToLongterm;
            return this;
        }
        public GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLongterm getTierToLongterm() {
            return this.tierToLongterm;
        }

        public GetProjectResponseBodyDataPropertiesTableLifecycleConfig setTierToLowFrequency(GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLowFrequency tierToLowFrequency) {
            this.tierToLowFrequency = tierToLowFrequency;
            return this;
        }
        public GetProjectResponseBodyDataPropertiesTableLifecycleConfigTierToLowFrequency getTierToLowFrequency() {
            return this.tierToLowFrequency;
        }

    }

    public static class GetProjectResponseBodyDataProperties extends TeaModel {
        /**
         * <p>Specifies whether full table scans are allowed in the project. Full table scans consume a large amount of resources. To improve processing efficiency, this feature is disabled by default.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("allowFullScan")
        public Boolean allowFullScan;

        /**
         * <p>The quota for automatic materialized views, in GB.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("autoMvQuotaGb")
        public Long autoMvQuotaGb;

        /**
         * <p>The parent resource group of the data transfer service EPS resource attached to the project. You can ignore this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Default_p</p>
         */
        @NameInMap("elderTunnelQuota")
        public String elderTunnelQuota;

        /**
         * <p>Specifies whether to enable automatic materialized views.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableAutoMv")
        public Boolean enableAutoMv;

        /**
         * <p>Specifies whether to enable data masking.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableDataMasking")
        public Boolean enableDataMasking;

        /**
         * <p>Specifies whether to enable the DECIMAL data type of MaxCompute 2.0 for the project.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableDecimal2")
        public Boolean enableDecimal2;

        /**
         * <p>Specifies whether to enable disaster recovery.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableDr")
        public Boolean enableDr;

        /**
         * <p>Specifies whether to force-enable the cache for external tables.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableFdcCacheForce")
        public Boolean enableFdcCacheForce;

        /**
         * <p>Specifies whether to enable &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/tiered-storage">tiered storage</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/tiered-storage">tiered storage</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableTieredStorage")
        public Boolean enableTieredStorage;

        /**
         * <p>Specifies whether to enable routing for the data transfer EPS resource group.</p>
         * <ul>
         * <li>true: Data transfer tasks submitted by default in this project use the bound data transfer EPS resource group.</li>
         * <li>false: Data transfer tasks submitted by default in this project use the shared resource group of the data transfer service.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableTunnelQuotaRoute")
        public Boolean enableTunnelQuotaRoute;

        /**
         * <p>The storage encryption properties.</p>
         */
        @NameInMap("encryption")
        public GetProjectResponseBodyDataPropertiesEncryption encryption;

        /**
         * <p>The properties of the external project.</p>
         */
        @NameInMap("externalProjectProperties")
        public GetProjectResponseBodyDataPropertiesExternalProjectProperties externalProjectProperties;

        /**
         * <p>The cache quota for external tables.</p>
         * 
         * <strong>example:</strong>
         * <p>fdc_quota</p>
         */
        @NameInMap("fdcQuota")
        public String fdcQuota;

        /**
         * <p>The retention period of backup data, in days. During this period, you can restore the current version to any backed-up data version.
         * Valid values: 0 to 30. Default value: 1. A value of 0 indicates that the backup feature is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("retentionDays")
        public Long retentionDays;

        /**
         * <p>The maximum consumption threshold for a single SQL statement.
         * Unit: Scanned data volume (GB) × Complexity.</p>
         * 
         * <strong>example:</strong>
         * <p>1500</p>
         */
        @NameInMap("sqlMeteringMax")
        public String sqlMeteringMax;

        /**
         * <p>The &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/tiered-storage">tiered storage</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/tiered-storage">tiered storage</a> information.</p>
         */
        @NameInMap("storageTierInfo")
        public GetProjectResponseBodyDataPropertiesStorageTierInfo storageTierInfo;

        /**
         * <p>The lifecycle properties of tables.</p>
         */
        @NameInMap("tableLifecycle")
        public GetProjectResponseBodyDataPropertiesTableLifecycle tableLifecycle;

        /**
         * <p>The &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/tiered-storage#f61fc9db76nna">tiered storage lifecycle rules</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/tiered-storage#f61fc9db76nna">tiered storage lifecycle rules</a>. After you configure this parameter, the system automatically converts the tiered storage type based on the rules.</p>
         */
        @NameInMap("tableLifecycleConfig")
        public GetProjectResponseBodyDataPropertiesTableLifecycleConfig tableLifecycleConfig;

        /**
         * <p>The time zone of the project, which is the <code>odps.sql.timezone</code> property.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timezone")
        public String timezone;

        /**
         * <p>The &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/overview-of-dts">data transfer service</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/overview-of-dts">data transfer service</a> EPS resource group attached to the project.</p>
         * <ul>
         * <li><p>Default (shared EPS resource group of the data transfer service): The project is not allowed to use the subscription EPS resource group of the data transfer service. Regardless of the default data transfer service EPS resource group configured, data transfer tasks committed by default in this project automatically use the Default EPS resource group.</p>
         * </li>
         * <li><p>Subscription EPS resource group of the data transfer service: The project is allowed to use the subscription EPS resource group of the data transfer service.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Default</p>
         */
        @NameInMap("tunnelQuota")
        public String tunnelQuota;

        /**
         * <p>The data type version. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: V1.0</li>
         * <li><strong>2</strong>: V2.0</li>
         * <li><strong>hive</strong>: Hive-compatible type</li>
         * </ul>
         * <p>For more information about the differences among the three data type versions, see &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/data-type-editions">Data type editions</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/data-type-editions">Data type editions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0</p>
         */
        @NameInMap("typeSystem")
        public String typeSystem;

        public static GetProjectResponseBodyDataProperties build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataProperties self = new GetProjectResponseBodyDataProperties();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataProperties setAllowFullScan(Boolean allowFullScan) {
            this.allowFullScan = allowFullScan;
            return this;
        }
        public Boolean getAllowFullScan() {
            return this.allowFullScan;
        }

        public GetProjectResponseBodyDataProperties setAutoMvQuotaGb(Long autoMvQuotaGb) {
            this.autoMvQuotaGb = autoMvQuotaGb;
            return this;
        }
        public Long getAutoMvQuotaGb() {
            return this.autoMvQuotaGb;
        }

        public GetProjectResponseBodyDataProperties setElderTunnelQuota(String elderTunnelQuota) {
            this.elderTunnelQuota = elderTunnelQuota;
            return this;
        }
        public String getElderTunnelQuota() {
            return this.elderTunnelQuota;
        }

        public GetProjectResponseBodyDataProperties setEnableAutoMv(Boolean enableAutoMv) {
            this.enableAutoMv = enableAutoMv;
            return this;
        }
        public Boolean getEnableAutoMv() {
            return this.enableAutoMv;
        }

        public GetProjectResponseBodyDataProperties setEnableDataMasking(Boolean enableDataMasking) {
            this.enableDataMasking = enableDataMasking;
            return this;
        }
        public Boolean getEnableDataMasking() {
            return this.enableDataMasking;
        }

        public GetProjectResponseBodyDataProperties setEnableDecimal2(Boolean enableDecimal2) {
            this.enableDecimal2 = enableDecimal2;
            return this;
        }
        public Boolean getEnableDecimal2() {
            return this.enableDecimal2;
        }

        public GetProjectResponseBodyDataProperties setEnableDr(Boolean enableDr) {
            this.enableDr = enableDr;
            return this;
        }
        public Boolean getEnableDr() {
            return this.enableDr;
        }

        public GetProjectResponseBodyDataProperties setEnableFdcCacheForce(Boolean enableFdcCacheForce) {
            this.enableFdcCacheForce = enableFdcCacheForce;
            return this;
        }
        public Boolean getEnableFdcCacheForce() {
            return this.enableFdcCacheForce;
        }

        public GetProjectResponseBodyDataProperties setEnableTieredStorage(Boolean enableTieredStorage) {
            this.enableTieredStorage = enableTieredStorage;
            return this;
        }
        public Boolean getEnableTieredStorage() {
            return this.enableTieredStorage;
        }

        public GetProjectResponseBodyDataProperties setEnableTunnelQuotaRoute(Boolean enableTunnelQuotaRoute) {
            this.enableTunnelQuotaRoute = enableTunnelQuotaRoute;
            return this;
        }
        public Boolean getEnableTunnelQuotaRoute() {
            return this.enableTunnelQuotaRoute;
        }

        public GetProjectResponseBodyDataProperties setEncryption(GetProjectResponseBodyDataPropertiesEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public GetProjectResponseBodyDataPropertiesEncryption getEncryption() {
            return this.encryption;
        }

        public GetProjectResponseBodyDataProperties setExternalProjectProperties(GetProjectResponseBodyDataPropertiesExternalProjectProperties externalProjectProperties) {
            this.externalProjectProperties = externalProjectProperties;
            return this;
        }
        public GetProjectResponseBodyDataPropertiesExternalProjectProperties getExternalProjectProperties() {
            return this.externalProjectProperties;
        }

        public GetProjectResponseBodyDataProperties setFdcQuota(String fdcQuota) {
            this.fdcQuota = fdcQuota;
            return this;
        }
        public String getFdcQuota() {
            return this.fdcQuota;
        }

        public GetProjectResponseBodyDataProperties setRetentionDays(Long retentionDays) {
            this.retentionDays = retentionDays;
            return this;
        }
        public Long getRetentionDays() {
            return this.retentionDays;
        }

        public GetProjectResponseBodyDataProperties setSqlMeteringMax(String sqlMeteringMax) {
            this.sqlMeteringMax = sqlMeteringMax;
            return this;
        }
        public String getSqlMeteringMax() {
            return this.sqlMeteringMax;
        }

        public GetProjectResponseBodyDataProperties setStorageTierInfo(GetProjectResponseBodyDataPropertiesStorageTierInfo storageTierInfo) {
            this.storageTierInfo = storageTierInfo;
            return this;
        }
        public GetProjectResponseBodyDataPropertiesStorageTierInfo getStorageTierInfo() {
            return this.storageTierInfo;
        }

        public GetProjectResponseBodyDataProperties setTableLifecycle(GetProjectResponseBodyDataPropertiesTableLifecycle tableLifecycle) {
            this.tableLifecycle = tableLifecycle;
            return this;
        }
        public GetProjectResponseBodyDataPropertiesTableLifecycle getTableLifecycle() {
            return this.tableLifecycle;
        }

        public GetProjectResponseBodyDataProperties setTableLifecycleConfig(GetProjectResponseBodyDataPropertiesTableLifecycleConfig tableLifecycleConfig) {
            this.tableLifecycleConfig = tableLifecycleConfig;
            return this;
        }
        public GetProjectResponseBodyDataPropertiesTableLifecycleConfig getTableLifecycleConfig() {
            return this.tableLifecycleConfig;
        }

        public GetProjectResponseBodyDataProperties setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

        public GetProjectResponseBodyDataProperties setTunnelQuota(String tunnelQuota) {
            this.tunnelQuota = tunnelQuota;
            return this;
        }
        public String getTunnelQuota() {
            return this.tunnelQuota;
        }

        public GetProjectResponseBodyDataProperties setTypeSystem(String typeSystem) {
            this.typeSystem = typeSystem;
            return this;
        }
        public String getTypeSystem() {
            return this.typeSystem;
        }

    }

    public static class GetProjectResponseBodyDataSaleTag extends TeaModel {
        /**
         * <p>The instance ID of the default compute quota.</p>
         * 
         * <strong>example:</strong>
         * <p>b7afb7d1-<strong><strong>-</strong></strong>-****-c393669c307b</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <p>The billing method of the default compute quota.</p>
         * 
         * <strong>example:</strong>
         * <p>PayAsYouGo</p>
         */
        @NameInMap("resourceType")
        public String resourceType;

        public static GetProjectResponseBodyDataSaleTag build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataSaleTag self = new GetProjectResponseBodyDataSaleTag();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataSaleTag setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public GetProjectResponseBodyDataSaleTag setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

    }

    public static class GetProjectResponseBodyDataSecurityPropertiesProjectProtection extends TeaModel {
        /**
         * <p>If you enable data protection for the project, you can configure exceptions or trusted projects to allow specified users to transfer data of specified objects to specified projects. All scenarios described in the exception policy can bypass the data protection mechanism.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;Version&quot;: &quot;1&quot;,
         *       &quot;Statement&quot;: [
         *             {
         *                   &quot;Effect&quot;: &quot;Allow&quot;,
         *                   &quot;Principal&quot;: &quot;&quot;,
         *                   &quot;Action&quot;: [
         *                         &quot;odps:[, , ...]&quot;
         *                   ],
         *                   &quot;Resource&quot;: &quot;acs:odps:*:&quot;,
         *                   &quot;Condition&quot;: {
         *                         &quot;StringEquals&quot;: {
         *                               &quot;odps:TaskType&quot;: [
         *                                     &quot;&quot;
         *                               ]
         *                         }
         *                   }
         *             }
         *       ]
         * }</p>
         */
        @NameInMap("exceptionPolicy")
        public String exceptionPolicy;

        /**
         * <p>Specifies whether to enable the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/security-and-compliance/project-data-protection">data protection mechanism</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/security-and-compliance/project-data-protection">data protection mechanism</a> for the project to prohibit or allow the data stream out of the project. The default enabling status is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("protected")
        public Boolean _protected;

        public static GetProjectResponseBodyDataSecurityPropertiesProjectProtection build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataSecurityPropertiesProjectProtection self = new GetProjectResponseBodyDataSecurityPropertiesProjectProtection();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataSecurityPropertiesProjectProtection setExceptionPolicy(String exceptionPolicy) {
            this.exceptionPolicy = exceptionPolicy;
            return this;
        }
        public String getExceptionPolicy() {
            return this.exceptionPolicy;
        }

        public GetProjectResponseBodyDataSecurityPropertiesProjectProtection set_protected(Boolean _protected) {
            this._protected = _protected;
            return this;
        }
        public Boolean get_protected() {
            return this._protected;
        }

    }

    public static class GetProjectResponseBodyDataSecurityProperties extends TeaModel {
        /**
         * <p>Specifies whether to use the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/download-control">Download permission control</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/label-based-access-control">Download permission control</a> feature. By default, this feature is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enableDownloadPrivilege")
        public Boolean enableDownloadPrivilege;

        /**
         * <p>Specifies whether to enable IAM permissions. Valid values:</p>
         * <ul>
         * <li>true: Enabled.</li>
         * <li>false: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enableNamespacePrivilege")
        public Boolean enableNamespacePrivilege;

        /**
         * <p>Specifies whether to use the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/label-based-access-control">Label-based access control</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/label-based-access-control">Label-based access control</a> feature. By default, this feature is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("labelSecurity")
        public Boolean labelSecurity;

        /**
         * <p>Specifies whether to allow object creators to have access permissions on the objects. By default, this is allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("objectCreatorHasAccessPermission")
        public Boolean objectCreatorHasAccessPermission;

        /**
         * <p>Specifies whether to allow object creators to have authorization permissions on the objects. By default, this is allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("objectCreatorHasGrantPermission")
        public Boolean objectCreatorHasGrantPermission;

        /**
         * <p>The &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/security-and-compliance/project-data-protection">data protection mechanism</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/security-and-compliance/project-data-protection">data protection mechanism</a> properties.</p>
         */
        @NameInMap("projectProtection")
        public GetProjectResponseBodyDataSecurityPropertiesProjectProtection projectProtection;

        /**
         * <p>Specifies whether to use the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/acl-based-access-control">ACL-based access control</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/acl-based-access-control">ACL-based access control</a> feature. By default, this feature is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("usingAcl")
        public Boolean usingAcl;

        /**
         * <p>Specifies whether to use the &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/policy-based-access-control-1">policy-based access control</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/policy-based-access-control-1">policy-based access control</a> feature. By default, this feature is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("usingPolicy")
        public Boolean usingPolicy;

        public static GetProjectResponseBodyDataSecurityProperties build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyDataSecurityProperties self = new GetProjectResponseBodyDataSecurityProperties();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyDataSecurityProperties setEnableDownloadPrivilege(Boolean enableDownloadPrivilege) {
            this.enableDownloadPrivilege = enableDownloadPrivilege;
            return this;
        }
        public Boolean getEnableDownloadPrivilege() {
            return this.enableDownloadPrivilege;
        }

        public GetProjectResponseBodyDataSecurityProperties setEnableNamespacePrivilege(Boolean enableNamespacePrivilege) {
            this.enableNamespacePrivilege = enableNamespacePrivilege;
            return this;
        }
        public Boolean getEnableNamespacePrivilege() {
            return this.enableNamespacePrivilege;
        }

        public GetProjectResponseBodyDataSecurityProperties setLabelSecurity(Boolean labelSecurity) {
            this.labelSecurity = labelSecurity;
            return this;
        }
        public Boolean getLabelSecurity() {
            return this.labelSecurity;
        }

        public GetProjectResponseBodyDataSecurityProperties setObjectCreatorHasAccessPermission(Boolean objectCreatorHasAccessPermission) {
            this.objectCreatorHasAccessPermission = objectCreatorHasAccessPermission;
            return this;
        }
        public Boolean getObjectCreatorHasAccessPermission() {
            return this.objectCreatorHasAccessPermission;
        }

        public GetProjectResponseBodyDataSecurityProperties setObjectCreatorHasGrantPermission(Boolean objectCreatorHasGrantPermission) {
            this.objectCreatorHasGrantPermission = objectCreatorHasGrantPermission;
            return this;
        }
        public Boolean getObjectCreatorHasGrantPermission() {
            return this.objectCreatorHasGrantPermission;
        }

        public GetProjectResponseBodyDataSecurityProperties setProjectProtection(GetProjectResponseBodyDataSecurityPropertiesProjectProtection projectProtection) {
            this.projectProtection = projectProtection;
            return this;
        }
        public GetProjectResponseBodyDataSecurityPropertiesProjectProtection getProjectProtection() {
            return this.projectProtection;
        }

        public GetProjectResponseBodyDataSecurityProperties setUsingAcl(Boolean usingAcl) {
            this.usingAcl = usingAcl;
            return this;
        }
        public Boolean getUsingAcl() {
            return this.usingAcl;
        }

        public GetProjectResponseBodyDataSecurityProperties setUsingPolicy(Boolean usingPolicy) {
            this.usingPolicy = usingPolicy;
            return this;
        }
        public Boolean getUsingPolicy() {
            return this.usingPolicy;
        }

    }

    public static class GetProjectResponseBodyData extends TeaModel {
        /**
         * <p>The project description.</p>
         * 
         * <strong>example:</strong>
         * <p>BI_Analysis</p>
         */
        @NameInMap("comment")
        public String comment;

        /**
         * <p>The total storage capacity. This value indicates the current storage size of the project and is consistent with the billing metric. It represents the logical storage size of the project after data compression.</p>
         * 
         * <strong>example:</strong>
         * <p>16489027</p>
         */
        @NameInMap("costStorage")
        public String costStorage;

        /**
         * <p>The creation time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1704380838000</p>
         */
        @NameInMap("createdTime")
        public Long createdTime;

        /**
         * <p>The default compute quota. This parameter is used to allocate compute resources. If no compute quota is specified, jobs initiated in this project consume the default quota resources. For more information about compute resources, see &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/use-of-computing-resources">Use of compute resources</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/use-of-computing-resources">Use of compute resources</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>os_PayAsYouGoQuota</p>
         */
        @NameInMap("defaultQuota")
        public String defaultQuota;

        /**
         * <p>The IP address whitelist.</p>
         */
        @NameInMap("ipWhiteList")
        public GetProjectResponseBodyDataIpWhiteList ipWhiteList;

        /**
         * <p>The name of the project.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The account information of the project owner.</p>
         * 
         * <strong>example:</strong>
         * <p>ALIYUN$odps****@aliyunid.com</p>
         */
        @NameInMap("owner")
        public String owner;

        /**
         * <p>The billing method of the default compute quota.</p>
         * 
         * <strong>example:</strong>
         * <p>PayAsYouGo</p>
         */
        @NameInMap("productType")
        public String productType;

        /**
         * <p>The basic properties of the project.</p>
         */
        @NameInMap("properties")
        public GetProjectResponseBodyDataProperties properties;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The instance ID and billing method of the default compute quota.</p>
         */
        @NameInMap("saleTag")
        public GetProjectResponseBodyDataSaleTag saleTag;

        /**
         * <p>The permission properties.</p>
         */
        @NameInMap("securityProperties")
        public GetProjectResponseBodyDataSecurityProperties securityProperties;

        /**
         * <p>The project status. Valid values:</p>
         * <ul>
         * <li><strong>AVAILABLE</strong>: Normal.</li>
         * <li><strong>READONLY</strong>: Read-only.</li>
         * <li><strong>FROZEN</strong>: Frozen.</li>
         * <li><strong>DELETING</strong>: Deleting.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The list of members who are assigned the <code>Super_Administrator</code> role in the project.</p>
         */
        @NameInMap("superAdmins")
        public java.util.List<String> superAdmins;

        /**
         * <p>Specifies whether schema-based storage is supported. MaxCompute supports schemas, which are located under projects and used to categorize objects such as tables, resources, and UDFs. A project can contain multiple schemas. For more information, see &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/schema-related-operations">Schema operations</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/schema-related-operations">Schema operations</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("threeTierModel")
        public Boolean threeTierModel;

        /**
         * <p>The project type. Valid values:</p>
         * <ul>
         * <li><strong>managed</strong>: internal project</li>
         * <li><strong>external</strong>: external project</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>managed</p>
         */
        @NameInMap("type")
        public String type;

        public static GetProjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetProjectResponseBodyData self = new GetProjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetProjectResponseBodyData setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public GetProjectResponseBodyData setCostStorage(String costStorage) {
            this.costStorage = costStorage;
            return this;
        }
        public String getCostStorage() {
            return this.costStorage;
        }

        public GetProjectResponseBodyData setCreatedTime(Long createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public Long getCreatedTime() {
            return this.createdTime;
        }

        public GetProjectResponseBodyData setDefaultQuota(String defaultQuota) {
            this.defaultQuota = defaultQuota;
            return this;
        }
        public String getDefaultQuota() {
            return this.defaultQuota;
        }

        public GetProjectResponseBodyData setIpWhiteList(GetProjectResponseBodyDataIpWhiteList ipWhiteList) {
            this.ipWhiteList = ipWhiteList;
            return this;
        }
        public GetProjectResponseBodyDataIpWhiteList getIpWhiteList() {
            return this.ipWhiteList;
        }

        public GetProjectResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetProjectResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetProjectResponseBodyData setProductType(String productType) {
            this.productType = productType;
            return this;
        }
        public String getProductType() {
            return this.productType;
        }

        public GetProjectResponseBodyData setProperties(GetProjectResponseBodyDataProperties properties) {
            this.properties = properties;
            return this;
        }
        public GetProjectResponseBodyDataProperties getProperties() {
            return this.properties;
        }

        public GetProjectResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetProjectResponseBodyData setSaleTag(GetProjectResponseBodyDataSaleTag saleTag) {
            this.saleTag = saleTag;
            return this;
        }
        public GetProjectResponseBodyDataSaleTag getSaleTag() {
            return this.saleTag;
        }

        public GetProjectResponseBodyData setSecurityProperties(GetProjectResponseBodyDataSecurityProperties securityProperties) {
            this.securityProperties = securityProperties;
            return this;
        }
        public GetProjectResponseBodyDataSecurityProperties getSecurityProperties() {
            return this.securityProperties;
        }

        public GetProjectResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetProjectResponseBodyData setSuperAdmins(java.util.List<String> superAdmins) {
            this.superAdmins = superAdmins;
            return this;
        }
        public java.util.List<String> getSuperAdmins() {
            return this.superAdmins;
        }

        public GetProjectResponseBodyData setThreeTierModel(Boolean threeTierModel) {
            this.threeTierModel = threeTierModel;
            return this;
        }
        public Boolean getThreeTierModel() {
            return this.threeTierModel;
        }

        public GetProjectResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
