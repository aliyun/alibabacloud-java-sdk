// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectFeaturesResponseBody extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ListTestObjectFeaturesResponseBodyData data;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListTestObjectFeaturesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectFeaturesResponseBody self = new ListTestObjectFeaturesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTestObjectFeaturesResponseBody setData(ListTestObjectFeaturesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListTestObjectFeaturesResponseBodyData getData() {
        return this.data;
    }

    public ListTestObjectFeaturesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis extends TeaModel {
        @NameInMap("AccessConfigKey")
        public String accessConfigKey;

        @NameInMap("ConfigId")
        public String configId;

        @NameInMap("DocumentedOnly")
        public Boolean documentedOnly;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Method")
        public String method;

        @NameInMap("OperationId")
        public String operationId;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>对象下活动测试目标 UUID。</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        public static ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis self = new ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis();
            return TeaModel.build(map, self);
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis setAccessConfigKey(String accessConfigKey) {
            this.accessConfigKey = accessConfigKey;
            return this;
        }
        public String getAccessConfigKey() {
            return this.accessConfigKey;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis setConfigId(String configId) {
            this.configId = configId;
            return this;
        }
        public String getConfigId() {
            return this.configId;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis setDocumentedOnly(Boolean documentedOnly) {
            this.documentedOnly = documentedOnly;
            return this;
        }
        public Boolean getDocumentedOnly() {
            return this.documentedOnly;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

    }

    public static class ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations extends TeaModel {
        @NameInMap("AccessConfigKey")
        public String accessConfigKey;

        @NameInMap("ConfigId")
        public String configId;

        @NameInMap("DocumentedOnly")
        public Boolean documentedOnly;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Method")
        public String method;

        @NameInMap("OperationId")
        public String operationId;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>对象下活动测试目标 UUID。</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        public static ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations self = new ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations();
            return TeaModel.build(map, self);
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations setAccessConfigKey(String accessConfigKey) {
            this.accessConfigKey = accessConfigKey;
            return this;
        }
        public String getAccessConfigKey() {
            return this.accessConfigKey;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations setConfigId(String configId) {
            this.configId = configId;
            return this;
        }
        public String getConfigId() {
            return this.configId;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations setDocumentedOnly(Boolean documentedOnly) {
            this.documentedOnly = documentedOnly;
            return this;
        }
        public Boolean getDocumentedOnly() {
            return this.documentedOnly;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

    }

    public static class ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios extends TeaModel {
        @NameInMap("Constraints")
        public java.util.List<String> constraints;

        @NameInMap("Expected")
        public String expected;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Name")
        public String name;

        @NameInMap("Operations")
        public java.util.List<ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations> operations;

        @NameInMap("RequiredAssertions")
        public java.util.List<String> requiredAssertions;

        public static ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios self = new ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios();
            return TeaModel.build(map, self);
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios setConstraints(java.util.List<String> constraints) {
            this.constraints = constraints;
            return this;
        }
        public java.util.List<String> getConstraints() {
            return this.constraints;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios setExpected(String expected) {
            this.expected = expected;
            return this;
        }
        public String getExpected() {
            return this.expected;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios setOperations(java.util.List<ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations> operations) {
            this.operations = operations;
            return this;
        }
        public java.util.List<ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenariosOperations> getOperations() {
            return this.operations;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios setRequiredAssertions(java.util.List<String> requiredAssertions) {
            this.requiredAssertions = requiredAssertions;
            return this;
        }
        public java.util.List<String> getRequiredAssertions() {
            return this.requiredAssertions;
        }

    }

    public static class ListTestObjectFeaturesResponseBodyDataItemsTargetScope extends TeaModel {
        @NameInMap("Apis")
        public java.util.List<ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis> apis;

        @NameInMap("ConfigIds")
        public java.util.List<String> configIds;

        @NameInMap("Scenarios")
        public java.util.List<ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios> scenarios;

        @NameInMap("TargetIds")
        public java.util.List<String> targetIds;

        public static ListTestObjectFeaturesResponseBodyDataItemsTargetScope build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectFeaturesResponseBodyDataItemsTargetScope self = new ListTestObjectFeaturesResponseBodyDataItemsTargetScope();
            return TeaModel.build(map, self);
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScope setApis(java.util.List<ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis> apis) {
            this.apis = apis;
            return this;
        }
        public java.util.List<ListTestObjectFeaturesResponseBodyDataItemsTargetScopeApis> getApis() {
            return this.apis;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScope setConfigIds(java.util.List<String> configIds) {
            this.configIds = configIds;
            return this;
        }
        public java.util.List<String> getConfigIds() {
            return this.configIds;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScope setScenarios(java.util.List<ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios> scenarios) {
            this.scenarios = scenarios;
            return this;
        }
        public java.util.List<ListTestObjectFeaturesResponseBodyDataItemsTargetScopeScenarios> getScenarios() {
            return this.scenarios;
        }

        public ListTestObjectFeaturesResponseBodyDataItemsTargetScope setTargetIds(java.util.List<String> targetIds) {
            this.targetIds = targetIds;
            return this;
        }
        public java.util.List<String> getTargetIds() {
            return this.targetIds;
        }

    }

    public static class ListTestObjectFeaturesResponseBodyDataItems extends TeaModel {
        @NameInMap("Description")
        public String description;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>功能目录中的模块 UUID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ModuleId")
        public String moduleId;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Position")
        public Long position;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>当前对象目标类型下的功能适用范围。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("TargetScope")
        public ListTestObjectFeaturesResponseBodyDataItemsTargetScope targetScope;

        public static ListTestObjectFeaturesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectFeaturesResponseBodyDataItems self = new ListTestObjectFeaturesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListTestObjectFeaturesResponseBodyDataItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListTestObjectFeaturesResponseBodyDataItems setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListTestObjectFeaturesResponseBodyDataItems setModuleId(String moduleId) {
            this.moduleId = moduleId;
            return this;
        }
        public String getModuleId() {
            return this.moduleId;
        }

        public ListTestObjectFeaturesResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListTestObjectFeaturesResponseBodyDataItems setPosition(Long position) {
            this.position = position;
            return this;
        }
        public Long getPosition() {
            return this.position;
        }

        public ListTestObjectFeaturesResponseBodyDataItems setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public ListTestObjectFeaturesResponseBodyDataItems setTargetScope(ListTestObjectFeaturesResponseBodyDataItemsTargetScope targetScope) {
            this.targetScope = targetScope;
            return this;
        }
        public ListTestObjectFeaturesResponseBodyDataItemsTargetScope getTargetScope() {
            return this.targetScope;
        }

    }

    public static class ListTestObjectFeaturesResponseBodyDataModules extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Name")
        public String name;

        @NameInMap("ParentModuleId")
        public String parentModuleId;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Position")
        public Long position;

        public static ListTestObjectFeaturesResponseBodyDataModules build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectFeaturesResponseBodyDataModules self = new ListTestObjectFeaturesResponseBodyDataModules();
            return TeaModel.build(map, self);
        }

        public ListTestObjectFeaturesResponseBodyDataModules setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListTestObjectFeaturesResponseBodyDataModules setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListTestObjectFeaturesResponseBodyDataModules setParentModuleId(String parentModuleId) {
            this.parentModuleId = parentModuleId;
            return this;
        }
        public String getParentModuleId() {
            return this.parentModuleId;
        }

        public ListTestObjectFeaturesResponseBodyDataModules setPosition(Long position) {
            this.position = position;
            return this;
        }
        public Long getPosition() {
            return this.position;
        }

    }

    public static class ListTestObjectFeaturesResponseBodyData extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("CatalogRevision")
        public Long catalogRevision;

        /**
         * <p>missing 表示对象尚无地图。current、stale、invalidated 表示已有地图的来源状态；empty、rebuild_required、unknown 分别表示空地图、需要重建、无法核验。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("FeatureMapStatus")
        public String featureMapStatus;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListTestObjectFeaturesResponseBodyDataItems> items;

        /**
         * <p>本页最多返回的条数，默认 20。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Modules")
        public java.util.List<ListTestObjectFeaturesResponseBodyDataModules> modules;

        /**
         * <p>同一 Action 和筛选条件下上一页返回的游标。</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        public static ListTestObjectFeaturesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectFeaturesResponseBodyData self = new ListTestObjectFeaturesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTestObjectFeaturesResponseBodyData setCatalogRevision(Long catalogRevision) {
            this.catalogRevision = catalogRevision;
            return this;
        }
        public Long getCatalogRevision() {
            return this.catalogRevision;
        }

        public ListTestObjectFeaturesResponseBodyData setFeatureMapStatus(String featureMapStatus) {
            this.featureMapStatus = featureMapStatus;
            return this;
        }
        public String getFeatureMapStatus() {
            return this.featureMapStatus;
        }

        public ListTestObjectFeaturesResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListTestObjectFeaturesResponseBodyData setItems(java.util.List<ListTestObjectFeaturesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListTestObjectFeaturesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListTestObjectFeaturesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListTestObjectFeaturesResponseBodyData setModules(java.util.List<ListTestObjectFeaturesResponseBodyDataModules> modules) {
            this.modules = modules;
            return this;
        }
        public java.util.List<ListTestObjectFeaturesResponseBodyDataModules> getModules() {
            return this.modules;
        }

        public ListTestObjectFeaturesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
