// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSuspiciousSecurityEventyStatisticsRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeSuspiciousSecurityEventyStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSuspiciousSecurityEventyStatisticsRequest self = new DescribeSuspiciousSecurityEventyStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSuspiciousSecurityEventyStatisticsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
