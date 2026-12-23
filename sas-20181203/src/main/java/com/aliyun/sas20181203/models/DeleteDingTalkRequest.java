// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteDingTalkRequest extends TeaModel {
    /**
     * <p>The IDs of the notifications. Separate multiple IDs with commas (,). You can call the <a href="~~DescribeDingTalk~~">DescribeDingTalk</a> operation to query the IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2170,256</p>
     */
    @NameInMap("Ids")
    public String ids;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account). You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DeleteDingTalkRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteDingTalkRequest self = new DeleteDingTalkRequest();
        return TeaModel.build(map, self);
    }

    public DeleteDingTalkRequest setIds(String ids) {
        this.ids = ids;
        return this;
    }
    public String getIds() {
        return this.ids;
    }

    public DeleteDingTalkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
