// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateZoneMappingRequest extends TeaModel {
    /**
     * <p>The zone ID of the production site. In non-cloud-to-Alibaba Cloud (onpremise2cloud) scenarios, the production site may not have a zone ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hongkong-d</p>
     */
    @NameInMap("PrimaryZoneId")
    public String primaryZoneId;

    /**
     * <p>The zone ID of the disaster recovery site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hongkong-c</p>
     */
    @NameInMap("SecondaryZoneId")
    public String secondaryZoneId;

    /**
     * <p>The ID of the site pair.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s-0007l1j3pd3vpljjlpv3</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    public static CreateZoneMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateZoneMappingRequest self = new CreateZoneMappingRequest();
        return TeaModel.build(map, self);
    }

    public CreateZoneMappingRequest setPrimaryZoneId(String primaryZoneId) {
        this.primaryZoneId = primaryZoneId;
        return this;
    }
    public String getPrimaryZoneId() {
        return this.primaryZoneId;
    }

    public CreateZoneMappingRequest setSecondaryZoneId(String secondaryZoneId) {
        this.secondaryZoneId = secondaryZoneId;
        return this;
    }
    public String getSecondaryZoneId() {
        return this.secondaryZoneId;
    }

    public CreateZoneMappingRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

}
