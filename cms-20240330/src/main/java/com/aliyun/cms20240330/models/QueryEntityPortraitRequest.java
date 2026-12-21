// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class QueryEntityPortraitRequest extends TeaModel {
    /**
     * <p>Restricts retrieval to a single cognitive dimension. Valid values: user_input, infrastructure, compute, workload, delivery, dependency, security, resilience, and observability.</p>
     * 
     * <strong>example:</strong>
     * <p>infrastructure</p>
     */
    @NameInMap("dimension")
    public String dimension;

    /**
     * <p>The number of days to look back. Default value: 90.</p>
     * 
     * <strong>example:</strong>
     * <p>90</p>
     */
    @NameInMap("lookbackDays")
    public Integer lookbackDays;

    /**
     * <p>Specifies whether to return raw evidence chunks.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("needRawEvidence")
    public Boolean needRawEvidence;

    /**
     * <p>Specifies whether to truncate results by time. If set to true, results are truncated by time. By default, results are only weighted by time sorting.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("strictTimeFilter")
    public Boolean strictTimeFilter;

    /**
     * <p>The observed anomaly or issue to investigate.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Pods remain in the Pending state after the node pool is elastically scaled out</p>
     */
    @NameInMap("symptom")
    public String symptom;

    /**
     * <p>The token budget for the evidence text. Default value: 1500.</p>
     * 
     * <strong>example:</strong>
     * <p>1500</p>
     */
    @NameInMap("tokenBudget")
    public Integer tokenBudget;

    public static QueryEntityPortraitRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryEntityPortraitRequest self = new QueryEntityPortraitRequest();
        return TeaModel.build(map, self);
    }

    public QueryEntityPortraitRequest setDimension(String dimension) {
        this.dimension = dimension;
        return this;
    }
    public String getDimension() {
        return this.dimension;
    }

    public QueryEntityPortraitRequest setLookbackDays(Integer lookbackDays) {
        this.lookbackDays = lookbackDays;
        return this;
    }
    public Integer getLookbackDays() {
        return this.lookbackDays;
    }

    public QueryEntityPortraitRequest setNeedRawEvidence(Boolean needRawEvidence) {
        this.needRawEvidence = needRawEvidence;
        return this;
    }
    public Boolean getNeedRawEvidence() {
        return this.needRawEvidence;
    }

    public QueryEntityPortraitRequest setStrictTimeFilter(Boolean strictTimeFilter) {
        this.strictTimeFilter = strictTimeFilter;
        return this;
    }
    public Boolean getStrictTimeFilter() {
        return this.strictTimeFilter;
    }

    public QueryEntityPortraitRequest setSymptom(String symptom) {
        this.symptom = symptom;
        return this;
    }
    public String getSymptom() {
        return this.symptom;
    }

    public QueryEntityPortraitRequest setTokenBudget(Integer tokenBudget) {
        this.tokenBudget = tokenBudget;
        return this;
    }
    public Integer getTokenBudget() {
        return this.tokenBudget;
    }

}
