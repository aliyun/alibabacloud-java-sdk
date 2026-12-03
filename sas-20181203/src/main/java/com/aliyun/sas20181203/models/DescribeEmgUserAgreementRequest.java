// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeEmgUserAgreementRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource directory folder (Alibaba Cloud account). You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public String resourceDirectoryAccountId;

    public static DescribeEmgUserAgreementRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeEmgUserAgreementRequest self = new DescribeEmgUserAgreementRequest();
        return TeaModel.build(map, self);
    }

    public DescribeEmgUserAgreementRequest setResourceDirectoryAccountId(String resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public String getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
