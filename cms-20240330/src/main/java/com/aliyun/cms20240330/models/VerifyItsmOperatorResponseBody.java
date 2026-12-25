// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class VerifyItsmOperatorResponseBody extends TeaModel {
    @NameInMap("data")
    public VerifyItsmOperatorResponseBodyData data;

    /**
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
         * <strong>example:</strong>
         * <p>李明</p>
         */
        @NameInMap("operator")
        public String operator;

        /**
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
