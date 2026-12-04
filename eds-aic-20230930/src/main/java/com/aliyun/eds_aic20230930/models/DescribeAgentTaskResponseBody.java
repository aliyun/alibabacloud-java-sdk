// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_aic20230930.models;

import com.aliyun.tea.*;

public class DescribeAgentTaskResponseBody extends TeaModel {
    /**
     * <p>The API status code.</p>
     * 
     * <strong>example:</strong>
     * <p>For example, &quot;200&quot; indicates success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The number of tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Count")
    public Integer count;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>Success.</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>310A783E-CC46-5452-A8A3-71AE5DB5****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of tasks.</p>
     */
    @NameInMap("Tasks")
    public java.util.List<DescribeAgentTaskResponseBodyTasks> tasks;

    public static DescribeAgentTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAgentTaskResponseBody self = new DescribeAgentTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAgentTaskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeAgentTaskResponseBody setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public DescribeAgentTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeAgentTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeAgentTaskResponseBody setTasks(java.util.List<DescribeAgentTaskResponseBodyTasks> tasks) {
        this.tasks = tasks;
        return this;
    }
    public java.util.List<DescribeAgentTaskResponseBodyTasks> getTasks() {
        return this.tasks;
    }

    public static class DescribeAgentTaskResponseBodyTasksArtifacts extends TeaModel {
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
         * <p>The size of the file, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("Size")
        public Long size;

        /**
         * <p>The time when the artifact was uploaded, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-05T10:00:00+08:00</p>
         */
        @NameInMap("UpdatedTime")
        public String updatedTime;

        public static DescribeAgentTaskResponseBodyTasksArtifacts build(java.util.Map<String, ?> map) throws Exception {
            DescribeAgentTaskResponseBodyTasksArtifacts self = new DescribeAgentTaskResponseBodyTasksArtifacts();
            return TeaModel.build(map, self);
        }

        public DescribeAgentTaskResponseBodyTasksArtifacts setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public DescribeAgentTaskResponseBodyTasksArtifacts setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public DescribeAgentTaskResponseBodyTasksArtifacts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeAgentTaskResponseBodyTasksArtifacts setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public DescribeAgentTaskResponseBodyTasksArtifacts setUpdatedTime(String updatedTime) {
            this.updatedTime = updatedTime;
            return this;
        }
        public String getUpdatedTime() {
            return this.updatedTime;
        }

    }

    public static class DescribeAgentTaskResponseBodyTasks extends TeaModel {
        /**
         * <p>The ID of the custom agent bound to the task. An empty string is returned if no binding record exists for existing tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>agt-0hbe4n5gm9uc*****</p>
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
        public java.util.List<DescribeAgentTaskResponseBodyTasksArtifacts> artifacts;

        /**
         * <p>The current status of the task. Valid values:</p>
         * <ul>
         * <li><p>PENDING: The task is being created.</p>
         * </li>
         * <li><p>RUNNING: The task is running.</p>
         * </li>
         * <li><p>COMPLETED: The task is completed.</p>
         * </li>
         * <li><p>FAILED: The task failed.</p>
         * </li>
         * <li><p>TIMEOUT: The task execution timed out.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        @NameInMap("CurrentStatus")
        public String currentStatus;

        /**
         * <p>The source of the digest. Valid values:</p>
         * <ul>
         * <li><p>PROMPT_AUTO: Automatically generated.</p>
         * </li>
         * <li><p>RESULT_AUTO: Refined from the result.</p>
         * </li>
         * <li><p>USER: Edited by the user.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PROMPT_AUTO</p>
         */
        @NameInMap("DigestSource")
        public String digestSource;

        /**
         * <p>The ID of the mobile node.</p>
         * 
         * <strong>example:</strong>
         * <p>acp-anzzuho371azi44xr</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The reason for the task status.</p>
         * 
         * <strong>example:</strong>
         * <p>The task is completed</p>
         */
        @NameInMap("Reason")
        public String reason;

