// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertRuleTemplatesRequest extends TeaModel {
    /**
     * <p>The UUID of the alert rule template.</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4-e5f6-7890-1234-567890abcdef</p>
     */
    @NameInMap("alertRuleTemplateId")
    public String alertRuleTemplateId;

    /**
     * <p>The business source (monitoring type). Valid values:</p>
     * <ul>
     * <li>CI: CloudInsight.</li>
     * <li>CMS_ENT: Hybrid Cloud Monitoring.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CMS_ENT</p>
     */
    @NameInMap("bizSource")
    public String bizSource;

    /**
     * <p>Specifies whether to include the detailed information of the templates. If this parameter is set to false, only the alertTemplateId, displayNameCn, displayNameEn, descriptionCn, and descriptionEn fields are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("includeDetails")
    public Boolean includeDetails;

    /**
     * <p>The maximum number of results to return per request.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The page number to query. The value starts from 1 and is passed as a string. When you query the next page based on the previous response, pass the page number before the first hyphen in the nextToken value of the response.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListAlertRuleTemplatesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRuleTemplatesRequest self = new ListAlertRuleTemplatesRequest();
        return TeaModel.build(map, self);
    }

    public ListAlertRuleTemplatesRequest setAlertRuleTemplateId(String alertRuleTemplateId) {
        this.alertRuleTemplateId = alertRuleTemplateId;
        return this;
    }
    public String getAlertRuleTemplateId() {
        return this.alertRuleTemplateId;
    }

    public ListAlertRuleTemplatesRequest setBizSource(String bizSource) {
        this.bizSource = bizSource;
        return this;
    }
    public String getBizSource() {
        return this.bizSource;
    }

    public ListAlertRuleTemplatesRequest setIncludeDetails(Boolean includeDetails) {
        this.includeDetails = includeDetails;
        return this;
    }
    public Boolean getIncludeDetails() {
        return this.includeDetails;
    }

    public ListAlertRuleTemplatesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertRuleTemplatesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
