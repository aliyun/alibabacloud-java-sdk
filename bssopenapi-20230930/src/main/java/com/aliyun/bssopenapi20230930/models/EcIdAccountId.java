// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20230930.models;

import com.aliyun.tea.*;

public class EcIdAccountId extends TeaModel {
    /**
     * <p>The list of accessed accounts. An empty value indicates that all accounts under the current entity ID are selected.</p>
     */
    @NameInMap("AccountIds")
    public java.util.List<Long> accountIds;

    /**
     * <p>The enterprise entity ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1004064243473974</p>
     */
    @NameInMap("EcId")
    public String ecId;

    public static EcIdAccountId build(java.util.Map<String, ?> map) throws Exception {
        EcIdAccountId self = new EcIdAccountId();
        return TeaModel.build(map, self);
    }

    public EcIdAccountId setAccountIds(java.util.List<Long> accountIds) {
        this.accountIds = accountIds;
        return this;
    }
    public java.util.List<Long> getAccountIds() {
        return this.accountIds;
    }

    public EcIdAccountId setEcId(String ecId) {
        this.ecId = ecId;
        return this;
    }
    public String getEcId() {
        return this.ecId;
    }

}
