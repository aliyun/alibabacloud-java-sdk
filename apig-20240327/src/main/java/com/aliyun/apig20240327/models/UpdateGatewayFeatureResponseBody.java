// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateGatewayFeatureResponseBody extends TeaModel {
    /**
     * <p>The response status code. Ok is returned if the request succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The response message that indicates the request processing result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID used to track the call.</p>
     * 
     * <strong>example:</strong>
     * <p>043360DA-ED3B-5386-9B7A-D94DECF99A30</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateGatewayFeatureResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateGatewayFeatureResponseBody self = new UpdateGatewayFeatureResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateGatewayFeatureResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateGatewayFeatureResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateGatewayFeatureResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
