// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aligeniewear_1_0.models;

import com.aliyun.tea.*;

public class PushMessageResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Result")
    public PushMessageResponseBodyResult result;

    public static PushMessageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PushMessageResponseBody self = new PushMessageResponseBody();
        return TeaModel.build(map, self);
    }

    public PushMessageResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public PushMessageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public PushMessageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public PushMessageResponseBody setResult(PushMessageResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public PushMessageResponseBodyResult getResult() {
        return this.result;
    }

    public static class PushMessageResponseBodyResult extends TeaModel {
        @NameInMap("Accepted")
        public Boolean accepted;

        @NameInMap("FailCode")
        public String failCode;

        @NameInMap("MessageId")
        public String messageId;

        public static PushMessageResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            PushMessageResponseBodyResult self = new PushMessageResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public PushMessageResponseBodyResult setAccepted(Boolean accepted) {
            this.accepted = accepted;
            return this;
        }
        public Boolean getAccepted() {
            return this.accepted;
        }

        public PushMessageResponseBodyResult setFailCode(String failCode) {
            this.failCode = failCode;
            return this;
        }
        public String getFailCode() {
            return this.failCode;
        }

        public PushMessageResponseBodyResult setMessageId(String messageId) {
            this.messageId = messageId;
            return this;
        }
        public String getMessageId() {
            return this.messageId;
        }

    }

}
