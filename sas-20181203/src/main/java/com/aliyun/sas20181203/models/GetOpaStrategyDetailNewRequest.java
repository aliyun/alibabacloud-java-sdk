// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetOpaStrategyDetailNewRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The policy ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2623574.html">ListOpaClusterStrategyNew</a> operation to obtain the value of this parameter.
     * This parameter is required. If it is not provided, the API returns an HTTP 400 error with the error code -101.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1349</p>
     */
    @NameInMap("StrategyId")
    public Long strategyId;

    public static GetOpaStrategyDetailNewRequest build(java.util.Map<String, ?> map) throws Exception {
        GetOpaStrategyDetailNewRequest self = new GetOpaStrategyDetailNewRequest();
        return TeaModel.build(map, self);
    }

    public GetOpaStrategyDetailNewRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetOpaStrategyDetailNewRequest setStrategyId(Long strategyId) {
        this.strategyId = strategyId;
        return this;
    }
    public Long getStrategyId() {
        return this.strategyId;
    }

}
