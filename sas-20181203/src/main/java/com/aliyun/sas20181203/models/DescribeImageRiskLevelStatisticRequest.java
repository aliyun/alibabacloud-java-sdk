// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageRiskLevelStatisticRequest extends TeaModel {
    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account). You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeImageRiskLevelStatisticRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageRiskLevelStatisticRequest self = new DescribeImageRiskLevelStatisticRequest();
        return TeaModel.build(map, self);
    }

    public DescribeImageRiskLevelStatisticRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
