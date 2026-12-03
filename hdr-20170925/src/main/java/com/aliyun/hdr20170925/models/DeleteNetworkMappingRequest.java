// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteNetworkMappingRequest extends TeaModel {
    /**
     * <p>The network mapping ID.</p>
     * 
     * <strong>example:</strong>
     * <p>nm-000lzfxh3rh93zxxz39h</p>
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

    public static DeleteNetworkMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteNetworkMappingRequest self = new DeleteNetworkMappingRequest();
        return TeaModel.build(map, self);
    }

    public DeleteNetworkMappingRequest setNetworkMappingId(String networkMappingId) {
        this.networkMappingId = networkMappingId;
        return this;
    }
    public String getNetworkMappingId() {
        return this.networkMappingId;
    }

    public DeleteNetworkMappingRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public DeleteNetworkMappingRequest setSiteScopeType(String siteScopeType) {
        this.siteScopeType = siteScopeType;
        return this;
    }
    public String getSiteScopeType() {
        return this.siteScopeType;
    }

}
