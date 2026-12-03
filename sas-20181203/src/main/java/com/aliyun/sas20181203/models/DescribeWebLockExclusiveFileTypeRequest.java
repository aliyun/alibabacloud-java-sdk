// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeWebLockExclusiveFileTypeRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeWebLockExclusiveFileTypeRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeWebLockExclusiveFileTypeRequest self = new DescribeWebLockExclusiveFileTypeRequest();
        return TeaModel.build(map, self);
    }

    public DescribeWebLockExclusiveFileTypeRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
