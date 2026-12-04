// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class SetTableStorageTierRequest extends TeaModel {
    /**
     * <p>The list of tables or partitions for which to set the storage tiers.</p>
     */
    @NameInMap("body")
    public java.util.List<SetTableStorageTierRequestBody> body;

    public static SetTableStorageTierRequest build(java.util.Map<String, ?> map) throws Exception {
        SetTableStorageTierRequest self = new SetTableStorageTierRequest();
        return TeaModel.build(map, self);
    }

    public SetTableStorageTierRequest setBody(java.util.List<SetTableStorageTierRequestBody> body) {
        this.body = body;
        return this;
    }
    public java.util.List<SetTableStorageTierRequestBody> getBody() {
        return this.body;
    }

    public static class SetTableStorageTierRequestBody extends TeaModel {
        /**
         * <p>The partition expression, in the format of ds=20240101/region=cn. If this parameter is not specified, the operation is performed at the table level.</p>
         * 
         * <strong>example:</strong>
         * <p>ds=20261123/region=cn</p>
         */
        @NameInMap("partitionSpec")
        public String partitionSpec;

        /**
         * <p>The name of the schema. If this parameter is not specified, the default schema is used.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("schemaName")
        public String schemaName;

        /**
         * <p>The target storage tier.</p>
         * 
         * <strong>example:</strong>
         * <p>lowfrequency</p>
         */
        @NameInMap("storageTier")
        public String storageTier;

        /**
         * <p>The name of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>order_detail</p>
         */
        @NameInMap("tableName")
        public String tableName;

        public static SetTableStorageTierRequestBody build(java.util.Map<String, ?> map) throws Exception {
            SetTableStorageTierRequestBody self = new SetTableStorageTierRequestBody();
            return TeaModel.build(map, self);
        }

        public SetTableStorageTierRequestBody setPartitionSpec(String partitionSpec) {
            this.partitionSpec = partitionSpec;
            return this;
        }
        public String getPartitionSpec() {
            return this.partitionSpec;
        }

        public SetTableStorageTierRequestBody setSchemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }
        public String getSchemaName() {
            return this.schemaName;
        }

        public SetTableStorageTierRequestBody setStorageTier(String storageTier) {
            this.storageTier = storageTier;
            return this;
        }
        public String getStorageTier() {
            return this.storageTier;
        }

        public SetTableStorageTierRequestBody setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

    }

}
