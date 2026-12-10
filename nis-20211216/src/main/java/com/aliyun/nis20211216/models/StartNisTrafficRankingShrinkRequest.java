// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class StartNisTrafficRankingShrinkRequest extends TeaModel {
    /**
     * <p>The start timestamp of the query, in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1638239092000</p>
     */
    @NameInMap("BeginTime")
    public Long beginTime;

    /**
     * <p>The network traffic direction based on Alibaba Cloud resources.</p>
     * <p>In: inbound traffic to the destination resource.
     * Out: outbound traffic from the destination resource.</p>
     * <ul>
     * <li><p>VPC flow log scenario (TrafficScenario = VpcFlowLogAll or VpcFlowLogInternet):</p>
     * <ul>
     * <li>In: inbound traffic to the ENI.</li>
     * <li>Out: outbound traffic from the ENI.</li>
     * </ul>
     * </li>
     * <li><p>TR flow log scenario (TrafficScenario = TRFlowLog):</p>
     * <ul>
     * <li>In: inbound traffic to the transit router.</li>
     * <li>Out: outbound traffic from the transit router.</li>
     * </ul>
     * </li>
     * <li><p>Internet Shared Bandwidth metric analysis scenario (TrafficScenario = CbwpMetric):</p>
     * <ul>
     * <li>In: inbound traffic to the EIP.</li>
     * <li>Out: outbound traffic from the EIP.</li>
     * </ul>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Out</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The end timestamp of the query, in milliseconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1684373700099</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The filter conditions used to perform focused network traffic analysis.</p>
     */
    @NameInMap("Filter")
    public String filterShrink;

    /**
     * <p>The dimensions based on which traffic is aggregated and sorted.</p>
     */
    @NameInMap("GroupBy")
    public String groupByShrink;

    /**
     * <p>The language. Valid values: zh-CN and en-US.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("Language")
    public String language;

    /**
     * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next query. If this is the first query or no subsequent query is required, you do not need to specify this parameter. If a subsequent query is required, set this parameter to the NextToken value returned by the previous API call.</p>
     * 
     * <strong>example:</strong>
     * <p>2A07PfBPlzmmNi/75Qca9SK73UfY48/+WBiREjfVfXqMQxtV8XckOg5lk7F2bhC+</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>You can rank traffic by the following metrics based on the TrafficScenario parameter:</p>
     * <ul>
     * <li><p>TrafficScenario = VpcFlowLogAll or VpcFlowLogInternet (VPC flow log scenario):</p>
     * <ul>
     * <li>Bytes: bandwidth.</li>
     * <li>Packets: number of packets.</li>
     * <li>RoundTripTime: TCP RTT.</li>
     * </ul>
     * </li>
     * <li><p>TrafficScenario = TRFlowLog (TR flow log scenario):</p>
     * <ul>
     * <li>Bytes: bandwidth.</li>
     * <li>Packets: number of packets.</li>
     * <li>PacketsLostNoRoute: packet loss due to missing routing.</li>
     * <li>PacketsLostBlackhole: packet loss due to blackhole routing.</li>
     * <li>PacketsLostTTLExpired: packet loss due to TTL timeout.</li>
     * <li>BytesIncrease: bandwidth increase.</li>
     * <li>BytesIncreaseRatio: bandwidth increase ratio.</li>
     * </ul>
     * </li>
     * <li><p>TrafficScenario = CbwpMetric (Internet Shared Bandwidth metric analysis scenario):</p>
     * <ul>
     * <li>Bytes: bandwidth.</li>
     * <li>Packets: number of packets.</li>
     * </ul>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Bytes</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The region where the resource is deployed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionNo")
    public String regionNo;

    /**
     * <p>The sorting order for network traffic analysis. Valid values:</p>
     * <ul>
     * <li>ASC: Ascending order.</li>
     * <li>DESC: Descending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Desc</p>
     */
    @NameInMap("Sort")
    public String sort;

    /**
     * <p>The storage bucket precision property.</p>
     * <p>The storage bucket precision is used to query the specified storage aggregation epoch. It supports high precision (such as 1 minute) or long epoch (such as 1 day). The specific precision is determined by the network traffic analysis sampling interval of high-precision traffic statistics or long-epoch traffic statistics when creating or editing a network traffic analysis analyzer.</p>
     * <ul>
     * <li><p>The storage precisions supported by the tuples corresponding to the network traffic analysis analyzer are:</p>
     * <ul>
     * <li><code>1</code>: Minutes (1 minute).</li>
     * <li><code>10</code>: Minutes (10 minutes).</li>
     * <li><code>60</code>: Minutes (60 minutes, or 1 hour).</li>
     * <li><code>1440</code>: Minutes (1440 minutes, or 1 day).</li>
     * </ul>
     * </li>
     * <li><p>The storage bucket precision is active for two typical purposes:</p>
     * <ul>
     * <li>High-precision traffic statistics: such as 1-minute, 10-minute, or 60-minute aggregation.</li>
     * <li>Long-epoch traffic statistics: such as 1440-minute (1-day) aggregation.</li>
     * </ul>
     * </li>
     * <li><p>When querying, pass a value to this field to specify the storage aggregation epoch to query. Examples:</p>
     * <ul>
     * <li>Pass <code>10</code>: Query short-epoch data with a 10-minute aggregation granularity.</li>
     * <li>Pass <code>1440</code>: Query long-epoch data with a 1-day aggregation granularity.</li>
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
     * <p>The number of entries to return for the traffic sorting query. You can specify a custom number. If this parameter is not specified, all traffic data that meets the specified conditions is sorted and analyzed within the performance support range of network traffic analysis data.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TopN")
    public Integer topN;

    /**
     * <p>The ID of the network traffic analysis analyzer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>nta-262****ca07f</p>
     */
    @NameInMap("TrafficAnalyzerId")
    public String trafficAnalyzerId;

    /**
     * <p>The supported analysis scenarios: </p>
     * <ul>
     * <li>All VPC flow log analysis</li>
     * <li>Public network VPC flow log analysis</li>
     * <li>All transit router (TR) flow log analysis</li>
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
     * <p>Based on the TrafficScenario parameter:</p>
     * <ul>
     * <li><p>VpcFlowLogAll or VpcFlowLog: required. This parameter is used to specify a specific storage aggregation view, which corresponds to the storage aggregation property configured in the network traffic analysis analyzer.</p>
     * </li>
     * <li><p>TRFlowLog or CbwpMetric: optional. The dimension is automatically adapted based on the storage aggregation property of the network traffic analysis analyzer.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Tuple1</p>
     */
    @NameInMap("TupleDimension")
    public String tupleDimension;

    public static StartNisTrafficRankingShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        StartNisTrafficRankingShrinkRequest self = new StartNisTrafficRankingShrinkRequest();
        return TeaModel.build(map, self);
    }

    public StartNisTrafficRankingShrinkRequest setBeginTime(Long beginTime) {
        this.beginTime = beginTime;
        return this;
    }
    public Long getBeginTime() {
        return this.beginTime;
    }

    public StartNisTrafficRankingShrinkRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public StartNisTrafficRankingShrinkRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public StartNisTrafficRankingShrinkRequest setFilterShrink(String filterShrink) {
        this.filterShrink = filterShrink;
        return this;
    }
    public String getFilterShrink() {
        return this.filterShrink;
    }

    public StartNisTrafficRankingShrinkRequest setGroupByShrink(String groupByShrink) {
        this.groupByShrink = groupByShrink;
        return this;
    }
    public String getGroupByShrink() {
        return this.groupByShrink;
    }

    public StartNisTrafficRankingShrinkRequest setLanguage(String language) {
        this.language = language;
        return this;
    }
    public String getLanguage() {
        return this.language;
    }

    public StartNisTrafficRankingShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public StartNisTrafficRankingShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public StartNisTrafficRankingShrinkRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public StartNisTrafficRankingShrinkRequest setRegionNo(String regionNo) {
        this.regionNo = regionNo;
        return this;
    }
    public String getRegionNo() {
        return this.regionNo;
    }

    public StartNisTrafficRankingShrinkRequest setSort(String sort) {
        this.sort = sort;
        return this;
    }
    public String getSort() {
        return this.sort;
    }

    public StartNisTrafficRankingShrinkRequest setStorageInterval(Integer storageInterval) {
        this.storageInterval = storageInterval;
        return this;
    }
    public Integer getStorageInterval() {
        return this.storageInterval;
    }

    public StartNisTrafficRankingShrinkRequest setTopN(Integer topN) {
        this.topN = topN;
        return this;
    }
    public Integer getTopN() {
        return this.topN;
    }

    public StartNisTrafficRankingShrinkRequest setTrafficAnalyzerId(String trafficAnalyzerId) {
        this.trafficAnalyzerId = trafficAnalyzerId;
        return this;
    }
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

    public StartNisTrafficRankingShrinkRequest setTrafficScenario(String trafficScenario) {
        this.trafficScenario = trafficScenario;
        return this;
    }
    public String getTrafficScenario() {
        return this.trafficScenario;
    }

    public StartNisTrafficRankingShrinkRequest setTupleDimension(String tupleDimension) {
        this.tupleDimension = tupleDimension;
        return this;
    }
    public String getTupleDimension() {
        return this.tupleDimension;
    }

}
