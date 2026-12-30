// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ChangeGatewayChargeTypeResponseBody extends TeaModel {
    /**
     * <p>The response code. Ok is returned if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The response message, which describes the request processing result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DC7A7D5B-13A7-5D71-95B5-75C2F8C4B5E5</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ChangeGatewayChargeTypeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ChangeGatewayChargeTypeResponseBody self = new ChangeGatewayChargeTypeResponseBody();
        return TeaModel.build(map, self);
    }

    public ChangeGatewayChargeTypeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ChangeGatewayChargeTypeResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ChangeGatewayChargeTypeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
