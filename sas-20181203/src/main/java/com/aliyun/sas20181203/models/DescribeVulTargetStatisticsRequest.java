// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeVulTargetStatisticsRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public String resourceDirectoryAccountId;

    /**
     * <p>The type of the vulnerability to query. Valid values:</p>
     * <ul>
     * <li><strong>cve</strong>: Linux vulnerability</li>
     * <li><strong>sys</strong>: Windows vulnerability</li>
     * <li><strong>cms</strong>: Web-CMS vulnerability</li>
     * <li><strong>emg</strong>: Emergency vulnerability</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cve</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribeVulTargetStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeVulTargetStatisticsRequest self = new DescribeVulTargetStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeVulTargetStatisticsRequest setResourceDirectoryAccountId(String resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public String getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeVulTargetStatisticsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
