// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class ListNacosSkillsRequest extends TeaModel {
    /**
     * <p>The ID of the Nacos instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mse-cn-0d9example</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>An optional pagination parameter that specifies the maximum number of records expected to be returned for a single request. The existing page-based pagination still uses PageNo and PageSize.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The ID of the namespace in the target Nacos instance. To specify the default namespace, explicitly pass public.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>550e8400-e29b-41d4-a716-446655440000</p>
     */
    @NameInMap("NamespaceId")
    public String namespaceId;

    /**
     * <p>An optional pagination parameter. Use the NextToken returned in the response to query subsequent data. You do not need to specify this parameter if you do not use cursor-based pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>next-page-token</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The field used for sorting. Valid values: download_count. Default value: gmt_modified.</p>
     * 
     * <strong>example:</strong>
     * <p>download_count</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    /**
     * <p>Filters skills by owner.</p>
     * 
     * <strong>example:</strong>
     * <p>user123</p>
     */
    @NameInMap("Owner")
    public String owner;

    /**
     * <p>The page number. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNo")
    public Integer pageNo;

    /**
     * <p>The number of entries per page. Default value: 10. Maximum value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>Filters skills by visibility. Valid values: PUBLIC and PRIVATE.</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLIC</p>
     */
    @NameInMap("Scope")
    public String scope;

    /**
     * <p>The search mode. Valid values: accurate (exact match) and blur (fuzzy match).</p>
     * 
     * <strong>example:</strong>
     * <p>blur</p>
     */
    @NameInMap("Search")
    public String search;

    /**
     * <p>The keyword used for filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>customer</p>
     */
    @NameInMap("SkillName")
    public String skillName;

    public static ListNacosSkillsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListNacosSkillsRequest self = new ListNacosSkillsRequest();
        return TeaModel.build(map, self);
    }

    public ListNacosSkillsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListNacosSkillsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListNacosSkillsRequest setNamespaceId(String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }
    public String getNamespaceId() {
        return this.namespaceId;
    }

    public ListNacosSkillsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListNacosSkillsRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public ListNacosSkillsRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public ListNacosSkillsRequest setPageNo(Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }
    public Integer getPageNo() {
        return this.pageNo;
    }

    public ListNacosSkillsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListNacosSkillsRequest setScope(String scope) {
        this.scope = scope;
        return this;
    }
    public String getScope() {
        return this.scope;
    }

    public ListNacosSkillsRequest setSearch(String search) {
        this.search = search;
        return this;
    }
    public String getSearch() {
        return this.search;
    }

    public ListNacosSkillsRequest setSkillName(String skillName) {
        this.skillName = skillName;
        return this;
    }
    public String getSkillName() {
        return this.skillName;
    }

}
