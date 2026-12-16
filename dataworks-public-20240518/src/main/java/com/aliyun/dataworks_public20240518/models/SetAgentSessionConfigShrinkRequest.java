// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class SetAgentSessionConfigShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the caller request.</p>
     * 
     * <strong>example:</strong>
     * <p>session-config-set-001</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The JSON-RPC version.</p>
     * 
     * <strong>example:</strong>
     * <p>2.0</p>
     */
    @NameInMap("Jsonrpc")
    public String jsonrpc;

    /**
     * <p>The session configuration update request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Params")
    public String paramsShrink;

    public static SetAgentSessionConfigShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SetAgentSessionConfigShrinkRequest self = new SetAgentSessionConfigShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SetAgentSessionConfigShrinkRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public SetAgentSessionConfigShrinkRequest setJsonrpc(String jsonrpc) {
        this.jsonrpc = jsonrpc;
        return this;
    }
    public String getJsonrpc() {
        return this.jsonrpc;
    }

    public SetAgentSessionConfigShrinkRequest setParamsShrink(String paramsShrink) {
        this.paramsShrink = paramsShrink;
        return this;
    }
    public String getParamsShrink() {
        return this.paramsShrink;
    }

}
