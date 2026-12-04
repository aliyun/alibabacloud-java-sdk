// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeOfficeSiteIpv6InfoResponseBody extends TeaModel {
    /**
     * <p>The IPv6 gateway and Internet bandwidth configurations of the office network.</p>
     */
    @NameInMap("Ipv6Info")
    public DescribeOfficeSiteIpv6InfoResponseBodyIpv6Info ipv6Info;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeOfficeSiteIpv6InfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeOfficeSiteIpv6InfoResponseBody self = new DescribeOfficeSiteIpv6InfoResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeOfficeSiteIpv6InfoResponseBody setIpv6Info(DescribeOfficeSiteIpv6InfoResponseBodyIpv6Info ipv6Info) {
        this.ipv6Info = ipv6Info;
        return this;
    }
    public DescribeOfficeSiteIpv6InfoResponseBodyIpv6Info getIpv6Info() {
        return this.ipv6Info;
    }

    public DescribeOfficeSiteIpv6InfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeOfficeSiteIpv6InfoResponseBodyIpv6Info extends TeaModel {
        /**
         * <p>The IPv6 Internet bandwidth configured for the office network.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Bandwidth")
        public Integer bandwidth;

        /**
         * <p>The billing method for the IPv6 Internet bandwidth.</p>
         * 
         * <strong>example:</strong>
         * <p>PayByBandwidth</p>
         */
        @NameInMap("InternetChargeType")
        public String internetChargeType;

        /**
         * <p>The ID of the IPv6 gateway associated with the office network.</p>
         * 
         * <strong>example:</strong>
         * <p>ipv6gw-hp3rwmtmfhgis****</p>
         */
        @NameInMap("Ipv6GatewayId")
        public String ipv6GatewayId;

        public static DescribeOfficeSiteIpv6InfoResponseBodyIpv6Info build(java.util.Map<String, ?> map) throws Exception {
            DescribeOfficeSiteIpv6InfoResponseBodyIpv6Info self = new DescribeOfficeSiteIpv6InfoResponseBodyIpv6Info();
            return TeaModel.build(map, self);
        }

        public DescribeOfficeSiteIpv6InfoResponseBodyIpv6Info setBandwidth(Integer bandwidth) {
            this.bandwidth = bandwidth;
            return this;
        }
        public Integer getBandwidth() {
            return this.bandwidth;
        }

        public DescribeOfficeSiteIpv6InfoResponseBodyIpv6Info setInternetChargeType(String internetChargeType) {
            this.internetChargeType = internetChargeType;
            return this;
        }
        public String getInternetChargeType() {
            return this.internetChargeType;
        }

        public DescribeOfficeSiteIpv6InfoResponseBodyIpv6Info setIpv6GatewayId(String ipv6GatewayId) {
            this.ipv6GatewayId = ipv6GatewayId;
            return this;
        }
        public String getIpv6GatewayId() {
            return this.ipv6GatewayId;
        }

    }

}
