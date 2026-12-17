// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCspmAiReportHistoryRequest extends TeaModel {
    /**
     * <p>The current page number. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The end time of the creation time range.</p>
     * 
     * <strong>example:</strong>
     * <p>1779178400</p>
     */
    @NameInMap("EndTime")
    public Integer endTime;

    /**
     * <p>The keyword used for fuzzy matching of report names or ReportId.</p>
     * 
     * <strong>example:</strong>
     * <p>AI-generated report</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>The maximum number of entries per page for token-based pagination. This is a reserved parameter and does not take effect in the current version. Use CurrentPage and PageSize for pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The generation mode used for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>HISTORY_DATA</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>The token for fetching the next page in token-based pagination. This is a reserved parameter and does not take effect in the current version. Use CurrentPage and PageSize for pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-next-token</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The number of entries per page. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The start time of the creation time range.</p>
     * 
     * <strong>example:</strong>
     * <p>1778515200</p>
     */
    @NameInMap("StartTime")
    public Integer startTime;

    /**
     * <p>The report status used for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The cloud provider used for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>AZURE</p>
     */
    @NameInMap("Vendor")
    public String vendor;

    public static ListCspmAiReportHistoryRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCspmAiReportHistoryRequest self = new ListCspmAiReportHistoryRequest();
        return TeaModel.build(map, self);
    }

    public ListCspmAiReportHistoryRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListCspmAiReportHistoryRequest setEndTime(Integer endTime) {
        this.endTime = endTime;
        return this;
    }
    public Integer getEndTime() {
        return this.endTime;
    }

    public ListCspmAiReportHistoryRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListCspmAiReportHistoryRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListCspmAiReportHistoryRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public ListCspmAiReportHistoryRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListCspmAiReportHistoryRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListCspmAiReportHistoryRequest setStartTime(Integer startTime) {
        this.startTime = startTime;
        return this;
    }
    public Integer getStartTime() {
        return this.startTime;
    }

    public ListCspmAiReportHistoryRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListCspmAiReportHistoryRequest setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }
    public String getVendor() {
        return this.vendor;
    }

}
