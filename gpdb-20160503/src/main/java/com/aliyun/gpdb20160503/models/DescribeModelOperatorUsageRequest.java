// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DescribeModelOperatorUsageRequest extends TeaModel {
    /**
     * <p>The list of API key IDs. Separate multiple IDs with commas (,). If this parameter is not specified, all API key IDs under the instance ID are used by default.</p>
     * <blockquote>
     * <p>A maximum of 50 items can be included in the list.</p>
     * </blockquote>
     */
    @NameInMap("ApiKeyIds")
    public java.util.List<Integer> apiKeyIds;

    /**
     * <p>The end time of the query. The format is <i>YYYY-MM-DDThh:mmZ</i> (UTC time).</p>
     * <blockquote>
     * <p>The end time must be later than the start time, and the interval between the start time and the end time cannot exceed 7 days.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2026-06-02T00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The dimension for splitting series. Separate multiple dimensions with commas (,). The order does not matter. Valid values:</p>
     * <ul>
     * <li>model (default): Splits by model.</li>
     * <li>api_key: Splits by API key.</li>
     * <li>model,api_key: Splits by model and API key.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>model</p>
     */
    @NameInMap("GroupBy")
    public String groupBy;

    /**
     * <p>The list of metrics. Separate multiple metrics with commas (,). Valid values:</p>
     * <ul>
     * <li>request_count: The number of requests.</li>
     * <li>success_count: The number of successful requests.</li>
     * <li>error_count: The number of failed requests.</li>
     * <li>success_rate: The request success rate.</li>
     * <li>input_token: The number of input tokens.</li>
     * <li>output_token: The number of output tokens.</li>
     * <li>total_token: The total number of tokens.</li>
     * </ul>
     */
    @NameInMap("Keys")
    public java.util.List<String> keys;

    /**
     * <p>The list of model names. Separate multiple names with commas (,).</p>
     */
    @NameInMap("ModelNames")
    public java.util.List<String> modelNames;

    /**
     * <p>The time bucket size in seconds. Valid values: 1, 5, 15, 60, 300, and 3600.</p>
     * <blockquote>
     * <ul>
     * <li><ol>
     * <li>If Period is not specified, the default value is selected based on the following rules:</li>
     * </ol>
     * </li>
     * <li><ul>
     * <li>If the time window is less than or equal to 1 hour, Period is set to 1.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>If the time window is less than or equal to 1 day, Period is set to 60.</li>
     * </ul>
     * </li>
     * <li><ul>
     * <li>If the time window is less than or equal to 7 days, Period is set to 60.</li>
     * </ul>
     * </li>
     * <li><ol start="2">
     * <li>If Period is set to 1, the time window must be less than or equal to 1 day.</li>
     * </ol>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Period")
    public Integer period;

    /**
     * <p>The start time of the query. The format is <i>YYYY-MM-DDThh:mmZ</i> (UTC time).</p>
     * <blockquote>
     * <p>You can query only metrics from the last 30 days.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2026-06-01T00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static DescribeModelOperatorUsageRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeModelOperatorUsageRequest self = new DescribeModelOperatorUsageRequest();
        return TeaModel.build(map, self);
    }

    public DescribeModelOperatorUsageRequest setApiKeyIds(java.util.List<Integer> apiKeyIds) {
        this.apiKeyIds = apiKeyIds;
        return this;
    }
    public java.util.List<Integer> getApiKeyIds() {
        return this.apiKeyIds;
    }

    public DescribeModelOperatorUsageRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public DescribeModelOperatorUsageRequest setGroupBy(String groupBy) {
        this.groupBy = groupBy;
        return this;
    }
    public String getGroupBy() {
        return this.groupBy;
    }

    public DescribeModelOperatorUsageRequest setKeys(java.util.List<String> keys) {
        this.keys = keys;
        return this;
    }
    public java.util.List<String> getKeys() {
        return this.keys;
    }

    public DescribeModelOperatorUsageRequest setModelNames(java.util.List<String> modelNames) {
        this.modelNames = modelNames;
        return this;
    }
    public java.util.List<String> getModelNames() {
        return this.modelNames;
    }

    public DescribeModelOperatorUsageRequest setPeriod(Integer period) {
        this.period = period;
        return this;
    }
    public Integer getPeriod() {
        return this.period;
    }

    public DescribeModelOperatorUsageRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

}
