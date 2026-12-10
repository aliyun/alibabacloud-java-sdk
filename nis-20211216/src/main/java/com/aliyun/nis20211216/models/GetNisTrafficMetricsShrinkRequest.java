// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class GetNisTrafficMetricsShrinkRequest extends TeaModel {
    /**
     * <p>The start timestamp in milliseconds. If not specified, the default query range is the last 1 hour.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1638239092000</p>
     */
    @NameInMap("BeginTime")
    public Long beginTime;

    /**
     * <p>The direction of network traffic based on Alibaba Cloud resources. Valid values:</p>
     * <ul>
     * <li>In: The inbound traffic direction to the target resource.</li>
     * <li>Out: The outbound traffic direction from the target resource.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>In</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The end timestamp in milliseconds. If not specified, the default query range is the last 1 hour. If only BeginTime is specified, the query range is 1 hour after BeginTime.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1684373700099</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>Specifies the filter conditions for traffic to perform focused network traffic analysis.</p>
     */
    @NameInMap("Filter")
    public String filterShrink;

    /**
     * <p>The maximum number of results to return. In VPC scenarios, this parameter specifies the paging size. In transit router and Internet Shared Bandwidth scenarios, this parameter specifies the SQL query limit. If not specified, the backend Settings default to 1440.</p>
     * 
     * <strong>example:</strong>
     * <p>1440</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The metric name.
     * Common parameters supported in network traffic analysis scenarios:</p>
     * <ul>
     * <li>bps: Bits per second.</li>
     * <li>pps: Packets per second.
     * Parameters specific to the Internet scenario:</li>
     * <li>rtt: The round-trip time when a TCP protocol connection is established.</li>
     * <li>RetransmitRate: The retransmission rate.
     * Parameters specific to the area-level bandwidth scenario:</li>
     * <li>RatelimitDropPps: The packet loss rate due to throttling.</li>
     * <li>BandwidthUtilization: The bandwidth utilization.
     * Parameters specific to the NAT scenario:</li>
     * <li>ActiveSessionCount: The number of concurrent sessions.</li>
     * <li>NewSessionPerSecond: The number of new sessions per second.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>BandwidthUtilization</p>
     */
    @NameInMap("MetricName")
    public String metricName;

    /**
     * <p>The token for the next query. You do not need to specify this parameter for the first query or when no next query is required. If a next query is required, set this parameter to the NextToken value returned by the previous API invoke. This parameter is valid only in VPC scenarios and is not used in transit router and Internet Shared Bandwidth scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>f7zUd3gArYj/xjPttJo5L5dK0R+gSbfHElLqi8C2IPWMQxtV8XckOg5lk7F2bhC+</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionNo")
    public String regionNo;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li>TimestampAscending: Sorts in ascending order of time.</li>
     * <li>TimestampDescending: Sorts in descending order of time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>TimestampAscending</p>
     */
    @NameInMap("ScanBy")
    public String scanBy;

    /**
     * <p>The time series data aggregation step, in minutes. The final query granularity takes the larger value between StepMinutes and the underlying storage granularity. The number of data points calculated as (EndTime-BeginTime)/StepMinutes cannot exceed 1440.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("StepMinutes")
    public Integer stepMinutes;

    /**
     * <p>The storage bucket precision property.</p>
     * <p>The storage bucket precision is used to query a specified storage aggregation epoch. It supports high precision (such as 1 minute) or long epoch (such as 1 day) precision. The specific precision is determined by the network traffic analysis sampling interval of high-precision traffic statistics or long-epoch traffic statistics when creating or editing a network traffic analysis analyzer.</p>
     * <ul>
     * <li><p>The storage precisions supported by the tuples corresponding to the network traffic analysis analyzer are:</p>
     * <ul>
     * <li><code>1</code>: In minutes (1 minute).</li>
     * <li><code>10</code>: In minutes (10 minutes).</li>
     * <li><code>60</code>: In minutes (60 minutes, or 1 hour).</li>
     * <li><code>1440</code>: In minutes (1440 minutes, or 1 day).</li>
     * </ul>
     * </li>
     * <li><p>The storage bucket precision can be active for two typical purposes:</p>
     * <ul>
     * <li>High-precision traffic statistics: such as 1-minute, 10-minute, or 60-minute aggregation.</li>
     * <li>Long-epoch traffic statistics: such as 1440-minute (1-day) aggregation.</li>
     * </ul>
     * </li>
     * <li><p>Pass a value for this field during a query to specify the storage aggregation epoch to query. For example:</p>
     * <ul>
     * <li>Pass <code>10</code>: Queries short-epoch data with a 10-minute aggregation granularity.</li>
     * <li>Pass <code>1440</code>: Queries long-epoch data with a 1-day aggregation granularity.</li>
     * </ul>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("StorageInterval")
    public Integer storageInterval;

    /**
     * <p>The ID of the network traffic analysis analyzer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>nta-e093cb80c7c047afbd1d</p>
     */
    @NameInMap("TrafficAnalyzerId")
    public String trafficAnalyzerId;

    /**
     * <p>The supported analysis scenarios: </p>
     * <ul>
     * <li>All VPC flow log analysis</li>
     * <li>Internet VPC flow log analysis</li>
     * <li>All transit router flow log analysis</li>
     * <li>Internet Shared Bandwidth metric analysis</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>VpcFlowLogAll</p>
     */
    @NameInMap("TrafficScenario")
    public String trafficScenario;

    /**
     * <p>The traffic storage aggregation dimension.</p>
     * <p>Based on the TrafficScenario:</p>
     * <ul>
     * <li><p>VpcFlowLogAll/VpcFlowLog: Required. Used to specify a specific storage aggregation view for querying, which corresponds to the storage aggregation property configured in the network traffic analysis analyzer.</p>
     * </li>
     * <li><p>TRFlowLog/CbwpMetric: Optional. Adapts automatically based on the storage aggregation property of the network traffic analysis analyzer.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Tuple2</p>
     */
    @NameInMap("TupleDimension")
    public String tupleDimension;

    public static GetNisTrafficMetricsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetNisTrafficMetricsShrinkRequest self = new GetNisTrafficMetricsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetNisTrafficMetricsShrinkRequest setBeginTime(Long beginTime) {
        this.beginTime = beginTime;
        return this;
    }
    public Long getBeginTime() {
        return this.beginTime;
    }

    public GetNisTrafficMetricsShrinkRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public GetNisTrafficMetricsShrinkRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GetNisTrafficMetricsShrinkRequest setFilterShrink(String filterShrink) {
        this.filterShrink = filterShrink;
        return this;
    }
    public String getFilterShrink() {
        return this.filterShrink;
    }

    public GetNisTrafficMetricsShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public GetNisTrafficMetricsShrinkRequest setMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }
    public String getMetricName() {
        return this.metricName;
    }

    public GetNisTrafficMetricsShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public GetNisTrafficMetricsShrinkRequest setRegionNo(String regionNo) {
        this.regionNo = regionNo;
        return this;
    }
    public String getRegionNo() {
        return this.regionNo;
    }

    public GetNisTrafficMetricsShrinkRequest setScanBy(String scanBy) {
        this.scanBy = scanBy;
        return this;
    }
    public String getScanBy() {
        return this.scanBy;
    }

    public GetNisTrafficMetricsShrinkRequest setStepMinutes(Integer stepMinutes) {
        this.stepMinutes = stepMinutes;
        return this;
    }
    public Integer getStepMinutes() {
        return this.stepMinutes;
    }

    public GetNisTrafficMetricsShrinkRequest setStorageInterval(Integer storageInterval) {
        this.storageInterval = storageInterval;
        return this;
    }
    public Integer getStorageInterval() {
        return this.storageInterval;
    }

    public GetNisTrafficMetricsShrinkRequest setTrafficAnalyzerId(String trafficAnalyzerId) {
        this.trafficAnalyzerId = trafficAnalyzerId;
        return this;
    }
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

    public GetNisTrafficMetricsShrinkRequest setTrafficScenario(String trafficScenario) {
        this.trafficScenario = trafficScenario;
        return this;
    }
    public String getTrafficScenario() {
        return this.trafficScenario;
    }

    public GetNisTrafficMetricsShrinkRequest setTupleDimension(String tupleDimension) {
        this.tupleDimension = tupleDimension;
        return this;
    }
    public String getTupleDimension() {
        return this.tupleDimension;
    }

}
