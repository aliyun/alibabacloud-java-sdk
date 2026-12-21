// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeVulMetaCountStatisticsRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeVulMetaCountStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeVulMetaCountStatisticsRequest self = new DescribeVulMetaCountStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeVulMetaCountStatisticsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
