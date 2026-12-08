// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class UpsertCollectionDataRequest extends TeaModel {
    /**
     * <p>The collection name.</p>
     * <blockquote>
     * <p>You can create a collection by calling <a href="https://help.aliyun.com/document_detail/2401497.html">CreateCollection</a> and view the list of collections by calling <a href="https://help.aliyun.com/document_detail/2401503.html">ListCollections</a>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>document</p>
     */
    @NameInMap("Collection")
    public String collection;

    /**
     * <p>The instance ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to query the details of all AnalyticDB for PostgreSQL instances in a specified region, including the instance IDs.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>gp-bp152460513z****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The namespace used for tenant isolation. Default value: public.</p>
     * <blockquote>
     * <p>You can create a namespace by calling <a href="https://help.aliyun.com/document_detail/2401495.html">CreateNamespace</a> and view the list of namespaces by calling <a href="https://help.aliyun.com/document_detail/2401502.html">ListNamespaces</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>mynamespace</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    /**
     * <p>The password for the namespace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testpassword</p>
     */
    @NameInMap("NamespacePassword")
    public String namespacePassword;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The region ID of the instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The list of vector data.</p>
     */
    @NameInMap("Rows")
    public java.util.List<UpsertCollectionDataRequestRows> rows;

    /**
     * <p>The ID of the workspace that consists of multiple database instances. This parameter and the DBInstanceId parameter cannot be both empty. If both parameters are specified, this parameter takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-ws-*****</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static UpsertCollectionDataRequest build(java.util.Map<String, ?> map) throws Exception {
        UpsertCollectionDataRequest self = new UpsertCollectionDataRequest();
        return TeaModel.build(map, self);
    }

    public UpsertCollectionDataRequest setCollection(String collection) {
        this.collection = collection;
        return this;
    }
    public String getCollection() {
        return this.collection;
    }

    public UpsertCollectionDataRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public UpsertCollectionDataRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public UpsertCollectionDataRequest setNamespacePassword(String namespacePassword) {
        this.namespacePassword = namespacePassword;
        return this;
    }
    public String getNamespacePassword() {
        return this.namespacePassword;
    }

    public UpsertCollectionDataRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public UpsertCollectionDataRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public UpsertCollectionDataRequest setRows(java.util.List<UpsertCollectionDataRequestRows> rows) {
        this.rows = rows;
        return this;
    }
    public java.util.List<UpsertCollectionDataRequestRows> getRows() {
        return this.rows;
    }

    public UpsertCollectionDataRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class UpsertCollectionDataRequestRowsSparseVector extends TeaModel {
        /**
         * <p>The index array.</p>
         * <blockquote>
         * <p>The list size cannot exceed 4,000.</p>
         * </blockquote>
         */
        @NameInMap("Indices")
        public java.util.List<Long> indices;

        /**
         * <p>The sparse vector array.</p>
         */
        @NameInMap("Values")
        public java.util.List<Double> values;

        public static UpsertCollectionDataRequestRowsSparseVector build(java.util.Map<String, ?> map) throws Exception {
            UpsertCollectionDataRequestRowsSparseVector self = new UpsertCollectionDataRequestRowsSparseVector();
            return TeaModel.build(map, self);
        }

        public UpsertCollectionDataRequestRowsSparseVector setIndices(java.util.List<Long> indices) {
            this.indices = indices;
            return this;
        }
        public java.util.List<Long> getIndices() {
            return this.indices;
        }

        public UpsertCollectionDataRequestRowsSparseVector setValues(java.util.List<Double> values) {
            this.values = values;
            return this;
        }
        public java.util.List<Double> getValues() {
            return this.values;
        }

    }

    public static class UpsertCollectionDataRequestRows extends TeaModel {
        /**
         * <p>The unique ID of the vector data record.</p>
         * <blockquote>
         * <p>If this parameter is left empty, a unique ID is automatically generated by the database uuidgen function. If this parameter is not empty and conflicts with an existing ID in the database, the value in the database is updated with the data from the API request.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>854c6949-411c-4b47-aec4-e324735f9574</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The metadata corresponding to the vector data record. The keys must be consistent with the metadata keys defined in the <a href="https://help.aliyun.com/document_detail/2401497.html">CreateCollection</a> operation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;title&quot;:&quot;test title&quot;,&quot;content&quot;:&quot;test content&quot;}</p>
         */
        @NameInMap("Metadata")
        public java.util.Map<String, String> metadata;

        /**
         * <p>The list of sparse vector data.</p>
         */
        @NameInMap("SparseVector")
        public UpsertCollectionDataRequestRowsSparseVector sparseVector;

        /**
         * <p>The vector data list. The length must be consistent with the dimensions defined in the <a href="https://help.aliyun.com/document_detail/2401497.html">CreateCollection</a> operation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[1.0123,-0.1234]</p>
         */
        @NameInMap("Vector")
        public java.util.List<Double> vector;

        public static UpsertCollectionDataRequestRows build(java.util.Map<String, ?> map) throws Exception {
            UpsertCollectionDataRequestRows self = new UpsertCollectionDataRequestRows();
            return TeaModel.build(map, self);
        }

        public UpsertCollectionDataRequestRows setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public UpsertCollectionDataRequestRows setMetadata(java.util.Map<String, String> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.Map<String, String> getMetadata() {
            return this.metadata;
        }

        public UpsertCollectionDataRequestRows setSparseVector(UpsertCollectionDataRequestRowsSparseVector sparseVector) {
            this.sparseVector = sparseVector;
            return this;
        }
        public UpsertCollectionDataRequestRowsSparseVector getSparseVector() {
            return this.sparseVector;
        }

        public UpsertCollectionDataRequestRows setVector(java.util.List<Double> vector) {
            this.vector = vector;
            return this;
        }
        public java.util.List<Double> getVector() {
            return this.vector;
        }

    }

}
