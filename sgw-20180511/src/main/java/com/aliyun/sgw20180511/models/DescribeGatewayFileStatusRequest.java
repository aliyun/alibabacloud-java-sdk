// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayFileStatusRequest extends TeaModel {
    /**
     * <p>The path of the file.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sub/cptestfile****</p>
     */
    @NameInMap("FilePath")
    public String filePath;

    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-0004wacp5e4ll1542****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The ID of the file share. You can call the DescribeGatewayFileShares operation to obtain the ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>NFSalex-gx-nfs-1201****</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DescribeGatewayFileStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayFileStatusRequest self = new DescribeGatewayFileStatusRequest();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayFileStatusRequest setFilePath(String filePath) {
        this.filePath = filePath;
        return this;
    }
    public String getFilePath() {
        return this.filePath;
    }

    public DescribeGatewayFileStatusRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public DescribeGatewayFileStatusRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public DescribeGatewayFileStatusRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
