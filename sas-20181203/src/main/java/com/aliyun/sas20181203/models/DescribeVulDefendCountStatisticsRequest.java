// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeVulDefendCountStatisticsRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The type of vulnerability to query. Valid values:</p>
     * <ul>
     * <li>app: application vulnerability</li>
     * <li>emg: emergency vulnerability.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>emg</p>
     */
    @NameInMap("VulType")
    public String vulType;

    public static DescribeVulDefendCountStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeVulDefendCountStatisticsRequest self = new DescribeVulDefendCountStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeVulDefendCountStatisticsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeVulDefendCountStatisticsRequest setVulType(String vulType) {
        this.vulType = vulType;
        return this;
    }
    public String getVulType() {
        return this.vulType;
    }

}
