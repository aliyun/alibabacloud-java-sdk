// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAuditStorageUsageRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-example</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    public static DescribeAuditStorageUsageRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAuditStorageUsageRequest self = new DescribeAuditStorageUsageRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAuditStorageUsageRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

}
