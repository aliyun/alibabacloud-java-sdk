// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class GetNisTrafficMetricsRequest extends TeaModel {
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
    public java.util.List<GetNisTrafficMetricsRequestFilter> filter;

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

    public static GetNisTrafficMetricsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetNisTrafficMetricsRequest self = new GetNisTrafficMetricsRequest();
        return TeaModel.build(map, self);
    }

    public GetNisTrafficMetricsRequest setBeginTime(Long beginTime) {
        this.beginTime = beginTime;
        return this;
    }
    public Long getBeginTime() {
        return this.beginTime;
    }

    public GetNisTrafficMetricsRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public GetNisTrafficMetricsRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GetNisTrafficMetricsRequest setFilter(java.util.List<GetNisTrafficMetricsRequestFilter> filter) {
        this.filter = filter;
        return this;
    }
    public java.util.List<GetNisTrafficMetricsRequestFilter> getFilter() {
        return this.filter;
    }

    public GetNisTrafficMetricsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public GetNisTrafficMetricsRequest setMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }
    public String getMetricName() {
        return this.metricName;
    }

    public GetNisTrafficMetricsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public GetNisTrafficMetricsRequest setRegionNo(String regionNo) {
        this.regionNo = regionNo;
        return this;
    }
    public String getRegionNo() {
        return this.regionNo;
    }

    public GetNisTrafficMetricsRequest setScanBy(String scanBy) {
        this.scanBy = scanBy;
        return this;
    }
    public String getScanBy() {
        return this.scanBy;
    }

    public GetNisTrafficMetricsRequest setStepMinutes(Integer stepMinutes) {
        this.stepMinutes = stepMinutes;
        return this;
    }
    public Integer getStepMinutes() {
        return this.stepMinutes;
    }

    public GetNisTrafficMetricsRequest setStorageInterval(Integer storageInterval) {
        this.storageInterval = storageInterval;
        return this;
    }
    public Integer getStorageInterval() {
        return this.storageInterval;
    }

    public GetNisTrafficMetricsRequest setTrafficAnalyzerId(String trafficAnalyzerId) {
        this.trafficAnalyzerId = trafficAnalyzerId;
        return this;
    }
    public String getTrafficAnalyzerId() {
        return this.trafficAnalyzerId;
    }

    public GetNisTrafficMetricsRequest setTrafficScenario(String trafficScenario) {
        this.trafficScenario = trafficScenario;
        return this;
    }
    public String getTrafficScenario() {
        return this.trafficScenario;
    }

    public GetNisTrafficMetricsRequest setTupleDimension(String tupleDimension) {
        this.tupleDimension = tupleDimension;
        return this;
    }
    public String getTupleDimension() {
        return this.tupleDimension;
    }

    public static class GetNisTrafficMetricsRequestFilter extends TeaModel {
        /**
         * <p>Based on the TupleDimension and TrafficScenario fields, the supported filter condition label keys are as follows:</p>
         * <ul>
         * <li><p><code>TrafficScenario = VpcFlowLogAll</code> / <code>VpcFlowLogInternet</code> (VPC flow log scenarios):</p>
         * <ul>
         * <li><p>When <code>TupleDimension</code> is 1-tuple, the following keys are supported:</p>
         * <ul>
         * <li><code>FlowAction</code>: The action type executed on the traffic after it matches the corresponding rule or policy. Required. Single value only.</li>
         * <li><code>VpcId</code>: The VPC ID. Multiple values allowed.</li>
         * <li><code>VSwitchId</code>: The vSwitch ID. Multiple values allowed.</li>
         * <li><code>NetworkInterfaceId</code>: The network interface controller (NIC) ID. Multiple values allowed.</li>
         * <li><code>EcsId</code>: The ECS instance ID. Multiple values allowed.</li>
         * <li><code>CloudIp</code>: The cloud IP address. Multiple values allowed.</li>
         * </ul>
         * </li>
         * <li><p>When <code>TupleDimension</code> is 2-tuple, the following keys are supported:</p>
         * <ul>
         * <li><code>FlowAction</code>: The action type executed on the traffic after it matches the corresponding rule or policy. Required. Single value only.</li>
         * <li><code>VpcId</code>: The VPC ID. Multiple values allowed.</li>
         * <li><code>VSwitchId</code>: The vSwitch ID. Multiple values allowed.</li>
         * <li><code>NetworkInterfaceId</code>: The network interface controller (NIC) ID. Multiple values allowed.</li>
         * <li><code>EcsId</code>: The ECS instance ID. Multiple values allowed.</li>
         * <li><code>SourceIp</code>: The source IP address. Multiple values allowed.</li>
         * <li><code>DestinationIp</code>: The destination IP address. Multiple values allowed.</li>
         * <li><code>TrafficPath</code>: The traffic path. Multiple values allowed.</li>
         * </ul>
         * </li>
         * <li><p>When <code>TupleDimension</code> is 5-tuple, the following keys are supported:</p>
         * <ul>
         * <li><code>FlowAction</code>: The action type executed on the traffic after it matches the corresponding rule or policy. Required. Single value only.</li>
         * <li><code>VpcId</code>: The VPC ID. Multiple values allowed.</li>
         * <li><code>VSwitchId</code>: The vSwitch ID. Multiple values allowed.</li>
         * <li><code>NetworkInterfaceId</code>: The network interface controller (NIC) ID. Multiple values allowed.</li>
         * <li><code>EcsId</code>: The ECS instance ID. Multiple values allowed.</li>
         * <li><code>SourceIp</code>: The source IP address.</li>
         * <li><code>DestinationIp</code>: The destination IP address.</li>
         * <li><code>TrafficPath</code>: The traffic path. Multiple values allowed.</li>
         * <li><code>SourcePort</code>: The source port. Multiple values allowed.</li>
         * <li><code>DestinationPort</code>: The destination port. Multiple values allowed.</li>
         * <li><code>Protocol</code>: The network protocol. Multiple values allowed.</li>
         * </ul>
         * </li>
         * <li><p>In the VPC Internet scenario (<code>TrafficScenario = VpcFlowLogInternet</code>), when filtering by the Internet location, the following additional keys are supported:</p>
         * <ul>
         * <li><code>ClientCountry</code>: Filters the network traffic analysis scope by country. Multiple values allowed.</li>
         * <li><code>ClientCity</code>: Filters the network traffic analysis scope by city. Multiple values allowed.</li>
         * <li><code>ClientAsn</code>: Filters the network traffic analysis scope by ASN. Multiple values allowed.</li>
         * <li><code>ClientIsp</code>: Filters the network traffic analysis scope by client ISP. Multiple values allowed.</li>
         * </ul>
         * </li>
         * <li><p>In VPC scenarios, filtering by traffic metrics is supported:</p>
         * <ul>
         * <li><code>MinBytes</code>: The minimum traffic volume for sorting, in bytes. Single value only.</li>
         * <li><code>MaxBytes</code>: The maximum traffic volume for sorting, in bytes. Single value only.</li>
         * <li><code>MinRoundTripTime</code>: The minimum RTT for sorting, in milliseconds. Single value only.</li>
         * <li><code>MaxRoundTripTime</code>: The maximum RTT for sorting, in milliseconds. Single value only.</li>
         * <li><code>MinPackages</code>: The minimum number of packets for sorting. Single value only.</li>
         * <li><code>MaxPackages</code>: The maximum number of packets for sorting. Single value only.</li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * <hr>
         * <ul>
         * <li><p><code>TrafficScenario = TRFlowlog</code> (Transit router flow log scenario):</p>
         * <ul>
         * <li><p>When querying 2-tuple or adaptively using 2-tuple, the following keys are supported:</p>
         * <ul>
         * <li><code>TransitRouterAttachmentId</code>: The network instance connection ID. Required. Single value only.</li>
         * <li><code>TransitRouterPairAttachmentId</code>: The peer transit router connection ID. Multiple values allowed.</li>
         * <li><code>TransitRouterId</code>: The transit router instance ID. Multiple values allowed.</li>
         * <li><code>SourceIp</code>: The source IP address. Single value only when Operator is like. Multiple values allowed otherwise.</li>
         * <li><code>DestinationIp</code>: The destination IP address. Single value only when Operator is like. Multiple values allowed otherwise.</li>
         * <li><code>Dscp</code>: The differentiated services code point. Multiple values allowed.</li>
         * </ul>
         * </li>
         * <li><p>When querying 5-tuple or adaptively using 5-tuple, the following additional keys are supported on top of the 2-tuple keys:</p>
         * <ul>
         * <li><code>Protocol</code>: The network protocol. Multiple values allowed.</li>
         * <li><code>SourcePort</code>: The source port. Multiple values allowed.</li>
         * <li><code>DestinationPort</code>: The destination port. Multiple values allowed.</li>
         * </ul>
         * </li>
         * <li><p>In <code>non-transit router cross-region scenarios</code>, the following additional keys are supported:</p>
         * <ul>
         * <li><code>TransitRouterSourceResourceId</code>: The source network instance ID. Multiple values allowed.</li>
         * <li><code>TransitRouterDestinationResourceId</code>: The destination network instance ID. Multiple values allowed.</li>
         * </ul>
         * </li>
         * <li><p>In <code>VPC connection traffic scenarios</code>, the following additional keys are supported:</p>
         * <ul>
         * <li><code>TransitRouterSourceNetworkInterface</code>: The source transit routing network interface controller (NIC). Multiple values allowed.</li>
         * <li><code>TransitRouterDestinationNetworkInterface</code>: The destination transit routing network interface controller (NIC). Multiple values allowed.</li>
         * </ul>
         * </li>
         * <li><p>In transit router scenarios, filtering by traffic metrics is supported:</p>
         * <ul>
         * <li><code>MinBytes</code>: The minimum traffic volume for sorting, in bytes. Single value only.</li>
         * <li><code>MaxBytes</code>: The maximum traffic volume for sorting, in bytes. Single value only.</li>
         * <li><code>MinPackages</code>: The minimum number of packets for sorting. Single value only.</li>
         * <li><code>MaxPackages</code>: The maximum number of packets for sorting. Single value only.</li>
         * <li><code>MinPacketsLostNoRoute</code>: The minimum no-route packet loss count. Single value only.</li>
         * <li><code>MinPacketsLostBlackhole</code>: The minimum blackhole route packet loss count. Single value only.</li>
         * <li><code>MinPacketsLostTTLExpired</code>: The minimum TTL timeout packet loss count. Single value only.</li>
         * <li><code>MaxPacketsLostNoRoute</code>: The maximum no-route packet loss count. Single value only.</li>
         * <li><code>MaxPacketsLostBlackhole</code>: The maximum blackhole route packet loss count. Single value only.</li>
         * <li><code>MaxPacketsLostTTLExpired</code>: The maximum TTL timeout packet loss count. Single value only.</li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * <hr>
         * <ul>
         * <li><p><code>TrafficScenario = CbwpMetric</code> (Internet Shared Bandwidth metric analysis scenario):</p>
         * <ul>
         * <li><p>Filtering by conditions supports the following keys:</p>
         * <ul>
         * <li><code>PublicIpAddress</code>: The public IP address of the bound EIP. Single value only when Operator is like. Multiple values allowed otherwise.</li>
         * <li><code>BindingResourceType</code>: The resource type of the instance bound to the EIP. Multiple values allowed.</li>
         * <li><code>BindingResourceId</code>: The resource ID of the instance bound to the EIP. Multiple values allowed.</li>
         * <li><code>CbwpId</code>: The Internet Shared Bandwidth plan ID. Required. Single value only.</li>
         * <li><code>InstanceId</code>: The EIP ID bound to the Internet Shared Bandwidth plan. Multiple values allowed.</li>
         * </ul>
         * </li>
         * <li><p>In Internet Shared Bandwidth scenarios, filtering by traffic metrics is supported:</p>
         * <ul>
         * <li><code>MinBytes</code>: The minimum traffic volume for sorting, in bytes. Single value only.</li>
         * <li><code>MaxBytes</code>: The maximum traffic volume for sorting, in bytes. Single value only.</li>
         * <li><code>MinPackages</code>: The minimum number of packets for sorting. Single value only.</li>
         * <li><code>MaxPackages</code>: The maximum number of packets for sorting. Single value only.</li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NetworkInterfaceId</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The filter operator.</p>
         * <ul>
         * <li>Transit router and Internet Shared Bandwidth scenarios:<ul>
         * <li>Defaults to in if not specified.</li>
         * <li>like indicates prefix matching and only one Value can be passed.</li>
         * </ul>
         * </li>
         * <li>VPC scenarios:<ul>
         * <li>This parameter is currently ignored and uniformly processed as IN.</li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>in</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The filter value corresponding to the filter key type.</p>
         * <p>Based on the <code>TupleDimension</code> and <code>TrafficScenario</code> fields, the supported values are as follows:</p>
         * <ul>
         * <li><p><code>TrafficScenario = VpcFlowLogAll</code> / <code>VpcFlowLogInternet</code> (VPC flow log scenarios)</p>
         * <ul>
         * <li>When the key is <code>FlowAction</code>, the value enumerations are:<ul>
         * <li><code>ACCEPT</code> (default is <code>Accept</code>): Traffic allowed by security groups and network ACLs.</li>
         * <li><code>REJECT</code>: Traffic denied by security groups and network ACLs.</li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * <li><p><code>TrafficScenario = TRFlowlog</code> (Transit router flow log scenario)</p>
         * <ul>
         * <li>When the key is <code>TransitRouterAttachmentId</code>, it is required, and the corresponding value is also required (specify a specific VPC connection, VPN connection, VBR connection, ECR connection, cross-region connection, or network instance connection ID).</li>
         * </ul>
         * </li>
         * <li><p><code>TrafficScenario = CbwpMetric</code> (Internet Shared Bandwidth metric analysis scenario)</p>
         * <ul>
         * <li>When the key is <code>CbwpId</code>, it is required, and the corresponding value is also required (specify a specific Internet Shared Bandwidth plan ID).</li>
         * </ul>
         * </li>
         * </ul>
         */
        @NameInMap("Value")
        public java.util.List<String> value;

        public static GetNisTrafficMetricsRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            GetNisTrafficMetricsRequestFilter self = new GetNisTrafficMetricsRequestFilter();
            return TeaModel.build(map, self);
        }

        public GetNisTrafficMetricsRequestFilter setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetNisTrafficMetricsRequestFilter setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public GetNisTrafficMetricsRequestFilter setValue(java.util.List<String> value) {
            this.value = value;
            return this;
        }
        public java.util.List<String> getValue() {
            return this.value;
        }

    }

}
