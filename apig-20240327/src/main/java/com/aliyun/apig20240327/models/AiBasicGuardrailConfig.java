// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class AiBasicGuardrailConfig extends TeaModel {
    /**
     * <p>The read-only display eligibility, which is calculated by the server based on instance capabilities, regional canary releases, and existing configurations. A value of true indicates that the entry can be displayed, and false indicates that it is not displayed. This value does not indicate that the protection is enabled or published successfully. The client does not need to set this value. It is ignored and not saved when passed back.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("display")
    public Boolean display;

    /**
     * <p>Specifies whether to enable basic security detection for model responses. A value of true indicates that the detection is enabled, and false indicates that it is disabled. The field is updated only when a Boolean value is explicitly submitted. If the field is omitted or null is passed, the saved value is retained. If this field has not been saved, response detection is enabled by default at runtime. The overall policy is still controlled by the outer enable field.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("responseEnabled")
    public Boolean responseEnabled;

    /**
     * <p>The response detection mode, which only processes the exact string async. The mode is updated only when async is explicitly submitted. Other values, empty strings, null, or omissions do not modify the saved mode. If no mode is saved, x-ai-guard-response-mode is not delivered. async is an example of an optional configuration, not a default value.</p>
     * 
     * <strong>example:</strong>
     * <p>async</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("responseMode")
    public String responseMode;

    public static AiBasicGuardrailConfig build(java.util.Map<String, ?> map) throws Exception {
        AiBasicGuardrailConfig self = new AiBasicGuardrailConfig();
        return TeaModel.build(map, self);
    }

    public AiBasicGuardrailConfig setDisplay(Boolean display) {
        this.display = display;
        return this;
    }
    public Boolean getDisplay() {
        return this.display;
    }

    public AiBasicGuardrailConfig setResponseEnabled(Boolean responseEnabled) {
        this.responseEnabled = responseEnabled;
        return this;
    }
    public Boolean getResponseEnabled() {
        return this.responseEnabled;
    }

    public AiBasicGuardrailConfig setResponseMode(String responseMode) {
        this.responseMode = responseMode;
        return this;
    }
    public String getResponseMode() {
        return this.responseMode;
    }

}
