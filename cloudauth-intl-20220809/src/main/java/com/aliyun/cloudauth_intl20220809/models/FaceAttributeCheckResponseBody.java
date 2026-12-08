// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class FaceAttributeCheckResponseBody extends TeaModel {
    @NameInMap("Code")
    public String code;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Result")
    public FaceAttributeCheckResponseBodyResult result;

    public static FaceAttributeCheckResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FaceAttributeCheckResponseBody self = new FaceAttributeCheckResponseBody();
        return TeaModel.build(map, self);
    }

    public FaceAttributeCheckResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public FaceAttributeCheckResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public FaceAttributeCheckResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public FaceAttributeCheckResponseBody setResult(FaceAttributeCheckResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public FaceAttributeCheckResponseBodyResult getResult() {
        return this.result;
    }

    public static class FaceAttributeCheckResponseBodyResult extends TeaModel {
        @NameInMap("FaceAttributeInfo")
        public String faceAttributeInfo;

        @NameInMap("Passed")
        public String passed;

        @NameInMap("SubCode")
        public String subCode;

        @NameInMap("TransactionId")
        public String transactionId;

        public static FaceAttributeCheckResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            FaceAttributeCheckResponseBodyResult self = new FaceAttributeCheckResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public FaceAttributeCheckResponseBodyResult setFaceAttributeInfo(String faceAttributeInfo) {
            this.faceAttributeInfo = faceAttributeInfo;
            return this;
        }
        public String getFaceAttributeInfo() {
            return this.faceAttributeInfo;
        }

        public FaceAttributeCheckResponseBodyResult setPassed(String passed) {
            this.passed = passed;
            return this;
        }
        public String getPassed() {
            return this.passed;
        }

        public FaceAttributeCheckResponseBodyResult setSubCode(String subCode) {
            this.subCode = subCode;
            return this;
        }
        public String getSubCode() {
            return this.subCode;
        }

        public FaceAttributeCheckResponseBodyResult setTransactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }
        public String getTransactionId() {
            return this.transactionId;
        }

    }

}
