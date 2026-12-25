// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeClusterVulStatisticsRequest extends TeaModel {
    /**
     * <p>The ID of the container cluster.</p>
     * <blockquote>
     * <p>Note: This parameter is actually required. If it is not provided, the API returns error code -101 (HTTP 400) with the error message &quot;illegal parameter, param is clusterId&quot;.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>c471f0f61b9c04f8380556e922cf1****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The type of vulnerability that you want to query. Valid values:</p>
     * <ul>
     * <li><strong>cve</strong>: Linux software vulnerabilities</li>
     * <li><strong>app</strong>: application vulnerabilities</li>
     * <li><strong>sca</strong>: software composition analysis (SCA) vulnerabilities</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cve,app,sca</p>
     */
    @NameInMap("Types")
    public String types;

    public static DescribeClusterVulStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeClusterVulStatisticsRequest self = new DescribeClusterVulStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeClusterVulStatisticsRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public DescribeClusterVulStatisticsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeClusterVulStatisticsRequest setTypes(String types) {
        this.types = types;
        return this;
    }
    public String getTypes() {
        return this.types;
    }

}
