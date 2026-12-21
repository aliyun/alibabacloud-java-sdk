// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class SubmitEmbodiedOperatorTaskShrinkRequest extends TeaModel {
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
    public String inputShrink;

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
    public String parametersShrink;

    /**
     * <p>The optional target write data source ID. It is used to write task results to a specified customer-owned OSS data source for read-only public datasets or native OSS HTTPS <code>VideoUri</code> without <code>SourceId</code>. If this parameter is not passed, the customer <code>OutputUri</code> cannot be specified; otherwise, <code>403 Forbidden</code> is returned. After this parameter is specified, the platform temporarily stores the input video in the target customer OSS.</p>
     * 
     * <strong>example:</strong>
     * <p>esrc_0123456789abcdef</p>
     */
    @NameInMap("TargetSourceId")
    public String targetSourceId;

    public static SubmitEmbodiedOperatorTaskShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitEmbodiedOperatorTaskShrinkRequest self = new SubmitEmbodiedOperatorTaskShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SubmitEmbodiedOperatorTaskShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public SubmitEmbodiedOperatorTaskShrinkRequest setInputShrink(String inputShrink) {
        this.inputShrink = inputShrink;
        return this;
    }
    public String getInputShrink() {
        return this.inputShrink;
    }

    public SubmitEmbodiedOperatorTaskShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public SubmitEmbodiedOperatorTaskShrinkRequest setOperatorId(String operatorId) {
        this.operatorId = operatorId;
        return this;
    }
    public String getOperatorId() {
        return this.operatorId;
    }

    public SubmitEmbodiedOperatorTaskShrinkRequest setOperatorVersion(String operatorVersion) {
        this.operatorVersion = operatorVersion;
        return this;
    }
    public String getOperatorVersion() {
        return this.operatorVersion;
    }

    public SubmitEmbodiedOperatorTaskShrinkRequest setOutputUri(String outputUri) {
        this.outputUri = outputUri;
        return this;
    }
    public String getOutputUri() {
        return this.outputUri;
    }

    public SubmitEmbodiedOperatorTaskShrinkRequest setParametersShrink(String parametersShrink) {
        this.parametersShrink = parametersShrink;
        return this;
    }
    public String getParametersShrink() {
        return this.parametersShrink;
    }

    public SubmitEmbodiedOperatorTaskShrinkRequest setTargetSourceId(String targetSourceId) {
        this.targetSourceId = targetSourceId;
        return this;
    }
    public String getTargetSourceId() {
        return this.targetSourceId;
    }

}
