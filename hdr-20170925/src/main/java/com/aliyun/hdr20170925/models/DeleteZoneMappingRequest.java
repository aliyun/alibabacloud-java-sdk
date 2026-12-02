// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteZoneMappingRequest extends TeaModel {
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
     * <p>The zone mapping ID.</p>
     * 
     * <strong>example:</strong>
     * <p>zm-000zdtbvh5vnhdbbdhnv</p>
     */
    @NameInMap("ZoneMappingId")
    public String zoneMappingId;

    public static DeleteZoneMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteZoneMappingRequest self = new DeleteZoneMappingRequest();
        return TeaModel.build(map, self);
    }

    public DeleteZoneMappingRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public DeleteZoneMappingRequest setZoneMappingId(String zoneMappingId) {
        this.zoneMappingId = zoneMappingId;
        return this;
    }
    public String getZoneMappingId() {
        return this.zoneMappingId;
    }

}
