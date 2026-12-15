// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeIntelligentAuditConfigsResponseBody extends TeaModel {
    /**
     * <p>The number of instances for which SQL analysis is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("EnabledCount")
    public Integer enabledCount;

    /**
     * <p>The number of instances that failed to be queried or configured.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("FailedCount")
    public Integer failedCount;

    /**
     * <p>The list of SQL analysis configurations for instances.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;AuditEnabled&quot;:false,&quot;AuditRetentionDays&quot;:7,&quot;AuditStatus&quot;:&quot;ACTIVE&quot;,&quot;ConfigUpdatedAt&quot;:1796083200000,&quot;DBInstanceName&quot;:&quot;rm-example&quot;,&quot;DeliveryMode&quot;:&quot;delivery-mode-from-response&quot;,&quot;Engine&quot;:&quot;mysql&quot;,&quot;ErrorCode&quot;:&quot;example&quot;,&quot;ErrorMessage&quot;:&quot;example&quot;,&quot;KeepOldAudit&quot;:false,&quot;LastTaskId&quot;:1,&quot;PendingReason&quot;:&quot;example&quot;,&quot;RegionId&quot;:&quot;cn-beijing&quot;,&quot;RetentionCleanupEnabled&quot;:false}]</p>
     */
    @NameInMap("Items")
    public java.util.List<DescribeIntelligentAuditConfigsResponseBodyItems> items;

    /**
     * <p>The cursor for the next page. An empty value indicates that the last page is reached.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-token-from-previous-response</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The number of instances returned on the current page.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageCount")
    public Integer pageCount;

    /**
     * <p>The number of instances whose configurations are being changed.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PendingCount")
    public Integer pendingCount;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>4C467B38-3910-447D-87BC-AC049166F216</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of returned instances in specified instance mode. This field is not returned in discovery mode.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeIntelligentAuditConfigsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeIntelligentAuditConfigsResponseBody self = new DescribeIntelligentAuditConfigsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeIntelligentAuditConfigsResponseBody setEnabledCount(Integer enabledCount) {
        this.enabledCount = enabledCount;
        return this;
    }
    public Integer getEnabledCount() {
        return this.enabledCount;
    }

    public DescribeIntelligentAuditConfigsResponseBody setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
        return this;
    }
    public Integer getFailedCount() {
        return this.failedCount;
    }

    public DescribeIntelligentAuditConfigsResponseBody setItems(java.util.List<DescribeIntelligentAuditConfigsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<DescribeIntelligentAuditConfigsResponseBodyItems> getItems() {
        return this.items;
    }

    public DescribeIntelligentAuditConfigsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeIntelligentAuditConfigsResponseBody setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
        return this;
    }
    public Integer getPageCount() {
        return this.pageCount;
    }

    public DescribeIntelligentAuditConfigsResponseBody setPendingCount(Integer pendingCount) {
        this.pendingCount = pendingCount;
        return this;
    }
    public Integer getPendingCount() {
        return this.pendingCount;
    }

    public DescribeIntelligentAuditConfigsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeIntelligentAuditConfigsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeIntelligentAuditConfigsResponseBodyItems extends TeaModel {
        /**
         * <p>The SQL analysis switch flag. This field is read separately from AuditStatus. Do not infer that SQL analysis is enabled based solely on a successful request.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AuditEnabled")
        public Boolean auditEnabled;

        /**
         * <p>The retention period of SQL analysis details for the instance, in days. Valid values: 7, 30, 90, 180, and 365. If this parameter is omitted, the existing configuration is retained. The default value for the first configuration is 7.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("AuditRetentionDays")
        public Integer auditRetentionDays;

        /**
         * <p>The current status of SQL analysis. Valid values: DISABLED, PENDING, ACTIVE, FAILED, UNKNOWN, and UNSUPPORTED. PENDING indicates that the configuration is not complete.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("AuditStatus")
        public String auditStatus;

        /**
         * <p>The time when the configuration was updated. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1796083200000</p>
         */
        @NameInMap("ConfigUpdatedAt")
        public Long configUpdatedAt;

        /**
         * <p>The ID of the ApsaraDB RDS instance. The instance must belong to the current caller account.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-example</p>
         */
        @NameInMap("DBInstanceName")
        public String DBInstanceName;

        /**
         * <p>The SQL analysis delivery mode returned by the current service. The value is displayed as actually returned. Do not infer billing or completeness based on the name.</p>
         * 
         * <strong>example:</strong>
         * <p>delivery-mode-from-response</p>
         */
        @NameInMap("DeliveryMode")
        public String deliveryMode;

        /**
         * <p>The database DPI engine identifier, such as mysql. Do not infer the availability of a specific DPI engine version based on this field.</p>
         * 
         * <strong>example:</strong>
         * <p>mysql</p>
         */
        @NameInMap("Engine")
        public String engine;

        /**
         * <p>The error code of the current failed item or task. The actual returned value prevails.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The error message of the current failed item or task. Retain the RequestId for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>Specifies whether to retain the original audit log delivery configuration. If this parameter is omitted, the existing configuration is retained. The default value for the first configuration is true.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("KeepOldAudit")
        public Boolean keepOldAudit;

        /**
         * <p>The ID of the most recent SQL analysis change task for the instance. You can use this ID to query the task by calling the DescribeTaskInfo operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LastTaskId")
        public Long lastTaskId;

        /**
         * <p>The current pending or exception reason. An empty value does not independently prove that the task is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("PendingReason")
        public String pendingReason;

        /**
         * <p>The region ID of the instance. The request uses the ApsaraDB RDS endpoint of this region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The retention period cleanup switch returned by the service. Do not infer that cleanup is enabled based solely on the retention period.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("RetentionCleanupEnabled")
        public Boolean retentionCleanupEnabled;

        public static DescribeIntelligentAuditConfigsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeIntelligentAuditConfigsResponseBodyItems self = new DescribeIntelligentAuditConfigsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setAuditEnabled(Boolean auditEnabled) {
            this.auditEnabled = auditEnabled;
            return this;
        }
        public Boolean getAuditEnabled() {
            return this.auditEnabled;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setAuditRetentionDays(Integer auditRetentionDays) {
            this.auditRetentionDays = auditRetentionDays;
            return this;
        }
        public Integer getAuditRetentionDays() {
            return this.auditRetentionDays;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setAuditStatus(String auditStatus) {
            this.auditStatus = auditStatus;
            return this;
        }
        public String getAuditStatus() {
            return this.auditStatus;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setConfigUpdatedAt(Long configUpdatedAt) {
            this.configUpdatedAt = configUpdatedAt;
            return this;
        }
        public Long getConfigUpdatedAt() {
            return this.configUpdatedAt;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setDBInstanceName(String DBInstanceName) {
            this.DBInstanceName = DBInstanceName;
            return this;
        }
        public String getDBInstanceName() {
            return this.DBInstanceName;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setDeliveryMode(String deliveryMode) {
            this.deliveryMode = deliveryMode;
            return this;
        }
        public String getDeliveryMode() {
            return this.deliveryMode;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setEngine(String engine) {
            this.engine = engine;
            return this;
        }
        public String getEngine() {
            return this.engine;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setKeepOldAudit(Boolean keepOldAudit) {
            this.keepOldAudit = keepOldAudit;
            return this;
        }
        public Boolean getKeepOldAudit() {
            return this.keepOldAudit;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setLastTaskId(Long lastTaskId) {
            this.lastTaskId = lastTaskId;
            return this;
        }
        public Long getLastTaskId() {
            return this.lastTaskId;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setPendingReason(String pendingReason) {
            this.pendingReason = pendingReason;
            return this;
        }
        public String getPendingReason() {
            return this.pendingReason;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribeIntelligentAuditConfigsResponseBodyItems setRetentionCleanupEnabled(Boolean retentionCleanupEnabled) {
            this.retentionCleanupEnabled = retentionCleanupEnabled;
            return this;
        }
        public Boolean getRetentionCleanupEnabled() {
            return this.retentionCleanupEnabled;
        }

    }

}
