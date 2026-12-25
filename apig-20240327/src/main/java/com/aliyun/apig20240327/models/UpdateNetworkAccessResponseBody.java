// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateNetworkAccessResponseBody extends TeaModel {
    /**
     * <p>The response status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The change result of the multi-tenant gateway. A successful request only indicates that the request is accepted or the original operation is returned. Check whether the status in the summary is Succeeded to confirm completion. The original response is retained for common gateways.</p>
     */
    @NameInMap("data")
    public UpdateNetworkAccessResponseBodyData data;

    /**
     * <p>The response message.</p>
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
     * <p>019F3F7D-9EC4-5F8B-A3F7-97E1369C31BD</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateNetworkAccessResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateNetworkAccessResponseBody self = new UpdateNetworkAccessResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateNetworkAccessResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateNetworkAccessResponseBody setData(UpdateNetworkAccessResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateNetworkAccessResponseBodyData getData() {
        return this.data;
    }

    public UpdateNetworkAccessResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateNetworkAccessResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class UpdateNetworkAccessResponseBodyData extends TeaModel {
        @NameInMap("networkAccessOperation")
        public GatewayNetworkAccessOperation networkAccessOperation;

        public static UpdateNetworkAccessResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateNetworkAccessResponseBodyData self = new UpdateNetworkAccessResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateNetworkAccessResponseBodyData setNetworkAccessOperation(GatewayNetworkAccessOperation networkAccessOperation) {
            this.networkAccessOperation = networkAccessOperation;
            return this;
        }
        public GatewayNetworkAccessOperation getNetworkAccessOperation() {
            return this.networkAccessOperation;
        }

    }

}
