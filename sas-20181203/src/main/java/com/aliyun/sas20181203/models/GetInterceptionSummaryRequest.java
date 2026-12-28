// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetInterceptionSummaryRequest extends TeaModel {
    /**
     * <p>The ID of the cluster to query. This parameter applies only to the InterceptionCountInDays response parameter. You can call the <a href="~~DescribeGroupedContainerInstances~~">DescribeGroupedContainerInstances</a> operation to obtain the cluster ID.</p>
     * 
     * <strong>example:</strong>
     * <p>c2999***bb61b</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The list of excluded cluster types.</p>
     */
    @NameInMap("ExcludeClusterTypes")
    public java.util.List<String> excludeClusterTypes;

    /**
     * <p>The ID of the member accounts of the resource folder (Alibaba Cloud account). You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetInterceptionSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        GetInterceptionSummaryRequest self = new GetInterceptionSummaryRequest();
        return TeaModel.build(map, self);
    }

    public GetInterceptionSummaryRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public GetInterceptionSummaryRequest setExcludeClusterTypes(java.util.List<String> excludeClusterTypes) {
        this.excludeClusterTypes = excludeClusterTypes;
        return this;
    }
    public java.util.List<String> getExcludeClusterTypes() {
        return this.excludeClusterTypes;
    }

    public GetInterceptionSummaryRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
