// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeWebLockInclusiveFileTypeRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeWebLockInclusiveFileTypeRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeWebLockInclusiveFileTypeRequest self = new DescribeWebLockInclusiveFileTypeRequest();
        return TeaModel.build(map, self);
    }

    public DescribeWebLockInclusiveFileTypeRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
