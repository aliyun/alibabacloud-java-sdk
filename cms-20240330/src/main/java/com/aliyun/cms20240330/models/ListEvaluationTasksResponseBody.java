// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEvaluationTasksResponseBody extends TeaModel {
    /**
     * <p>The list of evaluation tasks returned in this query. Each element contains information such as the task ID, name, and status.</p>
     */
    @NameInMap("evaluationTasks")
    public java.util.List<ListEvaluationTasksResponseBodyEvaluationTasks> evaluationTasks;

    /**
     * <p>The maximum number of tasks per page in this paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token returned in this query for the next paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJsYXN0SWQiOjEwMSwib2Zmc2V0IjoyMH0=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12A345B6-7890-412C-A123-45D678EF9A0B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of evaluation tasks that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>25</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListEvaluationTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEvaluationTasksResponseBody self = new ListEvaluationTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEvaluationTasksResponseBody setEvaluationTasks(java.util.List<ListEvaluationTasksResponseBodyEvaluationTasks> evaluationTasks) {
        this.evaluationTasks = evaluationTasks;
        return this;
    }
    public java.util.List<ListEvaluationTasksResponseBodyEvaluationTasks> getEvaluationTasks() {
        return this.evaluationTasks;
    }

    public ListEvaluationTasksResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEvaluationTasksResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEvaluationTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListEvaluationTasksResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListEvaluationTasksResponseBodyEvaluationTasks extends TeaModel {
        /**
         * <p>The data source and execution configurations of the evaluation task. The key is the configuration item name, and the value is a string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;dataScope&quot;:&quot;trace&quot;}</p>
         */
        @NameInMap("config")
        public java.util.Map<String, String> config;

        /**
         * <p>The creation time of the evaluation task, as a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1782816000</p>
         */
        @NameInMap("createdAt")
        public Integer createdAt;

        /**
         * <p>The data source type of the evaluation task, such as application call traces.</p>
         * 
         * <strong>example:</strong>
         * <p>trace</p>
         */
        @NameInMap("dataType")
        public String dataType;

        /**
         * <p>The description of the purpose or content of the evaluation task.</p>
         * 
         * <strong>example:</strong>
         * <p>Evaluate the response quality of the conversation trace</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The summary of the evaluator configurations selected for the evaluation task, returned as a JSON array string.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;name&quot;:&quot;answer_quality&quot;}]</p>
         */
        @NameInMap("evaluators")
        public String evaluators;

        /**
         * <p>The run strategy configurations of the evaluation task, returned as a JSON string. Run strategies are used to specify execution methods such as continuous evaluation or historical data evaluation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;continuous&quot;:{&quot;enabled&quot;:true,&quot;intervalUnit&quot;:&quot;HOUR&quot;,&quot;intervalValue&quot;:1,&quot;dataDelayMinutes&quot;:5}}</p>
         */
        @NameInMap("runStrategies")
        public String runStrategies;

        /**
         * <p>The current status of the evaluation task, such as running or completed.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The tag key-value pairs of the evaluation task. The key is the tag name, and the value is a string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;env&quot;:&quot;test&quot;}</p>
         */
        @NameInMap("tags")
        public java.util.Map<String, String> tags;

        /**
         * <p>The unique identifier of the evaluation task.</p>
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
         * <p>trace_quality_eval</p>
         */
        @NameInMap("taskName")
        public String taskName;

        /**
         * <p>The time when the evaluation task was last updated, as a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1782816600</p>
         */
        @NameInMap("updatedAt")
        public Integer updatedAt;

        public static ListEvaluationTasksResponseBodyEvaluationTasks build(java.util.Map<String, ?> map) throws Exception {
            ListEvaluationTasksResponseBodyEvaluationTasks self = new ListEvaluationTasksResponseBodyEvaluationTasks();
            return TeaModel.build(map, self);
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setConfig(java.util.Map<String, String> config) {
            this.config = config;
            return this;
        }
        public java.util.Map<String, String> getConfig() {
            return this.config;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setCreatedAt(Integer createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public Integer getCreatedAt() {
            return this.createdAt;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setEvaluators(String evaluators) {
            this.evaluators = evaluators;
            return this;
        }
        public String getEvaluators() {
            return this.evaluators;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setRunStrategies(String runStrategies) {
            this.runStrategies = runStrategies;
            return this;
        }
        public String getRunStrategies() {
            return this.runStrategies;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setTags(java.util.Map<String, String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.Map<String, String> getTags() {
            return this.tags;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setTaskMode(String taskMode) {
            this.taskMode = taskMode;
            return this;
        }
        public String getTaskMode() {
            return this.taskMode;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

        public ListEvaluationTasksResponseBodyEvaluationTasks setUpdatedAt(Integer updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public Integer getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
