// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class QueryModelUsageListRequest extends TeaModel {
    /**
     * <p>The business type. This parameter is required and has no default value. The mapping between business types and valid values is as follows:</p>
     * <ul>
     * <li><code>1</code>: Enterprise Edition.</li>
     * <li><code>10</code>: Personal Edition.</li>
     * <li><code>20</code>: Commercial Edition.</li>
     * <li><code>70</code>: Agentic Computer.</li>
     * </ul>
     * <p><strong>The API operation directly queries the model usage of the current account based on the specified BizType and does not automatically convert or replace the business type.</strong> To query the usage of the Agentic Computer business, you must explicitly set BizType to <code>70</code>. The usage of different business types is calculated separately.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BizType")
    public Integer bizType;

    /**
     * <p>The end date of the custom query. The format is <code>yyyy-MM-dd</code>. The date is interpreted as a calendar day in the Asia/Shanghai (UTC+8) time zone and includes the current day. The value is a date string and does not contain hours, minutes, seconds, or a time zone suffix.</p>
     * <p><strong>This parameter can be specified only when StatDateType is set to <code>1d</code>, and it must be specified or omitted together with StartDate.</strong> The end date cannot be earlier than the start date. The total number of days, including the start and end dates, cannot exceed 90. If you do not use custom dates, omit these two parameters directly. Do not pass empty strings or pure whitespace.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-07</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>The keyword for the model name or model code. After leading and trailing whitespace is removed, a case-insensitive inclusion match is performed. This is not a regular expression. If this parameter is not specified or contains only whitespace, no filtering by keyword is performed. If this parameter is specified together with ModelType, both conditions take effect simultaneously.</p>
     * <p>The translated display names of some models do not participate in name matching. To stably locate a model, we recommend that you use the returned LlmCode as the keyword.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>The model display language. Valid values:</p>
     * <ul>
     * <li><code>zh-CN</code>: Simplified Chinese.</li>
     * <li><code>en-US</code>: English.</li>
     * <li><code>ja-JP</code>: Japanese.</li>
     * <li><code>zh-TW</code>: Traditional Chinese.</li>
     * </ul>
     * <p>If this parameter is not specified, is empty, or is an unsupported value, <code>zh-CN</code> is used. <code>zh_CN</code>, <code>en_US</code>, <code>ja_JP</code>, <code>zh_TW</code>, <code>en</code>, and <code>ja</code> are also compatible. Case and leading and trailing whitespace are ignored.</p>
     * <p>The returned content is not guaranteed to be entirely in the selected language. Some model names and descriptions are provided in Japanese or Traditional Chinese. Other model information, brands, and capability tags use English when <code>ja-JP</code> is selected, and Simplified Chinese when <code>zh-TW</code> is selected. If the corresponding translation is missing, the existing content is retained. If the model name is missing, the model code is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("Language")
    public String language;

    /**
     * <p>The model type filter condition. If this parameter is not specified or an empty string is passed, no filtering by type is performed. The value is case-insensitive:</p>
     * <ul>
     * <li><code>LLM</code>: Large language model.</li>
     * <li><code>IMAGE</code>: Image model.</li>
     * <li><code>VIDEO</code>: Video model.</li>
     * <li><code>AUDIO</code>: Audio model.</li>
     * <li><code>EMBEDDING</code>: Embedding model.</li>
     * </ul>
     * <p>Non-empty values do not support leading or trailing spaces. Other non-empty values besides the preceding ones cause parameter validation to fail.</p>
     * 
     * <strong>example:</strong>
     * <p>LLM</p>
     */
    @NameInMap("ModelType")
    public String modelType;

    /**
     * <p>The page number. The value starts from <code>1</code> and the default value is <code>1</code>. The value must be an integer greater than or equal to 1. This parameter is used together with PageSize for pagination. If the page number exceeds the range of the filtered results, an empty list is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The maximum number of models to return per page. Default value: <code>10</code>. Valid values: <code>1</code> to <code>100</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The sorting method. If this parameter is not specified or is empty, the default value is <code>CALL_COUNT_DESC</code>. The value is case-sensitive, and non-empty values do not support leading or trailing spaces:</p>
     * <ul>
     * <li><code>CALL_COUNT_DESC</code>: Sort by call count in descending order.</li>
     * <li><code>POINTS_CONSUMPTION_DESC</code>: Sort by consumed points in descending order.</li>
     * <li><code>SUCCESS_RATE_ASC</code>: Sort by call success rate in ascending order. Models with unavailable success rates are ranked last.</li>
     * <li><code>AVG_TTFT_DESC</code>: Sort by average time to first token latency in descending order. Models with unavailable latencies are ranked last.</li>
     * </ul>
     * <p>If the sorting values are the same, the models are sorted by the model code LlmCode in ascending order. Filtering and sorting are performed before pagination. Other non-empty values besides the preceding ones cause parameter validation to fail.</p>
     * 
     * <strong>example:</strong>
     * <p>CALL_COUNT_DESC</p>
     */
    @NameInMap("SortType")
    public String sortType;

    /**
     * <p>The start date of the custom query. The format is <code>yyyy-MM-dd</code>. The date is interpreted as a calendar day in the Asia/Shanghai (UTC+8) time zone and includes the current day. The value is a date string and does not contain hours, minutes, seconds, or a time zone suffix.</p>
     * <p><strong>This parameter can be specified only when StatDateType is set to <code>1d</code>, and it must be specified or omitted together with EndDate.</strong> The start date cannot be later than the end date. The total number of days, including the start and end dates, must be between 1 and 90. If both parameters are omitted, the cumulative usage for today is queried. If you do not use custom dates, omit these two parameters directly. Do not pass empty strings or pure whitespace.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-01</p>
     */
    @NameInMap("StartDate")
    public String startDate;

    /**
     * <p>The statistical window. This parameter is required, has no default value, is case-sensitive, and does not support leading or trailing spaces. Time boundaries are calculated based on <strong>Asia/Shanghai (UTC+8)</strong>.</p>
     * <ul>
     * <li><code>24h</code>: The last 24 hours up to the most recent available statistical cutoff time. The cutoff time corresponds to the current hour or the previous hour.</li>
     * <li><code>1d</code>: If the start and end dates are not specified, the cumulative usage for today is queried. If both StartDate and EndDate are specified, the usage for the specified calendar day range is queried.</li>
     * <li><code>1w</code>: The last 7 days up to the day of the request. If the statistical results for the current day are unavailable, the results from the previous day are not used.</li>
     * <li><code>30d</code>: The last 30 days up to the day of the request. If the statistical results for the current day are unavailable, the results from the previous day are not used.</li>
     * <li><code>1y</code>: The statistical results for the last 365 days. If the results for the current year are unavailable, the statistical results for the previous year may be returned. The actual coverage range may be earlier than the day of the request. This API operation does not return the statistical cutoff time for this result, so you cannot use it to confirm whether the data has been updated to the current day.</li>
     * </ul>
     * <p><strong>Only <code>1d</code> supports custom date ranges</strong>. Do not specify start and end dates for other windows.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1d</p>
     */
    @NameInMap("StatDateType")
    public String statDateType;

    public static QueryModelUsageListRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryModelUsageListRequest self = new QueryModelUsageListRequest();
        return TeaModel.build(map, self);
    }

    public QueryModelUsageListRequest setBizType(Integer bizType) {
        this.bizType = bizType;
        return this;
    }
    public Integer getBizType() {
        return this.bizType;
    }

    public QueryModelUsageListRequest setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public QueryModelUsageListRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public QueryModelUsageListRequest setLanguage(String language) {
        this.language = language;
        return this;
    }
    public String getLanguage() {
        return this.language;
    }

    public QueryModelUsageListRequest setModelType(String modelType) {
        this.modelType = modelType;
        return this;
    }
    public String getModelType() {
        return this.modelType;
    }

    public QueryModelUsageListRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public QueryModelUsageListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public QueryModelUsageListRequest setSortType(String sortType) {
        this.sortType = sortType;
        return this;
    }
    public String getSortType() {
        return this.sortType;
    }

    public QueryModelUsageListRequest setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

    public QueryModelUsageListRequest setStatDateType(String statDateType) {
        this.statDateType = statDateType;
        return this;
    }
    public String getStatDateType() {
        return this.statDateType;
    }

}
