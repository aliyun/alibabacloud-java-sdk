// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class InvokeAiFunctionAsyncResponseBody extends TeaModel {
    @NameInMap("data")
    public InvokeAiFunctionAsyncResponseBodyData data;

    @NameInMap("errorCode")
    public String errorCode;

    @NameInMap("errorMessage")
    public String errorMessage;

    @NameInMap("httpCode")
    public Integer httpCode;

    @NameInMap("requestId")
    public String requestId;

    @NameInMap("success")
    public Boolean success;

    public static InvokeAiFunctionAsyncResponseBody build(java.util.Map<String, ?> map) throws Exception {
        InvokeAiFunctionAsyncResponseBody self = new InvokeAiFunctionAsyncResponseBody();
        return TeaModel.build(map, self);
    }

    public InvokeAiFunctionAsyncResponseBody setData(InvokeAiFunctionAsyncResponseBodyData data) {
        this.data = data;
        return this;
    }
    public InvokeAiFunctionAsyncResponseBodyData getData() {
        return this.data;
    }

    public InvokeAiFunctionAsyncResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public InvokeAiFunctionAsyncResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public InvokeAiFunctionAsyncResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public InvokeAiFunctionAsyncResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public InvokeAiFunctionAsyncResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class InvokeAiFunctionAsyncResponseBodyData extends TeaModel {
        @NameInMap("dt")
        public String dt;

        @NameInMap("requestId")
        public String requestId;

        public static InvokeAiFunctionAsyncResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            InvokeAiFunctionAsyncResponseBodyData self = new InvokeAiFunctionAsyncResponseBodyData();
            return TeaModel.build(map, self);
        }

        public InvokeAiFunctionAsyncResponseBodyData setDt(String dt) {
            this.dt = dt;
            return this;
        }
        public String getDt() {
            return this.dt;
        }

        public InvokeAiFunctionAsyncResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

    }

}
