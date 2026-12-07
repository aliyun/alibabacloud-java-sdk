// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeThirdAppsResponseBody extends TeaModel {
    /**
     * <p>The list of third-party applications that meet the query conditions.</p>
     */
    @NameInMap("Apps")
    public java.util.List<ThirdApp> apps;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of records that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeThirdAppsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeThirdAppsResponseBody self = new DescribeThirdAppsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeThirdAppsResponseBody setApps(java.util.List<ThirdApp> apps) {
        this.apps = apps;
        return this;
    }
    public java.util.List<ThirdApp> getApps() {
        return this.apps;
    }

    public DescribeThirdAppsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeThirdAppsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

}
