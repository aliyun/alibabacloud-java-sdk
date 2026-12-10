// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class QueryModelUsageInfoRequest extends TeaModel {
    /**
     * <p>The business type. This parameter is required and has no default value. The mapping between business types and valid values is as follows:</p>
     * <ul>
     * <li>1: Enterprise Edition.</li>
     * <li>10: Personal Edition.</li>
     * <li>20: Commercial Edition.</li>
     * <li>70: Agentic Computer.</li>
     * </ul>
     * <p><strong>The API directly queries the model usage of the current account based on the specified BizType and does not automatically convert or replace the business type.</strong> To query the usage of the Agentic Computer business, you must explicitly set BizType to 70. The usage of different business types is calculated separately.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BizType")
    public Integer bizType;

    /**
     * <p>The end date of the custom query. The format is yyyy-MM-dd. The date is interpreted as a calendar day in the Asia/Shanghai (UTC+8) time zone and includes the current day. The value is a date string and does not include hours, minutes, seconds, or a time zone suffix.</p>
     * <p><strong>This parameter can be specified only when StatDateType is set to 1d, and it must be specified or omitted together with StartDate.</strong> The end date cannot be earlier than the start date. The total number of days, including the start and end dates, cannot exceed 90. If you do not use a custom date, omit these two parameters directly. Do not pass empty strings or blank spaces.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-07</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>The model type filter. If this parameter is not specified or an empty string is passed, no filtering by type is performed. The value is case-insensitive:</p>
     * <ul>
     * <li>LLM: Large language model.</li>
     * <li>IMAGE: Image model.</li>
     * <li>VIDEO: Video model.</li>
     * <li>AUDIO: Audio model.</li>
     * <li>EMBEDDING: Embedding model.</li>
     * </ul>
     * <p>Non-empty values do not support leading or trailing spaces. Any non-empty value other than the preceding values causes parameter validation to fail.</p>
     * 
     * <strong>example:</strong>
     * <p>LLM</p>
     */
    @NameInMap("ModelType")
    public String modelType;

    /**
     * <p>The start date of the custom query. The format is yyyy-MM-dd. The date is interpreted as a calendar day in the Asia/Shanghai (UTC+8) time zone and includes the current day. The value is a date string and does not include hours, minutes, seconds, or a time zone suffix.</p>
     * <p><strong>This parameter can be specified only when StatDateType is set to 1d, and it must be specified or omitted together with EndDate.</strong> The start date cannot be later than the end date. The total number of days, including the start and end dates, must be between 1 and 90. If both parameters are omitted, the cumulative usage for today is queried. If you do not use a custom date, omit these two parameters directly. Do not pass empty strings or blank spaces.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-08-01</p>
     */
    @NameInMap("StartDate")
    public String startDate;

    /**
     * <p>The statistical window. This parameter is required, has no default value, is case-sensitive, and does not support leading or trailing spaces. Time boundaries are calculated based on <strong>Asia/Shanghai (UTC+8)</strong>.</p>
     * <ul>
     * <li>24h: The last 24 hours up to the most recent available statistical cutoff time. The cutoff time corresponds to the current hour or the previous hour.</li>
     * <li>1d: If the start and end dates are not specified, the cumulative usage for today is queried. If both StartDate and EndDate are specified, the usage for the specified calendar day range is queried.</li>
     * <li>1w: The last 7 days up to the day of the request. If the statistical results for the current day are unavailable, the results from the previous day are not used.</li>
     * <li>30d: The last 30 days up to the day of the request. If the statistical results for the current day are unavailable, the results from the previous day are not used.</li>
     * <li>1y: The statistical results for the last 365 days. If the results for the current year are unavailable, the statistical results for the previous year may be returned, and the actual coverage may be earlier than the day of the request. This API does not return the statistical cutoff time for this result, so you cannot use it to confirm whether the data has been updated to the current day.</li>
     * </ul>
     * <p><strong>Only 1d supports custom date ranges</strong>. Do not specify start and end dates for other windows.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1d</p>
     */
    @NameInMap("StatDateType")
    public String statDateType;

    public static QueryModelUsageInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryModelUsageInfoRequest self = new QueryModelUsageInfoRequest();
        return TeaModel.build(map, self);
    }

    public QueryModelUsageInfoRequest setBizType(Integer bizType) {
        this.bizType = bizType;
        return this;
    }
    public Integer getBizType() {
        return this.bizType;
    }

    public QueryModelUsageInfoRequest setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public QueryModelUsageInfoRequest setModelType(String modelType) {
        this.modelType = modelType;
        return this;
    }
    public String getModelType() {
        return this.modelType;
    }

    public QueryModelUsageInfoRequest setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

    public QueryModelUsageInfoRequest setStatDateType(String statDateType) {
        this.statDateType = statDateType;
        return this;
    }
    public String getStatDateType() {
        return this.statDateType;
    }

}
