// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvUtilityTrendByProjectRequest extends TeaModel {
    /**
     * <p>The start date of the statistical period in yyyyMMdd format, inclusive.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20260101</p>
     */
    @NameInMap("from")
    public String from;

    /**
     * <p>Specifies whether to display cumulative metrics. For costStorage, daily values are always returned.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("isAccumulate")
    public Boolean isAccumulate;

    /**
     * <p>The end date of the statistical period in yyyyMMdd format, inclusive. This date cannot be earlier than the value of from.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20260107</p>
     */
    @NameInMap("to")
    public String to;

    /**
     * <p>The trend metric. Valid values: count: the number of hits. savedCu: the saved CUs. savedCalculation: the saved compute volume. savedTime: the saved duration. costStorage: the occupied storage capacity. savedBill: the saved compute costs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>count</p>
     */
    @NameInMap("type")
    public String type;

    public static GetAutoMvUtilityTrendByProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvUtilityTrendByProjectRequest self = new GetAutoMvUtilityTrendByProjectRequest();
        return TeaModel.build(map, self);
    }

    public GetAutoMvUtilityTrendByProjectRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public GetAutoMvUtilityTrendByProjectRequest setIsAccumulate(Boolean isAccumulate) {
        this.isAccumulate = isAccumulate;
        return this;
    }
    public Boolean getIsAccumulate() {
        return this.isAccumulate;
    }

    public GetAutoMvUtilityTrendByProjectRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

    public GetAutoMvUtilityTrendByProjectRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
