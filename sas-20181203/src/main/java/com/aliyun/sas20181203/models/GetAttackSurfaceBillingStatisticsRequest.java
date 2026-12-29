// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAttackSurfaceBillingStatisticsRequest extends TeaModel {
    /**
     * <p>The end date for the trend query. The value is a millisecond timestamp that corresponds to 00:00:00 on the specified day. The interval is closed. The default value varies by scenario: yesterday for PostPaidTrendLicense, and today for PostPaidTrendCredits.</p>
     * 
     * <strong>example:</strong>
     * <p>1798473600000</p>
     */
    @NameInMap("EndDate")
    public Long endDate;

    /**
     * <p>The list of query scenarios. You can specify multiple scenarios at a time. Valid values:</p>
     * <ul>
     * <li><strong>AssetTotal</strong>: The total number of assets and billable assets.</li>
     * <li><strong>PostPaidTrendLicense</strong>: The daily trend of excess usage calculated by asset count.</li>
     * <li><strong>PostPaidTrendCredits</strong>: The daily trend of excess usage calculated by credit quota.</li>
     * </ul>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Scene")
    public java.util.List<String> scene;

    /**
     * <p>The start date for the trend query. The value is a millisecond timestamp that corresponds to 00:00:00 on the specified day. The interval is closed. Default value: 30 days before today. The maximum time span between StartDate and EndDate is 30 days. If the time span exceeds 30 days, the start date is automatically truncated to 30 days before the end date.</p>
     * 
     * <strong>example:</strong>
     * <p>1796054400000</p>
     */
    @NameInMap("StartDate")
    public Long startDate;

    public static GetAttackSurfaceBillingStatisticsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAttackSurfaceBillingStatisticsRequest self = new GetAttackSurfaceBillingStatisticsRequest();
        return TeaModel.build(map, self);
    }

    public GetAttackSurfaceBillingStatisticsRequest setEndDate(Long endDate) {
        this.endDate = endDate;
        return this;
    }
    public Long getEndDate() {
        return this.endDate;
    }

    public GetAttackSurfaceBillingStatisticsRequest setScene(java.util.List<String> scene) {
        this.scene = scene;
        return this;
    }
    public java.util.List<String> getScene() {
        return this.scene;
    }

    public GetAttackSurfaceBillingStatisticsRequest setStartDate(Long startDate) {
        this.startDate = startDate;
        return this;
    }
    public Long getStartDate() {
        return this.startDate;
    }

}
