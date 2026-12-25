// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayDNSResponseBody extends TeaModel {
    /**
     * <p>The status code. A status code of 200 indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The list of the IP addresses of the DNS servers. The IP addresses are separated by commas.</p>
     * 
     * <strong>example:</strong>
     * <p>100.100.2.136,100.100.2.188</p>
     */
    @NameInMap("DnsServer")
    public String dnsServer;

    /**
     * <p>The description of the request result.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>89398CFB-4EB6-4C7E-BB3C-EF213AC8FA50</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeGatewayDNSResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayDNSResponseBody self = new DescribeGatewayDNSResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayDNSResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewayDNSResponseBody setDnsServer(String dnsServer) {
        this.dnsServer = dnsServer;
        return this;
    }
    public String getDnsServer() {
        return this.dnsServer;
    }

    public DescribeGatewayDNSResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewayDNSResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewayDNSResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
