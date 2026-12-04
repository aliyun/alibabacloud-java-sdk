// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMetricRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    @NameInMap("period")
    public Long period;

    @NameInMap("region")
    public String region;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("selectInfo")
    public String selectInfo;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    @NameInMap("tenantId")
    public String tenantId;

    public static GetMetricRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMetricRequest self = new GetMetricRequest();
        return TeaModel.build(map, self);
    }

    public GetMetricRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public GetMetricRequest setPeriod(Long period) {
        this.period = period;
        return this;
    }
    public Long getPeriod() {
        return this.period;
    }

    public GetMetricRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetMetricRequest setSelectInfo(String selectInfo) {
        this.selectInfo = selectInfo;
        return this;
    }
    public String getSelectInfo() {
        return this.selectInfo;
    }

    public GetMetricRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public GetMetricRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
