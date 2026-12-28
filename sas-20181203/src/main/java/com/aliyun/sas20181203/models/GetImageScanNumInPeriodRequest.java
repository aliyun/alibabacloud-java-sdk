// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetImageScanNumInPeriodRequest extends TeaModel {
    /**
     * <p>The number of days to query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("PastDay")
    public String pastDay;

    /**
     * <p>The ID of the member accounts in the resource folder. This is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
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
