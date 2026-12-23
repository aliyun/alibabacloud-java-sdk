// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class DeleteAgentSessionResponseBody extends TeaModel {
    /**
     * <p>The POP response code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>Indicates whether the CodeAgent sandbox session was successfully deleted.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("deleted")
    public Boolean deleted;

    /**
     * <p>The details of the deletion result returned by CodeAgent.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;success&quot;:true,&quot;message&quot;:&quot;Session exampleSessionId was deleted (state=Conv Idle, sandbox=sandbox-example)&quot;}</p>
     */
    @NameInMap("detail")
    public java.util.Map<String, ?> detail;

    /**
     * <p>The identifier of the CodeAgent environment where the delete operation was actually performed.</p>
     * 
     * <strong>example:</strong>
     * <p>prod</p>
     */
    @NameInMap("env")
    public String env;

    /**
     * <p>The response message. The value is success if the request is successful, or an error description if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID, used for Tracing Analysis and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The ID of the session for which the delete operation was performed.</p>
     * 
     * <strong>example:</strong>
     * <p>exampleSessionId</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    public static DeleteAgentSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteAgentSessionResponseBody self = new DeleteAgentSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteAgentSessionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DeleteAgentSessionResponseBody setDeleted(Boolean deleted) {
        this.deleted = deleted;
        return this;
    }
    public Boolean getDeleted() {
        return this.deleted;
    }

    public DeleteAgentSessionResponseBody setDetail(java.util.Map<String, ?> detail) {
        this.detail = detail;
        return this;
    }
    public java.util.Map<String, ?> getDetail() {
        return this.detail;
    }

    public DeleteAgentSessionResponseBody setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public DeleteAgentSessionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DeleteAgentSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteAgentSessionResponseBody setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

}
