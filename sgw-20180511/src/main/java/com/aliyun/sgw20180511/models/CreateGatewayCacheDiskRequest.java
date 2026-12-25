// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class CreateGatewayCacheDiskRequest extends TeaModel {
    /**
     * <p>The type of the cache disk. Only ESSDs are supported. Set the value to cloud_essd.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud_essd</p>
     */
    @NameInMap("CacheDiskCategory")
    public String cacheDiskCategory;

    /**
     * <p>The capacity of the cache disk. Unit: GB. The capacity requirements for the cache disk are as follows:</p>
     * <ul>
     * <li>For a Basic Edition gateway, the cache disk capacity ranges from 40 GB to 4,096 GB.</li>
     * <li>For a Standard Edition gateway, the cache disk capacity ranges from 40 GB to 8,192 GB.</li>
     * <li>For an Enhanced Edition or Performance Edition gateway, the cache disk capacity ranges from 40 GB to 32,768 GB.</li>
     * <li>If CacheDiskCategory is set to cloud_essd and PerformanceLevel is set to PL2, the minimum cache disk capacity is 461 GB.</li>
     * <li>If CacheDiskCategory is set to cloud_essd and PerformanceLevel is set to PL3, the minimum cache disk capacity is 1,261 GB.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("CacheDiskSizeInGB")
    public Long cacheDiskSizeInGB;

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
     * <p>The performance level of the ESSD. This parameter is required when CacheDiskCategory is set to cloud_essd. Valid values:</p>
     * <ul>
     * <li>PL1</li>
     * <li>PL2</li>
     * <li>PL3</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PL1</p>
     */
    @NameInMap("PerformanceLevel")
    public String performanceLevel;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static CreateGatewayCacheDiskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateGatewayCacheDiskRequest self = new CreateGatewayCacheDiskRequest();
        return TeaModel.build(map, self);
    }

    public CreateGatewayCacheDiskRequest setCacheDiskCategory(String cacheDiskCategory) {
        this.cacheDiskCategory = cacheDiskCategory;
        return this;
    }
    public String getCacheDiskCategory() {
        return this.cacheDiskCategory;
    }

    public CreateGatewayCacheDiskRequest setCacheDiskSizeInGB(Long cacheDiskSizeInGB) {
        this.cacheDiskSizeInGB = cacheDiskSizeInGB;
        return this;
    }
    public Long getCacheDiskSizeInGB() {
        return this.cacheDiskSizeInGB;
    }

    public CreateGatewayCacheDiskRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public CreateGatewayCacheDiskRequest setPerformanceLevel(String performanceLevel) {
        this.performanceLevel = performanceLevel;
        return this;
    }
    public String getPerformanceLevel() {
        return this.performanceLevel;
    }

    public CreateGatewayCacheDiskRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}
