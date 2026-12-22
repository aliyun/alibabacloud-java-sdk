// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeLogServiceStatusResponseBody extends TeaModel {
    /**
     * <p>The log collection status of the domain names, indicating whether log collection is enabled.</p>
     */
    @NameInMap("DomainStatus")
    public java.util.List<DescribeLogServiceStatusResponseBodyDomainStatus> domainStatus;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-6B19****5EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of returned entries.</p>
     * 
     * <strong>example:</strong>
     * <p>63</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeLogServiceStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeLogServiceStatusResponseBody self = new DescribeLogServiceStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeLogServiceStatusResponseBody setDomainStatus(java.util.List<DescribeLogServiceStatusResponseBodyDomainStatus> domainStatus) {
        this.domainStatus = domainStatus;
        return this;
    }
    public java.util.List<DescribeLogServiceStatusResponseBodyDomainStatus> getDomainStatus() {
        return this.domainStatus;
    }

    public DescribeLogServiceStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeLogServiceStatusResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeLogServiceStatusResponseBodyDomainStatus extends TeaModel {
        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyun.com">www.aliyun.com</a></p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>Indicates whether log collection is enabled for the domain name. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: enabled.</li>
         * <li><strong>0</strong>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SlsLogActive")
        public Integer slsLogActive;

        public static DescribeLogServiceStatusResponseBodyDomainStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribeLogServiceStatusResponseBodyDomainStatus self = new DescribeLogServiceStatusResponseBodyDomainStatus();
            return TeaModel.build(map, self);
        }

        public DescribeLogServiceStatusResponseBodyDomainStatus setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public DescribeLogServiceStatusResponseBodyDomainStatus setSlsLogActive(Integer slsLogActive) {
            this.slsLogActive = slsLogActive;
            return this;
        }
        public Integer getSlsLogActive() {
            return this.slsLogActive;
        }

    }

}
