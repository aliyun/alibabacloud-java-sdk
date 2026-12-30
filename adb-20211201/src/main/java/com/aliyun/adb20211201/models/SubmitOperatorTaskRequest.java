// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class SubmitOperatorTaskRequest extends TeaModel {
    /**
     * <p>The ID of the database cluster, which is the AnalyticDB for MySQL Data Lakehouse Edition instance to which the online operator service belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>am-bp19aaaaaa****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The idempotency key. The value must be 1 to 128 characters in length. If this parameter is omitted, the server generates a random value. When the same key and identical request parameters are used, strict idempotent deduplication is applied. A resubmitted request directly returns the latest snapshot of the existing task without duplicate processing or billing. If the same key is used but the parameters are different, the IDEMPOTENCY_CONFLICT business error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>resize-20261222-0001</p>
     */
    @NameInMap("IdempotencyKey")
    public String idempotencyKey;

    /**
     * <p>The JSON string of the input item array. The array must contain 1 to 50 items. Undeclared fields are not accepted. Each item can optionally include id (unique within the batch, must match ^[a-zA-Z0-9_-]{1,64}$; if omitted, item_0, item_1, and so on are generated in input order), uri (a managed internal lake path or an authorized customer-owned oss:// path, 1 to 4,096 characters in length; or a customer-signed internal network HTTPS GET input URL that hits the allowed_http_hosts whitelist in pure tagging read-only mode), text (plain text input, up to 32,768 characters), payload (an operator-specific structured input object, up to 32 KB), and source_version (the ETag or VersionId lock of the source object, 1 to 256 characters). The total JSON size of inputs and parameters must not exceed 256 KB.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;uri&quot;:&quot;oss://bucket/img/a.png&quot;},{&quot;id&quot;:&quot;item_b&quot;,&quot;uri&quot;:&quot;oss://bucket/img/b.png&quot;}]</p>
     */
    @NameInMap("Inputs")
    public String inputs;

    /**
     * <p>The name of the operator. The value must be 1 to 64 characters in length. By default, the current cluster enables the resize_image and redact_image operators. The actual available operators are subject to the cluster version and the hot configuration whitelist. If the operator is not supported or enabled, the HTTP 200 business error OPERATOR_NOT_FOUND or OPERATOR_DISABLED is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>resize_image</p>
     */
    @NameInMap("Operator")
    public String operator;

    /**
     * <p>The JSON string of the output configuration object. It only contains prefix (1 to 1,024 characters), which points to a managed internal lake or an authorized customer-owned oss:// non-root subdirectory prefix. Pointing to internal private directories is prohibited. This parameter is required for operators that need to write files. Otherwise, items that generate file artifacts will fail. It can be omitted for pure tagging read-only operators.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;prefix&quot;:&quot;oss://bucket/mmkb-out/&quot;}</p>
     */
    @NameInMap("Output")
    public String output;

    /**
     * <p>The JSON string of the operator-specific parameter object. The size must not exceed 32 KB. It is dynamically validated by mmops.online manifest.parameters_schema. If omitted, it is equivalent to an empty object. resize_image supports parameters such as width and output_format. redact_image supports targets, output_mode, and engine_profile. engine_profile only allows vlm and vlm_max. If the value is not in the allowed list of the operator or cluster, the ENGINE_PROFILE_FORBIDDEN business error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;width&quot;:150,&quot;output_format&quot;:&quot;png&quot;}</p>
     */
    @NameInMap("Parameters")
    public String parameters;

    /**
     * <strong>example:</strong>
     * <p>v1</p>
     */
    @NameInMap("Version")
    public String version;

    public static SubmitOperatorTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitOperatorTaskRequest self = new SubmitOperatorTaskRequest();
        return TeaModel.build(map, self);
    }

    public SubmitOperatorTaskRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public SubmitOperatorTaskRequest setIdempotencyKey(String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
        return this;
    }
    public String getIdempotencyKey() {
        return this.idempotencyKey;
    }

    public SubmitOperatorTaskRequest setInputs(String inputs) {
        this.inputs = inputs;
        return this;
    }
    public String getInputs() {
        return this.inputs;
    }

    public SubmitOperatorTaskRequest setOperator(String operator) {
        this.operator = operator;
        return this;
    }
    public String getOperator() {
        return this.operator;
    }

    public SubmitOperatorTaskRequest setOutput(String output) {
        this.output = output;
        return this;
    }
    public String getOutput() {
        return this.output;
    }

    public SubmitOperatorTaskRequest setParameters(String parameters) {
        this.parameters = parameters;
        return this;
    }
    public String getParameters() {
        return this.parameters;
    }

    public SubmitOperatorTaskRequest setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

}
