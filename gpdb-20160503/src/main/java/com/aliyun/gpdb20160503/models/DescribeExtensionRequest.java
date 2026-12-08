// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DescribeExtensionRequest extends TeaModel {
    /**
     * <p>The ID of the instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to query the details of all AnalyticDB for PostgreSQL instances in a specified region, including instance IDs.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-xxxxxxxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The name of the database.</p>
     * <ul>
     * <li><p>It can contain only letters, digits, and underscores (_).</p>
     * </li>
     * <li><p>It must start with a letter.</p>
     * </li>
     * <li><p>It cannot exceed 63 characters in length.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test01</p>
     */
    @NameInMap("DatabaseName")
    public String databaseName;

    /**
     * <p>The name of the extension.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>zhparser</p>
     */
    @NameInMap("ExtensionName")
    public String extensionName;

    public static DescribeExtensionRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeExtensionRequest self = new DescribeExtensionRequest();
        return TeaModel.build(map, self);
    }

    public DescribeExtensionRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public DescribeExtensionRequest setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public DescribeExtensionRequest setExtensionName(String extensionName) {
        this.extensionName = extensionName;
        return this;
    }
    public String getExtensionName() {
        return this.extensionName;
    }

}
