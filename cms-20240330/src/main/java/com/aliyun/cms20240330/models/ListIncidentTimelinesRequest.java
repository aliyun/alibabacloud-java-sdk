// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIncidentTimelinesRequest extends TeaModel {
    /**
     * <p>Filters the timeline by the change type. Valid values:</p>
     * <ul>
     * <li>IncidentCreation: Creates an incident.</li>
     * <li>EventAssociation: Associates an event.</li>
     * <li>IncidentAcknowledgement: Acknowledges an incident.</li>
     * <li>IncidentResolution: Resolves an incident.</li>
     * <li>IncidentEscalation: Escalates an incident.</li>
     * <li>NotificationSuppression: Suppresses notifications.</li>
     * <li>IncidentReassignment: Reassigns the handler of an incident.</li>
     * <li>NoteCreation: Adds a note.</li>
     * <li>SeverityChange: Changes the severity level.</li>
     * <li>IncidentReopen: Reopens an incident.</li>
     * <li>IncidentClosure: Closes an incident.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NotificationSuppression</p>
     */
    @NameInMap("changeType")
    public String changeType;

    /**
     * <p>The end time of the query time range. The time is a UNIX timestamp in milliseconds and is inclusive. If you omit this parameter, the current server time is used. The maximum query time span is 30 days.</p>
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
     * <p>The pagination token. You can omit this parameter when you query the first page. To query the next page, pass the nextToken value from the previous response.</p>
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
     * <p>The start time of the query time range. The time is a UNIX timestamp in milliseconds and is inclusive. If you omit this parameter, the start time is 30 days before the end time.</p>
     * 
     * <strong>example:</strong>
     * <p>1784625093000</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    /**
     * <p>Filters the timeline by the title of the record. Specify the text included in the title.</p>
     * 
     * <strong>example:</strong>
     * <p>testLive</p>
     */
    @NameInMap("title")
    public String title;

    /**
     * <p>Filters the timeline by the operation source. A value of sys indicates a system operation, and a value of user indicates a user operation.</p>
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
