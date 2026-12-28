// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetVulWhitelistRequest extends TeaModel {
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

    /**
     * <p>The ID of the vulnerability whitelist.</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeVulWhitelist~~">DescribeVulWhitelist</a> operation to obtain this parameter. If DescribeVulWhitelist returns an empty list, call <a href="~~ModifyCreateVulWhitelist~~">ModifyCreateVulWhitelist</a> to create a whitelist entry first, and then obtain its ID. The ID must belong to an existing whitelist record under the current account. Otherwise, the VulWhitelistNotExist error is returned.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1275</p>
     */
    @NameInMap("VulWhitelistId")
    public Long vulWhitelistId;

    public static GetVulWhitelistRequest build(java.util.Map<String, ?> map) throws Exception {
        GetVulWhitelistRequest self = new GetVulWhitelistRequest();
        return TeaModel.build(map, self);
    }

    public GetVulWhitelistRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetVulWhitelistRequest setVulWhitelistId(Long vulWhitelistId) {
        this.vulWhitelistId = vulWhitelistId;
        return this;
    }
    public Long getVulWhitelistId() {
        return this.vulWhitelistId;
    }

}
