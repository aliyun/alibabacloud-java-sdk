// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEvaluationTaskResponseBody extends TeaModel {
    /**
     * <p>The channel identifier of the evaluation task, which can be used to filter the evaluation task list.</p>
     * 
     * <strong>example:</strong>
     * <p>console</p>
     */
    @NameInMap("channel")
    public String channel;

    /**
     * <p>The configuration items of the evaluation task, returned as a map of configuration keys to string values.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;dataScope&quot;:&quot;trace&quot;}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, String> config;

    /**
     * <p>The creation time of the evaluation task, represented as a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1782816000</p>
     */
    @NameInMap("createdAt")
    public Integer createdAt;

    /**
     * <p>The conditions used to filter the data to be evaluated, returned as a JSON string.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;query&quot;:&quot;serviceName=&quot;checkout-service&quot;&quot;,&quot;maxRecords&quot;:10,&quot;samplingRate&quot;:100}</p>
     */
    @NameInMap("dataFilter")
    public String dataFilter;

    /**
     * <p>The data type processed by the evaluation task.</p>
     * 
     * <strong>example:</strong>
     * <p>trace</p>
     */
    @NameInMap("dataType")
    public String dataType;

    /**
     * <p>The description provided by the user for the evaluation task.</p>
     * 
     * <strong>example:</strong>
     * <p>Evaluate the accuracy and relevance of answers in customer service Q&amp;A</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The list of evaluators used by the task.</p>
     */
    @NameInMap("evaluators")
    public java.util.List<Evaluator> evaluators;

    /**
     * <p>The ID of the region where the evaluation task resides.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12A345B6-7890-412C-A123-45D678EF9A0B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The run strategies of the evaluation task, returned as a JSON string, which describes how the task continuously evaluates new data or retrospectively evaluates historical data.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;continuous&quot;:{&quot;enabled&quot;:true,&quot;intervalUnit&quot;:&quot;HOUR&quot;,&quot;intervalValue&quot;:1,&quot;dataDelayMinutes&quot;:5}}</p>
     */
    @NameInMap("runStrategies")
    public String runStrategies;

    /**
     * <p>The current execution status of the evaluation task.</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The tags of the evaluation task, returned as a map of tag keys to string values.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;env&quot;:&quot;test&quot;}</p>
     */
    @NameInMap("tags")
    public java.util.Map<String, String> tags;

    /**
     * <p>The ID of the evaluation task.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-task-27b495e163a80c2df7be4951638acdfb</p>
     */
    @NameInMap("taskId")
    public String taskId;

    /**
     * <p>The execution mode adopted by the evaluation task.</p>
     * 
     * <strong>example:</strong>
     * <p>batch</p>
     */
    @NameInMap("taskMode")
    public String taskMode;

    /**
     * <p>The name of the evaluation task.</p>
     * 
     * <strong>example:</strong>
     * <p>Customer service Q&amp;A quality evaluation</p>
     */
    @NameInMap("taskName")
    public String taskName;

    /**
     * <p>The time when the evaluation task was last modified, represented as a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1782816600</p>
     */
    @NameInMap("updatedAt")
    public Integer updatedAt;

    /**
     * <p>The name of the workspace to which the evaluation task belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>ai-evaluation-demo</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetEvaluationTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEvaluationTaskResponseBody self = new GetEvaluationTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEvaluationTaskResponseBody setChannel(String channel) {
        this.channel = channel;
        return this;
    }
    public String getChannel() {
        return this.channel;
    }

    public GetEvaluationTaskResponseBody setConfig(java.util.Map<String, String> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, String> getConfig() {
        return this.config;
    }

    public GetEvaluationTaskResponseBody setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Integer getCreatedAt() {
        return this.createdAt;
    }

    public GetEvaluationTaskResponseBody setDataFilter(String dataFilter) {
        this.dataFilter = dataFilter;
        return this;
    }
    public String getDataFilter() {
        return this.dataFilter;
    }

    public GetEvaluationTaskResponseBody setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }
    public String getDataType() {
        return this.dataType;
    }

    public GetEvaluationTaskResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetEvaluationTaskResponseBody setEvaluators(java.util.List<Evaluator> evaluators) {
        this.evaluators = evaluators;
        return this;
    }
    public java.util.List<Evaluator> getEvaluators() {
        return this.evaluators;
    }

    public GetEvaluationTaskResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetEvaluationTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetEvaluationTaskResponseBody setRunStrategies(String runStrategies) {
        this.runStrategies = runStrategies;
        return this;
    }
    public String getRunStrategies() {
        return this.runStrategies;
    }

    public GetEvaluationTaskResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetEvaluationTaskResponseBody setTags(java.util.Map<String, String> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.Map<String, String> getTags() {
        return this.tags;
    }

    public GetEvaluationTaskResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public GetEvaluationTaskResponseBody setTaskMode(String taskMode) {
        this.taskMode = taskMode;
        return this;
    }
    public String getTaskMode() {
        return this.taskMode;
    }

    public GetEvaluationTaskResponseBody setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

    public GetEvaluationTaskResponseBody setUpdatedAt(Integer updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Integer getUpdatedAt() {
        return this.updatedAt;
    }

    public GetEvaluationTaskResponseBody setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
