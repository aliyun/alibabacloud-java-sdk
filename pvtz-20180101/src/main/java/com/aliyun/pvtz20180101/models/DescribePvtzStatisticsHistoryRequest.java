// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class DescribePvtzStatisticsHistoryRequest extends TeaModel {
    /**
     * <p>The domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>The end time (timestamp).</p>
     * 
     * <strong>example:</strong>
     * <p>1571673600000</p>
     */
    @NameInMap("EndTimestamp")
    public String endTimestamp;

    /**
     * <p>The statistics module.</p>
     * 
     * <strong>example:</strong>
     * <p>Statistics module (AUTH\FORWARD)</p>
     */
    @NameInMap("Module")
    public String module;

    /**
     * <p>The network parameters.</p>
     */
    @NameInMap("NetworkParams")
    public java.util.List<DescribePvtzStatisticsHistoryRequestNetworkParams> networkParams;

    /**
     * <p>The DNS response code.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Rcode")
    public String rcode;

    /**
     * <p>The service region.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("ServerRegion")
    public String serverRegion;

    /**
     * <p>The start time (timestamp).</p>
     * 
     * <strong>example:</strong>
     * <p>1516779348000</p>
     */
    @NameInMap("StartTimestamp")
    public String startTimestamp;

    /**
     * <p>The collection statistics type.</p>
     * 
     * <strong>example:</strong>
     * <p>PROTOCOL: statistics on DNS requests by UDP and TCP protocols (only for global domain name statistics).
     * FORWARD: forwarded resolution volume, including the number of successful resolutions, failed resolutions, and total resolutions.
     * RECURSION: recursive resolution volume, including the number of successful resolutions, failed resolutions, and total resolutions.
     * QTYPE: distribution of DNS request record types, such as A, AAAA, CNAME, and MX.
     * RCODE: statistics on DNS negative responses.
     * SUCCESS_RATIO: average resolution success rate (resolution success rate = number of valid responses matching the requested record type (QTYPE) / total number of resolutions).
     * LATENCY: average DNS resolution latency (ms), which refers to the average time taken by Alibaba Cloud DNS servers from receiving a DNS query request to generating and returning a resolution response.
     * REQUEST: statistics on DNS request volume, showing the QPS query trend</p>
     */
    @NameInMap("StatisticalType")
    public String statisticalType;

    /**
     * <p>The zone name.</p>
     * 
     * <strong>example:</strong>
     * <p>host.local</p>
     */
    @NameInMap("ZoneName")
    public String zoneName;

    public static DescribePvtzStatisticsHistoryRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePvtzStatisticsHistoryRequest self = new DescribePvtzStatisticsHistoryRequest();
        return TeaModel.build(map, self);
    }

    public DescribePvtzStatisticsHistoryRequest setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public DescribePvtzStatisticsHistoryRequest setEndTimestamp(String endTimestamp) {
        this.endTimestamp = endTimestamp;
        return this;
    }
    public String getEndTimestamp() {
        return this.endTimestamp;
    }

    public DescribePvtzStatisticsHistoryRequest setModule(String module) {
        this.module = module;
        return this;
    }
    public String getModule() {
        return this.module;
    }

    public DescribePvtzStatisticsHistoryRequest setNetworkParams(java.util.List<DescribePvtzStatisticsHistoryRequestNetworkParams> networkParams) {
        this.networkParams = networkParams;
        return this;
    }
    public java.util.List<DescribePvtzStatisticsHistoryRequestNetworkParams> getNetworkParams() {
        return this.networkParams;
    }

    public DescribePvtzStatisticsHistoryRequest setRcode(String rcode) {
        this.rcode = rcode;
        return this;
    }
    public String getRcode() {
        return this.rcode;
    }

    public DescribePvtzStatisticsHistoryRequest setServerRegion(String serverRegion) {
        this.serverRegion = serverRegion;
        return this;
    }
    public String getServerRegion() {
        return this.serverRegion;
    }

    public DescribePvtzStatisticsHistoryRequest setStartTimestamp(String startTimestamp) {
        this.startTimestamp = startTimestamp;
        return this;
    }
    public String getStartTimestamp() {
        return this.startTimestamp;
    }

    public DescribePvtzStatisticsHistoryRequest setStatisticalType(String statisticalType) {
        this.statisticalType = statisticalType;
        return this;
    }
    public String getStatisticalType() {
        return this.statisticalType;
    }

    public DescribePvtzStatisticsHistoryRequest setZoneName(String zoneName) {
        this.zoneName = zoneName;
        return this;
    }
    public String getZoneName() {
        return this.zoneName;
    }

    public static class DescribePvtzStatisticsHistoryRequestNetworkParams extends TeaModel {
        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The VPC ID. The unique identifier of the VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1hneq5pcy2gv87op0uf</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        /**
         * <p>The VPC owner.</p>
         * 
         * <strong>example:</strong>
         * <p>1634808626233933</p>
         */
        @NameInMap("VpcOwner")
        public String vpcOwner;

        /**
         * <p>The VPC type. Valid values:</p>
         * <ul>
         * <li><p>STANDARD: standard VPC.</p>
         * </li>
         * <li><p>EDS: EDS workspace VPC.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("VpcType")
        public String vpcType;

        public static DescribePvtzStatisticsHistoryRequestNetworkParams build(java.util.Map<String, ?> map) throws Exception {
            DescribePvtzStatisticsHistoryRequestNetworkParams self = new DescribePvtzStatisticsHistoryRequestNetworkParams();
            return TeaModel.build(map, self);
        }

        public DescribePvtzStatisticsHistoryRequestNetworkParams setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public DescribePvtzStatisticsHistoryRequestNetworkParams setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

        public DescribePvtzStatisticsHistoryRequestNetworkParams setVpcOwner(String vpcOwner) {
            this.vpcOwner = vpcOwner;
            return this;
        }
        public String getVpcOwner() {
            return this.vpcOwner;
        }

        public DescribePvtzStatisticsHistoryRequestNetworkParams setVpcType(String vpcType) {
            this.vpcType = vpcType;
            return this;
        }
        public String getVpcType() {
            return this.vpcType;
        }

    }

}
