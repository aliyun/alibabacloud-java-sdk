// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCspmAiReportHistoryResponseBody extends TeaModel {
    /**
     * <p>The list of historical task records for AI-generated reports.</p>
     */
    @NameInMap("List")
    public java.util.List<ListCspmAiReportHistoryResponseBodyList> list;

    /**
     * <p>The maximum number of entries per page for token-based pagination. This is a reserved field. The current implementation does not return this field, and it is always empty.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for fetching the next page. This is a reserved field. The current implementation does not return this field, and it is always empty. Use PageInfo for pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-next-token</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public ListCspmAiReportHistoryResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>E67A3BDF-934E-17FA-81EB-4A562465714B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListCspmAiReportHistoryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCspmAiReportHistoryResponseBody self = new ListCspmAiReportHistoryResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCspmAiReportHistoryResponseBody setList(java.util.List<ListCspmAiReportHistoryResponseBodyList> list) {
        this.list = list;
        return this;
    }
    public java.util.List<ListCspmAiReportHistoryResponseBodyList> getList() {
        return this.list;
    }

    public ListCspmAiReportHistoryResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListCspmAiReportHistoryResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListCspmAiReportHistoryResponseBody setPageInfo(ListCspmAiReportHistoryResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListCspmAiReportHistoryResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListCspmAiReportHistoryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListCspmAiReportHistoryResponseBodyListCheckScope extends TeaModel {
        /**
         * <p>The secondary category of the check scope: the list of standard IDs. These values are obtained from the standard IDs returned by ListCheckStandard and represent a snapshot of the check scope when the report was submitted.</p>
         */
        @NameInMap("StandardIds")
        public java.util.List<Long> standardIds;

        /**
         * <p>The primary category of the check scope, which is the check item standard type. This value is obtained from the standard Type returned by ListCheckStandard and is driven by configuration. Valid values in the code: AISPM (AI security posture), IDENTITY_PERMISSION (identity and permissions), RISK (risk), and COMPLIANCE (compliance).</p>
         * 
         * <strong>example:</strong>
         * <p>IDENTITY_PERMISSION</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListCspmAiReportHistoryResponseBodyListCheckScope build(java.util.Map<String, ?> map) throws Exception {
            ListCspmAiReportHistoryResponseBodyListCheckScope self = new ListCspmAiReportHistoryResponseBodyListCheckScope();
            return TeaModel.build(map, self);
        }

        public ListCspmAiReportHistoryResponseBodyListCheckScope setStandardIds(java.util.List<Long> standardIds) {
            this.standardIds = standardIds;
            return this;
        }
        public java.util.List<Long> getStandardIds() {
            return this.standardIds;
        }

        public ListCspmAiReportHistoryResponseBodyListCheckScope setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListCspmAiReportHistoryResponseBodyList extends TeaModel {
        /**
         * <p>The check scope.</p>
         */
        @NameInMap("CheckScope")
        public java.util.List<ListCspmAiReportHistoryResponseBodyListCheckScope> checkScope;

        /**
         * <p>The download URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com/cspm-report/example.pdf">https://example-bucket.oss-cn-hangzhou.aliyuncs.com/cspm-report/example.pdf</a></p>
         */
        @NameInMap("DownloadUrl")
        public String downloadUrl;

        /**
         * <p>The end time of the report data, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1779178400000</p>
         */
        @NameInMap("EndTime")
        public Long endTime;

        /**
         * <p>The reason for the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>GenerateEmail timeout</p>
         */
        @NameInMap("FailReason")
        public String failReason;

        /**
         * <p>The generation mode.</p>
         * 
         * <strong>example:</strong>
         * <p>HISTORY_DATA</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The ID of the report.</p>
         * 
         * <strong>example:</strong>
         * <p>e25d171bf21a487b819a96d607641e36</p>
         */
        @NameInMap("ReportId")
        public String reportId;

        /**
         * <p>The name of the report.</p>
         * 
         * <strong>example:</strong>
         * <p>CSPM AI-generated report</p>
         */
        @NameInMap("ReportName")
        public String reportName;

        /**
         * <p>The start time of the report data, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1778573600000</p>
         */
        @NameInMap("StartTime")
        public Long startTime;

        /**
         * <p>The status of the report.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The task type. Valid values:</p>
         * <ul>
         * <li><strong>1</strong>: Manual, initiated by an API operation.</li>
         * <li><strong>2</strong>: Automatic, triggered by a scheduled task.
         * If the historical data is empty, 1 is returned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TaskType")
        public Integer taskType;

        /**
         * <p>The list of cloud providers covered by the report. This is a snapshot of the provider filter when the report was submitted. Valid values are the same as those of the Vendor request parameter, such as ALIYUN, AWS, and AZURE.</p>
         */
        @NameInMap("Vendors")
        public java.util.List<String> vendors;

        public static ListCspmAiReportHistoryResponseBodyList build(java.util.Map<String, ?> map) throws Exception {
            ListCspmAiReportHistoryResponseBodyList self = new ListCspmAiReportHistoryResponseBodyList();
            return TeaModel.build(map, self);
        }

        public ListCspmAiReportHistoryResponseBodyList setCheckScope(java.util.List<ListCspmAiReportHistoryResponseBodyListCheckScope> checkScope) {
            this.checkScope = checkScope;
            return this;
        }
        public java.util.List<ListCspmAiReportHistoryResponseBodyListCheckScope> getCheckScope() {
            return this.checkScope;
        }

        public ListCspmAiReportHistoryResponseBodyList setDownloadUrl(String downloadUrl) {
            this.downloadUrl = downloadUrl;
            return this;
        }
        public String getDownloadUrl() {
            return this.downloadUrl;
        }

        public ListCspmAiReportHistoryResponseBodyList setEndTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }
        public Long getEndTime() {
            return this.endTime;
        }

        public ListCspmAiReportHistoryResponseBodyList setFailReason(String failReason) {
            this.failReason = failReason;
            return this;
        }
        public String getFailReason() {
            return this.failReason;
        }

        public ListCspmAiReportHistoryResponseBodyList setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public ListCspmAiReportHistoryResponseBodyList setReportId(String reportId) {
            this.reportId = reportId;
            return this;
        }
        public String getReportId() {
            return this.reportId;
        }

        public ListCspmAiReportHistoryResponseBodyList setReportName(String reportName) {
            this.reportName = reportName;
            return this;
        }
        public String getReportName() {
            return this.reportName;
        }

        public ListCspmAiReportHistoryResponseBodyList setStartTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }
        public Long getStartTime() {
            return this.startTime;
        }

        public ListCspmAiReportHistoryResponseBodyList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListCspmAiReportHistoryResponseBodyList setTaskType(Integer taskType) {
            this.taskType = taskType;
            return this;
        }
        public Integer getTaskType() {
            return this.taskType;
        }

        public ListCspmAiReportHistoryResponseBodyList setVendors(java.util.List<String> vendors) {
            this.vendors = vendors;
            return this;
        }
        public java.util.List<String> getVendors() {
            return this.vendors;
        }

    }

    public static class ListCspmAiReportHistoryResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The actual number of entries returned on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of entries displayed per page. This value is the effective value of the PageSize parameter in the echo request.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of reports that meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListCspmAiReportHistoryResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListCspmAiReportHistoryResponseBodyPageInfo self = new ListCspmAiReportHistoryResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListCspmAiReportHistoryResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListCspmAiReportHistoryResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListCspmAiReportHistoryResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListCspmAiReportHistoryResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
