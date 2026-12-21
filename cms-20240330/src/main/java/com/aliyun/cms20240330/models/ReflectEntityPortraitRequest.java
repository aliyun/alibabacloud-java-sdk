// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ReflectEntityPortraitRequest extends TeaModel {
    /**
     * <p>Specifies the cognitive dimension for inference. Only one dimension can be specified. Valid values: user_input, infrastructure, compute, workload, delivery, dependency, security, resilience, and observability.</p>
     * 
     * <strong>example:</strong>
     * <p>infrastructure</p>
     */
    @NameInMap("dimension")
    public String dimension;

    /**
     * <p>The maximum number of tokens for the answer. Default value: 3000.</p>
     * 
     * <strong>example:</strong>
     * <p>3000</p>
     */
    @NameInMap("maxTokens")
    public Integer maxTokens;

    /**
     * <p>The question for inference.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>What is the auto scaling policy for the node pool of this cluster?</p>
     */
    @NameInMap("question")
    public String question;

    /**
     * <p>The JSON Schema that the answer is required to conform to.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;:&quot;object&quot;,&quot;properties&quot;:{&quot;summary&quot;:{&quot;type&quot;:&quot;string&quot;}}}</p>
     */
    @NameInMap("responseSchema")
    public java.util.Map<String, ?> responseSchema;

    public static ReflectEntityPortraitRequest build(java.util.Map<String, ?> map) throws Exception {
        ReflectEntityPortraitRequest self = new ReflectEntityPortraitRequest();
        return TeaModel.build(map, self);
    }

    public ReflectEntityPortraitRequest setDimension(String dimension) {
        this.dimension = dimension;
        return this;
    }
    public String getDimension() {
        return this.dimension;
    }

    public ReflectEntityPortraitRequest setMaxTokens(Integer maxTokens) {
        this.maxTokens = maxTokens;
        return this;
    }
    public Integer getMaxTokens() {
        return this.maxTokens;
    }

    public ReflectEntityPortraitRequest setQuestion(String question) {
        this.question = question;
        return this;
    }
    public String getQuestion() {
        return this.question;
    }

    public ReflectEntityPortraitRequest setResponseSchema(java.util.Map<String, ?> responseSchema) {
        this.responseSchema = responseSchema;
        return this;
    }
    public java.util.Map<String, ?> getResponseSchema() {
        return this.responseSchema;
    }

}
