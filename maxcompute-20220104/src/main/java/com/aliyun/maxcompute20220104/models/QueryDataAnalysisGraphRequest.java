// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class QueryDataAnalysisGraphRequest extends TeaModel {
    /**
     * <p>The data source ID. The value must be 1 to 256 characters in length. This parameter is required for full graph queries. For incremental operations, only the global and datasources operations support this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>ds-01J5ZKQ8M7N2P4R6</p>
     */
    @NameInMap("datasourceId")
    public String datasourceId;

    /**
     * <p>The data source name filter. The value can be up to 500 characters in length. This parameter is used for the datasources operation.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales data source</p>
     */
    @NameInMap("datasourceName")
    public String datasourceName;

    /**
     * <p>The data source type filter. The value can be up to 128 characters in length. This parameter is used for the datasources operation.</p>
     * 
     * <strong>example:</strong>
     * <p>maxcompute</p>
     */
    @NameInMap("datasourceType")
    public String datasourceType;

    /**
     * <p>The expansion direction. Valid values: in (inbound edge), out (outbound edge, default value), up (upward), and down (downward). This parameter is used for the expandLayer operation.</p>
     * 
     * <strong>example:</strong>
     * <p>out</p>
     */
    @NameInMap("direction")
    public String direction;

    /**
     * <p>The business domain name. The value can be up to 500 characters in length. This parameter is required for the domain operation.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales domain</p>
     */
    @NameInMap("domain")
    public String domain;

    /**
     * <p>Specifies whether to return only the root nodes of the business domain. Valid values: true and false. The default value for full graph queries is false.</p>
     */
    @NameInMap("domainRootsOnly")
    public Boolean domainRootsOnly;

    /**
     * <p>The number of hops for subgraph expansion. Valid values: 1 to 3. Default value: 1. This parameter is used for the searchSubgraph operation.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("hops")
    public Integer hops;

    /**
     * <p>The node key. The value can be up to 2,000 characters in length. This parameter is required for the node, crossGraph, expandNode, and expandLayer operations.</p>
     * 
     * <strong>example:</strong>
     * <p>metadata/odps_project/sales_orders</p>
     */
    @NameInMap("key")
    public String key;

    /**
     * <p>The node label filter. The value must be 1 to 128 characters in length. This parameter is used for the expandNode operation.</p>
     * 
     * <strong>example:</strong>
     * <p>table</p>
     */
    @NameInMap("label")
    public String label;

    /**
     * <p>The maximum number of entries to return. Valid values: 1 to 2000. The limit varies by operation: the maximum value for the search operation is 100 (default value: 100), the maximum value for the searchSubgraph operation is 200 (default value: 100), the maximum value for the crossGraph operation is 500 (default value: 500), and the default value for the expandNode and expandLayer operations is 500.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("limit")
    public Integer limit;

    /**
     * <p>The match mode. Valid values: exact (exact match, default value) and fuzzy (fuzzy match). This parameter is used for the searchSubgraph operation.</p>
     * 
     * <strong>example:</strong>
     * <p>exact</p>
     */
    @NameInMap("matchMode")
    public String matchMode;

    /**
     * <p>The maximum number of edges to return. Valid values: 1 to 20000. The default value for full graph queries is 3000.</p>
     * 
     * <strong>example:</strong>
     * <p>3000</p>
     */
    @NameInMap("maxEdges")
    public Integer maxEdges;

    /**
     * <p>The maximum number of nodes to return. Valid values: 1 to 50000. The default value for full graph queries is 800. For the domain operation, the maximum value is 2000, and the default value is 1000.</p>
     * 
     * <strong>example:</strong>
     * <p>800</p>
     */
    @NameInMap("maxNodes")
    public Integer maxNodes;

    /**
     * <p>The maximum number of task root nodes. Valid values: 0 to 200. Default value: 40.</p>
     * 
     * <strong>example:</strong>
     * <p>40</p>
     */
    @NameInMap("maxTaskRoots")
    public Integer maxTaskRoots;

    /**
     * <p>The type of the incremental graph operation. Valid values: global (global graph), domain (business domain graph), expandNode (expand node), expandLayer (expand by layer), search (search node), searchSubgraph (search subgraph), node (node details), crossGraph (cross-graph association), edge (edge details), schema (graph schema), domains (business domain list), and datasources (data source directory). If this parameter is not specified, the request is processed as a full graph query.</p>
     * 
     * <strong>example:</strong>
     * <p>search</p>
     */
    @NameInMap("operation")
    public String operation;

    /**
     * <p>The page number. Valid values: 1 to 10000. Default value: 1. This parameter is used for the datasources operation.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("page")
    public Integer page;

    /**
     * <p>The search keyword. The value can be up to 500 characters in length. This parameter is required for the search and searchSubgraph operations.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales order</p>
     */
    @NameInMap("query")
    public String query;

    /**
     * <p>The relationship type. The value can be up to 128 characters in length. It must start with a letter and can contain letters, digits, and underscores. This parameter is required for the edge operation.</p>
     * 
     * <strong>example:</strong>
     * <p>REFERENCES</p>
     */
    @NameInMap("relationType")
    public String relationType;

    /**
     * <p>The search partition scope. Valid values: metadata (metadata), trace (trace), and knowledge (knowledge). You can specify up to three items. This parameter is used for the searchSubgraph operation. If this parameter is not specified, all partitions are used by default for the own view, and the metadata partition is used by default for the global view.</p>
     */
    @NameInMap("scope")
    public java.util.List<String> scope;

    /**
     * <p>The number of entries per page. Valid values: 1 to 1000. Default value: 100. This parameter is used for the datasources operation.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("size")
    public Integer size;

    /**
     * <p>Specifies whether to return only the skeleton graph. Valid values: true and false. The default value for full graph queries is false.</p>
     */
    @NameInMap("skeleton")
    public Boolean skeleton;

    /**
     * <p>The source node key of the edge. The value can be up to 2,000 characters in length. This parameter is required for the edge operation.</p>
     * 
     * <strong>example:</strong>
     * <p>metadata/odps_project/sales_orders</p>
     */
    @NameInMap("sourceKey")
    public String sourceKey;

    /**
     * <p>The target node key of the edge. The value can be up to 2,000 characters in length. This parameter is required for the edge operation.</p>
     * 
     * <strong>example:</strong>
     * <p>metadata/odps_project/customers</p>
     */
    @NameInMap("targetKey")
    public String targetKey;

    /**
     * <p>Specifies whether to return the task root nodes. Valid values: true and false. The default value for full graph queries is true.</p>
     */
    @NameInMap("taskRoots")
    public Boolean taskRoots;

    /**
     * <p>Specifies whether to enable usage filtering. Valid values: true and false. This parameter is used for the global operation.</p>
     */
    @NameInMap("usageFilter")
    public Boolean usageFilter;

    /**
     * <p>The visible scope of the graph. Valid values: global (global view, default value) and own (graph visible only to the current account).</p>
     * 
     * <strong>example:</strong>
     * <p>global</p>
     */
    @NameInMap("view")
    public String view;

    /**
     * <p>The partition filter. Valid values: metadata (metadata), trace (trace), and knowledge (knowledge). This parameter is used for the expandNode operation.</p>
     * 
     * <strong>example:</strong>
     * <p>metadata</p>
     */
    @NameInMap("zone")
    public String zone;

    /**
     * <p>The partition mode. Valid values: all (all partitions, default value), metadata (metadata), trace (trace), and knowledge (knowledge). This parameter is used for full graph queries and the global operation.</p>
     * 
     * <strong>example:</strong>
     * <p>all</p>
     */
    @NameInMap("zoneMode")
    public String zoneMode;

    public static QueryDataAnalysisGraphRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryDataAnalysisGraphRequest self = new QueryDataAnalysisGraphRequest();
        return TeaModel.build(map, self);
    }

    public QueryDataAnalysisGraphRequest setDatasourceId(String datasourceId) {
        this.datasourceId = datasourceId;
        return this;
    }
    public String getDatasourceId() {
        return this.datasourceId;
    }

    public QueryDataAnalysisGraphRequest setDatasourceName(String datasourceName) {
        this.datasourceName = datasourceName;
        return this;
    }
    public String getDatasourceName() {
        return this.datasourceName;
    }

    public QueryDataAnalysisGraphRequest setDatasourceType(String datasourceType) {
        this.datasourceType = datasourceType;
        return this;
    }
    public String getDatasourceType() {
        return this.datasourceType;
    }

    public QueryDataAnalysisGraphRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public QueryDataAnalysisGraphRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public QueryDataAnalysisGraphRequest setDomainRootsOnly(Boolean domainRootsOnly) {
        this.domainRootsOnly = domainRootsOnly;
        return this;
    }
    public Boolean getDomainRootsOnly() {
        return this.domainRootsOnly;
    }

    public QueryDataAnalysisGraphRequest setHops(Integer hops) {
        this.hops = hops;
        return this;
    }
    public Integer getHops() {
        return this.hops;
    }

    public QueryDataAnalysisGraphRequest setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public QueryDataAnalysisGraphRequest setLabel(String label) {
        this.label = label;
        return this;
    }
    public String getLabel() {
        return this.label;
    }

    public QueryDataAnalysisGraphRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public QueryDataAnalysisGraphRequest setMatchMode(String matchMode) {
        this.matchMode = matchMode;
        return this;
    }
    public String getMatchMode() {
        return this.matchMode;
    }

    public QueryDataAnalysisGraphRequest setMaxEdges(Integer maxEdges) {
        this.maxEdges = maxEdges;
        return this;
    }
    public Integer getMaxEdges() {
        return this.maxEdges;
    }

    public QueryDataAnalysisGraphRequest setMaxNodes(Integer maxNodes) {
        this.maxNodes = maxNodes;
        return this;
    }
    public Integer getMaxNodes() {
        return this.maxNodes;
    }

    public QueryDataAnalysisGraphRequest setMaxTaskRoots(Integer maxTaskRoots) {
        this.maxTaskRoots = maxTaskRoots;
        return this;
    }
    public Integer getMaxTaskRoots() {
        return this.maxTaskRoots;
    }

    public QueryDataAnalysisGraphRequest setOperation(String operation) {
        this.operation = operation;
        return this;
    }
    public String getOperation() {
        return this.operation;
    }

    public QueryDataAnalysisGraphRequest setPage(Integer page) {
        this.page = page;
        return this;
    }
    public Integer getPage() {
        return this.page;
    }

    public QueryDataAnalysisGraphRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public QueryDataAnalysisGraphRequest setRelationType(String relationType) {
        this.relationType = relationType;
        return this;
    }
    public String getRelationType() {
        return this.relationType;
    }

    public QueryDataAnalysisGraphRequest setScope(java.util.List<String> scope) {
        this.scope = scope;
        return this;
    }
    public java.util.List<String> getScope() {
        return this.scope;
    }

    public QueryDataAnalysisGraphRequest setSize(Integer size) {
        this.size = size;
        return this;
    }
    public Integer getSize() {
        return this.size;
    }

    public QueryDataAnalysisGraphRequest setSkeleton(Boolean skeleton) {
        this.skeleton = skeleton;
        return this;
    }
    public Boolean getSkeleton() {
        return this.skeleton;
    }

    public QueryDataAnalysisGraphRequest setSourceKey(String sourceKey) {
        this.sourceKey = sourceKey;
        return this;
    }
    public String getSourceKey() {
        return this.sourceKey;
    }

    public QueryDataAnalysisGraphRequest setTargetKey(String targetKey) {
        this.targetKey = targetKey;
        return this;
    }
    public String getTargetKey() {
        return this.targetKey;
    }

    public QueryDataAnalysisGraphRequest setTaskRoots(Boolean taskRoots) {
        this.taskRoots = taskRoots;
        return this;
    }
    public Boolean getTaskRoots() {
        return this.taskRoots;
    }

    public QueryDataAnalysisGraphRequest setUsageFilter(Boolean usageFilter) {
        this.usageFilter = usageFilter;
        return this;
    }
    public Boolean getUsageFilter() {
        return this.usageFilter;
    }

    public QueryDataAnalysisGraphRequest setView(String view) {
        this.view = view;
        return this;
    }
    public String getView() {
        return this.view;
    }

    public QueryDataAnalysisGraphRequest setZone(String zone) {
        this.zone = zone;
        return this;
    }
    public String getZone() {
        return this.zone;
    }

    public QueryDataAnalysisGraphRequest setZoneMode(String zoneMode) {
        this.zoneMode = zoneMode;
        return this;
    }
    public String getZoneMode() {
        return this.zoneMode;
    }

}
