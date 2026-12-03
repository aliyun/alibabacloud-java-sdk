// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateSecurityGroupMappingRequest extends TeaModel {
    /**
     * <p>Specifies whether to create a secondary site security group by copying the primary site security group.</p>
     */
    @NameInMap("AutoCreateSecurityGroup")
    public Boolean autoCreateSecurityGroup;

    /**
     * <p>Specifies whether to automatically synchronize security group rules. If set to true, changes to the primary site rules are automatically synchronized to the secondary site. Only synchronization from the primary site to the secondary site is supported.</p>
     */
    @NameInMap("AutoSyncRule")
    public Boolean autoSyncRule;

    /**
     * <p>The name specified for automatic creation of the secondary site security group. If not specified, the name of the primary site security group is used.</p>
     * 
     * <strong>example:</strong>
     * <p>newSG</p>
     */
    @NameInMap("CreateSecurityGroupName")
    public String createSecurityGroupName;

    /**
     * <p>The ID of the primary site infrastructure. Used for non-cloud disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>is-000ycsaug4umgcaacgmu</p>
     */
    @NameInMap("PrimaryInfrastructureId")
    public String primaryInfrastructureId;

    /**
     * <p>The ID of the primary site security group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-bp11lb79hvf513bp9z</p>
     */
    @NameInMap("PrimarySecurityGroupId")
    public String primarySecurityGroupId;

    /**
     * <p>The ID of the secondary site infrastructure. Used for non-cloud disaster recovery.</p>
     * 
     * <strong>example:</strong>
     * <p>is-0005jzh1nb1tnjhhjnt1</p>
     */
    @NameInMap("SecondaryInfrastructureId")
    public String secondaryInfrastructureId;

    /**
     * <p>The ID of the secondary site security group.</p>
     * 
     * <strong>example:</strong>
     * <p>sg-j6ccwmiks6qgcem0ka</p>
     */
    @NameInMap("SecondarySecurityGroupId")
    public String secondarySecurityGroupId;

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
     * <p>The resource mapping type. Valid values: DR for primary to secondary, DRILL for primary to drill, and PRODUCT for non-cloud to Alibaba Cloud. Default value: DR.</p>
     * 
     * <strong>example:</strong>
     * <p>DR</p>
     */
    @NameInMap("SiteScopeType")
    public String siteScopeType;

    /**
     * <p>The zone mapping ID.</p>
     * 
     * <strong>example:</strong>
     * <p>zm-000zdtbvh5vnhdbbdhnv</p>
     */
    @NameInMap("ZoneMappingId")
    public String zoneMappingId;

    public static CreateSecurityGroupMappingRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSecurityGroupMappingRequest self = new CreateSecurityGroupMappingRequest();
        return TeaModel.build(map, self);
    }

    public CreateSecurityGroupMappingRequest setAutoCreateSecurityGroup(Boolean autoCreateSecurityGroup) {
        this.autoCreateSecurityGroup = autoCreateSecurityGroup;
        return this;
    }
    public Boolean getAutoCreateSecurityGroup() {
        return this.autoCreateSecurityGroup;
    }

    public CreateSecurityGroupMappingRequest setAutoSyncRule(Boolean autoSyncRule) {
        this.autoSyncRule = autoSyncRule;
        return this;
    }
    public Boolean getAutoSyncRule() {
        return this.autoSyncRule;
    }

    public CreateSecurityGroupMappingRequest setCreateSecurityGroupName(String createSecurityGroupName) {
        this.createSecurityGroupName = createSecurityGroupName;
        return this;
    }
    public String getCreateSecurityGroupName() {
        return this.createSecurityGroupName;
    }

    public CreateSecurityGroupMappingRequest setPrimaryInfrastructureId(String primaryInfrastructureId) {
        this.primaryInfrastructureId = primaryInfrastructureId;
        return this;
    }
    public String getPrimaryInfrastructureId() {
        return this.primaryInfrastructureId;
    }

    public CreateSecurityGroupMappingRequest setPrimarySecurityGroupId(String primarySecurityGroupId) {
        this.primarySecurityGroupId = primarySecurityGroupId;
        return this;
    }
    public String getPrimarySecurityGroupId() {
        return this.primarySecurityGroupId;
    }

    public CreateSecurityGroupMappingRequest setSecondaryInfrastructureId(String secondaryInfrastructureId) {
        this.secondaryInfrastructureId = secondaryInfrastructureId;
        return this;
    }
    public String getSecondaryInfrastructureId() {
        return this.secondaryInfrastructureId;
    }

    public CreateSecurityGroupMappingRequest setSecondarySecurityGroupId(String secondarySecurityGroupId) {
        this.secondarySecurityGroupId = secondarySecurityGroupId;
        return this;
    }
    public String getSecondarySecurityGroupId() {
        return this.secondarySecurityGroupId;
    }

    public CreateSecurityGroupMappingRequest setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public CreateSecurityGroupMappingRequest setSiteScopeType(String siteScopeType) {
        this.siteScopeType = siteScopeType;
        return this;
    }
    public String getSiteScopeType() {
        return this.siteScopeType;
    }

    public CreateSecurityGroupMappingRequest setZoneMappingId(String zoneMappingId) {
        this.zoneMappingId = zoneMappingId;
        return this;
    }
    public String getZoneMappingId() {
        return this.zoneMappingId;
    }

}
