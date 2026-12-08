// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class StartContextDatabaseSyncRunResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>Example value</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public StartContextDatabaseSyncRunResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("HttpStatusCode")
    public Long httpStatusCode;

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>Example value</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>id-001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static StartContextDatabaseSyncRunResponseBody build(java.util.Map<String, ?> map) throws Exception {
        StartContextDatabaseSyncRunResponseBody self = new StartContextDatabaseSyncRunResponseBody();
        return TeaModel.build(map, self);
    }

    public StartContextDatabaseSyncRunResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public StartContextDatabaseSyncRunResponseBody setData(StartContextDatabaseSyncRunResponseBodyData data) {
        this.data = data;
        return this;
    }
    public StartContextDatabaseSyncRunResponseBodyData getData() {
        return this.data;
    }

    public StartContextDatabaseSyncRunResponseBody setHttpStatusCode(Long httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Long getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public StartContextDatabaseSyncRunResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public StartContextDatabaseSyncRunResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public StartContextDatabaseSyncRunResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class StartContextDatabaseSyncRunResponseBodyData extends TeaModel {
        /**
         * <p>The run ID, which is a system-generated UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        @NameInMap("RunId")
        public String runId;

        public static StartContextDatabaseSyncRunResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            StartContextDatabaseSyncRunResponseBodyData self = new StartContextDatabaseSyncRunResponseBodyData();
            return TeaModel.build(map, self);
        }

        public StartContextDatabaseSyncRunResponseBodyData setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

    }

}
