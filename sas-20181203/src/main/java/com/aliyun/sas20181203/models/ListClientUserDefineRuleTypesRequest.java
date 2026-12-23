// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListClientUserDefineRuleTypesRequest extends TeaModel {
    /**
     * <p>The ID of the primary Alibaba Cloud account of the member accounts in the resource folder.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ListClientUserDefineRuleTypesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListClientUserDefineRuleTypesRequest self = new ListClientUserDefineRuleTypesRequest();
        return TeaModel.build(map, self);
    }

    public ListClientUserDefineRuleTypesRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
