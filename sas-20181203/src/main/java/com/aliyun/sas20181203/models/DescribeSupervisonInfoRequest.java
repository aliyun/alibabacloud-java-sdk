// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSupervisonInfoRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder. The ID is an Alibaba Cloud account ID.
     * You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query the value of this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeSupervisonInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSupervisonInfoRequest self = new DescribeSupervisonInfoRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSupervisonInfoRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
