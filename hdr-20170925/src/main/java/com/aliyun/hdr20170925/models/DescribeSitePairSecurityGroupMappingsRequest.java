// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeSitePairSecurityGroupMappingsRequest extends TeaModel {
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

    public static DescribeSitePairSecurityGroupMappingsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSitePairSecurityGroupMappingsRequest self = new DescribeSitePairSecurityGroupMappingsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSitePairSecurityGroupMappingsRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public DescribeSitePairSecurityGroupMappingsRequest setSiteScopeType(String siteScopeType) {
        this.siteScopeType = siteScopeType;
        return this;
    }
    public String getSiteScopeType() {
        return this.siteScopeType;
    }

}
