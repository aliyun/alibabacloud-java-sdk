// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterEstimatedUtilityRequest extends TeaModel {
    /**
     * <p>The date of the analysis batch in the yyyyMMdd format. If this parameter is not specified, the latest batch of the corresponding dataset is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20251123</p>
     */
    @NameInMap("date")
    public String date;

    public static GetAutoClusterEstimatedUtilityRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterEstimatedUtilityRequest self = new GetAutoClusterEstimatedUtilityRequest();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterEstimatedUtilityRequest setDate(String date) {
        this.date = date;
        return this;
    }
    public String getDate() {
        return this.date;
    }

}
