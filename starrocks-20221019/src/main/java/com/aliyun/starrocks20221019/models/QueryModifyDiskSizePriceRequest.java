// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starrocks20221019.models;

import com.aliyun.tea.*;

public class QueryModifyDiskSizePriceRequest extends TeaModel {
    /**
     * <p>The disk role for which you want to query the price in a dual-disk KV compute group. DATA indicates the data disk, and WAL indicates the write-ahead log (WAL) disk. Omit this parameter for a single-disk compute group.</p>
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
     * <p>The target disk size. Unit: GB.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("Target")
    public Integer target;

    /**
     * <p>The target capacity of a single WAL disk when you query the price for expanding both the data disk and the WAL disk of a dual-disk KV compute group at the same time. Unit: GiB. In this case, set DiskRole to DATA and specify Target as the target capacity of the data disk. Both target capacities must be greater than the current capacities.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("WalTarget")
    public Integer walTarget;

    public static QueryModifyDiskSizePriceRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryModifyDiskSizePriceRequest self = new QueryModifyDiskSizePriceRequest();
        return TeaModel.build(map, self);
    }

    public QueryModifyDiskSizePriceRequest setDiskRole(String diskRole) {
        this.diskRole = diskRole;
        return this;
    }
    public String getDiskRole() {
        return this.diskRole;
    }

    public QueryModifyDiskSizePriceRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public QueryModifyDiskSizePriceRequest setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public QueryModifyDiskSizePriceRequest setPromotionOptionNo(String promotionOptionNo) {
        this.promotionOptionNo = promotionOptionNo;
        return this;
    }
    public String getPromotionOptionNo() {
        return this.promotionOptionNo;
    }

    public QueryModifyDiskSizePriceRequest setTarget(Integer target) {
        this.target = target;
        return this;
    }
    public Integer getTarget() {
        return this.target;
    }

    public QueryModifyDiskSizePriceRequest setWalTarget(Integer walTarget) {
        this.walTarget = walTarget;
        return this;
    }
    public Integer getWalTarget() {
        return this.walTarget;
    }

}
