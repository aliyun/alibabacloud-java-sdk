// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class CreateAgentSessionResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public CreateAgentSessionResponseBodyData data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateAgentSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAgentSessionResponseBody self = new CreateAgentSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAgentSessionResponseBody setData(CreateAgentSessionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateAgentSessionResponseBodyData getData() {
        return this.data;
    }

    public CreateAgentSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateAgentSessionResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the session.</p>
         * 
         * <strong>example:</strong>
         * <p>sess_00***i62s</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        public static CreateAgentSessionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentSessionResponseBodyData self = new CreateAgentSessionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateAgentSessionResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

    }

}
