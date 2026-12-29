// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyAppVulScanCycleRequest extends TeaModel {
    /**
     * <p>The application vulnerability scanning epoch. Valid values:</p>
     * <ul>
     * <li>1week</li>
     * <li>2weeks</li>
     * <li>3days</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1week</p>
     */
    @NameInMap("Cycle")
    public String cycle;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public String resourceDirectoryAccountId;

    public static ModifyAppVulScanCycleRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyAppVulScanCycleRequest self = new ModifyAppVulScanCycleRequest();
        return TeaModel.build(map, self);
    }

    public ModifyAppVulScanCycleRequest setCycle(String cycle) {
        this.cycle = cycle;
        return this;
    }
    public String getCycle() {
        return this.cycle;
    }

    public ModifyAppVulScanCycleRequest setResourceDirectoryAccountId(String resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public String getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
