// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class AddressVerifyProResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <strong>example:</strong>
     * <p>01A1E751-1CB0-5133-AD39-3AC838F30784</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Result")
    public AddressVerifyProResponseBodyResult result;

    public static AddressVerifyProResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddressVerifyProResponseBody self = new AddressVerifyProResponseBody();
        return TeaModel.build(map, self);
    }

    public AddressVerifyProResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public AddressVerifyProResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public AddressVerifyProResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AddressVerifyProResponseBody setResult(AddressVerifyProResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public AddressVerifyProResponseBodyResult getResult() {
        return this.result;
    }

    public static class AddressVerifyProResponseBodyResult extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BizCode")
        public String bizCode;

        /**
         * <strong>example:</strong>
         * <p>hksb7ba1b28130d24e015d694361****</p>
         */
        @NameInMap("TransactionId")
        public String transactionId;

        public static AddressVerifyProResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            AddressVerifyProResponseBodyResult self = new AddressVerifyProResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public AddressVerifyProResponseBodyResult setBizCode(String bizCode) {
            this.bizCode = bizCode;
            return this;
        }
        public String getBizCode() {
            return this.bizCode;
        }

        public AddressVerifyProResponseBodyResult setTransactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }
        public String getTransactionId() {
            return this.transactionId;
        }

    }

}
