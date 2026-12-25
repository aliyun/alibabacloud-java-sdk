// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayADInfoResponseBody extends TeaModel {
    /**
     * <p>The status code. A status code of 200 indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The domain name used to connect to the AD server.</p>
     * 
     * <strong>example:</strong>
     * <p>ad.aliyundoc.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>Indicates whether the AD server is enabled. Valid values:</p>
     * <ul>
     * <li><p>true: The AD server is enabled.</p>
     * </li>
     * <li><p>false: The AD server is disabled.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsEnabled")
    public Boolean isEnabled;

    /**
     * <p>The description of the request result.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>BB2D3121-8271-5DD7-9957-D52433FF****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The IP address of the AD server.</p>
     * 
     * <strong>example:</strong>
     * <p><code>47.101.**.**</code>*</p>
     */
    @NameInMap("ServerIp")
    public String serverIp;

    /**
     * <p>The call result. Valid values:</p>
     * <ul>
     * <li>true: The request is successful.                                </li>
     * <li>false: The request failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The domain administrator username.</p>
     * 
     * <strong>example:</strong>
     * <p>administrator</p>
     */
    @NameInMap("Username")
    public String username;

    public static DescribeGatewayADInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayADInfoResponseBody self = new DescribeGatewayADInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayADInfoResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewayADInfoResponseBody setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public DescribeGatewayADInfoResponseBody setIsEnabled(Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }
    public Boolean getIsEnabled() {
        return this.isEnabled;
    }

    public DescribeGatewayADInfoResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewayADInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewayADInfoResponseBody setServerIp(String serverIp) {
        this.serverIp = serverIp;
        return this;
    }
    public String getServerIp() {
        return this.serverIp;
    }

    public DescribeGatewayADInfoResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeGatewayADInfoResponseBody setUsername(String username) {
        this.username = username;
        return this;
    }
    public String getUsername() {
        return this.username;
    }

}
