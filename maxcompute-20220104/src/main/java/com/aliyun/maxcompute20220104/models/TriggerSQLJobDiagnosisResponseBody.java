// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class TriggerSQLJobDiagnosisResponseBody extends TeaModel {
    /**
     * <p>The information about the real-time diagnostic task.</p>
     */
    @NameInMap("data")
    public TriggerSQLJobDiagnosisResponseBodyData data;

    /**
     * <p>The error code. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>NO_PERMISSION</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Access denied.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The status code in the response body. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique ID of the request, which can be used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>4C10A9B2-301D-4D8F-A772-7EC99C000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static TriggerSQLJobDiagnosisResponseBody build(java.util.Map<String, ?> map) throws Exception {
        TriggerSQLJobDiagnosisResponseBody self = new TriggerSQLJobDiagnosisResponseBody();
        return TeaModel.build(map, self);
    }

    public TriggerSQLJobDiagnosisResponseBody setData(TriggerSQLJobDiagnosisResponseBodyData data) {
        this.data = data;
        return this;
    }
    public TriggerSQLJobDiagnosisResponseBodyData getData() {
        return this.data;
    }

    public TriggerSQLJobDiagnosisResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public TriggerSQLJobDiagnosisResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public TriggerSQLJobDiagnosisResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public TriggerSQLJobDiagnosisResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class TriggerSQLJobDiagnosisResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the real-time diagnostic task. You can use this ID to call GetSQLJobDiagnosis to query the results.</p>
         * 
         * <strong>example:</strong>
         * <p>5f6db3ed-0331-30a1-b657-b64621d1eb15</p>
         */
        @NameInMap("jobInsightId")
        public String jobInsightId;

        public static TriggerSQLJobDiagnosisResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            TriggerSQLJobDiagnosisResponseBodyData self = new TriggerSQLJobDiagnosisResponseBodyData();
            return TeaModel.build(map, self);
        }

        public TriggerSQLJobDiagnosisResponseBodyData setJobInsightId(String jobInsightId) {
            this.jobInsightId = jobInsightId;
            return this;
        }
        public String getJobInsightId() {
            return this.jobInsightId;
        }

    }

}
