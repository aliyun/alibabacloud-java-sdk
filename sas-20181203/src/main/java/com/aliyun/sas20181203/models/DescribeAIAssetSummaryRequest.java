// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeAIAssetSummaryRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeAIAssetSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAIAssetSummaryRequest self = new DescribeAIAssetSummaryRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAIAssetSummaryRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
