// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeIspFlushCacheRemainQuotaResponseBody extends TeaModel {
    /**
     * <p>The unique request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The remaining cache refresh quota for the telecommunications service provider.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("TelecomRemainQuota")
    public Integer telecomRemainQuota;

    public static DescribeIspFlushCacheRemainQuotaResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeIspFlushCacheRemainQuotaResponseBody self = new DescribeIspFlushCacheRemainQuotaResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeIspFlushCacheRemainQuotaResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeIspFlushCacheRemainQuotaResponseBody setTelecomRemainQuota(Integer telecomRemainQuota) {
        this.telecomRemainQuota = telecomRemainQuota;
        return this;
    }
    public Integer getTelecomRemainQuota() {
        return this.telecomRemainQuota;
    }

}
