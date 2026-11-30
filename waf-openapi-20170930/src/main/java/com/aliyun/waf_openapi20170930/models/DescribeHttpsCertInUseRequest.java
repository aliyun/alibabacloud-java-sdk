// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeHttpsCertInUseRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Domain")
    public String domain;

    @NameInMap("Region")
    public String region;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static DescribeHttpsCertInUseRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeHttpsCertInUseRequest self = new DescribeHttpsCertInUseRequest();
        return TeaModel.build(map, self);
    }

    public DescribeHttpsCertInUseRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public DescribeHttpsCertInUseRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public DescribeHttpsCertInUseRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
