// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class SetGatewaySMBSecurityStrategyRequest extends TeaModel {
    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-0001xv7je3580031***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The security level. Valid values:</p>
     * <ul>
     * <li>ClientNegotiated: client negotiation</li>
     * <li>EnforceSigning: enforced signing</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>EnforceSigning</p>
     */
    @NameInMap("SecurityStrategy")
    public String securityStrategy;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The SMB encryption level. Valid values:</p>
     * <ul>
     * <li>ClientNegotiated: client negotiation</li>
     * <li>EnforceEncryption: enforced encryption (AES-128-CCM)</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>EnforceEncryption</p>
     */
    @NameInMap("SmbEncryptStrategy")
    public String smbEncryptStrategy;

    public static SetGatewaySMBSecurityStrategyRequest build(java.util.Map<String, ?> map) throws Exception {
        SetGatewaySMBSecurityStrategyRequest self = new SetGatewaySMBSecurityStrategyRequest();
        return TeaModel.build(map, self);
    }

    public SetGatewaySMBSecurityStrategyRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public SetGatewaySMBSecurityStrategyRequest setSecurityStrategy(String securityStrategy) {
        this.securityStrategy = securityStrategy;
        return this;
    }
    public String getSecurityStrategy() {
        return this.securityStrategy;
    }

    public SetGatewaySMBSecurityStrategyRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public SetGatewaySMBSecurityStrategyRequest setSmbEncryptStrategy(String smbEncryptStrategy) {
        this.smbEncryptStrategy = smbEncryptStrategy;
        return this;
    }
    public String getSmbEncryptStrategy() {
        return this.smbEncryptStrategy;
    }

}
