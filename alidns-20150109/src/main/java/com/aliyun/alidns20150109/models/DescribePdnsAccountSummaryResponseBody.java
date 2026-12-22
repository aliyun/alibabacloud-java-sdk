// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsAccountSummaryResponseBody extends TeaModel {
    /**
     * <p>The overview of Public DNS user data.</p>
     */
    @NameInMap("Data")
    public DescribePdnsAccountSummaryResponseBodyData data;

    /**
     * <p>The unique request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribePdnsAccountSummaryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsAccountSummaryResponseBody self = new DescribePdnsAccountSummaryResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePdnsAccountSummaryResponseBody setData(DescribePdnsAccountSummaryResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribePdnsAccountSummaryResponseBodyData getData() {
        return this.data;
    }

    public DescribePdnsAccountSummaryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribePdnsAccountSummaryResponseBodyData extends TeaModel {
        /**
         * <p>The number of domain names.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("DomainCount")
        public Long domainCount;

        /**
         * <p>The number of HTTP requests.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("HttpCount")
        public Long httpCount;

        /**
         * <p>The number of HTTPS requests.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("HttpsCount")
        public Long httpsCount;

        /**
         * <p>The number of subdomains.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SubDomainCount")
        public Long subDomainCount;

        /**
         * <p>The number of threats.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ThreatCount")
        public Long threatCount;

        /**
         * <p>The total number of requests.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        /**
         * <p>The Alibaba Cloud account ID.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("UserId")
        public Long userId;

        public static DescribePdnsAccountSummaryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribePdnsAccountSummaryResponseBodyData self = new DescribePdnsAccountSummaryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribePdnsAccountSummaryResponseBodyData setDomainCount(Long domainCount) {
            this.domainCount = domainCount;
            return this;
        }
        public Long getDomainCount() {
            return this.domainCount;
        }

        public DescribePdnsAccountSummaryResponseBodyData setHttpCount(Long httpCount) {
            this.httpCount = httpCount;
            return this;
        }
        public Long getHttpCount() {
            return this.httpCount;
        }

        public DescribePdnsAccountSummaryResponseBodyData setHttpsCount(Long httpsCount) {
            this.httpsCount = httpsCount;
            return this;
        }
        public Long getHttpsCount() {
            return this.httpsCount;
        }

        public DescribePdnsAccountSummaryResponseBodyData setSubDomainCount(Long subDomainCount) {
            this.subDomainCount = subDomainCount;
            return this;
        }
        public Long getSubDomainCount() {
            return this.subDomainCount;
        }

        public DescribePdnsAccountSummaryResponseBodyData setThreatCount(Long threatCount) {
            this.threatCount = threatCount;
            return this;
        }
        public Long getThreatCount() {
            return this.threatCount;
        }

        public DescribePdnsAccountSummaryResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

        public DescribePdnsAccountSummaryResponseBodyData setUserId(Long userId) {
            this.userId = userId;
            return this;
        }
        public Long getUserId() {
            return this.userId;
        }

    }

}
