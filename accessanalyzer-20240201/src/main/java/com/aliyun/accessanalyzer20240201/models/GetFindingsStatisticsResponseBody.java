// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetFindingsStatisticsResponseBody extends TeaModel {
    /**
     * <p>The statistics details of the findings.</p>
     */
    @NameInMap("FindingsStatistics")
    public GetFindingsStatisticsResponseBodyFindingsStatistics findingsStatistics;

    /**
     * <p>The last update time of the statistics. The time is in ISO 8601 format and in the UTC time zone.</p>
     * 
     * <strong>example:</strong>
     * <p>2024-03-01T10:00:00Z</p>
     */
    @NameInMap("LastUpdatedTime")
    public String lastUpdatedTime;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetFindingsStatisticsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetFindingsStatisticsResponseBody self = new GetFindingsStatisticsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetFindingsStatisticsResponseBody setFindingsStatistics(GetFindingsStatisticsResponseBodyFindingsStatistics findingsStatistics) {
        this.findingsStatistics = findingsStatistics;
        return this;
    }
    public GetFindingsStatisticsResponseBodyFindingsStatistics getFindingsStatistics() {
        return this.findingsStatistics;
    }

    public GetFindingsStatisticsResponseBody setLastUpdatedTime(String lastUpdatedTime) {
        this.lastUpdatedTime = lastUpdatedTime;
        return this;
    }
    public String getLastUpdatedTime() {
        return this.lastUpdatedTime;
    }

    public GetFindingsStatisticsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics extends TeaModel {
        /**
         * <p>The statistics information of analysis results for each resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ACS::RAM::Role&quot;:{&quot;TotalActiveCrossAccount&quot;:10,&quot;TotalActivePublic&quot;:5}}</p>
         */
        @NameInMap("ResourceTypeStatistics")
        public java.util.Map<String, FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue> resourceTypeStatistics;

        /**
         * <p>The total number of active findings.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalActiveFindings")
        public Long totalActiveFindings;

        /**
         * <p>The total number of archived findings.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("TotalArchivedFindings")
        public Long totalArchivedFindings;

        /**
         * <p>The total number of resolved findings.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        @NameInMap("TotalResolvedFindings")
        public Long totalResolvedFindings;

        public static GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics build(java.util.Map<String, ?> map) throws Exception {
            GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics self = new GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics();
            return TeaModel.build(map, self);
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics setResourceTypeStatistics(java.util.Map<String, FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue> resourceTypeStatistics) {
            this.resourceTypeStatistics = resourceTypeStatistics;
            return this;
        }
        public java.util.Map<String, FindingsStatisticsExternalAccessFindingsStatisticsResourceTypeStatisticsValue> getResourceTypeStatistics() {
            return this.resourceTypeStatistics;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics setTotalActiveFindings(Long totalActiveFindings) {
            this.totalActiveFindings = totalActiveFindings;
            return this;
        }
        public Long getTotalActiveFindings() {
            return this.totalActiveFindings;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics setTotalArchivedFindings(Long totalArchivedFindings) {
            this.totalArchivedFindings = totalArchivedFindings;
            return this;
        }
        public Long getTotalArchivedFindings() {
            return this.totalArchivedFindings;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics setTotalResolvedFindings(Long totalResolvedFindings) {
            this.totalResolvedFindings = totalResolvedFindings;
            return this;
        }
        public Long getTotalResolvedFindings() {
            return this.totalResolvedFindings;
        }

    }

    public static class GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsOverPrivilegedTypeStatistics extends TeaModel {
        /**
         * <p>The number of active findings for the type.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("ActiveFindingsCount")
        public Long activeFindingsCount;

        /**
         * <p>The over-privileged finding type.</p>
         * 
         * <strong>example:</strong>
         * <p>SuperUser</p>
         */
        @NameInMap("OverPrivilegedType")
        public String overPrivilegedType;

        public static GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsOverPrivilegedTypeStatistics build(java.util.Map<String, ?> map) throws Exception {
            GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsOverPrivilegedTypeStatistics self = new GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsOverPrivilegedTypeStatistics();
            return TeaModel.build(map, self);
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsOverPrivilegedTypeStatistics setActiveFindingsCount(Long activeFindingsCount) {
            this.activeFindingsCount = activeFindingsCount;
            return this;
        }
        public Long getActiveFindingsCount() {
            return this.activeFindingsCount;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsOverPrivilegedTypeStatistics setOverPrivilegedType(String overPrivilegedType) {
            this.overPrivilegedType = overPrivilegedType;
            return this;
        }
        public String getOverPrivilegedType() {
            return this.overPrivilegedType;
        }

    }

    public static class GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsTopAccounts extends TeaModel {
        /**
         * <p>The ID of the Alibaba Cloud account.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012345</p>
         */
        @NameInMap("AccountId")
        public String accountId;

        /**
         * <p>The number of active findings for the account.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("ActiveFindingsCount")
        public Long activeFindingsCount;

        /**
         * <p>The number of active findings for each finding type.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;SuperUser&quot;:10,&quot;SuperRole&quot;:3}</p>
         */
        @NameInMap("Details")
        public java.util.Map<String, Long> details;

        public static GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsTopAccounts build(java.util.Map<String, ?> map) throws Exception {
            GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsTopAccounts self = new GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsTopAccounts();
            return TeaModel.build(map, self);
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsTopAccounts setAccountId(String accountId) {
            this.accountId = accountId;
            return this;
        }
        public String getAccountId() {
            return this.accountId;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsTopAccounts setActiveFindingsCount(Long activeFindingsCount) {
            this.activeFindingsCount = activeFindingsCount;
            return this;
        }
        public Long getActiveFindingsCount() {
            return this.activeFindingsCount;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsTopAccounts setDetails(java.util.Map<String, Long> details) {
            this.details = details;
            return this;
        }
        public java.util.Map<String, Long> getDetails() {
            return this.details;
        }

    }

    public static class GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics extends TeaModel {
        /**
         * <p>The list of over-privileged finding types and their counts.</p>
         */
        @NameInMap("OverPrivilegedTypeStatistics")
        public java.util.List<GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsOverPrivilegedTypeStatistics> overPrivilegedTypeStatistics;

        /**
         * <p>The information about the top 10 Alibaba Cloud accounts with the most active findings. This parameter is returned only when the scope is set to RD. If the scope is set to Account, an empty value is returned.</p>
         */
        @NameInMap("TopAccounts")
        public java.util.List<GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsTopAccounts> topAccounts;

        /**
         * <p>The total number of active findings.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalActiveFindings")
        public Long totalActiveFindings;

        /**
         * <p>The total number of archived findings.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("TotalArchivedFindings")
        public Long totalArchivedFindings;

        /**
         * <p>The total number of resolved findings.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        @NameInMap("TotalResolvedFindings")
        public Long totalResolvedFindings;

        public static GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics build(java.util.Map<String, ?> map) throws Exception {
            GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics self = new GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics();
            return TeaModel.build(map, self);
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics setOverPrivilegedTypeStatistics(java.util.List<GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsOverPrivilegedTypeStatistics> overPrivilegedTypeStatistics) {
            this.overPrivilegedTypeStatistics = overPrivilegedTypeStatistics;
            return this;
        }
        public java.util.List<GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsOverPrivilegedTypeStatistics> getOverPrivilegedTypeStatistics() {
            return this.overPrivilegedTypeStatistics;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics setTopAccounts(java.util.List<GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsTopAccounts> topAccounts) {
            this.topAccounts = topAccounts;
            return this;
        }
        public java.util.List<GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatisticsTopAccounts> getTopAccounts() {
            return this.topAccounts;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics setTotalActiveFindings(Long totalActiveFindings) {
            this.totalActiveFindings = totalActiveFindings;
            return this;
        }
        public Long getTotalActiveFindings() {
            return this.totalActiveFindings;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics setTotalArchivedFindings(Long totalArchivedFindings) {
            this.totalArchivedFindings = totalArchivedFindings;
            return this;
        }
        public Long getTotalArchivedFindings() {
            return this.totalArchivedFindings;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics setTotalResolvedFindings(Long totalResolvedFindings) {
            this.totalResolvedFindings = totalResolvedFindings;
            return this;
        }
        public Long getTotalResolvedFindings() {
            return this.totalResolvedFindings;
        }

    }

    public static class GetFindingsStatisticsResponseBodyFindingsStatistics extends TeaModel {
        /**
         * <p>The statistics information of analysis results for the ExternalAccess analyzer.</p>
         */
        @NameInMap("ExternalAccessFindingsStatistics")
        public GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics externalAccessFindingsStatistics;

        /**
         * <p>The statistics information of analysis results for the OverPrivileged analyzer.</p>
         */
        @NameInMap("OverPrivilegedFindingsStatistics")
        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics overPrivilegedFindingsStatistics;

        public static GetFindingsStatisticsResponseBodyFindingsStatistics build(java.util.Map<String, ?> map) throws Exception {
            GetFindingsStatisticsResponseBodyFindingsStatistics self = new GetFindingsStatisticsResponseBodyFindingsStatistics();
            return TeaModel.build(map, self);
        }

        public GetFindingsStatisticsResponseBodyFindingsStatistics setExternalAccessFindingsStatistics(GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics externalAccessFindingsStatistics) {
            this.externalAccessFindingsStatistics = externalAccessFindingsStatistics;
            return this;
        }
        public GetFindingsStatisticsResponseBodyFindingsStatisticsExternalAccessFindingsStatistics getExternalAccessFindingsStatistics() {
            return this.externalAccessFindingsStatistics;
        }

        public GetFindingsStatisticsResponseBodyFindingsStatistics setOverPrivilegedFindingsStatistics(GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics overPrivilegedFindingsStatistics) {
            this.overPrivilegedFindingsStatistics = overPrivilegedFindingsStatistics;
            return this;
        }
        public GetFindingsStatisticsResponseBodyFindingsStatisticsOverPrivilegedFindingsStatistics getOverPrivilegedFindingsStatistics() {
            return this.overPrivilegedFindingsStatistics;
        }

    }

}
