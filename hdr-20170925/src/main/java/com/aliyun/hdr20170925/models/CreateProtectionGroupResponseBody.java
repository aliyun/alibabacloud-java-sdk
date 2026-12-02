// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateProtectionGroupResponseBody extends TeaModel {
    /**
     * <p>The return code. The value is 200 if the call is successful, or a numeric string representing the error code if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The return message. The value is successful if the call is successful, or an error description if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the protection group.</p>
     * 
     * <strong>example:</strong>
     * <p>pg-000dr7p9vj91vrpprv19</p>
     */
    @NameInMap("ProtectionGroupId")
    public String protectionGroupId;

    /**
     * <p>The request ID. This ID is generated and passed through by the POP gateway for troubleshooting.</p>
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

    public static CreateProtectionGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateProtectionGroupResponseBody self = new CreateProtectionGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateProtectionGroupResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateProtectionGroupResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateProtectionGroupResponseBody setProtectionGroupId(String protectionGroupId) {
        this.protectionGroupId = protectionGroupId;
        return this;
    }
    public String getProtectionGroupId() {
        return this.protectionGroupId;
    }

    public CreateProtectionGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateProtectionGroupResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
