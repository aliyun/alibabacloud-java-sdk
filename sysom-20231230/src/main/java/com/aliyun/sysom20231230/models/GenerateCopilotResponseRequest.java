// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class GenerateCopilotResponseRequest extends TeaModel {
    /**
     * <p>Specifies the input parameters for the Copilot LLM service. Convert the standard LLM API input parameter dictionary to a string and assign it to llmParamString.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;{&quot;model&quot;:&quot;Qwen-7B-Chat&quot;,&quot;temperature&quot;:0.9,&quot;max_tokens&quot;:1000,&quot;top_p&quot;:1,&quot;frequency_penalty&quot;:0.0,&quot;presence_penalty&quot;:0.6,&quot;messages&quot;:[{&quot;role&quot;:&quot;user&quot;,&quot;content&quot;:&quot;I am an OS engineer&quot;},{&quot;role&quot;:&quot;assistant&quot;,&quot;content&quot;:&quot;Hello. I am an AI language model, and I am happy to help you. How can I assist you?&quot;},{&quot;role&quot;:&quot;user&quot;,&quot;content&quot;:&quot;Do you know what Alinux is?&quot;}]}&quot;</p>
     */
    @NameInMap("llmParamString")
    public String llmParamString;

    public static GenerateCopilotResponseRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateCopilotResponseRequest self = new GenerateCopilotResponseRequest();
        return TeaModel.build(map, self);
    }

    public GenerateCopilotResponseRequest setLlmParamString(String llmParamString) {
        this.llmParamString = llmParamString;
        return this;
    }
    public String getLlmParamString() {
        return this.llmParamString;
    }

}
