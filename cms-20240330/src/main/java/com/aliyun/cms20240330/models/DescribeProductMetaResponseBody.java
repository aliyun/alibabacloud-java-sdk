// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeProductMetaResponseBody extends TeaModel {
    /**
     * <p>The actual maximum number of products per page used in this query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. If more results are available, you can pass this value as is to the nextToken parameter in the next request. Asterisks in the example indicate masked characters.</p>
     * 
     * <strong>example:</strong>
     * <p>0a1b************************************************************************c2d3</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The list of Alibaba Cloud service metadata on the current page. Each entry aggregates metrics, system events, and inspection metadata by product code.</p>
     */
    @NameInMap("productCodes")
    public java.util.List<DescribeProductMetaResponseBodyProductCodes> productCodes;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>3A6C9D71-4E20-5A83-8C42-0B792D6EF314</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of Alibaba Cloud services that meet the filter conditions, counted by product.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static DescribeProductMetaResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeProductMetaResponseBody self = new DescribeProductMetaResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeProductMetaResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeProductMetaResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeProductMetaResponseBody setProductCodes(java.util.List<DescribeProductMetaResponseBodyProductCodes> productCodes) {
        this.productCodes = productCodes;
        return this;
    }
    public java.util.List<DescribeProductMetaResponseBodyProductCodes> getProductCodes() {
        return this.productCodes;
    }

    public DescribeProductMetaResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeProductMetaResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeProductMetaResponseBodyProductCodesEventMetaProducts extends TeaModel {
        /**
         * <p>The description of the system event product. The language is specified by aliyunLang.</p>
         * 
         * <strong>example:</strong>
         * <p>Elastic Compute Service (ECS)</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The product identifier on the system event side.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS</p>
         */
        @NameInMap("product")
        public String product;

        public static DescribeProductMetaResponseBodyProductCodesEventMetaProducts build(java.util.Map<String, ?> map) throws Exception {
            DescribeProductMetaResponseBodyProductCodesEventMetaProducts self = new DescribeProductMetaResponseBodyProductCodesEventMetaProducts();
            return TeaModel.build(map, self);
        }

        public DescribeProductMetaResponseBodyProductCodesEventMetaProducts setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeProductMetaResponseBodyProductCodesEventMetaProducts setProduct(String product) {
            this.product = product;
            return this;
        }
        public String getProduct() {
            return this.product;
        }

    }

    public static class DescribeProductMetaResponseBodyProductCodesEventMeta extends TeaModel {
        /**
         * <p>The list of system event products under the Alibaba Cloud service.</p>
         */
        @NameInMap("products")
        public java.util.List<DescribeProductMetaResponseBodyProductCodesEventMetaProducts> products;

        public static DescribeProductMetaResponseBodyProductCodesEventMeta build(java.util.Map<String, ?> map) throws Exception {
            DescribeProductMetaResponseBodyProductCodesEventMeta self = new DescribeProductMetaResponseBodyProductCodesEventMeta();
            return TeaModel.build(map, self);
        }

        public DescribeProductMetaResponseBodyProductCodesEventMeta setProducts(java.util.List<DescribeProductMetaResponseBodyProductCodesEventMetaProducts> products) {
            this.products = products;
            return this;
        }
        public java.util.List<DescribeProductMetaResponseBodyProductCodesEventMetaProducts> getProducts() {
            return this.products;
        }

    }

    public static class DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces extends TeaModel {
        /**
         * <p>The inspection category code corresponding to the inspection namespace entry.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("category")
        public String category;

        /**
         * <p>The display name of the inspection namespace entry.</p>
         * 
         * <strong>example:</strong>
         * <p>Elastic Compute Service (ECS)</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The list of entity type identifiers associated with the inspection entry.</p>
         */
        @NameInMap("entityTypes")
        public java.util.List<String> entityTypes;

        /**
         * <p>The namespace identifier of the inspection entry.</p>
         * 
         * <strong>example:</strong>
         * <p>acs_ecs_dashboard</p>
         */
        @NameInMap("namespace")
        public String namespace;

        /**
         * <p>The code of the Alibaba Cloud service to which the inspection namespace belongs. For example, for Elastic Compute Service (ECS), ecs is an indicative value when this field is present. The current implementation may omit this field. Read the product code from the outer productCodes[].productCode instead.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("productCode")
        public String productCode;

        public static DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces build(java.util.Map<String, ?> map) throws Exception {
            DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces self = new DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces();
            return TeaModel.build(map, self);
        }

        public DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces setEntityTypes(java.util.List<String> entityTypes) {
            this.entityTypes = entityTypes;
            return this;
        }
        public java.util.List<String> getEntityTypes() {
            return this.entityTypes;
        }

        public DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

    }

    public static class DescribeProductMetaResponseBodyProductCodesInspectionMeta extends TeaModel {
        /**
         * <p>The list of inspection namespace entries under the Alibaba Cloud service.</p>
         */
        @NameInMap("namespaces")
        public java.util.List<DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces> namespaces;

        public static DescribeProductMetaResponseBodyProductCodesInspectionMeta build(java.util.Map<String, ?> map) throws Exception {
            DescribeProductMetaResponseBodyProductCodesInspectionMeta self = new DescribeProductMetaResponseBodyProductCodesInspectionMeta();
            return TeaModel.build(map, self);
        }

        public DescribeProductMetaResponseBodyProductCodesInspectionMeta setNamespaces(java.util.List<DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces> namespaces) {
            this.namespaces = namespaces;
            return this;
        }
        public java.util.List<DescribeProductMetaResponseBodyProductCodesInspectionMetaNamespaces> getNamespaces() {
            return this.namespaces;
        }

    }

    public static class DescribeProductMetaResponseBodyProductCodesMetricMetaNamespacesCategories extends TeaModel {
        /**
         * <p>The product specification category code under the metric namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("category")
        public String category;

        /**
         * <p>The description of the product specification category. The language is specified by aliyunLang.</p>
         * 
         * <strong>example:</strong>
         * <p>Elastic Compute Service (ECS)</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The list of entity type identifiers associated with the metric category.</p>
         */
        @NameInMap("entityTypes")
        public java.util.List<String> entityTypes;

        public static DescribeProductMetaResponseBodyProductCodesMetricMetaNamespacesCategories build(java.util.Map<String, ?> map) throws Exception {
            DescribeProductMetaResponseBodyProductCodesMetricMetaNamespacesCategories self = new DescribeProductMetaResponseBodyProductCodesMetricMetaNamespacesCategories();
            return TeaModel.build(map, self);
        }

        public DescribeProductMetaResponseBodyProductCodesMetricMetaNamespacesCategories setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public DescribeProductMetaResponseBodyProductCodesMetricMetaNamespacesCategories setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeProductMetaResponseBodyProductCodesMetricMetaNamespacesCategories setEntityTypes(java.util.List<String> entityTypes) {
            this.entityTypes = entityTypes;
            return this;
        }
        public java.util.List<String> getEntityTypes() {
            return this.entityTypes;
        }

    }

    public static class DescribeProductMetaResponseBodyProductCodesMetricMetaNamespaces extends TeaModel {
        /**
         * <p>The list of product specification categories under the metric namespace.</p>
         */
        @NameInMap("categories")
        public java.util.List<DescribeProductMetaResponseBodyProductCodesMetricMetaNamespacesCategories> categories;

        /**
         * <p>The description of the metric namespace. The language is specified by aliyunLang.</p>
         * 
         * <strong>example:</strong>
         * <p>Elastic Compute Service (ECS)</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The identifier of the metric namespace for the Alibaba Cloud service.</p>
         * 
         * <strong>example:</strong>
         * <p>acs_ecs_dashboard</p>
         */
        @NameInMap("namespace")
        public String namespace;

        public static DescribeProductMetaResponseBodyProductCodesMetricMetaNamespaces build(java.util.Map<String, ?> map) throws Exception {
            DescribeProductMetaResponseBodyProductCodesMetricMetaNamespaces self = new DescribeProductMetaResponseBodyProductCodesMetricMetaNamespaces();
            return TeaModel.build(map, self);
        }

        public DescribeProductMetaResponseBodyProductCodesMetricMetaNamespaces setCategories(java.util.List<DescribeProductMetaResponseBodyProductCodesMetricMetaNamespacesCategories> categories) {
            this.categories = categories;
            return this;
        }
        public java.util.List<DescribeProductMetaResponseBodyProductCodesMetricMetaNamespacesCategories> getCategories() {
            return this.categories;
        }

        public DescribeProductMetaResponseBodyProductCodesMetricMetaNamespaces setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeProductMetaResponseBodyProductCodesMetricMetaNamespaces setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

    }

    public static class DescribeProductMetaResponseBodyProductCodesMetricMeta extends TeaModel {
        /**
         * <p>The list of metric namespaces for the Alibaba Cloud service.</p>
         */
        @NameInMap("namespaces")
        public java.util.List<DescribeProductMetaResponseBodyProductCodesMetricMetaNamespaces> namespaces;

        public static DescribeProductMetaResponseBodyProductCodesMetricMeta build(java.util.Map<String, ?> map) throws Exception {
            DescribeProductMetaResponseBodyProductCodesMetricMeta self = new DescribeProductMetaResponseBodyProductCodesMetricMeta();
            return TeaModel.build(map, self);
        }

        public DescribeProductMetaResponseBodyProductCodesMetricMeta setNamespaces(java.util.List<DescribeProductMetaResponseBodyProductCodesMetricMetaNamespaces> namespaces) {
            this.namespaces = namespaces;
            return this;
        }
        public java.util.List<DescribeProductMetaResponseBodyProductCodesMetricMetaNamespaces> getNamespaces() {
            return this.namespaces;
        }

    }

    public static class DescribeProductMetaResponseBodyProductCodes extends TeaModel {
        /**
         * <p>The system event metadata of the Alibaba Cloud service.</p>
         */
        @NameInMap("eventMeta")
        public DescribeProductMetaResponseBodyProductCodesEventMeta eventMeta;

        /**
         * <p>The inspection metadata of the Alibaba Cloud service.</p>
         */
        @NameInMap("inspectionMeta")
        public DescribeProductMetaResponseBodyProductCodesInspectionMeta inspectionMeta;

        /**
         * <p>The metric metadata of the Alibaba Cloud service, organized by metric namespace.</p>
         */
        @NameInMap("metricMeta")
        public DescribeProductMetaResponseBodyProductCodesMetricMeta metricMeta;

        /**
         * <p>The product code of the Alibaba Cloud service for which metrics, system events, and inspection metadata are aggregated.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("productCode")
        public String productCode;

        public static DescribeProductMetaResponseBodyProductCodes build(java.util.Map<String, ?> map) throws Exception {
            DescribeProductMetaResponseBodyProductCodes self = new DescribeProductMetaResponseBodyProductCodes();
            return TeaModel.build(map, self);
        }

        public DescribeProductMetaResponseBodyProductCodes setEventMeta(DescribeProductMetaResponseBodyProductCodesEventMeta eventMeta) {
            this.eventMeta = eventMeta;
            return this;
        }
        public DescribeProductMetaResponseBodyProductCodesEventMeta getEventMeta() {
            return this.eventMeta;
        }

        public DescribeProductMetaResponseBodyProductCodes setInspectionMeta(DescribeProductMetaResponseBodyProductCodesInspectionMeta inspectionMeta) {
            this.inspectionMeta = inspectionMeta;
            return this;
        }
        public DescribeProductMetaResponseBodyProductCodesInspectionMeta getInspectionMeta() {
            return this.inspectionMeta;
        }

        public DescribeProductMetaResponseBodyProductCodes setMetricMeta(DescribeProductMetaResponseBodyProductCodesMetricMeta metricMeta) {
            this.metricMeta = metricMeta;
            return this;
        }
        public DescribeProductMetaResponseBodyProductCodesMetricMeta getMetricMeta() {
            return this.metricMeta;
        }

        public DescribeProductMetaResponseBodyProductCodes setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

    }

}
