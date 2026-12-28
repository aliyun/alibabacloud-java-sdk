// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeScanTaskStatisticsRequest extends TeaModel {
    /**
     * <p>The urgency levels of the virus detection alert events to query. Separate multiple urgency levels with commas (,). The urgency levels are listed in descending order. Valid values:</p>
     * <ul>
     * <li><strong>serious</strong>: urgent</li>
     * <li><strong>suspicious</strong>: suspicious</li>
     * <li><strong>remind</strong>: reminder</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>serious,suspicious,remind</p>
     */
    @NameInMap("Levels")
    public String levels;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeScanTaskStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeScanTaskStatisticsRequest self = new DescribeScanTaskStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeScanTaskStatisticsRequest setLevels(String levels) {
        this.levels = levels;
        return this;
    }
    public String getLevels() {
        return this.levels;
    }

    public DescribeScanTaskStatisticsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
