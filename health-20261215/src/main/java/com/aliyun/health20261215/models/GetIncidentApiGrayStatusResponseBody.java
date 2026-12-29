// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.health20261215.models;

import com.aliyun.tea.*;

public class GetIncidentApiGrayStatusResponseBody extends TeaModel {
    @NameInMap("Code")
    public Integer code;

    /**
     * <p>OpenAPI灰度状态</p>
     */
    @NameInMap("Data")
    public GetIncidentApiGrayStatusResponseBodyData data;

    @NameInMap("Message")
    public String message;

    @NameInMap("RequestId")
    public String requestId;

    @NameInMap("Success")
    public Boolean success;

    public static GetIncidentApiGrayStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetIncidentApiGrayStatusResponseBody self = new GetIncidentApiGrayStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public GetIncidentApiGrayStatusResponseBody setCode(Integer code) {
        this.code = code;
        return this;
    }
    public Integer getCode() {
        return this.code;
    }

    public GetIncidentApiGrayStatusResponseBody setData(GetIncidentApiGrayStatusResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetIncidentApiGrayStatusResponseBodyData getData() {
        return this.data;
    }

    public GetIncidentApiGrayStatusResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetIncidentApiGrayStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetIncidentApiGrayStatusResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetIncidentApiGrayStatusResponseBodyData extends TeaModel {
        /**
         * <p>是否在OpenAPI灰度内</p>
         */
        @NameInMap("OpenApiEnabled")
        public Boolean openApiEnabled;

        @NameInMap("Uid")
        public String uid;

        public static GetIncidentApiGrayStatusResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetIncidentApiGrayStatusResponseBodyData self = new GetIncidentApiGrayStatusResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetIncidentApiGrayStatusResponseBodyData setOpenApiEnabled(Boolean openApiEnabled) {
            this.openApiEnabled = openApiEnabled;
            return this;
        }
        public Boolean getOpenApiEnabled() {
            return this.openApiEnabled;
        }

        public GetIncidentApiGrayStatusResponseBodyData setUid(String uid) {
            this.uid = uid;
            return this;
        }
        public String getUid() {
            return this.uid;
        }

    }

}
