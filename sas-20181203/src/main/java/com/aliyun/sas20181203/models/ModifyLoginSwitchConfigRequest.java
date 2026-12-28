// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyLoginSwitchConfigRequest extends TeaModel {
    /**
     * <p>Specifies the type of the switch to enable or disable. Valid values:</p>
     * <ul>
     * <li><strong>login_common_ip</strong>: Unusual logon IP address alerts.</li>
     * <li><strong>login_common_time</strong>: Unusual logon time alerts.</li>
     * <li><strong>login_common_account</strong>: Unusual logon account alerts.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>login_common_account</p>
     */
    @NameInMap("Item")
    public String item;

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
     * <p>Specifies the status of the switch to configure. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Disabled.</li>
     * <li><strong>1</strong>: Enabled.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Status")
    public Integer status;

    public static ModifyLoginSwitchConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyLoginSwitchConfigRequest self = new ModifyLoginSwitchConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyLoginSwitchConfigRequest setItem(String item) {
        this.item = item;
        return this;
    }
    public String getItem() {
        return this.item;
    }

    public ModifyLoginSwitchConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyLoginSwitchConfigRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

}
