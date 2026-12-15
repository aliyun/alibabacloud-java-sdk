// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.anytrans20250707.models;

import com.aliyun.tea.*;

public class SubmitDocTranslateTaskResponseBody extends TeaModel {
    /**
     * <p>The response status code.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("data")
    public SubmitDocTranslateTaskResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public String httpStatusCode;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID, which is used to trace the API call chain.</p>
     * 
     * <strong>example:</strong>
     * <p>377A48D7-7CFA-53F9-8CA2-14FE3F2774B6</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static SubmitDocTranslateTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitDocTranslateTaskResponseBody self = new SubmitDocTranslateTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitDocTranslateTaskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SubmitDocTranslateTaskResponseBody setData(SubmitDocTranslateTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SubmitDocTranslateTaskResponseBodyData getData() {
        return this.data;
    }

    public SubmitDocTranslateTaskResponseBody setHttpStatusCode(String httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public String getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public SubmitDocTranslateTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SubmitDocTranslateTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitDocTranslateTaskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SubmitDocTranslateTaskResponseBodyData extends TeaModel {
        /**
         * <p>The task status.</p>
         * 
         * <strong>example:</strong>
         * <p>ready</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the document translation task.</p>
         * 
         * <strong>example:</strong>
         * <p>d3a2397bc2c14ab4a2e40a4f5b46241b</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The custom pass-through data defined by the user. The translation service does not process the data and returns it as is. This is used for scenarios such as instrumentation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;traceId&quot;:&quot;trace_123456&quot;}</p>
         */
        @NameInMap("trackingData")
        public String trackingData;

        public static SubmitDocTranslateTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SubmitDocTranslateTaskResponseBodyData self = new SubmitDocTranslateTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SubmitDocTranslateTaskResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public SubmitDocTranslateTaskResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public SubmitDocTranslateTaskResponseBodyData setTrackingData(String trackingData) {
            this.trackingData = trackingData;
            return this;
        }
        public String getTrackingData() {
            return this.trackingData;
        }

    }

}
