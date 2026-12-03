// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMmsNetworkBandwidthRequest extends TeaModel {
    /**
     * <p>The end time of the query, specified as a UNIX timestamp in seconds. The value must be greater than the startTime value, and the interval between the start time and the end time cannot exceed 12 hours.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1744276200</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The NetworkLink used by the current user&quot;s data source, in the format of VPC ID:region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-uf6k8qhqykigh8xv1qbe8:cn-shanghai</p>
     */
    @NameInMap("networklink")
    public String networklink;

    /**
     * <p>The start time of the query, specified as a UNIX timestamp in seconds. The value must be less than the endTime value, and the interval between the start time and the end time cannot exceed 12 hours.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1744272600</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    public static GetMmsNetworkBandwidthRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMmsNetworkBandwidthRequest self = new GetMmsNetworkBandwidthRequest();
        return TeaModel.build(map, self);
    }

    public GetMmsNetworkBandwidthRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GetMmsNetworkBandwidthRequest setNetworklink(String networklink) {
        this.networklink = networklink;
        return this;
    }
    public String getNetworklink() {
        return this.networklink;
    }

    public GetMmsNetworkBandwidthRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

}
