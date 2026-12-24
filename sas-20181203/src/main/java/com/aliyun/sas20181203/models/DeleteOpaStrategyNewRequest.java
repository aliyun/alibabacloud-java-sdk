// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteOpaStrategyNewRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of policy IDs.</p>
     */
    @NameInMap("StrategyIds")
    public java.util.List<Long> strategyIds;

    public static DeleteOpaStrategyNewRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteOpaStrategyNewRequest self = new DeleteOpaStrategyNewRequest();
        return TeaModel.build(map, self);
    }

    public DeleteOpaStrategyNewRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DeleteOpaStrategyNewRequest setStrategyIds(java.util.List<Long> strategyIds) {
        this.strategyIds = strategyIds;
        return this;
    }
    public java.util.List<Long> getStrategyIds() {
        return this.strategyIds;
    }

}
