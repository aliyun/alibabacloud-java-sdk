// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class CreateContextDatabaseSyncJobResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public CreateContextDatabaseSyncJobResponseBodyData data;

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
     * <p>Sample value</p>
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

    public static CreateContextDatabaseSyncJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateContextDatabaseSyncJobResponseBody self = new CreateContextDatabaseSyncJobResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateContextDatabaseSyncJobResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateContextDatabaseSyncJobResponseBody setData(CreateContextDatabaseSyncJobResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateContextDatabaseSyncJobResponseBodyData getData() {
        return this.data;
    }

    public CreateContextDatabaseSyncJobResponseBody setHttpStatusCode(Long httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Long getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateContextDatabaseSyncJobResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateContextDatabaseSyncJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateContextDatabaseSyncJobResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateContextDatabaseSyncJobResponseBodyData extends TeaModel {
        /**
         * <p>The task ID, which is a system-generated UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        @NameInMap("Id")
        public String id;

        public static CreateContextDatabaseSyncJobResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateContextDatabaseSyncJobResponseBodyData self = new CreateContextDatabaseSyncJobResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateContextDatabaseSyncJobResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

    }

}
