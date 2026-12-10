// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class GetNatTopNRequest extends TeaModel {
    /**
     * <p>The start timestamp in milliseconds for the metric query. If <strong>EndTime</strong> is not specified, the query returns data at the point in time specified by <strong>BeginTime</strong>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1638239092000</p>
     */
    @NameInMap("BeginTime")
    public Long beginTime;

    /**
     * <p>The end timestamp in milliseconds for the metric query. The maximum difference between <strong>BeginTime</strong> and <strong>EndTime</strong> cannot exceed 24 hours, which is <strong>86400000</strong> milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1638239093000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The IP address for which to query monitoring metrics. If the Ip parameter is specified, you do not need to specify <strong>TopN</strong> or <strong>OrderBy</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>192.168.156.101</p>
     */
    @NameInMap("Ip")
    public String ip;

    /**
     * <p>The instance ID of the NAT gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ngw-sample***</p>
     */
    @NameInMap("NatGatewayId")
    public String natGatewayId;

    /**
     * <p>The metric used to rank the real-time SNAT forwarding data of the NAT gateway. Valid values:</p>
     * <ul>
     * <li><strong>InBps</strong>: inbound traffic. Unit: bit/s.</li>
     * <li><strong>OutBps</strong>: outbound traffic. Unit: bit/s.</li>
     * <li><strong>InPps</strong>: inbound packet rate. Unit: packets per second.</li>
     * <li><strong>OutPps</strong>: outbound packet rate. Unit: packets per second.</li>
     * <li><strong>NewSessionPerSecond</strong>: New Connections. Unit: connections per second.</li>
     * <li><strong>ActiveSessionCount</strong>: Concurrent Connections. Unit: connections.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>InBps</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>The region ID of the NAT gateway instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The number of entries to return for the real-time SNAT forwarding data rankings of the NAT gateway. Valid values: <strong>1 to 100</strong>. Default value: <strong>10</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TopN")
    public Integer topN;

    public static GetNatTopNRequest build(java.util.Map<String, ?> map) throws Exception {
        GetNatTopNRequest self = new GetNatTopNRequest();
        return TeaModel.build(map, self);
    }

    public GetNatTopNRequest setBeginTime(Long beginTime) {
        this.beginTime = beginTime;
        return this;
    }
    public Long getBeginTime() {
        return this.beginTime;
    }

    public GetNatTopNRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GetNatTopNRequest setIp(String ip) {
        this.ip = ip;
        return this;
    }
    public String getIp() {
        return this.ip;
    }

    public GetNatTopNRequest setNatGatewayId(String natGatewayId) {
        this.natGatewayId = natGatewayId;
        return this;
    }
    public String getNatGatewayId() {
        return this.natGatewayId;
    }

    public GetNatTopNRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public GetNatTopNRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetNatTopNRequest setTopN(Integer topN) {
        this.topN = topN;
        return this;
    }
    public Integer getTopN() {
        return this.topN;
    }

}
