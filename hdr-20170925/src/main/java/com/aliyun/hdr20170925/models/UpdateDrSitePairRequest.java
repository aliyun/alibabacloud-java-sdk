// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class UpdateDrSitePairRequest extends TeaModel {
    /**
     * <p>The name of the primary site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Product</p>
     */
    @NameInMap("PrimarySiteName")
    public String primarySiteName;

    /**
     * <p>The name of the secondary site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>DR</p>
     */
    @NameInMap("SecondarySiteName")
    public String secondarySiteName;

    /**
     * <p>The site pair ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static UpdateDrSitePairRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDrSitePairRequest self = new UpdateDrSitePairRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDrSitePairRequest setPrimarySiteName(String primarySiteName) {
        this.primarySiteName = primarySiteName;
        return this;
    }
    public String getPrimarySiteName() {
        return this.primarySiteName;
    }

    public UpdateDrSitePairRequest setSecondarySiteName(String secondarySiteName) {
        this.secondarySiteName = secondarySiteName;
        return this;
    }
    public String getSecondarySiteName() {
        return this.secondarySiteName;
    }

    public UpdateDrSitePairRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
