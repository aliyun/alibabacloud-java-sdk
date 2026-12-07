// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetInstallCodeForUuidRequest extends TeaModel {
    /**
     * <p>The UUID of the server whose client installation code you want to query.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>Note: This operation supports only assets from third-party cloud providers (assets whose Vendor is not ALIYUN, OUT, or IDC, such as Tencent Cloud, Huawei Cloud, AWS, Azure, and Volcengine). If you specify the UUID of an Alibaba Cloud ECS instance, an on-premises IDC asset, or an OUT asset, the system returns the IllegalParameter error (HTTP 400, error code -101). You do not need to call the AddInstallCode operation to create an installation code in advance. If the asset does not have a valid installation code, the system automatically creates one.</p>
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

    public GetInstallCodeForUuidRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
