// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteNetworkMappingRequest extends TeaModel {
    /**
     * <p>The ID of the network mapping.</p>
     * 
     * <strong>example:</strong>
     * <p>nm-000lzfxh3rh93zxxz39h</p>
     */
    @NameInMap("NetworkMappingId")
    public String networkMappingId;

    /**
     * <p>The ID of the site pair.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    /**
     * <p>PRODUCT: non-cloud to aliyun, DR: product site on aliyun, also disaster site, DRILL</p>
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
