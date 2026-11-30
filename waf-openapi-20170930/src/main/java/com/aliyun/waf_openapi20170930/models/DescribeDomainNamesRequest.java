// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeDomainNamesRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    @NameInMap("Region")
    public String region;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static DescribeDomainNamesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainNamesRequest self = new DescribeDomainNamesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDomainNamesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeDomainNamesRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DescribeDomainNamesRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
