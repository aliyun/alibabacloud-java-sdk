// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewaySMBSecurityStrategyResponseBody extends TeaModel {
    /**
     * <p>The status code. A status code of 200 indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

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
     * <p>395B1136-982E-4F95-BDCE-7323FFEF499E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The security level. Valid values:</p>
     * <ul>
     * <li>ClientNegotiated: Client negotiation.</li>
     * <li>EnforceSigning: Enforced signing.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ClientNegotiated</p>
     */
    @NameInMap("SecurityStrategy")
    public String securityStrategy;

    /**
     * <p>The SMB encryption level. Valid values:</p>
     * <ul>
     * <li>ClientNegotiated: Client negotiation.</li>
     * <li>EnforceEncryption: Enforced encryption (AES-128-CCM).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ClientNegotiated</p>
     */
    @NameInMap("SmbEncryptStrategy")
    public String smbEncryptStrategy;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><p>true: Successful.</p>
     * </li>
     * <li><p>false: Failed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeGatewaySMBSecurityStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewaySMBSecurityStrategyResponseBody self = new DescribeGatewaySMBSecurityStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewaySMBSecurityStrategyResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewaySMBSecurityStrategyResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewaySMBSecurityStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewaySMBSecurityStrategyResponseBody setSecurityStrategy(String securityStrategy) {
        this.securityStrategy = securityStrategy;
        return this;
    }
    public String getSecurityStrategy() {
        return this.securityStrategy;
    }

    public DescribeGatewaySMBSecurityStrategyResponseBody setSmbEncryptStrategy(String smbEncryptStrategy) {
        this.smbEncryptStrategy = smbEncryptStrategy;
        return this;
    }
    public String getSmbEncryptStrategy() {
        return this.smbEncryptStrategy;
    }

    public DescribeGatewaySMBSecurityStrategyResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
