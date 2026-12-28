// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIncidentTimelinesRequest extends TeaModel {
    /**
     * <p>Filters the incident timeline records by change type. Valid values:</p>
     * <ul>
     * <li>IncidentCreation: incident creation</li>
     * <li>EventAssociation: event association</li>
     * <li>IncidentAcknowledgement: incident acknowledgement</li>
     * <li>IncidentResolution: incident resolution</li>
     * <li>IncidentEscalation: incident escalation</li>
     * <li>NotificationSuppression: notification suppression</li>
     * <li>IncidentReassignment: incident reassignment</li>
     * <li>NoteCreation: note creation</li>
     * <li>SeverityChange: severity change</li>
     * <li>IncidentReopen: incident reopening</li>
     * <li>IncidentClosure: incident closure</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NotificationSuppression</p>
     */
    @NameInMap("changeType")
    public String changeType;

    /**
     * <p>The end time of the query time range. Use a millisecond-level UNIX timestamp. The end time is inclusive. If this parameter is omitted, the current server time is used. The maximum query time span is 30 days.</p>
     * 
     * <strong>example:</strong>
     * <p>1784628693000</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The unique UUID of the incident.</p>
     * 
     * <strong>example:</strong>
     * <p>incident-uuid-001</p>
     */
    @NameInMap("incidentUuid")
    public String incidentUuid;

    /**
     * <p>The maximum number of results to return.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. This parameter is optional when you query the first page. To query the next page, pass the nextToken value from the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>dGltZWxpbmUtcGFnZS1leGFtcGxl</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Filters the timeline by the contact ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>contact-123</p>
     */
    @NameInMap("operator")
    public String operator;

    /**
     * <p>The start time of the query time range. Use a millisecond-level UNIX timestamp. The start time is inclusive. If this parameter is omitted, the time 30 days before the end time is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1784625093000</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    /**
     * <p>Filters the timeline records by title. Specify the text contained in the title.</p>
     * 
     * <strong>example:</strong>
     * <p>testLive</p>
     */
    @NameInMap("title")
    public String title;

    /**
     * <p>Filters the incident timeline by operation source. sys indicates system operations, and user indicates user operations.</p>
     * 
     * <strong>example:</strong>
     * <p>sys</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>The workspace ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-xxxx-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListIncidentTimelinesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentTimelinesRequest self = new ListIncidentTimelinesRequest();
        return TeaModel.build(map, self);
    }

    public ListIncidentTimelinesRequest setChangeType(String changeType) {
        this.changeType = changeType;
        return this;
    }
    public String getChangeType() {
        return this.changeType;
    }

    public ListIncidentTimelinesRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListIncidentTimelinesRequest setIncidentUuid(String incidentUuid) {
        this.incidentUuid = incidentUuid;
        return this;
    }
    public String getIncidentUuid() {
        return this.incidentUuid;
    }

    public ListIncidentTimelinesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIncidentTimelinesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIncidentTimelinesRequest setOperator(String operator) {
        this.operator = operator;
        return this;
    }
    public String getOperator() {
        return this.operator;
    }

    public ListIncidentTimelinesRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public ListIncidentTimelinesRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public ListIncidentTimelinesRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public ListIncidentTimelinesRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
