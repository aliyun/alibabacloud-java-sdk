// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class ModifyPGHbaConfigRequest extends TeaModel {
    /**
     * <p>The reserved parameter. No configuration is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The instance ID. You can call the DescribeDBInstances operation to query the instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pgm-bp1lymyn1v3i****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The list of AD domain service information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("HbaItem")
    public java.util.List<ModifyPGHbaConfigRequestHbaItem> hbaItem;

    /**
     * <p>The configuration type. You can use one of the following methods to modify the Active Directory (AD) domain service information.</p>
     * <ul>
     * <li><strong>add</strong>: Adds one or more records. The PriorityId parameter of the new records cannot be the same as that of existing records.</li>
     * <li><strong>delete</strong>: Deletes one or more records. The records whose <strong>PriorityId</strong> parameter values match the specified values are deleted from the current configuration.</li>
     * <li><strong>modify</strong>: Modifies one or more records. The records whose <strong>PriorityId</strong> parameter values match the specified values are modified in the current configuration.</li>
     * <li><strong>update</strong>: Fully updates the configuration. The current configuration is overwritten by the passed configuration.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>add</p>
     */
    @NameInMap("OpsType")
    public String opsType;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static ModifyPGHbaConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyPGHbaConfigRequest self = new ModifyPGHbaConfigRequest();
        return TeaModel.build(map, self);
    }

    public ModifyPGHbaConfigRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ModifyPGHbaConfigRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public ModifyPGHbaConfigRequest setHbaItem(java.util.List<ModifyPGHbaConfigRequestHbaItem> hbaItem) {
        this.hbaItem = hbaItem;
        return this;
    }
    public java.util.List<ModifyPGHbaConfigRequestHbaItem> getHbaItem() {
        return this.hbaItem;
    }

    public ModifyPGHbaConfigRequest setOpsType(String opsType) {
        this.opsType = opsType;
        return this;
    }
    public String getOpsType() {
        return this.opsType;
    }

    public ModifyPGHbaConfigRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public ModifyPGHbaConfigRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifyPGHbaConfigRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ModifyPGHbaConfigRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public static class ModifyPGHbaConfigRequestHbaItem extends TeaModel {
        /**
         * <p>The IP address or CIDR block from which users are allowed to access the database. A value of 0.0.0.0/0 indicates that users are allowed to access the database from all IP addresses.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0.0.0/0</p>
         */
        @NameInMap("Address")
        public String address;

        /**
         * <p>The name of the database that users are allowed to access. A value of all indicates that users are allowed to access all databases.</p>
         * <p>If you specify multiple databases, separate them with commas (,).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>all</p>
         */
        @NameInMap("Database")
        public String database;

        /**
         * <p>The subnet mask. If <strong>Address</strong> is an IP address, you can use this parameter to specify the subnet mask of the IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Mask")
        public String mask;

        /**
         * <p>The authentication method. Valid values:</p>
         * <ul>
         * <li><strong>trust</strong></li>
         * <li><strong>reject</strong></li>
         * <li><strong>scram-sha-256</strong></li>
         * <li><strong>md5</strong></li>
         * <li><strong>password</strong></li>
         * <li><strong>gss</strong></li>
         * <li><strong>sspi</strong></li>
         * <li><strong>ldap</strong></li>
         * <li><strong>radius</strong></li>
         * <li><strong>cert</strong></li>
         * <li><strong>pam</strong></li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ldap</p>
         */
        @NameInMap("Method")
        public String method;

        /**
         * <p>The optional parameters for the authentication method. In this example, LDAP authentication is used and this parameter must be configured. For more information about the parameters, see <a href="https://www.postgresql.org/docs/11/auth-methods.html">Authentication Methods</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>ldapserver=192.168.XX.XX ldapbasedn=&quot;CN=Users,DC=pgsqldomain,DC=net&quot; ldapbinddn=&quot;CN=pgadminuser,CN=Users,DC=pgsqldomain,DC=net&quot; ldapbindpasswd=&quot;Test123!&quot; ldapsearchattribute=&quot;sAMAccountName&quot;</p>
         */
        @NameInMap("Option")
        public String option;

        /**
         * <p>The priority of the record. Valid values: 0 to 10000. A value of 0 indicates the highest priority.</p>
         * <p>This parameter is used to identify each record. When you add a record, the priority cannot be the same as that of an existing record. When you modify or delete a record, the priority must be the same as the PriorityId of the existing record to match the record.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("PriorityId")
        public Integer priorityId;

        /**
         * <p>The connection type. Valid values:</p>
         * <ul>
         * <li><strong>host</strong>: The record authenticates TCP/IP connections, including SSL and non-SSL connections.</li>
         * <li><strong>hostssl</strong>: The record authenticates only TCP/IP connections established over SSL.</li>
         * <li><strong>hostnossl</strong>: The record authenticates only TCP/IP connections established without SSL.<blockquote>
         * <p>If you use the hostssl connection type, you must enable SSL encryption. For more information, see <a href="https://help.aliyun.com/document_detail/229518.html">SSL encryption</a>.</p>
         * </blockquote>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>host</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The users who are allowed to access the database. Enter the usernames of the instance. If you specify multiple users, separate them with commas (,).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ldapuser</p>
         */
        @NameInMap("User")
        public String user;

        public static ModifyPGHbaConfigRequestHbaItem build(java.util.Map<String, ?> map) throws Exception {
            ModifyPGHbaConfigRequestHbaItem self = new ModifyPGHbaConfigRequestHbaItem();
            return TeaModel.build(map, self);
        }

        public ModifyPGHbaConfigRequestHbaItem setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public ModifyPGHbaConfigRequestHbaItem setDatabase(String database) {
            this.database = database;
            return this;
        }
        public String getDatabase() {
            return this.database;
        }

        public ModifyPGHbaConfigRequestHbaItem setMask(String mask) {
            this.mask = mask;
            return this;
        }
        public String getMask() {
            return this.mask;
        }

        public ModifyPGHbaConfigRequestHbaItem setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public ModifyPGHbaConfigRequestHbaItem setOption(String option) {
            this.option = option;
            return this;
        }
        public String getOption() {
            return this.option;
        }

        public ModifyPGHbaConfigRequestHbaItem setPriorityId(Integer priorityId) {
            this.priorityId = priorityId;
            return this;
        }
        public Integer getPriorityId() {
            return this.priorityId;
        }

        public ModifyPGHbaConfigRequestHbaItem setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ModifyPGHbaConfigRequestHbaItem setUser(String user) {
            this.user = user;
            return this;
        }
        public String getUser() {
            return this.user;
        }

    }

}
