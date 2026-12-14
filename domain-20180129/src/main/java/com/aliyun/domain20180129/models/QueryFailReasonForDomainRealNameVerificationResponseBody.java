// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.domain20180129.models;

import com.aliyun.tea.*;

public class QueryFailReasonForDomainRealNameVerificationResponseBody extends TeaModel {
    /**
     * <p>The list of reasons for domain name real-name verification failures.</p>
     */
    @NameInMap("Data")
    public java.util.List<QueryFailReasonForDomainRealNameVerificationResponseBodyData> data;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1F1BA893-AD33-4248-8CB8-1657E3733052</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static QueryFailReasonForDomainRealNameVerificationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryFailReasonForDomainRealNameVerificationResponseBody self = new QueryFailReasonForDomainRealNameVerificationResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryFailReasonForDomainRealNameVerificationResponseBody setData(java.util.List<QueryFailReasonForDomainRealNameVerificationResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<QueryFailReasonForDomainRealNameVerificationResponseBodyData> getData() {
        return this.data;
    }

    public QueryFailReasonForDomainRealNameVerificationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class QueryFailReasonForDomainRealNameVerificationResponseBodyData extends TeaModel {
        /**
         * <p>The date. The format is YYYY-MM-DD HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2017-03-17 11:08:02</p>
         */
        @NameInMap("Date")
        public String date;

        /**
         * <p>The naming review status. Valid values:</p>
         * <ul>
         * <li><strong>NONAUDIT</strong>: Not verified.</li>
         * <li><strong>SUCCEED</strong>: Succeeded.</li>
         * <li><strong>FAILED</strong>: Review failed.</li>
         * <li><strong>AUDITING</strong>: Under review.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCEED</p>
         */
        @NameInMap("DomainNameVerificationStatus")
        public String domainNameVerificationStatus;

        /**
         * <p>The reason for the domain name real-name verification failure.</p>
         * 
         * <strong>example:</strong>
         * <p>Review failed. The registrant (Chinese) field must contain Chinese characters</p>
         */
        @NameInMap("FailReason")
        public String failReason;

        public static QueryFailReasonForDomainRealNameVerificationResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QueryFailReasonForDomainRealNameVerificationResponseBodyData self = new QueryFailReasonForDomainRealNameVerificationResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QueryFailReasonForDomainRealNameVerificationResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public QueryFailReasonForDomainRealNameVerificationResponseBodyData setDomainNameVerificationStatus(String domainNameVerificationStatus) {
            this.domainNameVerificationStatus = domainNameVerificationStatus;
            return this;
        }
        public String getDomainNameVerificationStatus() {
            return this.domainNameVerificationStatus;
        }

        public QueryFailReasonForDomainRealNameVerificationResponseBodyData setFailReason(String failReason) {
            this.failReason = failReason;
            return this;
        }
        public String getFailReason() {
            return this.failReason;
        }

    }

}
