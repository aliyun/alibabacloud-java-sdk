// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateNetworkMappingResponseBody extends TeaModel {
    /**
     * <p>The return code. The value is 200 if the call is successful, or a numeric string representing the error code if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The return message. The value is successful if the call is successful, or the error description if the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the network mapping.</p>
     * 
     * <strong>example:</strong>
     * <p>nm-000lzfxh3rh93zxxz39h</p>
     */
    @NameInMap("NetworkMappingId")
    public String networkMappingId;

    /**
     * <p>The ID of the request. The ID is generated and passed through by the POP gateway for troubleshooting.</p>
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

    public static CreateNetworkMappingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateNetworkMappingResponseBody self = new CreateNetworkMappingResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateNetworkMappingResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateNetworkMappingResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateNetworkMappingResponseBody setNetworkMappingId(String networkMappingId) {
        this.networkMappingId = networkMappingId;
        return this;
    }
    public String getNetworkMappingId() {
        return this.networkMappingId;
    }

    public CreateNetworkMappingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateNetworkMappingResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
