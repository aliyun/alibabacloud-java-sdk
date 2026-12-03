// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class UpdateNetworkMappingRequest extends TeaModel {
    /**
     * <p>The ID of the disaster recovery site infrastructure. Used for non-cloud disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>is-0005jzh1nb1tnjhhjnt1</p>
     */
    @NameInMap("DrInfrastructureId")
    public String drInfrastructureId;

    /**
     * <p>The network mapping ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>nm-000lzfxh3rh93zxxz39h</p>
     */
    @NameInMap("NetworkMappingId")
    public String networkMappingId;

    /**
     * <p>The vSwitch ID of the production site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1fzplnv9tjfhp3nd9</p>
     */
    @NameInMap("PrimaryNetworkId")
    public String primaryNetworkId;

    /**
     * <p>The ID of the production site infrastructure. Used for non-cloud disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>is-000ycsaug4umgcaacgmu</p>
     */
    @NameInMap("ProductInfrastructureId")
    public String productInfrastructureId;

    /**
     * <p>The vSwitch ID of the disaster recovery site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vsw-j6cqa0wy6k4uqs0eyok</p>
     */
    @NameInMap("SecondaryNetworkId")
    public String secondaryNetworkId;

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
     * <li>DR: production to disaster recovery</li>
     * <li>DRILL: production to drill</li>
     * <li>PRODUCT: non-cloud to Alibaba Cloud
     * Default value: DR.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DR</p>
     */
    @NameInMap("SiteScopeType")
    public String siteScopeType;

    public static UpdateNetworkMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateNetworkMappingRequest self = new UpdateNetworkMappingRequest();
        return TeaModel.build(map, self);
    }

    public UpdateNetworkMappingRequest setDrInfrastructureId(String drInfrastructureId) {
        this.drInfrastructureId = drInfrastructureId;
        return this;
    }
    public String getDrInfrastructureId() {
        return this.drInfrastructureId;
    }

    public UpdateNetworkMappingRequest setNetworkMappingId(String networkMappingId) {
        this.networkMappingId = networkMappingId;
        return this;
    }
    public String getNetworkMappingId() {
        return this.networkMappingId;
    }

    public UpdateNetworkMappingRequest setPrimaryNetworkId(String primaryNetworkId) {
        this.primaryNetworkId = primaryNetworkId;
        return this;
    }
    public String getPrimaryNetworkId() {
        return this.primaryNetworkId;
    }

    public UpdateNetworkMappingRequest setProductInfrastructureId(String productInfrastructureId) {
        this.productInfrastructureId = productInfrastructureId;
        return this;
    }
    public String getProductInfrastructureId() {
        return this.productInfrastructureId;
    }

    public UpdateNetworkMappingRequest setSecondaryNetworkId(String secondaryNetworkId) {
        this.secondaryNetworkId = secondaryNetworkId;
        return this;
    }
    public String getSecondaryNetworkId() {
        return this.secondaryNetworkId;
    }

    public UpdateNetworkMappingRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public UpdateNetworkMappingRequest setSiteScopeType(String siteScopeType) {
        this.siteScopeType = siteScopeType;
        return this;
    }
    public String getSiteScopeType() {
        return this.siteScopeType;
    }

}
