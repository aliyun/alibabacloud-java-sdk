// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsProcessRecordsResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial when the RAM user does not have the required permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The status code of the response. A value of 200 indicates success.</p>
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
    public java.util.List<LeadsProcessRecordsResponseBodyData> data;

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
     * <p>Success</p>
     */
    @NameInMap("Message")
    public String message;

    @NameInMap("Msg")
    public String msg;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9C14ADFE-DF0A-54D4-8BD5-45D0839246B4</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static LeadsProcessRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        LeadsProcessRecordsResponseBody self = new LeadsProcessRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public LeadsProcessRecordsResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public LeadsProcessRecordsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public LeadsProcessRecordsResponseBody setData(java.util.List<LeadsProcessRecordsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<LeadsProcessRecordsResponseBodyData> getData() {
        return this.data;
    }

    public LeadsProcessRecordsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public LeadsProcessRecordsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public LeadsProcessRecordsResponseBody setMsg(String msg) {
        this.msg = msg;
        return this;
    }
    public String getMsg() {
        return this.msg;
    }

    public LeadsProcessRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class LeadsProcessRecordsResponseBodyData extends TeaModel {
        /**
         * <p>The outbound call summary.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Communication script&quot;:&quot;Opening greeting, stating partner identity and ending with an apology&quot;,&quot;Customer intention&quot;:{&quot;Intention&quot;:&quot;None&quot;,&quot;Explicitly refused&quot;:&quot;No&quot;},&quot;Cloud resource status&quot;:&quot;Not mentioned&quot;,&quot;Contact information&quot;:{&quot;Provided&quot;:&quot;No&quot;,&quot;Contact information&quot;:&quot;None&quot;},&quot;Next steps&quot;:{&quot;Mentioned&quot;:&quot;No&quot;,&quot;Follow-up measures&quot;:&quot;None&quot;}}</p>
         */
        @NameInMap("CallSummary")
        public String callSummary;

        /**
         * <p>The feedback information.</p>
         * 
         * <strong>example:</strong>
         * <p>Contacted the customer and obtained the contact information. The customer scenario is an office scenario. A customer visit will be arranged later</p>
         */
        @NameInMap("FeedbackInfo")
        public String feedbackInfo;

        /**
         * <p>The creation time. The value is a millisecond timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1765937045000</p>
         */
        @NameInMap("GmtCreate")
        public Long gmtCreate;

        /**
         * <p>The status after the change.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("LeadsStatusAfter")
        public Integer leadsStatusAfter;

        /**
         * <p>The status before the change.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LeadsStatusBefore")
        public Integer leadsStatusBefore;

        /**
         * <p>The reason for no intention. This field is filled when the status is 3. Valid values:</p>
         * <ul>
         * <li>refuse: The customer explicitly refused to be contacted.</li>
         * <li>competitor: The customer is already using a competitor&quot;s product.</li>
         * <li>closed: The customer&quot;s business is closed.</li>
         * <li>unreachable: The customer is unreachable.</li>
         * <li>other: Other reasons.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>refuse</p>
         */
        @NameInMap("NoIntentionReason")
        public String noIntentionReason;

        /**
         * <p>The name of the operator.</p>
         * <ul>
         * <li>If the operation is performed by the Alibaba Cloud account, the value is the UID of the Alibaba Cloud account.</li>
         * <li>If the operation is performed by a RAM user, the value is the UID of the RAM user.</li>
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
         * <li>create: The lead is created.</li>
         * <li>change: The status is changed.</li>
         * <li>update: The feedback information is updated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>create</p>
         */
        @NameInMap("RecordType")
        public String recordType;

        public static LeadsProcessRecordsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            LeadsProcessRecordsResponseBodyData self = new LeadsProcessRecordsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public LeadsProcessRecordsResponseBodyData setCallSummary(String callSummary) {
            this.callSummary = callSummary;
            return this;
        }
        public String getCallSummary() {
            return this.callSummary;
        }

        public LeadsProcessRecordsResponseBodyData setFeedbackInfo(String feedbackInfo) {
            this.feedbackInfo = feedbackInfo;
            return this;
        }
        public String getFeedbackInfo() {
            return this.feedbackInfo;
        }

        public LeadsProcessRecordsResponseBodyData setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public LeadsProcessRecordsResponseBodyData setLeadsStatusAfter(Integer leadsStatusAfter) {
            this.leadsStatusAfter = leadsStatusAfter;
            return this;
        }
        public Integer getLeadsStatusAfter() {
            return this.leadsStatusAfter;
        }

        public LeadsProcessRecordsResponseBodyData setLeadsStatusBefore(Integer leadsStatusBefore) {
            this.leadsStatusBefore = leadsStatusBefore;
            return this;
        }
        public Integer getLeadsStatusBefore() {
            return this.leadsStatusBefore;
        }

        public LeadsProcessRecordsResponseBodyData setNoIntentionReason(String noIntentionReason) {
            this.noIntentionReason = noIntentionReason;
            return this;
        }
        public String getNoIntentionReason() {
            return this.noIntentionReason;
        }

        public LeadsProcessRecordsResponseBodyData setOperatorName(String operatorName) {
            this.operatorName = operatorName;
            return this;
        }
        public String getOperatorName() {
            return this.operatorName;
        }

        public LeadsProcessRecordsResponseBodyData setRecordType(String recordType) {
            this.recordType = recordType;
            return this;
        }
        public String getRecordType() {
            return this.recordType;
        }

    }

}
