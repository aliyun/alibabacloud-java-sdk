// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetAgentFilePreviewResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of previewing the text file of the agent.</p>
     */
    @NameInMap("data")
    public GetAgentFilePreviewResponseBodyData data;

    /**
     * <p>The HTTP status code returned by the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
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

    public static GetAgentFilePreviewResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAgentFilePreviewResponseBody self = new GetAgentFilePreviewResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAgentFilePreviewResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetAgentFilePreviewResponseBody setData(GetAgentFilePreviewResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAgentFilePreviewResponseBodyData getData() {
        return this.data;
    }

    public GetAgentFilePreviewResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetAgentFilePreviewResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetAgentFilePreviewResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAgentFilePreviewResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetAgentFilePreviewResponseBodyData extends TeaModel {
        /**
         * <p>The plain text content of the previewed file.</p>
         * 
         * <strong>example:</strong>
         * <h1>Agent Files</h1>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The path of the entry in the selected file space. Directory paths end with a forward slash (/).</p>
         * 
         * <strong>example:</strong>
         * <p>/data/notes.txt</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Indicates whether only a portion of the file content is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("truncated")
        public Boolean truncated;

        public static GetAgentFilePreviewResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAgentFilePreviewResponseBodyData self = new GetAgentFilePreviewResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAgentFilePreviewResponseBodyData setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public GetAgentFilePreviewResponseBodyData setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetAgentFilePreviewResponseBodyData setTruncated(Boolean truncated) {
            this.truncated = truncated;
            return this;
        }
        public Boolean getTruncated() {
            return this.truncated;
        }

    }

}
