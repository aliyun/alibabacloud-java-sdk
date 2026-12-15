// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomRunOutput extends TeaModel {
    /**
     * <p>The physical location information of the result table in the target Paimon database of the creator. This information is returned only when the status is PUBLISHED and the caller is the creator of the Clean Room.</p>
     */
    @NameInMap("delivery")
    public CleanRoomOutputDelivery delivery;

    /**
     * <p>The publish time of the output table as a UNIX timestamp in milliseconds. This field is empty if the table is not published.</p>
     * 
     * <strong>example:</strong>
     * <p>1735689715000</p>
     */
    @NameInMap("publishedAt")
    public Long publishedAt;

    /**
     * <p>The total number of rows in the output results that are written and passed validation.</p>
     * 
     * <strong>example:</strong>
     * <p>128</p>
     */
    @NameInMap("recordCount")
    public Long recordCount;

    /**
     * <p>The publish status of the output table. Valid values: PUBLISHED (passed validation and published) and REJECTED (rejected due to validation failures such as row count).</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLISHED</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The logical output table name declared in the analysis definition.</p>
     * 
     * <strong>example:</strong>
     * <p>overlap_summary</p>
     */
    @NameInMap("tableName")
    public String tableName;

    public static CleanRoomRunOutput build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomRunOutput self = new CleanRoomRunOutput();
        return TeaModel.build(map, self);
    }

    public CleanRoomRunOutput setDelivery(CleanRoomOutputDelivery delivery) {
        this.delivery = delivery;
        return this;
    }
    public CleanRoomOutputDelivery getDelivery() {
        return this.delivery;
    }

    public CleanRoomRunOutput setPublishedAt(Long publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }
    public Long getPublishedAt() {
        return this.publishedAt;
    }

    public CleanRoomRunOutput setRecordCount(Long recordCount) {
        this.recordCount = recordCount;
        return this;
    }
    public Long getRecordCount() {
        return this.recordCount;
    }

    public CleanRoomRunOutput setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CleanRoomRunOutput setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

}
