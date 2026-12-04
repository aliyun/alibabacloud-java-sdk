// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvUtilityTrendRequest extends TeaModel {
    /**
     * <p>The start date of the statistical period in yyyyMMdd format. The specified date is included.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20260101</p>
     */
    @NameInMap("from")
    public String from;

    /**
     * <p>Specifies whether to display cumulative metrics. Daily values are always returned for costStorage. Default value: false.</p>
     */
    @NameInMap("isAccumulate")
    public Boolean isAccumulate;

    /**
     * <p>The end date of the statistical period in yyyyMMdd format. The specified date is included and must not be earlier than from.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20260107</p>
     */
    @NameInMap("to")
    public String to;

    /**
     * <p>The trend metric. Valid values:</p>
     * <ul>
     * <li>count: the number of hits.</li>
     * <li>savedCu: the saved compute units (CUs).</li>
     * <li>savedCalculation: the saved computation volume.</li>
     * <li>savedTime: the saved duration.</li>
     * <li>costStorage: the occupied storage capacity.</li>
     * <li>savedBill: the saved computation costs.
     * Default value: count.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>count</p>
     */
    @NameInMap("type")
    public String type;

    public static GetAutoMvUtilityTrendRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvUtilityTrendRequest self = new GetAutoMvUtilityTrendRequest();
        return TeaModel.build(map, self);
    }

    public GetAutoMvUtilityTrendRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public GetAutoMvUtilityTrendRequest setIsAccumulate(Boolean isAccumulate) {
        this.isAccumulate = isAccumulate;
        return this;
    }
    public Boolean getIsAccumulate() {
        return this.isAccumulate;
    }

    public GetAutoMvUtilityTrendRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

    public GetAutoMvUtilityTrendRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
