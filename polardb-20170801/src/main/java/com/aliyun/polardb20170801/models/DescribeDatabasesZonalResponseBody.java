// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeDatabasesZonalResponseBody extends TeaModel {
    /**
     * <p>The details of the databases.</p>
     */
    @NameInMap("Databases")
    public java.util.List<DescribeDatabasesZonalResponseBodyDatabases> databases;

    /**
     * <p>The maximum number of entries to return for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The query token. Set the value to the NextToken value returned from the previous API call. If no subsequent query is required, do not specify this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>212db86sca4384811e0b5e8707e******</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries returned on the current page.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("PageRecordCount")
    public Integer pageRecordCount;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>2FED790E-FB61-4721-8C1C-07C627******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeDatabasesZonalResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDatabasesZonalResponseBody self = new DescribeDatabasesZonalResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDatabasesZonalResponseBody setDatabases(java.util.List<DescribeDatabasesZonalResponseBodyDatabases> databases) {
        this.databases = databases;
        return this;
    }
    public java.util.List<DescribeDatabasesZonalResponseBodyDatabases> getDatabases() {
        return this.databases;
    }

    public DescribeDatabasesZonalResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeDatabasesZonalResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeDatabasesZonalResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDatabasesZonalResponseBody setPageRecordCount(Integer pageRecordCount) {
        this.pageRecordCount = pageRecordCount;
        return this;
    }
    public Integer getPageRecordCount() {
        return this.pageRecordCount;
    }

    public DescribeDatabasesZonalResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeDatabasesZonalResponseBodyDatabasesAccounts extends TeaModel {
        /**
         * <p>The name of the account.</p>
         * <blockquote>
         * <p>If the cluster is a PolarDB for MySQL cluster, privileged accounts are not included.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>test_acc</p>
         */
        @NameInMap("AccountName")
        public String accountName;

        /**
         * <p>The permissions of the account. Valid values:</p>
         * <ul>
         * <li><strong>ReadWrite</strong>: read and write permissions</li>
         * <li><strong>ReadOnly</strong>: read-only permissions </li>
         * <li><strong>DMLOnly</strong>: DML-only permissions</li>
         * <li><strong>DDLOnly</strong>: DDL-only permissions</li>
         * <li><strong>ReadIndex</strong>: read-only and index permissions</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ReadOnly</p>
         */
        @NameInMap("AccountPrivilege")
        public String accountPrivilege;

        /**
         * <p>The status of the account. Valid values: </p>
         * <ul>
         * <li><strong>Creating</strong>: The account is being created.</li>
         * <li><strong>Available</strong>: The account is available.</li>
         * <li><strong>Deleting</strong>: The account is being deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Available</p>
         */
        @NameInMap("AccountStatus")
        public String accountStatus;

        /**
         * <p>The authorization status. Valid values: </p>
         * <ul>
         * <li><strong>Empowering</strong>: The authorization is in progress.</li>
         * <li><strong>Empowered</strong>: The authorization is complete.</li>
         * <li><strong>Removing</strong>: The permissions are being revoked.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Empowered</p>
         */
        @NameInMap("PrivilegeStatus")
        public String privilegeStatus;

        public static DescribeDatabasesZonalResponseBodyDatabasesAccounts build(java.util.Map<String, ?> map) throws Exception {
            DescribeDatabasesZonalResponseBodyDatabasesAccounts self = new DescribeDatabasesZonalResponseBodyDatabasesAccounts();
            return TeaModel.build(map, self);
        }

        public DescribeDatabasesZonalResponseBodyDatabasesAccounts setAccountName(String accountName) {
            this.accountName = accountName;
            return this;
        }
        public String getAccountName() {
            return this.accountName;
        }

        public DescribeDatabasesZonalResponseBodyDatabasesAccounts setAccountPrivilege(String accountPrivilege) {
            this.accountPrivilege = accountPrivilege;
            return this;
        }
        public String getAccountPrivilege() {
            return this.accountPrivilege;
        }

        public DescribeDatabasesZonalResponseBodyDatabasesAccounts setAccountStatus(String accountStatus) {
            this.accountStatus = accountStatus;
            return this;
        }
        public String getAccountStatus() {
            return this.accountStatus;
        }

        public DescribeDatabasesZonalResponseBodyDatabasesAccounts setPrivilegeStatus(String privilegeStatus) {
            this.privilegeStatus = privilegeStatus;
            return this;
        }
        public String getPrivilegeStatus() {
            return this.privilegeStatus;
        }

    }

    public static class DescribeDatabasesZonalResponseBodyDatabases extends TeaModel {
        /**
         * <p>The details of the database accounts.</p>
         * <blockquote>
         * <p>If the cluster is a PolarDB for MySQL cluster, privileged accounts are not included.</p>
         * </blockquote>
         */
        @NameInMap("Accounts")
        public java.util.List<DescribeDatabasesZonalResponseBodyDatabasesAccounts> accounts;

        /**
         * <p>The name of the character set.</p>
         * 
         * <strong>example:</strong>
         * <p>utf8mb4</p>
         */
        @NameInMap("CharacterSetName")
        public String characterSetName;

        /**
         * <p>The description of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>test_des</p>
         */
        @NameInMap("DBDescription")
        public String DBDescription;

        /**
         * <p>The name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>test_db</p>
         */
        @NameInMap("DBName")
        public String DBName;

        /**
         * <p>The status of the database. Valid values: </p>
         * <ul>
         * <li><strong>Creating</strong>: The database is being created.</li>
         * <li><strong>Running</strong>: The database is running.</li>
         * <li><strong>Deleting</strong>: The database is being deleted.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("DBStatus")
        public String DBStatus;

        /**
         * <p>The type of the database engine. Valid values:</p>
         * <ul>
         * <li><strong>MySQL</strong></li>
         * <li><strong>Oracle</strong></li>
         * <li><strong>PostgreSQL</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MySQL</p>
         */
        @NameInMap("Engine")
        public String engine;

        /**
         * <p>The ID of the primary node corresponding to the database in a Multi-master Cluster (Database/Table) cluster.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("MasterID")
        public String masterID;

        public static DescribeDatabasesZonalResponseBodyDatabases build(java.util.Map<String, ?> map) throws Exception {
            DescribeDatabasesZonalResponseBodyDatabases self = new DescribeDatabasesZonalResponseBodyDatabases();
            return TeaModel.build(map, self);
        }

        public DescribeDatabasesZonalResponseBodyDatabases setAccounts(java.util.List<DescribeDatabasesZonalResponseBodyDatabasesAccounts> accounts) {
            this.accounts = accounts;
            return this;
        }
        public java.util.List<DescribeDatabasesZonalResponseBodyDatabasesAccounts> getAccounts() {
            return this.accounts;
        }

        public DescribeDatabasesZonalResponseBodyDatabases setCharacterSetName(String characterSetName) {
            this.characterSetName = characterSetName;
            return this;
        }
        public String getCharacterSetName() {
            return this.characterSetName;
        }

        public DescribeDatabasesZonalResponseBodyDatabases setDBDescription(String DBDescription) {
            this.DBDescription = DBDescription;
            return this;
        }
        public String getDBDescription() {
            return this.DBDescription;
        }

        public DescribeDatabasesZonalResponseBodyDatabases setDBName(String DBName) {
            this.DBName = DBName;
            return this;
        }
        public String getDBName() {
            return this.DBName;
        }

        public DescribeDatabasesZonalResponseBodyDatabases setDBStatus(String DBStatus) {
            this.DBStatus = DBStatus;
            return this;
        }
        public String getDBStatus() {
            return this.DBStatus;
        }

        public DescribeDatabasesZonalResponseBodyDatabases setEngine(String engine) {
            this.engine = engine;
            return this;
        }
        public String getEngine() {
            return this.engine;
        }

        public DescribeDatabasesZonalResponseBodyDatabases setMasterID(String masterID) {
            this.masterID = masterID;
            return this;
        }
        public String getMasterID() {
            return this.masterID;
        }

    }

}
