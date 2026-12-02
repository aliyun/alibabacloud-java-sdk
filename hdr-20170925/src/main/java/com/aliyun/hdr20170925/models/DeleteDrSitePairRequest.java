// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteDrSitePairRequest extends TeaModel {
    /**
     * <p>The ID of the site pair.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static DeleteDrSitePairRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteDrSitePairRequest self = new DeleteDrSitePairRequest();
        return TeaModel.build(map, self);
    }

    public DeleteDrSitePairRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
