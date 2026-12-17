// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListWorkspaceAddonReleasesResponseBody extends TeaModel {
    /**
     * <p>The pagination token for the next page. An empty value indicates that no more pages are available. The example shows only the format. Do not construct the value.</p>
     * 
     * <strong>example:</strong>
     * <p>MDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDAwMDowLjE2NS4w</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The add-on releases on the current page. To query the next page, use the nextToken value in the response.</p>
     */
    @NameInMap("releases")
    public java.util.List<ListWorkspaceAddonReleasesResponseBodyReleases> releases;

    /**
     * <p>The unique identifier of the request, which is used to locate server-side requests and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of releases that meet the query conditions, including those on subsequent pages that have not been returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListWorkspaceAddonReleasesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceAddonReleasesResponseBody self = new ListWorkspaceAddonReleasesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceAddonReleasesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListWorkspaceAddonReleasesResponseBody setReleases(java.util.List<ListWorkspaceAddonReleasesResponseBodyReleases> releases) {
        this.releases = releases;
        return this;
    }
    public java.util.List<ListWorkspaceAddonReleasesResponseBodyReleases> getReleases() {
        return this.releases;
    }

    public ListWorkspaceAddonReleasesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListWorkspaceAddonReleasesResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListWorkspaceAddonReleasesResponseBodyReleasesEntityQueries extends TeaModel {
        /**
         * <p>The cloud service entity type corresponding to this query, which is the same as the entity type bound to the add-on in the current environment.</p>
         * 
         * <strong>example:</strong>
         * <p>acs.ecs.instance</p>
         */
        @NameInMap("entityType")
        public String entityType;

        /**
         * <p>The Search Processing Language (SPL) query for this entity type. Filter conditions are retained in this statement.</p>
         * 
         * <strong>example:</strong>
         * <p>.entity with(type=&quot;acs.ecs.instance&quot;)</p>
         */
        @NameInMap("spl")
        public String spl;

        public static ListWorkspaceAddonReleasesResponseBodyReleasesEntityQueries build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceAddonReleasesResponseBodyReleasesEntityQueries self = new ListWorkspaceAddonReleasesResponseBodyReleasesEntityQueries();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesEntityQueries setEntityType(String entityType) {
            this.entityType = entityType;
            return this;
        }
        public String getEntityType() {
            return this.entityType;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesEntityQueries setSpl(String spl) {
            this.spl = spl;
            return this;
        }
        public String getSpl() {
            return this.spl;
        }

    }

    public static class ListWorkspaceAddonReleasesResponseBodyReleasesStoragesMetadata extends TeaModel {
        /**
         * <p>The name of the storage resource.</p>
         * 
         * <strong>example:</strong>
         * <p>storage-prometheus</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The namespace of the storage resource.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("namespace")
        public String namespace;

        public static ListWorkspaceAddonReleasesResponseBodyReleasesStoragesMetadata build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceAddonReleasesResponseBodyReleasesStoragesMetadata self = new ListWorkspaceAddonReleasesResponseBodyReleasesStoragesMetadata();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesMetadata setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesMetadata setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

    }

    public static class ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec extends TeaModel {
        /**
         * <p>The entity ID when narrowed down to a single entity. This field is empty if no entity is specified.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1example</p>
         */
        @NameInMap("entityId")
        public String entityId;

        /**
         * <p>The specified storage instance. For the Prometheus type, this is the Prometheus instance ID. For the log type, this is the LogStore name.</p>
         * 
         * <strong>example:</strong>
         * <p>prom-0123456789abcdef</p>
         */
        @NameInMap("instance")
        public String instance;

        /**
         * <p>The display name of the storage instance.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace-prometheus</p>
         */
        @NameInMap("instanceName")
        public String instanceName;

        /**
         * <p>The project to which the logs or metrics belong.</p>
         * 
         * <strong>example:</strong>
         * <p>cms-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The region where the storage instance resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The sharing scope of the storage. Valid values: Environment, Region, Workspace, and Custom. Policy and Environment are both shared at the environment level.</p>
         * 
         * <strong>example:</strong>
         * <p>Workspace</p>
         */
        @NameInMap("shareScope")
        public String shareScope;

        /**
         * <p>The storage type. Common values include Prometheus, LogStore, TraceStore, EventStore, EntityStore, ApmStore, and PrometheusCluster.</p>
         * 
         * <strong>example:</strong>
         * <p>Prometheus</p>
         */
        @NameInMap("storageType")
        public String storageType;

        /**
         * <p>The ID of the Alibaba Cloud account to which the storage belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>The name of the workspace to which the storage belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec self = new ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec setEntityId(String entityId) {
            this.entityId = entityId;
            return this;
        }
        public String getEntityId() {
            return this.entityId;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec setInstance(String instance) {
            this.instance = instance;
            return this;
        }
        public String getInstance() {
            return this.instance;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec setShareScope(String shareScope) {
            this.shareScope = shareScope;
            return this;
        }
        public String getShareScope() {
            return this.shareScope;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

    public static class ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus extends TeaModel {
        /**
         * <p>The actual storage instance ID. For the Prometheus type, this is the Prometheus instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>prom-0123456789abcdef</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The public network access endpoint of the storage instance.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cn-hangzhou.arms.aliyuncs.com">https://cn-hangzhou.arms.aliyuncs.com</a></p>
         */
        @NameInMap("interURL")
        public String interURL;

        /**
         * <p>The internal network access endpoint of the storage instance.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cn-hangzhou-intranet.arms.aliyuncs.com">https://cn-hangzhou-intranet.arms.aliyuncs.com</a></p>
         */
        @NameInMap("intraURL")
        public String intraURL;

        /**
         * <p>The name of the storage status record.</p>
         * 
         * <strong>example:</strong>
         * <p>storage-prometheus</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The actual project to which data is written.</p>
         * 
         * <strong>example:</strong>
         * <p>cms-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The name of the Prometheus metric store. This field is empty for non-Prometheus storage.</p>
         * 
         * <strong>example:</strong>
         * <p>metricstore-example</p>
         */
        @NameInMap("promMetricStore")
        public String promMetricStore;

        /**
         * <p>The region where the actual storage instance resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The actual storage type, which uses the same set of values as spec.storageType.</p>
         * 
         * <strong>example:</strong>
         * <p>Prometheus</p>
         */
        @NameInMap("storageType")
        public String storageType;

        /**
         * <p>The name of the workspace to which the actual storage belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus self = new ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus setInterURL(String interURL) {
            this.interURL = interURL;
            return this;
        }
        public String getInterURL() {
            return this.interURL;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus setIntraURL(String intraURL) {
            this.intraURL = intraURL;
            return this;
        }
        public String getIntraURL() {
            return this.intraURL;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus setPromMetricStore(String promMetricStore) {
            this.promMetricStore = promMetricStore;
            return this;
        }
        public String getPromMetricStore() {
            return this.promMetricStore;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus setStorageType(String storageType) {
            this.storageType = storageType;
            return this;
        }
        public String getStorageType() {
            return this.storageType;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

    public static class ListWorkspaceAddonReleasesResponseBodyReleasesStorages extends TeaModel {
        /**
         * <p>The API version of the storage resource.</p>
         * 
         * <strong>example:</strong>
         * <p>o11y.aliyun.dev/v1alpha1</p>
         */
        @NameInMap("apiVersion")
        public String apiVersion;

        /**
         * <p>The kind of the storage resource. The value is fixed as StorageRequirement.</p>
         * 
         * <strong>example:</strong>
         * <p>StorageRequirement</p>
         */
        @NameInMap("kind")
        public String kind;

        /**
         * <p>The name and namespace of the storage resource.</p>
         */
        @NameInMap("metadata")
        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesMetadata metadata;

        /**
         * <p>The expected storage type, sharing scope, region, and instance.</p>
         */
        @NameInMap("spec")
        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec spec;

        /**
         * <p>The actual status of the storage instance, including the instance ID, project, and access endpoints.</p>
         */
        @NameInMap("status")
        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus status;

        public static ListWorkspaceAddonReleasesResponseBodyReleasesStorages build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceAddonReleasesResponseBodyReleasesStorages self = new ListWorkspaceAddonReleasesResponseBodyReleasesStorages();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStorages setApiVersion(String apiVersion) {
            this.apiVersion = apiVersion;
            return this;
        }
        public String getApiVersion() {
            return this.apiVersion;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStorages setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStorages setMetadata(ListWorkspaceAddonReleasesResponseBodyReleasesStoragesMetadata metadata) {
            this.metadata = metadata;
            return this;
        }
        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesMetadata getMetadata() {
            return this.metadata;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStorages setSpec(ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec spec) {
            this.spec = spec;
            return this;
        }
        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesSpec getSpec() {
            return this.spec;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleasesStorages setStatus(ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus status) {
            this.status = status;
            return this;
        }
        public ListWorkspaceAddonReleasesResponseBodyReleasesStoragesStatus getStatus() {
            return this.status;
        }

    }

    public static class ListWorkspaceAddonReleasesResponseBodyReleases extends TeaModel {
        /**
         * <p>The name of the add-on installed by this release.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud-acs-ecs-monitor</p>
         */
        @NameInMap("addonName")
        public String addonName;

        /**
         * <p>The ID of the entity group used by this release to deliver data. The primary release and sub-releases installed in the same batch share this entity group.</p>
         * 
         * <strong>example:</strong>
         * <p>eg-c61103c012345678</p>
         */
        @NameInMap("entityGroupId")
        public String entityGroupId;

        /**
         * <p>The statements used to query the workspace EntityStore and retrieve connected entities. Only queries that match the entity type bound to the add-on in the current environment are retained. This field is empty if no type is bound or the group does not contain this type.</p>
         */
        @NameInMap("entityQueries")
        public java.util.List<ListWorkspaceAddonReleasesResponseBodyReleasesEntityQueries> entityQueries;

        /**
         * <p>The environment type to which this release belongs, which is the same as the envType in the request.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud</p>
         */
        @NameInMap("envType")
        public String envType;

        /**
         * <p>The ID of the integration policy used to install this release.</p>
         * 
         * <strong>example:</strong>
         * <p>env-0123456789abcdef</p>
         */
        @NameInMap("policyId")
        public String policyId;

        /**
         * <p>The region where the release resides, which is the same as the endpoint region of this request.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The unique identifier of the add-on release.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4-e5f6-7890-abcd-ef1234567890</p>
         */
        @NameInMap("releaseId")
        public String releaseId;

        /**
         * <p>The name of the add-on release.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud-acs-ecs-monitor</p>
         */
        @NameInMap("releaseName")
        public String releaseName;

        /**
         * <p>The installation result. Ready indicates that the release is ready. NotReady indicates that the release is not ready.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The storage instances associated with this release.</p>
         */
        @NameInMap("storages")
        public java.util.List<ListWorkspaceAddonReleasesResponseBodyReleasesStorages> storages;

        /**
         * <p>The name of the workspace to which this release belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static ListWorkspaceAddonReleasesResponseBodyReleases build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceAddonReleasesResponseBodyReleases self = new ListWorkspaceAddonReleasesResponseBodyReleases();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setAddonName(String addonName) {
            this.addonName = addonName;
            return this;
        }
        public String getAddonName() {
            return this.addonName;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setEntityGroupId(String entityGroupId) {
            this.entityGroupId = entityGroupId;
            return this;
        }
        public String getEntityGroupId() {
            return this.entityGroupId;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setEntityQueries(java.util.List<ListWorkspaceAddonReleasesResponseBodyReleasesEntityQueries> entityQueries) {
            this.entityQueries = entityQueries;
            return this;
        }
        public java.util.List<ListWorkspaceAddonReleasesResponseBodyReleasesEntityQueries> getEntityQueries() {
            return this.entityQueries;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setEnvType(String envType) {
            this.envType = envType;
            return this;
        }
        public String getEnvType() {
            return this.envType;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setPolicyId(String policyId) {
            this.policyId = policyId;
            return this;
        }
        public String getPolicyId() {
            return this.policyId;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setReleaseId(String releaseId) {
            this.releaseId = releaseId;
            return this;
        }
        public String getReleaseId() {
            return this.releaseId;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setReleaseName(String releaseName) {
            this.releaseName = releaseName;
            return this;
        }
        public String getReleaseName() {
            return this.releaseName;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setStorages(java.util.List<ListWorkspaceAddonReleasesResponseBodyReleasesStorages> storages) {
            this.storages = storages;
            return this;
        }
        public java.util.List<ListWorkspaceAddonReleasesResponseBodyReleasesStorages> getStorages() {
            return this.storages;
        }

        public ListWorkspaceAddonReleasesResponseBodyReleases setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
