// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class RefreshAgentFileUsageResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of refreshing the file space usage of the agent.</p>
     */
    @NameInMap("data")
    public RefreshAgentFileUsageResponseBodyData data;

    /**
     * <p>The HTTP status code returned by the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>202</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the call result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request, which can be used to locate the call record.</p>
     * 
     * <strong>example:</strong>
     * <p>req-example</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static RefreshAgentFileUsageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RefreshAgentFileUsageResponseBody self = new RefreshAgentFileUsageResponseBody();
        return TeaModel.build(map, self);
    }

    public RefreshAgentFileUsageResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public RefreshAgentFileUsageResponseBody setData(RefreshAgentFileUsageResponseBodyData data) {
        this.data = data;
        return this;
    }
    public RefreshAgentFileUsageResponseBodyData getData() {
        return this.data;
    }

    public RefreshAgentFileUsageResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public RefreshAgentFileUsageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public RefreshAgentFileUsageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public RefreshAgentFileUsageResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class RefreshAgentFileUsageResponseBodyData extends TeaModel {
        /**
         * <p>The identifier of the capacity refresh, which can be used to match the refresh in subsequent usage queries.</p>
         * 
         * <strong>example:</strong>
         * <p>r1</p>
         */
        @NameInMap("refreshId")
        public String refreshId;

        public static RefreshAgentFileUsageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            RefreshAgentFileUsageResponseBodyData self = new RefreshAgentFileUsageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public RefreshAgentFileUsageResponseBodyData setRefreshId(String refreshId) {
            this.refreshId = refreshId;
            return this;
        }
        public String getRefreshId() {
            return this.refreshId;
        }

    }

}
