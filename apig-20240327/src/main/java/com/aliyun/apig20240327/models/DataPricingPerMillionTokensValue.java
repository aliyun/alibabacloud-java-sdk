// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class DataPricingPerMillionTokensValue extends TeaModel {
    /**
     * <p>The input (cache miss).</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("input")
    public Double input;

    /**
     * <p>The credits unit price per million output tokens.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("output")
    public Double output;

    /**
     * <p>The input (cache hit).</p>
     * 
     * <strong>example:</strong>
     * <p>0.5</p>
     */
    @NameInMap("cachedInput")
    public Double cachedInput;

    public static DataPricingPerMillionTokensValue build(java.util.Map<String, ?> map) throws Exception {
        DataPricingPerMillionTokensValue self = new DataPricingPerMillionTokensValue();
        return TeaModel.build(map, self);
    }

    public DataPricingPerMillionTokensValue setInput(Double input) {
        this.input = input;
        return this;
    }
    public Double getInput() {
        return this.input;
    }

    public DataPricingPerMillionTokensValue setOutput(Double output) {
        this.output = output;
        return this;
    }
    public Double getOutput() {
        return this.output;
    }

    public DataPricingPerMillionTokensValue setCachedInput(Double cachedInput) {
        this.cachedInput = cachedInput;
        return this;
    }
    public Double getCachedInput() {
        return this.cachedInput;
    }

}
