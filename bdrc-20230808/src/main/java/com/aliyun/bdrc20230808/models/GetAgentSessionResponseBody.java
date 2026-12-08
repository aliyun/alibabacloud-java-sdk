// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class GetAgentSessionResponseBody extends TeaModel {
    /**
     * <p>The session details.</p>
     */
    @NameInMap("Data")
    public GetAgentSessionResponseBodyData data;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAgentSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAgentSessionResponseBody self = new GetAgentSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAgentSessionResponseBody setData(GetAgentSessionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAgentSessionResponseBodyData getData() {
        return this.data;
    }

    public GetAgentSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAgentSessionResponseBodyData extends TeaModel {
        /**
         * <p>The archiving time in epoch seconds. A value of 0 indicates that the session is not archived.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ArchivedTime")
        public Long archivedTime;

        /**
         * <p>The creation time in epoch seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1764835200</p>
         */
        @NameInMap("CreatedTime")
        public Long createdTime;

        /**
         * <p>The last message time in epoch seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1764835200</p>
         */
        @NameInMap("LastMessageTime")
        public Long lastMessageTime;

        /**
         * <p>The session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sess_00***i62s</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>The session title.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS file *** consultation</p>
         */
        @NameInMap("Title")
        public String title;

        public static GetAgentSessionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAgentSessionResponseBodyData self = new GetAgentSessionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAgentSessionResponseBodyData setArchivedTime(Long archivedTime) {
            this.archivedTime = archivedTime;
            return this;
        }
        public Long getArchivedTime() {
            return this.archivedTime;
        }

        public GetAgentSessionResponseBodyData setCreatedTime(Long createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public Long getCreatedTime() {
            return this.createdTime;
        }

        public GetAgentSessionResponseBodyData setLastMessageTime(Long lastMessageTime) {
            this.lastMessageTime = lastMessageTime;
            return this;
        }
        public Long getLastMessageTime() {
            return this.lastMessageTime;
        }

        public GetAgentSessionResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public GetAgentSessionResponseBodyData setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

}
