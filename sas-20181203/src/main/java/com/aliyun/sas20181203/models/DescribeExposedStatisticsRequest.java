// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeExposedStatisticsRequest extends TeaModel {
    /**
     * <p>The ID of the member account in the resource directory, which is an Alibaba Cloud account. You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeExposedStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeExposedStatisticsRequest self = new DescribeExposedStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeExposedStatisticsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
