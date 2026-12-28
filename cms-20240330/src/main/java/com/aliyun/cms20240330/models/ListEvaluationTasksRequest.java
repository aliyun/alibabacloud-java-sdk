// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEvaluationTasksRequest extends TeaModel {
    /**
     * <p>The channel parameter used when querying evaluation tasks, passed as a string.</p>
     * 
     * <strong>example:</strong>
     * <p>console</p>
     */
    @NameInMap("channel")
    public String channel;

    /**
     * <p>The data source type used to filter evaluation tasks, such as application call traces.</p>
     * 
     * <strong>example:</strong>
     * <p>trace</p>
     */
    @NameInMap("dataType")
    public String dataType;

    /**
     * <p>The maximum number of evaluation tasks to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token returned in the previous response to query the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJsYXN0SWQiOjEwMCwib2Zmc2V0IjoxMH0=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The current status used to filter evaluation tasks, such as running.</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The tags used to filter evaluation tasks. Passed as a string, with the example using JSON object text. URL encoding is handled by the client when required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;env&quot;:&quot;test&quot;}</p>
     */
    @NameInMap("tags")
    public String tags;

    /**
     * <p>The execution mode used to filter evaluation tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>batch</p>
     */
    @NameInMap("taskMode")
    public String taskMode;

    /**
     * <p>The task name used to filter evaluation tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>trace_quality_eval</p>
     */
    @NameInMap("taskName")
    public String taskName;

    /**
     * <p>The name of the workspace to which the evaluation tasks to be queried belong.</p>
     * 
     * <strong>example:</strong>
     * <p>eval-demo</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListEvaluationTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEvaluationTasksRequest self = new ListEvaluationTasksRequest();
        return TeaModel.build(map, self);
    }

    public ListEvaluationTasksRequest setChannel(String channel) {
        this.channel = channel;
        return this;
    }
    public String getChannel() {
        return this.channel;
    }

    public ListEvaluationTasksRequest setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }
    public String getDataType() {
        return this.dataType;
    }

    public ListEvaluationTasksRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEvaluationTasksRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEvaluationTasksRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListEvaluationTasksRequest setTags(String tags) {
        this.tags = tags;
        return this;
    }
    public String getTags() {
        return this.tags;
    }

    public ListEvaluationTasksRequest setTaskMode(String taskMode) {
        this.taskMode = taskMode;
        return this;
    }
    public String getTaskMode() {
        return this.taskMode;
    }

    public ListEvaluationTasksRequest setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

    public ListEvaluationTasksRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
