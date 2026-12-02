// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateSitePairRequest extends TeaModel {
    /**
     * <p>The name of the primary site.</p>
     * 
     * <strong>example:</strong>
     * <p>Hangzhou Zone G</p>
     */
    @NameInMap("PrimarySiteName")
    public String primarySiteName;

    /**
     * <p>The region ID of the primary site.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("PrimarySiteRegionId")
    public String primarySiteRegionId;

    /**
     * <p>The type of the primary site.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud</p>
     */
    @NameInMap("PrimarySiteType")
    public String primarySiteType;

    /**
     * <p>The VPC ID of the primary site.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-uf6j3rao8wkr7hb4uopv2</p>
     */
    @NameInMap("PrimarySiteVpcId")
    public String primarySiteVpcId;

    /**
     * <p>The zone ID of the primary site. This parameter is valid only when the site pair type is cross-zone disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-g</p>
     */
    @NameInMap("PrimarySiteZoneId")
    public String primarySiteZoneId;

    /**
     * <p>The name of the secondary site.</p>
     * 
     * <strong>example:</strong>
     * <p>Hangzhou Zone F</p>
     */
    @NameInMap("SecondarySiteName")
    public String secondarySiteName;

    /**
     * <p>The region ID of the secondary site.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("SecondarySiteRegionId")
    public String secondarySiteRegionId;

    /**
     * <p>The type of the secondary site.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud</p>
     */
    @NameInMap("SecondarySiteType")
    public String secondarySiteType;

    /**
     * <p>The VPC ID of the secondary site.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1wu55gbyqd7gh3yu3ey</p>
     */
    @NameInMap("SecondarySiteVpcId")
    public String secondarySiteVpcId;

    /**
     * <p>The zone ID of the secondary site. This parameter is valid only when the site pair type is cross-zone disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-i</p>
     */
    @NameInMap("SecondarySiteZoneId")
    public String secondarySiteZoneId;

    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The site pair type.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud2cloud</p>
     */
    @NameInMap("SitePairType")
    public String sitePairType;

    public static CreateSitePairRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSitePairRequest self = new CreateSitePairRequest();
        return TeaModel.build(map, self);
    }

    public CreateSitePairRequest setPrimarySiteName(String primarySiteName) {
        this.primarySiteName = primarySiteName;
        return this;
    }
    public String getPrimarySiteName() {
        return this.primarySiteName;
    }

    public CreateSitePairRequest setPrimarySiteRegionId(String primarySiteRegionId) {
        this.primarySiteRegionId = primarySiteRegionId;
        return this;
    }
    public String getPrimarySiteRegionId() {
        return this.primarySiteRegionId;
    }

    public CreateSitePairRequest setPrimarySiteType(String primarySiteType) {
        this.primarySiteType = primarySiteType;
        return this;
    }
    public String getPrimarySiteType() {
        return this.primarySiteType;
    }

    public CreateSitePairRequest setPrimarySiteVpcId(String primarySiteVpcId) {
        this.primarySiteVpcId = primarySiteVpcId;
        return this;
    }
    public String getPrimarySiteVpcId() {
        return this.primarySiteVpcId;
    }

    public CreateSitePairRequest setPrimarySiteZoneId(String primarySiteZoneId) {
        this.primarySiteZoneId = primarySiteZoneId;
        return this;
    }
    public String getPrimarySiteZoneId() {
        return this.primarySiteZoneId;
    }

    public CreateSitePairRequest setSecondarySiteName(String secondarySiteName) {
        this.secondarySiteName = secondarySiteName;
        return this;
    }
    public String getSecondarySiteName() {
        return this.secondarySiteName;
    }

    public CreateSitePairRequest setSecondarySiteRegionId(String secondarySiteRegionId) {
        this.secondarySiteRegionId = secondarySiteRegionId;
        return this;
    }
    public String getSecondarySiteRegionId() {
        return this.secondarySiteRegionId;
    }

    public CreateSitePairRequest setSecondarySiteType(String secondarySiteType) {
        this.secondarySiteType = secondarySiteType;
        return this;
    }
    public String getSecondarySiteType() {
        return this.secondarySiteType;
    }

    public CreateSitePairRequest setSecondarySiteVpcId(String secondarySiteVpcId) {
        this.secondarySiteVpcId = secondarySiteVpcId;
        return this;
    }
    public String getSecondarySiteVpcId() {
        return this.secondarySiteVpcId;
    }

    public CreateSitePairRequest setSecondarySiteZoneId(String secondarySiteZoneId) {
        this.secondarySiteZoneId = secondarySiteZoneId;
        return this;
    }
    public String getSecondarySiteZoneId() {
        return this.secondarySiteZoneId;
    }

    public CreateSitePairRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public CreateSitePairRequest setSitePairType(String sitePairType) {
        this.sitePairType = sitePairType;
        return this;
    }
    public String getSitePairType() {
        return this.sitePairType;
    }

}
