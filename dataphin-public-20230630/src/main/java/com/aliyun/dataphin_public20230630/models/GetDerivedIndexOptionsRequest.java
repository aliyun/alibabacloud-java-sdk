// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetDerivedIndexOptionsRequest extends TeaModel {
    /**
     * <p>Required. The ID of a native or derived atomic metric that has been submitted and to which you have view permissions. Use the same AtomicIndexId as the one used for creating the derived metric.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223528</p>
     */
    @NameInMap("AtomicIndexId")
    public Long atomicIndexId;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. In basic mode, operations are performed in the production environment. In standard mode, operations are performed in the development environment. You do not need to pass the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>Required. The statistical period ID obtained from Data.Items[].StatPeriodId in the ListStatPeriods response. Select a daily, hourly, or minute-level period. Do not pass the period name or timeliness code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>120024</p>
     */
    @NameInMap("StatPeriodId")
    public Long statPeriodId;

    public static GetDerivedIndexOptionsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDerivedIndexOptionsRequest self = new GetDerivedIndexOptionsRequest();
        return TeaModel.build(map, self);
    }

    public GetDerivedIndexOptionsRequest setAtomicIndexId(Long atomicIndexId) {
        this.atomicIndexId = atomicIndexId;
        return this;
    }
    public Long getAtomicIndexId() {
        return this.atomicIndexId;
    }

    public GetDerivedIndexOptionsRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public GetDerivedIndexOptionsRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public GetDerivedIndexOptionsRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public GetDerivedIndexOptionsRequest setStatPeriodId(Long statPeriodId) {
        this.statPeriodId = statPeriodId;
        return this;
    }
    public Long getStatPeriodId() {
        return this.statPeriodId;
    }

}
