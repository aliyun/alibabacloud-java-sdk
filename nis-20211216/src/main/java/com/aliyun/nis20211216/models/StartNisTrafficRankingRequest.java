// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class StartNisTrafficRankingRequest extends TeaModel {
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
    public java.util.List<StartNisTrafficRankingRequestFilter> filter;

    /**
     * <p>The dimensions based on which traffic is aggregated and sorted.</p>
     */
    @NameInMap("GroupBy")
    public java.util.List<String> groupBy;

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

    public static StartNisTrafficRankingRequest build(java.util.Map<String, ?> map) throws Exception {
        StartNisTrafficRankingRequest self = new StartNisTrafficRankingRequest();
        return TeaModel.build(map, self);
    }

    public StartNisTrafficRankingRequest setBeginTime(Long beginTime) {
        this.beginTime = beginTime;
        return this;
    }
    public Long getBeginTime() {
        return this.beginTime;
    }

    public StartNisTrafficRankingRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public StartNisTrafficRankingRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public StartNisTrafficRankingRequest setFilter(java.util.List<StartNisTrafficRankingRequestFilter> filter) {
        this.filter = filter;
        return this;
    }
    public java.util.List<StartNisTrafficRankingRequestFilter> getFilter() {
        return this.filter;
    }

    public StartNisTrafficRankingRequest setGroupBy(java.util.List<String> groupBy) {
        this.groupBy = groupBy;
        return this;
    }
    public java.util.List<String> getGroupBy() {
        return this.groupBy;
    }

    public StartNisTrafficRankingRequest setLanguage(String language) {
        this.language = language;
        return this;
    }
    public String getLanguage() {
        return this.language;
    }

    public StartNisTrafficRankingRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public StartNisTrafficRankingRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public StartNisTrafficRankingRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public StartNisTrafficRankingRequest setRegionNo(String regionNo) {
        this.regionNo = regionNo;
        return this;
    }
    public String getRegionNo() {
        return this.regionNo;
    }

    public StartNisTrafficRankingRequest setSort(String sort) {
        this.sort = sort;
        return this;
    }
    public String getSort() {
        return this.sort;
    }

    public StartNisTrafficRankingRequest setStorageInterval(Integer storageInterval) {
        this.storageInterval = storageInterval;
        return this;
    }
    public Integer getStorageInterval() {
        return this.storageInterval;
    }

    public StartNisTrafficRankingRequest setTopN(Integer topN) {
        this.topN = topN;
        return this;
    }
    public Integer getTopN() {
        return this.topN;
    }

    public StartNisTrafficRankingRequest setTrafficAnalyzerId(String trafficAnalyzerId) {
        this.trafficAnalyzerId = trafficAnalyzerId;
        return this;
    }
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

    public StartNisTrafficRankingRequest setTrafficScenario(String trafficScenario) {
        this.trafficScenario = trafficScenario;
        return this;
    }
    public String getTrafficScenario() {
        return this.trafficScenario;
    }

    public StartNisTrafficRankingRequest setTupleDimension(String tupleDimension) {
        this.tupleDimension = tupleDimension;
        return this;
    }
    public String getTupleDimension() {
        return this.tupleDimension;
    }

    public static class StartNisTrafficRankingRequestFilter extends TeaModel {
        /**
         * <p>The supported filter condition label keys based on the TupleDimension and TrafficScenario fields:</p>
         * <ul>
         * <li><p><code>TrafficScenario = VpcFlowLogAll</code> / <code>VpcFlowLogInternet</code> (VPC flow log scenario):</p>
         * <ul>
         * <li><p>When <code>TupleDimension</code> is 1-tuple, the following keys are supported:</p>
         * <ul>
         * <li><code>FlowAction</code>: The action type executed on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
         * <li><code>VpcId</code>: The VPC ID. Supports multiple values.</li>
         * <li><code>VSwitchId</code>: The vSwitch ID. Supports multiple values.</li>
         * <li><code>NetworkInterfaceId</code>: The elastic network interfaces (ENIs) and network interface controller (NIC) ID. Supports multiple values.</li>
         * <li><code>EcsId</code>: The cloud server ECS ID. Supports multiple values.</li>
         * <li><code>CloudIp</code>: The cloud IP address. Supports multiple values.</li>
         * </ul>
         * </li>
         * <li><p>When <code>TupleDimension</code> is 2-tuple, the following keys are supported:</p>
         * <ul>
         * <li><code>FlowAction</code>: The action type executed on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
         * <li><code>VpcId</code>: The VPC ID. Supports multiple values.</li>
         * <li><code>VSwitchId</code>: The vSwitch ID. Supports multiple values.</li>
         * <li><code>NetworkInterfaceId</code>: The elastic network interfaces (ENIs) and network interface controller (NIC) ID. Supports multiple values.</li>
         * <li><code>EcsId</code>: The cloud server ECS ID. Supports multiple values.</li>
         * <li><code>SourceIp</code>: The source IP address. Supports multiple values.</li>
         * <li><code>DestinationIp</code>: The destination IP address. Supports multiple values.</li>
         * <li><code>TrafficPath</code>: The traffic path. Supports multiple values.</li>
         * </ul>
         * </li>
         * <li><p>When <code>TupleDimension</code> is 5-tuple, the following keys are supported:</p>
         * <ul>
         * <li><code>FlowAction</code>: The action type executed on the traffic after it matches the corresponding rule or policy. This parameter is required and does not support multiple values.</li>
         * <li><code>VpcId</code>: The VPC ID. Supports multiple values.</li>
         * <li><code>VSwitchId</code>: The vSwitch ID. Supports multiple values.</li>
         * <li><code>NetworkInterfaceId</code>: The elastic network interfaces (ENIs) and network interface controller (NIC) ID. Supports multiple values.</li>
         * <li><code>EcsId</code>: The cloud server ECS ID. Supports multiple values.</li>
         * <li><code>SourceIp</code>: The source IP address.</li>
         * <li><code>DestinationIp</code>: The destination IP address.</li>
         * <li><code>TrafficPath</code>: The traffic path. Supports multiple values.</li>
         * <li><code>SourcePort</code>: The source port. Supports multiple values.</li>
         * <li><code>DestinationPort</code>: The destination port. Supports multiple values.</li>
         * <li><code>Protocol</code>: The network protocol. Supports multiple values.</li>
         * </ul>
         * </li>
         * <li><p>In the VPC public network scenario (<code>TrafficScenario = VpcFlowLogInternet</code>), when filtering by the Internet location, the following keys are additionally supported:</p>
         * <ul>
         * <li><code>ClientCountry</code>: Filters network traffic analysis scope by country. Supports multiple values.</li>
         * <li><code>ClientCity</code>: Filters network traffic analysis scope by city. Supports multiple values.</li>
         * <li><code>ClientAsn</code>: Filters network traffic analysis scope by ASN. Supports multiple values.</li>
         * <li><code>ClientIsp</code>: Filters network traffic analysis scope by client ISP. Supports multiple values.</li>
         * </ul>
         * </li>
         * <li><p>In VPC scenarios, filtering by traffic metrics is supported for all:</p>
         * <ul>
         * <li><code>MinBytes</code>: The minimum traffic volume for sorting, in bytes. Does not support multiple values.</li>
         * <li><code>MaxBytes</code>: The maximum traffic volume for sorting, in bytes. Does not support multiple values.</li>
         * <li><code>MinRoundTripTime</code>: The minimum RTT for sorting, in milliseconds. Does not support multiple values.</li>
         * <li><code>MaxRoundTripTime</code>: The maximum RTT for sorting, in milliseconds. Does not support multiple values.</li>
         * <li><code>MinPackages</code>: The minimum number of packets for sorting. Does not support multiple values.</li>
         * <li><code>MaxPackages</code>: The maximum number of packets for sorting. Does not support multiple values.</li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * <hr>
         * <ul>
         * <li><p><code>TrafficScenario = TRFlowlog</code> (TR flow log scenario):</p>
         * <ul>
         * <li><p>When querying 2-tuple or adaptively using 2-tuple, the following keys are supported:</p>
         * <ul>
         * <li><code>TransitRouterAttachmentId</code>: The forward routing router attachment ID. This parameter is required and does not support multiple values.</li>
         * <li><code>TransitRouterPairAttachmentId</code>: The peer forward routing router attachment ID. Supports multiple values.</li>
         * <li><code>TransitRouterId</code>: The forward routing router instance ID. Supports multiple values.</li>
         * <li><code>SourceIp</code>: The source IP address. Does not support multiple values when Operator is set to like, and supports multiple values when Operator is not set to like.</li>
         * <li><code>DestinationIp</code>: The destination IP address. Does not support multiple values when Operator is set to like, and supports multiple values when Operator is not set to like.</li>
         * <li><code>Dscp</code>: The differentiated services code point (DSCP). Supports multiple values.</li>
         * </ul>
         * </li>
         * <li><p>When querying 5-tuple or adaptively using 5-tuple, the following keys are additionally supported based on 2-tuple:</p>
         * <ul>
         * <li><code>Protocol</code>: The network protocol. Supports multiple values.</li>
         * <li><code>SourcePort</code>: The source port. Supports multiple values.</li>
         * <li><code>DestinationPort</code>: The destination port. Supports multiple values.</li>
         * </ul>
         * </li>
         * <li><p>In <code>non-cross-region TR scenarios</code>, the following keys are additionally supported:</p>
         * <ul>
         * <li><code>TransitRouterSourceResourceId</code>: The source network instance ID. Supports multiple values.</li>
         * <li><code>TransitRouterDestinationResourceId</code>: The destination network instance ID. Supports multiple values.</li>
         * </ul>
         * </li>
         * <li><p>In <code>VPC connection traffic scenarios</code>, the following keys are additionally supported:</p>
         * <ul>
         * <li><code>TransitRouterSourceNetworkInterface</code>: The source forward routing router elastic network interfaces (ENIs) and network interface controller (NIC). Supports multiple values.</li>
         * <li><code>TransitRouterDestinationNetworkInterface</code>: The destination forward routing router elastic network interfaces (ENIs) and network interface controller (NIC). Supports multiple values.</li>
         * </ul>
         * </li>
         * <li><p>In TR scenarios, filtering by traffic metrics is supported for all:</p>
         * <ul>
         * <li><code>MinBytes</code>: The minimum traffic volume for sorting, in bytes. Does not support multiple values.</li>
         * <li><code>MaxBytes</code>: The maximum traffic volume for sorting, in bytes. Does not support multiple values.</li>
         * <li><code>MinPackages</code>: The minimum number of packets for sorting. Does not support multiple values.</li>
         * <li><code>MaxPackages</code>: The maximum number of packets for sorting. Does not support multiple values.</li>
         * <li><code>MinPacketsLostNoRoute</code>: The minimum number of packets dropped due to no route. Does not support multiple values.</li>
         * <li><code>MinPacketsLostBlackhole</code>: The minimum number of packets dropped due to blackhole routing. Does not support multiple values.</li>
         * <li><code>MinPacketsLostTTLExpired</code>: The minimum number of packets dropped due to TTL timeout. Does not support multiple values.</li>
         * <li><code>MaxPacketsLostNoRoute</code>: The maximum number of packets dropped due to no route. Does not support multiple values.</li>
         * <li><code>MaxPacketsLostBlackhole</code>: The maximum number of packets dropped due to blackhole routing. Does not support multiple values.</li>
         * <li><code>MaxPacketsLostTTLExpired</code>: The maximum number of packets dropped due to TTL timeout. Does not support multiple values.</li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * <hr>
         * <ul>
         * <li><p><code>TrafficScenario = CbwpMetric</code> (Internet Shared Bandwidth metric analysis scenario):</p>
         * <ul>
         * <li><p>Filter by conditions, the following keys are supported:</p>
         * <ul>
         * <li><code>PublicIpAddress</code>: The public IP address of the associated EIP. Does not support multiple values when Operator is set to like, and supports multiple values when Operator is not set to like.</li>
         * <li><code>BindingResourceType</code>: The resource type of the instance associated with the EIP. Supports multiple values.</li>
         * <li><code>BindingResourceId</code>: The resource ID of the instance associated with the EIP. Supports multiple values.</li>
         * <li><code>CbwpId</code>: The Internet Shared Bandwidth plan ID. This parameter is required and does not support multiple values.</li>
         * <li><code>InstanceId</code>: The EIP ID associated with the Internet Shared Bandwidth plan. Supports multiple values.</li>
         * </ul>
         * </li>
         * <li><p>In CBWP scenarios, filtering by traffic metrics is supported for all:</p>
         * <ul>
         * <li><code>MinBytes</code>: The minimum traffic volume for sorting, in bytes. Does not support multiple values.</li>
         * <li><code>MaxBytes</code>: The maximum traffic volume for sorting, in bytes. Does not support multiple values.</li>
         * <li><code>MinPackages</code>: The minimum number of packets for sorting. Does not support multiple values.</li>
         * <li><code>MaxPackages</code>: The maximum number of packets for sorting. Does not support multiple values.</li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FlowAction</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The operator used for character string matching on the specified value based on the key type. Some keys support operators for each branch. Valid values (default value: <code>in</code>):</p>
         * <ul>
         * <li><code>in</code>: Equal to.</li>
         * <li><code>not in</code>: Not equal to.</li>
         * <li><code>like</code>: Contains.</li>
         * </ul>
         * <p>Based on the TupleDimension and TrafficScenario fields, the support for <code>like</code> is as follows:</p>
         * <ul>
         * <li><p><code>TrafficScenario = VpcFlowLogAll</code> / <code>VpcFlowLogInternet</code> (VPC flow log scenario):</p>
         * <ul>
         * <li>When the key is one of the following fields, <code>like</code> is supported:<ul>
         * <li><code>CloudIp</code></li>
         * <li><code>SourceIp</code></li>
         * <li><code>DestinationIp</code></li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * <li><p><code>TrafficScenario = TRFlowlog</code> (TR flow log scenario):</p>
         * <ul>
         * <li>When the key is one of the following fields, <code>like</code> is supported:<ul>
         * <li><code>SourceIp</code></li>
         * <li><code>DestinationIp</code></li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * <li><p><code>TrafficScenario = CbwpMetric</code> (Internet Shared Bandwidth metric analysis scenario):</p>
         * <ul>
         * <li>When the key is one of the following fields, <code>like</code> is supported:<ul>
         * <li><code>PublicIpAddress</code></li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * <p>Except for the preceding fields, other fields only support the <code>in</code> and <code>not in</code> operators.</p>
         * 
         * <strong>example:</strong>
         * <p>in</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The value of the filter condition.</p>
         */
        @NameInMap("Value")
        public java.util.List<String> value;

        public static StartNisTrafficRankingRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            StartNisTrafficRankingRequestFilter self = new StartNisTrafficRankingRequestFilter();
            return TeaModel.build(map, self);
        }

        public StartNisTrafficRankingRequestFilter setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public StartNisTrafficRankingRequestFilter setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public StartNisTrafficRankingRequestFilter setValue(java.util.List<String> value) {
            this.value = value;
            return this;
        }
        public java.util.List<String> getValue() {
            return this.value;
        }

    }

}
