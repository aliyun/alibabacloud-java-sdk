// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateComputePayAsYouGoQuotaRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable job priority scheduling. Valid values: true and false.</p>
     */
    @NameInMap("enablePriority")
    public Boolean enablePriority;

    /**
     * <p>The parameters that can be modified for pay-as-you-go.</p>
     */
    @NameInMap("forceReservedMin")
    public Boolean forceReservedMin;

    /**
     * <p>The name of the sub-quota to be updated.</p>
     * 
     * <strong>example:</strong>
     * <p>example_subquota</p>
     */
    @NameInMap("nickname")
    public String nickname;

    /**
     * <p>The scheduling policy. Valid values: Fifo (first-in, first-out) and Fair (fair scheduling).</p>
     * 
     * <strong>example:</strong>
     * <p>Fifo</p>
     */
    @NameInMap("schedulerType")
    public String schedulerType;

    /**
     * <p>The maximum number of compute units (CUs) that a single job can use.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("singleJobCULimit")
    public Long singleJobCULimit;

    public static UpdateComputePayAsYouGoQuotaRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateComputePayAsYouGoQuotaRequest self = new UpdateComputePayAsYouGoQuotaRequest();
        return TeaModel.build(map, self);
    }

    public UpdateComputePayAsYouGoQuotaRequest setEnablePriority(Boolean enablePriority) {
        this.enablePriority = enablePriority;
        return this;
    }
    public Boolean getEnablePriority() {
        return this.enablePriority;
    }

    public UpdateComputePayAsYouGoQuotaRequest setForceReservedMin(Boolean forceReservedMin) {
        this.forceReservedMin = forceReservedMin;
        return this;
    }
    public Boolean getForceReservedMin() {
        return this.forceReservedMin;
    }

    public UpdateComputePayAsYouGoQuotaRequest setNickname(String nickname) {
        this.nickname = nickname;
        return this;
    }
    public String getNickname() {
        return this.nickname;
    }

    public UpdateComputePayAsYouGoQuotaRequest setSchedulerType(String schedulerType) {
        this.schedulerType = schedulerType;
        return this;
    }
    public String getSchedulerType() {
        return this.schedulerType;
    }

    public UpdateComputePayAsYouGoQuotaRequest setSingleJobCULimit(Long singleJobCULimit) {
        this.singleJobCULimit = singleJobCULimit;
        return this;
    }
    public Long getSingleJobCULimit() {
        return this.singleJobCULimit;
    }

}
