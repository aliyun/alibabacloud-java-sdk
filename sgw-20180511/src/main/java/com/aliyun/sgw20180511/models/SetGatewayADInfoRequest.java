// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class SetGatewayADInfoRequest extends TeaModel {
    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000eg44nmxbsfwbv****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>Specifies whether to enable the AD server. Valid values:</p>
     * <ul>
     * <li>true: enables the AD server.</li>
     * <li>false (default): purges the AD server information.</li>
     * </ul>
     * <blockquote>
     * <p>Notice: </p>
     * </blockquote>
     * <ul>
     * <li>If you want to enable the AD server, all parameters are required.</li>
     * <li>If you want to disable the AD server, you only need to set IsEnabled to false.</li>
     * </ul>
     * </notice>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsEnabled")
    public Boolean isEnabled;

    /**
     * <p>The password that is used to connect to the AD server. Valid values:</p>
     * <ul>
     * <li>If IsEnabled is set to false, you can leave this parameter empty.</li>
     * <li>If IsEnabled is set to true, this parameter is required.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>12****</p>
     */
    @NameInMap("Password")
    public String password;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The IP address of the AD server. Valid values:</p>
     * <ul>
     * <li>If IsEnabled is set to false, you can leave this parameter empty.</li>
     * <li>If IsEnabled is set to true, this parameter is required. You must enter a valid IP address that consists of digits and periods (.).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>12.12.x.x</p>
     */
    @NameInMap("ServerIp")
    public String serverIp;

    /**
     * <p>The username that is used to connect to the AD server. Valid values:</p>
     * <ul>
     * <li>If IsEnabled is set to false, you can leave this parameter empty.</li>
     * <li>If IsEnabled is set to true, this parameter is required.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ale****</p>
     */
    @NameInMap("Username")
    public String username;

    public static SetGatewayADInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        SetGatewayADInfoRequest self = new SetGatewayADInfoRequest();
        return TeaModel.build(map, self);
    }

    public SetGatewayADInfoRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public SetGatewayADInfoRequest setIsEnabled(Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }
    public Boolean getIsEnabled() {
        return this.isEnabled;
    }

    public SetGatewayADInfoRequest setPassword(String password) {
        this.password = password;
        return this;
    }
    public String getPassword() {
        return this.password;
    }

    public SetGatewayADInfoRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public SetGatewayADInfoRequest setServerIp(String serverIp) {
        this.serverIp = serverIp;
        return this;
    }
    public String getServerIp() {
        return this.serverIp;
    }

    public SetGatewayADInfoRequest setUsername(String username) {
        this.username = username;
        return this;
    }
    public String getUsername() {
        return this.username;
    }

}
