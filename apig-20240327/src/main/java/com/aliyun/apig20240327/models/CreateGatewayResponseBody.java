// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class CreateGatewayResponseBody extends TeaModel {
    /**
     * <p>The response status code. Ok is returned when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The response data, which contains the ID of the newly created gateway.</p>
     */
    @NameInMap("data")
    public CreateGatewayResponseBodyData data;

    /**
     * <p>The response message, which describes the request processing result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID, which is used to track the current call.</p>
     * 
     * <strong>example:</strong>
     * <p>9CDE3E69-69C2-5402-83AD-ACA80B1AF35B</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CreateGatewayResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateGatewayResponseBody self = new CreateGatewayResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateGatewayResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateGatewayResponseBody setData(CreateGatewayResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateGatewayResponseBodyData getData() {
        return this.data;
    }

    public CreateGatewayResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateGatewayResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateGatewayResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the newly created gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-cq2vundlhtg***</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        public static CreateGatewayResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateGatewayResponseBodyData self = new CreateGatewayResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateGatewayResponseBodyData setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

    }

}
