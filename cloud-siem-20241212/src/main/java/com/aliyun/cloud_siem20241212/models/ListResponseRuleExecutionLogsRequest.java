// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class ListResponseRuleExecutionLogsRequest extends TeaModel {
    /**
     * <p>The end time of the query, exclusive. Use a UNIX timestamp in milliseconds. The maximum query time span is 31 days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1767312000000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The execution mode. If you do not specify this parameter, all modes are queried. Valid values:</p>
     * <ul>
     * <li><strong>EXECUTE</strong>: Formal execution.</li>
     * <li><strong>WATCH</strong>: Records only the evaluation results without executing actions.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>EXECUTE</p>
     */
    @NameInMap("ExecutionMode")
    public String executionMode;

    /**
     * <p>The language of the response message. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese (default).</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The match result. If you do not specify this parameter, all results are queried. Valid values:</p>
     * <ul>
     * <li><strong>MATCHED</strong>: Matched.</li>
     * <li><strong>NOT_MATCHED</strong>: Not matched.</li>
     * <li><strong>UNKNOWN</strong>: Unknown.</li>
     * <li><strong>ERROR</strong>: Evaluation error.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NOT_MATCHED</p>
     */
    @NameInMap("MatchResult")
    public String matchResult;

    /**
     * <p>A compatibility field. You do not need to specify this parameter. The number of entries per page is specified by PageSize.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>A compatibility field. You do not need to specify this parameter. Use PageNumber to specify the page number.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAAUqc****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The page number. Valid values: 1 to 100. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Valid values: 1 to 50. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region where the data management center is located. Valid values:</p>
     * <ul>
     * <li><strong>cn-hangzhou</strong>: Assets in the Chinese mainland and Hong Kong (China).</li>
     * <li><strong>ap-southeast-1</strong>: Assets outside China.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the automatic response rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100001</p>
     */
    @NameInMap("ResponseRuleId")
    public Long responseRuleId;

    /**
     * <p>The ID of the member accounts specified when an administrator views member data.</p>
     * 
     * <strong>example:</strong>
     * <p>113091674488****</p>
     */
    @NameInMap("RoleFor")
    public Long roleFor;

    /**
     * <p>The view type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: The current Alibaba Cloud account.</li>
     * <li><strong>1</strong>: All accounts in the enterprise.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RoleType")
    public Integer roleType;

    /**
     * <p>The alert ID or event ID. The maximum length is 256 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>siem_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("SourceId")
    public String sourceId;

    /**
     * <p>The start time of the query, inclusive. Use a UNIX timestamp in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1767225600000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static ListResponseRuleExecutionLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListResponseRuleExecutionLogsRequest self = new ListResponseRuleExecutionLogsRequest();
        return TeaModel.build(map, self);
    }

    public ListResponseRuleExecutionLogsRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListResponseRuleExecutionLogsRequest setExecutionMode(String executionMode) {
        this.executionMode = executionMode;
        return this;
    }
    public String getExecutionMode() {
        return this.executionMode;
    }

    public ListResponseRuleExecutionLogsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListResponseRuleExecutionLogsRequest setMatchResult(String matchResult) {
        this.matchResult = matchResult;
        return this;
    }
    public String getMatchResult() {
        return this.matchResult;
    }

    public ListResponseRuleExecutionLogsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListResponseRuleExecutionLogsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListResponseRuleExecutionLogsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListResponseRuleExecutionLogsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListResponseRuleExecutionLogsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListResponseRuleExecutionLogsRequest setResponseRuleId(Long responseRuleId) {
        this.responseRuleId = responseRuleId;
        return this;
    }
    public Long getResponseRuleId() {
        return this.responseRuleId;
    }

    public ListResponseRuleExecutionLogsRequest setRoleFor(Long roleFor) {
        this.roleFor = roleFor;
        return this;
    }
    public Long getRoleFor() {
        return this.roleFor;
    }

    public ListResponseRuleExecutionLogsRequest setRoleType(Integer roleType) {
        this.roleType = roleType;
        return this;
    }
    public Integer getRoleType() {
        return this.roleType;
    }

    public ListResponseRuleExecutionLogsRequest setSourceId(String sourceId) {
        this.sourceId = sourceId;
        return this;
    }
    public String getSourceId() {
        return this.sourceId;
    }

    public ListResponseRuleExecutionLogsRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
