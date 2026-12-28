// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteImageEventOperationRequest extends TeaModel {
    /**
     * <p>The primary key of the alert handling rule.</p>
     * 
     * <strong>example:</strong>
     * <p>1404656</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account ID.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DeleteImageEventOperationRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteImageEventOperationRequest self = new DeleteImageEventOperationRequest();
        return TeaModel.build(map, self);
    }

    public DeleteImageEventOperationRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public DeleteImageEventOperationRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
