// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetVirusScanLatestTaskStatisticRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetVirusScanLatestTaskStatisticRequest build(java.util.Map<String, ?> map) throws Exception {
        GetVirusScanLatestTaskStatisticRequest self = new GetVirusScanLatestTaskStatisticRequest();
        return TeaModel.build(map, self);
    }

    public GetVirusScanLatestTaskStatisticRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
