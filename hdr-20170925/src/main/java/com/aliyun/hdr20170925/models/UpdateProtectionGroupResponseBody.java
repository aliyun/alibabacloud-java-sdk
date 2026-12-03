// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class UpdateProtectionGroupResponseBody extends TeaModel {
    /**
     * <p>The return code. The value is 200 if the call is successful. If the call fails, the value is a numeric string that corresponds to the error code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The return message. The value is successful if the call is successful. If the call fails, the value is the error description.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID. The ID is generated and passed through by the POP gateway for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful. If the value is false, the gateway maps the response to an API error based on the Code and Message values.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static UpdateProtectionGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateProtectionGroupResponseBody self = new UpdateProtectionGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateProtectionGroupResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateProtectionGroupResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateProtectionGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateProtectionGroupResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
