// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class BatchDeleteMaliciousFileWhitelistConfigRequest extends TeaModel {
    /**
     * <p>The IDs of the sensitive file whitelist rules. You can call the <a href="~~ListMaliciousFileWhitelistConfigs~~">ListMaliciousFileWhitelistConfigs</a> operation to query the IDs of sensitive file whitelist rules.</p>
     */
    @NameInMap("ConfigIdList")
    public java.util.List<Long> configIdList;

    /**
     * <p>The ID of the member accounts in the resource directory folder. The member accounts are Alibaba Cloud accounts.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static BatchDeleteMaliciousFileWhitelistConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchDeleteMaliciousFileWhitelistConfigRequest self = new BatchDeleteMaliciousFileWhitelistConfigRequest();
        return TeaModel.build(map, self);
    }

    public BatchDeleteMaliciousFileWhitelistConfigRequest setConfigIdList(java.util.List<Long> configIdList) {
        this.configIdList = configIdList;
        return this;
    }
    public java.util.List<Long> getConfigIdList() {
        return this.configIdList;
    }

    public BatchDeleteMaliciousFileWhitelistConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
