// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetAgentSessionConfigRequest extends TeaModel {
    /**
     * <p>The ID of the caller request.</p>
     * 
     * <strong>example:</strong>
     * <p>session-config-001</p>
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
     * <p>The session configuration query request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Params")
    public GetAgentSessionConfigRequestParams params;

    public static GetAgentSessionConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAgentSessionConfigRequest self = new GetAgentSessionConfigRequest();
        return TeaModel.build(map, self);
    }

    public GetAgentSessionConfigRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public GetAgentSessionConfigRequest setJsonrpc(String jsonrpc) {
        this.jsonrpc = jsonrpc;
        return this;
    }
    public String getJsonrpc() {
        return this.jsonrpc;
    }

    public GetAgentSessionConfigRequest setParams(GetAgentSessionConfigRequestParams params) {
        this.params = params;
        return this;
    }
    public GetAgentSessionConfigRequestParams getParams() {
        return this.params;
    }

    public static class GetAgentSessionConfigRequestParams extends TeaModel {
        /**
         * <p>The session ID returned by CreateAgentSession.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>4a2b5e2f-1385-4b0b-84bc-79c8f20c9ba3</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        public static GetAgentSessionConfigRequestParams build(java.util.Map<String, ?> map) throws Exception {
            GetAgentSessionConfigRequestParams self = new GetAgentSessionConfigRequestParams();
            return TeaModel.build(map, self);
        }

        public GetAgentSessionConfigRequestParams setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

    }

}
