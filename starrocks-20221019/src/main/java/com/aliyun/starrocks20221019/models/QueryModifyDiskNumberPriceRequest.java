// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starrocks20221019.models;

import com.aliyun.tea.*;

public class QueryModifyDiskNumberPriceRequest extends TeaModel {
    /**
     * <p>The disk role for which you want to query the price in a dual-disk KV compute group. DATA indicates a data disk, and WAL indicates a write-ahead log (WAL) disk. Omit this parameter for a single-disk compute group.</p>
     * 
     * <strong>example:</strong>
     * <p>DATA</p>
     */
    @NameInMap("DiskRole")
    public String diskRole;

    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c-b25e21e24388****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The compute group ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ng-3d5ce6454354****</p>
     */
    @NameInMap("NodeGroupId")
    public String nodeGroupId;

    /**
     * <p>The coupon ID.</p>
     * 
     * <strong>example:</strong>
     * <p>youhuiquan_12378dfj6</p>
     */
    @NameInMap("PromotionOptionNo")
    public String promotionOptionNo;

    /**
     * <p>The target number of nodes.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>16</p>
     */
    @NameInMap("Target")
    public Integer target;

    public static QueryModifyDiskNumberPriceRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryModifyDiskNumberPriceRequest self = new QueryModifyDiskNumberPriceRequest();
        return TeaModel.build(map, self);
    }

    public QueryModifyDiskNumberPriceRequest setDiskRole(String diskRole) {
        this.diskRole = diskRole;
        return this;
    }
    public String getDiskRole() {
        return this.diskRole;
    }

    public QueryModifyDiskNumberPriceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public QueryModifyDiskNumberPriceRequest setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public QueryModifyDiskNumberPriceRequest setPromotionOptionNo(String promotionOptionNo) {
        this.promotionOptionNo = promotionOptionNo;
        return this;
    }
    public String getPromotionOptionNo() {
        return this.promotionOptionNo;
    }

    public QueryModifyDiskNumberPriceRequest setTarget(Integer target) {
        this.target = target;
        return this;
    }
    public Integer getTarget() {
        return this.target;
    }

}
