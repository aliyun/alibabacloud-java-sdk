// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class CpuHighAgentStreamResponseRequest extends TeaModel {
    /**
     * <p>Specifies the input parameters for the high CPU agent service. Convert the standard LLM API input parameter dictionary to a string and pass it in the llmParamString parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;llmParamString&quot;: &quot;{&quot;messages&quot;: [{&quot;role&quot;: &quot;user&quot;, &quot;content&quot;: &quot;Machine i-67890 of User12345 has high CPU usage in the last 2 minutes. Please analyze the cause based on the flame graph information of the last 2 minutes.&quot;}]}&quot;</p>
     */
    @NameInMap("llmParamString")
    public String llmParamString;

    public static CpuHighAgentStreamResponseRequest build(java.util.Map<String, ?> map) throws Exception {
        CpuHighAgentStreamResponseRequest self = new CpuHighAgentStreamResponseRequest();
        return TeaModel.build(map, self);
    }

    public CpuHighAgentStreamResponseRequest setLlmParamString(String llmParamString) {
        this.llmParamString = llmParamString;
        return this;
    }
    public String getLlmParamString() {
        return this.llmParamString;
    }

}
