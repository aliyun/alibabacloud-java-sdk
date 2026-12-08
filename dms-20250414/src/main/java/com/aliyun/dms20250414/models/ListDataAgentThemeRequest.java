// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class ListDataAgentThemeRequest extends TeaModel {
    /**
     * <p>The common scenarios, such as report or infographic.</p>
     * 
     * <strong>example:</strong>
     * <p>report</p>
     */
    @NameInMap("Category")
    public String category;

    /**
     * <p><strong>[Not supported]</strong> The page size. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p><strong>[Not supported]</strong> The pagination token for the next query. Valid values:</p>
     * <ul>
     * <li>If <strong>NextToken</strong> is empty, no subsequent query is available.</li>
     * <li>If <strong>NextToken</strong> returns a value, the value is the token used to start the next query.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>f056501ada12****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The page size.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The source. Valid values: system, custom, and derived.</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("ThemeFrom")
    public String themeFrom;

    /**
     * <p>The theme stage. Valid values: design (design.md only) and template (complete and renderable).</p>
     * 
     * <strong>example:</strong>
     * <p>template</p>
     */
    @NameInMap("ThemeType")
    public String themeType;

    /**
     * <p>The workspace context. If this parameter is left empty or set to personal, the personal workspace is queried. To query a specific collaborative workspace, specify its ID.</p>
     * 
     * <strong>example:</strong>
     * <p>99fad*******6c0l4nlacu</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListDataAgentThemeRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDataAgentThemeRequest self = new ListDataAgentThemeRequest();
        return TeaModel.build(map, self);
    }

    public ListDataAgentThemeRequest setCategory(String category) {
        this.category = category;
        return this;
    }
    public String getCategory() {
        return this.category;
    }

    public ListDataAgentThemeRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDataAgentThemeRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDataAgentThemeRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListDataAgentThemeRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListDataAgentThemeRequest setThemeFrom(String themeFrom) {
        this.themeFrom = themeFrom;
        return this;
    }
    public String getThemeFrom() {
        return this.themeFrom;
    }

    public ListDataAgentThemeRequest setThemeType(String themeType) {
        this.themeType = themeType;
        return this;
    }
    public String getThemeType() {
        return this.themeType;
    }

    public ListDataAgentThemeRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
