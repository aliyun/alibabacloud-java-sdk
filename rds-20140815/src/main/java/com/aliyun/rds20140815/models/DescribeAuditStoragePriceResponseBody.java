// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditStoragePriceResponseBody extends TeaModel {
    /**
     * <p>The billing eligibility frozen for the hour to which the sample belongs. This field is returned only when a usage sample exists and does not indicate the current activation status.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Billable")
    public Boolean billable;

    /**
     * <p>The billable storage bytes in the latest sample. If AssumedStorageGB is not specified, this value is divided by 2^30 to serve as the estimated capacity. This is not a billing amount.</p>
     * 
     * <strong>example:</strong>
     * <p>1073741824</p>
     */
    @NameInMap("BillableStorageBytes")
    public Long billableStorageBytes;

    /**
     * <p>The currency of the catalog price. Valid values: CNY for the Chinese site and USD for the international site. The currency is determined by the site of the calling account and the actual quote, and is not converted based on the browser language.</p>
     * 
     * <strong>example:</strong>
     * <p>CNY</p>
     */
    @NameInMap("Currency")
    public String currency;

    /**
     * <p>The ID of the queried instance.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-example</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The estimation duration for this request, in hours. Default value: 24. Valid values: 1 to 8760.</p>
     * 
     * <strong>example:</strong>
     * <p>720</p>
     */
    @NameInMap("EstimateHours")
    public Integer estimateHours;

    /**
     * <p>The source of the estimated capacity. Valid values:</p>
     * <ul>
     * <li>ASSUMED: Uses the AssumedStorageGB value from the request.</li>
     * <li>LATEST_SAMPLE: Uses the latest billable usage sample.</li>
     * <li>NONE: No estimated capacity is available, and the cost is not returned.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>ASSUMED</p>
     */
    @NameInMap("EstimateSource")
    public String estimateSource;

    /**
     * <p>The linear estimated cost when the capacity remains constant, represented as a decimal string. The value is calculated as EstimatedStorageGB × UnitPrice × EstimateHours, and the currency is specified by Currency. This is not a billed or discounted price. This field is omitted if the price is unavailable or no capacity is available.</p>
     * 
     * <strong>example:</strong>
     * <p>0.27</p>
     */
    @NameInMap("EstimatedCost")
    public String estimatedCost;

    /**
     * <p>The capacity used for this estimation, represented as a decimal string, in GB. If EstimateSource is ASSUMED, this is the requested value. If EstimateSource is LATEST_SAMPLE, this is BillableStorageBytes divided by 2^30. This field is omitted if no capacity is available.</p>
     * 
     * <strong>example:</strong>
     * <p>1.5</p>
     */
    @NameInMap("EstimatedStorageGB")
    public String estimatedStorageGB;

    /**
     * <p>The end time of the hour to which the usage belongs. The value is a UTC UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796914800</p>
     */
    @NameInMap("HourEndUtc")
    public Long hourEndUtc;

    /**
     * <p>The start time of the hour to which the usage belongs. The value is a UTC UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796911200</p>
     */
    @NameInMap("HourStartUtc")
    public Long hourStartUtc;

    /**
     * <p>The price availability status. Valid values:</p>
     * <ul>
     * <li>AVAILABLE: The catalog unit price is retrieved.</li>
     * <li>UNAVAILABLE: The price is temporarily unavailable. When the value is UNAVAILABLE, the Currency, UnitPrice, PriceUnit, and EstimatedCost fields are omitted, and a zero price is not returned. The retrieved usage fields are still retained.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>AVAILABLE</p>
     */
    @NameInMap("PriceStatus")
    public String priceStatus;

    /**
     * <p>The unit of the catalog unit price. Valid values: CNY/(GB<em>hour) and USD/(GB</em>hour). 1 GB = 2^30 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>CNY/(GB*hour)</p>
     */
    @NameInMap("PriceUnit")
    public String priceUnit;

    /**
     * <p>The region where the instance resides. This region is consistent with the RDS endpoint used for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000000</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The actual completion time of the sampling. The value is a UTC UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796915894</p>
     */
    @NameInMap("SampleFinishedAtUtc")
    public Long sampleFinishedAtUtc;

    /**
     * <p>The actual start time of the sampling. The value is a UTC UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796915892</p>
     */
    @NameInMap("SampleStartedAtUtc")
    public Long sampleStartedAtUtc;

    /**
     * <p>The time when the billing settlement for the hour to which the usage belongs is completed. The value is a UTC UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796915903</p>
     */
    @NameInMap("SealedAtUtc")
    public Long sealedAtUtc;

    /**
     * <p>The total physical storage bytes of all data files in the latest sample. This field is not returned if no sample is available. This is not a cost value.</p>
     * 
     * <strong>example:</strong>
     * <p>1073741824</p>
     */
    @NameInMap("StorageBytes")
    public Long storageBytes;

    /**
     * <p>The catalog unit price for SQL asset storage, represented as a decimal string. For the unit, see PriceUnit. This is not the discounted transaction price.</p>
     * 
     * <strong>example:</strong>
     * <p>0.00025</p>
     */
    @NameInMap("UnitPrice")
    public String unitPrice;

    /**
     * <p>The usage sample status. Valid values:</p>
     * <ul>
     * <li>PENDING: No sample has been collected. This does not indicate zero usage.</li>
     * <li>CURRENT: The latest sample.</li>
     * <li>STALE: The latest sample has expired.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CURRENT</p>
     */
    @NameInMap("UsageStatus")
    public String usageStatus;

    public static DescribeAuditStoragePriceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditStoragePriceResponseBody self = new DescribeAuditStoragePriceResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAuditStoragePriceResponseBody setBillable(Boolean billable) {
        this.billable = billable;
        return this;
    }
    public Boolean getBillable() {
        return this.billable;
    }

    public DescribeAuditStoragePriceResponseBody setBillableStorageBytes(Long billableStorageBytes) {
        this.billableStorageBytes = billableStorageBytes;
        return this;
    }
    public Long getBillableStorageBytes() {
        return this.billableStorageBytes;
    }

    public DescribeAuditStoragePriceResponseBody setCurrency(String currency) {
        this.currency = currency;
        return this;
    }
    public String getCurrency() {
        return this.currency;
    }

    public DescribeAuditStoragePriceResponseBody setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public DescribeAuditStoragePriceResponseBody setEstimateHours(Integer estimateHours) {
        this.estimateHours = estimateHours;
        return this;
    }
    public Integer getEstimateHours() {
        return this.estimateHours;
    }

    public DescribeAuditStoragePriceResponseBody setEstimateSource(String estimateSource) {
        this.estimateSource = estimateSource;
        return this;
    }
    public String getEstimateSource() {
        return this.estimateSource;
    }

    public DescribeAuditStoragePriceResponseBody setEstimatedCost(String estimatedCost) {
        this.estimatedCost = estimatedCost;
        return this;
    }
    public String getEstimatedCost() {
        return this.estimatedCost;
    }

    public DescribeAuditStoragePriceResponseBody setEstimatedStorageGB(String estimatedStorageGB) {
        this.estimatedStorageGB = estimatedStorageGB;
        return this;
    }
    public String getEstimatedStorageGB() {
        return this.estimatedStorageGB;
    }

    public DescribeAuditStoragePriceResponseBody setHourEndUtc(Long hourEndUtc) {
        this.hourEndUtc = hourEndUtc;
        return this;
    }
    public Long getHourEndUtc() {
        return this.hourEndUtc;
    }

    public DescribeAuditStoragePriceResponseBody setHourStartUtc(Long hourStartUtc) {
        this.hourStartUtc = hourStartUtc;
        return this;
    }
    public Long getHourStartUtc() {
        return this.hourStartUtc;
    }

    public DescribeAuditStoragePriceResponseBody setPriceStatus(String priceStatus) {
        this.priceStatus = priceStatus;
        return this;
    }
    public String getPriceStatus() {
        return this.priceStatus;
    }

    public DescribeAuditStoragePriceResponseBody setPriceUnit(String priceUnit) {
        this.priceUnit = priceUnit;
        return this;
    }
    public String getPriceUnit() {
        return this.priceUnit;
    }

    public DescribeAuditStoragePriceResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeAuditStoragePriceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeAuditStoragePriceResponseBody setSampleFinishedAtUtc(Long sampleFinishedAtUtc) {
        this.sampleFinishedAtUtc = sampleFinishedAtUtc;
        return this;
    }
    public Long getSampleFinishedAtUtc() {
        return this.sampleFinishedAtUtc;
    }

    public DescribeAuditStoragePriceResponseBody setSampleStartedAtUtc(Long sampleStartedAtUtc) {
        this.sampleStartedAtUtc = sampleStartedAtUtc;
        return this;
    }
    public Long getSampleStartedAtUtc() {
        return this.sampleStartedAtUtc;
    }

    public DescribeAuditStoragePriceResponseBody setSealedAtUtc(Long sealedAtUtc) {
        this.sealedAtUtc = sealedAtUtc;
        return this;
    }
    public Long getSealedAtUtc() {
        return this.sealedAtUtc;
    }

    public DescribeAuditStoragePriceResponseBody setStorageBytes(Long storageBytes) {
        this.storageBytes = storageBytes;
        return this;
    }
    public Long getStorageBytes() {
        return this.storageBytes;
    }

    public DescribeAuditStoragePriceResponseBody setUnitPrice(String unitPrice) {
        this.unitPrice = unitPrice;
        return this;
    }
    public String getUnitPrice() {
        return this.unitPrice;
    }

    public DescribeAuditStoragePriceResponseBody setUsageStatus(String usageStatus) {
        this.usageStatus = usageStatus;
        return this;
    }
    public String getUsageStatus() {
        return this.usageStatus;
    }

}
