// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class SendAgentMessageResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public SendAgentMessageResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SendAgentMessageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SendAgentMessageResponseBody self = new SendAgentMessageResponseBody();
        return TeaModel.build(map, self);
    }

    public SendAgentMessageResponseBody setData(SendAgentMessageResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SendAgentMessageResponseBodyData getData() {
        return this.data;
    }

    public SendAgentMessageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SendAgentMessageResponseBodyData extends TeaModel {
        /**
         * <p>The event ID of the user message.</p>
         * 
         * <strong>example:</strong>
         * <p>evt_00***2gh8</p>
         */
        @NameInMap("EventId")
        public String eventId;

        public static SendAgentMessageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SendAgentMessageResponseBodyData self = new SendAgentMessageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SendAgentMessageResponseBodyData setEventId(String eventId) {
            this.eventId = eventId;
            return this;
        }
        public String getEventId() {
            return this.eventId;
        }

    }

}
