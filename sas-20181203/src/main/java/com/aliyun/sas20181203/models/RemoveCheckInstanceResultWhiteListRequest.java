// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class RemoveCheckInstanceResultWhiteListRequest extends TeaModel {
    /**
     * <p>The ID of the check item.</p>
     * 
     * <strong>example:</strong>
     * <p>11</p>
     */
    @NameInMap("CheckId")
    public Long checkId;

    /**
     * <p>The instance IDs to query. Separate multiple instance IDs with commas (,).</p>
     */
    @NameInMap("InstanceIds")
    public java.util.List<String> instanceIds;

    /**
     * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static RemoveCheckInstanceResultWhiteListRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveCheckInstanceResultWhiteListRequest self = new RemoveCheckInstanceResultWhiteListRequest();
        return TeaModel.build(map, self);
    }

    public RemoveCheckInstanceResultWhiteListRequest setCheckId(Long checkId) {
        this.checkId = checkId;
        return this;
    }
    public Long getCheckId() {
        return this.checkId;
    }

    public RemoveCheckInstanceResultWhiteListRequest setInstanceIds(java.util.List<String> instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public RemoveCheckInstanceResultWhiteListRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
