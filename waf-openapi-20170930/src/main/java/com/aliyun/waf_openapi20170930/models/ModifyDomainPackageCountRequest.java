// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class ModifyDomainPackageCountRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("DomainPackageCount")
    public Integer domainPackageCount;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    @NameInMap("Region")
    public String region;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static ModifyDomainPackageCountRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDomainPackageCountRequest self = new ModifyDomainPackageCountRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDomainPackageCountRequest setDomainPackageCount(Integer domainPackageCount) {
        this.domainPackageCount = domainPackageCount;
        return this;
    }
    public Integer getDomainPackageCount() {
        return this.domainPackageCount;
    }

    public ModifyDomainPackageCountRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyDomainPackageCountRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ModifyDomainPackageCountRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
