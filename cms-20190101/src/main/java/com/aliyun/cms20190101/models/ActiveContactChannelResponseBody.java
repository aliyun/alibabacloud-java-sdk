// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class ActiveContactChannelResponseBody extends TeaModel {
    /**
     * <p>The business result code of the activation request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The description of the processing result for the activation request. This field may be omitted if the activation is successful. The example only illustrates the meaning of success, and the actual text is subject to the response. Use the Success field to determine whether the activation was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID, which is used to track the processing status of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-5E6F-4789-8ABC-0123456789AB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the activation was successful. A value of <code>true</code> indicates success.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ActiveContactChannelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ActiveContactChannelResponseBody self = new ActiveContactChannelResponseBody();
        return TeaModel.build(map, self);
    }

    public ActiveContactChannelResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ActiveContactChannelResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ActiveContactChannelResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ActiveContactChannelResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
