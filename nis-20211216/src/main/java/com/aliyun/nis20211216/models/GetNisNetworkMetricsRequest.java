// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class GetNisNetworkMetricsRequest extends TeaModel {
    /**
     * <p>Explicitly passes the member account IDs.</p>
     */
    @NameInMap("AccountIds")
    public java.util.List<String> accountIds;

    /**
     * <p>The start time in <strong>ms</strong>, in the <strong>UNIX</strong> timestamp format. If not specified, the last 1 hour is queried by default. The earliest start time can be 7 days ago.</p>
     * 
     * <strong>example:</strong>
     * <p>1638239092000</p>
     */
    @NameInMap("BeginTime")
    public Long beginTime;

    /**
     * <p>The metric query parameter set for specific services. For metric descriptions in each scenario, see <a href="https://help.aliyun.com/document_detail/2833348.html">GetNisNetworkMetrics</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;name&quot;:&quot;ResourceId&quot;,&quot;value&quot;:&quot;vbr-uf6axy35jnyxbzenr6ai0&quot;},{&quot;name&quot;:&quot;Direction&quot;,&quot;value&quot;:&quot;out&quot;}]</p>
     */
    @NameInMap("Dimensions")
    public java.util.List<GetNisNetworkMetricsRequestDimensions> dimensions;

    /**
     * <p>The end time in <strong>ms</strong>, in the <strong>UNIX</strong> timestamp format. If not specified, the last 1 hour is queried by default. If only BeginTime is specified, the 1 hour after BeginTime is queried. The end time can be at most 24 hours after the start time.</p>
     * 
     * <strong>example:</strong>
     * <p>1684373700099</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The metric name. Valid values:</p>
     * <ul>
     * <li>bps: bits per second.</li>
     * <li>pps: packets per second.</li>
     * <li>rtt: the round-trip time (RTT) when a TCP connection is established.</li>
     * <li>RetransmitRate: the retransmission rate.</li>
     * <li>RatelimitDropPps: the rate of packets dropped due to throttling.</li>
     * <li>ActiveSessionCount: the number of concurrent sessions.</li>
     * <li>NewSessionPerSecond: the number of new sessions per second.</li>
     * <li>BandwidthUtilization: the bandwidth utilization.</li>
     * <li>passRate: the inspection pass rate.<blockquote>
     * <p>If no RTT data is available within the selected time range, it is because the connection is a persistent connection and the initial connection establishment was not triggered during this period.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>bps</p>
     */
    @NameInMap("MetricName")
    public String metricName;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shenzhen</p>
     */
    @NameInMap("RegionNo")
    public String regionNo;

    /**
     * <p>The type of Alibaba Cloud network resource used for traffic forwarding. Valid values:</p>
     * <ul>
     * <li>AccessInternetIpV4: all Alibaba Cloud public IPv4 addresses.</li>
     * <li>AccessInternetIpV4Limited: all Alibaba Cloud public IPv4 addresses subject to region-based throttling.</li>
     * <li>ElasticIP: Elastic IP addresses (EIPs) (IPv4).</li>
     * <li>PublicIpEcs: static public IP addresses assigned to ECS instances (IPv4).</li>
     * <li>PublicIpClb: static public IP addresses assigned to CLB instances (IPv4).</li>
     * <li>NAT: Internet access traffic through SNAT.</li>
     * <li>TR: traffic flowing through Cloud Enterprise Network (CEN) transit routers.</li>
     * <li>TRAttachment: traffic flowing through CEN network instances, including intra-region and inter-region connections. Intra-region connections have both inbound and outbound directions, while inter-region connections have only the outbound direction.</li>
     * <li>VBR: traffic flowing through virtual border routers (VBRs).</li>
     * <li>GA: traffic flowing through Global Accelerator (GA).</li>
     * <li>IntranetProbing: internal network quality probing data.</li>
     * <li>NisInspectionHistoryReportScore: inspection history scores.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>IntranetProbing</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>The sorting method. Default value: TimestampAscending. Valid values:</p>
     * <ul>
     * <li>TimestampAscending: sorts in ascending order of time.</li>
     * <li>TimestampDescending: sorts in descending order of time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>TimestampAscending</p>
     */
    @NameInMap("ScanBy")
    public String scanBy;

    /**
     * <p>The data aggregation granularity in minutes. If not specified, it is automatically selected based on the query time span: 5 minutes for a query time span of less than 1 hour, 1 hour for a query time span of 1 hour to 5 days, and 1 day for a query time span of more than 5 days.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("StepMinutes")
    public Integer stepMinutes;

    /**
     * <p>Specifies whether to use the multi-account access mode. This parameter is reserved and not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("UseCrossAccount")
    public Boolean useCrossAccount;

    public static GetNisNetworkMetricsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetNisNetworkMetricsRequest self = new GetNisNetworkMetricsRequest();
        return TeaModel.build(map, self);
    }

    public GetNisNetworkMetricsRequest setAccountIds(java.util.List<String> accountIds) {
        this.accountIds = accountIds;
        return this;
    }
    public java.util.List<String> getAccountIds() {
        return this.accountIds;
    }

    public GetNisNetworkMetricsRequest setBeginTime(Long beginTime) {
        this.beginTime = beginTime;
        return this;
    }
    public Long getBeginTime() {
        return this.beginTime;
    }

    public GetNisNetworkMetricsRequest setDimensions(java.util.List<GetNisNetworkMetricsRequestDimensions> dimensions) {
        this.dimensions = dimensions;
        return this;
    }
    public java.util.List<GetNisNetworkMetricsRequestDimensions> getDimensions() {
        return this.dimensions;
    }

    public GetNisNetworkMetricsRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GetNisNetworkMetricsRequest setMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }
    public String getMetricName() {
        return this.metricName;
    }

    public GetNisNetworkMetricsRequest setRegionNo(String regionNo) {
        this.regionNo = regionNo;
        return this;
    }
    public String getRegionNo() {
        return this.regionNo;
    }

    public GetNisNetworkMetricsRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public GetNisNetworkMetricsRequest setScanBy(String scanBy) {
        this.scanBy = scanBy;
        return this;
    }
    public String getScanBy() {
        return this.scanBy;
    }

    public GetNisNetworkMetricsRequest setStepMinutes(Integer stepMinutes) {
        this.stepMinutes = stepMinutes;
        return this;
    }
    public Integer getStepMinutes() {
        return this.stepMinutes;
    }

    public GetNisNetworkMetricsRequest setUseCrossAccount(Boolean useCrossAccount) {
        this.useCrossAccount = useCrossAccount;
        return this;
    }
    public Boolean getUseCrossAccount() {
        return this.useCrossAccount;
    }

    public static class GetNisNetworkMetricsRequestDimensions extends TeaModel {
        /**
         * <p>The name of the filter condition.</p>
         * 
         * <strong>example:</strong>
         * <p>instanceId</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The value of the filter condition.</p>
         * 
         * <strong>example:</strong>
         * <p>eip-sample*</p>
         */
        @NameInMap("Value")
        public String value;

        public static GetNisNetworkMetricsRequestDimensions build(java.util.Map<String, ?> map) throws Exception {
            GetNisNetworkMetricsRequestDimensions self = new GetNisNetworkMetricsRequestDimensions();
            return TeaModel.build(map, self);
        }

        public GetNisNetworkMetricsRequestDimensions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetNisNetworkMetricsRequestDimensions setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
