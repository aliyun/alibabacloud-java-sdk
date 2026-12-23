// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomRunOutput extends TeaModel {
    /**
     * <p>结果表在创建者目标 Paimon 库中的物理定位信息，仅在 status 为 PUBLISHED 且调用方为 Clean Room 创建者时返回。</p>
     */
    @NameInMap("delivery")
    public CleanRoomOutputDelivery delivery;

    /**
     * <p>输出表发布时间，Unix 毫秒时间戳，未发布时为空。</p>
     * 
     * <strong>example:</strong>
     * <p>1735689715000</p>
     */
    @NameInMap("publishedAt")
    public Long publishedAt;

    /**
     * <p>实际写入并校验通过的输出结果总行数。</p>
     * 
     * <strong>example:</strong>
     * <p>128</p>
     */
    @NameInMap("recordCount")
    public Long recordCount;

    /**
     * <p>输出表发布状态，取值：PUBLISHED（校验通过并已发布）、REJECTED（未通过行数等校验被拒绝）。</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLISHED</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>分析定义中声明的逻辑输出表名。</p>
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
