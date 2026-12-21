// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditStoragePriceRequest extends TeaModel {
    /**
     * <p>The assumed storage capacity used for estimation, in GB. 1 GB equals 2^30 bytes. Valid values: 0 to 1000000000, with up to 9 decimal places. If this parameter is not specified, the latest billable usage sample is used. If no sample is available, no estimated amount is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1.5</p>
     */
    @NameInMap("AssumedStorageGB")
    public Float assumedStorageGB;

    /**
     * <p>The commodity code of the ApsaraDB RDS instance to be purchased. This parameter and DBInstanceId are mutually exclusive. For the China site, supported values include rds, bards, rords, rds_rordspre_public_cn, and rds_serverless_public_cn. For the international site, the corresponding _intl commodities are supported. Use the actual commodity from the buy page. The account site is determined by the gateway identity.</p>
     * 
     * <strong>example:</strong>
     * <p>bards</p>
     */
    @NameInMap("CommodityCode")
    public String commodityCode;

    /**
     * <p>The ID of the instance. The instance must be an ApsaraDB RDS for MySQL instance that is owned by or authorized for the current caller. The region is determined by the access domain name. Example: rm-example.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-example</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The estimation duration, in hours. Valid values: 1 to 8760. Default value: 24. This parameter specifies the estimation interval assuming constant capacity, not the actual billing cycle.</p>
     * 
     * <strong>example:</strong>
     * <p>720</p>
     */
    @NameInMap("EstimateHours")
    public Integer estimateHours;

    public static DescribeAuditStoragePriceRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditStoragePriceRequest self = new DescribeAuditStoragePriceRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAuditStoragePriceRequest setAssumedStorageGB(Float assumedStorageGB) {
        this.assumedStorageGB = assumedStorageGB;
        return this;
    }
    public Float getAssumedStorageGB() {
        return this.assumedStorageGB;
    }

    public DescribeAuditStoragePriceRequest setCommodityCode(String commodityCode) {
        this.commodityCode = commodityCode;
        return this;
    }
    public String getCommodityCode() {
        return this.commodityCode;
    }

    public DescribeAuditStoragePriceRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public DescribeAuditStoragePriceRequest setEstimateHours(Integer estimateHours) {
        this.estimateHours = estimateHours;
        return this;
    }
    public Integer getEstimateHours() {
        return this.estimateHours;
    }

}
