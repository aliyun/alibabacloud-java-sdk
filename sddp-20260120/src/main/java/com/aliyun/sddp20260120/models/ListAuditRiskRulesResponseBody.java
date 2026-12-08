// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class ListAuditRiskRulesResponseBody extends TeaModel {
    /**
     * <p>The page number of the returned results.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The list of audit risk rule records on the current page.</p>
     */
    @NameInMap("Items")
    public java.util.List<ListAuditRiskRulesResponseBodyItems> items;

    /**
     * <p>The number of entries returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the API request.</p>
     * 
     * <strong>example:</strong>
     * <p>B0A9109F-3413-4C7C-8E56-16C3EF8159A2</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of rule records that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>65</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListAuditRiskRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAuditRiskRulesResponseBody self = new ListAuditRiskRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAuditRiskRulesResponseBody setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListAuditRiskRulesResponseBody setItems(java.util.List<ListAuditRiskRulesResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListAuditRiskRulesResponseBodyItems> getItems() {
        return this.items;
    }

    public ListAuditRiskRulesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAuditRiskRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAuditRiskRulesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListAuditRiskRulesResponseBodyItems extends TeaModel {
        /**
         * <p>The number of unhandled alerts in the risk record.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AlarmCount")
        public Long alarmCount;

        /**
         * <p>The source of the alert. Valid values: <code>DSC</code> (audit alerts) and <code>DSC_SLOW_SQL</code> (slow query logs).</p>
         * 
         * <strong>example:</strong>
         * <p>DSC</p>
         */
        @NameInMap("AlarmSource")
        public String alarmSource;

        /**
         * <p>The alert frequency calculated over a 24-hour period, expressed as the number of alerts per day, such as <code>1 alert/day</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>1 alert/day</p>
         */
        @NameInMap("AlertFrequency")
        public String alertFrequency;

        /**
         * <p>The number of client IP addresses involved in unhandled alerts. The IP addresses are deduplicated by client IP address (<code>ClientIp</code>).</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ClientIpCount")
        public Long clientIpCount;

        /**
         * <p>The time when the first alert was triggered for the risk record. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1792482468000</p>
         */
        @NameInMap("FirstAlarmTime")
        public Long firstAlarmTime;

        /**
         * <p>The time when the risk handling status was marked. The value is a UNIX timestamp in milliseconds. If the risk is unhandled, <code>0</code> is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1794382155179</p>
         */
        @NameInMap("HandleMarkTime")
        public Long handleMarkTime;

        /**
         * <p>The risk handling status. Valid values: <code>UNPROCESSED</code> (unhandled), <code>PROCESSING</code> (processing), <code>PROCESSED</code> (handled), <code>PART_PROCESSED</code> (partially handled), and <code>FAIL_PROCESSED</code> (handling failed).</p>
         * 
         * <strong>example:</strong>
         * <p>PROCESSED</p>
         */
        @NameInMap("HandleStatus")
        public String handleStatus;

        /**
         * <p>The number of asset instances involved in unhandled alerts. The instances are deduplicated.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("InstanceCount")
        public Long instanceCount;

        /**
         * <p>The time when the last alert was triggered for the risk record. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1794363206000</p>
         */
        @NameInMap("LastAlarmTime")
        public Long lastAlarmTime;

        /**
         * <p>The IDs of the sensitive data detection models associated with the rule. Multiple IDs are separated by commas (<code>,</code>).</p>
         * 
         * <strong>example:</strong>
         * <p>2535,2591</p>
         */
        @NameInMap("ModelId")
        public String modelId;

        /**
         * <p>The names of the sensitive data detection models associated with the rule. Multiple names are separated by commas (<code>,</code>).</p>
         * 
         * <strong>example:</strong>
         * <p>Mobile phone number (Chinese mainland), ID card number (Chinese mainland)</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>The code of the cloud service associated with the risk record. Valid values: <code>ODPS</code>, <code>OSS</code>, <code>ADS</code>, <code>OTS</code>, <code>RDS</code>, <code>SelfDB</code>, <code>DRDS</code>, <code>POLARDB</code>, <code>GPDB</code>, <code>OB</code>, <code>MongoDB</code>, <code>PPAS</code>, <code>DataHub</code>, <code>CDP</code>, <code>DbAudit</code>, <code>DataWorks</code>, <code>Redis</code>, <code>Dataphin</code>, <code>PolarDBX2</code>, <code>SLS</code>, <code>CPFS</code>, <code>Lindorm</code>, <code>AiAgent</code>, and <code>NAS</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>ODPS</p>
         */
        @NameInMap("ProductCode")
        public String productCode;

        /**
         * <p>The ID of the risk handling record. This parameter is empty if the risk is unhandled.</p>
         * 
         * <strong>example:</strong>
         * <p>10092</p>
         */
        @NameInMap("RiskHandleId")
        public Long riskHandleId;

        /**
         * <p>The ID of the risk record.</p>
         * 
         * <strong>example:</strong>
         * <p>10000123456</p>
         */
        @NameInMap("RiskId")
        public Long riskId;

        /**
         * <p>The ID of the category to which the rule belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("RuleCategoryId")
        public Long ruleCategoryId;

        /**
         * <p>The name of the category to which the rule belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>SQL injection bypass attempt</p>
         */
        @NameInMap("RuleCategoryName")
        public String ruleCategoryName;

        /**
         * <p>The ID of the audit risk rule.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("RuleId")
        public Long ruleId;

        /**
         * <p>The name of the audit risk rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Abnormal database operation audit</p>
         */
        @NameInMap("RuleName")
        public String ruleName;

        /**
         * <p>Specifies whether AI-based analysis is supported. Valid values: <code>true</code> (supported) and <code>false</code> (not supported).</p>
         */
        @NameInMap("SupportAi")
        public Boolean supportAi;

        /**
         * <p>The total number of historical alerts for the risk record.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("TotalAlarmCount")
        public Long totalAlarmCount;

        /**
         * <p>The total number of client IP addresses involved in historical alerts. The IP addresses are deduplicated by client IP address (<code>ClientIp</code>).</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("TotalClientIpCount")
        public Long totalClientIpCount;

        /**
         * <p>The total number of asset instances involved in historical alerts. The instances are deduplicated.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("TotalInstanceCount")
        public Long totalInstanceCount;

        /**
         * <p>The total number of accounts involved in historical alerts. The accounts are deduplicated by username (<code>userName</code>).</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalUserNameCount")
        public Long totalUserNameCount;

        /**
         * <p>The number of accounts involved in unhandled alerts. The accounts are deduplicated by username (<code>userName</code>).</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("UserNameCount")
        public Long userNameCount;

        /**
         * <p>The code of the risk level. Valid values: <code>1</code> (low risk), <code>2</code> (medium risk), and <code>3</code> (high risk).</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("WarnLevel")
        public Integer warnLevel;

        /**
         * <p>The name of the risk level. Valid values: <code>Low risk</code>, <code>Medium risk</code>, and <code>High risk</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>High risk</p>
         */
        @NameInMap("WarnLevelName")
        public String warnLevelName;

        public static ListAuditRiskRulesResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListAuditRiskRulesResponseBodyItems self = new ListAuditRiskRulesResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListAuditRiskRulesResponseBodyItems setAlarmCount(Long alarmCount) {
            this.alarmCount = alarmCount;
            return this;
        }
        public Long getAlarmCount() {
            return this.alarmCount;
        }

        public ListAuditRiskRulesResponseBodyItems setAlarmSource(String alarmSource) {
            this.alarmSource = alarmSource;
            return this;
        }
        public String getAlarmSource() {
            return this.alarmSource;
        }

        public ListAuditRiskRulesResponseBodyItems setAlertFrequency(String alertFrequency) {
            this.alertFrequency = alertFrequency;
            return this;
        }
        public String getAlertFrequency() {
            return this.alertFrequency;
        }

        public ListAuditRiskRulesResponseBodyItems setClientIpCount(Long clientIpCount) {
            this.clientIpCount = clientIpCount;
            return this;
        }
        public Long getClientIpCount() {
            return this.clientIpCount;
        }

        public ListAuditRiskRulesResponseBodyItems setFirstAlarmTime(Long firstAlarmTime) {
            this.firstAlarmTime = firstAlarmTime;
            return this;
        }
        public Long getFirstAlarmTime() {
            return this.firstAlarmTime;
        }

        public ListAuditRiskRulesResponseBodyItems setHandleMarkTime(Long handleMarkTime) {
            this.handleMarkTime = handleMarkTime;
            return this;
        }
        public Long getHandleMarkTime() {
            return this.handleMarkTime;
        }

        public ListAuditRiskRulesResponseBodyItems setHandleStatus(String handleStatus) {
            this.handleStatus = handleStatus;
            return this;
        }
        public String getHandleStatus() {
            return this.handleStatus;
        }

        public ListAuditRiskRulesResponseBodyItems setInstanceCount(Long instanceCount) {
            this.instanceCount = instanceCount;
            return this;
        }
        public Long getInstanceCount() {
            return this.instanceCount;
        }

        public ListAuditRiskRulesResponseBodyItems setLastAlarmTime(Long lastAlarmTime) {
            this.lastAlarmTime = lastAlarmTime;
            return this;
        }
        public Long getLastAlarmTime() {
            return this.lastAlarmTime;
        }

        public ListAuditRiskRulesResponseBodyItems setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public ListAuditRiskRulesResponseBodyItems setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public ListAuditRiskRulesResponseBodyItems setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public ListAuditRiskRulesResponseBodyItems setRiskHandleId(Long riskHandleId) {
            this.riskHandleId = riskHandleId;
            return this;
        }
        public Long getRiskHandleId() {
            return this.riskHandleId;
        }

        public ListAuditRiskRulesResponseBodyItems setRiskId(Long riskId) {
            this.riskId = riskId;
            return this;
        }
        public Long getRiskId() {
            return this.riskId;
        }

        public ListAuditRiskRulesResponseBodyItems setRuleCategoryId(Long ruleCategoryId) {
            this.ruleCategoryId = ruleCategoryId;
            return this;
        }
        public Long getRuleCategoryId() {
            return this.ruleCategoryId;
        }

        public ListAuditRiskRulesResponseBodyItems setRuleCategoryName(String ruleCategoryName) {
            this.ruleCategoryName = ruleCategoryName;
            return this;
        }
        public String getRuleCategoryName() {
            return this.ruleCategoryName;
        }

        public ListAuditRiskRulesResponseBodyItems setRuleId(Long ruleId) {
            this.ruleId = ruleId;
            return this;
        }
        public Long getRuleId() {
            return this.ruleId;
        }

        public ListAuditRiskRulesResponseBodyItems setRuleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }
        public String getRuleName() {
            return this.ruleName;
        }

        public ListAuditRiskRulesResponseBodyItems setSupportAi(Boolean supportAi) {
            this.supportAi = supportAi;
            return this;
        }
        public Boolean getSupportAi() {
            return this.supportAi;
        }

        public ListAuditRiskRulesResponseBodyItems setTotalAlarmCount(Long totalAlarmCount) {
            this.totalAlarmCount = totalAlarmCount;
            return this;
        }
        public Long getTotalAlarmCount() {
            return this.totalAlarmCount;
        }

        public ListAuditRiskRulesResponseBodyItems setTotalClientIpCount(Long totalClientIpCount) {
            this.totalClientIpCount = totalClientIpCount;
            return this;
        }
        public Long getTotalClientIpCount() {
            return this.totalClientIpCount;
        }

        public ListAuditRiskRulesResponseBodyItems setTotalInstanceCount(Long totalInstanceCount) {
            this.totalInstanceCount = totalInstanceCount;
            return this;
        }
        public Long getTotalInstanceCount() {
            return this.totalInstanceCount;
        }

        public ListAuditRiskRulesResponseBodyItems setTotalUserNameCount(Long totalUserNameCount) {
            this.totalUserNameCount = totalUserNameCount;
            return this;
        }
        public Long getTotalUserNameCount() {
            return this.totalUserNameCount;
        }

        public ListAuditRiskRulesResponseBodyItems setUserNameCount(Long userNameCount) {
            this.userNameCount = userNameCount;
            return this;
        }
        public Long getUserNameCount() {
            return this.userNameCount;
        }

        public ListAuditRiskRulesResponseBodyItems setWarnLevel(Integer warnLevel) {
            this.warnLevel = warnLevel;
            return this;
        }
        public Integer getWarnLevel() {
            return this.warnLevel;
        }

        public ListAuditRiskRulesResponseBodyItems setWarnLevelName(String warnLevelName) {
            this.warnLevelName = warnLevelName;
            return this;
        }
        public String getWarnLevelName() {
            return this.warnLevelName;
        }

    }

}
