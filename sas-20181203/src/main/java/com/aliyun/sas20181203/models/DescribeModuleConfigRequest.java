// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeModuleConfigRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public String resourceDirectoryAccountId;

    public static DescribeModuleConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeModuleConfigRequest self = new DescribeModuleConfigRequest();
        return TeaModel.build(map, self);
    }

    public DescribeModuleConfigRequest setResourceDirectoryAccountId(String resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public String getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
