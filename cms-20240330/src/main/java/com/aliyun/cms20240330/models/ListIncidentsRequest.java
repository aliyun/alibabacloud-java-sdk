// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIncidentsRequest extends TeaModel {
    /**
     * <p>The array node index.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("arrayIndex")
    public String arrayIndex;

    /**
     * <p>The effective end time.</p>
     * 
     * <strong>example:</strong>
     * <p>1762949372000</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The maximum number of results to return for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>aW5jaWRlbnQtbmV4dC1wYWdlLTI=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The comparison operator that determines how to match tag values.</p>
     * 
     * <strong>example:</strong>
     * <p>lessThan</p>
     */
    @NameInMap("operator")
    public String operator;

    /**
     * <p>The memory owner.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("owner")
    public String owner;

    /**
     * <p>The account ID of the participant.</p>
     * 
     * <strong>example:</strong>
     * <p>user-contact-001</p>
     */
    @NameInMap("participant")
    public String participant;

    /**
     * <p>The backup plan ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1300000107</p>
     */
    @NameInMap("planId")
    public String planId;

    /**
     * <p>The UUID of the associated incident.</p>
     * 
     * <strong>example:</strong>
     * <p>The UUID of the target incident to disassociate.</p>
     */
    @NameInMap("relatedIncidentUuid")
    public String relatedIncidentUuid;

    /**
     * <p>The resource product, such as ECS.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS</p>
     */
    @NameInMap("resourceDomain")
    public String resourceDomain;

    /**
     * <p>The resource entity ID.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1234567890abcdef</p>
     */
    @NameInMap("resourceEntityId")
    public String resourceEntityId;

    /**
     * <p>The resource entity type.</p>
     * 
     * <strong>example:</strong>
     * <p>ACS::ECS::Instance</p>
     */
    @NameInMap("resourceEntityType")
    public String resourceEntityType;

    /**
     * <p>The list of resource properties.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;resourceDomain&quot;:&quot;ECS&quot;}]</p>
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
     * <p>The root cause category.</p>
     * 
     * <strong>example:</strong>
     * <p>CONFIGURATION_ERROR</p>
     */
    @NameInMap("rootCauseCategory")
    public String rootCauseCategory;

    /**
     * <p>The severity level.</p>
     * 
     * <strong>example:</strong>
     * <p>P1</p>
     */
    @NameInMap("severity")
    public String severity;

    /**
     * <p>The solution description.</p>
     * 
     * <strong>example:</strong>
     * <p>Normal operation is restored after restarting the service</p>
     */
    @NameInMap("solution")
    public String solution;

    /**
     * <p>The effective start time.</p>
     * 
     * <strong>example:</strong>
     * <p>1764296003000</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    /**
     * <p>The collector state.</p>
     * 
     * <strong>example:</strong>
     * <p>triggered</p>
     */
    @NameInMap("state")
    public String state;

    /**
     * <p>The tag array.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;key&quot;:&quot;biz_line&quot;,&quot;value&quot;:&quot;02 Cloud Payment Gateway&quot;}]</p>
     */
    @NameInMap("tags")
    public String tags;

    /**
     * <p>The text node index.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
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
     * <p>The workspace name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListIncidentsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentsRequest self = new ListIncidentsRequest();
        return TeaModel.build(map, self);
    }

    public ListIncidentsRequest setArrayIndex(String arrayIndex) {
        this.arrayIndex = arrayIndex;
        return this;
    }
    public String getArrayIndex() {
        return this.arrayIndex;
    }

    public ListIncidentsRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListIncidentsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIncidentsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIncidentsRequest setOperator(String operator) {
        this.operator = operator;
        return this;
    }
    public String getOperator() {
        return this.operator;
    }

    public ListIncidentsRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public ListIncidentsRequest setParticipant(String participant) {
        this.participant = participant;
        return this;
    }
    public String getParticipant() {
        return this.participant;
    }

    public ListIncidentsRequest setPlanId(String planId) {
        this.planId = planId;
        return this;
    }
    public String getPlanId() {
        return this.planId;
    }

    public ListIncidentsRequest setRelatedIncidentUuid(String relatedIncidentUuid) {
        this.relatedIncidentUuid = relatedIncidentUuid;
        return this;
    }
    public String getRelatedIncidentUuid() {
        return this.relatedIncidentUuid;
    }

    public ListIncidentsRequest setResourceDomain(String resourceDomain) {
        this.resourceDomain = resourceDomain;
        return this;
    }
    public String getResourceDomain() {
        return this.resourceDomain;
    }

    public ListIncidentsRequest setResourceEntityId(String resourceEntityId) {
        this.resourceEntityId = resourceEntityId;
        return this;
    }
    public String getResourceEntityId() {
        return this.resourceEntityId;
    }

    public ListIncidentsRequest setResourceEntityType(String resourceEntityType) {
        this.resourceEntityType = resourceEntityType;
        return this;
    }
    public String getResourceEntityType() {
        return this.resourceEntityType;
    }

    public ListIncidentsRequest setResourceProps(String resourceProps) {
        this.resourceProps = resourceProps;
        return this;
    }
    public String getResourceProps() {
        return this.resourceProps;
    }

    public ListIncidentsRequest setResourceTags(String resourceTags) {
        this.resourceTags = resourceTags;
        return this;
    }
    public String getResourceTags() {
        return this.resourceTags;
    }

    public ListIncidentsRequest setRootCauseCategory(String rootCauseCategory) {
        this.rootCauseCategory = rootCauseCategory;
        return this;
    }
    public String getRootCauseCategory() {
        return this.rootCauseCategory;
    }

    public ListIncidentsRequest setSeverity(String severity) {
        this.severity = severity;
        return this;
    }
    public String getSeverity() {
        return this.severity;
    }

    public ListIncidentsRequest setSolution(String solution) {
        this.solution = solution;
        return this;
    }
    public String getSolution() {
        return this.solution;
    }

    public ListIncidentsRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public ListIncidentsRequest setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public ListIncidentsRequest setTags(String tags) {
        this.tags = tags;
        return this;
    }
    public String getTags() {
        return this.tags;
    }

    public ListIncidentsRequest setTextIndex(String textIndex) {
        this.textIndex = textIndex;
        return this;
    }
    public String getTextIndex() {
        return this.textIndex;
    }

    public ListIncidentsRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public ListIncidentsRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
