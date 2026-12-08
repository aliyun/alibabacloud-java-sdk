// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class DescribeCheckDetailsRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return on each page in a paged query. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The query token. The value is the NextToken parameter value returned by the previous API call. For more information about how to configure the returned data for this operation, see the operation description above.</p>
     * 
     * <strong>example:</strong>
     * <p>cae**********699</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the resource.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ecs:123<em><strong>890:cn-shanghai:instance/i-001</strong></em>90</p>
     */
    @NameInMap("ResourceArn")
    public String resourceArn;

    /**
     * <p>The unique identifier of the data protection rule. This parameter is optional. If you do not specify this parameter, the results are not filtered by rule.</p>
     * 
     * <strong>example:</strong>
     * <p>rule-000***dav</p>
     */
    @NameInMap("RuleId")
    public String ruleId;

    public static DescribeCheckDetailsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeCheckDetailsRequest self = new DescribeCheckDetailsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeCheckDetailsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeCheckDetailsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeCheckDetailsRequest setResourceArn(String resourceArn) {
        this.resourceArn = resourceArn;
        return this;
    }
    public String getResourceArn() {
        return this.resourceArn;
    }

    public DescribeCheckDetailsRequest setRuleId(String ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public String getRuleId() {
        return this.ruleId;
    }

}
