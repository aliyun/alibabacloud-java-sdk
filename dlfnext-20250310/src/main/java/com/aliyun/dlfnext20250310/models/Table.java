// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class Table extends TeaModel {
    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>1741266704867</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>The creator.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::[accountId]:root</p>
     */
    @NameInMap("createdBy")
    public String createdBy;

    /**
     * <p>The Iceberg table metadata.</p>
     */
    @NameInMap("icebergTableMetadata")
    public IcebergTableMetadata icebergTableMetadata;

    /**
     * <p>The UUID of the table.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("id")
    public String id;

    /**
     * <p>Specifies whether the table is an external table.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("isExternal")
    public Boolean isExternal;

    /**
     * <p>The name of the table.</p>
     * 
     * <strong>example:</strong>
     * <p>table_test</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The owner of the table.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::[accountId]:root</p>
     */
    @NameInMap("owner")
    public String owner;

    /**
     * <p>The path of the table.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://clg-paimon-xxx/db-xxx/tbl-xxxx</p>
     */
    @NameInMap("path")
    public String path;

    /**
     * <p>The table schema information.</p>
     */
    @NameInMap("schema")
    public Schema schema;

    /**
     * <p>The ID of the table schema information.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("schemaId")
    public Long schemaId;

    /**
     * <p>The table status. A value of active indicates that the table is normal. A value of retained indicates that the table is soft-deleted but still retained in the recycle bin. A value of releasing indicates that the table is about to be permanently purged.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The storage class transition status.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("storageAction")
    public String storageAction;

    /**
     * <p>The parameters for the storage action.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;storage-lifecycle.restore-state.duration-day&quot;:&quot;1&quot;}</p>
     */
    @NameInMap("storageActionParams")
    public java.util.Map<String, String> storageActionParams;

    /**
     * <p>The time of the storage class transition.</p>
     * 
     * <strong>example:</strong>
     * <p>1764556155852</p>
     */
    @NameInMap("storageActionTimestamp")
    public Long storageActionTimestamp;

    /**
     * <p>The storage class.</p>
     * 
     * <strong>example:</strong>
     * <p>STANDARD</p>
     */
    @NameInMap("storageClass")
    public String storageClass;

    /**
     * <p>The refresh status of the storage class.</p>
     * 
     * <strong>example:</strong>
     * <p>CONFIRMED</p>
     */
    @NameInMap("storageRefreshStatus")
    public String storageRefreshStatus;

    /**
     * <p>The type.</p>
     * 
     * <strong>example:</strong>
     * <p>PAIMON</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>The update time.</p>
     * 
     * <strong>example:</strong>
     * <p>1741266704867</p>
     */
    @NameInMap("updatedAt")
    public Long updatedAt;

    /**
     * <p>The updater.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::[accountId]:root</p>
     */
    @NameInMap("updatedBy")
    public String updatedBy;

    public static Table build(java.util.Map<String, ?> map) throws Exception {
        Table self = new Table();
        return TeaModel.build(map, self);
    }

    public Table setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public Table setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    public String getCreatedBy() {
        return this.createdBy;
    }

    public Table setIcebergTableMetadata(IcebergTableMetadata icebergTableMetadata) {
        this.icebergTableMetadata = icebergTableMetadata;
        return this;
    }
    public IcebergTableMetadata getIcebergTableMetadata() {
        return this.icebergTableMetadata;
    }

    public Table setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public Table setIsExternal(Boolean isExternal) {
        this.isExternal = isExternal;
        return this;
    }
    public Boolean getIsExternal() {
        return this.isExternal;
    }

    public Table setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public Table setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public Table setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

    public Table setSchema(Schema schema) {
        this.schema = schema;
        return this;
    }
    public Schema getSchema() {
        return this.schema;
    }

    public Table setSchemaId(Long schemaId) {
        this.schemaId = schemaId;
        return this;
    }
    public Long getSchemaId() {
        return this.schemaId;
    }

    public Table setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public Table setStorageAction(String storageAction) {
        this.storageAction = storageAction;
        return this;
    }
    public String getStorageAction() {
        return this.storageAction;
    }

    public Table setStorageActionParams(java.util.Map<String, String> storageActionParams) {
        this.storageActionParams = storageActionParams;
        return this;
    }
    public java.util.Map<String, String> getStorageActionParams() {
        return this.storageActionParams;
    }

    public Table setStorageActionTimestamp(Long storageActionTimestamp) {
        this.storageActionTimestamp = storageActionTimestamp;
        return this;
    }
    public Long getStorageActionTimestamp() {
        return this.storageActionTimestamp;
    }

    public Table setStorageClass(String storageClass) {
        this.storageClass = storageClass;
        return this;
    }
    public String getStorageClass() {
        return this.storageClass;
    }

    public Table setStorageRefreshStatus(String storageRefreshStatus) {
        this.storageRefreshStatus = storageRefreshStatus;
        return this;
    }
    public String getStorageRefreshStatus() {
        return this.storageRefreshStatus;
    }

    public Table setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public Table setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public Table setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
        return this;
    }
    public String getUpdatedBy() {
        return this.updatedBy;
    }

}
