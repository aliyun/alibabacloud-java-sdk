// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeAppVulScanCycleRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public String resourceDirectoryAccountId;

    public static DescribeAppVulScanCycleRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAppVulScanCycleRequest self = new DescribeAppVulScanCycleRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAppVulScanCycleRequest setResourceDirectoryAccountId(String resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public String getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
