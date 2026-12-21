// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetOpaStrategyTemplateSummaryRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetOpaStrategyTemplateSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        GetOpaStrategyTemplateSummaryRequest self = new GetOpaStrategyTemplateSummaryRequest();
        return TeaModel.build(map, self);
    }

    public GetOpaStrategyTemplateSummaryRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
