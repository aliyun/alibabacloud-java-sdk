// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class IntelligenceProcessRecordsResponseBody extends TeaModel {
    /**
     * <p>The detailed access denial information returned when the RAM user lacks permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("Data")
    public java.util.List<IntelligenceProcessRecordsResponseBodyData> data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Message")
    public String message;

    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019F449A-85D2-5943-B7E1-B963D236BC09</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static IntelligenceProcessRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        IntelligenceProcessRecordsResponseBody self = new IntelligenceProcessRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public IntelligenceProcessRecordsResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public IntelligenceProcessRecordsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public IntelligenceProcessRecordsResponseBody setData(java.util.List<IntelligenceProcessRecordsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<IntelligenceProcessRecordsResponseBodyData> getData() {
        return this.data;
    }

    public IntelligenceProcessRecordsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public IntelligenceProcessRecordsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public IntelligenceProcessRecordsResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public IntelligenceProcessRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class IntelligenceProcessRecordsResponseBodyData extends TeaModel {
        /**
         * <p>The outbound call summary.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Conversation script&quot;:&quot;Opening greeting, stating partner identity, and ending with an apology&quot;,&quot;Customer interest&quot;:{&quot;Interest&quot;:&quot;None&quot;,&quot;Explicitly rejected&quot;:&quot;No&quot;},&quot;Cloud resource status&quot;:&quot;Not mentioned&quot;,&quot;Contact information&quot;:{&quot;Provided&quot;:&quot;No&quot;,&quot;Contact information&quot;:&quot;None&quot;},&quot;Next action&quot;:{&quot;Mentioned&quot;:&quot;No&quot;,&quot;Follow-up measures&quot;:&quot;None&quot;}}</p>
         */
        @NameInMap("CallSummary")
        public String callSummary;

        /**
         * <p>The feedback information.</p>
         * 
         * <strong>example:</strong>
         * <p>Interested. The customer has placed an order</p>
         */
        @NameInMap("FeedbackInfo")
        public String feedbackInfo;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-07 10:27:46</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The reason for no interest.</p>
         */
        @NameInMap("NoIntentionReason")
        public String noIntentionReason;

        /**
         * <p>The operator.</p>
         * <ul>
         * <li>If the operation is performed by the Alibaba Cloud account, the value is the UID of the Alibaba Cloud account.</li>
         * <li>If the operation is performed by an employee account, the value is the UID of the employee account.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1928456199615678</p>
         */
        @NameInMap("OperatorEmpId")
        public String operatorEmpId;

        /**
         * <p>The name of the operator.</p>
         * <ul>
         * <li>If the operation is performed by the Alibaba Cloud account, the value is the logon name of the Alibaba Cloud account.</li>
         * <li>If the operation is performed by an employee account, the value is the logon name of the employee account.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:finance@cathay-ins.com.cn">finance@cathay-ins.com.cn</a></p>
         */
        @NameInMap("OperatorName")
        public String operatorName;

        /**
         * <p>The record type. Valid values:</p>
         * <ul>
         * <li>create: Creation.</li>
         * <li>update: Update.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>create</p>
         */
        @NameInMap("RecordType")
        public String recordType;

        /**
         * <p>The status after the change.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("StatusAfter")
        public Integer statusAfter;

        /**
         * <p>The status before the change.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("StatusBefore")
        public Integer statusBefore;

        public static IntelligenceProcessRecordsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            IntelligenceProcessRecordsResponseBodyData self = new IntelligenceProcessRecordsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public IntelligenceProcessRecordsResponseBodyData setCallSummary(String callSummary) {
            this.callSummary = callSummary;
            return this;
        }
        public String getCallSummary() {
            return this.callSummary;
        }

        public IntelligenceProcessRecordsResponseBodyData setFeedbackInfo(String feedbackInfo) {
            this.feedbackInfo = feedbackInfo;
            return this;
        }
        public String getFeedbackInfo() {
            return this.feedbackInfo;
        }

        public IntelligenceProcessRecordsResponseBodyData setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public IntelligenceProcessRecordsResponseBodyData setNoIntentionReason(String noIntentionReason) {
            this.noIntentionReason = noIntentionReason;
            return this;
        }
        public String getNoIntentionReason() {
            return this.noIntentionReason;
        }

        public IntelligenceProcessRecordsResponseBodyData setOperatorEmpId(String operatorEmpId) {
            this.operatorEmpId = operatorEmpId;
            return this;
        }
        public String getOperatorEmpId() {
            return this.operatorEmpId;
        }

        public IntelligenceProcessRecordsResponseBodyData setOperatorName(String operatorName) {
            this.operatorName = operatorName;
            return this;
        }
        public String getOperatorName() {
            return this.operatorName;
        }

        public IntelligenceProcessRecordsResponseBodyData setRecordType(String recordType) {
            this.recordType = recordType;
            return this;
        }
        public String getRecordType() {
            return this.recordType;
        }

        public IntelligenceProcessRecordsResponseBodyData setStatusAfter(Integer statusAfter) {
            this.statusAfter = statusAfter;
            return this;
        }
        public Integer getStatusAfter() {
            return this.statusAfter;
        }

        public IntelligenceProcessRecordsResponseBodyData setStatusBefore(Integer statusBefore) {
            this.statusBefore = statusBefore;
            return this;
        }
        public Integer getStatusBefore() {
            return this.statusBefore;
        }

    }

}
