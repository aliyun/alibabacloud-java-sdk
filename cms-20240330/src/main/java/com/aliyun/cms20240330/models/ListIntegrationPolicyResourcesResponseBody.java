// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIntegrationPolicyResourcesResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>CD8BA7D6-995D-578D-9941-78B0FECD14B5</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The resource information.</p>
     */
    @NameInMap("resources")
    public java.util.List<ListIntegrationPolicyResourcesResponseBodyResources> resources;

    public static ListIntegrationPolicyResourcesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIntegrationPolicyResourcesResponseBody self = new ListIntegrationPolicyResourcesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIntegrationPolicyResourcesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIntegrationPolicyResourcesResponseBody setResources(java.util.List<ListIntegrationPolicyResourcesResponseBodyResources> resources) {
        this.resources = resources;
        return this;
    }
    public java.util.List<ListIntegrationPolicyResourcesResponseBodyResources> getResources() {
        return this.resources;
    }

    public static class ListIntegrationPolicyResourcesResponseBodyResourcesMetadata extends TeaModel {
        /**
         * <p>The annotations.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;prometheus.io/path&quot;:&quot;/metrics&quot;}</p>
         */
        @NameInMap("annotations")
        public java.util.Map<String, String> annotations;

        /**
         * <p>The labels of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;app&quot;:&quot;cms-exporter&quot;}</p>
         */
        @NameInMap("labels")
        public java.util.Map<String, String> labels;

        /**
         * <p>The name of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>mysql-exporter</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The namespace of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>arms-prom</p>
         */
        @NameInMap("namespace")
        public String namespace;

        public static ListIntegrationPolicyResourcesResponseBodyResourcesMetadata build(java.util.Map<String, ?> map) throws Exception {
            ListIntegrationPolicyResourcesResponseBodyResourcesMetadata self = new ListIntegrationPolicyResourcesResponseBodyResourcesMetadata();
            return TeaModel.build(map, self);
        }

        public ListIntegrationPolicyResourcesResponseBodyResourcesMetadata setAnnotations(java.util.Map<String, String> annotations) {
            this.annotations = annotations;
            return this;
        }
        public java.util.Map<String, String> getAnnotations() {
            return this.annotations;
        }

        public ListIntegrationPolicyResourcesResponseBodyResourcesMetadata setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public ListIntegrationPolicyResourcesResponseBodyResourcesMetadata setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListIntegrationPolicyResourcesResponseBodyResourcesMetadata setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

    }

    public static class ListIntegrationPolicyResourcesResponseBodyResources extends TeaModel {
        /**
         * <p>The API version.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        @NameInMap("apiVersion")
        public String apiVersion;

        /**
         * <p>The name of the current resource. This field is read-only.</p>
         * 
         * <strong>example:</strong>
         * <p>Pod</p>
         */
        @NameInMap("kind")
        public String kind;

        /**
         * <p>The resource metadata.</p>
         */
        @NameInMap("metadata")
        public ListIntegrationPolicyResourcesResponseBodyResourcesMetadata metadata;

        /**
         * <p>The resource specification.</p>
         * 
         * <strong>example:</strong>
         * <p>xxxx</p>
         */
        @NameInMap("spec")
        public Object spec;

        /**
         * <p>The resource status.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx</p>
         */
        @NameInMap("status")
        public Object status;

        public static ListIntegrationPolicyResourcesResponseBodyResources build(java.util.Map<String, ?> map) throws Exception {
            ListIntegrationPolicyResourcesResponseBodyResources self = new ListIntegrationPolicyResourcesResponseBodyResources();
            return TeaModel.build(map, self);
        }

        public ListIntegrationPolicyResourcesResponseBodyResources setApiVersion(String apiVersion) {
            this.apiVersion = apiVersion;
            return this;
        }
        public String getApiVersion() {
            return this.apiVersion;
        }

        public ListIntegrationPolicyResourcesResponseBodyResources setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public ListIntegrationPolicyResourcesResponseBodyResources setMetadata(ListIntegrationPolicyResourcesResponseBodyResourcesMetadata metadata) {
            this.metadata = metadata;
            return this;
        }
        public ListIntegrationPolicyResourcesResponseBodyResourcesMetadata getMetadata() {
            return this.metadata;
        }

        public ListIntegrationPolicyResourcesResponseBodyResources setSpec(Object spec) {
            this.spec = spec;
            return this;
        }
        public Object getSpec() {
            return this.spec;
        }

        public ListIntegrationPolicyResourcesResponseBodyResources setStatus(Object status) {
            this.status = status;
            return this;
        }
        public Object getStatus() {
            return this.status;
        }

    }

}
