// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class CreateDatabaseRequest extends TeaModel {
    /**
     * <p>The name of the account that is authorized to access the database. You can call the <a href="https://help.aliyun.com/document_detail/98107.html">DescribeAccounts</a> operation to query account information.</p>
     * <blockquote>
     * <ul>
     * <li>Only standard accounts are supported. A privileged account has all permissions on the database by default and does not require authorization.</li>
     * <li>This parameter is required if the cluster is a PolarDB for PostgreSQL (Compatible with Oracle) or PolarDB for PostgreSQL cluster. This parameter is optional if the cluster is a PolarDB for MySQL cluster.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>testacc</p>
     */
    @NameInMap("AccountName")
    public String accountName;

    /**
     * <p>The permissions of the account. Valid values:</p>
     * <ul>
     * <li><strong>ReadWrite</strong>: read and write. </li>
     * <li><strong>ReadOnly</strong>: read-only. </li>
     * <li><strong>DMLOnly</strong>: DML-only. </li>
     * <li><strong>DDLOnly</strong>: DDL-only.  </li>
     * <li><strong>ReadIndex</strong>: read-only and index.</li>
     * </ul>
     * <p>If you do not specify this parameter, the default value is <strong>ReadWrite</strong>.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter takes effect only when <strong>AccountName</strong> is not empty.</li>
     * <li>This parameter is optional for PolarDB for PostgreSQL (Compatible with Oracle), PolarDB for PostgreSQL, and PolarDB for MySQL clusters. If <strong>AccountName</strong> is specified, the account becomes the owner of the created database.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ReadWrite</p>
     */
    @NameInMap("AccountPrivilege")
    public String accountPrivilege;

    /**
     * <p>The character set. For information about the valid values of the character set, see <a href="https://help.aliyun.com/document_detail/99716.html">Character sets</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>utf8</p>
     */
    @NameInMap("CharacterSetName")
    public String characterSetName;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the token, but you must make sure that the token is unique among different requests. The token can contain only ASCII characters and is case-sensitive. It can be up to 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>123e4567-e89b-12d3-a456-426655440000</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The locale settings used to specify the collation of the new database.</p>
     * <blockquote>
     * <ul>
     * <li>The locale must be compatible with the character set specified by the <strong>CharacterSetName</strong> parameter.</li>
     * <li>This parameter is required if the cluster is a PolarDB for PostgreSQL (Compatible with Oracle) or PolarDB for PostgreSQL cluster. This parameter is optional if the cluster is a PolarDB for MySQL cluster.
     * To view the valid values of this parameter, log on to the PolarDB console, go to the <strong>Databases</strong> tab on the <strong>Configuration and Management</strong> page, and click <strong>Create Database</strong>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>C</p>
     */
    @NameInMap("Collate")
    public String collate;

    /**
     * <p>The locale settings used to specify the character classification of the database.</p>
     * <blockquote>
     * <ul>
     * <li>The locale must be compatible with the character set specified by the <strong>CharacterSetName</strong> parameter.</li>
     * <li>The value must be the same as the value of <strong>Collate</strong>.</li>
     * <li>This parameter is required if the cluster is a PolarDB for PostgreSQL (Compatible with Oracle) or PolarDB for PostgreSQL cluster. This parameter is optional if the cluster is a PolarDB for MySQL cluster.
     * To view the valid values of this parameter, log on to the PolarDB console, go to the <strong>Databases</strong> tab on the <strong>Configuration and Management</strong> page, and click <strong>Create Database</strong>.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>C</p>
     */
    @NameInMap("Ctype")
    public String ctype;

    /**
     * <p>The ID of the cluster.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-**************</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The description of the database. The description must meet the following requirements: </p>
     * <ul>
     * <li>It cannot start with <code>http://</code> or <code>https://</code>. </li>
     * <li>It must be 2 to 256 characters in length.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is required if the cluster is a PolarDB for PostgreSQL (Compatible with Oracle) or PolarDB for PostgreSQL cluster. This parameter is optional if the cluster is a PolarDB for MySQL cluster.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>testdesc</p>
     */
    @NameInMap("DBDescription")
    public String DBDescription;

    /**
     * <p>The name of the database. The name must meet the following requirements:</p>
     * <ul>
     * <li>It can contain lowercase letters, digits, hyphens (-), and underscores (_).</li>
     * <li>It must start with a letter and end with a letter or digit. It can be up to 64 characters in length.</li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>An underscore (_) counts as two characters.</li>
     * <li>Do not use reserved keywords as the database name, such as <code>test</code> and <code>mysql</code>.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testDB</p>
     */
    @NameInMap("DBName")
    public String DBName;

    /**
     * <p>Specifies whether to perform only a dry run. Valid values: true and false. Default value: false. If you set this parameter to true, the system checks your identity and permissions, request parameters, destination cluster, engine-related parameters, and database name availability. If the dry run succeeds, the system returns the DryRunOperation error code and does not perform actual resource changes or tasks. If the dry run fails, the system returns a corresponding error code, such as InvalidDBName.Malformed. For example, if DryRun is set to true and the checks succeed, the system returns Code=DryRunOperation. If the checks fail, the system returns Code=InvalidDBName.Malformed. A dry run does not cover all quota, dependency, or conflict checks in the actual execution phase. Passing a dry run does not guarantee the success of the subsequent actual execution. If you set this parameter to false, the request is executed normally.</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static CreateDatabaseRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDatabaseRequest self = new CreateDatabaseRequest();
        return TeaModel.build(map, self);
    }

    public CreateDatabaseRequest setAccountName(String accountName) {
        this.accountName = accountName;
        return this;
    }
    public String getAccountName() {
        return this.accountName;
    }

    public CreateDatabaseRequest setAccountPrivilege(String accountPrivilege) {
        this.accountPrivilege = accountPrivilege;
        return this;
    }
    public String getAccountPrivilege() {
        return this.accountPrivilege;
    }

    public CreateDatabaseRequest setCharacterSetName(String characterSetName) {
        this.characterSetName = characterSetName;
        return this;
    }
    public String getCharacterSetName() {
        return this.characterSetName;
    }

    public CreateDatabaseRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateDatabaseRequest setCollate(String collate) {
        this.collate = collate;
        return this;
    }
    public String getCollate() {
        return this.collate;
    }

    public CreateDatabaseRequest setCtype(String ctype) {
        this.ctype = ctype;
        return this;
    }
    public String getCtype() {
        return this.ctype;
    }

    public CreateDatabaseRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public CreateDatabaseRequest setDBDescription(String DBDescription) {
        this.DBDescription = DBDescription;
        return this;
    }
    public String getDBDescription() {
        return this.DBDescription;
    }

    public CreateDatabaseRequest setDBName(String DBName) {
        this.DBName = DBName;
        return this;
    }
    public String getDBName() {
        return this.DBName;
    }

    public CreateDatabaseRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public CreateDatabaseRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public CreateDatabaseRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateDatabaseRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateDatabaseRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
