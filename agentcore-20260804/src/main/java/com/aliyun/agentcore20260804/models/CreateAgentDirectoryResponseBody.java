// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateAgentDirectoryResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of creating an agent file directory.</p>
     */
    @NameInMap("data")
    public CreateAgentDirectoryResponseBodyData data;

    /**
     * <p>The HTTP status code returned for the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the call.</p>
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

    public static CreateAgentDirectoryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAgentDirectoryResponseBody self = new CreateAgentDirectoryResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAgentDirectoryResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateAgentDirectoryResponseBody setData(CreateAgentDirectoryResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateAgentDirectoryResponseBodyData getData() {
        return this.data;
    }

    public CreateAgentDirectoryResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateAgentDirectoryResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateAgentDirectoryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateAgentDirectoryResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateAgentDirectoryResponseBodyData extends TeaModel {
        /**
         * <p>The type of the entry. FILE indicates a file, and DIRECTORY indicates a directory.</p>
         * 
         * <strong>example:</strong>
         * <p>DIRECTORY</p>
         */
        @NameInMap("kind")
        public String kind;

        /**
         * <p>The full path of the new directory in the selected file space.</p>
         * 
         * <strong>example:</strong>
         * <p>/data/archive/</p>
         */
        @NameInMap("path")
        public String path;

        public static CreateAgentDirectoryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentDirectoryResponseBodyData self = new CreateAgentDirectoryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateAgentDirectoryResponseBodyData setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public CreateAgentDirectoryResponseBodyData setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

}
