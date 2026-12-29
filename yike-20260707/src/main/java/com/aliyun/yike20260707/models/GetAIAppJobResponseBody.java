// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetAIAppJobResponseBody extends TeaModel {
    /**
     * <p>The task information.</p>
     */
    @NameInMap("AIAppJob")
    public GetAIAppJobResponseBodyAIAppJob AIAppJob;

    /**
     * <p>The output artifacts.</p>
     * 
     * <strong>example:</strong>
     * <p>[
     *   {
     *     &quot;Status&quot;: &quot;completed&quot;,
     *     &quot;Type&quot;: &quot;image&quot;,
     *     &quot;Url&quot;: &quot;xxx&quot;,
     *     &quot;Name&quot;: &quot;blue.png&quot;
     *   },
     *   {
     *     &quot;Status&quot;: &quot;completed&quot;,
     *     &quot;Type&quot;: &quot;image&quot;,
     *     &quot;Url&quot;: &quot;xxx&quot;,
     *     &quot;Name&quot;: &quot;red.png&quot;
     *   }
     * ]</p>
     */
    @NameInMap("Artifacts")
    public java.util.List<GetAIAppJobResponseBodyArtifacts> artifacts;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong><strong>11-DB8D-4A9A-875B-275798</strong></strong></strong></p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAIAppJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAIAppJobResponseBody self = new GetAIAppJobResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAIAppJobResponseBody setAIAppJob(GetAIAppJobResponseBodyAIAppJob AIAppJob) {
        this.AIAppJob = AIAppJob;
        return this;
    }
    public GetAIAppJobResponseBodyAIAppJob getAIAppJob() {
        return this.AIAppJob;
    }

    public GetAIAppJobResponseBody setArtifacts(java.util.List<GetAIAppJobResponseBodyArtifacts> artifacts) {
        this.artifacts = artifacts;
        return this;
    }
    public java.util.List<GetAIAppJobResponseBodyArtifacts> getArtifacts() {
        return this.artifacts;
    }

    public GetAIAppJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts extends TeaModel {
        /**
         * <p>The artifact ID.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-example</p>
         */
        @NameInMap("AssetId")
        public String assetId;

        /**
         * <p>The text content of the artifact.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample description</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The artifact name.</p>
         * 
         * <strong>example:</strong>
         * <p>llm-response</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The artifact status.</p>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The asset type.</p>
         * 
         * <strong>example:</strong>
         * <p>mainBody</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The artifact URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/asset.png">https://example.com/asset.png</a></p>
         */
        @NameInMap("Url")
        public String url;

        public static GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts build(java.util.Map<String, ?> map) throws Exception {
            GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts self = new GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts();
            return TeaModel.build(map, self);
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class GetAIAppJobResponseBodyAIAppJobNodeRuns extends TeaModel {
        /**
         * <p>The list of artifacts generated by the current node, including information such as the artifact name, type, and generation status.</p>
         */
        @NameInMap("Artifacts")
        public java.util.List<GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts> artifacts;

        /**
         * <p>The original output object returned by the child workflow called by the current node. This field may be empty if the child workflow is not executed or no output is obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Status&quot;:&quot;Success&quot;,&quot;Total&quot;:391}</p>
         */
        @NameInMap("ChildOutputs")
        public Object childOutputs;

        /**
         * <p>The child task status.</p>
         * 
         * <strong>example:</strong>
         * <p>succeeded</p>
         */
        @NameInMap("ChildStatus")
        public String childStatus;

        /**
         * <p>The child task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>child-task-example</p>
         */
        @NameInMap("ChildTaskId")
        public String childTaskId;

        /**
         * <p>The node error message.</p>
         * 
         * <strong>example:</strong>
         * <p>example-error</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The business node ID.</p>
         * 
         * <strong>example:</strong>
         * <p>llm</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The run node type.</p>
         * 
         * <strong>example:</strong>
         * <p>code</p>
         */
        @NameInMap("NodeType")
        public String nodeType;

        /**
         * <p>The node version ID.</p>
         * 
         * <strong>example:</strong>
         * <p>node-version-example</p>
         */
        @NameInMap("NodeVersionId")
        public String nodeVersionId;

        /**
         * <p>The output data of the current node. The field names and types are determined by the output definition of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Total&quot;:391}</p>
         */
        @NameInMap("Outputs")
        public Object outputs;

        /**
         * <p>The node status.</p>
         * 
         * <strong>example:</strong>
         * <p>succeeded</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetAIAppJobResponseBodyAIAppJobNodeRuns build(java.util.Map<String, ?> map) throws Exception {
            GetAIAppJobResponseBodyAIAppJobNodeRuns self = new GetAIAppJobResponseBodyAIAppJobNodeRuns();
            return TeaModel.build(map, self);
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRuns setArtifacts(java.util.List<GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts> artifacts) {
            this.artifacts = artifacts;
            return this;
        }
        public java.util.List<GetAIAppJobResponseBodyAIAppJobNodeRunsArtifacts> getArtifacts() {
            return this.artifacts;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRuns setChildOutputs(Object childOutputs) {
            this.childOutputs = childOutputs;
            return this;
        }
        public Object getChildOutputs() {
            return this.childOutputs;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRuns setChildStatus(String childStatus) {
            this.childStatus = childStatus;
            return this;
        }
        public String getChildStatus() {
            return this.childStatus;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRuns setChildTaskId(String childTaskId) {
            this.childTaskId = childTaskId;
            return this;
        }
        public String getChildTaskId() {
            return this.childTaskId;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRuns setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRuns setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRuns setNodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }
        public String getNodeType() {
            return this.nodeType;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRuns setNodeVersionId(String nodeVersionId) {
            this.nodeVersionId = nodeVersionId;
            return this;
        }
        public String getNodeVersionId() {
            return this.nodeVersionId;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRuns setOutputs(Object outputs) {
            this.outputs = outputs;
            return this;
        }
        public Object getOutputs() {
            return this.outputs;
        }

        public GetAIAppJobResponseBodyAIAppJobNodeRuns setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetAIAppJobResponseBodyAIAppJob extends TeaModel {
        /**
         * <p>The creation time of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-06T02:06:00Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The execution scope.</p>
         * 
         * <strong>example:</strong>
         * <p>NODE</p>
         */
        @NameInMap("ExecutionScope")
        public String executionScope;

        /**
         * <p>The end time of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-06T16:59:25Z</p>
         */
        @NameInMap("FinishTime")
        public String finishTime;

        /**
         * <p>The task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>a2880a70cec1414cac476bce0bd39ad7</p>
         */
        @NameInMap("JobId")
        public String jobId;

        /**
         * <p>The node results of the workflow task. The content is in JSON format and varies based on the workflow configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Key&quot;:&quot;Value&quot;}</p>
         */
        @NameInMap("NodeResults")
        public String nodeResults;

        /**
         * <p>The list of node run records. You can associate the records with nodes in the workflow by NodeId to view the execution status, outputs, and generated artifacts.</p>
         */
        @NameInMap("NodeRuns")
        public java.util.List<GetAIAppJobResponseBodyAIAppJobNodeRuns> nodeRuns;

        /**
         * <p>The task outputs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Status&quot;:&quot;Success&quot;}</p>
         */
        @NameInMap("Outputs")
        public String outputs;

        /**
         * <p>The node run record identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>job-example</p>
         */
        @NameInMap("RunId")
        public String runId;

        /**
         * <p>The task status. Valid values:</p>
         * <ul>
         * <li>init: The task is created.</li>
         * <li>running: The task is running.</li>
         * <li>succeeded: The task execution succeeded.</li>
         * <li>failed: The task execution failed.</li>
         * <li>stopped: The task is stopped.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>succeeded</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The token consumption of the LLM nodes in the workflow.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;total_token&quot;:&quot;123&quot;}</p>
         */
        @NameInMap("Usage")
        public String usage;

        /**
         * <p>The custom information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Key&quot;:&quot;Value&quot;}</p>
         */
        @NameInMap("UserData")
        public String userData;

        /**
         * <p>The application version.</p>
         * 
         * <strong>example:</strong>
         * <p>6414082205852633601002</p>
         */
        @NameInMap("Version")
        public String version;

        public static GetAIAppJobResponseBodyAIAppJob build(java.util.Map<String, ?> map) throws Exception {
            GetAIAppJobResponseBodyAIAppJob self = new GetAIAppJobResponseBodyAIAppJob();
            return TeaModel.build(map, self);
        }

        public GetAIAppJobResponseBodyAIAppJob setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetAIAppJobResponseBodyAIAppJob setExecutionScope(String executionScope) {
            this.executionScope = executionScope;
            return this;
        }
        public String getExecutionScope() {
            return this.executionScope;
        }

        public GetAIAppJobResponseBodyAIAppJob setFinishTime(String finishTime) {
            this.finishTime = finishTime;
            return this;
        }
        public String getFinishTime() {
            return this.finishTime;
        }

        public GetAIAppJobResponseBodyAIAppJob setJobId(String jobId) {
            this.jobId = jobId;
            return this;
        }
        public String getJobId() {
            return this.jobId;
        }

        public GetAIAppJobResponseBodyAIAppJob setNodeResults(String nodeResults) {
            this.nodeResults = nodeResults;
            return this;
        }
        public String getNodeResults() {
            return this.nodeResults;
        }

        public GetAIAppJobResponseBodyAIAppJob setNodeRuns(java.util.List<GetAIAppJobResponseBodyAIAppJobNodeRuns> nodeRuns) {
            this.nodeRuns = nodeRuns;
            return this;
        }
        public java.util.List<GetAIAppJobResponseBodyAIAppJobNodeRuns> getNodeRuns() {
            return this.nodeRuns;
        }

        public GetAIAppJobResponseBodyAIAppJob setOutputs(String outputs) {
            this.outputs = outputs;
            return this;
        }
        public String getOutputs() {
            return this.outputs;
        }

        public GetAIAppJobResponseBodyAIAppJob setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public GetAIAppJobResponseBodyAIAppJob setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetAIAppJobResponseBodyAIAppJob setUsage(String usage) {
            this.usage = usage;
            return this;
        }
        public String getUsage() {
            return this.usage;
        }

        public GetAIAppJobResponseBodyAIAppJob setUserData(String userData) {
            this.userData = userData;
            return this;
        }
        public String getUserData() {
            return this.userData;
        }

        public GetAIAppJobResponseBodyAIAppJob setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetAIAppJobResponseBodyArtifacts extends TeaModel {
        /**
         * <p>The artifact ID, which is the media asset ID obtained after registration.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxx77i16crgqtn96ip914bmixxxx</p>
         */
        @NameInMap("AssetId")
        public String assetId;

        /**
         * <p>The artifact name.</p>
         * 
         * <strong>example:</strong>
         * <p>test_00x</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The artifact status.</p>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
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

        /**
         * <p>The artifact URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://img.alicdn.com/imgextra/i1/O1CN0157aHKQ1LlJ45vCQ8w_!!6000000001339-0-tps-1080-773.jpg">https://img.alicdn.com/imgextra/i1/O1CN0157aHKQ1LlJ45vCQ8w_!!6000000001339-0-tps-1080-773.jpg</a></p>
         */
        @NameInMap("Url")
        public String url;

        public static GetAIAppJobResponseBodyArtifacts build(java.util.Map<String, ?> map) throws Exception {
            GetAIAppJobResponseBodyArtifacts self = new GetAIAppJobResponseBodyArtifacts();
            return TeaModel.build(map, self);
        }

        public GetAIAppJobResponseBodyArtifacts setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public GetAIAppJobResponseBodyArtifacts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAIAppJobResponseBodyArtifacts setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetAIAppJobResponseBodyArtifacts setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetAIAppJobResponseBodyArtifacts setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

}
