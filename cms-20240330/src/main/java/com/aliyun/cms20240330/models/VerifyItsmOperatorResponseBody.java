// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class VerifyItsmOperatorResponseBody extends TeaModel {
    /**
     * <p>The operator information returned after the verification code is verified. The information includes the operator name and operation token.</p>
     */
    @NameInMap("data")
    public VerifyItsmOperatorResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-47A8-9B01-C2D3E4F56789</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static VerifyItsmOperatorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        VerifyItsmOperatorResponseBody self = new VerifyItsmOperatorResponseBody();
        return TeaModel.build(map, self);
    }

    public VerifyItsmOperatorResponseBody setData(VerifyItsmOperatorResponseBodyData data) {
        this.data = data;
        return this;
    }
    public VerifyItsmOperatorResponseBodyData getData() {
        return this.data;
    }

    public VerifyItsmOperatorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class VerifyItsmOperatorResponseBodyData extends TeaModel {
        /**
         * <p>The name of the contact who passed the verification code check.</p>
         * 
         * <strong>example:</strong>
         * <p>Li Ming</p>
         */
        @NameInMap("operator")
        public String operator;

        /**
         * <p>The operation token issued after the verification code is verified. This token is used to identify the operator in subsequent event operations.</p>
         * 
         * <strong>example:</strong>
         * <p>[REDACTED JWT]</p>
         */
        @NameInMap("token")
        public String token;

        public static VerifyItsmOperatorResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            VerifyItsmOperatorResponseBodyData self = new VerifyItsmOperatorResponseBodyData();
            return TeaModel.build(map, self);
        }

        public VerifyItsmOperatorResponseBodyData setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public VerifyItsmOperatorResponseBodyData setToken(String token) {
            this.token = token;
            return this;
        }
        public String getToken() {
            return this.token;
        }

    }

}
