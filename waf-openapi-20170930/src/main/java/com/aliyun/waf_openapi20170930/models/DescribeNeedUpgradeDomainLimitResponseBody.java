// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeNeedUpgradeDomainLimitResponseBody extends TeaModel {
    @NameInMap("NeedUpgrade")
    public Boolean needUpgrade;

    @NameInMap("RequestId")
    public String requestId;

    public static DescribeNeedUpgradeDomainLimitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeNeedUpgradeDomainLimitResponseBody self = new DescribeNeedUpgradeDomainLimitResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeNeedUpgradeDomainLimitResponseBody setNeedUpgrade(Boolean needUpgrade) {
        this.needUpgrade = needUpgrade;
        return this;
    }
    public Boolean getNeedUpgrade() {
        return this.needUpgrade;
    }

    public DescribeNeedUpgradeDomainLimitResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
