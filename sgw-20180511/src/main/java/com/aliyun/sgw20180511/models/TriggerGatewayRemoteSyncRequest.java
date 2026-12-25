// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class TriggerGatewayRemoteSyncRequest extends TeaModel {
    /**
     * <p>The gateway ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-0004wacp5e4ll1542****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The ID of the share.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>NFSshare_12012112****</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    /**
     * <p>The path on which you want to trigger reverse synchronization.</p>
     * 
     * <strong>example:</strong>
     * <p>/dirchild24120121****</p>
     */
    @NameInMap("Path")
    public String path;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static TriggerGatewayRemoteSyncRequest build(java.util.Map<String, ?> map) throws Exception {
        TriggerGatewayRemoteSyncRequest self = new TriggerGatewayRemoteSyncRequest();
        return TeaModel.build(map, self);
    }

    public TriggerGatewayRemoteSyncRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public TriggerGatewayRemoteSyncRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public TriggerGatewayRemoteSyncRequest setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

    public TriggerGatewayRemoteSyncRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
