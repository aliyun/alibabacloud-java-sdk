// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class CreateDatabaseRequest extends TeaModel {
    /**
     * <p>The character set.</p>
     * <p>For valid values, see References <a href="url">https://www.postgresql.org/docs/current/multibyte.html</a>.</p>
     * <p>Default value: UTF8.</p>
     * 
     * <strong>example:</strong>
     * <p>UTF8</p>
     */
    @NameInMap("CharacterSetName")
    public String characterSetName;

    /**
     * <p>The collation parameter of the database, which specifies the string comparison and sorting rules.</p>
     * <blockquote>
     * <ul>
     * <li>The locale must be compatible with the character set specified by the CharacterSetName parameter.</li>
     * <li>Valid values for Collate: You can run the <code>SELECT DISTINCT collname FROM pg_collation;</code> command to query the valid values. If this parameter is not specified, the default value is en_US.utf8.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>en_US.utf8</p>
     */
    @NameInMap("Collate")
    public String collate;

    /**
     * <p>The character type parameter of the database, which specifies the character classification and case conversion rules.</p>
     * <blockquote>
     * <ul>
     * <li>The locale must be compatible with the character set specified by the CharacterSetName parameter.</li>
     * <li>You can run the <code>SELECT DISTINCT collctype FROM pg_collation;</code> command to query the valid values. If this parameter is not specified, the default value is en_US.utf8.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>en_US.utf8</p>
     */
    @NameInMap("Ctype")
    public String ctype;

    /**
     * <p>The instance ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to query the details of all AnalyticDB for PostgreSQL instances in a specific region, including the instance IDs.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-xxxxxxxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The name of the database. The name must meet the following requirements:</p>
     * <ul>
     * <li>It can contain only letters, digits, and underscores (_).</li>
     * <li>It must start with a letter.</li>
     * <li>It can be up to 63 characters in length.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test01</p>
     */
    @NameInMap("DatabaseName")
    public String databaseName;

    /**
     * <p>The description of the database.</p>
     * <ul>
     * <li><p>It must start with a Chinese character or a letter.</p>
     * </li>
     * <li><p>It cannot start with http:// or https://.</p>
     * </li>
     * <li><p>It can contain Chinese characters, letters, underscores (_), hyphens (-), and digits.</p>
     * </li>
     * <li><p>It must be 2 to 256 characters in length.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>A user management database storing customer profiles.</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The owner of the table.</p>
     * <ul>
     * <li><p>It can contain only lowercase letters, digits, and underscores (_).</p>
     * </li>
     * <li><p>It must start with a lowercase letter and end with a lowercase letter or a digit.</p>
     * </li>
     * <li><p>It cannot start with gp.</p>
     * </li>
     * <li><p>It must be 2 to 16 characters in length.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testadb</p>
     */
    @NameInMap("Owner")
    public String owner;

    public static CreateDatabaseRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDatabaseRequest self = new CreateDatabaseRequest();
        return TeaModel.build(map, self);
    }

    public CreateDatabaseRequest setCharacterSetName(String characterSetName) {
        this.characterSetName = characterSetName;
        return this;
    }
    public String getCharacterSetName() {
        return this.characterSetName;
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

    public CreateDatabaseRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public CreateDatabaseRequest setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public CreateDatabaseRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateDatabaseRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

}
