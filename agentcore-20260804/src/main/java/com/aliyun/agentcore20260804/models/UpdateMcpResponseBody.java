// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateMcpResponseBody extends TeaModel {
    /**
     * <p>The business status code.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The update result.</p>
     */
    @NameInMap("data")
    public UpdateMcpResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>Request processed successfully</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-47A8-90AB-CDEF12345678</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static UpdateMcpResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateMcpResponseBody self = new UpdateMcpResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateMcpResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateMcpResponseBody setData(UpdateMcpResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateMcpResponseBodyData getData() {
        return this.data;
    }

    public UpdateMcpResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateMcpResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateMcpResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateMcpResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateMcpResponseBodyData extends TeaModel {
        /**
         * <p>The applied revision.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("appliedRevision")
        public Long appliedRevision;

        /**
         * <p>The MCP service ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-server-virtual-1</p>
         */
        @NameInMap("mcpServerId")
        public String mcpServerId;

        /**
         * <p>The publish task ID.</p>
         * 
         * <strong>example:</strong>
         * <p>task-1234567890</p>
         */
        @NameInMap("operationTaskId")
        public String operationTaskId;

        /**
         * <p>The target revision.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("revision")
        public Long revision;

        /**
         * <p>The resource status.</p>
         * 
         * <strong>example:</strong>
         * <p>UPDATING</p>
         */
        @NameInMap("status")
        public String status;

        public static UpdateMcpResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateMcpResponseBodyData self = new UpdateMcpResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateMcpResponseBodyData setAppliedRevision(Long appliedRevision) {
            this.appliedRevision = appliedRevision;
            return this;
        }
        public Long getAppliedRevision() {
            return this.appliedRevision;
        }

        public UpdateMcpResponseBodyData setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        public UpdateMcpResponseBodyData setOperationTaskId(String operationTaskId) {
            this.operationTaskId = operationTaskId;
            return this;
        }
        public String getOperationTaskId() {
            return this.operationTaskId;
        }

        public UpdateMcpResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public UpdateMcpResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
