// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyWebLockRefreshRequest extends TeaModel {
    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The UUID of the server for which you want to refresh the web tamper-proofing configuration.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeWebLockBindList~~">DescribeWebLockBindList</a> operation to query the list of servers that are configured with web tamper-proofing.</p>
     * </blockquote>
     * <p>This parameter is required. If this parameter is not specified, the service returns an HTTP 500 InternalError.</p>
     * 
     * <strong>example:</strong>
     * <p>55c0f41b-3093-47a7-8eae-02d3a584****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static ModifyWebLockRefreshRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyWebLockRefreshRequest self = new ModifyWebLockRefreshRequest();
        return TeaModel.build(map, self);
    }

    public ModifyWebLockRefreshRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyWebLockRefreshRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
