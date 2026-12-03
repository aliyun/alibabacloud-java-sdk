// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class QueryGuidTaskListRequest extends TeaModel {
    /**
     * <p>The ID of the member account in the resource directory. The member account is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static QueryGuidTaskListRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryGuidTaskListRequest self = new QueryGuidTaskListRequest();
        return TeaModel.build(map, self);
    }

    public QueryGuidTaskListRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
