// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetInstallCodeForUuidRequest extends TeaModel {
    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The UUID of the server for which you want to query the client installation code.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>Note: This operation only supports third-party cloud provider assets (assets whose Vendor is not ALIYUN, OUT, or IDC, such as Tencent Cloud, Huawei Cloud, AWS, Azure, and Volcengine). If you pass the UUID of an Alibaba Cloud ECS, on-premises IDC, or OUT asset, the system returns IllegalParameter (HTTP 400, error code -101). You do not need to invoke AddInstallCode to create an installation code in advance. If the asset does not have a valid installation code, the system automatically creates one.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>eae0b46e-2155-422e-9565-ecc52c69****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static GetInstallCodeForUuidRequest build(java.util.Map<String, ?> map) throws Exception {
        GetInstallCodeForUuidRequest self = new GetInstallCodeForUuidRequest();
        return TeaModel.build(map, self);
    }

    public GetInstallCodeForUuidRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetInstallCodeForUuidRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
