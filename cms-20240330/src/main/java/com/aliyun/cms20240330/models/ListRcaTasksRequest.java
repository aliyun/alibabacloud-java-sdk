// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListRcaTasksRequest extends TeaModel {
    /**
     * <p>alertRuleId</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("alertRuleId")
    public String alertRuleId;

    /**
     * <p>incidentUuid</p>
     * 
     * <strong>example:</strong>
     * <p>incident-xxx</p>
     */
    @NameInMap("incidentUuid")
    public String incidentUuid;

    /**
     * <p>The maximum number of nodes to return per page when paging is used in a paged query. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The paging cursor used for a paged query by event or alert. You can omit this parameter for the first query. To query the next page, pass the nextToken value from the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>cmNhLXBhZ2UtMi1zYW1wbGU=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>taskId</p>
     * 
     * <strong>example:</strong>
     * <p>task-xxx</p>
     */
    @NameInMap("taskId")
    public String taskId;

    /**
     * <p>transId</p>
     * 
     * <strong>example:</strong>
     * <p>trans-xxx</p>
     */
    @NameInMap("transId")
    public String transId;

    /**
     * <p>The name of the workspace to which the tasks to query belong.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListRcaTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        ListRcaTasksRequest self = new ListRcaTasksRequest();
        return TeaModel.build(map, self);
    }

    public ListRcaTasksRequest setAlertRuleId(String alertRuleId) {
        this.alertRuleId = alertRuleId;
        return this;
    }
    public String getAlertRuleId() {
        return this.alertRuleId;
    }

    public ListRcaTasksRequest setIncidentUuid(String incidentUuid) {
        this.incidentUuid = incidentUuid;
        return this;
    }
    public String getIncidentUuid() {
        return this.incidentUuid;
    }

    public ListRcaTasksRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListRcaTasksRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListRcaTasksRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public ListRcaTasksRequest setTransId(String transId) {
        this.transId = transId;
        return this;
    }
    public String getTransId() {
        return this.transId;
    }

    public ListRcaTasksRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
