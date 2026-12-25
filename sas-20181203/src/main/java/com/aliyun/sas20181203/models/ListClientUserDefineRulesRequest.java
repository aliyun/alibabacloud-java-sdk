// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListClientUserDefineRulesRequest extends TeaModel {
    /**
     * <p>The number of the page to return.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>The name of the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>Rule****</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The number of entries to return on each page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The rule category. process indicates process rules, and network indicates network rules. If this parameter is not specified, all categories are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>network</p>
     */
    @NameInMap("RuleCategory")
    public String ruleCategory;

    /**
     * <p>The list of rule types.</p>
     */
    @NameInMap("Type")
    public java.util.List<Integer> type;

    public static ListClientUserDefineRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListClientUserDefineRulesRequest self = new ListClientUserDefineRulesRequest();
        return TeaModel.build(map, self);
    }

    public ListClientUserDefineRulesRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListClientUserDefineRulesRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListClientUserDefineRulesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListClientUserDefineRulesRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListClientUserDefineRulesRequest setRuleCategory(String ruleCategory) {
        this.ruleCategory = ruleCategory;
        return this;
    }
    public String getRuleCategory() {
        return this.ruleCategory;
    }

    public ListClientUserDefineRulesRequest setType(java.util.List<Integer> type) {
        this.type = type;
        return this;
    }
    public java.util.List<Integer> getType() {
        return this.type;
    }

}
