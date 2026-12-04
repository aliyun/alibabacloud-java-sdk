// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifyDBInstanceConfigRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request and prevent duplicate submissions. You can use the client to generate the token. The token must be unique across different requests and can be up to 64 ASCII characters in length. The token cannot contain non-ASCII characters.</p>
     * 
     * <strong>example:</strong>
     * <p>6000170000591aed949d0f****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The name of the configuration item to be modified. This parameter must be used together with the ConfigValue parameter.</p>
     * <details>
     * <summary>Configuration items for ApsaraDB RDS for PostgreSQL</summary>
     * 
     * <ul>
     * <li><strong>pgbouncer</strong>: modifies the PgBouncer feature.</li>
     * <li><strong>encryptionKey</strong>: modifies the cloud disk encryption feature.</li>
     * <li><strong>duckdb_create_databases</strong>: configures databases on the primary instance as DuckDB column store databases in batches.</li>
     * <li><strong>duckdb_prepare_dependency</strong>: configures the primary instance with one click so that its parameters and minor engine version meet the <a href="https://help.aliyun.com/document_detail/2977241.html">prerequisites</a> for creating a DuckDB-based analytical instance. If read-only instances have been created for the primary instance, the read-only instances are also modified in synchronization.</li>
     * <li><strong>enable_db_visible_by_connect_rls</strong>: enables CONNECT RLS to control database visibility for the instance.</li>
     * <li><strong>set_db_visible_by_connect_rls</strong>: enables CONNECT RLS to control database visibility for a database. This parameter can be invoked only after CONNECT RLS is enabled for the instance.</li>
     * </ul>
     * </details>
     * 
     * <details>
     * <summary>Configuration items for ApsaraDB RDS for SQL Server</summary>
     * 
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <ul>
     * <li><strong>clear_errorlog</strong>: clears error logs.</li>
     * <li><strong>encryptionKey</strong>: modifies the cloud disk encryption feature. This feature is not supported for serverless instances and the shared instance type.</li>
     * </ul>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li><strong>backup_recovery_model</strong>: enables the simple recovery model. Only Basic Edition instances support this feature. <strong>This feature does not support shutdown after it is enabled</strong>.</li>
     * <li><strong>clear_errorlog</strong>: clears error logs.</li>
     * <li><strong>encryptionKey</strong>: modifies the cloud disk encryption feature. This feature is not supported for serverless instances and the shared instance type.</li>
     * </ul>
     * </details>
     * 
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pgbouncer</p>
     */
    @NameInMap("ConfigName")
    public String configName;

    /**
     * <p>The value of the configuration item to be modified. This parameter must be used together with the ConfigName parameter.</p>
     * <details>
     * <summary>Values of configuration items for ApsaraDB RDS for PostgreSQL</summary>
     * 
     * <ul>
     * <li>PgBouncer feature: <strong>true</strong> (enable) and <strong>false</strong> (disable).</li>
     * <li>Cloud disk encryption feature:<ul>
     * <li><strong>ServiceKey</strong>: uses an automatically service key, which is the default service customer master key (CMK) managed by ApsaraDB RDS, to enable cloud disk encryption.</li>
     * <li><strong><Key></strong>: uses a custom key to enable cloud disk encryption or replace the current key. Example: <code>494c98ce-f2b5-48ab-96ab-36c986b6****</code>.</li>
     * <li><strong>disabled</strong>: disables cloud disk encryption.</li>
     * </ul>
     * </li>
     * <li>One-click repair of prerequisites for creating a DuckDB-based analytical instance: <strong>duckdb_prepare_dependency</strong>.</li>
     * <li>Batch configuration of databases on the primary instance as DuckDB column store databases. The value is a JSON string. Example: <code>{&quot;dbNames&quot;: &quot;db1,db2,db3&quot;, &quot;accountName&quot;: &quot;yourSuperAccountName&quot;}</code>. Parameters:<ul>
     * <li><strong>dbNames</strong>: the names of the databases to be converted to DuckDB column store databases. Separate multiple database names with commas (,).</li>
     * <li><strong>accountName</strong>: the privileged account. You need to configure only one privileged account.</li>
     * </ul>
     * </li>
     * <li>Enable CONNECT RLS to control database visibility for the instance: <strong>true</strong> (enable).</li>
     * <li>Enable CONNECT RLS to control database visibility for a database: the <strong>names of the databases</strong> controlled by CONNECT RLS. Separate multiple database names with commas (,). Example: <strong>testdb1,testdb2</strong>. When a client connects to a database for which CONNECT RLS is enabled, the database list is correctly displayed based on whether the client has the CONNECT permission on other databases.</details>
     * <details>
     * <summary>Values of configuration items for ApsaraDB RDS for SQL Server</summary></li>
     * </ul>
     * <p>&lt;props=&quot;intl&quot;&gt;</p>
     * <ul>
     * <li>Error log cleanup feature: <strong>1</strong> (confirm cleanup).</li>
     * <li>Cloud disk encryption feature (<strong>this feature cannot be disabled after it is enabled</strong>):<ul>
     * <li><strong>serviceKey</strong>: uses an automatically service key, which is the default service CMK managed by ApsaraDB RDS, to enable cloud disk encryption.</li>
     * <li><strong><Key></strong>: uses a custom key to enable cloud disk encryption or replace the current key. Example: <code>494c98ce-f2b5-48ab-96ab-36c986b6****</code>.</li>
     * </ul>
     * </li>
     * </ul>
     * <p>&lt;props=&quot;china&quot;&gt;</p>
     * <ul>
     * <li>Simple recovery model feature: <strong>simple</strong> (enable simple recovery).</li>
     * <li>Error log cleanup feature: <strong>1</strong> (confirm cleanup).</li>
     * <li>Cloud disk encryption feature (<strong>this feature cannot be disabled after it is enabled</strong>):<ul>
     * <li><strong>serviceKey</strong>: uses an automatically service key, which is the default service CMK managed by ApsaraDB RDS, to enable cloud disk encryption.</li>
     * <li><strong><Key></strong>: uses a custom key to enable cloud disk encryption or replace the current key. Example: <code>494c98ce-f2b5-48ab-96ab-36c986b6****</code>.</li>
     * </ul>
     * </li>
     * </ul>
     * </details>
     * 
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ConfigValue")
    public String configValue;

    /**
     * <p>The instance ID. You can call the DescribeDBInstances operation to query the ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pgm-2ze****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The resource group ID. You can call the DescribeDBInstanceAttribute operation to query the ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-bp67acfmxazb4p****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The time when the modification is executed. Perform the specification change during off-peak hours. Specify the time in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format. The time must be in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2025-05-06T09:24:00Z</p>
     */
    @NameInMap("SwitchTime")
    public String switchTime;

    /**
     * <p>The switching time. Valid values:</p>
     * <ul>
     * <li><strong>Immediate</strong>: takes effect immediately.</li>
     * <li><strong>MaintainTime</strong>: takes effect within the maintenance window. You can call the ModifyDBInstanceMaintainTime operation to modify the maintenance window.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Immediate</p>
     */
    @NameInMap("SwitchTimeMode")
    public String switchTimeMode;

    public static ModifyDBInstanceConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyDBInstanceConfigRequest self = new ModifyDBInstanceConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyDBInstanceConfigRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ModifyDBInstanceConfigRequest setConfigName(String configName) {
        this.configName = configName;
        return this;
    }
    public String getConfigName() {
        return this.configName;
    }

    public ModifyDBInstanceConfigRequest setConfigValue(String configValue) {
        this.configValue = configValue;
        return this;
    }
    public String getConfigValue() {
        return this.configValue;
    }

    public ModifyDBInstanceConfigRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifyDBInstanceConfigRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public ModifyDBInstanceConfigRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifyDBInstanceConfigRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ModifyDBInstanceConfigRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ModifyDBInstanceConfigRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ModifyDBInstanceConfigRequest setSwitchTime(String switchTime) {
        this.switchTime = switchTime;
        return this;
    }
    public String getSwitchTime() {
        return this.switchTime;
    }

    public ModifyDBInstanceConfigRequest setSwitchTimeMode(String switchTimeMode) {
        this.switchTimeMode = switchTimeMode;
        return this;
    }
    public String getSwitchTimeMode() {
        return this.switchTimeMode;
    }

}
