// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateProjectBasicMetaRequest extends TeaModel {
    /**
     * <p>The description of the project.</p>
     * 
     * <strong>example:</strong>
     * <p>BI_Analysis</p>
     */
    @NameInMap("comment")
    public String comment;

    /**
     * <p>The basic properties of the project.</p>
     */
    @NameInMap("properties")
    public UpdateProjectBasicMetaRequestProperties properties;

    public static UpdateProjectBasicMetaRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateProjectBasicMetaRequest self = new UpdateProjectBasicMetaRequest();
        return TeaModel.build(map, self);
    }

    public UpdateProjectBasicMetaRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public UpdateProjectBasicMetaRequest setProperties(UpdateProjectBasicMetaRequestProperties properties) {
        this.properties = properties;
        return this;
    }
    public UpdateProjectBasicMetaRequestProperties getProperties() {
        return this.properties;
    }

    public static class UpdateProjectBasicMetaRequestPropertiesEncryption extends TeaModel {
        /**
         * <p>The data encryption algorithm. The encryption algorithms supported by the key include AES256, AESCTR, and RC4.</p>
         * 
         * <strong>example:</strong>
         * <p>AES256</p>
         */
        @NameInMap("algorithm")
        public String algorithm;

        /**
         * <p>Specifies whether data encryption is enabled for the project. For more information about data encryption, see
         * &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/security-and-compliance/storage-encryption">Storage encryption</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/security-and-compliance/storage-encryption">Storage encryption</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        /**
         * <p>The type of key used for data encryption, including the default key (MaxCompute Default Key) and bring your own key (BYOK). A MaxCompute Default Key is a default key created internally by MaxCompute.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("key")
        public String key;

        public static UpdateProjectBasicMetaRequestPropertiesEncryption build(java.util.Map<String, ?> map) throws Exception {
            UpdateProjectBasicMetaRequestPropertiesEncryption self = new UpdateProjectBasicMetaRequestPropertiesEncryption();
            return TeaModel.build(map, self);
        }

        public UpdateProjectBasicMetaRequestPropertiesEncryption setAlgorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        public String getAlgorithm() {
            return this.algorithm;
        }

        public UpdateProjectBasicMetaRequestPropertiesEncryption setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public UpdateProjectBasicMetaRequestPropertiesEncryption setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

    }

    public static class UpdateProjectBasicMetaRequestPropertiesTableLifecycle extends TeaModel {
        /**
         * <p>The lifecycle type. Valid values:</p>
         * <ul>
         * <li><strong>mandatory</strong>: The Lifecycle clause is required. You must specify a lifecycle for the table.</li>
         * <li><strong>optional</strong>: The Lifecycle clause is optional when you create a table. If you do not specify a lifecycle for the table, the table remains valid permanently.</li>
         * <li><strong>inherit</strong>: If you do not specify a lifecycle for the table when you create it, the lifecycle of the table is set to the value of odps.table.lifecycle.value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>optional</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The lifecycle of the table. Unit: days. Valid values: 1 to 37231. Default value: 37231.</p>
         * 
         * <strong>example:</strong>
         * <p>37231</p>
         */
        @NameInMap("value")
        public String value;

        public static UpdateProjectBasicMetaRequestPropertiesTableLifecycle build(java.util.Map<String, ?> map) throws Exception {
            UpdateProjectBasicMetaRequestPropertiesTableLifecycle self = new UpdateProjectBasicMetaRequestPropertiesTableLifecycle();
            return TeaModel.build(map, self);
        }

        public UpdateProjectBasicMetaRequestPropertiesTableLifecycle setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public UpdateProjectBasicMetaRequestPropertiesTableLifecycle setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class UpdateProjectBasicMetaRequestProperties extends TeaModel {
        /**
         * <p>Specifies whether full table scans are allowed in the project workspace. Full table scans consume a large amount of resources. To improve processing efficiency, this feature is disabled by default.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("allowFullScan")
        public Boolean allowFullScan;

        /**
         * <p>Specifies whether data masking is enabled.</p>
         */
        @NameInMap("enableDataMasking")
        public Boolean enableDataMasking;

        /**
         * <p>Specifies whether the DECIMAL data type of MaxCompute 2.0 is enabled for the project.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableDecimal2")
        public Boolean enableDecimal2;

        /**
         * <p>Specifies whether disaster recovery is enabled.</p>
         */
        @NameInMap("enableDr")
        public Boolean enableDr;

        /**
         * <p>Specifies whether EPS resource group routing for the data transfer service is enabled.</p>
         * <ul>
         * <li>true: Data transfer nodes committed by default for this project use the attached EPS resource group of the data transfer service.</li>
         * <li>false: Data transfer nodes committed by default for this project use the shared EPS resource group of the data transfer service.</li>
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
        public UpdateProjectBasicMetaRequestPropertiesEncryption encryption;

        /**
         * <p>The number of days to retain backup data. During this period, you can restore the current version to any backed-up data version. Valid values: 0 to 30. Default value: 1. A value of 0 indicates that the backup feature is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("retentionDays")
        public Long retentionDays;

        /**
         * <p>The maximum threshold for single SQL consumption. Unit: scanned data volume (GB) × complexity.</p>
         * 
         * <strong>example:</strong>
         * <p>1500</p>
         */
        @NameInMap("sqlMeteringMax")
        public String sqlMeteringMax;

        /**
         * <p>The lifecycle properties of the table.</p>
         */
        @NameInMap("tableLifecycle")
        public UpdateProjectBasicMetaRequestPropertiesTableLifecycle tableLifecycle;

        /**
         * <p>The time zone of the project, which is the odps.sql.timezone property.</p>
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
         * <li><p>Default (shared EPS resource group of the data transfer service): The project is not allowed to use a data transfer service (subscription) EPS resource group. Regardless of the default data transfer service EPS resource group setting, data transfer nodes committed by default for this project automatically use the Default EPS resource group.</p>
         * </li>
         * <li><p>Data transfer service (subscription) EPS resource group: The project is allowed to use a data transfer service (subscription) EPS resource group.</p>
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
         * <li><strong>1</strong>: Version 1.0.</li>
         * <li><strong>2</strong>: Version 2.0.</li>
         * <li><strong>hive</strong>: Hive-compatible type.</li>
         * </ul>
         * <p>For more information about the differences among the three data type versions, see &lt;props=&quot;china&quot;&gt;<a href="https://www.alibabacloud.com/help/en/maxcompute/user-guide/data-type-editions">Data type editions</a>
         * &lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/maxcompute/user-guide/data-type-editions">Data type editions</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0</p>
         */
        @NameInMap("typeSystem")
        public String typeSystem;

        public static UpdateProjectBasicMetaRequestProperties build(java.util.Map<String, ?> map) throws Exception {
            UpdateProjectBasicMetaRequestProperties self = new UpdateProjectBasicMetaRequestProperties();
            return TeaModel.build(map, self);
        }

        public UpdateProjectBasicMetaRequestProperties setAllowFullScan(Boolean allowFullScan) {
            this.allowFullScan = allowFullScan;
            return this;
        }
        public Boolean getAllowFullScan() {
            return this.allowFullScan;
        }

        public UpdateProjectBasicMetaRequestProperties setEnableDataMasking(Boolean enableDataMasking) {
            this.enableDataMasking = enableDataMasking;
            return this;
        }
        public Boolean getEnableDataMasking() {
            return this.enableDataMasking;
        }

        public UpdateProjectBasicMetaRequestProperties setEnableDecimal2(Boolean enableDecimal2) {
            this.enableDecimal2 = enableDecimal2;
            return this;
        }
        public Boolean getEnableDecimal2() {
            return this.enableDecimal2;
        }

        public UpdateProjectBasicMetaRequestProperties setEnableDr(Boolean enableDr) {
            this.enableDr = enableDr;
            return this;
        }
        public Boolean getEnableDr() {
            return this.enableDr;
        }

        public UpdateProjectBasicMetaRequestProperties setEnableTunnelQuotaRoute(Boolean enableTunnelQuotaRoute) {
            this.enableTunnelQuotaRoute = enableTunnelQuotaRoute;
            return this;
        }
        public Boolean getEnableTunnelQuotaRoute() {
            return this.enableTunnelQuotaRoute;
        }

        public UpdateProjectBasicMetaRequestProperties setEncryption(UpdateProjectBasicMetaRequestPropertiesEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public UpdateProjectBasicMetaRequestPropertiesEncryption getEncryption() {
            return this.encryption;
        }

        public UpdateProjectBasicMetaRequestProperties setRetentionDays(Long retentionDays) {
            this.retentionDays = retentionDays;
            return this;
        }
        public Long getRetentionDays() {
            return this.retentionDays;
        }

        public UpdateProjectBasicMetaRequestProperties setSqlMeteringMax(String sqlMeteringMax) {
            this.sqlMeteringMax = sqlMeteringMax;
            return this;
        }
        public String getSqlMeteringMax() {
            return this.sqlMeteringMax;
        }

        public UpdateProjectBasicMetaRequestProperties setTableLifecycle(UpdateProjectBasicMetaRequestPropertiesTableLifecycle tableLifecycle) {
            this.tableLifecycle = tableLifecycle;
            return this;
        }
        public UpdateProjectBasicMetaRequestPropertiesTableLifecycle getTableLifecycle() {
            return this.tableLifecycle;
        }

        public UpdateProjectBasicMetaRequestProperties setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

        public UpdateProjectBasicMetaRequestProperties setTunnelQuota(String tunnelQuota) {
            this.tunnelQuota = tunnelQuota;
            return this;
        }
        public String getTunnelQuota() {
            return this.tunnelQuota;
        }

        public UpdateProjectBasicMetaRequestProperties setTypeSystem(String typeSystem) {
            this.typeSystem = typeSystem;
            return this;
        }
        public String getTypeSystem() {
            return this.typeSystem;
        }

    }

}
