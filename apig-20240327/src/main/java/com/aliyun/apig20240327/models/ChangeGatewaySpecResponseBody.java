// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ChangeGatewaySpecResponseBody extends TeaModel {
    /**
     * <p>Ok indicates that the transaction has been accepted. If the call fails, handle the error based on the HTTP status code and specific error code.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>Returned when the order ID can be determined, and contains the string orderId. Omitted when the transaction is accepted but the order ID cannot be determined.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;orderId&quot;:&quot;2000000000000001&quot;}</p>
     */
    @NameInMap("data")
    public ChangeGatewaySpecResponseBodyData data;

    /**
     * <p>The specific cause returned when the call fails. This field is omitted in a successful response. The example shows the error description returned when the specified gateway does not exist.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified gateway is not found.</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier for this API call. You can provide this ID when troubleshooting request issues.</p>
     * 
     * <strong>example:</strong>
     * <p>6E3C4A29-B3D1-4D51-A35E-904B077F21BC</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ChangeGatewaySpecResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ChangeGatewaySpecResponseBody self = new ChangeGatewaySpecResponseBody();
        return TeaModel.build(map, self);
    }

    public ChangeGatewaySpecResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ChangeGatewaySpecResponseBody setData(ChangeGatewaySpecResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ChangeGatewaySpecResponseBodyData getData() {
        return this.data;
    }

    public ChangeGatewaySpecResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ChangeGatewaySpecResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ChangeGatewaySpecResponseBodyData extends TeaModel {
        /**
         * <p>Optional. Returned when the transaction is accepted and the unique order ID can be determined. If omitted, you can query the order in the Order Center by gateway instance and submission time.</p>
         * 
         * <strong>example:</strong>
         * <p>2000000000000001</p>
         */
        @NameInMap("orderId")
        public String orderId;

        public static ChangeGatewaySpecResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ChangeGatewaySpecResponseBodyData self = new ChangeGatewaySpecResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ChangeGatewaySpecResponseBodyData setOrderId(String orderId) {
            this.orderId = orderId;
            return this;
        }
        public String getOrderId() {
            return this.orderId;
        }

    }

}
