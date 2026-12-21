// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetEmbodiedOperatorTaskResponseBody extends TeaModel {
    /**
     * <p>Indicates whether a cancellation request has been accepted. A value of <code>true</code> does not mean that remote execution has stopped.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("CancelRequested")
    public Boolean cancelRequested;

    /**
     * <p>The time when the task was accepted. The value is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1797590000000</p>
     */
    @NameInMap("CreatedAt")
    public Long createdAt;

    /**
     * <p>The public error code for the task failure cause. <code>null</code> is returned if no task error occurs.</p>
     * 
     * <strong>example:</strong>
     * <p>TaskTimeout</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The task error description and recovery suggestions. <code>null</code> is returned if no known description is available, which does not indicate a data quality conclusion.</p>
     * 
     * <strong>example:</strong>
     * <p>The task reached the 3,600-second time limit from acceptance (including input preparation and computing). Remote execution has been confirmed to stop</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The normalized frozen input object. For specific fields, refer to the additional response parameter descriptions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Type&quot;:&quot;OSS_VIDEO&quot;,&quot;SourceId&quot;:&quot;esrc_0123456789abcdef&quot;,&quot;VideoUri&quot;:&quot;oss://example-bucket/videos/demo.mp4&quot;}</p>
     */
    @NameInMap("Input")
    public GetEmbodiedOperatorTaskResponseBodyInput input;

    /**
     * <p>The display name of the task. If Name is not specified during creation, TaskId is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>qc-demo-task</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The unique identifier of the operator used by the task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>embodied_precheck_mc</p>
     */
    @NameInMap("OperatorId")
    public String operatorId;

    /**
     * <p>Optional. For single-video quality inspection tasks, if <code>OutputUri</code> is explicitly specified, the directory where the report is located is returned (the report file name is <code>&lt;TaskId&gt;.json</code>). If no directory is specified or batch input is used, the actual result directory is returned. This field is omitted for tasks that use platform-managed storage.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-bucket/operator-outputs/</p>
     */
    @NameInMap("OutputUri")
    public String outputUri;

    /**
     * <p>The normalized business parameters of the task. For specific fields, refer to the additional response parameter descriptions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;TimeoutSeconds&quot;:3600,&quot;Options&quot;:{&quot;DecisionThresholds&quot;:{&quot;R01&quot;:{&quot;Warning&quot;:0.05,&quot;Fail&quot;:0.1}}}}</p>
     */
    @NameInMap("Parameters")
    public GetEmbodiedOperatorTaskResponseBodyParameters parameters;

    /**
     * <p>Optional. The verified task progress after post-collection quality inspection. This field is omitted if the list is not frozen, the task is not <code>embodied_precheck_mc</code>, or the progress is unavailable. For specific fields, refer to the additional response parameter descriptions.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Total&quot;:1,&quot;Remaining&quot;:0,&quot;Running&quot;:0,&quot;Succeeded&quot;:1,&quot;Failed&quot;:0}</p>
     */
    @NameInMap("Progress")
    public GetEmbodiedOperatorTaskResponseBodyProgress progress;

    /**
     * <p>The request ID, which is used for Tracing Analysis and troubleshooting.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The operator version fixed at the time of acceptance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>v1.0.0</p>
     */
    @NameInMap("ResolvedVersion")
    public String resolvedVersion;

    /**
     * <p>The independent error code for the artifact archiving or export failure cause. <code>null</code> is returned if no archiving error occurs.</p>
     * 
     * <strong>example:</strong>
     * <p>ResultExportFailed</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("ResultErrorCode")
    public String resultErrorCode;

    /**
     * <p>The readiness status of the artifact, which is independent of the execution status. Valid values: <code>pending</code> (waiting for results), <code>available</code> (readable), <code>unavailable</code> (no available artifacts), and <code>failed</code> (archiving failed).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>available</p>
     */
    @NameInMap("ResultStatus")
    public String resultStatus;

    /**
     * <p>The execution status of the task. Valid values: <code>accepted</code>, <code>submitting</code>, <code>queued</code>, <code>running</code>, <code>cancelling</code>, <code>succeeded</code>, <code>failed</code>, <code>cancelled</code>, and <code>unknown</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>succeeded</p>
     */
    @NameInMap("State")
    public String state;

    /**
     * <p>Indicates whether the operation is successful. <code>true</code> is returned for a successful response, and an error response is returned upon failure.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The unique identifier of the task. The format is <code>opt_</code> followed by 32 lowercase hexadecimal characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>opt_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The time when the task status was last updated. The value is a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1797590120000</p>
     */
    @NameInMap("UpdatedAt")
    public Long updatedAt;

    public static GetEmbodiedOperatorTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEmbodiedOperatorTaskResponseBody self = new GetEmbodiedOperatorTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEmbodiedOperatorTaskResponseBody setCancelRequested(Boolean cancelRequested) {
        this.cancelRequested = cancelRequested;
        return this;
    }
    public Boolean getCancelRequested() {
        return this.cancelRequested;
    }

    public GetEmbodiedOperatorTaskResponseBody setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public GetEmbodiedOperatorTaskResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetEmbodiedOperatorTaskResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetEmbodiedOperatorTaskResponseBody setInput(GetEmbodiedOperatorTaskResponseBodyInput input) {
        this.input = input;
        return this;
    }
    public GetEmbodiedOperatorTaskResponseBodyInput getInput() {
        return this.input;
    }

    public GetEmbodiedOperatorTaskResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetEmbodiedOperatorTaskResponseBody setOperatorId(String operatorId) {
        this.operatorId = operatorId;
        return this;
    }
    public String getOperatorId() {
        return this.operatorId;
    }

    public GetEmbodiedOperatorTaskResponseBody setOutputUri(String outputUri) {
        this.outputUri = outputUri;
        return this;
    }
    public String getOutputUri() {
        return this.outputUri;
    }

    public GetEmbodiedOperatorTaskResponseBody setParameters(GetEmbodiedOperatorTaskResponseBodyParameters parameters) {
        this.parameters = parameters;
        return this;
    }
    public GetEmbodiedOperatorTaskResponseBodyParameters getParameters() {
        return this.parameters;
    }

    public GetEmbodiedOperatorTaskResponseBody setProgress(GetEmbodiedOperatorTaskResponseBodyProgress progress) {
        this.progress = progress;
        return this;
    }
    public GetEmbodiedOperatorTaskResponseBodyProgress getProgress() {
        return this.progress;
    }

    public GetEmbodiedOperatorTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetEmbodiedOperatorTaskResponseBody setResolvedVersion(String resolvedVersion) {
        this.resolvedVersion = resolvedVersion;
        return this;
    }
    public String getResolvedVersion() {
        return this.resolvedVersion;
    }

    public GetEmbodiedOperatorTaskResponseBody setResultErrorCode(String resultErrorCode) {
        this.resultErrorCode = resultErrorCode;
        return this;
    }
    public String getResultErrorCode() {
        return this.resultErrorCode;
    }

    public GetEmbodiedOperatorTaskResponseBody setResultStatus(String resultStatus) {
        this.resultStatus = resultStatus;
        return this;
    }
    public String getResultStatus() {
        return this.resultStatus;
    }

    public GetEmbodiedOperatorTaskResponseBody setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public GetEmbodiedOperatorTaskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public GetEmbodiedOperatorTaskResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public GetEmbodiedOperatorTaskResponseBody setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public static class GetEmbodiedOperatorTaskResponseBodyInput extends TeaModel {
        /**
         * <p>Required for <code>DATASET_VERSION</code>. Specify the ID of the published embodied dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>eds_0123456789abcdef</p>
         */
        @NameInMap("DatasetId")
        public String datasetId;

        /**
         * <p>Required for <code>OSS_PATH</code>. Specify non-overlapping OSS directory URIs within the same authorized data source. <code>embodied_precheck_mc</code> accepts only a single complete collection directory and automatically identifies its format.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;oss://example-bucket/datasets/capture-001/&quot;]</p>
         */
        @NameInMap("DatasetUris")
        public java.util.List<String> datasetUris;

        /**
         * <p>Required for <code>OSS_PATH</code> and for <code>OSS_VIDEO</code> that uses the <code>oss://</code> protocol. Do not pass this parameter for <code>OSS_VIDEO</code> that uses native OSS HTTPS signed links or for <code>DATASET_VERSION</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>esrc_0123456789abcdef</p>
         */
        @NameInMap("SourceId")
        public String sourceId;

        /**
         * <p>The input type, which corresponds to the input types supported by the operator version. Valid values: <code>OSS_VIDEO</code>, <code>OSS_PATH</code>, and <code>DATASET_VERSION</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS_VIDEO</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>Optional for <code>DATASET_VERSION</code>. Specify an explicit immutable version ID. If this parameter is omitted or an empty string is passed, the acceptance phase automatically resolves and freezes the latest published version. GetEmbodiedOperatorTask echoes the actual frozen version ID.</p>
         * 
         * <strong>example:</strong>
         * <p>edv_0123456789abcdef</p>
         */
        @NameInMap("VersionId")
        public String versionId;

        /**
         * <p>Required for <code>OSS_VIDEO</code>. Supports an authorized <code>oss://</code> MP4 path with SourceId (up to 2,048 characters) or a native OSS HTTPS MP4 signed download link without SourceId (up to 1 GiB per file and up to 16,384 characters). You can use TargetSourceId to write the results to the customer&quot;s own OSS.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket/videos/demo.mp4</p>
         */
        @NameInMap("VideoUri")
        public String videoUri;

        public static GetEmbodiedOperatorTaskResponseBodyInput build(java.util.Map<String, ?> map) throws Exception {
            GetEmbodiedOperatorTaskResponseBodyInput self = new GetEmbodiedOperatorTaskResponseBodyInput();
            return TeaModel.build(map, self);
        }

        public GetEmbodiedOperatorTaskResponseBodyInput setDatasetId(String datasetId) {
            this.datasetId = datasetId;
            return this;
        }
        public String getDatasetId() {
            return this.datasetId;
        }

        public GetEmbodiedOperatorTaskResponseBodyInput setDatasetUris(java.util.List<String> datasetUris) {
            this.datasetUris = datasetUris;
            return this;
        }
        public java.util.List<String> getDatasetUris() {
            return this.datasetUris;
        }

        public GetEmbodiedOperatorTaskResponseBodyInput setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

        public GetEmbodiedOperatorTaskResponseBodyInput setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetEmbodiedOperatorTaskResponseBodyInput setVersionId(String versionId) {
            this.versionId = versionId;
            return this;
        }
        public String getVersionId() {
            return this.versionId;
        }

        public GetEmbodiedOperatorTaskResponseBodyInput setVideoUri(String videoUri) {
            this.videoUri = videoUri;
            return this;
        }
        public String getVideoUri() {
            return this.videoUri;
        }

    }

    public static class GetEmbodiedOperatorTaskResponseBodyParameters extends TeaModel {
        /**
         * <p>The dictionary of operator extension parameters, which retains inner key names and original JSON types. Optional for <code>embodied_precheck_mc</code>. You can use <code>DecisionThresholds</code> to adjust the judgment thresholds for <code>R01</code> to <code>R12</code>. For specific fields, refer to the supplementary request parameter descriptions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;DecisionThresholds&quot;:{&quot;R01&quot;:{&quot;Warning&quot;:0.05,&quot;Fail&quot;:0.1}}}</p>
         */
        @NameInMap("Options")
        public java.util.Map<String, ?> options;

        /**
         * <p>The maximum allowed runtime duration in seconds for a single task, calculated from the acceptance time (<code>CreatedAt</code>). This includes queuing, input preparation, and remote computing. Valid values: 60 to 259200 (72 hours). The actual maximum upper limit is subject to the region configuration. If omitted, the default value of the current region is used. The default value for <code>embodied_precheck_mc</code> is 259200 seconds. After a timeout, the platform automatically triggers cancellation and sets <code>ErrorCode</code> to <code>TaskTimeout</code>. There may be a short delay in cancellation convergence.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("TimeoutSeconds")
        public Integer timeoutSeconds;

        public static GetEmbodiedOperatorTaskResponseBodyParameters build(java.util.Map<String, ?> map) throws Exception {
            GetEmbodiedOperatorTaskResponseBodyParameters self = new GetEmbodiedOperatorTaskResponseBodyParameters();
            return TeaModel.build(map, self);
        }

        public GetEmbodiedOperatorTaskResponseBodyParameters setOptions(java.util.Map<String, ?> options) {
            this.options = options;
            return this;
        }
        public java.util.Map<String, ?> getOptions() {
            return this.options;
        }

        public GetEmbodiedOperatorTaskResponseBodyParameters setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

    }

    public static class GetEmbodiedOperatorTaskResponseBodyProgress extends TeaModel {
        /**
         * <p>The number of logical details that failed to be processed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Failed")
        public Long failed;

        /**
         * <p>The number of logical details that have not started or remain incomplete after task termination.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Remaining")
        public Long remaining;

        /**
         * <p>The number of logical details currently being processed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Running")
        public Long running;

        /**
         * <p>The number of logical details for which valid evaluation results have been generated, including details identified with quality issues.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Succeeded")
        public Long succeeded;

        /**
         * <p>The total number of frozen logical details, which is equal to the sum of Remaining, Running, Succeeded, and Failed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Total")
        public Long total;

        public static GetEmbodiedOperatorTaskResponseBodyProgress build(java.util.Map<String, ?> map) throws Exception {
            GetEmbodiedOperatorTaskResponseBodyProgress self = new GetEmbodiedOperatorTaskResponseBodyProgress();
            return TeaModel.build(map, self);
        }

        public GetEmbodiedOperatorTaskResponseBodyProgress setFailed(Long failed) {
            this.failed = failed;
            return this;
        }
        public Long getFailed() {
            return this.failed;
        }

        public GetEmbodiedOperatorTaskResponseBodyProgress setRemaining(Long remaining) {
            this.remaining = remaining;
            return this;
        }
        public Long getRemaining() {
            return this.remaining;
        }

        public GetEmbodiedOperatorTaskResponseBodyProgress setRunning(Long running) {
            this.running = running;
            return this;
        }
        public Long getRunning() {
            return this.running;
        }

        public GetEmbodiedOperatorTaskResponseBodyProgress setSucceeded(Long succeeded) {
            this.succeeded = succeeded;
            return this;
        }
        public Long getSucceeded() {
            return this.succeeded;
        }

        public GetEmbodiedOperatorTaskResponseBodyProgress setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
