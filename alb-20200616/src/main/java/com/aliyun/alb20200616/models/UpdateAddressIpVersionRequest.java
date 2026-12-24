// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alb20200616.models;

import com.aliyun.tea.*;

public class UpdateAddressIpVersionRequest extends TeaModel {
    /**
     * <p>The target IP address version. A value of <code>Ipv4</code> indicates IPv4 single-stack. A value of <code>DualStack</code> indicates IPv4 and IPv6 dual-stack.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>DualStack</p>
     */
    @NameInMap("AddressIpVersion")
    public String addressIpVersion;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the same value when you retry the same request. The token must be 1 to 64 characters in length and can contain only letters, digits, and hyphens (<code>-</code>).</p>
     * 
     * <strong>example:</strong>
     * <p>ettsdgfsdgdfg</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to perform a dry run. A value of <code>true</code> indicates that only the request parameters and business conditions are verified. If the verification passes, <code>DryRunOperation</code> is returned. If the verification fails, a corresponding error is returned. In both cases, the instance is not changed. A value of <code>false</code> is the default value, which indicates that the change is submitted after the verification passes.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DryRun")
    public String dryRun;

    /**
     * <p>The ID of the ALB instance to be changed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alb-bp1b6c6b******</p>
     */
    @NameInMap("LoadBalancerId")
    public String loadBalancerId;

    public static UpdateAddressIpVersionRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAddressIpVersionRequest self = new UpdateAddressIpVersionRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAddressIpVersionRequest setAddressIpVersion(String addressIpVersion) {
        this.addressIpVersion = addressIpVersion;
        return this;
    }
    public String getAddressIpVersion() {
        return this.addressIpVersion;
    }

    public UpdateAddressIpVersionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateAddressIpVersionRequest setDryRun(String dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public String getDryRun() {
        return this.dryRun;
    }

    public UpdateAddressIpVersionRequest setLoadBalancerId(String loadBalancerId) {
        this.loadBalancerId = loadBalancerId;
        return this;
    }
    public String getLoadBalancerId() {
        return this.loadBalancerId;
    }

}
