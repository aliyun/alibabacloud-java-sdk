// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DingTalkOnlineTestRequest extends TeaModel {
    /**
     * <p>The ID of the DingTalk notification configuration.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeDingTalk~~">DescribeDingTalk</a> operation to obtain the ID of the DingTalk notification configuration.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2373</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DingTalkOnlineTestRequest build(java.util.Map<String, ?> map) throws Exception {
        DingTalkOnlineTestRequest self = new DingTalkOnlineTestRequest();
        return TeaModel.build(map, self);
    }

    public DingTalkOnlineTestRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public DingTalkOnlineTestRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
