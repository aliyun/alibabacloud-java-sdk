// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribePropertyScheduleConfigRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder. The ID is an Alibaba Cloud account ID.</p>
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
     * <p>The type of Asset Fingerprints for the automatic collection frequency. Valid values:</p>
     * <ul>
     * <li><strong>scheduler_port_period</strong>: listening ports</li>
     * <li><strong>scheduler_process_period</strong>: running processes</li>
     * <li><strong>scheduler_account_period</strong>: account assets</li>
     * <li><strong>scheduler_software_period</strong>: software assets</li>
     * <li><strong>scheduler_cron_period</strong>: scheduled tasks</li>
     * <li><strong>scheduler_sca_period</strong>: middleware</li>
     * <li><strong>scheduler_autorun_period</strong>: startup items</li>
     * <li><strong>scheduler_lkm_period</strong>: kernel modules</li>
     * <li><strong>scheduler_sca_proxy_period</strong>: web sites</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>scheduler_autorun_period</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribePropertyScheduleConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePropertyScheduleConfigRequest self = new DescribePropertyScheduleConfigRequest();
        return TeaModel.build(map, self);
    }

    public DescribePropertyScheduleConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribePropertyScheduleConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
