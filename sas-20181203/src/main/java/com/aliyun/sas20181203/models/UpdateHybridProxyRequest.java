// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateHybridProxyRequest extends TeaModel {
    /**
     * <p>The UUID of the proxy client.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>inet-proxy-14bbbb37-c4b9-4e86-83bd-137a940a6ec4</p>
     */
    @NameInMap("ProxyUuid")
    public String proxyUuid;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account). You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static UpdateHybridProxyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateHybridProxyRequest self = new UpdateHybridProxyRequest();
        return TeaModel.build(map, self);
    }

    public UpdateHybridProxyRequest setProxyUuid(String proxyUuid) {
        this.proxyUuid = proxyUuid;
        return this;
    }
    public String getProxyUuid() {
        return this.proxyUuid;
    }

    public UpdateHybridProxyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
