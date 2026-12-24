// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeClusterNetworkRequest extends TeaModel {
    /**
     * <p>The end timestamp. Unit: milliseconds.</p>
     * <blockquote>
     * <p>The difference between the start timestamp and end timestamp cannot exceed <strong>7</strong> days.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1656038940435</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The ID of the member account in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The start timestamp. Unit: milliseconds.</p>
     * <blockquote>
     * <p>The difference between the start timestamp and end timestamp cannot exceed <strong>7</strong> days.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1656038740435</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static DescribeClusterNetworkRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeClusterNetworkRequest self = new DescribeClusterNetworkRequest();
        return TeaModel.build(map, self);
    }

    public DescribeClusterNetworkRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeClusterNetworkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeClusterNetworkRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
