// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditStorageUsageResponseBody extends TeaModel {
    /**
     * <p>The billing eligibility frozen for the hour.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Billable")
    public Boolean billable;

    /**
     * <p>The most recently sampled billable bytes. This value is not the billed amount.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BillableStorageBytes")
    public Long billableStorageBytes;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-example</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The end time of the attributed hour in UNIX seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("HourEndUtc")
    public Long hourEndUtc;

    /**
     * <p>The start time of the attributed hour in UNIX seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("HourStartUtc")
    public Long hourStartUtc;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000000</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The actual end time of the sampling in UNIX seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SampleFinishedAtUtc")
    public Long sampleFinishedAtUtc;

    /**
     * <p>The actual start time of the sampling in UNIX seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SampleStartedAtUtc")
    public Long sampleStartedAtUtc;

    /**
     * <p>The account sealing time in UNIX seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SealedAtUtc")
    public Long sealedAtUtc;

    /**
     * <p>The total physical bytes of data. This field is empty when data collection is pending.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("StorageBytes")
    public Long storageBytes;

    /**
     * <p>PENDING/CURRENT/STALE</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("UsageStatus")
    public String usageStatus;

    public static DescribeAuditStorageUsageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditStorageUsageResponseBody self = new DescribeAuditStorageUsageResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAuditStorageUsageResponseBody setBillable(Boolean billable) {
        this.billable = billable;
        return this;
    }
    public Boolean getBillable() {
        return this.billable;
    }

    public DescribeAuditStorageUsageResponseBody setBillableStorageBytes(Long billableStorageBytes) {
        this.billableStorageBytes = billableStorageBytes;
        return this;
    }
    public Long getBillableStorageBytes() {
        return this.billableStorageBytes;
    }

    public DescribeAuditStorageUsageResponseBody setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public DescribeAuditStorageUsageResponseBody setHourEndUtc(Long hourEndUtc) {
        this.hourEndUtc = hourEndUtc;
        return this;
    }
    public Long getHourEndUtc() {
        return this.hourEndUtc;
    }

    public DescribeAuditStorageUsageResponseBody setHourStartUtc(Long hourStartUtc) {
        this.hourStartUtc = hourStartUtc;
        return this;
    }
    public Long getHourStartUtc() {
        return this.hourStartUtc;
    }

    public DescribeAuditStorageUsageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeAuditStorageUsageResponseBody setSampleFinishedAtUtc(Long sampleFinishedAtUtc) {
        this.sampleFinishedAtUtc = sampleFinishedAtUtc;
        return this;
    }
    public Long getSampleFinishedAtUtc() {
        return this.sampleFinishedAtUtc;
    }

    public DescribeAuditStorageUsageResponseBody setSampleStartedAtUtc(Long sampleStartedAtUtc) {
        this.sampleStartedAtUtc = sampleStartedAtUtc;
        return this;
    }
    public Long getSampleStartedAtUtc() {
        return this.sampleStartedAtUtc;
    }

    public DescribeAuditStorageUsageResponseBody setSealedAtUtc(Long sealedAtUtc) {
        this.sealedAtUtc = sealedAtUtc;
        return this;
    }
    public Long getSealedAtUtc() {
        return this.sealedAtUtc;
    }

    public DescribeAuditStorageUsageResponseBody setStorageBytes(Long storageBytes) {
        this.storageBytes = storageBytes;
        return this;
    }
    public Long getStorageBytes() {
        return this.storageBytes;
    }

    public DescribeAuditStorageUsageResponseBody setUsageStatus(String usageStatus) {
        this.usageStatus = usageStatus;
        return this;
    }
    public String getUsageStatus() {
        return this.usageStatus;
    }

}
