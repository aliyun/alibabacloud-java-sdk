// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class InvokeGymActionRequest extends TeaModel {
    /**
     * <p>The name of the gym action. Currently, only smoke is supported, which asynchronously triggers a cloud smoke test.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>smoke</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The extended parameters for the action. When the action is set to smoke, the following parameters are supported: sampleInput (a JSON object or string) and force (a Boolean value, default value: false).</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;sampleInput&quot;:{&quot;query&quot;:&quot;Return the connectivity self-check response&quot;},&quot;force&quot;:false}</p>
     */
    @NameInMap("params")
    public java.util.Map<String, ?> params;

    /**
     * <p>The optional trigger ID for the action. The ID must be 1 to 64 characters in length and is deduplicated within 24 hours. If you omit this parameter, the server generates the ID.</p>
     * 
     * <strong>example:</strong>
     * <p>smoke-001</p>
     */
    @NameInMap("triggerId")
    public String triggerId;

    /**
     * <p>The optional client token for idempotency. The token can contain up to 64 ASCII characters.</p>
     * 
     * <strong>example:</strong>
     * <p>gym-action-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static InvokeGymActionRequest build(java.util.Map<String, ?> map) throws Exception {
        InvokeGymActionRequest self = new InvokeGymActionRequest();
        return TeaModel.build(map, self);
    }

    public InvokeGymActionRequest setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public InvokeGymActionRequest setParams(java.util.Map<String, ?> params) {
        this.params = params;
        return this;
    }
    public java.util.Map<String, ?> getParams() {
        return this.params;
    }

    public InvokeGymActionRequest setTriggerId(String triggerId) {
        this.triggerId = triggerId;
        return this;
    }
    public String getTriggerId() {
        return this.triggerId;
    }

    public InvokeGymActionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}
