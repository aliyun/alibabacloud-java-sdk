// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class VacancyDetectionSyncResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The synchronous detection result for empty spaces.</p>
     */
    @NameInMap("Data")
    public VacancyDetectionSyncResponseBodyData data;

    /**
     * <p>The returned message or failure description.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>70CBEFDF-BB17-1EB3-8A21-569F3124738F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static VacancyDetectionSyncResponseBody build(java.util.Map<String, ?> map) throws Exception {
        VacancyDetectionSyncResponseBody self = new VacancyDetectionSyncResponseBody();
        return TeaModel.build(map, self);
    }

    public VacancyDetectionSyncResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public VacancyDetectionSyncResponseBody setData(VacancyDetectionSyncResponseBodyData data) {
        this.data = data;
        return this;
    }
    public VacancyDetectionSyncResponseBodyData getData() {
        return this.data;
    }

    public VacancyDetectionSyncResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public VacancyDetectionSyncResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public VacancyDetectionSyncResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class VacancyDetectionSyncResponseBodyData extends TeaModel {
        /**
         * <p>The JSON string of the coordinate array. An empty array [] is returned when no bounding boxes are detected.</p>
         * 
         * <strong>example:</strong>
         * <p>[[138,406,230,463]]</p>
         */
        @NameInMap("Result")
        public String result;

        /**
         * <p>The usage details. ProcessingCount is 1 for a successful call and 0 for a failed call.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ProcessingCount&quot;:0}</p>
         */
        @NameInMap("UsageMap")
        public java.util.Map<String, Long> usageMap;

        public static VacancyDetectionSyncResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            VacancyDetectionSyncResponseBodyData self = new VacancyDetectionSyncResponseBodyData();
            return TeaModel.build(map, self);
        }

        public VacancyDetectionSyncResponseBodyData setResult(String result) {
            this.result = result;
            return this;
        }
        public String getResult() {
            return this.result;
        }

        public VacancyDetectionSyncResponseBodyData setUsageMap(java.util.Map<String, Long> usageMap) {
            this.usageMap = usageMap;
            return this;
        }
        public java.util.Map<String, Long> getUsageMap() {
            return this.usageMap;
        }

    }

}
