// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateNetworkMappingRequest extends TeaModel {
    /**
     * <p>The ID of the production site infrastructure. Used for non-cloud disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>is-000ycsaug4umgcaacgmu</p>
     */
    @NameInMap("PrimaryInfrastructureId")
    public String primaryInfrastructureId;

    /**
     * <p>The ID of the production site vSwitch.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1fzplnv9tjfhp3nd9</p>
     */
    @NameInMap("PrimaryNetworkId")
    public String primaryNetworkId;

    /**
     * <p>The ID of the disaster recovery site infrastructure. Used for non-cloud disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>is-0005jzh1nb1tnjhhjnt1</p>
     */
    @NameInMap("SecondaryInfrastructureId")
    public String secondaryInfrastructureId;

    /**
     * <p>The ID of the disaster recovery site vSwitch.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-j6cqa0wy6k4uqs0eyok</p>
     */
    @NameInMap("SecondaryNetworkId")
    public String secondaryNetworkId;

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
     * <p>The resource mapping type. Valid values: DR: from production to disaster recovery; DRILL: from production to drill; PRODUCT: from non-cloud to Alibaba Cloud. Default value: DR.</p>
     * 
     * <strong>example:</strong>
     * <p>DR</p>
     */
    @NameInMap("SiteScopeType")
    public String siteScopeType;

    /**
     * <p>The ID of the zone mapping to which the network mapping belongs. A vSwitch mapping must belong to an existing zone mapping.</p>
     * 
     * <strong>example:</strong>
     * <p>zm-000zdtbvh5vnhdbbdhnv</p>
     */
    @NameInMap("ZoneMappingId")
    public String zoneMappingId;

    public static CreateNetworkMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateNetworkMappingRequest self = new CreateNetworkMappingRequest();
        return TeaModel.build(map, self);
    }

    public CreateNetworkMappingRequest setPrimaryInfrastructureId(String primaryInfrastructureId) {
        this.primaryInfrastructureId = primaryInfrastructureId;
        return this;
    }
    public String getPrimaryInfrastructureId() {
        return this.primaryInfrastructureId;
    }

    public CreateNetworkMappingRequest setPrimaryNetworkId(String primaryNetworkId) {
        this.primaryNetworkId = primaryNetworkId;
        return this;
    }
    public String getPrimaryNetworkId() {
        return this.primaryNetworkId;
    }

    public CreateNetworkMappingRequest setSecondaryInfrastructureId(String secondaryInfrastructureId) {
        this.secondaryInfrastructureId = secondaryInfrastructureId;
        return this;
    }
    public String getSecondaryInfrastructureId() {
        return this.secondaryInfrastructureId;
    }

    public CreateNetworkMappingRequest setSecondaryNetworkId(String secondaryNetworkId) {
        this.secondaryNetworkId = secondaryNetworkId;
        return this;
    }
    public String getSecondaryNetworkId() {
        return this.secondaryNetworkId;
    }

    public CreateNetworkMappingRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public CreateNetworkMappingRequest setSiteScopeType(String siteScopeType) {
        this.siteScopeType = siteScopeType;
        return this;
    }
    public String getSiteScopeType() {
        return this.siteScopeType;
    }

    public CreateNetworkMappingRequest setZoneMappingId(String zoneMappingId) {
        this.zoneMappingId = zoneMappingId;
        return this;
    }
    public String getZoneMappingId() {
        return this.zoneMappingId;
    }

}
