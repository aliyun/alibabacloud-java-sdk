// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetEcsQuotaUsageRequest extends TeaModel {
    /**
     * <p>The metric aggregation method. Valid values: avg (average value, default) and max (maximum value).</p>
     * 
     * <strong>example:</strong>
     * <p>avg</p>
     */
    @NameInMap("aggMethod")
    public String aggMethod;

    /**
     * <p>The start time of the query. The time is a UNIX timestamp in seconds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1793520000</p>
     */
    @NameInMap("from")
    public Long from;

    /**
     * <p>The region ID. The server uses the region in the context of the current call.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The name of the sub-quota. The current implementation aggregates data by tenant and region. This parameter is not used for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>example_subquota</p>
     */
    @NameInMap("subQuotaNickname")
    public String subQuotaNickname;

    /**
     * <p>The tenant ID. The server uses the tenant associated with the current call.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>The end time of the query. The time is a UNIX timestamp in seconds. The end time must be later than the start time, and the time range cannot exceed 7 days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1793523600</p>
     */
    @NameInMap("to")
    public Long to;

    public static GetEcsQuotaUsageRequest build(java.util.Map<String, ?> map) throws Exception {
        GetEcsQuotaUsageRequest self = new GetEcsQuotaUsageRequest();
        return TeaModel.build(map, self);
    }

    public GetEcsQuotaUsageRequest setAggMethod(String aggMethod) {
        this.aggMethod = aggMethod;
        return this;
    }
    public String getAggMethod() {
        return this.aggMethod;
    }

    public GetEcsQuotaUsageRequest setFrom(Long from) {
        this.from = from;
        return this;
    }
    public Long getFrom() {
        return this.from;
    }

    public GetEcsQuotaUsageRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetEcsQuotaUsageRequest setSubQuotaNickname(String subQuotaNickname) {
        this.subQuotaNickname = subQuotaNickname;
        return this;
    }
    public String getSubQuotaNickname() {
        return this.subQuotaNickname;
    }

    public GetEcsQuotaUsageRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public GetEcsQuotaUsageRequest setTo(Long to) {
        this.to = to;
        return this;
    }
    public Long getTo() {
        return this.to;
    }

}
