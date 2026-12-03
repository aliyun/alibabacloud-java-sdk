// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class UpdateSecurityGroupMappingRequest extends TeaModel {
    /**
     * <p>Specifies whether to create the disaster recovery site security group by copying the production site security group.</p>
     */
    @NameInMap("AutoCreateSecurityGroup")
    public Boolean autoCreateSecurityGroup;

    /**
     * <p>Specifies whether to automatically synchronize security group rules. If set to true, changes to the rules at the production site are automatically synchronized to the disaster recovery site. Only synchronization from the production site to the disaster recovery site is supported.</p>
     */
    @NameInMap("AutoSyncRule")
    public Boolean autoSyncRule;

    /**
     * <p>The name specified during the automatic creation of the disaster recovery site security group. If not specified, the name of the production site security group is used.</p>
     * 
     * <strong>example:</strong>
     * <p>newSG</p>
     */
    @NameInMap("CreateSecurityGroupName")
    public String createSecurityGroupName;

    /**
     * <p>The ID of the disaster recovery site infrastructure. Used for non-cloud disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>is-0005jzh1nb1tnjhhjnt1</p>
     */
    @NameInMap("DrInfrastructureId")
    public String drInfrastructureId;

    /**
     * <p>The ID of the production site security group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-bp11lb79hvf513bp9z</p>
     */
    @NameInMap("PrimarySecurityGroupId")
    public String primarySecurityGroupId;

    /**
     * <p>The ID of the production site infrastructure. Used for non-cloud disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>is-000ycsaug4umgcaacgmu</p>
     */
    @NameInMap("ProductInfrastructureId")
    public String productInfrastructureId;

    /**
     * <p>The ID of the disaster recovery site security group.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-j6ccwmiks6qgcem0ka</p>
     */
    @NameInMap("SecondarySecurityGroupId")
    public String secondarySecurityGroupId;

    /**
     * <p>The ID of the security group mapping.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>nm-000s6m4oayoga6446ago</p>
     */
    @NameInMap("SecurityGroupMappingId")
    public String securityGroupMappingId;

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

    public static UpdateSecurityGroupMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSecurityGroupMappingRequest self = new UpdateSecurityGroupMappingRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSecurityGroupMappingRequest setAutoCreateSecurityGroup(Boolean autoCreateSecurityGroup) {
        this.autoCreateSecurityGroup = autoCreateSecurityGroup;
        return this;
    }
    public Boolean getAutoCreateSecurityGroup() {
        return this.autoCreateSecurityGroup;
    }

    public UpdateSecurityGroupMappingRequest setAutoSyncRule(Boolean autoSyncRule) {
        this.autoSyncRule = autoSyncRule;
        return this;
    }
    public Boolean getAutoSyncRule() {
        return this.autoSyncRule;
    }

    public UpdateSecurityGroupMappingRequest setCreateSecurityGroupName(String createSecurityGroupName) {
        this.createSecurityGroupName = createSecurityGroupName;
        return this;
    }
    public String getCreateSecurityGroupName() {
        return this.createSecurityGroupName;
    }

    public UpdateSecurityGroupMappingRequest setDrInfrastructureId(String drInfrastructureId) {
        this.drInfrastructureId = drInfrastructureId;
        return this;
    }
    public String getDrInfrastructureId() {
        return this.drInfrastructureId;
    }

    public UpdateSecurityGroupMappingRequest setPrimarySecurityGroupId(String primarySecurityGroupId) {
        this.primarySecurityGroupId = primarySecurityGroupId;
        return this;
    }
    public String getPrimarySecurityGroupId() {
        return this.primarySecurityGroupId;
    }

    public UpdateSecurityGroupMappingRequest setProductInfrastructureId(String productInfrastructureId) {
        this.productInfrastructureId = productInfrastructureId;
        return this;
    }
    public String getProductInfrastructureId() {
        return this.productInfrastructureId;
    }

    public UpdateSecurityGroupMappingRequest setSecondarySecurityGroupId(String secondarySecurityGroupId) {
        this.secondarySecurityGroupId = secondarySecurityGroupId;
        return this;
    }
    public String getSecondarySecurityGroupId() {
        return this.secondarySecurityGroupId;
    }

    public UpdateSecurityGroupMappingRequest setSecurityGroupMappingId(String securityGroupMappingId) {
        this.securityGroupMappingId = securityGroupMappingId;
        return this;
    }
    public String getSecurityGroupMappingId() {
        return this.securityGroupMappingId;
    }

    public UpdateSecurityGroupMappingRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public UpdateSecurityGroupMappingRequest setSiteScopeType(String siteScopeType) {
        this.siteScopeType = siteScopeType;
        return this;
    }
    public String getSiteScopeType() {
        return this.siteScopeType;
    }

}
