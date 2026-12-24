// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qualitycheck20190115.models;

import com.aliyun.tea.*;

public class RunDecisionModelRequest extends TeaModel {
    /**
     * <p>The model input. Specify a JSON object that contains the shared context <code>state</code> and the question set <code>questions</code>. You can submit 1 to 16 questions at a time. The example in the table only determines the refund status. For the combined usage of the three question types, refer to the supplementary description of request parameters below.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;state&quot;:&quot;Agent: I have processed your refund, and the funds have been credited to your account.&quot;,&quot;questions&quot;:{&quot;refund&quot;:{&quot;type&quot;:&quot;choice&quot;,&quot;instructions&quot;:&quot;Has the agent completed the refund?&quot;,&quot;criteria&quot;:{&quot;Refunded&quot;:&quot;The refund has been credited to the account.&quot;,&quot;Not refunded&quot;:&quot;The refund has not been completed.&quot;}}}}</p>
     */
    @NameInMap("Input")
    public Object input;

    /**
     * <p>The decision model specification. Explicitly specify <code>JEV_PLUS</code> or <code>JEV_TURBO</code> in the request.</p>
     * 
     * <strong>example:</strong>
     * <p>JEV_PLUS</p>
     */
    @NameInMap("ModelCode")
    public String modelCode;

    public static RunDecisionModelRequest build(java.util.Map<String, ?> map) throws Exception {
        RunDecisionModelRequest self = new RunDecisionModelRequest();
        return TeaModel.build(map, self);
    }

    public RunDecisionModelRequest setInput(Object input) {
        this.input = input;
        return this;
    }
    public Object getInput() {
        return this.input;
    }

    public RunDecisionModelRequest setModelCode(String modelCode) {
        this.modelCode = modelCode;
        return this;
    }
    public String getModelCode() {
        return this.modelCode;
    }

}
