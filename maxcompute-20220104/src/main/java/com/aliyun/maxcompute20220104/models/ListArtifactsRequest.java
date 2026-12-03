// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListArtifactsRequest extends TeaModel {
    /**
     * <p>The archive filter condition for managed dashboards. This parameter requires <code>managedOnly=true</code>. Set this parameter to <code>true</code> to query archived dashboards, or <code>false</code> to query unarchived dashboards. If you omit this parameter, dashboards in both states are returned.</p>
     */
    @NameInMap("archived")
    public Boolean archived;

    /**
     * <p>Filters the results by conversation ID. Only artifacts generated in the specified conversation are returned. If you leave this parameter empty, all artifacts for the current account are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
     */
    @NameInMap("conversationId")
    public String conversationId;

    /**
     * <p>Specifies whether to return only managed dashboards. Default value: <code>false</code>. If you set this parameter to <code>true</code>, you can use the <code>archived</code> parameter to filter dashboards by archive status.</p>
     */
    @NameInMap("managedOnly")
    public Boolean managedOnly;

    /**
     * <p>The maximum number of artifacts to return in the current request. Valid values: 1 to 200. Default value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Leave this parameter empty for the first query. For subsequent queries, pass the nextToken value returned in the previous response. If the returned nextToken is empty, no more data is available.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjUwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Queries records whose artifact titles contain the specified text. The text can be up to 200 characters in length. When you paginate through the results, use the same filter conditions as the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>Order dashboard</p>
     */
    @NameInMap("search")
    public String search;

    /**
     * <p>Filters the results by artifact type. Valid values: dataset, table, chart, dashboard, report, sql, python, maxframe, and udf. If you leave this parameter empty, artifacts of all types are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>report</p>
     */
    @NameInMap("type")
    public String type;

    public static ListArtifactsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListArtifactsRequest self = new ListArtifactsRequest();
        return TeaModel.build(map, self);
    }

    public ListArtifactsRequest setArchived(Boolean archived) {
        this.archived = archived;
        return this;
    }
    public Boolean getArchived() {
        return this.archived;
    }

    public ListArtifactsRequest setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public ListArtifactsRequest setManagedOnly(Boolean managedOnly) {
        this.managedOnly = managedOnly;
        return this;
    }
    public Boolean getManagedOnly() {
        return this.managedOnly;
    }

    public ListArtifactsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListArtifactsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListArtifactsRequest setSearch(String search) {
        this.search = search;
        return this;
    }
    public String getSearch() {
        return this.search;
    }

    public ListArtifactsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
