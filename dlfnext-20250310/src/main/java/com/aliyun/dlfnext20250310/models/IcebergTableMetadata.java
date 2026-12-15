// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class IcebergTableMetadata extends TeaModel {
    /**
     * <p>The latest Iceberg snapshot.</p>
     */
    @NameInMap("currentSnapshot")
    public IcebergSnapshot currentSnapshot;

    /**
     * <p>The column fields.</p>
     */
    @NameInMap("fields")
    public java.util.List<IcebergNestedField> fields;

    /**
     * <p>The list of field IDs for the Iceberg identifier fields. Array elements are integer IDs of identifier fields in the Iceberg schema.</p>
     */
    @NameInMap("identifierFieldIds")
    public java.util.List<Integer> identifierFieldIds;

    /**
     * <p>The list of partition fields.</p>
     */
    @NameInMap("partitionFields")
    public java.util.List<IcebergPartitionField> partitionFields;

    /**
     * <p>The properties.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;write.format.default&quot;:&quot;parquet&quot;}</p>
     */
    @NameInMap("properties")
    public java.util.Map<String, String> properties;

    public static IcebergTableMetadata build(java.util.Map<String, ?> map) throws Exception {
        IcebergTableMetadata self = new IcebergTableMetadata();
        return TeaModel.build(map, self);
    }

    public IcebergTableMetadata setCurrentSnapshot(IcebergSnapshot currentSnapshot) {
        this.currentSnapshot = currentSnapshot;
        return this;
    }
    public IcebergSnapshot getCurrentSnapshot() {
        return this.currentSnapshot;
    }

    public IcebergTableMetadata setFields(java.util.List<IcebergNestedField> fields) {
        this.fields = fields;
        return this;
    }
    public java.util.List<IcebergNestedField> getFields() {
        return this.fields;
    }

    public IcebergTableMetadata setIdentifierFieldIds(java.util.List<Integer> identifierFieldIds) {
        this.identifierFieldIds = identifierFieldIds;
        return this;
    }
    public java.util.List<Integer> getIdentifierFieldIds() {
        return this.identifierFieldIds;
    }

    public IcebergTableMetadata setPartitionFields(java.util.List<IcebergPartitionField> partitionFields) {
        this.partitionFields = partitionFields;
        return this;
    }
    public java.util.List<IcebergPartitionField> getPartitionFields() {
        return this.partitionFields;
    }

    public IcebergTableMetadata setProperties(java.util.Map<String, String> properties) {
        this.properties = properties;
        return this;
    }
    public java.util.Map<String, String> getProperties() {
        return this.properties;
    }

}
