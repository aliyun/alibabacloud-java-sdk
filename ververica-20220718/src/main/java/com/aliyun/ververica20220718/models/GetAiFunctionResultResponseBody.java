// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetAiFunctionResultResponseBody extends TeaModel {
    @NameInMap("data")
    public GetAiFunctionResultResponseBodyData data;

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

    public static GetAiFunctionResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAiFunctionResultResponseBody self = new GetAiFunctionResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAiFunctionResultResponseBody setData(GetAiFunctionResultResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAiFunctionResultResponseBodyData getData() {
        return this.data;
    }

    public GetAiFunctionResultResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAiFunctionResultResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetAiFunctionResultResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetAiFunctionResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAiFunctionResultResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetAiFunctionResultResponseBodyData extends TeaModel {
        @NameInMap("dt")
        public String dt;

        @NameInMap("functionName")
        public String functionName;

        @NameInMap("functionVersion")
        public String functionVersion;

        @NameInMap("outputs")
        public java.util.Map<String, String> outputs;

        @NameInMap("requestId")
        public String requestId;

        @NameInMap("status")
        public String status;

        public static GetAiFunctionResultResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAiFunctionResultResponseBodyData self = new GetAiFunctionResultResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAiFunctionResultResponseBodyData setDt(String dt) {
            this.dt = dt;
            return this;
        }
        public String getDt() {
            return this.dt;
        }

        public GetAiFunctionResultResponseBodyData setFunctionName(String functionName) {
            this.functionName = functionName;
            return this;
        }
        public String getFunctionName() {
            return this.functionName;
        }

        public GetAiFunctionResultResponseBodyData setFunctionVersion(String functionVersion) {
            this.functionVersion = functionVersion;
            return this;
        }
        public String getFunctionVersion() {
            return this.functionVersion;
        }

        public GetAiFunctionResultResponseBodyData setOutputs(java.util.Map<String, String> outputs) {
            this.outputs = outputs;
            return this;
        }
        public java.util.Map<String, String> getOutputs() {
            return this.outputs;
        }

        public GetAiFunctionResultResponseBodyData setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public GetAiFunctionResultResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
