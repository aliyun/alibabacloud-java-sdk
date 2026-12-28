// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdatePublishAutoUpgradeRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable automatic upgrades. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Enabled.</li>
     * <li><strong>0</strong>: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AutoUpgrade")
    public Integer autoUpgrade;

    /**
     * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static UpdatePublishAutoUpgradeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePublishAutoUpgradeRequest self = new UpdatePublishAutoUpgradeRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePublishAutoUpgradeRequest setAutoUpgrade(Integer autoUpgrade) {
        this.autoUpgrade = autoUpgrade;
        return this;
    }
    public Integer getAutoUpgrade() {
        return this.autoUpgrade;
    }

    public UpdatePublishAutoUpgradeRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
