// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetImageScanNumInPeriodRequest extends TeaModel {
    /**
     * <p>The number of days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("PastDay")
    public String pastDay;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetImageScanNumInPeriodRequest build(java.util.Map<String, ?> map) throws Exception {
        GetImageScanNumInPeriodRequest self = new GetImageScanNumInPeriodRequest();
        return TeaModel.build(map, self);
    }

    public GetImageScanNumInPeriodRequest setPastDay(String pastDay) {
        this.pastDay = pastDay;
        return this;
    }
    public String getPastDay() {
        return this.pastDay;
    }

    public GetImageScanNumInPeriodRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
