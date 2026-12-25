// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeInstanceVulStatisticsRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The vulnerability types of serverless assets. Valid values:</p>
     * <ul>
     * <li><p><strong>sca</strong>: middleware vulnerabilities</p>
     * </li>
     * <li><p><strong>app</strong>: scanner vulnerabilities</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>Serverless assets support only application vulnerability scanning.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>sca,app</p>
     */
    @NameInMap("Types")
    public String types;

    /**
     * <p>The UUID of the asset instance that you want to query.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>5b268326-273e-44fc-a0e3-9482435c****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static DescribeInstanceVulStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeInstanceVulStatisticsRequest self = new DescribeInstanceVulStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeInstanceVulStatisticsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeInstanceVulStatisticsRequest setTypes(String types) {
        this.types = types;
        return this;
    }
    public String getTypes() {
        return this.types;
    }

    public DescribeInstanceVulStatisticsRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
