// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220302.models;

import com.aliyun.tea.*;

public class DescribeMultimodalModerationResultRequest extends TeaModel {
    /**
     * <p>The Data.ReqId field returned by the MultimodalAsyncModeration operation. This parameter is required. If you do not specify this parameter, the operation returns an HTTP 400 error with the message &quot;parameter is null(reqId)&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAA-BBBBB-AIXI-1314-CCCCC</p>
     */
    @NameInMap("ReqId")
    public String reqId;

    public static DescribeMultimodalModerationResultRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeMultimodalModerationResultRequest self = new DescribeMultimodalModerationResultRequest();
        return TeaModel.build(map, self);
    }

    public DescribeMultimodalModerationResultRequest setReqId(String reqId) {
        this.reqId = reqId;
        return this;
    }
    public String getReqId() {
        return this.reqId;
    }

}
