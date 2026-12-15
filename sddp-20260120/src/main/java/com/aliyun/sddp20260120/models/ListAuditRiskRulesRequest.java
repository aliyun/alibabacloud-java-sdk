// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class ListAuditRiskRulesRequest extends TeaModel {
    /**
     * <p>The alert source used for filtering. Valid values: <code>DSC</code> (audit alerts) and <code>DSC_SLOW_SQL</code> (slow query logs).</p>
     * 
     * <strong>example:</strong>
     * <p>DSC</p>
     */
    @NameInMap("AlarmSource")
    public String alarmSource;

    /**
     * <p>The page number to query. The starting value and default value are both <code>1</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The end time for filtering by handling time. The value is a UNIX timestamp in milliseconds. Only records with a handling time less than this value are matched.</p>
     * 
     * <strong>example:</strong>
     * <p>1794441600000</p>
     */
    @NameInMap("HandleEndTime")
    public Long handleEndTime;

    /**
     * <p>The start time for filtering by handling time. The value is a UNIX timestamp in milliseconds. Only records with a handling time greater than or equal to this value are matched.</p>
     * 
     * <strong>example:</strong>
     * <p>1794355200000</p>
     */
    @NameInMap("HandleStartTime")
    public Long handleStartTime;

    /**
     * <p>The risk handling status used for filtering. Valid values: <code>UNPROCESSED</code> (unhandled), <code>PROCESSING</code> (handling), <code>PROCESSED</code> (handled), <code>PART_PROCESSED</code> (partially handled), and <code>FAIL_PROCESSED</code> (handling failed).</p>
     * 
     * <strong>example:</strong>
     * <p>PROCESSED</p>
     */
    @NameInMap("HandleStatus")
    public String handleStatus;

    /**
     * <p>The ID of the asset instance used for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-2ze1abcdefgh****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The number of rule records returned per page. Default value: <code>10</code>. Maximum value: <code>50</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The code of the cloud service used for filtering. Valid values: <code>ODPS</code>, <code>OSS</code>, <code>ADS</code>, <code>OTS</code>, <code>RDS</code>, <code>SelfDB</code>, <code>DRDS</code>, <code>POLARDB</code>, <code>GPDB</code>, <code>OB</code>, <code>MongoDB</code>, <code>PPAS</code>, <code>DataHub</code>, <code>CDP</code>, <code>DbAudit</code>, <code>DataWorks</code>, <code>Redis</code>, <code>Dataphin</code>, <code>PolarDBX2</code>, <code>SLS</code>, <code>CPFS</code>, <code>Lindorm</code>, <code>AiAgent</code>, and <code>NAS</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>ODPS</p>
     */
    @NameInMap("ProductCode")
    public String productCode;

    /**
     * <p>The ID of the rule category used for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>9</p>
     */
    @NameInMap("RuleCategoryId")
    public Integer ruleCategoryId;

    /**
     * <p>The IDs of the rule categories used for filtering. Separate multiple IDs with commas (<code>,</code>). Example: <code>14,9</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>14,9</p>
     */
    @NameInMap("RuleCategoryIds")
    public String ruleCategoryIds;

    /**
     * <p>The ID of the audit risk rule to query.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("RuleId")
    public Long ruleId;

    /**
     * <p>The name of the audit risk rule used for filtering. Fuzzy search is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>Anomalous operation</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    /**
     * <p>The risk level code used for filtering. Valid values: <code>1</code> (low risk), <code>2</code> (medium risk), and <code>3</code> (high risk).</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("WarnLevel")
    public Integer warnLevel;

    /**
     * <p>The English name of the risk level used for filtering. Valid values: <code>Low</code> (low risk), <code>Middle</code> (medium risk), and <code>High</code> (high risk).</p>
     * 
     * <strong>example:</strong>
     * <p>High</p>
     */
    @NameInMap("WarnLevelName")
    public String warnLevelName;

    public static ListAuditRiskRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAuditRiskRulesRequest self = new ListAuditRiskRulesRequest();
        return TeaModel.build(map, self);
    }

    public ListAuditRiskRulesRequest setAlarmSource(String alarmSource) {
        this.alarmSource = alarmSource;
        return this;
    }
    public String getAlarmSource() {
        return this.alarmSource;
    }

    public ListAuditRiskRulesRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListAuditRiskRulesRequest setHandleEndTime(Long handleEndTime) {
        this.handleEndTime = handleEndTime;
        return this;
    }
    public Long getHandleEndTime() {
        return this.handleEndTime;
    }

    public ListAuditRiskRulesRequest setHandleStartTime(Long handleStartTime) {
        this.handleStartTime = handleStartTime;
        return this;
    }
    public Long getHandleStartTime() {
        return this.handleStartTime;
    }

    public ListAuditRiskRulesRequest setHandleStatus(String handleStatus) {
        this.handleStatus = handleStatus;
        return this;
    }
    public String getHandleStatus() {
        return this.handleStatus;
    }

    public ListAuditRiskRulesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListAuditRiskRulesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAuditRiskRulesRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public ListAuditRiskRulesRequest setRuleCategoryId(Integer ruleCategoryId) {
        this.ruleCategoryId = ruleCategoryId;
        return this;
    }
    public Integer getRuleCategoryId() {
        return this.ruleCategoryId;
    }

    public ListAuditRiskRulesRequest setRuleCategoryIds(String ruleCategoryIds) {
        this.ruleCategoryIds = ruleCategoryIds;
        return this;
    }
    public String getRuleCategoryIds() {
        return this.ruleCategoryIds;
    }

    public ListAuditRiskRulesRequest setRuleId(Long ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public Long getRuleId() {
        return this.ruleId;
    }

    public ListAuditRiskRulesRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public ListAuditRiskRulesRequest setWarnLevel(Integer warnLevel) {
        this.warnLevel = warnLevel;
        return this;
    }
    public Integer getWarnLevel() {
        return this.warnLevel;
    }

    public ListAuditRiskRulesRequest setWarnLevelName(String warnLevelName) {
        this.warnLevelName = warnLevelName;
        return this;
    }
    public String getWarnLevelName() {
        return this.warnLevelName;
    }

}