        /**
         * <p>The time when the task was created, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-13T17:42:19Z</p>
         */
        @NameInMap("RunningAt")
        public String runningAt;

        /**
         * <p>The number of executed steps.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("Steps")
        public String steps;

        /**
         * <p>The digest text of the task, with a maximum of 25 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Download DingTalk</p>
         */
        @NameInMap("TaskDigest")
        public String taskDigest;

        /**
         * <p>The time consumed by the task. This field is returned only when CurrentStatus is FAILED or COMPLETED.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("TaskDuration")
        public String taskDuration;

        /**
         * <p>The globally unique task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>t-imr0fufqd7cle****</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The task result (desired state) of the node. This field is returned only when CurrentStatus is COMPLETED or FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>DingTalk downloaded successfully</p>
         */
        @NameInMap("TaskResult")
        public String taskResult;

        /**
         * <p>The user instruction in natural language based on which the agent performs operations.</p>
         * 
         * <strong>example:</strong>
         * <p>Download DingTalk from the app store</p>
         */
        @NameInMap("UserPrompt")
        public String userPrompt;

        public static DescribeAgentTaskResponseBodyTasks build(java.util.Map<String, ?> map) throws Exception {
            DescribeAgentTaskResponseBodyTasks self = new DescribeAgentTaskResponseBodyTasks();
            return TeaModel.build(map, self);
        }

        public DescribeAgentTaskResponseBodyTasks setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public DescribeAgentTaskResponseBodyTasks setArtifactCount(Integer artifactCount) {
            this.artifactCount = artifactCount;
            return this;
        }
        public Integer getArtifactCount() {
            return this.artifactCount;
        }

        public DescribeAgentTaskResponseBodyTasks setArtifacts(java.util.List<DescribeAgentTaskResponseBodyTasksArtifacts> artifacts) {
            this.artifacts = artifacts;
            return this;
        }
        public java.util.List<DescribeAgentTaskResponseBodyTasksArtifacts> getArtifacts() {
            return this.artifacts;
        }

        public DescribeAgentTaskResponseBodyTasks setCurrentStatus(String currentStatus) {
            this.currentStatus = currentStatus;
            return this;
        }
        public String getCurrentStatus() {
            return this.currentStatus;
        }

        public DescribeAgentTaskResponseBodyTasks setDigestSource(String digestSource) {
            this.digestSource = digestSource;
            return this;
        }
        public String getDigestSource() {
            return this.digestSource;
        }

        public DescribeAgentTaskResponseBodyTasks setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeAgentTaskResponseBodyTasks setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public DescribeAgentTaskResponseBodyTasks setRunningAt(String runningAt) {
            this.runningAt = runningAt;
            return this;
        }
        public String getRunningAt() {
            return this.runningAt;
        }

        public DescribeAgentTaskResponseBodyTasks setSteps(String steps) {
            this.steps = steps;
            return this;
        }
        public String getSteps() {
            return this.steps;
        }

        public DescribeAgentTaskResponseBodyTasks setTaskDigest(String taskDigest) {
            this.taskDigest = taskDigest;
            return this;
        }
        public String getTaskDigest() {
            return this.taskDigest;
        }

        public DescribeAgentTaskResponseBodyTasks setTaskDuration(String taskDuration) {
            this.taskDuration = taskDuration;
            return this;
        }
        public String getTaskDuration() {
            return this.taskDuration;
        }

        public DescribeAgentTaskResponseBodyTasks setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public DescribeAgentTaskResponseBodyTasks setTaskResult(String taskResult) {
            this.taskResult = taskResult;
            return this;
        }
        public String getTaskResult() {
            return this.taskResult;
        }

        public DescribeAgentTaskResponseBodyTasks setUserPrompt(String userPrompt) {
            this.userPrompt = userPrompt;
            return this;
        }
        public String getUserPrompt() {
            return this.userPrompt;
        }

    }

}
