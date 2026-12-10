// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeAlertLogListRequest extends TeaModel {
    /**
     * <p>The alert contact group.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS_Group</p>
     */
    @NameInMap("ContactGroup")
    public String contactGroup;

    /**
     * <p>The end timestamp for querying the alert history.</p>
     * <p>Unit: milliseconds.</p>
     * <p>You can query only the alert history within the last year. If the query time range exceeds one year, the <code>AlertLogList</code> response parameter is empty.</p>
     * <blockquote>
     * <p>The interval between the start time (<code>StartTime</code>) and the end time (<code>EndTime</code>) must be less than or equal to 15 days. You must specify both parameters or neither. If you do not specify them, the alert history within the last 15 minutes is queried by default.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1610074409694</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The alert type. Valid values:</p>
     * <ul>
     * <li><p>TRIGGERED: The alert is triggered.</p>
     * </li>
     * <li><p>RESOLVED: The alert recovers.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>TRIGGERED</p>
     */
    @NameInMap("EventType")
    public String eventType;

    /**
     * <p>Aggregates data by spatial dimension, which is equivalent to GROUP BY in SQL. Valid values:</p>
     * <ul>
     * <li><code>product</code>: Data is aggregated by Alibaba Cloud service.</li>
     * <li><code>level</code>: Data is aggregated by alert level.</li>
     * <li><code>groupId</code>: Data is aggregated by application group.</li>
     * <li><code>contactGroup</code>: Data is aggregated by alert contact group.</li>
     * <li><code>product,metricName</code>: Data is aggregated by Alibaba Cloud service and metric.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>product</p>
     */
    @NameInMap("GroupBy")
    public String groupBy;

    /**
     * <p>The ID of the application group.</p>
     * 
     * <strong>example:</strong>
     * <p>7301****</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The time range for retrieving logs. Unit: minutes.</p>
     * 
     * <strong>example:</strong>
     * <p>360</p>
     */
    @NameInMap("LastMin")
    public String lastMin;

    /**
     * <p>The alert level and notification method. Valid values:</p>
     * <p>&lt;props=&quot;china&quot;&gt;- P2: phone call, text message, email, and DingTalk chatbot</p>
     * <p>&lt;props=&quot;china&quot;&gt;- P3: text message, email, and DingTalk chatbot</p>
     * <p>&lt;props=&quot;china&quot;&gt;- P4: email and DingTalk chatbot</p>
     * <p>&lt;props=&quot;china&quot;&gt;- OK: no alert</p>
     * <p>&lt;props=&quot;intl&quot;&gt;- P4: email and DingTalk chatbot</p>
     * <p>&lt;props=&quot;intl&quot;&gt;- OK: no alert</p>
     * <p>&lt;props=&quot;partner&quot;&gt;- P4: email and DingTalk chatbot</p>
     * <p>&lt;props=&quot;partner&quot;&gt;- OK: no alert</p>
     * 
     * <strong>example:</strong>
     * <p>P4</p>
     */
    @NameInMap("Level")
    public String level;

    /**
     * <p>The name of the metric.</p>
     * <blockquote>
     * <p>For more information about Alibaba Cloud service monitoring metrics, see <a href="https://help.aliyun.com/document_detail/163515.html">Alibaba Cloud service monitoring metrics</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>IntranetInRate</p>
     */
    @NameInMap("MetricName")
    public String metricName;

    /**
     * <p>The namespace of the Alibaba Cloud service.</p>
     * <blockquote>
     * <p>For more information about the namespaces of Alibaba Cloud service monitoring, see <a href="https://help.aliyun.com/document_detail/163515.html">Alibaba Cloud service monitoring metrics</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>acs_ecs_dashboard</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    /**
     * <p>The page number.</p>
     * <p>Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * <p>Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The abbreviation of the Alibaba Cloud service name.</p>
     * <p>For more information about how to obtain the abbreviation of the Alibaba Cloud service name, see <a href="https://help.aliyun.com/document_detail/114930.html">DescribeProductsOfActiveMetricRule</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS</p>
     */
    @NameInMap("Product")
    public String product;

    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the alert rule.</p>
     * <p>For more information about how to query the ID of an alert rule, see <a href="https://help.aliyun.com/document_detail/114941.html">DescribeMetricRuleList</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>bc369e8_30f87e517ed2fc****</p>
     */
    @NameInMap("RuleId")
    public String ruleId;

    /**
     * <p>The name of the alert rule.</p>
     * 
     * <strong>example:</strong>
     * <p>test123</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    /**
     * <p>The search keyword for querying the alert history.</p>
     * 
     * <strong>example:</strong>
     * <p>alert</p>
     */
    @NameInMap("SearchKey")
    public String searchKey;

    /**
     * <p>The alert status. Valid values:</p>
     * <ul>
     * <li>0: An alert is triggered or recovers to normal.</li>
     * <li>1: The alert is not in the effective period.</li>
     * <li>2: The mute period.</li>
     * <li>3: The host is restarting.</li>
     * <li>4: Do not send alerts.</li>
     * </ul>
     * <p>&lt;props=&quot;china&quot;&gt;When the alert status is 0, if the value of Level is P2, P3, or P4, an alert is triggered. If the value of Level is OK, the alert recovers to normal.
     * &lt;props=&quot;intl&quot;&gt;When the alert status is 0, if the value of Level is P4, an alert is triggered. If the value of Level is OK, the alert recovers to normal.
     * &lt;props=&quot;partner&quot;&gt;When the alert status is 0, if the value of Level is P4, an alert is triggered. If the value of Level is OK, the alert recovers to normal.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SendStatus")
    public String sendStatus;

    /**
     * <p>The type of the alert rule. Valid values:</p>
     * <ul>
     * <li>METRIC: A time series metric alert rule.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>METRIC</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <p>The start timestamp for querying the alert history.</p>
     * <p>Unit: milliseconds.</p>
     * <p>You can query only the alert history within the last year. If the query time range exceeds one year, the <code>AlertLogList</code> response parameter is empty.</p>
     * <blockquote>
     * <p>The interval between the start time (<code>StartTime</code>) and the end time (<code>EndTime</code>) must be less than or equal to 15 days. You must specify both parameters or neither. If you do not specify them, the alert history within the last 15 minutes is queried by default.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1609988009694</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static DescribeAlertLogListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAlertLogListRequest self = new DescribeAlertLogListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAlertLogListRequest setContactGroup(String contactGroup) {
        this.contactGroup = contactGroup;
        return this;
    }
    public String getContactGroup() {
        return this.contactGroup;
    }

    public DescribeAlertLogListRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeAlertLogListRequest setEventType(String eventType) {
        this.eventType = eventType;
        return this;
    }
    public String getEventType() {
        return this.eventType;
    }

    public DescribeAlertLogListRequest setGroupBy(String groupBy) {
        this.groupBy = groupBy;
        return this;
    }
    public String getGroupBy() {
        return this.groupBy;
    }

    public DescribeAlertLogListRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public DescribeAlertLogListRequest setLastMin(String lastMin) {
        this.lastMin = lastMin;
        return this;
    }
    public String getLastMin() {
        return this.lastMin;
    }

    public DescribeAlertLogListRequest setLevel(String level) {
        this.level = level;
        return this;
    }
    public String getLevel() {
        return this.level;
    }

    public DescribeAlertLogListRequest setMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }
    public String getMetricName() {
        return this.metricName;
    }

    public DescribeAlertLogListRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public DescribeAlertLogListRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeAlertLogListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeAlertLogListRequest setProduct(String product) {
        this.product = product;
        return this;
    }
    public String getProduct() {
        return this.product;
    }

    public DescribeAlertLogListRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeAlertLogListRequest setRuleId(String ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public String getRuleId() {
        return this.ruleId;
    }

    public DescribeAlertLogListRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public DescribeAlertLogListRequest setSearchKey(String searchKey) {
        this.searchKey = searchKey;
        return this;
    }
    public String getSearchKey() {
        return this.searchKey;
    }

    public DescribeAlertLogListRequest setSendStatus(String sendStatus) {
        this.sendStatus = sendStatus;
        return this;
    }
    public String getSendStatus() {
        return this.sendStatus;
    }

    public DescribeAlertLogListRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public DescribeAlertLogListRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
