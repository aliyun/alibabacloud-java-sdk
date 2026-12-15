// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ValidatePolicyRequest extends TeaModel {
    /**
     * <p>The maximum number of validation results to return in a single request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Leave this parameter empty for the first request. For subsequent requests, use the NextToken value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpbmRleCI6IjIifQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The content of the access policy to validate. The maximum length is 61,440 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;Version&quot;: &quot;1&quot;,
     *     &quot;Statement&quot;: [{
     *         &quot;Effect&quot;: &quot;Allow&quot;,
     *         &quot;Action&quot;: &quot;ecs:<em>&quot;,
     *         &quot;Resources&quot;: &quot;</em>&quot; 
     *     }]
     * }</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("PolicyDocument")
    public String policyDocument;

    /**
     * <p>The policy type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>IdentityBasedPolicy</p>
     */
    @NameInMap("PolicyType")
    public String policyType;

    /**
     * <p>The resource type. This parameter can be specified only when PolicyType is set to ResourceBasedPolicy. This parameter is used for more precise resource policy validation.</p>
     * 
     * <strong>example:</strong>
     * <p>ACS::OSS::Bucket</p>
     */
    @NameInMap("ValidatePolicyResourceType")
    public String validatePolicyResourceType;

    public static ValidatePolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        ValidatePolicyRequest self = new ValidatePolicyRequest();
        return TeaModel.build(map, self);
    }

    public ValidatePolicyRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ValidatePolicyRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ValidatePolicyRequest setPolicyDocument(String policyDocument) {
        this.policyDocument = policyDocument;
        return this;
    }
    public String getPolicyDocument() {
        return this.policyDocument;
    }

    public ValidatePolicyRequest setPolicyType(String policyType) {
        this.policyType = policyType;
        return this;
    }
    public String getPolicyType() {
        return this.policyType;
    }

    public ValidatePolicyRequest setValidatePolicyResourceType(String validatePolicyResourceType) {
        this.validatePolicyResourceType = validatePolicyResourceType;
        return this;
    }
    public String getValidatePolicyResourceType() {
        return this.validatePolicyResourceType;
    }

}
