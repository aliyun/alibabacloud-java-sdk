// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class SubmitEmbodiedOperatorTaskRequest extends TeaModel {
    /**
     * <p>The creator-scoped idempotency token. It must be 1 to 128 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens. Identical requests return the original task, while different requests return 409 EmbodiedOperator.IdempotencyConflict.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>client-token-20261218-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The task input object. Pass the corresponding fields based on <code>Input.Type</code>: <code>OSS_VIDEO</code> (an <code>oss://</code> MP4 path with <code>SourceId</code> or a native OSS HTTPS MP4 signed URL without <code>SourceId</code>), <code>OSS_PATH</code> (a single collection directory with <code>SourceId</code>), or <code>DATASET_VERSION</code> (a published dataset, where <code>VersionId</code> can be omitted). For specific fields, refer to the supplementary request parameter descriptions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Type&quot;:&quot;OSS_VIDEO&quot;,&quot;SourceId&quot;:&quot;esrc_0123456789abcdef&quot;,&quot;VideoUri&quot;:&quot;oss://example-bucket/videos/demo.mp4&quot;}</p>
     */
    @NameInMap("Input")
    public SubmitEmbodiedOperatorTaskRequestInput input;

    /**
     * <p>Optional. The name must be 1 to 128 characters in length, cannot be empty after leading and trailing spaces are removed, and cannot contain control characters.</p>
     * 
     * <strong>example:</strong>
     * <p>qc-demo-task</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The unique identifier of the operator. It must be 1 to 128 characters in length and can contain letters, digits, underscores, and hyphens. Currently, only <code>embodied_precheck_mc</code> is available.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>embodied_precheck_mc</p>
     */
    @NameInMap("OperatorId")
    public String operatorId;

    /**
     * <p>Optional. The explicit semantic version (for example, <code>v1.0.0</code> for <code>embodied_precheck_mc</code>). If omitted, the current default version is automatically fixed during the acceptance phase. For idempotent retries, this parameter must be omitted or match the initially fixed version.</p>
     * 
     * <strong>example:</strong>
     * <p>v1.0.0</p>
     */
    @NameInMap("OperatorVersion")
    public String operatorVersion;

    /**
     * <p>The optional OSS result output directory. It must be within the scope of a customer-authorized writable data source. For a single-video quality check task (<code>OSS_VIDEO</code>), if explicitly specified, the report is written to this directory with the file name <code>&lt;TaskId&gt;.json</code>. If not specified or for batch input, refer to the actual result directory returned by <code>GetEmbodiedOperatorTask</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-bucket/operator-outputs/</p>
     */
    @NameInMap("OutputUri")
    public String outputUri;

    /**
     * <p>Optional. The unified task parameter object, which includes the timeout period <code>TimeoutSeconds</code> and the extended operator dictionary <code>Options</code>. If omitted, default values are used. For specific fields, refer to the supplementary request parameter descriptions.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;TimeoutSeconds&quot;:3600,&quot;Options&quot;:{&quot;DecisionThresholds&quot;:{&quot;R01&quot;:{&quot;Warning&quot;:0.05,&quot;Fail&quot;:0.1}}}}</p>
     */
    @NameInMap("Parameters")
    public SubmitEmbodiedOperatorTaskRequestParameters parameters;

    /**
     * <p>The optional target write data source ID. It is used to write task results to a specified customer-owned OSS data source for read-only public datasets or native OSS HTTPS <code>VideoUri</code> without <code>SourceId</code>. If this parameter is not passed, the customer <code>OutputUri</code> cannot be specified; otherwise, <code>403 Forbidden</code> is returned. After this parameter is specified, the platform temporarily stores the input video in the target customer OSS.</p>
     * 
     * <strong>example:</strong>
     * <p>esrc_0123456789abcdef</p>
     */
    @NameInMap("TargetSourceId")
    public String targetSourceId;

    public static SubmitEmbodiedOperatorTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitEmbodiedOperatorTaskRequest self = new SubmitEmbodiedOperatorTaskRequest();
        return TeaModel.build(map, self);
    }

    public SubmitEmbodiedOperatorTaskRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SubmitEmbodiedOperatorTaskRequest setInput(SubmitEmbodiedOperatorTaskRequestInput input) {
        this.input = input;
        return this;
    }
    public SubmitEmbodiedOperatorTaskRequestInput getInput() {
        return this.input;
    }

    public SubmitEmbodiedOperatorTaskRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public SubmitEmbodiedOperatorTaskRequest setOperatorId(String operatorId) {
        this.operatorId = operatorId;
        return this;
    }
    public String getOperatorId() {
        return this.operatorId;
    }

    public SubmitEmbodiedOperatorTaskRequest setOperatorVersion(String operatorVersion) {
        this.operatorVersion = operatorVersion;
        return this;
    }
    public String getOperatorVersion() {
        return this.operatorVersion;
    }

    public SubmitEmbodiedOperatorTaskRequest setOutputUri(String outputUri) {
        this.outputUri = outputUri;
        return this;
    }
    public String getOutputUri() {
        return this.outputUri;
    }

    public SubmitEmbodiedOperatorTaskRequest setParameters(SubmitEmbodiedOperatorTaskRequestParameters parameters) {
        this.parameters = parameters;
        return this;
    }
    public SubmitEmbodiedOperatorTaskRequestParameters getParameters() {
        return this.parameters;
    }

    public SubmitEmbodiedOperatorTaskRequest setTargetSourceId(String targetSourceId) {
        this.targetSourceId = targetSourceId;
        return this;
    }
    public String getTargetSourceId() {
        return this.targetSourceId;
    }

    public static class SubmitEmbodiedOperatorTaskRequestInput extends TeaModel {
        /**
         * <p>Required for <code>DATASET_VERSION</code>. The ID of the published embodied dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>eds_0123456789abcdef</p>
         */
        @NameInMap("DatasetId")
        public String datasetId;

        /**
         * <p>Required for <code>OSS_PATH</code>. The non-overlapping OSS directory URIs within the same authorized data source. <code>embodied_precheck_mc</code> accepts only a single complete collection directory and automatically identifies its format.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;oss://example-bucket/datasets/capture-001/&quot;]</p>
         */
        @NameInMap("DatasetUris")
        public java.util.List<String> datasetUris;

        /**
         * <p>Required for <code>OSS_PATH</code> and <code>OSS_VIDEO</code> that uses the <code>oss://</code> protocol. Do not pass this parameter for <code>OSS_VIDEO</code> that uses native OSS HTTPS signed URLs or for <code>DATASET_VERSION</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>esrc_0123456789abcdef</p>
         */
        @NameInMap("SourceId")
        public String sourceId;

        /**
         * <p>The input type supported by the operator version. Valid values: <code>OSS_VIDEO</code>, <code>OSS_PATH</code>, and <code>DATASET_VERSION</code>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS_VIDEO</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>Optional for <code>DATASET_VERSION</code>. The explicit immutable version ID. If omitted or an empty string is passed, the acceptance phase automatically resolves and freezes the latest published version. <code>GetEmbodiedOperatorTask</code> echoes the actually frozen version ID.</p>
         * 
         * <strong>example:</strong>
         * <p>edv_0123456789abcdef</p>
         */
        @NameInMap("VersionId")
        public String versionId;

        /**
         * <p>Required for <code>OSS_VIDEO</code>. Supports an authorized <code>oss://</code> MP4 path with <code>SourceId</code> (up to 2,048 characters) or a native OSS HTTPS MP4 signed download URL without <code>SourceId</code> (up to 1 GiB per file, up to 16,384 characters. Can be used with <code>TargetSourceId</code> to write results to the customer&quot;s own OSS).</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket/videos/demo.mp4</p>
         */
        @NameInMap("VideoUri")
        public String videoUri;

        public static SubmitEmbodiedOperatorTaskRequestInput build(java.util.Map<String, ?> map) throws Exception {
            SubmitEmbodiedOperatorTaskRequestInput self = new SubmitEmbodiedOperatorTaskRequestInput();
            return TeaModel.build(map, self);
        }

        public SubmitEmbodiedOperatorTaskRequestInput setDatasetId(String datasetId) {
            this.datasetId = datasetId;
            return this;
        }
        public String getDatasetId() {
            return this.datasetId;
        }

        public SubmitEmbodiedOperatorTaskRequestInput setDatasetUris(java.util.List<String> datasetUris) {
            this.datasetUris = datasetUris;
            return this;
        }
        public java.util.List<String> getDatasetUris() {
            return this.datasetUris;
        }

        public SubmitEmbodiedOperatorTaskRequestInput setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

        public SubmitEmbodiedOperatorTaskRequestInput setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public SubmitEmbodiedOperatorTaskRequestInput setVersionId(String versionId) {
            this.versionId = versionId;
            return this;
        }
        public String getVersionId() {
            return this.versionId;
        }

        public SubmitEmbodiedOperatorTaskRequestInput setVideoUri(String videoUri) {
            this.videoUri = videoUri;
            return this;
        }
        public String getVideoUri() {
            return this.videoUri;
        }

    }

    public static class SubmitEmbodiedOperatorTaskRequestParameters extends TeaModel {
        /**
         * <p>The dictionary of extended operator parameters, which retains inner key names and original JSON types. Optional for <code>embodied_precheck_mc</code>. Supports adjusting the decision thresholds for <code>R01</code> to <code>R12</code> through <code>DecisionThresholds</code>. For specific fields, refer to the supplementary request parameter descriptions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;DecisionThresholds&quot;:{&quot;R01&quot;:{&quot;Warning&quot;:0.05,&quot;Fail&quot;:0.1}}}</p>
         */
        @NameInMap("Options")
        public java.util.Map<String, ?> options;

        /**
         * <p>The maximum allowed runtime in seconds for a single task, calculated from the acceptance time (<code>CreatedAt</code>). This includes queuing, input preparation, and remote computing. Valid values: 60 to 259200 (72 hours). The actual maximum limit is subject to the region configuration. If omitted, the default value of the current region is used (259200 seconds for <code>embodied_precheck_mc</code>). Upon timeout, the platform automatically triggers a cancellation and sets <code>ErrorCode</code> to <code>TaskTimeout</code>. A short delay may occur during cancellation convergence.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("TimeoutSeconds")
        public Integer timeoutSeconds;

        public static SubmitEmbodiedOperatorTaskRequestParameters build(java.util.Map<String, ?> map) throws Exception {
            SubmitEmbodiedOperatorTaskRequestParameters self = new SubmitEmbodiedOperatorTaskRequestParameters();
            return TeaModel.build(map, self);
        }

        public SubmitEmbodiedOperatorTaskRequestParameters setOptions(java.util.Map<String, ?> options) {
            this.options = options;
            return this;
        }
        public java.util.Map<String, ?> getOptions() {
            return this.options;
        }

        public SubmitEmbodiedOperatorTaskRequestParameters setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

    }

}
