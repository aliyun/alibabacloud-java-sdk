// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateDrSitePairRequest extends TeaModel {
    /**
     * <p>Specifies whether to automatically create a VPC. This feature is not yet available.</p>
     */
    @NameInMap("AutoCreateDrVpc")
    public Boolean autoCreateDrVpc;

    /**
     * <p>The ID of the primary cloud.</p>
     * 
     * <strong>example:</strong>
     * <p>uniq</p>
     */
    @NameInMap("PrimarySiteCloudId")
    public String primarySiteCloudId;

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
     * <p>The region of the primary site.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("PrimarySiteRegionId")
    public String primarySiteRegionId;

    /**
     * <p>The type of the primary site. Valid values:</p>
     * <ul>
     * <li>cloud: Cloud.</li>
     * <li>on_premise: On-premises data center.</li>
     * </ul>
     * <p>This parameter is required.</p>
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
     * <p>vpc-bp1yi846esc2y08m6ws</p>
     */
    @NameInMap("PrimarySiteVpcId")
    public String primarySiteVpcId;

    /**
     * <p>The zone ID of the primary site.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-h</p>
     */
    @NameInMap("PrimarySiteZoneId")
    public String primarySiteZoneId;

    /**
     * <p>The replication technology type. Valid values:</p>
     * <ul>
     * <li>hdr_ebs: Cloud disk asynchronous replication disaster recovery.</li>
     * <li>hdr_cdp: Continuous replication disaster recovery.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hdr_ebs</p>
     */
    @NameInMap("ReplicationType")
    public String replicationType;

    /**
     * <p>The ID of the secondary cloud.</p>
     * 
     * <strong>example:</strong>
     * <p>uniq</p>
     */
    @NameInMap("SecondarySiteCloudId")
    public String secondarySiteCloudId;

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
     * <p>The region of the secondary site.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("SecondarySiteRegionId")
    public String secondarySiteRegionId;

    /**
     * <p>The type of the secondary site. Valid values:</p>
     * <ul>
     * <li>cloud: Cloud.</li>
     * <li>on_premise: On-premises data center.</li>
     * </ul>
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
     * <p>vpc-j6c9tjfhp3nd9bjxh73</p>
     */
    @NameInMap("SecondarySiteVpcId")
    public String secondarySiteVpcId;

    /**
     * <p>The zone ID of the secondary site.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai-b</p>
     */
    @NameInMap("SecondarySiteZoneId")
    public String secondarySiteZoneId;

    /**
     * <p>The disaster recovery type. Valid values:</p>
     * <ul>
     * <li>zone2zone: Cross-zone disaster recovery.</li>
     * <li>cloud2cloud: Cross-region disaster recovery.</li>
     * <li>cross2cloud: Cross-cloud disaster recovery.</li>
     * <li>onpremise2cloud: On-premises to Alibaba Cloud disaster recovery.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>zone2zone</p>
     */
    @NameInMap("SitePairType")
    public String sitePairType;

    public static CreateDrSitePairRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDrSitePairRequest self = new CreateDrSitePairRequest();
        return TeaModel.build(map, self);
    }

    public CreateDrSitePairRequest setAutoCreateDrVpc(Boolean autoCreateDrVpc) {
        this.autoCreateDrVpc = autoCreateDrVpc;
        return this;
    }
    public Boolean getAutoCreateDrVpc() {
        return this.autoCreateDrVpc;
    }

    public CreateDrSitePairRequest setPrimarySiteCloudId(String primarySiteCloudId) {
        this.primarySiteCloudId = primarySiteCloudId;
        return this;
    }
    public String getPrimarySiteCloudId() {
        return this.primarySiteCloudId;
    }

    public CreateDrSitePairRequest setPrimarySiteName(String primarySiteName) {
        this.primarySiteName = primarySiteName;
        return this;
    }
    public String getPrimarySiteName() {
        return this.primarySiteName;
    }

    public CreateDrSitePairRequest setPrimarySiteRegionId(String primarySiteRegionId) {
        this.primarySiteRegionId = primarySiteRegionId;
        return this;
    }
    public String getPrimarySiteRegionId() {
        return this.primarySiteRegionId;
    }

    public CreateDrSitePairRequest setPrimarySiteType(String primarySiteType) {
        this.primarySiteType = primarySiteType;
        return this;
    }
    public String getPrimarySiteType() {
        return this.primarySiteType;
    }

    public CreateDrSitePairRequest setPrimarySiteVpcId(String primarySiteVpcId) {
        this.primarySiteVpcId = primarySiteVpcId;
        return this;
    }
    public String getPrimarySiteVpcId() {
        return this.primarySiteVpcId;
    }

    public CreateDrSitePairRequest setPrimarySiteZoneId(String primarySiteZoneId) {
        this.primarySiteZoneId = primarySiteZoneId;
        return this;
    }
    public String getPrimarySiteZoneId() {
        return this.primarySiteZoneId;
    }

    public CreateDrSitePairRequest setReplicationType(String replicationType) {
        this.replicationType = replicationType;
        return this;
    }
    public String getReplicationType() {
        return this.replicationType;
    }

    public CreateDrSitePairRequest setSecondarySiteCloudId(String secondarySiteCloudId) {
        this.secondarySiteCloudId = secondarySiteCloudId;
        return this;
    }
    public String getSecondarySiteCloudId() {
        return this.secondarySiteCloudId;
    }

    public CreateDrSitePairRequest setSecondarySiteName(String secondarySiteName) {
        this.secondarySiteName = secondarySiteName;
        return this;
    }
    public String getSecondarySiteName() {
        return this.secondarySiteName;
    }

    public CreateDrSitePairRequest setSecondarySiteRegionId(String secondarySiteRegionId) {
        this.secondarySiteRegionId = secondarySiteRegionId;
        return this;
    }
    public String getSecondarySiteRegionId() {
        return this.secondarySiteRegionId;
    }

    public CreateDrSitePairRequest setSecondarySiteType(String secondarySiteType) {
        this.secondarySiteType = secondarySiteType;
        return this;
    }
    public String getSecondarySiteType() {
        return this.secondarySiteType;
    }

    public CreateDrSitePairRequest setSecondarySiteVpcId(String secondarySiteVpcId) {
        this.secondarySiteVpcId = secondarySiteVpcId;
        return this;
    }
    public String getSecondarySiteVpcId() {
        return this.secondarySiteVpcId;
    }

    public CreateDrSitePairRequest setSecondarySiteZoneId(String secondarySiteZoneId) {
        this.secondarySiteZoneId = secondarySiteZoneId;
        return this;
    }
    public String getSecondarySiteZoneId() {
        return this.secondarySiteZoneId;
    }

    public CreateDrSitePairRequest setSitePairType(String sitePairType) {
        this.sitePairType = sitePairType;
        return this;
    }
    public String getSitePairType() {
        return this.sitePairType;
    }

}
