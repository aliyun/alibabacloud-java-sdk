// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SendItsmVerifyCodeResponseBody extends TeaModel {
    /**
     * <p>The processing result of the request to send the verification code. If the request is processed successfully, <code>success</code> is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>01A2B345-678C-4DEF-8A90-BC1234567DEF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static SendItsmVerifyCodeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SendItsmVerifyCodeResponseBody self = new SendItsmVerifyCodeResponseBody();
        return TeaModel.build(map, self);
    }

    public SendItsmVerifyCodeResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SendItsmVerifyCodeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
