// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class GetNisNetworkRankingRequest extends TeaModel {
    /**
     * <p>The explicitly passed RAM user IDs.</p>
     */
    @NameInMap("AccountIds")
    public java.util.List<String> accountIds;

    /**
     * <p>The start timestamp. Unit: <strong>ms</strong>. If this parameter is not specified, the data of the last 1 hour is queried by default.</p>
     * 
     * <strong>example:</strong>
     * <p>1684373600099</p>
     */
    @NameInMap("BeginTime")
    public Long beginTime;

    /**
     * <p>The traffic direction based on Alibaba Cloud resources. Valid values:</p>
     * <ul>
     * <li>in: inbound traffic to the resource.</li>
     * <li>out: outbound traffic from the resource.</li>
     * </ul>
     * <blockquote>
     * <p>Notice: For cross-region network traffic analysis, only outbound traffic is collected. Therefore, if you specify in, it is processed as out.
     * For intra-region and inter-region performance observability, the source or destination must be specified in the Filter parameter. Therefore, specifying Direction has no effect.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>in</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The end timestamp. Unit: <strong>ms</strong>. If this parameter is not specified, the data of the last 1 hour is queried by default. If only BeginTime is specified, the data of 1 hour after BeginTime is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>1684379093000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The filter conditions for focused network traffic analysis.</p>
     */
    @NameInMap("Filter")
    public java.util.List<GetNisNetworkRankingRequestFilter> filter;

    /**
     * <p>The dimension for metric ranking. Valid values in different scenarios:
     *  <br>Full flow data ranking analysis:</p>
     * <ul>
     * <li>Tuple1: 1-tuple. Provides full flow data ranking analysis at the cloud IP address granularity. </li>
     * <li>Tuple2: 2-tuple. Provides full flow data ranking analysis at the source and destination IP address granularity. </li>
     * <li>Tuple5: 5-tuple. Provides full flow data ranking analysis at the source and destination IP address, port, and protocol granularity.</li>
     * </ul>
     * <p> Traffic statistics ranking analysis: </p>
     * <ul>
     * <li>Protocol: aggregates traffic by protocol type.</li>
     * <li>SourcePort: aggregates traffic by source port.</li>
     * <li>DestinationPort: aggregates traffic by destination port.</li>
     * <li>InstanceId: aggregates traffic by cloud resource ID.</li>
     * <li>IpPair: aggregates traffic by source and destination IP address pair.</li>
     * <li>Country: aggregates traffic by client country.</li>
     * <li>Province: aggregates traffic by client province.</li>
     * <li>City: aggregates traffic by client city.</li>
     * <li>ISP: aggregates traffic by client ISP.</li>
     * <li>ASN: aggregates traffic by client ISP ASN.</li>
     * <li>CityASN: aggregates traffic by client city and ISP ASN.</li>
     * <li>RegionPair: aggregates traffic by CEN cross-region access.</li>
     * </ul>
     * <p>Network access performance ranking analysis: </p>
     * <ul>
     * <li>CountryIsp: ranks the performance of accessing the Internet from a specified region by country and ISP. </li>
     * <li>Province: ranks the performance of accessing domestic provinces from a specified region.</li>
     * <li>ProvinceIsp: ranks the performance of accessing domestic provinces and ISPs from a specified region.</li>
     * <li>RegionPair: ranks the cross-region mutual access performance in Alibaba Cloud. </li>
     * <li>ZonePair: ranks the mutual access performance between zones in a specified region.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Protocol</p>
     */
    @NameInMap("GroupBy")
    public String groupBy;

    /**
     * <p>The metric for ranking Internet traffic. The value is case-sensitive. Valid values:</p>
     * <ul>
     * <li>bps: bits per second.</li>
     * <li>pps: packets per second.</li>
     * <li>ByteCount: total number of bytes.</li>
     * <li>PacketCount: total number of packets.</li>
     * <li>rtt: the RTT when a TCP connection is established.</li>
     * <li>RetransmitRate: the retransmission rate.</li>
     * <li>RatelimitDropPps: the packet drop rate due to throttling.</li>
     * <li>ActiveSessionCount: the number of concurrent sessions.</li>
     * <li>NewSessionPerSecond: the number of new sessions per second.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>bps</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The region of the resource.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionNo")
    public String regionNo;

    /**
     * <p>The type of Alibaba Cloud network resource used for traffic forwarding analysis. Valid values:</p>
     * <ul>
     * <li>AccessInternetIpV4: all Alibaba Cloud public IPv4 addresses.</li>
     * <li>AccessInternetIpV4Limited: all Alibaba Cloud public IPv4 addresses subject to region-based throttling.</li>
     * <li>ElasticIP: elastic IP addresses (EIPs) (IPv4).</li>
     * <li>PublicIpEcs: static public IP addresses assigned to ECS instances (IPv4).</li>
     * <li>PublicIpClb: static public IP addresses assigned to CLB instances (IPv4).</li>
     * <li>NAT: outbound Internet traffic through SNAT.</li>
     * <li>TR: traffic flowing through Cloud Enterprise Network (CEN) transit routers.</li>
     * <li>TRAttachment: traffic flowing through CEN network instances, including intra-region and inter-region connections.</li>
     * <li>VBR: traffic flowing through virtual border routers (VBRs).</li>
     * <li>GA: traffic flowing through Global Accelerator (GA).</li>
     * <li>InternetProbing: Internet probing quality data.</li>
     * <li>IntranetProbing: internal network probing quality data.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AccessInternetIpV4</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>The sort order. Default value: desc. Valid values:</p>
     * <ul>
     * <li>asc: ascending order.</li>
     * <li>desc: descending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("Sort")
    public String sort;

    /**
     * <p>The number of top-ranked results to display. Default value: <strong>10</strong>, which indicates that the top 10 results are displayed by default. Maximum value: <strong>100</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TopN")
    public Integer topN;

    /**
     * <p>Specifies whether to use the multi-account access mode. This parameter is reserved and currently not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("UseCrossAccount")
    public Boolean useCrossAccount;

    public static GetNisNetworkRankingRequest build(java.util.Map<String, ?> map) throws Exception {
        GetNisNetworkRankingRequest self = new GetNisNetworkRankingRequest();
        return TeaModel.build(map, self);
    }

    public GetNisNetworkRankingRequest setAccountIds(java.util.List<String> accountIds) {
        this.accountIds = accountIds;
        return this;
    }
    public java.util.List<String> getAccountIds() {
        return this.accountIds;
    }

    public GetNisNetworkRankingRequest setBeginTime(Long beginTime) {
        this.beginTime = beginTime;
        return this;
    }
    public Long getBeginTime() {
        return this.beginTime;
    }

    public GetNisNetworkRankingRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public GetNisNetworkRankingRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GetNisNetworkRankingRequest setFilter(java.util.List<GetNisNetworkRankingRequestFilter> filter) {
        this.filter = filter;
        return this;
    }
    public java.util.List<GetNisNetworkRankingRequestFilter> getFilter() {
        return this.filter;
    }

    public GetNisNetworkRankingRequest setGroupBy(String groupBy) {
        this.groupBy = groupBy;
        return this;
    }
    public String getGroupBy() {
        return this.groupBy;
    }

    public GetNisNetworkRankingRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public GetNisNetworkRankingRequest setRegionNo(String regionNo) {
        this.regionNo = regionNo;
        return this;
    }
    public String getRegionNo() {
        return this.regionNo;
    }

    public GetNisNetworkRankingRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public GetNisNetworkRankingRequest setSort(String sort) {
        this.sort = sort;
        return this;
    }
    public String getSort() {
        return this.sort;
    }

    public GetNisNetworkRankingRequest setTopN(Integer topN) {
        this.topN = topN;
        return this;
    }
    public Integer getTopN() {
        return this.topN;
    }

    public GetNisNetworkRankingRequest setUseCrossAccount(Boolean useCrossAccount) {
        this.useCrossAccount = useCrossAccount;
        return this;
    }
    public Boolean getUseCrossAccount() {
        return this.useCrossAccount;
    }

    public static class GetNisNetworkRankingRequestFilter extends TeaModel {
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
         * <p>lb-2zxxxxz1d</p>
         */
        @NameInMap("Value")
        public String value;

        public static GetNisNetworkRankingRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            GetNisNetworkRankingRequestFilter self = new GetNisNetworkRankingRequestFilter();
            return TeaModel.build(map, self);
        }

        public GetNisNetworkRankingRequestFilter setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetNisNetworkRankingRequestFilter setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
