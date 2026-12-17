// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ens20171110.models;

import com.aliyun.tea.*;

public class DescribeDisksRequest extends TeaModel {
    /**
     * <p>The category of the cloud disk. Valid values:</p>
     * <ul>
     * <li>cloud_efficiency: ultra disk</li>
     * <li>cloud_ssd: standard SSD</li>
     * <li>local_hdd: local HDD</li>
     * <li>local_ssd: local SSD</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>local_ssd</p>
     */
    @NameInMap("Category")
    public String category;

    /**
     * <p>The billing method. Valid values:</p>
     * <ul>
     * <li>prepay: subscription</li>
     * <li>postpay: pay-as-you-go</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>prepay</p>
     */
    @NameInMap("DiskChargeType")
    public String diskChargeType;

    /**
     * <p>The ID of the cloud disk.</p>
     * 
     * <strong>example:</strong>
     * <p>d-5soak1gqa507lyfzvz0xo****</p>
     */
    @NameInMap("DiskId")
    public String diskId;

    /**
     * <p>The IDs of the cloud disks.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;d-wz99njena32z90ki****&quot;]</p>
     */
    @NameInMap("DiskIds")
    public String diskIds;

    /**
     * <p>The name of the cloud disk.</p>
     * 
     * <strong>example:</strong>
     * <p>DiskName</p>
     */
    @NameInMap("DiskName")
    public String diskName;

    /**
     * <p>The purchase method of the cloud disk. Valid values:</p>
     * <ul>
     * <li>ServiceDisk: created by Edge Node Service</li>
     * <li>ResoureDisk: purchased with an instance</li>
     * <li>PostPayDisk: purchased separately</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PostPayDisk</p>
     */
    @NameInMap("DiskType")
    public String diskType;

    /**
     * <p>The ID of the ENS edge zone.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-kunming-telecom</p>
     */
    @NameInMap("EnsRegionId")
    public String ensRegionId;

    /**
     * <p>The list of edge zones.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;cn-suzhou-telecom&quot;,&quot;cn-chengdu-telecom&quot;]</p>
     */
    @NameInMap("EnsRegionIds")
    public String ensRegionIds;

    /**
     * <p>The ID of the instance to which the cloud disk is mounted.</p>
     * 
     * <strong>example:</strong>
     * <p>i-5t77rb0yoz79m28ku60sx****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The sorting parameter. Example format: {&quot;EnsRegionId&quot;:&quot;desc&quot;}. By default, the results are sorted in descending order of edge zone ID.</p>
     * 
     * <strong>example:</strong>
     * <p>{ &quot;DiskNameSort&quot;:&quot;desc&quot;,&quot;EnsRegionIdSort&quot;:&quot;asc&quot; }</p>
     */
    @NameInMap("OrderByParams")
    public String orderByParams;

    /**
     * <p>The page number of the query list. Pages start from <strong>1</strong>.</p>
     * <p>Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public String pageNumber;

    /**
     * <p>The number of entries per page in a paged query. Maximum value: <strong>50</strong>.</p>
     * <p>Default value: <strong>10</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public String pageSize;

    /**
     * <p>The ID of the snapshot.</p>
     * 
     * <strong>example:</strong>
     * <p>s-897654321****</p>
     */
    @NameInMap("SnapshotId")
    public String snapshotId;

    /**
     * <p>The status of the cloud disk. Valid values:</p>
     * <ul>
     * <li>In-use: in use</li>
     * <li>Available: available for mounting</li>
     * <li>Attaching: being mounted</li>
     * <li>Detaching: being unmounted</li>
     * <li>Creating: being created</li>
     * <li>ReIniting: being reset</li>
     * <li>Deleting: being released</li>
     * <li>Deleted: released</li>
     * <li>Expiring: expiring</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Available</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The type of the cloud disk. Valid values:</p>
     * <ul>
     * <li>system: system cloud disk</li>
     * <li>data: data cloud disk</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>system</p>
     */
    @NameInMap("Type")
    public String type;

    public static DescribeDisksRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeDisksRequest self = new DescribeDisksRequest();
        return TeaModel.build(map, self);
    }

    public DescribeDisksRequest setCategory(String category) {
        this.category = category;
        return this;
    }
    public String getCategory() {
        return this.category;
    }

    public DescribeDisksRequest setDiskChargeType(String diskChargeType) {
        this.diskChargeType = diskChargeType;
        return this;
    }
    public String getDiskChargeType() {
        return this.diskChargeType;
    }

    public DescribeDisksRequest setDiskId(String diskId) {
        this.diskId = diskId;
        return this;
    }
    public String getDiskId() {
        return this.diskId;
    }

    public DescribeDisksRequest setDiskIds(String diskIds) {
        this.diskIds = diskIds;
        return this;
    }
    public String getDiskIds() {
        return this.diskIds;
    }

    public DescribeDisksRequest setDiskName(String diskName) {
        this.diskName = diskName;
        return this;
    }
    public String getDiskName() {
        return this.diskName;
    }

    public DescribeDisksRequest setDiskType(String diskType) {
        this.diskType = diskType;
        return this;
    }
    public String getDiskType() {
        return this.diskType;
    }

    public DescribeDisksRequest setEnsRegionId(String ensRegionId) {
        this.ensRegionId = ensRegionId;
        return this;
    }
    public String getEnsRegionId() {
        return this.ensRegionId;
    }

    public DescribeDisksRequest setEnsRegionIds(String ensRegionIds) {
        this.ensRegionIds = ensRegionIds;
        return this;
    }
    public String getEnsRegionIds() {
        return this.ensRegionIds;
    }

    public DescribeDisksRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeDisksRequest setOrderByParams(String orderByParams) {
        this.orderByParams = orderByParams;
        return this;
    }
    public String getOrderByParams() {
        return this.orderByParams;
    }

    public DescribeDisksRequest setPageNumber(String pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public String getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDisksRequest setPageSize(String pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public String getPageSize() {
        return this.pageSize;
    }

    public DescribeDisksRequest setSnapshotId(String snapshotId) {
        this.snapshotId = snapshotId;
        return this;
    }
    public String getSnapshotId() {
        return this.snapshotId;
    }

    public DescribeDisksRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeDisksRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
