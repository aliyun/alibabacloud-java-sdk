// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetStorageSuggestionEstimateSummaryRequest extends TeaModel {
    /**
     * <p>The number of days of inactivity before data is transitioned to long-term storage. A value of -1 indicates that this rule is disabled. At least one rule must be enabled for estimation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>180</p>
     */
    @NameInMap("dayToLongTerm")
    public Integer dayToLongTerm;

    /**
     * <p>The number of days of inactivity before data is transitioned to infrequent access storage. A value of -1 indicates that this rule is disabled. If both rules are enabled, the long-term threshold must be greater than the infrequent access threshold.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("dayToLowFrequency")
    public Integer dayToLowFrequency;

    /**
     * <p>The MaxCompute region ID. If omitted, the region in the request context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The MaxCompute tenant ID. If omitted, the tenant in the request context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static GetStorageSuggestionEstimateSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        GetStorageSuggestionEstimateSummaryRequest self = new GetStorageSuggestionEstimateSummaryRequest();
        return TeaModel.build(map, self);
    }

    public GetStorageSuggestionEstimateSummaryRequest setDayToLongTerm(Integer dayToLongTerm) {
        this.dayToLongTerm = dayToLongTerm;
        return this;
    }
    public Integer getDayToLongTerm() {
        return this.dayToLongTerm;
    }

    public GetStorageSuggestionEstimateSummaryRequest setDayToLowFrequency(Integer dayToLowFrequency) {
        this.dayToLowFrequency = dayToLowFrequency;
        return this;
    }
    public Integer getDayToLowFrequency() {
        return this.dayToLowFrequency;
    }

    public GetStorageSuggestionEstimateSummaryRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetStorageSuggestionEstimateSummaryRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
