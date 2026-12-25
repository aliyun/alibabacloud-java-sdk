// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DeleteGatewayFileSharesRequest extends TeaModel {
    /**
     * <p>Specifies whether to force delete the file share. Valid values:</p>
     * <ul>
     * <li><p>true: Force deletes the file share even if data synchronization is incomplete. Use this option with caution.</p>
     * </li>
     * <li><p>false (default): Does not delete the file share if data synchronization is incomplete.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Force")
    public Boolean force;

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
     * <p>The ID of the file share. You can call the DescribeGatewayFileShares operation to query the IDs of file shares.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>NFSalex***</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DeleteGatewayFileSharesRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteGatewayFileSharesRequest self = new DeleteGatewayFileSharesRequest();
        return TeaModel.build(map, self);
    }

    public DeleteGatewayFileSharesRequest setForce(Boolean force) {
        this.force = force;
        return this;
    }
    public Boolean getForce() {
        return this.force;
    }

    public DeleteGatewayFileSharesRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public DeleteGatewayFileSharesRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public DeleteGatewayFileSharesRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
