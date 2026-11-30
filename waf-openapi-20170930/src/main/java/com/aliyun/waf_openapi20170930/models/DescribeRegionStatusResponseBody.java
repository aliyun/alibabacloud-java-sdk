// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20170930.models;

import com.aliyun.tea.*;

public class DescribeRegionStatusResponseBody extends TeaModel {
    @NameInMap("InDebt")
    public Integer inDebt;

    @NameInMap("PayType")
    public Integer payType;

    @NameInMap("RequestId")
    public String requestId;

    public static DescribeRegionStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeRegionStatusResponseBody self = new DescribeRegionStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeRegionStatusResponseBody setInDebt(Integer inDebt) {
        this.inDebt = inDebt;
        return this;
    }
    public Integer getInDebt() {
        return this.inDebt;
    }

    public DescribeRegionStatusResponseBody setPayType(Integer payType) {
        this.payType = payType;
        return this;
    }
    public Integer getPayType() {
        return this.payType;
    }

    public DescribeRegionStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
