// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class GetInternetTupleResponseBody extends TeaModel {
    /**
     * <p>The ranked list of Internet traffic details.</p>
     */
    @NameInMap("Data")
    public java.util.List<GetInternetTupleResponseBodyData> data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>D5E98683-355B-5867-8D3D-A24755F6895B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetInternetTupleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetInternetTupleResponseBody self = new GetInternetTupleResponseBody();
        return TeaModel.build(map, self);
    }

    public GetInternetTupleResponseBody setData(java.util.List<GetInternetTupleResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<GetInternetTupleResponseBodyData> getData() {
        return this.data;
    }

    public GetInternetTupleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetInternetTupleResponseBodyData extends TeaModel {
        /**
         * <p>The access point where traffic enters Alibaba Cloud. </p>
         * <blockquote>
         * <p>This parameter is valid only when <strong>InstanceId</strong> is an Anycast elastic IP address.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cn-hongkong-pop</p>
         */
        @NameInMap("AccessRegion")
        public String accessRegion;

        /**
         * <p>The data timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1684373600099</p>
         */
        @NameInMap("BeginTime")
        public String beginTime;

        /**
         * <p>The traffic volume in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>88</p>
         */
        @NameInMap("ByteCount")
        public Double byteCount;

        /**
         * <p>The city on the Alibaba Cloud side.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou</p>
         */
        @NameInMap("CloudCity")
        public String cloudCity;

        /**
         * <p>The country or region on the Alibaba Cloud side.</p>
         * 
         * <strong>example:</strong>
         * <p>China</p>
         */
        @NameInMap("CloudCountry")
        public String cloudCountry;

        /**
         * <p>The IP address on the Alibaba Cloud side.</p>
         * 
         * <strong>example:</strong>
         * <p>112.74.XX.XX</p>
         */
        @NameInMap("CloudIp")
        public String cloudIp;

        /**
         * <p>The Internet service provider (ISP) on the Alibaba Cloud side.</p>
         * 
         * <strong>example:</strong>
         * <p>China Mobile</p>
         */
        @NameInMap("CloudIsp")
        public String cloudIsp;

        /**
         * <p>The port on the Alibaba Cloud side.</p>
         * 
         * <strong>example:</strong>
         * <p>443</p>
         */
        @NameInMap("CloudPort")
        public String cloudPort;

        /**
         * <p>The product code of the instance associated with the Alibaba Cloud IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>EIP</p>
         */
        @NameInMap("CloudProduct")
        public String cloudProduct;

        /**
         * <p>The province on the Alibaba Cloud side.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhejiang</p>
         */
        @NameInMap("CloudProvince")
        public String cloudProvince;

        /**
         * <p>The traffic direction. Valid values:</p>
         * <ul>
         * <li><strong>in</strong>: Inbound traffic to Alibaba Cloud. </li>
         * <li><strong>out</strong>: Outbound traffic from Alibaba Cloud.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>in</p>
         */
        @NameInMap("Direction")
        public String direction;

        /**
         * <p>The inbound traffic volume to Alibaba Cloud. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>88</p>
         */
        @NameInMap("InByteCount")
        public Double inByteCount;

        /**
         * <p>The number of inbound out-of-order packets to Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("InOutOrderCount")
        public Double inOutOrderCount;

        /**
         * <p>The number of inbound traffic packets to Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>33</p>
         */
        @NameInMap("InPacketCount")
        public Double inPacketCount;

        /**
         * <p>The number of inbound retransmitted packets to Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("InRetranCount")
        public Double inRetranCount;

        /**
         * <p>The instance ID associated with the Alibaba Cloud IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>eip-sample*</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The peer city. This value is mostly empty when <strong>OtherCountry</strong> is outside China.</p>
         * 
         * <strong>example:</strong>
         * <p>Austin</p>
         */
        @NameInMap("OtherCity")
        public String otherCity;

        /**
         * <p>The peer country or region.</p>
         * 
         * <strong>example:</strong>
         * <p>United States</p>
         */
        @NameInMap("OtherCountry")
        public String otherCountry;

        /**
         * <p>The peer IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>122.112.XX.XX</p>
         */
        @NameInMap("OtherIp")
        public String otherIp;

        /**
         * <p>The peer ISP.</p>
         * 
         * <strong>example:</strong>
         * <p>amazon.com</p>
         */
        @NameInMap("OtherIsp")
        public String otherIsp;

        /**
         * <p>The peer port.</p>
         * 
         * <strong>example:</strong>
         * <p>40002</p>
         */
        @NameInMap("OtherPort")
        public String otherPort;

        /**
         * <p>The product associated with the peer IP address. This value is empty if the IP address is not on Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS</p>
         */
        @NameInMap("OtherProduct")
        public String otherProduct;

        /**
         * <p>The peer province. This value is mostly empty when <strong>OtherCountry</strong> is outside China.</p>
         * 
         * <strong>example:</strong>
         * <p>Texas</p>
         */
        @NameInMap("OtherProvince")
        public String otherProvince;

        /**
         * <p>The outbound traffic volume from Alibaba Cloud. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>66</p>
         */
        @NameInMap("OutByteCount")
        public Double outByteCount;

        /**
         * <p>The number of out-of-order packets.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OutOrderCount")
        public Double outOrderCount;

        /**
         * <p>The number of outbound out-of-order packets from Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OutOutOrderCount")
        public Double outOutOrderCount;

        /**
         * <p>The number of outbound traffic packets from Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>22</p>
         */
        @NameInMap("OutPacketCount")
        public Double outPacketCount;

        /**
         * <p>The number of outbound retransmitted packets from Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("OutRetranCount")
        public Double outRetranCount;

        /**
         * <p>The number of traffic packets.</p>
         * 
         * <strong>example:</strong>
         * <p>66</p>
         */
        @NameInMap("PacketCount")
        public Double packetCount;

        /**
         * <p>The protocol number.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        /**
         * <p>The retransmission rate of TCP packets.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1</p>
         */
        @NameInMap("RetransmitRate")
        public Double retransmitRate;

        /**
         * <p>The round-trip time (RTT). Unit: us.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        @NameInMap("Rtt")
        public Double rtt;

        public static GetInternetTupleResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetInternetTupleResponseBodyData self = new GetInternetTupleResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetInternetTupleResponseBodyData setAccessRegion(String accessRegion) {
            this.accessRegion = accessRegion;
            return this;
        }
        public String getAccessRegion() {
            return this.accessRegion;
        }

        public GetInternetTupleResponseBodyData setBeginTime(String beginTime) {
            this.beginTime = beginTime;
            return this;
        }
        public String getBeginTime() {
            return this.beginTime;
        }

        public GetInternetTupleResponseBodyData setByteCount(Double byteCount) {
            this.byteCount = byteCount;
            return this;
        }
        public Double getByteCount() {
            return this.byteCount;
        }

        public GetInternetTupleResponseBodyData setCloudCity(String cloudCity) {
            this.cloudCity = cloudCity;
            return this;
        }
        public String getCloudCity() {
            return this.cloudCity;
        }

        public GetInternetTupleResponseBodyData setCloudCountry(String cloudCountry) {
            this.cloudCountry = cloudCountry;
            return this;
        }
        public String getCloudCountry() {
            return this.cloudCountry;
        }

        public GetInternetTupleResponseBodyData setCloudIp(String cloudIp) {
            this.cloudIp = cloudIp;
            return this;
        }
        public String getCloudIp() {
            return this.cloudIp;
        }

        public GetInternetTupleResponseBodyData setCloudIsp(String cloudIsp) {
            this.cloudIsp = cloudIsp;
            return this;
        }
        public String getCloudIsp() {
            return this.cloudIsp;
        }

        public GetInternetTupleResponseBodyData setCloudPort(String cloudPort) {
            this.cloudPort = cloudPort;
            return this;
        }
        public String getCloudPort() {
            return this.cloudPort;
        }

        public GetInternetTupleResponseBodyData setCloudProduct(String cloudProduct) {
            this.cloudProduct = cloudProduct;
            return this;
        }
        public String getCloudProduct() {
            return this.cloudProduct;
        }

        public GetInternetTupleResponseBodyData setCloudProvince(String cloudProvince) {
            this.cloudProvince = cloudProvince;
            return this;
        }
        public String getCloudProvince() {
            return this.cloudProvince;
        }

        public GetInternetTupleResponseBodyData setDirection(String direction) {
            this.direction = direction;
            return this;
        }
        public String getDirection() {
            return this.direction;
        }

        public GetInternetTupleResponseBodyData setInByteCount(Double inByteCount) {
            this.inByteCount = inByteCount;
            return this;
        }
        public Double getInByteCount() {
            return this.inByteCount;
        }

        public GetInternetTupleResponseBodyData setInOutOrderCount(Double inOutOrderCount) {
            this.inOutOrderCount = inOutOrderCount;
            return this;
        }
        public Double getInOutOrderCount() {
            return this.inOutOrderCount;
        }

        public GetInternetTupleResponseBodyData setInPacketCount(Double inPacketCount) {
            this.inPacketCount = inPacketCount;
            return this;
        }
        public Double getInPacketCount() {
            return this.inPacketCount;
        }

        public GetInternetTupleResponseBodyData setInRetranCount(Double inRetranCount) {
            this.inRetranCount = inRetranCount;
            return this;
        }
        public Double getInRetranCount() {
            return this.inRetranCount;
        }

        public GetInternetTupleResponseBodyData setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetInternetTupleResponseBodyData setOtherCity(String otherCity) {
            this.otherCity = otherCity;
            return this;
        }
        public String getOtherCity() {
            return this.otherCity;
        }

        public GetInternetTupleResponseBodyData setOtherCountry(String otherCountry) {
            this.otherCountry = otherCountry;
            return this;
        }
        public String getOtherCountry() {
            return this.otherCountry;
        }

        public GetInternetTupleResponseBodyData setOtherIp(String otherIp) {
            this.otherIp = otherIp;
            return this;
        }
        public String getOtherIp() {
            return this.otherIp;
        }

        public GetInternetTupleResponseBodyData setOtherIsp(String otherIsp) {
            this.otherIsp = otherIsp;
            return this;
        }
        public String getOtherIsp() {
            return this.otherIsp;
        }

        public GetInternetTupleResponseBodyData setOtherPort(String otherPort) {
            this.otherPort = otherPort;
            return this;
        }
        public String getOtherPort() {
            return this.otherPort;
        }

        public GetInternetTupleResponseBodyData setOtherProduct(String otherProduct) {
            this.otherProduct = otherProduct;
            return this;
        }
        public String getOtherProduct() {
            return this.otherProduct;
        }

        public GetInternetTupleResponseBodyData setOtherProvince(String otherProvince) {
            this.otherProvince = otherProvince;
            return this;
        }
        public String getOtherProvince() {
            return this.otherProvince;
        }

        public GetInternetTupleResponseBodyData setOutByteCount(Double outByteCount) {
            this.outByteCount = outByteCount;
            return this;
        }
        public Double getOutByteCount() {
            return this.outByteCount;
        }

        public GetInternetTupleResponseBodyData setOutOrderCount(Double outOrderCount) {
            this.outOrderCount = outOrderCount;
            return this;
        }
        public Double getOutOrderCount() {
            return this.outOrderCount;
        }

        public GetInternetTupleResponseBodyData setOutOutOrderCount(Double outOutOrderCount) {
            this.outOutOrderCount = outOutOrderCount;
            return this;
        }
        public Double getOutOutOrderCount() {
            return this.outOutOrderCount;
        }

        public GetInternetTupleResponseBodyData setOutPacketCount(Double outPacketCount) {
            this.outPacketCount = outPacketCount;
            return this;
        }
        public Double getOutPacketCount() {
            return this.outPacketCount;
        }

        public GetInternetTupleResponseBodyData setOutRetranCount(Double outRetranCount) {
            this.outRetranCount = outRetranCount;
            return this;
        }
        public Double getOutRetranCount() {
            return this.outRetranCount;
        }

        public GetInternetTupleResponseBodyData setPacketCount(Double packetCount) {
            this.packetCount = packetCount;
            return this;
        }
        public Double getPacketCount() {
            return this.packetCount;
        }

        public GetInternetTupleResponseBodyData setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public GetInternetTupleResponseBodyData setRetransmitRate(Double retransmitRate) {
            this.retransmitRate = retransmitRate;
            return this;
        }
        public Double getRetransmitRate() {
            return this.retransmitRate;
        }

        public GetInternetTupleResponseBodyData setRtt(Double rtt) {
            this.rtt = rtt;
            return this;
        }
        public Double getRtt() {
            return this.rtt;
        }

    }

}
