// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class Field extends TeaModel {
    /**
     * <p>The Base64-encoded binary.</p>
     * 
     * <strong>example:</strong>
     * <p>aGVsbG8=</p>
     */
    @NameInMap("BlobValue")
    public String blobValue;

    /**
     * <p>The Boolean value.</p>
     */
    @NameInMap("BooleanValue")
    public Boolean booleanValue;

    /**
     * <p>The Double value.</p>
     * 
     * <strong>example:</strong>
     * <p>1.25</p>
     */
    @NameInMap("DoubleValue")
    public Double doubleValue;

    /**
     * <p>The null status.</p>
     */
    @NameInMap("IsNull")
    public Boolean isNull;

    /**
     * <p>The Long value.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("LongValue")
    public Long longValue;

    /**
     * <p>The string.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample text</p>
     */
    @NameInMap("StringValue")
    public String stringValue;

    public static Field build(java.util.Map<String, ?> map) throws Exception {
        Field self = new Field();
        return TeaModel.build(map, self);
    }

    public Field setBlobValue(String blobValue) {
        this.blobValue = blobValue;
        return this;
    }
    public String getBlobValue() {
        return this.blobValue;
    }

    public Field setBooleanValue(Boolean booleanValue) {
        this.booleanValue = booleanValue;
        return this;
    }
    public Boolean getBooleanValue() {
        return this.booleanValue;
    }

    public Field setDoubleValue(Double doubleValue) {
        this.doubleValue = doubleValue;
        return this;
    }
    public Double getDoubleValue() {
        return this.doubleValue;
    }

    public Field setIsNull(Boolean isNull) {
        this.isNull = isNull;
        return this;
    }
    public Boolean getIsNull() {
        return this.isNull;
    }

    public Field setLongValue(Long longValue) {
        this.longValue = longValue;
        return this;
    }
    public Long getLongValue() {
        return this.longValue;
    }

    public Field setStringValue(String stringValue) {
        this.stringValue = stringValue;
        return this;
    }
    public String getStringValue() {
        return this.stringValue;
    }

}
