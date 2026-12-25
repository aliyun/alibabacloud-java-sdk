// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DeleteGatewayBlockVolumesRequest extends TeaModel {
    /**
     * <p>The gateway ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000eg44nmxbsfwb***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The index ID. You can call the DescribeGatewayBlockVolumes operation to obtain the index ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>NFSalex-gx***</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    /**
     * <p>Specifies whether to delete the source data. Valid values:</p>
     * <ul>
     * <li><p>true: Deletes the data in the OSS bucket on Alibaba Cloud when the block gateway volume is deleted. Proceed with caution.</p>
     * </li>
     * <li><p>false: Does not delete the data in the OSS bucket on Alibaba Cloud when the block gateway volume is deleted.
     * Default value: false.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IsSourceDeletion")
    public Boolean isSourceDeletion;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DeleteGatewayBlockVolumesRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteGatewayBlockVolumesRequest self = new DeleteGatewayBlockVolumesRequest();
        return TeaModel.build(map, self);
    }

    public DeleteGatewayBlockVolumesRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public DeleteGatewayBlockVolumesRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public DeleteGatewayBlockVolumesRequest setIsSourceDeletion(Boolean isSourceDeletion) {
        this.isSourceDeletion = isSourceDeletion;
        return this;
    }
    public Boolean getIsSourceDeletion() {
        return this.isSourceDeletion;
    }

    public DeleteGatewayBlockVolumesRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
