// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayBlockVolumesRequest extends TeaModel {
    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000dt67z4ijngqvh***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The index ID. If this parameter is left empty, the configurations of all iSCSI gateway volumes on the gateway are enumerated.</p>
     * 
     * <strong>example:</strong>
     * <p>alex-or2020010816***</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    /**
     * <p>Specifies whether to forcibly refresh the cache. Valid values:</p>
     * <ul>
     * <li>true (default): yes.</li>
     * <li>false: no.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Refresh")
    public Boolean refresh;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DescribeGatewayBlockVolumesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayBlockVolumesRequest self = new DescribeGatewayBlockVolumesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayBlockVolumesRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public DescribeGatewayBlockVolumesRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public DescribeGatewayBlockVolumesRequest setRefresh(Boolean refresh) {
        this.refresh = refresh;
        return this;
    }
    public Boolean getRefresh() {
        return this.refresh;
    }

    public DescribeGatewayBlockVolumesRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
