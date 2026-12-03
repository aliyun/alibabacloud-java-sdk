// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CheckStsTokenAuthRequest extends TeaModel {
    /**
     * <p>The ID of the member account in the resource folder, which is an Alibaba Cloud account. You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static CheckStsTokenAuthRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckStsTokenAuthRequest self = new CheckStsTokenAuthRequest();
        return TeaModel.build(map, self);
    }

    public CheckStsTokenAuthRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
