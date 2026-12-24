// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class PutConcurrencyInput extends TeaModel {
    /**
     * <p>The reserved concurrency, which is a portion of the account concurrency reserved for the function and cannot be used by other functions. The reserved concurrency includes the total concurrency of provisioned instances and on-demand instances.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("reservedConcurrency")
    public Long reservedConcurrency;

    public static PutConcurrencyInput build(java.util.Map<String, ?> map) throws Exception {
        PutConcurrencyInput self = new PutConcurrencyInput();
        return TeaModel.build(map, self);
    }

    public PutConcurrencyInput setReservedConcurrency(Long reservedConcurrency) {
        this.reservedConcurrency = reservedConcurrency;
        return this;
    }
    public Long getReservedConcurrency() {
        return this.reservedConcurrency;
    }

}
