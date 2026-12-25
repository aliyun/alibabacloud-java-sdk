// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListVulGlobalConfigRequest extends TeaModel {
    /**
     * <p>The key of the configuration item. Valid values:</p>
     * <ul>
     * <li><strong>vul_scan_ip_list</strong>: the IP address collection for vulnerability scanning.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>vul_scan_ip_list</p>
     */
    @NameInMap("ConfigKey")
    public String configKey;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ListVulGlobalConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ListVulGlobalConfigRequest self = new ListVulGlobalConfigRequest();
        return TeaModel.build(map, self);
    }

    public ListVulGlobalConfigRequest setConfigKey(String configKey) {
        this.configKey = configKey;
        return this;
    }
    public String getConfigKey() {
        return this.configKey;
    }

    public ListVulGlobalConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
