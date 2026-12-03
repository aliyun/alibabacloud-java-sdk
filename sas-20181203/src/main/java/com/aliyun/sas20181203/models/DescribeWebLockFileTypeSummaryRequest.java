// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeWebLockFileTypeSummaryRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeWebLockFileTypeSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeWebLockFileTypeSummaryRequest self = new DescribeWebLockFileTypeSummaryRequest();
        return TeaModel.build(map, self);
    }

    public DescribeWebLockFileTypeSummaryRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
