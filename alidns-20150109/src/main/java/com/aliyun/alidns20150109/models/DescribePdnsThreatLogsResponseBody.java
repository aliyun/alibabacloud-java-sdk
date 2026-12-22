// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribePdnsThreatLogsResponseBody extends TeaModel {
    /**
     * <p>The list of public DNS threat logs.</p>
     */
    @NameInMap("Logs")
    public java.util.List<DescribePdnsThreatLogsResponseBodyLogs> logs;

    /**
     * <p>The page number of the returned results.</p>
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
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that match the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>49</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribePdnsThreatLogsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePdnsThreatLogsResponseBody self = new DescribePdnsThreatLogsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePdnsThreatLogsResponseBody setLogs(java.util.List<DescribePdnsThreatLogsResponseBodyLogs> logs) {
        this.logs = logs;
        return this;
    }
    public java.util.List<DescribePdnsThreatLogsResponseBodyLogs> getLogs() {
        return this.logs;
    }

    public DescribePdnsThreatLogsResponseBody setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public DescribePdnsThreatLogsResponseBody setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public DescribePdnsThreatLogsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribePdnsThreatLogsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribePdnsThreatLogsResponseBodyLogs extends TeaModel {
        /**
         * <p>The source IP address of the threat request.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.1.1</p>
         */
        @NameInMap("SourceIp")
        public String sourceIp;

        /**
         * <p>The accessed threat subdomain.</p>
         * 
         * <strong>example:</strong>
         * <p>sub.test.com</p>
         */
        @NameInMap("SubDomain")
        public String subDomain;

        /**
         * <p>The identified threat level.</p>
         * 
         * <strong>example:</strong>
         * <p>HIGH</p>
         */
        @NameInMap("ThreatLevel")
        public String threatLevel;

        /**
         * <p>The time when the threat request occurred. The time is displayed in UTC+8. Format: yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-06-14 08:00:00</p>
         */
        @NameInMap("ThreatTime")
        public String threatTime;

        /**
         * <p>The identified threat type.</p>
         * 
         * <strong>example:</strong>
         * <p>MALWARE</p>
         */
        @NameInMap("ThreatType")
        public String threatType;

        public static DescribePdnsThreatLogsResponseBodyLogs build(java.util.Map<String, ?> map) throws Exception {
            DescribePdnsThreatLogsResponseBodyLogs self = new DescribePdnsThreatLogsResponseBodyLogs();
            return TeaModel.build(map, self);
        }

        public DescribePdnsThreatLogsResponseBodyLogs setSourceIp(String sourceIp) {
            this.sourceIp = sourceIp;
            return this;
        }
        public String getSourceIp() {
            return this.sourceIp;
        }

        public DescribePdnsThreatLogsResponseBodyLogs setSubDomain(String subDomain) {
            this.subDomain = subDomain;
            return this;
        }
        public String getSubDomain() {
            return this.subDomain;
        }

        public DescribePdnsThreatLogsResponseBodyLogs setThreatLevel(String threatLevel) {
            this.threatLevel = threatLevel;
            return this;
        }
        public String getThreatLevel() {
            return this.threatLevel;
        }

        public DescribePdnsThreatLogsResponseBodyLogs setThreatTime(String threatTime) {
            this.threatTime = threatTime;
            return this;
        }
        public String getThreatTime() {
            return this.threatTime;
        }

        public DescribePdnsThreatLogsResponseBodyLogs setThreatType(String threatType) {
            this.threatType = threatType;
            return this;
        }
        public String getThreatType() {
            return this.threatType;
        }

    }

}
