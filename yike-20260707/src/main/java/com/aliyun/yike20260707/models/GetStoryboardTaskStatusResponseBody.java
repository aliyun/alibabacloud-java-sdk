// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetStoryboardTaskStatusResponseBody extends TeaModel {
    /**
     * <p>The output assets.</p>
     * 
     * <strong>example:</strong>
     * <p>[
     *   {
     *     &quot;Status&quot;: &quot;failed&quot;,
     *     &quot;Type&quot;&quot;: &quot;video&quot;,
     *     &quot;Name&quot;: &quot;shot_001&quot;
     *   }
     * ]</p>
     */
    @NameInMap("Artifacts")
    public java.util.List<GetStoryboardTaskStatusResponseBodyArtifacts> artifacts;

    /**
     * <p>The job ID.</p>
     * 
     * <strong>example:</strong>
     * <p>8b3ea93b38634ac1a8eca40029a10f94</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>01A11E66-8738-5FA9-825A-31033C5B394C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The task list.</p>
     * 
     * <strong>example:</strong>
     * <p>[{
     *   &quot;SimpleTask&quot;: []
     * }]</p>
     */
    @NameInMap("Tasks")
    public java.util.List<GetStoryboardTaskStatusResponseBodyTasks> tasks;

    public static GetStoryboardTaskStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetStoryboardTaskStatusResponseBody self = new GetStoryboardTaskStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public GetStoryboardTaskStatusResponseBody setArtifacts(java.util.List<GetStoryboardTaskStatusResponseBodyArtifacts> artifacts) {
        this.artifacts = artifacts;
        return this;
    }
    public java.util.List<GetStoryboardTaskStatusResponseBodyArtifacts> getArtifacts() {
        return this.artifacts;
    }

    public GetStoryboardTaskStatusResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetStoryboardTaskStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetStoryboardTaskStatusResponseBody setTasks(java.util.List<GetStoryboardTaskStatusResponseBodyTasks> tasks) {
        this.tasks = tasks;
        return this;
    }
    public java.util.List<GetStoryboardTaskStatusResponseBodyTasks> getTasks() {
        return this.tasks;
    }

    public static class GetStoryboardTaskStatusResponseBodyArtifacts extends TeaModel {
        /**
         * <p>The asset ID, which is the media asset ID obtained after registration.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxx77i16crgqtn96ip914bmixxxx</p>
         */
        @NameInMap("AssetId")
        public String assetId;

        /**
         * <p>The asset name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_pre</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The asset status.</p>
         * 
         * <strong>example:</strong>
         * <p>generating</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The asset type. Valid values: image, audio, video, document, and text.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetStoryboardTaskStatusResponseBodyArtifacts build(java.util.Map<String, ?> map) throws Exception {
            GetStoryboardTaskStatusResponseBodyArtifacts self = new GetStoryboardTaskStatusResponseBodyArtifacts();
            return TeaModel.build(map, self);
        }

        public GetStoryboardTaskStatusResponseBodyArtifacts setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public GetStoryboardTaskStatusResponseBodyArtifacts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetStoryboardTaskStatusResponseBodyArtifacts setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetStoryboardTaskStatusResponseBodyArtifacts setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetStoryboardTaskStatusResponseBodyTasks extends TeaModel {
        /**
         * <p>The batch job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("BatchJobId")
        public String batchJobId;

        /**
         * <p>The business type.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("BizType")
        public String bizType;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-04T10:16:36</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Message does not exist.</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The task object ID.</p>
         * 
         * <strong>example:</strong>
         * <p>130</p>
         */
        @NameInMap("ObjectId")
        public String objectId;

        /**
         * <p>The download URL of the output media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>http://*****</p>
         */
        @NameInMap("Result")
        public String result;

        /**
         * <p>The pre-check status. Valid values: Success: The check passed. Failed: The check failed.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The storyboard ID.</p>
         * 
         * <strong>example:</strong>
         * <p>8ee78060959871f1acd5e6e6c4586602</p>
         */
        @NameInMap("StoryboardId")
        public String storyboardId;

        /**
         * <p>The subtype.</p>
         * 
         * <strong>example:</strong>
         * <p>webApp</p>
         */
        @NameInMap("SubType")
        public String subType;

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>96adefa2242ca97aefbd4cc1f643ea55</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-09T10:26:26</p>
         */
        @NameInMap("UpdatedAt")
        public String updatedAt;

        public static GetStoryboardTaskStatusResponseBodyTasks build(java.util.Map<String, ?> map) throws Exception {
            GetStoryboardTaskStatusResponseBodyTasks self = new GetStoryboardTaskStatusResponseBodyTasks();
            return TeaModel.build(map, self);
        }

        public GetStoryboardTaskStatusResponseBodyTasks setBatchJobId(String batchJobId) {
            this.batchJobId = batchJobId;
            return this;
        }
        public String getBatchJobId() {
            return this.batchJobId;
        }

        public GetStoryboardTaskStatusResponseBodyTasks setBizType(String bizType) {
            this.bizType = bizType;
            return this;
        }
        public String getBizType() {
            return this.bizType;
        }

        public GetStoryboardTaskStatusResponseBodyTasks setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetStoryboardTaskStatusResponseBodyTasks setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetStoryboardTaskStatusResponseBodyTasks setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public GetStoryboardTaskStatusResponseBodyTasks setResult(String result) {
            this.result = result;
            return this;
        }
        public String getResult() {
            return this.result;
        }

        public GetStoryboardTaskStatusResponseBodyTasks setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetStoryboardTaskStatusResponseBodyTasks setStoryboardId(String storyboardId) {
            this.storyboardId = storyboardId;
            return this;
        }
        public String getStoryboardId() {
            return this.storyboardId;
        }

        public GetStoryboardTaskStatusResponseBodyTasks setSubType(String subType) {
            this.subType = subType;
            return this;
        }
        public String getSubType() {
            return this.subType;
        }

        public GetStoryboardTaskStatusResponseBodyTasks setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public GetStoryboardTaskStatusResponseBodyTasks setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
