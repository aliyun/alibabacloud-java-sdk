// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIncidentEventsRequest extends TeaModel {
    /**
     * <p>The array index used for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("arrayIndex")
    public String arrayIndex;

    /**
     * <p>The dimension. Valid values: 1 (bill ID), 2 (order number), 3 (approval ticket), and 4 (invoice title).</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;API&quot;,&quot;ParentUid&quot;]</p>
     */
    @NameInMap("dimension")
    public String dimension;

    /**
     * <p>The end time of the query time range, inclusive. Use a UNIX timestamp in milliseconds. The maximum time span between the start time and end time is 30 days.</p>
     * 
     * <strong>example:</strong>
     * <p>1782950400000</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The field path.</p>
     * 
     * <strong>example:</strong>
     * <p>Region&quot;</p>
     */
    @NameInMap("groupBy")
    public String groupBy;

    /**
     * <p>The UUID of the associated incident used for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4-e5f6-7890-abcd-ef1234567890</p>
     */
    @NameInMap("incidentUuid")
    public String incidentUuid;

    /**
     * <p>Filters resources by labels. The available labels are described as follows:</p>
     * <ul>
     * <li>metricCategory: the description of the metric category.</li>
     * <li>alertEnable: specifies whether to enable alerting.</li>
     * <li>alertUnit: the recommended alert unit.</li>
     * <li>unitFactor: the unit conversion factor.</li>
     * <li>minAlertPeriod: the minimum alert period.</li>
     * <li>productCategory: the product category.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;name&quot;:&quot;productCategory&quot;,&quot;value&quot;:&quot;enhanced_nat_gateway&quot;}]</p>
     */
    @NameInMap("labels")
    public String labels;

    /**
     * <p>The maximum number of results to return. The maximum value is 200.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJjdXJzb3IiOjEwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The resource domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("resourceDomain")
    public String resourceDomain;

    /**
     * <p>The resource entity ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i-xxxxxxxxxxxx</p>
     */
    @NameInMap("resourceEntityId")
    public String resourceEntityId;

    /**
     * <p>The resource entity type.</p>
     * 
     * <strong>example:</strong>
     * <p>instance</p>
     */
    @NameInMap("resourceEntityType")
    public String resourceEntityType;

    /**
     * <p>The resource property conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("resourceProps")
    public String resourceProps;

    /**
     * <p>The resource tags.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;key&quot;:&quot;env&quot;,&quot;value&quot;:&quot;prod&quot;}]</p>
     */
    @NameInMap("resourceTags")
    public String resourceTags;

    /**
     * <p>The severity level.</p>
     * 
     * <strong>example:</strong>
     * <p>P1</p>
     */
    @NameInMap("severity")
    public String severity;

    /**
     * <p>The start time of the query time range, inclusive. Use a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1782864000000</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    /**
     * <p>Filters events by status. Valid values: <code>1</code> (alert event), <code>2</code> (one-time event), and <code>100</code> (alert recovery event).</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("status")
    public Integer status;

    /**
     * <p>The text index used for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>keyword</p>
     */
    @NameInMap("textIndex")
    public String textIndex;

    /**
     * <p>The session title.</p>
     * 
     * <strong>example:</strong>
     * <p>testLive</p>
     */
    @NameInMap("title")
    public String title;

    /**
     * <p>The workspace ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListIncidentEventsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentEventsRequest self = new ListIncidentEventsRequest();
        return TeaModel.build(map, self);
    }

    public ListIncidentEventsRequest setArrayIndex(String arrayIndex) {
        this.arrayIndex = arrayIndex;
        return this;
    }
    public String getArrayIndex() {
        return this.arrayIndex;
    }

    public ListIncidentEventsRequest setDimension(String dimension) {
        this.dimension = dimension;
        return this;
    }
    public String getDimension() {
        return this.dimension;
    }

    public ListIncidentEventsRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListIncidentEventsRequest setGroupBy(String groupBy) {
        this.groupBy = groupBy;
        return this;
    }
    public String getGroupBy() {
        return this.groupBy;
    }

    public ListIncidentEventsRequest setIncidentUuid(String incidentUuid) {
        this.incidentUuid = incidentUuid;
        return this;
    }
    public String getIncidentUuid() {
        return this.incidentUuid;
    }

    public ListIncidentEventsRequest setLabels(String labels) {
        this.labels = labels;
        return this;
    }
    public String getLabels() {
        return this.labels;
    }

    public ListIncidentEventsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIncidentEventsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIncidentEventsRequest setResourceDomain(String resourceDomain) {
        this.resourceDomain = resourceDomain;
        return this;
    }
    public String getResourceDomain() {
        return this.resourceDomain;
    }

    public ListIncidentEventsRequest setResourceEntityId(String resourceEntityId) {
        this.resourceEntityId = resourceEntityId;
        return this;
    }
    public String getResourceEntityId() {
        return this.resourceEntityId;
    }

    public ListIncidentEventsRequest setResourceEntityType(String resourceEntityType) {
        this.resourceEntityType = resourceEntityType;
        return this;
    }
    public String getResourceEntityType() {
        return this.resourceEntityType;
    }

    public ListIncidentEventsRequest setResourceProps(String resourceProps) {
        this.resourceProps = resourceProps;
        return this;
    }
    public String getResourceProps() {
        return this.resourceProps;
    }

    public ListIncidentEventsRequest setResourceTags(String resourceTags) {
        this.resourceTags = resourceTags;
        return this;
    }
    public String getResourceTags() {
        return this.resourceTags;
    }

    public ListIncidentEventsRequest setSeverity(String severity) {
        this.severity = severity;
        return this;
    }
    public String getSeverity() {
        return this.severity;
    }

    public ListIncidentEventsRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public ListIncidentEventsRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

    public ListIncidentEventsRequest setTextIndex(String textIndex) {
        this.textIndex = textIndex;
        return this;
    }
    public String getTextIndex() {
        return this.textIndex;
    }

    public ListIncidentEventsRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public ListIncidentEventsRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
