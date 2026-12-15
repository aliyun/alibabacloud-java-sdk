// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class IcebergSnapshot extends TeaModel {
    /**
     * <p>The number of added rows.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("addedRows")
    public Long addedRows;

    /**
     * <p>id</p>
     * 
     * <strong>example:</strong>
     * <p>2443368274334000657</p>
     */
    @NameInMap("id")
    public Long id;

    /**
     * <p>The string representation of the snapshot ID.</p>
     * 
     * <strong>example:</strong>
     * <p>2443368274334000657</p>
     */
    @NameInMap("idString")
    public String idString;

    /**
     * <p>The operation.</p>
     * 
     * <strong>example:</strong>
     * <p>append</p>
     */
    @NameInMap("operation")
    public String operation;

    /**
     * <p>The parent ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("parentId")
    public Long parentId;

    /**
     * <p>The string representation of the parent snapshot ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("parentIdString")
    public String parentIdString;

    /**
     * <p>The schema ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("schemaId")
    public Long schemaId;

    /**
     * <p>The sequence number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("sequenceNumber")
    public Long sequenceNumber;

    /**
     * <p>The summary.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;operation&quot;:&quot;append&quot;,&quot;total-records&quot;:&quot;3&quot;}</p>
     */
    @NameInMap("summary")
    public java.util.Map<String, String> summary;

    /**
     * <p>The timestamp.</p>
     * 
     * <strong>example:</strong>
     * <p>1750313724369</p>
     */
    @NameInMap("timestampMillis")
    public Long timestampMillis;

    public static IcebergSnapshot build(java.util.Map<String, ?> map) throws Exception {
        IcebergSnapshot self = new IcebergSnapshot();
        return TeaModel.build(map, self);
    }

    public IcebergSnapshot setAddedRows(Long addedRows) {
        this.addedRows = addedRows;
        return this;
    }
    public Long getAddedRows() {
        return this.addedRows;
    }

    public IcebergSnapshot setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public IcebergSnapshot setIdString(String idString) {
        this.idString = idString;
        return this;
    }
    public String getIdString() {
        return this.idString;
    }

    public IcebergSnapshot setOperation(String operation) {
        this.operation = operation;
        return this;
    }
    public String getOperation() {
        return this.operation;
    }

    public IcebergSnapshot setParentId(Long parentId) {
        this.parentId = parentId;
        return this;
    }
    public Long getParentId() {
        return this.parentId;
    }

    public IcebergSnapshot setParentIdString(String parentIdString) {
        this.parentIdString = parentIdString;
        return this;
    }
    public String getParentIdString() {
        return this.parentIdString;
    }

    public IcebergSnapshot setSchemaId(Long schemaId) {
        this.schemaId = schemaId;
        return this;
    }
    public Long getSchemaId() {
        return this.schemaId;
    }

    public IcebergSnapshot setSequenceNumber(Long sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
        return this;
    }
    public Long getSequenceNumber() {
        return this.sequenceNumber;
    }

    public IcebergSnapshot setSummary(java.util.Map<String, String> summary) {
        this.summary = summary;
        return this;
    }
    public java.util.Map<String, String> getSummary() {
        return this.summary;
    }

    public IcebergSnapshot setTimestampMillis(Long timestampMillis) {
        this.timestampMillis = timestampMillis;
        return this;
    }
    public Long getTimestampMillis() {
        return this.timestampMillis;
    }

}
