// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListPipelineRunsResponseBody extends TeaModel {
    /**
     * <p>The maximum number of entries per page specified in the request. This is an echoed value.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page. An empty string indicates that the current page is the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>MTIzNDU2Nzg5MA==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID, which is used to locate the request during troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-3D4E-5F6G-7H8I9J0K1L2M</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of runs.</p>
     */
    @NameInMap("runs")
    public java.util.List<ListPipelineRunsResponseBodyRuns> runs;

    /**
     * <p>The total number of pipeline runs that meet the filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListPipelineRunsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPipelineRunsResponseBody self = new ListPipelineRunsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPipelineRunsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListPipelineRunsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListPipelineRunsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListPipelineRunsResponseBody setRuns(java.util.List<ListPipelineRunsResponseBodyRuns> runs) {
        this.runs = runs;
        return this;
    }
    public java.util.List<ListPipelineRunsResponseBodyRuns> getRuns() {
        return this.runs;
    }

    public ListPipelineRunsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListPipelineRunsResponseBodyRuns extends TeaModel {
        /**
         * <p>The name of the AgentSpace where the run is located.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-space</p>
         */
        @NameInMap("agentSpaceName")
        public String agentSpaceName;

        /**
         * <p>The current number of retries.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("attempt")
        public Integer attempt;

        /**
         * <p>The semantic error code.</p>
         * 
         * <strong>example:</strong>
         * <p>ExpressionEvaluationError</p>
         */
        @NameInMap("errorCode")
        public String errorCode;

        /**
         * <p>The error message. When an OSS import fails or partially succeeds, this field may contain a failure summary and up to three examples, including the package root or object path and the cause.</p>
         * 
         * <strong>example:</strong>
         * <p>Failed to evaluate filter expression in node &quot;node-1&quot;: column &quot;score&quot; does not exist.</p>
         */
        @NameInMap("errorMessage")
        public String errorMessage;

        /**
         * <p>The finish time in ISO 8601 UTC format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ss.SSSZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:10.000Z</p>
         */
        @NameInMap("finishTime")
        public String finishTime;

        /**
         * <p>The start time of the data window in UNIX seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735660800</p>
         */
        @NameInMap("fromTime")
        public Long fromTime;

        /**
         * <p>The maximum number of retries.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("maxAttempts")
        public Integer maxAttempts;

        /**
         * <p>The next retry time in ISO 8601 UTC format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ss.SSSZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:01:00.000Z</p>
         */
        @NameInMap("nextRetryTime")
        public String nextRetryTime;

        /**
         * <p>The name of the pipeline.</p>
         * 
         * <strong>example:</strong>
         * <p>my-pipeline</p>
         */
        @NameInMap("pipelineName")
        public String pipelineName;

        /**
         * <p>Run Id</p>
         * 
         * <strong>example:</strong>
         * <p>run-20260101-0001</p>
         */
        @NameInMap("runId")
        public String runId;

        /**
         * <p>The execution start time in ISO 8601 UTC format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ss.SSSZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:01.000Z</p>
         */
        @NameInMap("startTime")
        public String startTime;

        /**
         * <p>The run statistics, including processedRows (processed rows), processedBytes (processed bytes), outputRows (output rows), outputBytes (output bytes), elapsedMs (elapsed milliseconds), cpuSec (CPU seconds), cpuCores (CPU cores), and tokenCount (consumed tokens).</p>
         * <p>For OSS import row-level billing, <code>work_total</code> (billed), <code>work_success</code> (successful), <code>work_failed</code> (failed), and <code>work_skipped</code> (skipped) are used. Package-level failures are billed separately. <code>work_failed</code> can be <code>0</code> only when there are package-level failures.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;processedRows&quot;:1000,&quot;elapsedMs&quot;:2500}</p>
         */
        @NameInMap("stats")
        public java.util.Map<String, ?> stats;

        /**
         * <p>The run status. Valid values: Pending, Running, Succeeded, Failed, and Cancelled.</p>
         * 
         * <strong>example:</strong>
         * <p>Succeeded</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The frozen task version number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("taskVersion")
        public Integer taskVersion;

        /**
         * <p>The end time of the data window in UNIX seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735747200</p>
         */
        @NameInMap("toTime")
        public Long toTime;

        /**
         * <p>The total number of input records.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("totalCount")
        public Long totalCount;

        /**
         * <p>The trigger time in ISO 8601 UTC format.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ss.SSSZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:00.000Z</p>
         */
        @NameInMap("triggerTime")
        public String triggerTime;

        /**
         * <p>The trigger type. Valid values: Scheduled, Manual, and RunOnce.</p>
         * 
         * <strong>example:</strong>
         * <p>Scheduled</p>
         */
        @NameInMap("triggerType")
        public String triggerType;

        public static ListPipelineRunsResponseBodyRuns build(java.util.Map<String, ?> map) throws Exception {
            ListPipelineRunsResponseBodyRuns self = new ListPipelineRunsResponseBodyRuns();
            return TeaModel.build(map, self);
        }

        public ListPipelineRunsResponseBodyRuns setAgentSpaceName(String agentSpaceName) {
            this.agentSpaceName = agentSpaceName;
            return this;
        }
        public String getAgentSpaceName() {
            return this.agentSpaceName;
        }

        public ListPipelineRunsResponseBodyRuns setAttempt(Integer attempt) {
            this.attempt = attempt;
            return this;
        }
        public Integer getAttempt() {
            return this.attempt;
        }

        public ListPipelineRunsResponseBodyRuns setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public ListPipelineRunsResponseBodyRuns setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListPipelineRunsResponseBodyRuns setFinishTime(String finishTime) {
            this.finishTime = finishTime;
            return this;
        }
        public String getFinishTime() {
            return this.finishTime;
        }

        public ListPipelineRunsResponseBodyRuns setFromTime(Long fromTime) {
            this.fromTime = fromTime;
            return this;
        }
        public Long getFromTime() {
            return this.fromTime;
        }

        public ListPipelineRunsResponseBodyRuns setMaxAttempts(Integer maxAttempts) {
            this.maxAttempts = maxAttempts;
            return this;
        }
        public Integer getMaxAttempts() {
            return this.maxAttempts;
        }

        public ListPipelineRunsResponseBodyRuns setNextRetryTime(String nextRetryTime) {
            this.nextRetryTime = nextRetryTime;
            return this;
        }
        public String getNextRetryTime() {
            return this.nextRetryTime;
        }

        public ListPipelineRunsResponseBodyRuns setPipelineName(String pipelineName) {
            this.pipelineName = pipelineName;
            return this;
        }
        public String getPipelineName() {
            return this.pipelineName;
        }

        public ListPipelineRunsResponseBodyRuns setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public ListPipelineRunsResponseBodyRuns setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public ListPipelineRunsResponseBodyRuns setStats(java.util.Map<String, ?> stats) {
            this.stats = stats;
            return this;
        }
        public java.util.Map<String, ?> getStats() {
            return this.stats;
        }

        public ListPipelineRunsResponseBodyRuns setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListPipelineRunsResponseBodyRuns setTaskVersion(Integer taskVersion) {
            this.taskVersion = taskVersion;
            return this;
        }
        public Integer getTaskVersion() {
            return this.taskVersion;
        }

        public ListPipelineRunsResponseBodyRuns setToTime(Long toTime) {
            this.toTime = toTime;
            return this;
        }
        public Long getToTime() {
            return this.toTime;
        }

        public ListPipelineRunsResponseBodyRuns setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

        public ListPipelineRunsResponseBodyRuns setTriggerTime(String triggerTime) {
            this.triggerTime = triggerTime;
            return this;
        }
        public String getTriggerTime() {
            return this.triggerTime;
        }

        public ListPipelineRunsResponseBodyRuns setTriggerType(String triggerType) {
            this.triggerType = triggerType;
            return this;
        }
        public String getTriggerType() {
            return this.triggerType;
        }

    }

}
