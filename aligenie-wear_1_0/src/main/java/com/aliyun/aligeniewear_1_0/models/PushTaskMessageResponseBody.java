// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aligeniewear_1_0.models;

import com.aliyun.tea.*;

public class PushTaskMessageResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Result")
    public PushTaskMessageResponseBodyResult result;

    public static PushTaskMessageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PushTaskMessageResponseBody self = new PushTaskMessageResponseBody();
        return TeaModel.build(map, self);
    }

    public PushTaskMessageResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public PushTaskMessageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public PushTaskMessageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public PushTaskMessageResponseBody setResult(PushTaskMessageResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public PushTaskMessageResponseBodyResult getResult() {
        return this.result;
    }

    public static class PushTaskMessageResponseBodyResult extends TeaModel {
        @NameInMap("Accepted")
        public Boolean accepted;

        @NameInMap("FailCode")
        public String failCode;

        @NameInMap("MessageId")
        public String messageId;

        public static PushTaskMessageResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            PushTaskMessageResponseBodyResult self = new PushTaskMessageResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public PushTaskMessageResponseBodyResult setAccepted(Boolean accepted) {
            this.accepted = accepted;
            return this;
        }
        public Boolean getAccepted() {
            return this.accepted;
        }

        public PushTaskMessageResponseBodyResult setFailCode(String failCode) {
            this.failCode = failCode;
            return this;
        }
        public String getFailCode() {
            return this.failCode;
        }

        public PushTaskMessageResponseBodyResult setMessageId(String messageId) {
            this.messageId = messageId;
            return this;
        }
        public String getMessageId() {
            return this.messageId;
        }

    }

}
