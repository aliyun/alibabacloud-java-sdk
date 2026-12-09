// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeNetworkMappingsRequest extends TeaModel {
    /**
     * <p>The vSwitch mapping ID.</p>
     * 
     * <strong>example:</strong>
     * <p>nm-000000000001</p>
     */
    @NameInMap("NetworkMappingId")
    public String networkMappingId;

    /**
     * <p>The site pair ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    /**
     * <p>The resource mapping type. Valid values:</p>
     * <ul>
     * <li>DR: Production to disaster recovery.</li>
     * <li>DRILL: Production to drill.</li>
     * <li>PRODUCT: Non-cloud to Alibaba Cloud.
     * Default value: DR.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DR</p>
     */
    @NameInMap("SiteScopeType")
    public String siteScopeType;

    /**
     * <p>The zone mapping ID.</p>
     * 
     * <strong>example:</strong>
     * <p>zm-000zdtbvh5vnhdbbdhnv</p>
     */
    @NameInMap("ZoneMappingId")
    public String zoneMappingId;

    public static DescribeNetworkMappingsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeNetworkMappingsRequest self = new DescribeNetworkMappingsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeNetworkMappingsRequest setNetworkMappingId(String networkMappingId) {
        this.networkMappingId = networkMappingId;
        return this;
    }
    public String getNetworkMappingId() {
        return this.networkMappingId;
    }

    public DescribeNetworkMappingsRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public DescribeNetworkMappingsRequest setSiteScopeType(String siteScopeType) {
        this.siteScopeType = siteScopeType;
        return this;
    }
    public String getSiteScopeType() {
        return this.siteScopeType;
    }

    public DescribeNetworkMappingsRequest setZoneMappingId(String zoneMappingId) {
        this.zoneMappingId = zoneMappingId;
        return this;
    }
    public String getZoneMappingId() {
        return this.zoneMappingId;
    }

}
