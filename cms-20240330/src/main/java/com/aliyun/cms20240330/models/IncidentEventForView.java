// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class IncidentEventForView extends TeaModel {
    /**
     * <p>The UNIX timestamp of the automatic recovery.</p>
     */
    @NameInMap("autoRecoverTime")
    public Long autoRecoverTime;

    /**
     * <p>The details of the event.</p>
     */
    @NameInMap("content")
    public CmsEventForView content;

    /**
     * <p>The number of times the event was triggered.</p>
     */
    @NameInMap("count")
    public Integer count;

    /**
     * <p>The dimension information of the event.</p>
     */
    @NameInMap("dimension")
    public java.util.Map<String, ?> dimension;

    /**
     * <p>The information about the associated resource.</p>
     */
    @NameInMap("eventResource")
    public EventResourceForIncidentView eventResource;

    /**
     * <p>The criteria for grouping.</p>
     */
    @NameInMap("groupBy")
    public java.util.Map<String, ?> groupBy;

    /**
     * <p>The unique ID of the event.</p>
     */
    @NameInMap("incidentEventUuid")
    public String incidentEventUuid;

    /**
     * <p>The unique ID of the incident to which the event belongs.</p>
     */
    @NameInMap("incidentUuid")
    public String incidentUuid;

    /**
     * <p>The key-value pairs of custom tags.</p>
     */
    @NameInMap("labels")
    public java.util.Map<String, ?> labels;

    /**
     * <p>The UNIX timestamp of the last occurrence.</p>
     */
    @NameInMap("lastTime")
    public Long lastTime;

    /**
     * <p>The UNIX timestamp of the recovery.</p>
     */
    @NameInMap("recoverTime")
    public Long recoverTime;

    /**
     * <p>The list of search index fields.</p>
     */
    @NameInMap("searchIndex")
    public java.util.List<String> searchIndex;

    /**
     * <p>The severity level of the event.</p>
     */
    @NameInMap("severity")
    public String severity;

    /**
     * <p>The statistics on the number of events for each severity level.</p>
     */
    @NameInMap("severityCountMap")
    public java.util.Map<String, ?> severityCountMap;

    /**
     * <p>The current status code of the event.</p>
     */
    @NameInMap("state")
    public Integer state;

    /**
     * <p>The text index field.</p>
     */
    @NameInMap("textIndex")
    public String textIndex;

    /**
     * <p>The UNIX timestamp when the event occurred.</p>
     */
    @NameInMap("time")
    public Long time;

    /**
     * <p>The title of the event.</p>
     */
    @NameInMap("title")
    public String title;

    /**
     * <p>The ID of the user who created or triggered the event.</p>
     */
    @NameInMap("userId")
    public String userId;

    /**
     * <p>The name of the workspace.</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static IncidentEventForView build(java.util.Map<String, ?> map) throws Exception {
        IncidentEventForView self = new IncidentEventForView();
        return TeaModel.build(map, self);
    }

    public IncidentEventForView setAutoRecoverTime(Long autoRecoverTime) {
        this.autoRecoverTime = autoRecoverTime;
        return this;
    }
    public Long getAutoRecoverTime() {
        return this.autoRecoverTime;
    }

    public IncidentEventForView setContent(CmsEventForView content) {
        this.content = content;
        return this;
    }
    public CmsEventForView getContent() {
        return this.content;
    }

    public IncidentEventForView setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public IncidentEventForView setDimension(java.util.Map<String, ?> dimension) {
        this.dimension = dimension;
        return this;
    }
    public java.util.Map<String, ?> getDimension() {
        return this.dimension;
    }

    public IncidentEventForView setEventResource(EventResourceForIncidentView eventResource) {
        this.eventResource = eventResource;
        return this;
    }
    public EventResourceForIncidentView getEventResource() {
        return this.eventResource;
    }

    public IncidentEventForView setGroupBy(java.util.Map<String, ?> groupBy) {
        this.groupBy = groupBy;
        return this;
    }
    public java.util.Map<String, ?> getGroupBy() {
        return this.groupBy;
    }

    public IncidentEventForView setIncidentEventUuid(String incidentEventUuid) {
        this.incidentEventUuid = incidentEventUuid;
        return this;
    }
    public String getIncidentEventUuid() {
        return this.incidentEventUuid;
    }

    public IncidentEventForView setIncidentUuid(String incidentUuid) {
        this.incidentUuid = incidentUuid;
        return this;
    }
    public String getIncidentUuid() {
        return this.incidentUuid;
    }

    public IncidentEventForView setLabels(java.util.Map<String, ?> labels) {
        this.labels = labels;
        return this;
    }
    public java.util.Map<String, ?> getLabels() {
        return this.labels;
    }

    public IncidentEventForView setLastTime(Long lastTime) {
        this.lastTime = lastTime;
        return this;
    }
    public Long getLastTime() {
        return this.lastTime;
    }

    public IncidentEventForView setRecoverTime(Long recoverTime) {
        this.recoverTime = recoverTime;
        return this;
    }
    public Long getRecoverTime() {
        return this.recoverTime;
    }

    public IncidentEventForView setSearchIndex(java.util.List<String> searchIndex) {
        this.searchIndex = searchIndex;
        return this;
    }
    public java.util.List<String> getSearchIndex() {
        return this.searchIndex;
    }

    public IncidentEventForView setSeverity(String severity) {
        this.severity = severity;
        return this;
    }
    public String getSeverity() {
        return this.severity;
    }

    public IncidentEventForView setSeverityCountMap(java.util.Map<String, ?> severityCountMap) {
        this.severityCountMap = severityCountMap;
        return this;
    }
    public java.util.Map<String, ?> getSeverityCountMap() {
        return this.severityCountMap;
    }

    public IncidentEventForView setState(Integer state) {
        this.state = state;
        return this;
    }
    public Integer getState() {
        return this.state;
    }

    public IncidentEventForView setTextIndex(String textIndex) {
        this.textIndex = textIndex;
        return this;
    }
    public String getTextIndex() {
        return this.textIndex;
    }

    public IncidentEventForView setTime(Long time) {
        this.time = time;
        return this;
    }
    public Long getTime() {
        return this.time;
    }

    public IncidentEventForView setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public IncidentEventForView setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public IncidentEventForView setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
