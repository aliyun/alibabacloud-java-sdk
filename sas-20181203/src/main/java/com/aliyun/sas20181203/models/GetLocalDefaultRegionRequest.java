// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetLocalDefaultRegionRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The cloud asset vendor. Valid values:</p>
     * <ul>
     * <li><strong>Tencent</strong>: Tencent Cloud.</li>
     * <li><strong>HUAWEICLOUD</strong>: Huawei Cloud.</li>
     * <li><strong>Azure</strong>: Azure.</li>
     * <li><strong>AWS</strong>: AWS.</li>
     * </ul>
     * <p>This parameter is required in practice. If this parameter is not specified, the API returns an HTTP 400 error (code: -101).</p>
     * 
     * <strong>example:</strong>
     * <p>Tencent</p>
     */
    @NameInMap("Vendor")
    public String vendor;

    public static GetLocalDefaultRegionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetLocalDefaultRegionRequest self = new GetLocalDefaultRegionRequest();
        return TeaModel.build(map, self);
    }

    public GetLocalDefaultRegionRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetLocalDefaultRegionRequest setVendor(String vendor) {
        this.vendor = vendor;
        return this;
    }
    public String getVendor() {
        return this.vendor;
    }

}
