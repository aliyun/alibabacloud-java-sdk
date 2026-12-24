// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateClientAlertModeRequest extends TeaModel {
    /**
     * <p>Specifies the protection mode. Valid values:</p>
     * <ul>
     * <li><strong>strict</strong>: Strict mode. Defense mode has a certain risk of false positives and is recommended during critical event protection.</li>
     * <li><strong>balance</strong>: Balance mode. Defense mode detects more suspicious risks while reducing false positives.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>balance</p>
     */
    @NameInMap("Mode")
    public String mode;

    /**
     * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1766185894104675</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of server UUIDs.</p>
     */
    @NameInMap("Uuids")
    public java.util.List<String> uuids;

    public static UpdateClientAlertModeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateClientAlertModeRequest self = new UpdateClientAlertModeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateClientAlertModeRequest setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public UpdateClientAlertModeRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public UpdateClientAlertModeRequest setUuids(java.util.List<String> uuids) {
        this.uuids = uuids;
        return this;
    }
    public java.util.List<String> getUuids() {
        return this.uuids;
    }

}
