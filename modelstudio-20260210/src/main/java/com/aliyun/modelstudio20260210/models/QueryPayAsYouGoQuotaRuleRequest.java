// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class QueryPayAsYouGoQuotaRuleRequest extends TeaModel {
    /**
     * <p>The budget object type. Valid values:</p>
     * <ul>
     * <li><p>uid</p>
     * </li>
     * <li><p>workSpaceId</p>
     * </li>
     * <li><p>apiKeyId</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>workSpaceId</p>
     */
    @NameInMap("accSubObjType")
    public String accSubObjType;

    /**
     * <p>The list of budget objects.</p>
     * <ul>
     * <li><p>When accSubObjType is set to uid, specify the UID of the Alibaba Cloud account that initiates the request.</p>
     * </li>
     * <li><p>When accSubObjType is set to workSpaceId, specify the workspace ID.</p>
     * </li>
     * <li><p>When accSubObjType is set to apiKeyId, specify the API key ID.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[&quot;ws-123abc&quot;]</p>
     */
    @NameInMap("accSubObjValues")
    public java.util.List<String> accSubObjValues;

    /**
     * <p>The billing cycle. Format: yyyy-MM-dd HH:mm:ss.</p>
     * <blockquote>
     * <ul>
     * <li>If this parameter is left empty, the current time is used by default to locate the billing cycle for rules and cumulative amounts.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01 00:00:00</p>
     */
    @NameInMap("billTime")
    public String billTime;

    public static QueryPayAsYouGoQuotaRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryPayAsYouGoQuotaRuleRequest self = new QueryPayAsYouGoQuotaRuleRequest();
        return TeaModel.build(map, self);
    }

    public QueryPayAsYouGoQuotaRuleRequest setAccSubObjType(String accSubObjType) {
        this.accSubObjType = accSubObjType;
        return this;
    }
    public String getAccSubObjType() {
        return this.accSubObjType;
    }

    public QueryPayAsYouGoQuotaRuleRequest setAccSubObjValues(java.util.List<String> accSubObjValues) {
        this.accSubObjValues = accSubObjValues;
        return this;
    }
    public java.util.List<String> getAccSubObjValues() {
        return this.accSubObjValues;
    }

    public QueryPayAsYouGoQuotaRuleRequest setBillTime(String billTime) {
        this.billTime = billTime;
        return this;
    }
    public String getBillTime() {
        return this.billTime;
    }

}
