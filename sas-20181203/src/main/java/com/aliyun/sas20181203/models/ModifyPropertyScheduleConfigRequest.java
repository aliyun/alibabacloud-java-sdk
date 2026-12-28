// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyPropertyScheduleConfigRequest extends TeaModel {
    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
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
     * <p>The collection frequency of Asset Fingerprints. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: disabled. No periodic automatic collection of Asset Fingerprints is performed.</li>
     * <li><strong>1</strong>: collected once every hour</li>
     * <li><strong>3</strong>: collected once every 3 hours</li>
     * <li><strong>12</strong>: collected once every 12 hours</li>
     * <li><strong>24</strong>: collected once a day</li>
     * <li><strong>168</strong>: collected once every 7 days</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("ScheduleTime")
    public String scheduleTime;

    /**
     * <p>The type of Asset Fingerprints for which the automatic collection frequency is to be modified. Valid values:</p>
     * <ul>
     * <li><strong>scheduler_port_period</strong>: listening ports</li>
     * <li><strong>scheduler_process_period</strong>: running processes</li>
     * <li><strong>scheduler_account_period</strong>: account assets</li>
     * <li><strong>scheduler_software_period</strong>: software assets</li>
     * <li><strong>scheduler_cron_period</strong>: scheduled tasks</li>
     * <li><strong>scheduler_sca_period</strong>: middleware, databases, and web services</li>
     * <li><strong>scheduler_autorun_period</strong>: startup items</li>
     * <li><strong>scheduler_lkm_period</strong>: kernel modules</li>
     * <li><strong>scheduler_sca_proxy_period</strong>: web sites</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>scheduler_port_period</p>
     */
    @NameInMap("Type")
    public String type;

    public static ModifyPropertyScheduleConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyPropertyScheduleConfigRequest self = new ModifyPropertyScheduleConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyPropertyScheduleConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyPropertyScheduleConfigRequest setScheduleTime(String scheduleTime) {
        this.scheduleTime = scheduleTime;
        return this;
    }
    public String getScheduleTime() {
        return this.scheduleTime;
    }

    public ModifyPropertyScheduleConfigRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
