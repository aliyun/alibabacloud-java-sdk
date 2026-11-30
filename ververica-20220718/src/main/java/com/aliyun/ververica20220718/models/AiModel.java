// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class AiModel extends TeaModel {
    /**
     * <p>The comment on the AI model.</p>
     * 
     * <strong>example:</strong>
     * <p>Order prediction model</p>
     */
    @NameInMap("comment")
    public String comment;

    /**
     * <p>The input data structure of the AI model.</p>
     */
    @NameInMap("inputSchema")
    public Schema inputSchema;

    /**
     * <p>The name of the AI model.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>order_prediction</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The configuration items of the AI model.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;key&quot;:&quot;value&quot;}</p>
     */
    @NameInMap("options")
    public java.util.Map<String, String> options;

    /**
     * <p>The output data structure of the AI model.</p>
     */
    @NameInMap("outputSchema")
    public Schema outputSchema;

    public static AiModel build(java.util.Map<String, ?> map) throws Exception {
        AiModel self = new AiModel();
        return TeaModel.build(map, self);
    }

    public AiModel setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public AiModel setInputSchema(Schema inputSchema) {
        this.inputSchema = inputSchema;
        return this;
    }
    public Schema getInputSchema() {
        return this.inputSchema;
    }

    public AiModel setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AiModel setOptions(java.util.Map<String, String> options) {
        this.options = options;
        return this;
    }
    public java.util.Map<String, String> getOptions() {
        return this.options;
    }

    public AiModel setOutputSchema(Schema outputSchema) {
        this.outputSchema = outputSchema;
        return this;
    }
    public Schema getOutputSchema() {
        return this.outputSchema;
    }

}
