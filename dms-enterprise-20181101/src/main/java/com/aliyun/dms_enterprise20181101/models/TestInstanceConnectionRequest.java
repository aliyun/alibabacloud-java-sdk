// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class TestInstanceConnectionRequest extends TeaModel {
    /**
     * <p>The name of the account.</p>
     * 
     * <strong>example:</strong>
     * <p>1878076129455271</p>
     */
    @NameInMap("Account")
    public String account;

    /**
     * <p>The database type. For valid values, see <a href="https://help.aliyun.com/document_detail/198106.html">DbType parameter description</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>polardb</p>
     */
    @NameInMap("DbType")
    public String dbType;

    /**
     * <p>The connection endpoint of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>xxx.mysql.rds.aliyuncs.com</p>
     */
    @NameInMap("Host")
    public String host;

    /**
     * <p>The ID of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>24***</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The ID of the Alibaba Cloud database instance.</p>
     * 
     * <strong>example:</strong>
     * <p>rm-bp1p****</p>
     */
    @NameInMap("InstanceResourceId")
    public String instanceResourceId;

    /**
     * <p>The source of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>RDS</p>
     */
    @NameInMap("InstanceSource")
    public String instanceSource;

    /**
     * <p>The database password.</p>
     * 
     * <strong>example:</strong>
     * <hr>
     */
    @NameInMap("Password")
    public String password;

    /**
     * <p>The connection port of the database.</p>
     * 
     * <strong>example:</strong>
     * <p>3306</p>
     */
    @NameInMap("Port")
    public String port;

    /**
     * <p>The region ID of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    public static TestInstanceConnectionRequest build(java.util.Map<String, ?> map) throws Exception {
        TestInstanceConnectionRequest self = new TestInstanceConnectionRequest();
        return TeaModel.build(map, self);
    }

    public TestInstanceConnectionRequest setAccount(String account) {
        this.account = account;
        return this;
    }
    public String getAccount() {
        return this.account;
    }

    public TestInstanceConnectionRequest setDbType(String dbType) {
        this.dbType = dbType;
        return this;
    }
    public String getDbType() {
        return this.dbType;
    }

    public TestInstanceConnectionRequest setHost(String host) {
        this.host = host;
        return this;
    }
    public String getHost() {
        return this.host;
    }

    public TestInstanceConnectionRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public TestInstanceConnectionRequest setInstanceResourceId(String instanceResourceId) {
        this.instanceResourceId = instanceResourceId;
        return this;
    }
    public String getInstanceResourceId() {
        return this.instanceResourceId;
    }

    public TestInstanceConnectionRequest setInstanceSource(String instanceSource) {
        this.instanceSource = instanceSource;
        return this;
    }
    public String getInstanceSource() {
        return this.instanceSource;
    }

    public TestInstanceConnectionRequest setPassword(String password) {
        this.password = password;
        return this;
    }
    public String getPassword() {
        return this.password;
    }

    public TestInstanceConnectionRequest setPort(String port) {
        this.port = port;
        return this;
    }
    public String getPort() {
        return this.port;
    }

    public TestInstanceConnectionRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

}
