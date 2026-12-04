// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_aic20230930.models;

import com.aliyun.tea.*;

public class DescribeScheduledTaskExecutionsResponseBody extends TeaModel {
    /**
     * <p>The status code of the API operation.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The list of task execution records.</p>
     */
    @NameInMap("Executions")
    public java.util.List<DescribeScheduledTaskExecutionsResponseBodyExecutions> executions;

    /**
     * <p>The maximum number of entries read in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The message returned by the API operation.</p>
     * 
     * <strong>example:</strong>
     * <p>Success.</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The token for the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAAV3MpHK1AP0pfERHZN5pu6kU****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>9A51B1DF-96FF-3BCC-B08C-783161D3****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The number of entries returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeScheduledTaskExecutionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeScheduledTaskExecutionsResponseBody self = new DescribeScheduledTaskExecutionsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeScheduledTaskExecutionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeScheduledTaskExecutionsResponseBody setExecutions(java.util.List<DescribeScheduledTaskExecutionsResponseBodyExecutions> executions) {
        this.executions = executions;
        return this;
    }
    public java.util.List<DescribeScheduledTaskExecutionsResponseBodyExecutions> getExecutions() {
        return this.executions;
    }

    public DescribeScheduledTaskExecutionsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeScheduledTaskExecutionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeScheduledTaskExecutionsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeScheduledTaskExecutionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeScheduledTaskExecutionsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts extends TeaModel {
        /**
         * <p>The MIME type.</p>
         * 
         * <strong>example:</strong>
         * <p>image/png</p>
         */
        @NameInMap("ContentType")
        public String contentType;

        /**
         * <p>The presigned OSS download URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://bucket.oss-cn-hangzhou.aliyuncs.com/">https://bucket.oss-cn-hangzhou.aliyuncs.com/</a>...</p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        /**
         * <p>The name of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>screenshot.png</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The size of the file in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("Size")
        public Long size;

        /**
         * <p>The upload time in ISO-8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-05T10:00:00+08:00</p>
         */
        @NameInMap("UpdatedTime")
        public String updatedTime;

        public static DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts build(java.util.Map<String, ?> map) throws Exception {
            DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts self = new DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts();
            return TeaModel.build(map, self);
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts setUpdatedTime(String updatedTime) {
            this.updatedTime = updatedTime;
            return this;
        }
        public String getUpdatedTime() {
            return this.updatedTime;
        }

    }

    public static class DescribeScheduledTaskExecutionsResponseBodyExecutions extends TeaModel {
        /**
         * <p>The ID of the agent pinned for the current execution. This value is an empty string for historical records.</p>
         * 
         * <strong>example:</strong>
         * <p>ag-260612-001</p>
         */
        @NameInMap("AgentId")
        public String agentId;

        /**
         * <p>The number of task artifacts.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("ArtifactCount")
        public Integer artifactCount;

        /**
         * <p>The list of uploaded task artifacts.</p>
         */
        @NameInMap("Artifacts")
        public java.util.List<DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts> artifacts;

        /**
         * <p>The end time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-12T00:05:30</p>
         */
        @NameInMap("CompletedAt")
        public String completedAt;

        /**
         * <p>The configuration snapshot in JSON format.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;maxSteps&quot;:10}</p>
         */
        @NameInMap("ConfigSnapshot")
        public String configSnapshot;

        /**
         * <p>The execution duration in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>330000</p>
         */
        @NameInMap("DurationMs")
        public Long durationMs;

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>TaskTimeout</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>task timeout after 600s</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>acp-axxkuuxahbu1*****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The execution output in JSON format.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;result&quot;:&quot;ok&quot;}</p>
         */
        @NameInMap("Output")
        public String output;

        /**
         * <p>The ID of the scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>sch-260705-agb*****</p>
         */
        @NameInMap("ScheduledId")
        public String scheduledId;

        /**
         * <p>The ID of the session. Multiple executions within the same session share the context.</p>
         * 
         * <strong>example:</strong>
         * <p>ses-260612-001</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>The start time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-12T00:00:00</p>
         */
        @NameInMap("StartedAt")
        public String startedAt;

        /**
         * <p>The execution status.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The task digest.</p>
         * 
         * <strong>example:</strong>
         * <p>Open the album and delete two screenshots</p>
         */
        @NameInMap("TaskDigest")
        public String taskDigest;

        /**
         * <p>The ID of the scheduled task execution record.</p>
         * 
         * <strong>example:</strong>
         * <p>t-260703-gby*****</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        public static DescribeScheduledTaskExecutionsResponseBodyExecutions build(java.util.Map<String, ?> map) throws Exception {
            DescribeScheduledTaskExecutionsResponseBodyExecutions self = new DescribeScheduledTaskExecutionsResponseBodyExecutions();
            return TeaModel.build(map, self);
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setArtifactCount(Integer artifactCount) {
            this.artifactCount = artifactCount;
            return this;
        }
        public Integer getArtifactCount() {
            return this.artifactCount;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setArtifacts(java.util.List<DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts> artifacts) {
            this.artifacts = artifacts;
            return this;
        }
        public java.util.List<DescribeScheduledTaskExecutionsResponseBodyExecutionsArtifacts> getArtifacts() {
            return this.artifacts;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setCompletedAt(String completedAt) {
            this.completedAt = completedAt;
            return this;
        }
        public String getCompletedAt() {
            return this.completedAt;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setConfigSnapshot(String configSnapshot) {
            this.configSnapshot = configSnapshot;
            return this;
        }
        public String getConfigSnapshot() {
            return this.configSnapshot;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setDurationMs(Long durationMs) {
            this.durationMs = durationMs;
            return this;
        }
        public Long getDurationMs() {
            return this.durationMs;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setOutput(String output) {
            this.output = output;
            return this;
        }
        public String getOutput() {
            return this.output;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setScheduledId(String scheduledId) {
            this.scheduledId = scheduledId;
            return this;
        }
        public String getScheduledId() {
            return this.scheduledId;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setStartedAt(String startedAt) {
            this.startedAt = startedAt;
            return this;
        }
        public String getStartedAt() {
            return this.startedAt;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setTaskDigest(String taskDigest) {
            this.taskDigest = taskDigest;
            return this;
        }
        public String getTaskDigest() {
            return this.taskDigest;
        }

        public DescribeScheduledTaskExecutionsResponseBodyExecutions setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

}
