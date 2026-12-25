// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetDockerhubImageRiskStatisticRequest extends TeaModel {
    /**
     * <p>The ID of member accounts in the resource folder (Alibaba Cloud account). You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The image risk types to query. This parameter is required. Specify at least one valid value. If this parameter is not specified or all specified values are invalid, the API returns HTTP 400 and error code -101.</p>
     */
    @NameInMap("Types")
    public java.util.List<String> types;

    public static GetDockerhubImageRiskStatisticRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDockerhubImageRiskStatisticRequest self = new GetDockerhubImageRiskStatisticRequest();
        return TeaModel.build(map, self);
    }

    public GetDockerhubImageRiskStatisticRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetDockerhubImageRiskStatisticRequest setTypes(java.util.List<String> types) {
        this.types = types;
        return this;
    }
    public java.util.List<String> getTypes() {
        return this.types;
    }

}
