// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateSecurityGroupMappingResponseBody extends TeaModel {
    /**
     * <p>The return code. The value is 200 for a successful call, or a numeric string corresponding to the error code for a failed call.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The return message. The value is successful for a successful call, or the error description for a failed call.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID. It is generated and passed through by the POP gateway for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The security group mapping ID.</p>
     * 
     * <strong>example:</strong>
     * <p>nm-000s6m4oayoga6446ago</p>
     */
    @NameInMap("SecurityGroupMappingId")
    public String securityGroupMappingId;

    /**
     * <p>Indicates whether the call is successful. If the value is false, the gateway maps the response to an API error based on the Code and Message values.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CreateSecurityGroupMappingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSecurityGroupMappingResponseBody self = new CreateSecurityGroupMappingResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSecurityGroupMappingResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateSecurityGroupMappingResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateSecurityGroupMappingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateSecurityGroupMappingResponseBody setSecurityGroupMappingId(String securityGroupMappingId) {
        this.securityGroupMappingId = securityGroupMappingId;
        return this;
    }
    public String getSecurityGroupMappingId() {
        return this.securityGroupMappingId;
    }

    public CreateSecurityGroupMappingResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
