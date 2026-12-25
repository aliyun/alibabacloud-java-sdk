// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class ExpandCacheDiskRequest extends TeaModel {
    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000eg44nmxbsfwbvq***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The internal device name of the cache disk. You can call the DescribeGatewayCaches operation to query the internal device name of the cache disk.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>/dev/vdb</p>
     */
    @NameInMap("LocalFilePath")
    public String localFilePath;

    /**
     * <p>The capacity of the cache disk after it is scaled out. Unit: GB. The following requirements must be met:</p>
     * <ul>
     * <li>The capacity of the cache disk after it is scaled out cannot be smaller than the original capacity. You cannot scale in a cache disk.</li>
     * <li>The maximum capacity of a cache disk for a Basic gateway is 4 TB. The maximum capacity of a cache disk for a Medium gateway is 8 TB. The maximum capacity of a cache disk for an Enhanced or Performance gateway is 32 TB.</li>
     * <li>The minimum capacity of a cache disk for a file gateway is 40 GB. The minimum capacity of a cache disk for an iSCSI gateway is 20 GB.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>101</p>
     */
    @NameInMap("NewSizeInGB")
    public Integer newSizeInGB;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static ExpandCacheDiskRequest build(java.util.Map<String, ?> map) throws Exception {
        ExpandCacheDiskRequest self = new ExpandCacheDiskRequest();
        return TeaModel.build(map, self);
    }

    public ExpandCacheDiskRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public ExpandCacheDiskRequest setLocalFilePath(String localFilePath) {
        this.localFilePath = localFilePath;
        return this;
    }
    public String getLocalFilePath() {
        return this.localFilePath;
    }

    public ExpandCacheDiskRequest setNewSizeInGB(Integer newSizeInGB) {
        this.newSizeInGB = newSizeInGB;
        return this;
    }
    public Integer getNewSizeInGB() {
        return this.newSizeInGB;
    }

    public ExpandCacheDiskRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
