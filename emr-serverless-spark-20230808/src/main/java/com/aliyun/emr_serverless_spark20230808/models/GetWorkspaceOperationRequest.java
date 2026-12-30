// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class GetWorkspaceOperationRequest extends TeaModel {
    /**
     * <p>The operation ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>op-******</p>
     */
    @NameInMap("operationId")
    public String operationId;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    public static GetWorkspaceOperationRequest build(java.util.Map<String, ?> map) throws Exception {
        GetWorkspaceOperationRequest self = new GetWorkspaceOperationRequest();
        return TeaModel.build(map, self);
    }

    public GetWorkspaceOperationRequest setOperationId(String operationId) {
        this.operationId = operationId;
        return this;
    }
    public String getOperationId() {
        return this.operationId;
    }

    public GetWorkspaceOperationRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
