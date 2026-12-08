// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ossagent20260622.models;

import com.aliyun.tea.*;

public class GetSessionContentRequest extends TeaModel {
    /**
     * <p>The name of the dedicated environment for the agent.</p>
     * 
     * <strong>example:</strong>
     * <p>poc</p>
     */
    @NameInMap("env")
    public String env;

    /**
     * <p>The session ID.</p>
     * 
     * <strong>example:</strong>
     * <p>UUID</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    public static GetSessionContentRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSessionContentRequest self = new GetSessionContentRequest();
        return TeaModel.build(map, self);
    }

    public GetSessionContentRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public GetSessionContentRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

}
