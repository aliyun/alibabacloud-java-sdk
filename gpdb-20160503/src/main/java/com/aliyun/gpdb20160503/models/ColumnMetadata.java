// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class ColumnMetadata extends TeaModel {
    /**
     * <p>The default value.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;example&quot;::text</p>
     */
    @NameInMap("ColumnDefault")
    public String columnDefault;

    /**
     * <p>The column description.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample column comment</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The data type.</p>
     * 
     * <strong>example:</strong>
     * <p>text</p>
     */
    @NameInMap("DataType")
    public String dataType;

    /**
     * <p>Indicates whether the column is case-sensitive.</p>
     */
    @NameInMap("IsCaseSensitive")
    public Boolean isCaseSensitive;

    /**
     * <p>Indicates whether the column stores currency values.</p>
     */
    @NameInMap("IsCurrency")
    public Boolean isCurrency;

    /**
     * <p>Indicates whether the column is a primary key.</p>
     */
    @NameInMap("IsPrimaryKey")
    public Boolean isPrimaryKey;

    /**
     * <p>Indicates whether the column is signed.</p>
     */
    @NameInMap("IsSigned")
    public Boolean isSigned;

    /**
     * <p>The maximum character length.</p>
     * 
     * <strong>example:</strong>
     * <p>255</p>
     */
    @NameInMap("MaxLength")
    public Integer maxLength;

    /**
     * <p>The column name.</p>
     * 
     * <strong>example:</strong>
     * <p>content</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Indicates whether NULL values are allowed.</p>
     */
    @NameInMap("Nullable")
    public Boolean nullable;

    /**
     * <p>The column precision, which indicates the total number of digits in the integer and fractional parts of a decimal number.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Precision")
    public Integer precision;

    /**
     * <p>The column scale, which indicates the number of digits in the fractional part of a decimal number.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("Scale")
    public Integer scale;

    /**
     * <p>The schema name.</p>
     * 
     * <strong>example:</strong>
     * <p>ns1</p>
     */
    @NameInMap("SchemaName")
    public String schemaName;

    /**
     * <p>The table name.</p>
     * 
     * <strong>example:</strong>
     * <p>dc1</p>
     */
    @NameInMap("TableName")
    public String tableName;

    /**
     * <p>The name of the base data type used by the column.</p>
     * 
     * <strong>example:</strong>
     * <p>text</p>
     */
    @NameInMap("UdtName")
    public String udtName;

    public static ColumnMetadata build(java.util.Map<String, ?> map) throws Exception {
        ColumnMetadata self = new ColumnMetadata();
        return TeaModel.build(map, self);
    }

    public ColumnMetadata setColumnDefault(String columnDefault) {
        this.columnDefault = columnDefault;
        return this;
    }
    public String getColumnDefault() {
        return this.columnDefault;
    }

    public ColumnMetadata setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public ColumnMetadata setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }
    public String getDataType() {
        return this.dataType;
    }

    public ColumnMetadata setIsCaseSensitive(Boolean isCaseSensitive) {
        this.isCaseSensitive = isCaseSensitive;
        return this;
    }
    public Boolean getIsCaseSensitive() {
        return this.isCaseSensitive;
    }

    public ColumnMetadata setIsCurrency(Boolean isCurrency) {
        this.isCurrency = isCurrency;
        return this;
    }
    public Boolean getIsCurrency() {
        return this.isCurrency;
    }

    public ColumnMetadata setIsPrimaryKey(Boolean isPrimaryKey) {
        this.isPrimaryKey = isPrimaryKey;
        return this;
    }
    public Boolean getIsPrimaryKey() {
        return this.isPrimaryKey;
    }

    public ColumnMetadata setIsSigned(Boolean isSigned) {
        this.isSigned = isSigned;
        return this;
    }
    public Boolean getIsSigned() {
        return this.isSigned;
    }

    public ColumnMetadata setMaxLength(Integer maxLength) {
        this.maxLength = maxLength;
        return this;
    }
    public Integer getMaxLength() {
        return this.maxLength;
    }

    public ColumnMetadata setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ColumnMetadata setNullable(Boolean nullable) {
        this.nullable = nullable;
        return this;
    }
    public Boolean getNullable() {
        return this.nullable;
    }

    public ColumnMetadata setPrecision(Integer precision) {
        this.precision = precision;
        return this;
    }
    public Integer getPrecision() {
        return this.precision;
    }

    public ColumnMetadata setScale(Integer scale) {
        this.scale = scale;
        return this;
    }
    public Integer getScale() {
        return this.scale;
    }

    public ColumnMetadata setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

    public ColumnMetadata setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

    public ColumnMetadata setUdtName(String udtName) {
        this.udtName = udtName;
        return this;
    }
    public String getUdtName() {
        return this.udtName;
    }

}
