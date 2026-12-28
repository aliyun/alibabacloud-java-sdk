// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageBuildRiskListRequest extends TeaModel {
    /**
     * <p>The <strong>rule name</strong> or <strong>category name</strong> of the build risk. You can call the <a href="~~~~">DescribeImageBuildRiskList</a> operation to obtain the value. This parameter is optional.</p>
     * <ul>
     * <li>If <strong>CriteriaType</strong> is set to <strong>RiskKeyName</strong>, the value is the <strong>rule name</strong> of the build risk.</li>
     * <li>If <strong>CriteriaType</strong> is set to <strong>RiskClassName</strong>, the value is the <strong>category name</strong> of the build risk.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>no_user</p>
     */
    @NameInMap("Criteria")
    public String criteria;

    /**
     * <p>The query type of the build risk. Valid values:</p>
     * <ul>
     * <li><strong>RiskKeyName</strong>: the rule name of the build risk.</li>
     * <li><strong>RiskClassName</strong>: the category name of the build risk.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RiskKeyName</p>
     */
    @NameInMap("CriteriaType")
    public String criteriaType;

    /**
     * <p>The page number of the current page for paging in a paged query. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The maximum number of entries to return on each page for paging in a paged query. Default value: 20. If this parameter is left empty, 20 entries are returned by default.</p>
     * <blockquote>
     * <p>Do not leave this parameter empty.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The risk level. Valid values:</p>
     * <ul>
     * <li><p><strong>high</strong>: high risk</p>
     * </li>
     * <li><p><strong>medium</strong>: medium risk</p>
     * </li>
     * <li><p><strong>low</strong>: low risk</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>medium</p>
     */
    @NameInMap("RiskLevel")
    public String riskLevel;

    public static DescribeImageBuildRiskListRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageBuildRiskListRequest self = new DescribeImageBuildRiskListRequest();
        return TeaModel.build(map, self);
    }

    public DescribeImageBuildRiskListRequest setCriteria(String criteria) {
        this.criteria = criteria;
        return this;
    }
    public String getCriteria() {
        return this.criteria;
    }

    public DescribeImageBuildRiskListRequest setCriteriaType(String criteriaType) {
        this.criteriaType = criteriaType;
        return this;
    }
    public String getCriteriaType() {
        return this.criteriaType;
    }

    public DescribeImageBuildRiskListRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public DescribeImageBuildRiskListRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public DescribeImageBuildRiskListRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeImageBuildRiskListRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DescribeImageBuildRiskListRequest setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
        return this;
    }
    public String getRiskLevel() {
        return this.riskLevel;
    }

}
