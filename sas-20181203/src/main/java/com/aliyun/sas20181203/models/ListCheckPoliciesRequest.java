// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCheckPoliciesRequest extends TeaModel {
    /**
     * <p>The types of policies to query. By default, both custom and system predefined policies are queried.</p>
     */
    @NameInMap("CheckTypes")
    public java.util.List<String> checkTypes;

    /**
     * <p>The page number of the page to return. Pages start from page <strong>1</strong>. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The ID of the associated parent policy.
     * The dependency hierarchy from lowest to highest is section &gt; requirement &gt; standard.</p>
     * 
     * <strong>example:</strong>
     * <p>1000000000002</p>
     */
    @NameInMap("DependentPolicyId")
    public Long dependentPolicyId;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The number of check item entries displayed per page during paging in a paged query. Default value: <strong>50</strong>, which indicates that 50 check item entries are displayed per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the added classification setting.</p>
     * 
     * <strong>example:</strong>
     * <p>1000000000001</p>
     */
    @NameInMap("PolicyId")
    public Long policyId;

    /**
     * <p>The name of the added classification setting.</p>
     * 
     * <strong>example:</strong>
     * <p>testPolicyName</p>
     */
    @NameInMap("PolicyShowName")
    public String policyShowName;

    /**
     * <p>The policy type of the custom check item rule. Valid values:</p>
     * <ul>
     * <li><strong>STANDARD</strong>: standard.</li>
     * <li><strong>REQUIREMENT</strong>: requirement.</li>
     * <li><strong>SECTION</strong>: section.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>STANDARD</p>
     */
    @NameInMap("PolicyType")
    public String policyType;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The name of the associated policy category. This parameter is required when PolicyType is set to STANDARD. Valid values:</p>
     * <ul>
     * <li><strong>AISPM</strong>: AI security posture management (AI-SPM).</li>
     * <li><strong>IDENTITY_PERMISSION</strong>: identity and permission management (CIEM).</li>
     * <li><strong>RISK</strong>: security risk.</li>
     * <li><strong>COMPLIANCE</strong>: compliance risk.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>AISPM</p>
     */
    @NameInMap("Type")
    public String type;

    public static ListCheckPoliciesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCheckPoliciesRequest self = new ListCheckPoliciesRequest();
        return TeaModel.build(map, self);
    }

    public ListCheckPoliciesRequest setCheckTypes(java.util.List<String> checkTypes) {
        this.checkTypes = checkTypes;
        return this;
    }
    public java.util.List<String> getCheckTypes() {
        return this.checkTypes;
    }

    public ListCheckPoliciesRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListCheckPoliciesRequest setDependentPolicyId(Long dependentPolicyId) {
        this.dependentPolicyId = dependentPolicyId;
        return this;
    }
    public Long getDependentPolicyId() {
        return this.dependentPolicyId;
    }

    public ListCheckPoliciesRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListCheckPoliciesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListCheckPoliciesRequest setPolicyId(Long policyId) {
        this.policyId = policyId;
        return this;
    }
    public Long getPolicyId() {
        return this.policyId;
    }

    public ListCheckPoliciesRequest setPolicyShowName(String policyShowName) {
        this.policyShowName = policyShowName;
        return this;
    }
    public String getPolicyShowName() {
        return this.policyShowName;
    }

    public ListCheckPoliciesRequest setPolicyType(String policyType) {
        this.policyType = policyType;
        return this;
    }
    public String getPolicyType() {
        return this.policyType;
    }

    public ListCheckPoliciesRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListCheckPoliciesRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
