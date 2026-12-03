// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeUniBackupStatisticsRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeUniBackupStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeUniBackupStatisticsRequest self = new DescribeUniBackupStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeUniBackupStatisticsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
