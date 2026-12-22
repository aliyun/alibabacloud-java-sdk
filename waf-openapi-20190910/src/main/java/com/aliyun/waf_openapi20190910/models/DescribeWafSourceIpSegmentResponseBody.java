// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeWafSourceIpSegmentResponseBody extends TeaModel {
    /**
     * <p>The list of CIDR blocks of back-to-origin IP addresses used by IPv6 protection clusters.</p>
     * 
     * <strong>example:</strong>
     * <p>39.XXX.XXX.0/24,……,2408:400a:XXXX:XXXX::/56</p>
     */
    @NameInMap("IpV6s")
    public String ipV6s;

    /**
     * <p>The list of CIDR blocks of back-to-origin IP addresses used by IPv4 protection clusters.</p>
     * 
     * <strong>example:</strong>
     * <p>47.XXX.XXX.192/26,……,47.XXX.XXX.0/24</p>
     */
    @NameInMap("Ips")
    public String ips;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>AB2F5E31-EE96-4FD7-9560-45FF****77FF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeWafSourceIpSegmentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeWafSourceIpSegmentResponseBody self = new DescribeWafSourceIpSegmentResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeWafSourceIpSegmentResponseBody setIpV6s(String ipV6s) {
        this.ipV6s = ipV6s;
        return this;
    }
    public String getIpV6s() {
        return this.ipV6s;
    }

    public DescribeWafSourceIpSegmentResponseBody setIps(String ips) {
        this.ips = ips;
        return this;
    }
    public String getIps() {
        return this.ips;
    }

    public DescribeWafSourceIpSegmentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
