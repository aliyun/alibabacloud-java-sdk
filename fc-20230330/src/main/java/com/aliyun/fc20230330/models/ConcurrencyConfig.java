// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class ConcurrencyConfig extends TeaModel {
    /**
     * <p>The identifier of the Alibaba Cloud resource.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:fc:cn-shanghai:123:functions/demo</p>
     */
    @NameInMap("functionArn")
    public String functionArn;

    /**
     * <p>The reserved concurrency, which is a portion of the account concurrency reserved for the function and cannot be used by other functions. The reserved concurrency includes the total concurrency of provisioned instances and on-demand instances.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("reservedConcurrency")
    public Long reservedConcurrency;

    public static ConcurrencyConfig build(java.util.Map<String, ?> map) throws Exception {
        ConcurrencyConfig self = new ConcurrencyConfig();
        return TeaModel.build(map, self);
    }

    public ConcurrencyConfig setFunctionArn(String functionArn) {
        this.functionArn = functionArn;
        return this;
    }
    public String getFunctionArn() {
        return this.functionArn;
    }

    public ConcurrencyConfig setReservedConcurrency(Long reservedConcurrency) {
        this.reservedConcurrency = reservedConcurrency;
        return this;
    }
    public Long getReservedConcurrency() {
        return this.reservedConcurrency;
    }

}
