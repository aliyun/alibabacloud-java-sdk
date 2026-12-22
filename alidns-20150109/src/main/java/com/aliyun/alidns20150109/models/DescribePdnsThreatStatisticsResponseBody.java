// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsThreatStatisticsResponseBody extends TeaModel {
    /**
     * <p>The list of Public DNS threat statistics.</p>
     */
    @NameInMap("Data")
    public java.util.List<DescribePdnsThreatStatisticsResponseBodyData> data;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Long pageNumber;

    /**
     * <p>The number of entries returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Long pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>49</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribePdnsThreatStatisticsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsThreatStatisticsResponseBody self = new DescribePdnsThreatStatisticsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePdnsThreatStatisticsResponseBody setData(java.util.List<DescribePdnsThreatStatisticsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<DescribePdnsThreatStatisticsResponseBodyData> getData() {
        return this.data;
    }

    public DescribePdnsThreatStatisticsResponseBody setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribePdnsThreatStatisticsResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribePdnsThreatStatisticsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribePdnsThreatStatisticsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribePdnsThreatStatisticsResponseBodyData extends TeaModel {
        /**
         * <p>The number of DoH threat requests.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("DohTotalCount")
        public Long dohTotalCount;

        /**
         * <p>The number of domain names involved.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("DomainCount")
        public Long domainCount;

        /**
         * <p>The domain name involved in threat requests.</p>
         * 
         * <strong>example:</strong>
         * <p>test.com</p>
         */
        @NameInMap("DomainName")
        public String domainName;

        /**
         * <p>The timestamp of the latest threat access in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1706716800000</p>
         */
        @NameInMap("LatestThreatTime")
        public Long latestThreatTime;

        /**
         * <p>The highest threat level in the statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>HIGH</p>
         */
        @NameInMap("MaxThreatLevel")
        public String maxThreatLevel;

        /**
         * <p>The source IP address of the threat request.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.1.1</p>
         */
        @NameInMap("SourceIp")
        public String sourceIp;

        /**
         * <p>The subdomain name involved in threat requests.</p>
         * 
         * <strong>example:</strong>
         * <p>sub.test.com</p>
         */
        @NameInMap("SubDomain")
        public String subDomain;

        /**
         * <p>The threat level.</p>
         * 
         * <strong>example:</strong>
         * <p>HIGH</p>
         */
        @NameInMap("ThreatLevel")
        public String threatLevel;

        /**
         * <p>The threat type.</p>
         * 
         * <strong>example:</strong>
         * <p>MALICIOUS</p>
         */
        @NameInMap("ThreatType")
        public String threatType;

        /**
         * <p>The total number of threat requests.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("TotalCount")
        public Long totalCount;

        /**
         * <p>The number of UDP threat requests.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("UdpTotalCount")
        public Long udpTotalCount;

        public static DescribePdnsThreatStatisticsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribePdnsThreatStatisticsResponseBodyData self = new DescribePdnsThreatStatisticsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribePdnsThreatStatisticsResponseBodyData setDohTotalCount(Long dohTotalCount) {
            this.dohTotalCount = dohTotalCount;
            return this;
        }
        public Long getDohTotalCount() {
            return this.dohTotalCount;
        }

        public DescribePdnsThreatStatisticsResponseBodyData setDomainCount(Long domainCount) {
            this.domainCount = domainCount;
            return this;
        }
        public Long getDomainCount() {
            return this.domainCount;
        }

        public DescribePdnsThreatStatisticsResponseBodyData setDomainName(String domainName) {
            this.domainName = domainName;
            return this;
        }
        public String getDomainName() {
            return this.domainName;
        }

        public DescribePdnsThreatStatisticsResponseBodyData setLatestThreatTime(Long latestThreatTime) {
            this.latestThreatTime = latestThreatTime;
            return this;
        }
        public Long getLatestThreatTime() {
            return this.latestThreatTime;
        }

        public DescribePdnsThreatStatisticsResponseBodyData setMaxThreatLevel(String maxThreatLevel) {
            this.maxThreatLevel = maxThreatLevel;
            return this;
        }
        public String getMaxThreatLevel() {
            return this.maxThreatLevel;
        }

        public DescribePdnsThreatStatisticsResponseBodyData setSourceIp(String sourceIp) {
            this.sourceIp = sourceIp;
            return this;
        }
        public String getSourceIp() {
            return this.sourceIp;
        }

        public DescribePdnsThreatStatisticsResponseBodyData setSubDomain(String subDomain) {
            this.subDomain = subDomain;
            return this;
        }
        public String getSubDomain() {
            return this.subDomain;
        }

        public DescribePdnsThreatStatisticsResponseBodyData setThreatLevel(String threatLevel) {
            this.threatLevel = threatLevel;
            return this;
        }
        public String getThreatLevel() {
            return this.threatLevel;
        }

        public DescribePdnsThreatStatisticsResponseBodyData setThreatType(String threatType) {
            this.threatType = threatType;
            return this;
        }
        public String getThreatType() {
            return this.threatType;
        }

        public DescribePdnsThreatStatisticsResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

        public DescribePdnsThreatStatisticsResponseBodyData setUdpTotalCount(Long udpTotalCount) {
            this.udpTotalCount = udpTotalCount;
            return this;
        }
        public Long getUdpTotalCount() {
            return this.udpTotalCount;
        }

    }

}
