// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListContextModelsRequest extends TeaModel {
    /**
     * <p>The keyword used for fuzzy filtering. This parameter matches the name, display name, and description.</p>
     * 
     * <strong>example:</strong>
     * <p>order</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The keyword used for fuzzy filtering by name. This parameter matches only the name and does not match the description. It can be combined with the keyword parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>order</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The page number. The value starts from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("page")
    public Long page;

    /**
     * <p>Queries by reference relationship. Only ContextModel resources that reference the specified project in <code>sources</code> are returned. This parameter is used to check which ContextModel resources reference a specific project. <strong>The value must be the full project name and is processed by exact match without fuzzy matching.</strong> For example, if you specify <code>order-prod</code>, models that only reference <code>order-prod-canary</code> are not returned. The value must be a valid project name. Otherwise, a 400 error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou-app-logs</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The number of ContextModel resources to return on each page. Valid values: 1 to 1000.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("size")
    public Long size;

    public static ListContextModelsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListContextModelsRequest self = new ListContextModelsRequest();
        return TeaModel.build(map, self);
    }

    public ListContextModelsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListContextModelsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListContextModelsRequest setPage(Long page) {
        this.page = page;
        return this;
    }
    public Long getPage() {
        return this.page;
    }

    public ListContextModelsRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public ListContextModelsRequest setSize(Long size) {
        this.size = size;
        return this;
    }
    public Long getSize() {
        return this.size;
    }

}
