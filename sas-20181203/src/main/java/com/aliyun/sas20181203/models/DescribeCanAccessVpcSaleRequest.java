// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeCanAccessVpcSaleRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeCanAccessVpcSaleRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCanAccessVpcSaleRequest self = new DescribeCanAccessVpcSaleRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCanAccessVpcSaleRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
