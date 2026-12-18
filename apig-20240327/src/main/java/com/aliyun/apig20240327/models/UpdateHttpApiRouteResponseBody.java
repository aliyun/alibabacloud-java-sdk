// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateHttpApiRouteResponseBody extends TeaModel {
    /**
     * <p>The response status code. Ok is returned if the request is successful.</p>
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
     * <p>The ID of the request, which is used to track the call.</p>
     * 
     * <strong>example:</strong>
     * <p>CBEEB8C1-108E-50F0-9BEA-DED79553C309</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateHttpApiRouteResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateHttpApiRouteResponseBody self = new UpdateHttpApiRouteResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateHttpApiRouteResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateHttpApiRouteResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateHttpApiRouteResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
