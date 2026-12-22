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
         * <p>The OSS presigned download URL.</p>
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
         * <p>The destination type of the artifact. Valid values: OSS, CLOUD_PHONE_LOCAL, and OSSFS_MOUNT. This field helps the frontend distinguish downloadable OSS artifacts from local or ossfs artifacts that only return device paths. Supported only in version 2612W1.</p>
         * 
         * <strong>example:</strong>
         * <p>CLOUD_PHONE_LOCAL</p>
         */
        @NameInMap("StorageType")
        public String storageType;

        /**
         * <p>The time when the artifact was uploaded, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-05T10:00:00+08:00</p>
         */
        @NameInMap("UpdatedTime")
        public String updatedTime;

        /**
         * <p>The actual address of the artifact. For OSS destinations, it returns the full OSS URI (oss://bucket/key). For CLOUD_PHONE_LOCAL or OSSFS_MOUNT destinations, it returns the absolute file path on the device and does not return DownloadUrl. Supported only in version 2612W1.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://demo-bucket/tasks/task-1/output.pptx</p>
         */
        @NameInMap("Uri")
        public String uri;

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

        public DescribeAgentTaskResponseBodyTasksArtifacts setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

        public DescribeAgentTaskResponseBodyTasksArtifacts setUpdatedTime(String updatedTime) {
            this.updatedTime = updatedTime;
            return this;
        }
        public String getUpdatedTime() {
            return this.updatedTime;
        }

        public DescribeAgentTaskResponseBodyTasksArtifacts setUri(String uri) {
            this.uri = uri;
            return this;
        }
        public String getUri() {
            return this.uri;
        }

    }

    public static class DescribeAgentTaskResponseBodyTasksInputFiles extends TeaModel {
        /**
         * <p>The name of the OSS bucket. This field is not returned for device attachments.</p>
         * 
         * <strong>example:</strong>
         * <p>aic-task-input-hangzhou</p>
         */
        @NameInMap("Bucket")
        public String bucket;

        /**
         * <p>The freshly signed OSS GET download URL with an expiration time, issued by the control plane. This field is not returned for device attachments or when the signing process fails.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://aic-task-input-hangzhou.oss-cn-hangzhou.aliyuncs.com/...?x-oss-signature=">https://aic-task-input-hangzhou.oss-cn-hangzhou.aliyuncs.com/...?x-oss-signature=</a>...</p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        /**
         * <p>The display name of the attachment. It is provided by the frontend or derived by the control plane from the last segment of the address.</p>
         * 
         * <strong>example:</strong>
         * <p>test-photo.png</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The key of the OSS object (the pure key after URL decoding). This field is not returned for device attachments.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456/task-input/req-abc/photo.png</p>
         */
        @NameInMap("ObjectKey")
        public String objectKey;

        /**
         * <p>The source type of the attachment. Valid values: OSS, CLOUD_PHONE_LOCAL, and OSSFS_MOUNT.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        @NameInMap("SourceType")
        public String sourceType;

        /**
         * <p>The ownership type of the attachment. Valid values: platform (attachments uploaded and managed by the platform, where DownloadUrl is issued by the system) and user (attachments provided by the caller, echoed as-is without DownloadUrl).</p>
         * 
         * <strong>example:</strong>
         * <p>platform</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The address of the attachment. For OSS destinations, it returns oss://bucket/objectKey. For CLOUD_PHONE_LOCAL or OSSFS_MOUNT destinations, it returns the absolute path on the device.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://aic-task-input-hangzhou/1234567890123456/task-input/req-abc/photo.png</p>
         */
        @NameInMap("Uri")
        public String uri;

        public static DescribeAgentTaskResponseBodyTasksInputFiles build(java.util.Map<String, ?> map) throws Exception {
            DescribeAgentTaskResponseBodyTasksInputFiles self = new DescribeAgentTaskResponseBodyTasksInputFiles();
            return TeaModel.build(map, self);
        }

        public DescribeAgentTaskResponseBodyTasksInputFiles setBucket(String bucket) {
            this.bucket = bucket;
            return this;
        }
        public String getBucket() {
            return this.bucket;
        }

        public DescribeAgentTaskResponseBodyTasksInputFiles setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public DescribeAgentTaskResponseBodyTasksInputFiles setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeAgentTaskResponseBodyTasksInputFiles setObjectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }
        public String getObjectKey() {
            return this.objectKey;
        }

        public DescribeAgentTaskResponseBodyTasksInputFiles setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public DescribeAgentTaskResponseBodyTasksInputFiles setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public DescribeAgentTaskResponseBodyTasksInputFiles setUri(String uri) {
            this.uri = uri;
            return this;
        }
        public String getUri() {
            return this.uri;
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
         * <p>The reason for the task failure. This field is empty if the task succeeds. It exposes task_info.failed_reason to display failure details to users. Supported only in version 2612W1.</p>
         * 
         * <strong>example:</strong>
         * <p>Command execution failed</p>
         */
        @NameInMap("FailedReason")
        public String failedReason;

        /**
         * <p>The list of task attachments. This list persists after a page refresh. The control plane stores stable references and returns freshly signed download URLs with the attachment role when this field is returned. This field is an empty array if no attachments exist. Supported only in version 2612W1.</p>
         */
        @NameInMap("InputFiles")
        public java.util.List<DescribeAgentTaskResponseBodyTasksInputFiles> inputFiles;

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

        public DescribeAgentTaskResponseBodyTasks setFailedReason(String failedReason) {
            this.failedReason = failedReason;
            return this;
        }
        public String getFailedReason() {
            return this.failedReason;
        }

        public DescribeAgentTaskResponseBodyTasks setInputFiles(java.util.List<DescribeAgentTaskResponseBodyTasksInputFiles> inputFiles) {
            this.inputFiles = inputFiles;
            return this;
        }
        public java.util.List<DescribeAgentTaskResponseBodyTasksInputFiles> getInputFiles() {
            return this.inputFiles;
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
