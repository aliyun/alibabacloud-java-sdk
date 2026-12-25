// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAppNetworkRequest extends TeaModel {
    /**
     * <p>The ID of the container cluster to query.</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeGroupedContainerInstances~~">DescribeGroupedContainerInstances</a> operation to obtain this parameter.
     * This parameter is required. If it is not provided, the API returns HTTP 400 with the error code -101.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cf77xxx</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The end timestamp. Unit: milliseconds.</p>
     * <blockquote>
     * <p>Both <strong>StartTime</strong> and <strong>EndTime</strong> are required, and <strong>StartTime</strong> must be earlier than <strong>EndTime</strong>. The interval between them cannot exceed 7 days. If either parameter is not provided or the requirements are not met, the API returns HTTP 400 with the error code -101.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1650470399999</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The start timestamp. Unit: milliseconds.</p>
     * <blockquote>
     * <p>Both <strong>StartTime</strong> and <strong>EndTime</strong> are required, and <strong>StartTime</strong> must be earlier than <strong>EndTime</strong>. The interval between them cannot exceed 7 days. If either parameter is not provided or the requirements are not met, the API returns HTTP 400 with the error code -101.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1649260800000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    public static GetAppNetworkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAppNetworkRequest self = new GetAppNetworkRequest();
        return TeaModel.build(map, self);
    }

    public GetAppNetworkRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public GetAppNetworkRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GetAppNetworkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public GetAppNetworkRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
